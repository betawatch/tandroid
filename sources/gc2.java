// default package

import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gc2 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nc2 b;

    public /* synthetic */ gc2(nc2 nc2Var, byte b) {
        this.a = b;
        this.b = nc2Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        lod lodVar;
        byte b = this.a;
        nc2 nc2Var = this.b;
        switch (b) {
            case 0:
                nc2Var.a0 = (opc) obj;
                if (!nc2Var.L.keySet().equals(nc2Var.N.keySet())) {
                    nc2Var.m0(false);
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                fc2 fc2Var = nc2Var.e0;
                if (!nc2Var.o0()) {
                    int editTextSelectionEnd = nc2Var.h.getEditTextSelectionEnd();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nc2Var.h.getText());
                    for (ao aoVar : (ao[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ao.class)) {
                        if (spannableStringBuilder.getSpanEnd(aoVar) == editTextSelectionEnd) {
                            nc2Var.L.remove(Long.valueOf(aoVar.documentId));
                            nc2Var.M.remove(Long.valueOf(aoVar.documentId));
                            nc2Var.b.z(Long.valueOf(aoVar.documentId));
                            if (aoVar.documentId == -1 && (lodVar = nc2Var.r) != null) {
                                lodVar.setChecked(false);
                                nc2Var.h.setMaxLength(nc2Var.R);
                            }
                            if (bool.booleanValue()) {
                                nc2Var.h.dispatchKeyEvent(new KeyEvent(0, 67));
                                an.r(fc2Var);
                                an.i3(fc2Var, 350L);
                                break;
                            } else {
                                aoVar.setRemoved(new ps7((Object) nc2Var, (Object) aoVar, editTextSelectionEnd, (byte) 17));
                                nc2Var.k0(aoVar);
                                nc2Var.m0(false);
                                break;
                            }
                        }
                    }
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (!nc2Var.isFinishing()) {
                    nc2Var.s.setLoading(false);
                    if (tL_error.text.equals("CHAT_NOT_MODIFIED")) {
                        nc2Var.finishFragment();
                        break;
                    } else {
                        an.i3(new v02(nc2Var, tL_error, (byte) 23), nc2Var.a0 == null ? 200L : 0L);
                        break;
                    }
                }
                break;
            default:
                nc2Var.Y = ((Integer) obj).intValue();
                break;
        }
    }
}
