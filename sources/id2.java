// default package

import android.R;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class id2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd2 b;

    public /* synthetic */ id2(yd2 yd2Var, byte b) {
        this.a = b;
        this.b = yd2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        yd2 yd2Var = this.b;
        switch (b) {
            case 0:
                yd2Var.s2();
                break;
            case 1:
                if (yd2Var.x4.a <= 0) {
                    boolean z = yd2Var.O.p;
                    break;
                }
                break;
            case 2:
                an2 an2Var = yd2Var.w;
                an2Var.a(yd2Var.pc);
                an2Var.a(yd2Var.qc);
                yd2Var.m3();
                db7 db7Var = yd2Var.T5;
                if (db7Var != null) {
                    db7Var.n0(null);
                    db7 db7Var2 = yd2Var.T5;
                    if (db7Var2.z != null) {
                        db7Var2.z = null;
                        db7Var2.k0();
                    }
                    sd2 sd2Var = yd2Var.kb;
                    if (sd2Var != null) {
                        sd2Var.Q0(yd2Var, true);
                        break;
                    }
                }
                break;
            case 3:
                if (yd2Var.j8 && !yd2Var.k8 && yd2Var.l8) {
                    yd2Var.k8 = true;
                    yd2Var.cb.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                    break;
                }
                break;
            case 4:
                yd2Var.cb.setState(new int[0]);
                yd2Var.invalidate();
                break;
            case 5:
                yd2Var.S5 = false;
                yd2Var.getMessageObject().N0 = true;
                bb7 bb7Var = yd2Var.t3;
                if (bb7Var != null) {
                    ArrayList arrayList = bb7Var.f;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((ab7) obj).y.clear();
                    }
                }
                bb7 bb7Var2 = yd2Var.p3;
                if (bb7Var2 != null) {
                    ArrayList arrayList2 = bb7Var2.f;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((ab7) obj2).y.clear();
                    }
                } else {
                    ArrayList arrayList3 = yd2Var.T5.B2;
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        while (i < size3) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ((ab7) obj3).y.clear();
                        }
                    }
                }
                yd2Var.invalidate();
                break;
            case 6:
                yd2Var.getMessageObject().C.N0 = true;
                yd2Var.lc.clear();
                yd2Var.invalidate();
                break;
            case 7:
                sd2 sd2Var2 = yd2Var.kb;
                if (sd2Var2 != null) {
                    sd2Var2.Q0(yd2Var, false);
                    break;
                }
                break;
            case 8:
                yd2Var.cb.setState(new int[0]);
                yd2Var.invalidate();
                break;
            case 9:
                yd2Var.post(new id2(yd2Var, (byte) 5));
                break;
            case 10:
                sd2 sd2Var3 = yd2Var.kb;
                if (sd2Var3 != null) {
                    sd2Var3.s1(yd2Var);
                    break;
                }
                break;
            case 11:
                yd2Var.m3();
                break;
            case 12:
                int i3 = ra9.v;
                if (yd2Var != null) {
                    yd2Var.invalidate();
                }
                if (yd2Var.getParent() instanceof View) {
                    ((View) yd2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                int i4 = ra9.v;
                if (yd2Var != null) {
                    yd2Var.invalidate();
                }
                if (yd2Var.getParent() instanceof View) {
                    ((View) yd2Var.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
