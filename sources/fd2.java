// default package

import android.R;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fd2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vd2 b;

    public /* synthetic */ fd2(vd2 vd2Var, byte b) {
        this.a = b;
        this.b = vd2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        vd2 vd2Var = this.b;
        switch (b) {
            case 0:
                vd2Var.q2();
                break;
            case 1:
                if (vd2Var.w4.a <= 0) {
                    boolean z = vd2Var.N.p;
                    break;
                }
                break;
            case 2:
                om2 om2Var = vd2Var.w;
                om2Var.a(vd2Var.mc);
                om2Var.a(vd2Var.nc);
                vd2Var.h3();
                pa7 pa7Var = vd2Var.S5;
                if (pa7Var != null) {
                    pa7Var.n0(null);
                    pa7 pa7Var2 = vd2Var.S5;
                    if (pa7Var2.z != null) {
                        pa7Var2.z = null;
                        pa7Var2.k0();
                    }
                    pd2 pd2Var = vd2Var.hb;
                    if (pd2Var != null) {
                        pd2Var.B0(vd2Var, true);
                        break;
                    }
                }
                break;
            case 3:
                if (vd2Var.g8 && !vd2Var.h8 && vd2Var.i8) {
                    vd2Var.h8 = true;
                    vd2Var.Za.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                    break;
                }
                break;
            case 4:
                vd2Var.Za.setState(new int[0]);
                vd2Var.invalidate();
                break;
            case 5:
                vd2Var.R5 = false;
                vd2Var.getMessageObject().N0 = true;
                na7 na7Var = vd2Var.s3;
                if (na7Var != null) {
                    ArrayList arrayList = na7Var.f;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((ma7) obj).y.clear();
                    }
                }
                na7 na7Var2 = vd2Var.o3;
                if (na7Var2 != null) {
                    ArrayList arrayList2 = na7Var2.f;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((ma7) obj2).y.clear();
                    }
                } else {
                    ArrayList arrayList3 = vd2Var.S5.B2;
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        while (i < size3) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ((ma7) obj3).y.clear();
                        }
                    }
                }
                vd2Var.invalidate();
                break;
            case 6:
                vd2Var.getMessageObject().C.N0 = true;
                vd2Var.ic.clear();
                vd2Var.invalidate();
                break;
            case 7:
                pd2 pd2Var2 = vd2Var.hb;
                if (pd2Var2 != null) {
                    pd2Var2.B0(vd2Var, false);
                    break;
                }
                break;
            case 8:
                vd2Var.Za.setState(new int[0]);
                vd2Var.invalidate();
                break;
            case 9:
                vd2Var.post(new fd2(vd2Var, (byte) 5));
                break;
            case 10:
                pd2 pd2Var3 = vd2Var.hb;
                if (pd2Var3 != null) {
                    pd2Var3.c1(vd2Var);
                    break;
                }
                break;
            case 11:
                vd2Var.h3();
                break;
            case 12:
                int i3 = t99.v;
                if (vd2Var != null) {
                    vd2Var.invalidate();
                }
                if (vd2Var.getParent() instanceof View) {
                    ((View) vd2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                int i4 = t99.v;
                if (vd2Var != null) {
                    vd2Var.invalidate();
                }
                if (vd2Var.getParent() instanceof View) {
                    ((View) vd2Var.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
