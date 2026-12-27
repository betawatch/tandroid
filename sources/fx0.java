// default package

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fx0 implements m28, n28 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public fx0(q28 q28Var, m28 m28Var) {
        this.a = (byte) 2;
        this.b = new e4f(q28Var, this);
        this.c = new WeakReference(m28Var);
    }

    @Override // n28
    public final void a() {
        ((e4f) this.b).a();
    }

    @Override // m28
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
                        q28.e().n(this, q28.m5);
                        hy0 hy0Var = (hy0) obj2;
                        if (iArr[0] != 0) {
                            hy0Var.u((ey0) obj, "scan_qr_popup_closed", new JSONObject());
                            break;
                        } else {
                            Activity activity = hy0Var.d0;
                            if (activity != null) {
                                hy0Var.k0 = id1.r0(activity, 3, new vv6(hy0Var));
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                if (i == 284) {
                    ((df) obj).dismiss();
                    q28.e().n(this, i);
                    an.i3(new kb5(this, (byte) 29), 100L);
                    break;
                }
                break;
            default:
                m28 m28Var = (m28) ((WeakReference) obj2).get();
                if (m28Var == null) {
                    lk4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                    a();
                    break;
                } else {
                    m28Var.didReceivedNotification(i, i2, objArr);
                    break;
                }
        }
    }

    public /* synthetic */ fx0(m28 m28Var, Object obj, byte b) {
        this.a = b;
        this.c = m28Var;
        this.b = obj;
    }
}
