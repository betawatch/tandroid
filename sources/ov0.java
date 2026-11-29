// default package

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ov0 implements kp7, lp7 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public ov0(op7 op7Var, kp7 kp7Var) {
        this.a = (byte) 2;
        this.b = new nba(op7Var, this);
        this.c = new WeakReference(kp7Var);
    }

    @Override // lp7
    public final void a() {
        ((nba) this.b).a();
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                if (i == 310) {
                    int intValue = ((Integer) objArr[0]).intValue();
                    int[] iArr = (int[]) objArr[2];
                    if (intValue == 5000) {
                        op7.e().n(this, op7.g5);
                        qw0 qw0Var = (qw0) obj2;
                        if (iArr[0] != 0) {
                            qw0Var.u((ow0) obj, "scan_qr_popup_closed", new JSONObject());
                            break;
                        } else {
                            Activity activity = qw0Var.a0;
                            if (activity != null) {
                                qw0Var.h0 = nb1.j0(activity, 3, new rk6(qw0Var, (byte) 10));
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                if (i == 278) {
                    ((ie) obj).dismiss();
                    op7.e().n(this, i);
                    hm.d3(new na5(this, (byte) 20), 100L);
                    break;
                }
                break;
            default:
                kp7 kp7Var = (kp7) ((WeakReference) obj2).get();
                if (kp7Var == null) {
                    fd4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                    a();
                    break;
                } else {
                    kp7Var.didReceivedNotification(i, i2, objArr);
                    break;
                }
        }
    }

    public /* synthetic */ ov0(kp7 kp7Var, Object obj, byte b) {
        this.a = b;
        this.c = kp7Var;
        this.b = obj;
    }
}
