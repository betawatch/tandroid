// default package

import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n92 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u92 b;

    public /* synthetic */ n92(u92 u92Var, byte b) {
        this.a = b;
        this.b = u92Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        bqb bqbVar;
        byte b = this.a;
        u92 u92Var = this.b;
        switch (b) {
            case 0:
                u92Var.X = (TL_stories.TL_premium_boostsStatus) obj;
                if (!u92Var.I.keySet().equals(u92Var.K.keySet())) {
                    u92Var.e0(false);
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                m92 m92Var = u92Var.b0;
                if (!u92Var.g0()) {
                    int editTextSelectionEnd = u92Var.h.getEditTextSelectionEnd();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(u92Var.h.getText());
                    for (gm gmVar : (gm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gm.class)) {
                        if (spannableStringBuilder.getSpanEnd(gmVar) == editTextSelectionEnd) {
                            u92Var.I.remove(Long.valueOf(gmVar.documentId));
                            u92Var.J.remove(Long.valueOf(gmVar.documentId));
                            u92Var.b.A(Long.valueOf(gmVar.documentId));
                            if (gmVar.documentId == -1 && (bqbVar = u92Var.r) != null) {
                                bqbVar.setChecked(false);
                                u92Var.h.setMaxLength(u92Var.O);
                            }
                            if (bool.booleanValue()) {
                                u92Var.h.dispatchKeyEvent(new KeyEvent(0, 67));
                                gl.r(m92Var);
                                gl.e3(m92Var, 350L);
                                break;
                            } else {
                                gmVar.setRemoved(new li7((Object) u92Var, (Object) gmVar, editTextSelectionEnd, (byte) 17));
                                u92Var.c0(gmVar);
                                u92Var.e0(false);
                                break;
                            }
                        }
                    }
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (!u92Var.isFinishing()) {
                    u92Var.s.setLoading(false);
                    if (tL_error.text.equals("CHAT_NOT_MODIFIED")) {
                        u92Var.finishFragment();
                        break;
                    } else {
                        gl.e3(new sy1(u92Var, tL_error, (byte) 22), u92Var.X == null ? 200L : 0L);
                        break;
                    }
                }
                break;
            default:
                u92Var.V = ((Integer) obj).intValue();
                break;
        }
    }
}
