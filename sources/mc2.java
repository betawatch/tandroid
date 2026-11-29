// default package

import android.R;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bd2 b;

    public /* synthetic */ mc2(bd2 bd2Var, byte b) {
        this.a = b;
        this.b = bd2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        bd2 bd2Var = this.b;
        switch (b) {
            case 0:
                bd2Var.r2();
                break;
            case 1:
                bd2Var.s2();
                break;
            case 2:
                tk3 tk3Var = bd2Var.x;
                tk3Var.q(bd2Var.lc);
                tk3Var.q(bd2Var.mc);
                bd2Var.k3();
                s67 s67Var = bd2Var.Q5;
                if (s67Var != null) {
                    s67Var.n0(null);
                    s67 s67Var2 = bd2Var.Q5;
                    if (s67Var2.z != null) {
                        s67Var2.z = null;
                        s67Var2.k0();
                    }
                    vc2 vc2Var = bd2Var.fb;
                    if (vc2Var != null) {
                        vc2Var.A0(bd2Var, true);
                        break;
                    }
                }
                break;
            case 3:
                if (bd2Var.e8 && !bd2Var.f8 && bd2Var.g8) {
                    bd2Var.f8 = true;
                    bd2Var.Xa.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                    break;
                }
                break;
            case 4:
                bd2Var.Xa.setState(new int[0]);
                bd2Var.invalidate();
                break;
            case 5:
                bd2Var.P5 = false;
                bd2Var.getMessageObject().N0 = true;
                q67 q67Var = bd2Var.q3;
                if (q67Var != null) {
                    ArrayList arrayList = q67Var.e;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((p67) obj).y.clear();
                    }
                }
                q67 q67Var2 = bd2Var.m3;
                if (q67Var2 != null) {
                    ArrayList arrayList2 = q67Var2.e;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((p67) obj2).y.clear();
                    }
                } else {
                    ArrayList arrayList3 = bd2Var.Q5.B2;
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        while (i < size3) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ((p67) obj3).y.clear();
                        }
                    }
                }
                bd2Var.invalidate();
                break;
            case 6:
                bd2Var.getMessageObject().C.N0 = true;
                bd2Var.gc.clear();
                bd2Var.invalidate();
                break;
            case 7:
                vc2 vc2Var2 = bd2Var.fb;
                if (vc2Var2 != null) {
                    vc2Var2.A0(bd2Var, false);
                    break;
                }
                break;
            case 8:
                bd2Var.Xa.setState(new int[0]);
                bd2Var.invalidate();
                break;
            case 9:
                bd2Var.post(new mc2(bd2Var, (byte) 5));
                break;
            case 10:
                vc2 vc2Var3 = bd2Var.fb;
                if (vc2Var3 != null) {
                    vc2Var3.Z0(bd2Var);
                    break;
                }
                break;
            case 11:
                bd2Var.k3();
                break;
            case 12:
                int i3 = b49.v;
                if (bd2Var != null) {
                    bd2Var.invalidate();
                }
                if (bd2Var.getParent() instanceof View) {
                    ((View) bd2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                int i4 = b49.v;
                if (bd2Var != null) {
                    bd2Var.invalidate();
                }
                if (bd2Var.getParent() instanceof View) {
                    ((View) bd2Var.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
