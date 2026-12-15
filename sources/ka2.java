// default package

import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ka2 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ra2 b;

    public /* synthetic */ ka2(ra2 ra2Var, byte b) {
        this.a = b;
        this.b = ra2Var;
    }

    @Override // qmc
    public final void a(Object obj) {
        tub tubVar;
        byte b = this.a;
        ra2 ra2Var = this.b;
        switch (b) {
            case 0:
                ra2Var.X = (TL_stories.TL_premium_boostsStatus) obj;
                if (!ra2Var.I.keySet().equals(ra2Var.K.keySet())) {
                    ra2Var.f0(false);
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                ja2 ja2Var = ra2Var.b0;
                if (!ra2Var.h0()) {
                    int editTextSelectionEnd = ra2Var.h.getEditTextSelectionEnd();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ra2Var.h.getText());
                    for (bn bnVar : (bn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bn.class)) {
                        if (spannableStringBuilder.getSpanEnd(bnVar) == editTextSelectionEnd) {
                            ra2Var.I.remove(Long.valueOf(bnVar.documentId));
                            ra2Var.J.remove(Long.valueOf(bnVar.documentId));
                            ra2Var.b.A(Long.valueOf(bnVar.documentId));
                            if (bnVar.documentId == -1 && (tubVar = ra2Var.r) != null) {
                                tubVar.setChecked(false);
                                ra2Var.h.setMaxLength(ra2Var.O);
                            }
                            if (bool.booleanValue()) {
                                ra2Var.h.dispatchKeyEvent(new KeyEvent(0, 67));
                                bm.r(ja2Var);
                                bm.g3(ja2Var, 350L);
                                break;
                            } else {
                                bnVar.setRemoved(new ml7((Object) ra2Var, (Object) bnVar, editTextSelectionEnd, (byte) 17));
                                ra2Var.d0(bnVar);
                                ra2Var.f0(false);
                                break;
                            }
                        }
                    }
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (!ra2Var.isFinishing()) {
                    ra2Var.s.setLoading(false);
                    if (tL_error.text.equals("CHAT_NOT_MODIFIED")) {
                        ra2Var.finishFragment();
                        break;
                    } else {
                        bm.g3(new kz1(ra2Var, tL_error, (byte) 21), ra2Var.X == null ? 200L : 0L);
                        break;
                    }
                }
                break;
            default:
                ra2Var.V = ((Integer) obj).intValue();
                break;
        }
    }
}
