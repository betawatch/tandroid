// default package

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class av0 implements jr7, kr7 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public av0(nr7 nr7Var, jr7 jr7Var) {
        this.a = (byte) 2;
        this.b = new rda(nr7Var, this);
        this.c = new WeakReference(jr7Var);
    }

    @Override // kr7
    public final void a() {
        ((rda) this.b).a();
    }

    @Override // jr7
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
                        nr7.e().n(this, nr7.g5);
                        cw0 cw0Var = (cw0) obj2;
                        if (iArr[0] != 0) {
                            cw0Var.u((aw0) obj, "scan_qr_popup_closed", new JSONObject());
                            break;
                        } else {
                            Activity activity = cw0Var.a0;
                            if (activity != null) {
                                cw0Var.h0 = za1.i0(activity, 3, new yl6(cw0Var, (byte) 11));
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                if (i == 278) {
                    ((hd) obj).dismiss();
                    nr7.e().n(this, i);
                    gl.e3(new kc5(this, (byte) 18), 100L);
                    break;
                }
                break;
            default:
                jr7 jr7Var = (jr7) ((WeakReference) obj2).get();
                if (jr7Var == null) {
                    ae4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                    a();
                    break;
                } else {
                    jr7Var.didReceivedNotification(i, i2, objArr);
                    break;
                }
        }
    }

    public /* synthetic */ av0(jr7 jr7Var, Object obj, byte b) {
        this.a = b;
        this.c = jr7Var;
        this.b = obj;
    }
}
