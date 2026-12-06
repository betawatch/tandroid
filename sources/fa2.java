// default package

import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fa2 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ma2 b;

    public /* synthetic */ fa2(ma2 ma2Var, byte b) {
        this.a = b;
        this.b = ma2Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        osb osbVar;
        byte b = this.a;
        ma2 ma2Var = this.b;
        switch (b) {
            case 0:
                ma2Var.X = (TL_stories.TL_premium_boostsStatus) obj;
                if (!ma2Var.I.keySet().equals(ma2Var.K.keySet())) {
                    ma2Var.e0(false);
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                ea2 ea2Var = ma2Var.b0;
                if (!ma2Var.g0()) {
                    int editTextSelectionEnd = ma2Var.h.getEditTextSelectionEnd();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ma2Var.h.getText());
                    for (um umVar : (um[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), um.class)) {
                        if (spannableStringBuilder.getSpanEnd(umVar) == editTextSelectionEnd) {
                            ma2Var.I.remove(Long.valueOf(umVar.documentId));
                            ma2Var.J.remove(Long.valueOf(umVar.documentId));
                            ma2Var.b.A(Long.valueOf(umVar.documentId));
                            if (umVar.documentId == -1 && (osbVar = ma2Var.r) != null) {
                                osbVar.setChecked(false);
                                ma2Var.h.setMaxLength(ma2Var.O);
                            }
                            if (bool.booleanValue()) {
                                ma2Var.h.dispatchKeyEvent(new KeyEvent(0, 67));
                                ul.r(ea2Var);
                                ul.f3(ea2Var, 350L);
                                break;
                            } else {
                                umVar.setRemoved(new wj7((Object) ma2Var, (Object) umVar, editTextSelectionEnd, (byte) 17));
                                ma2Var.c0(umVar);
                                ma2Var.e0(false);
                                break;
                            }
                        }
                    }
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (!ma2Var.isFinishing()) {
                    ma2Var.s.setLoading(false);
                    if (tL_error.text.equals("CHAT_NOT_MODIFIED")) {
                        ma2Var.finishFragment();
                        break;
                    } else {
                        ul.f3(new kz1(ma2Var, tL_error, (byte) 22), ma2Var.X == null ? 200L : 0L);
                        break;
                    }
                }
                break;
            default:
                ma2Var.V = ((Integer) obj).intValue();
                break;
        }
    }
}
