// default package

import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s82 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z82 b;

    public /* synthetic */ s82(z82 z82Var, byte b) {
        this.a = b;
        this.b = z82Var;
    }

    @Override // gfc
    public final void a(Object obj) {
        lnb lnbVar;
        byte b = this.a;
        z82 z82Var = this.b;
        switch (b) {
            case 0:
                z82Var.X = (TL_stories.TL_premium_boostsStatus) obj;
                if (!z82Var.I.keySet().equals(z82Var.K.keySet())) {
                    z82Var.c0(false);
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                r82 r82Var = z82Var.b0;
                if (!z82Var.e0()) {
                    int editTextSelectionEnd = z82Var.h.getEditTextSelectionEnd();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z82Var.h.getText());
                    for (gm gmVar : (gm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gm.class)) {
                        if (spannableStringBuilder.getSpanEnd(gmVar) == editTextSelectionEnd) {
                            z82Var.I.remove(Long.valueOf(gmVar.documentId));
                            z82Var.J.remove(Long.valueOf(gmVar.documentId));
                            z82Var.b.A(Long.valueOf(gmVar.documentId));
                            if (gmVar.documentId == -1 && (lnbVar = z82Var.r) != null) {
                                lnbVar.setChecked(false);
                                z82Var.h.setMaxLength(z82Var.O);
                            }
                            if (bool.booleanValue()) {
                                z82Var.h.dispatchKeyEvent(new KeyEvent(0, 67));
                                gl.r(r82Var);
                                gl.e3(r82Var, 350L);
                                break;
                            } else {
                                gmVar.setRemoved(new ig7((Object) z82Var, (Object) gmVar, editTextSelectionEnd, (byte) 17));
                                z82Var.a0(gmVar);
                                z82Var.c0(false);
                                break;
                            }
                        }
                    }
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (!z82Var.isFinishing()) {
                    z82Var.s.setLoading(false);
                    if (tL_error.text.equals("CHAT_NOT_MODIFIED")) {
                        z82Var.finishFragment();
                        break;
                    } else {
                        gl.e3(new gy1(z82Var, tL_error, (byte) 23), z82Var.X == null ? 200L : 0L);
                        break;
                    }
                }
                break;
            default:
                z82Var.V = ((Integer) obj).intValue();
                break;
        }
    }
}
