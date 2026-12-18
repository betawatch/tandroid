// default package

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class lw0 implements r18, s18 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public lw0(v18 v18Var, r18 r18Var) {
        this.a = (byte) 2;
        this.b = new zpa(v18Var, this);
        this.c = new WeakReference(r18Var);
    }

    @Override // s18
    public final void a() {
        ((zpa) this.b).a();
    }

    @Override // r18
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
                        v18.e().n(this, v18.i5);
                        nx0 nx0Var = (nx0) obj2;
                        if (iArr[0] != 0) {
                            nx0Var.u((kx0) obj, "scan_qr_popup_closed", new JSONObject());
                            break;
                        } else {
                            Activity activity = nx0Var.d0;
                            if (activity != null) {
                                nx0Var.k0 = qc1.q0(activity, 3, new uu6(nx0Var));
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                if (i == 280) {
                    ((ee) obj).dismiss();
                    v18.e().n(this, i);
                    cm.g3(new ff5(this, (byte) 23), 100L);
                    break;
                }
                break;
            default:
                r18 r18Var = (r18) ((WeakReference) obj2).get();
                if (r18Var == null) {
                    pj4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                    a();
                    break;
                } else {
                    r18Var.didReceivedNotification(i, i2, objArr);
                    break;
                }
        }
    }

    public /* synthetic */ lw0(r18 r18Var, Object obj, byte b) {
        this.a = b;
        this.c = r18Var;
        this.b = obj;
    }
}
