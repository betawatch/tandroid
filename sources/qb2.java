// default package

import android.R;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc2 b;

    public /* synthetic */ qb2(fc2 fc2Var, byte b) {
        this.a = b;
        this.b = fc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        fc2 fc2Var = this.b;
        switch (b) {
            case 0:
                fc2Var.r2();
                break;
            case 1:
                fc2Var.s2();
                break;
            case 2:
                yj3 yj3Var = fc2Var.x;
                yj3Var.c(fc2Var.lc);
                yj3Var.c(fc2Var.mc);
                fc2Var.k3();
                a77 a77Var = fc2Var.Q5;
                if (a77Var != null) {
                    a77Var.n0(null);
                    a77 a77Var2 = fc2Var.Q5;
                    if (a77Var2.z != null) {
                        a77Var2.z = null;
                        a77Var2.k0();
                    }
                    zb2 zb2Var = fc2Var.fb;
                    if (zb2Var != null) {
                        zb2Var.A0(fc2Var, true);
                        break;
                    }
                }
                break;
            case 3:
                if (fc2Var.e8 && !fc2Var.f8 && fc2Var.g8) {
                    fc2Var.f8 = true;
                    fc2Var.Xa.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                    break;
                }
                break;
            case 4:
                fc2Var.Xa.setState(new int[0]);
                fc2Var.invalidate();
                break;
            case 5:
                fc2Var.P5 = false;
                fc2Var.getMessageObject().N0 = true;
                y67 y67Var = fc2Var.q3;
                if (y67Var != null) {
                    ArrayList arrayList = y67Var.e;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((x67) obj).y.clear();
                    }
                }
                y67 y67Var2 = fc2Var.m3;
                if (y67Var2 != null) {
                    ArrayList arrayList2 = y67Var2.e;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((x67) obj2).y.clear();
                    }
                } else {
                    ArrayList arrayList3 = fc2Var.Q5.B2;
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        while (i < size3) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ((x67) obj3).y.clear();
                        }
                    }
                }
                fc2Var.invalidate();
                break;
            case 6:
                fc2Var.getMessageObject().C.N0 = true;
                fc2Var.gc.clear();
                fc2Var.invalidate();
                break;
            case 7:
                zb2 zb2Var2 = fc2Var.fb;
                if (zb2Var2 != null) {
                    zb2Var2.A0(fc2Var, false);
                    break;
                }
                break;
            case 8:
                fc2Var.Xa.setState(new int[0]);
                fc2Var.invalidate();
                break;
            case 9:
                fc2Var.post(new qb2(fc2Var, (byte) 5));
                break;
            case 10:
                zb2 zb2Var3 = fc2Var.fb;
                if (zb2Var3 != null) {
                    zb2Var3.a1(fc2Var);
                    break;
                }
                break;
            case 11:
                fc2Var.k3();
                break;
            case 12:
                int i3 = a59.v;
                if (fc2Var != null) {
                    fc2Var.invalidate();
                }
                if (fc2Var.getParent() instanceof View) {
                    ((View) fc2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                int i4 = a59.v;
                if (fc2Var != null) {
                    fc2Var.invalidate();
                }
                if (fc2Var.getParent() instanceof View) {
                    ((View) fc2Var.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
