// default package

import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fc2 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mc2 b;

    public /* synthetic */ fc2(mc2 mc2Var, byte b) {
        this.a = b;
        this.b = mc2Var;
    }

    @Override // ege
    public final void a(Object obj) {
        cnd cndVar;
        byte b = this.a;
        mc2 mc2Var = this.b;
        switch (b) {
            case 0:
                mc2Var.a0 = (goc) obj;
                if (!mc2Var.L.keySet().equals(mc2Var.N.keySet())) {
                    mc2Var.m0(false);
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                ec2 ec2Var = mc2Var.e0;
                if (!mc2Var.o0()) {
                    int editTextSelectionEnd = mc2Var.h.getEditTextSelectionEnd();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(mc2Var.h.getText());
                    for (ao aoVar : (ao[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ao.class)) {
                        if (spannableStringBuilder.getSpanEnd(aoVar) == editTextSelectionEnd) {
                            mc2Var.L.remove(Long.valueOf(aoVar.documentId));
                            mc2Var.M.remove(Long.valueOf(aoVar.documentId));
                            mc2Var.b.z(Long.valueOf(aoVar.documentId));
                            if (aoVar.documentId == -1 && (cndVar = mc2Var.r) != null) {
                                cndVar.setChecked(false);
                                mc2Var.h.setMaxLength(mc2Var.R);
                            }
                            if (bool.booleanValue()) {
                                mc2Var.h.dispatchKeyEvent(new KeyEvent(0, 67));
                                an.r(ec2Var);
                                an.i3(ec2Var, 350L);
                                break;
                            } else {
                                aoVar.setRemoved(new bs7((Object) mc2Var, (Object) aoVar, editTextSelectionEnd, (byte) 17));
                                mc2Var.k0(aoVar);
                                mc2Var.m0(false);
                                break;
                            }
                        }
                    }
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (!mc2Var.isFinishing()) {
                    mc2Var.s.setLoading(false);
                    if (tL_error.text.equals("CHAT_NOT_MODIFIED")) {
                        mc2Var.finishFragment();
                        break;
                    } else {
                        an.i3(new u02(mc2Var, tL_error, (byte) 23), mc2Var.a0 == null ? 200L : 0L);
                        break;
                    }
                }
                break;
            default:
                mc2Var.Y = ((Integer) obj).intValue();
                break;
        }
    }
}
