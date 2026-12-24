// default package

import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ja2 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qa2 b;

    public /* synthetic */ ja2(qa2 qa2Var, byte b) {
        this.a = b;
        this.b = qa2Var;
    }

    @Override // cqc
    public final void a(Object obj) {
        kxb kxbVar;
        byte b = this.a;
        qa2 qa2Var = this.b;
        switch (b) {
            case 0:
                qa2Var.X = (TL_stories.TL_premium_boostsStatus) obj;
                if (!qa2Var.I.keySet().equals(qa2Var.K.keySet())) {
                    qa2Var.e0(false);
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                ia2 ia2Var = qa2Var.b0;
                if (!qa2Var.g0()) {
                    int editTextSelectionEnd = qa2Var.h.getEditTextSelectionEnd();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qa2Var.h.getText());
                    for (bn bnVar : (bn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bn.class)) {
                        if (spannableStringBuilder.getSpanEnd(bnVar) == editTextSelectionEnd) {
                            qa2Var.I.remove(Long.valueOf(bnVar.documentId));
                            qa2Var.J.remove(Long.valueOf(bnVar.documentId));
                            qa2Var.b.z(Long.valueOf(bnVar.documentId));
                            if (bnVar.documentId == -1 && (kxbVar = qa2Var.r) != null) {
                                kxbVar.setChecked(false);
                                qa2Var.h.setMaxLength(qa2Var.O);
                            }
                            if (bool.booleanValue()) {
                                qa2Var.h.dispatchKeyEvent(new KeyEvent(0, 67));
                                bm.r(ia2Var);
                                bm.h3(ia2Var, 350L);
                                break;
                            } else {
                                bnVar.setRemoved(new um7((Object) qa2Var, (Object) bnVar, editTextSelectionEnd, (byte) 17));
                                qa2Var.c0(bnVar);
                                qa2Var.e0(false);
                                break;
                            }
                        }
                    }
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (!qa2Var.isFinishing()) {
                    qa2Var.s.setLoading(false);
                    if (tL_error.text.equals("CHAT_NOT_MODIFIED")) {
                        qa2Var.finishFragment();
                        break;
                    } else {
                        bm.h3(new dz1(qa2Var, tL_error, (byte) 21), qa2Var.X == null ? 200L : 0L);
                        break;
                    }
                }
                break;
            default:
                qa2Var.V = ((Integer) obj).intValue();
                break;
        }
    }
}
