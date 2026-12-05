// default package

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class nv0 implements nt7, ot7 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public nv0(rt7 rt7Var, nt7 nt7Var) {
        this.a = (byte) 2;
        this.b = new ofa(rt7Var, this);
        this.c = new WeakReference(nt7Var);
    }

    @Override // ot7
    public final void a() {
        ((ofa) this.b).a();
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                if (i == 312) {
                    int intValue = ((Integer) objArr[0]).intValue();
                    int[] iArr = (int[]) objArr[2];
                    if (intValue == 5000) {
                        rt7.e().n(this, rt7.i5);
                        pw0 pw0Var = (pw0) obj2;
                        if (iArr[0] != 0) {
                            pw0Var.u((nw0) obj, "scan_qr_popup_closed", new JSONObject());
                            break;
                        } else {
                            Activity activity = pw0Var.a0;
                            if (activity != null) {
                                pw0Var.h0 = mb1.j0(activity, 3, new ng9(pw0Var, (byte) 12));
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                if (i == 280) {
                    ((qd) obj).dismiss();
                    rt7.e().n(this, i);
                    pl.f3(new xc5(this, (byte) 20), 100L);
                    break;
                }
                break;
            default:
                nt7 nt7Var = (nt7) ((WeakReference) obj2).get();
                if (nt7Var == null) {
                    ef4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                    a();
                    break;
                } else {
                    nt7Var.didReceivedNotification(i, i2, objArr);
                    break;
                }
        }
    }

    public /* synthetic */ nv0(nt7 nt7Var, Object obj, byte b) {
        this.a = b;
        this.c = nt7Var;
        this.b = obj;
    }
}
