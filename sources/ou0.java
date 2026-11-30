// default package

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ou0 implements hq7, iq7 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public ou0(lq7 lq7Var, hq7 hq7Var) {
        this.a = (byte) 2;
        this.b = new nca(lq7Var, this);
        this.c = new WeakReference(hq7Var);
    }

    @Override // iq7
    public final void a() {
        ((nca) this.b).a();
    }

    @Override // hq7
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
                        lq7.e().n(this, lq7.g5);
                        rv0 rv0Var = (rv0) obj2;
                        if (iArr[0] != 0) {
                            rv0Var.u((pv0) obj, "scan_qr_popup_closed", new JSONObject());
                            break;
                        } else {
                            Activity activity = rv0Var.a0;
                            if (activity != null) {
                                rv0Var.h0 = na1.i0(activity, 3, new al6(rv0Var, (byte) 10));
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                if (i == 278) {
                    ((id) obj).dismiss();
                    lq7.e().n(this, i);
                    hl.e3(new ub5(this, (byte) 17), 100L);
                    break;
                }
                break;
            default:
                hq7 hq7Var = (hq7) ((WeakReference) obj2).get();
                if (hq7Var == null) {
                    ed4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                    a();
                    break;
                } else {
                    hq7Var.didReceivedNotification(i, i2, objArr);
                    break;
                }
        }
    }

    public /* synthetic */ ou0(hq7 hq7Var, Object obj, byte b) {
        this.a = b;
        this.c = hq7Var;
        this.b = obj;
    }
}
