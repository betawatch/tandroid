// default package

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kx0 implements f38, g38 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public kx0(j38 j38Var, f38 f38Var) {
        this.a = (byte) 2;
        this.b = new qra(j38Var, this);
        this.c = new WeakReference(f38Var);
    }

    @Override // g38
    public final void a() {
        ((qra) this.b).a();
    }

    @Override // f38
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
                        j38.e().n(this, j38.m5);
                        my0 my0Var = (my0) obj2;
                        if (iArr[0] != 0) {
                            my0Var.u((jy0) obj, "scan_qr_popup_closed", new JSONObject());
                            break;
                        } else {
                            Activity activity = my0Var.d0;
                            if (activity != null) {
                                my0Var.k0 = pd1.q0(activity, 3, new ew6(my0Var));
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                if (i == 284) {
                    ((ef) obj).dismiss();
                    j38.e().n(this, i);
                    cn.h3(new rb5(this, (byte) 29), 100L);
                    break;
                }
                break;
            default:
                f38 f38Var = (f38) ((WeakReference) obj2).get();
                if (f38Var == null) {
                    tk4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                    a();
                    break;
                } else {
                    f38Var.didReceivedNotification(i, i2, objArr);
                    break;
                }
        }
    }

    public /* synthetic */ kx0(f38 f38Var, Object obj, byte b) {
        this.a = b;
        this.c = f38Var;
        this.b = obj;
    }
}
