// default package

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class uv0 implements ss7, ts7 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public uv0(ws7 ws7Var, ss7 ss7Var) {
        this.a = (byte) 2;
        this.b = new r7g(ws7Var, this);
        this.c = new WeakReference(ss7Var);
    }

    @Override // ts7
    public final void a() {
        ((r7g) this.b).a();
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        sy0 sy0Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (i == 316) {
                    int intValue = ((Integer) objArr[0]).intValue();
                    int[] iArr = (int[]) objArr[2];
                    if (intValue == 5000) {
                        ws7.e().n(this, ws7.m5);
                        ww0 ww0Var = (ww0) obj;
                        if (iArr[0] != 0) {
                            ww0Var.u((uw0) obj2, "scan_qr_popup_closed", new JSONObject());
                            break;
                        } else {
                            Activity activity = ww0Var.d0;
                            if (activity != null) {
                                ww0Var.k0 = nb1.q0(activity, 3, new tq9((Object) ww0Var, (byte) 12));
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                if (i == 284) {
                    ((bf) obj2).dismiss();
                    ws7.e().n(this, i);
                    pm.i3(new u65(this, (byte) 28), 100L);
                    break;
                }
                break;
            case 2:
                ss7 ss7Var = (ss7) ((WeakReference) obj).get();
                if (ss7Var == null) {
                    qe4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                    a();
                    break;
                } else {
                    ss7Var.didReceivedNotification(i, i2, objArr);
                    break;
                }
            default:
                if (i == 230 && ((boolean[]) obj2)[0] && (sy0Var = ((sy0[]) obj)[0]) != null) {
                    sy0Var.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ uv0(ss7 ss7Var, Object obj, byte b) {
        this.a = b;
        this.c = ss7Var;
        this.b = obj;
    }

    public uv0(boolean[] zArr, sy0[] sy0VarArr) {
        this.a = (byte) 3;
        this.b = zArr;
        this.c = sy0VarArr;
    }
}
