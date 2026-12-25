// default package

import android.R;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class lf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dg2 b;

    public /* synthetic */ lf2(dg2 dg2Var, byte b) {
        this.a = b;
        this.b = dg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        dg2 dg2Var = this.b;
        switch (b) {
            case 0:
                dg2Var.y2();
                break;
            case 1:
                if (dg2Var.A4.a <= 0) {
                    boolean z = dg2Var.R.p;
                    break;
                }
                break;
            case 2:
                dg2Var.w3();
                break;
            case 3:
                ap8 ap8Var = dg2Var.w;
                ap8Var.K(dg2Var.wc);
                ap8Var.K(dg2Var.xc);
                dg2Var.w3();
                qh7 qh7Var = dg2Var.W5;
                if (qh7Var != null) {
                    qh7Var.o0(null);
                    qh7 qh7Var2 = dg2Var.W5;
                    if (qh7Var2.z != null) {
                        qh7Var2.z = null;
                        qh7Var2.l0();
                    }
                    wf2 wf2Var = dg2Var.rb;
                    if (wf2Var != null) {
                        wf2Var.z0(dg2Var, true);
                        break;
                    }
                }
                break;
            case 4:
                if (dg2Var.m8 && !dg2Var.n8 && dg2Var.o8) {
                    dg2Var.n8 = true;
                    dg2Var.jb.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                    break;
                }
                break;
            case 5:
                dg2Var.jb.setState(new int[0]);
                dg2Var.invalidate();
                break;
            case 6:
                dg2Var.invalidate();
                break;
            case 7:
                dg2Var.V5 = false;
                dg2Var.getMessageObject().N0 = true;
                oh7 oh7Var = dg2Var.w3;
                if (oh7Var != null) {
                    ArrayList arrayList = oh7Var.f;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((nh7) obj).y.clear();
                    }
                }
                oh7 oh7Var2 = dg2Var.s3;
                if (oh7Var2 != null) {
                    ArrayList arrayList2 = oh7Var2.f;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((nh7) obj2).y.clear();
                    }
                } else {
                    ArrayList arrayList3 = dg2Var.W5.C2;
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        while (i < size3) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ((nh7) obj3).y.clear();
                        }
                    }
                }
                dg2Var.invalidate();
                break;
            case 8:
                dg2Var.getMessageObject().C.N0 = true;
                dg2Var.sc.clear();
                dg2Var.invalidate();
                break;
            case 9:
                wf2 wf2Var2 = dg2Var.rb;
                if (wf2Var2 != null) {
                    wf2Var2.z0(dg2Var, false);
                    break;
                }
                break;
            case 10:
                dg2Var.jb.setState(new int[0]);
                dg2Var.invalidate();
                break;
            case 11:
                dg2Var.post(new lf2(dg2Var, (byte) 7));
                break;
            case 12:
                wf2 wf2Var3 = dg2Var.rb;
                if (wf2Var3 != null) {
                    wf2Var3.W0(dg2Var);
                    break;
                }
                break;
            case 13:
                int i3 = gi9.v;
                if (dg2Var != null) {
                    dg2Var.invalidate();
                }
                if (dg2Var.getParent() instanceof View) {
                    ((View) dg2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                int i4 = gi9.v;
                if (dg2Var != null) {
                    dg2Var.invalidate();
                }
                if (dg2Var.getParent() instanceof View) {
                    ((View) dg2Var.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
