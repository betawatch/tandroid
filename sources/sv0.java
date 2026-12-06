// default package

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class sv0 implements ut7, vt7 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public sv0(yt7 yt7Var, ut7 ut7Var) {
        this.a = (byte) 2;
        this.b = new zfa(yt7Var, this);
        this.c = new WeakReference(ut7Var);
    }

    @Override // vt7
    public final void a() {
        ((zfa) this.b).a();
    }

    @Override // ut7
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
                        yt7.e().n(this, yt7.i5);
                        uw0 uw0Var = (uw0) obj2;
                        if (iArr[0] != 0) {
                            uw0Var.u((sw0) obj, "scan_qr_popup_closed", new JSONObject());
                            break;
                        } else {
                            Activity activity = uw0Var.a0;
                            if (activity != null) {
                                uw0Var.h0 = rb1.j0(activity, 3, new v35(uw0Var, (byte) 9));
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                if (i == 280) {
                    ((wd) obj).dismiss();
                    yt7.e().n(this, i);
                    ul.f3(new dd5(this, (byte) 20), 100L);
                    break;
                }
                break;
            default:
                ut7 ut7Var = (ut7) ((WeakReference) obj2).get();
                if (ut7Var == null) {
                    if4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                    a();
                    break;
                } else {
                    ut7Var.didReceivedNotification(i, i2, objArr);
                    break;
                }
        }
    }

    public /* synthetic */ sv0(ut7 ut7Var, Object obj, byte b) {
        this.a = b;
        this.c = ut7Var;
        this.b = obj;
    }
}
