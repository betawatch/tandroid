// default package

import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ba2 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ia2 b;

    public /* synthetic */ ba2(ia2 ia2Var, byte b) {
        this.a = b;
        this.b = ia2Var;
    }

    @Override // qic
    public final void a(Object obj) {
        uqb uqbVar;
        byte b = this.a;
        ia2 ia2Var = this.b;
        switch (b) {
            case 0:
                ia2Var.X = (TL_stories.TL_premium_boostsStatus) obj;
                if (!ia2Var.I.keySet().equals(ia2Var.K.keySet())) {
                    ia2Var.e0(false);
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                aa2 aa2Var = ia2Var.b0;
                if (!ia2Var.g0()) {
                    int editTextSelectionEnd = ia2Var.h.getEditTextSelectionEnd();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ia2Var.h.getText());
                    for (pm pmVar : (pm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pm.class)) {
                        if (spannableStringBuilder.getSpanEnd(pmVar) == editTextSelectionEnd) {
                            ia2Var.I.remove(Long.valueOf(pmVar.documentId));
                            ia2Var.J.remove(Long.valueOf(pmVar.documentId));
                            ia2Var.b.A(Long.valueOf(pmVar.documentId));
                            if (pmVar.documentId == -1 && (uqbVar = ia2Var.r) != null) {
                                uqbVar.setChecked(false);
                                ia2Var.h.setMaxLength(ia2Var.O);
                            }
                            if (bool.booleanValue()) {
                                ia2Var.h.dispatchKeyEvent(new KeyEvent(0, 67));
                                pl.r(aa2Var);
                                pl.f3(aa2Var, 350L);
                                break;
                            } else {
                                pmVar.setRemoved(new fj7((Object) ia2Var, (Object) pmVar, editTextSelectionEnd, (byte) 17));
                                ia2Var.c0(pmVar);
                                ia2Var.e0(false);
                                break;
                            }
                        }
                    }
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (!ia2Var.isFinishing()) {
                    ia2Var.s.setLoading(false);
                    if (tL_error.text.equals("CHAT_NOT_MODIFIED")) {
                        ia2Var.finishFragment();
                        break;
                    } else {
                        pl.f3(new gz1(ia2Var, tL_error, (byte) 22), ia2Var.X == null ? 200L : 0L);
                        break;
                    }
                }
                break;
            default:
                ia2Var.V = ((Integer) obj).intValue();
                break;
        }
    }
}
