// default package

import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p92 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w92 b;

    public /* synthetic */ p92(w92 w92Var, byte b) {
        this.a = b;
        this.b = w92Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        xnb xnbVar;
        byte b = this.a;
        w92 w92Var = this.b;
        switch (b) {
            case 0:
                w92Var.X = (TL_stories.TL_premium_boostsStatus) obj;
                if (!w92Var.I.keySet().equals(w92Var.K.keySet())) {
                    w92Var.e0(false);
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                o92 o92Var = w92Var.b0;
                if (!w92Var.g0()) {
                    int editTextSelectionEnd = w92Var.h.getEditTextSelectionEnd();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(w92Var.h.getText());
                    for (hn hnVar : (hn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), hn.class)) {
                        if (spannableStringBuilder.getSpanEnd(hnVar) == editTextSelectionEnd) {
                            w92Var.I.remove(Long.valueOf(hnVar.documentId));
                            w92Var.J.remove(Long.valueOf(hnVar.documentId));
                            w92Var.b.A(Long.valueOf(hnVar.documentId));
                            if (hnVar.documentId == -1 && (xnbVar = w92Var.r) != null) {
                                xnbVar.setChecked(false);
                                w92Var.h.setMaxLength(w92Var.O);
                            }
                            if (bool.booleanValue()) {
                                w92Var.h.dispatchKeyEvent(new KeyEvent(0, 67));
                                hm.r(o92Var);
                                hm.d3(o92Var, 350L);
                                break;
                            } else {
                                hnVar.setRemoved(new eh7((Object) w92Var, (Object) hnVar, editTextSelectionEnd, (byte) 17));
                                w92Var.c0(hnVar);
                                w92Var.e0(false);
                                break;
                            }
                        }
                    }
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (!w92Var.isFinishing()) {
                    w92Var.s.setLoading(false);
                    if (tL_error.text.equals("CHAT_NOT_MODIFIED")) {
                        w92Var.finishFragment();
                        break;
                    } else {
                        hm.d3(new zy1(w92Var, tL_error, (byte) 24), w92Var.X == null ? 200L : 0L);
                        break;
                    }
                }
                break;
            default:
                w92Var.V = ((Integer) obj).intValue();
                break;
        }
    }
}
