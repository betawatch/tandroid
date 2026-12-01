// default package

import android.R;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yc2 b;

    public /* synthetic */ jc2(yc2 yc2Var, byte b) {
        this.a = b;
        this.b = yc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        yc2 yc2Var = this.b;
        switch (b) {
            case 0:
                yc2Var.r2();
                break;
            case 1:
                yc2Var.s2();
                break;
            case 2:
                se9 se9Var = yc2Var.x;
                se9Var.a(yc2Var.lc);
                se9Var.a(yc2Var.mc);
                yc2Var.k3();
                z77 z77Var = yc2Var.Q5;
                if (z77Var != null) {
                    z77Var.n0(null);
                    z77 z77Var2 = yc2Var.Q5;
                    if (z77Var2.z != null) {
                        z77Var2.z = null;
                        z77Var2.k0();
                    }
                    sc2 sc2Var = yc2Var.fb;
                    if (sc2Var != null) {
                        sc2Var.D0(yc2Var, true);
                        break;
                    }
                }
                break;
            case 3:
                if (yc2Var.e8 && !yc2Var.f8 && yc2Var.g8) {
                    yc2Var.f8 = true;
                    yc2Var.Xa.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                    break;
                }
                break;
            case 4:
                yc2Var.Xa.setState(new int[0]);
                yc2Var.invalidate();
                break;
            case 5:
                yc2Var.P5 = false;
                yc2Var.getMessageObject().N0 = true;
                x77 x77Var = yc2Var.q3;
                if (x77Var != null) {
                    ArrayList arrayList = x77Var.e;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((w77) obj).y.clear();
                    }
                }
                x77 x77Var2 = yc2Var.m3;
                if (x77Var2 != null) {
                    ArrayList arrayList2 = x77Var2.e;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((w77) obj2).y.clear();
                    }
                } else {
                    ArrayList arrayList3 = yc2Var.Q5.B2;
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        while (i < size3) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ((w77) obj3).y.clear();
                        }
                    }
                }
                yc2Var.invalidate();
                break;
            case 6:
                yc2Var.getMessageObject().C.N0 = true;
                yc2Var.gc.clear();
                yc2Var.invalidate();
                break;
            case 7:
                sc2 sc2Var2 = yc2Var.fb;
                if (sc2Var2 != null) {
                    sc2Var2.D0(yc2Var, false);
                    break;
                }
                break;
            case 8:
                yc2Var.Xa.setState(new int[0]);
                yc2Var.invalidate();
                break;
            case 9:
                yc2Var.post(new jc2(yc2Var, (byte) 5));
                break;
            case 10:
                sc2 sc2Var3 = yc2Var.fb;
                if (sc2Var3 != null) {
                    sc2Var3.Z0(yc2Var);
                    break;
                }
                break;
            case 11:
                yc2Var.k3();
                break;
            case 12:
                int i3 = e69.v;
                if (yc2Var != null) {
                    yc2Var.invalidate();
                }
                if (yc2Var.getParent() instanceof View) {
                    ((View) yc2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                int i4 = e69.v;
                if (yc2Var != null) {
                    yc2Var.invalidate();
                }
                if (yc2Var.getParent() instanceof View) {
                    ((View) yc2Var.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
