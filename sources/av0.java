// default package

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class av0 implements kr7, lr7 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public av0(or7 or7Var, kr7 kr7Var) {
        this.a = (byte) 2;
        this.b = new sda(or7Var, this);
        this.c = new WeakReference(kr7Var);
    }

    @Override // lr7
    public final void a() {
        ((sda) this.b).a();
    }

    @Override // kr7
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
                        or7.e().n(this, or7.g5);
                        cw0 cw0Var = (cw0) obj2;
                        if (iArr[0] != 0) {
                            cw0Var.u((aw0) obj, "scan_qr_popup_closed", new JSONObject());
                            break;
                        } else {
                            Activity activity = cw0Var.a0;
                            if (activity != null) {
                                cw0Var.h0 = za1.j0(activity, 3, new xl6(cw0Var, (byte) 11));
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                if (i == 278) {
                    ((hd) obj).dismiss();
                    or7.e().n(this, i);
                    gl.e3(new tb5(this, (byte) 20), 100L);
                    break;
                }
                break;
            default:
                kr7 kr7Var = (kr7) ((WeakReference) obj2).get();
                if (kr7Var == null) {
                    zd4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                    a();
                    break;
                } else {
                    kr7Var.didReceivedNotification(i, i2, objArr);
                    break;
                }
        }
    }

    public /* synthetic */ av0(kr7 kr7Var, Object obj, byte b) {
        this.a = b;
        this.c = kr7Var;
        this.b = obj;
    }
}
