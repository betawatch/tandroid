// default package

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fx0 implements a38, b38 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public fx0(e38 e38Var, a38 a38Var) {
        this.a = (byte) 2;
        this.b = new t5f(e38Var, this);
        this.c = new WeakReference(a38Var);
    }

    @Override // b38
    public final void a() {
        ((t5f) this.b).a();
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                if (i == 316) {
                    int intValue = ((Integer) objArr[0]).intValue();
                    int[] iArr = (int[]) objArr[2];
                    if (intValue == 5000) {
                        e38.e().n(this, e38.m5);
                        hy0 hy0Var = (hy0) obj2;
                        if (iArr[0] != 0) {
                            hy0Var.u((ey0) obj, "scan_qr_popup_closed", new JSONObject());
                            break;
                        } else {
                            Activity activity = hy0Var.d0;
                            if (activity != null) {
                                hy0Var.k0 = jd1.r0(activity, 3, new xv6(hy0Var));
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                if (i == 284) {
                    ((df) obj).dismiss();
                    e38.e().n(this, i);
                    an.i3(new lb5(this, (byte) 29), 100L);
                    break;
                }
                break;
            default:
                a38 a38Var = (a38) ((WeakReference) obj2).get();
                if (a38Var == null) {
                    mk4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                    a();
                    break;
                } else {
                    a38Var.didReceivedNotification(i, i2, objArr);
                    break;
                }
        }
    }

    public /* synthetic */ fx0(a38 a38Var, Object obj, byte b) {
        this.a = b;
        this.c = a38Var;
        this.b = obj;
    }
}
