// default package

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qv0 implements fq7, gq7 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public qv0(jq7 jq7Var, fq7 fq7Var) {
        this.a = (byte) 2;
        this.b = new f8a(jq7Var, this);
        this.c = new WeakReference(fq7Var);
    }

    @Override // gq7
    public final void c() {
        ((f8a) this.b).c();
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ny0 ny0Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (i == 316) {
                    int intValue = ((Integer) objArr[0]).intValue();
                    int[] iArr = (int[]) objArr[2];
                    if (intValue == 5000) {
                        jq7.e().n(this, jq7.m5);
                        sw0 sw0Var = (sw0) obj;
                        if (iArr[0] != 0) {
                            sw0Var.u((qw0) obj2, "scan_qr_popup_closed", new JSONObject());
                            break;
                        } else {
                            Activity activity = sw0Var.d0;
                            if (activity != null) {
                                sw0Var.k0 = hb1.r0(activity, 3, new mm9((Object) sw0Var, (byte) 13));
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                if (i == 284) {
                    ((bf) obj2).dismiss();
                    jq7.e().n(this, i);
                    pm.i3(new c55(this, (byte) 27), 100L);
                    break;
                }
                break;
            case 2:
                fq7 fq7Var = (fq7) ((WeakReference) obj).get();
                if (fq7Var == null) {
                    xc4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                    c();
                    break;
                } else {
                    fq7Var.didReceivedNotification(i, i2, objArr);
                    break;
                }
            default:
                if (i == 230 && ((boolean[]) obj2)[0] && (ny0Var = ((ny0[]) obj)[0]) != null) {
                    ny0Var.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qv0(fq7 fq7Var, Object obj, byte b) {
        this.a = b;
        this.c = fq7Var;
        this.b = obj;
    }

    public qv0(boolean[] zArr, ny0[] ny0VarArr) {
        this.a = (byte) 3;
        this.b = zArr;
        this.c = ny0VarArr;
    }
}
