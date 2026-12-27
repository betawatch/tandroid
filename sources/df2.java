// default package

import android.R;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class df2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vf2 b;

    public /* synthetic */ df2(vf2 vf2Var, byte b) {
        this.a = b;
        this.b = vf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        vf2 vf2Var = this.b;
        switch (b) {
            case 0:
                vf2Var.z2();
                break;
            case 1:
                if (vf2Var.A4.a <= 0) {
                    boolean z = vf2Var.R.p;
                    break;
                }
                break;
            case 2:
                vf2Var.x3();
                break;
            case 3:
                ez8 ez8Var = vf2Var.w;
                ez8Var.a(vf2Var.wc);
                ez8Var.a(vf2Var.xc);
                vf2Var.x3();
                hh7 hh7Var = vf2Var.W5;
                if (hh7Var != null) {
                    hh7Var.o0(null);
                    hh7 hh7Var2 = vf2Var.W5;
                    if (hh7Var2.z != null) {
                        hh7Var2.z = null;
                        hh7Var2.l0();
                    }
                    of2 of2Var = vf2Var.rb;
                    if (of2Var != null) {
                        of2Var.A0(vf2Var, true);
                        break;
                    }
                }
                break;
            case 4:
                if (vf2Var.m8 && !vf2Var.n8 && vf2Var.o8) {
                    vf2Var.n8 = true;
                    vf2Var.jb.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                    break;
                }
                break;
            case 5:
                vf2Var.jb.setState(new int[0]);
                vf2Var.invalidate();
                break;
            case 6:
                vf2Var.invalidate();
                break;
            case 7:
                vf2Var.V5 = false;
                vf2Var.getMessageObject().N0 = true;
                fh7 fh7Var = vf2Var.w3;
                if (fh7Var != null) {
                    ArrayList arrayList = fh7Var.f;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((eh7) obj).y.clear();
                    }
                }
                fh7 fh7Var2 = vf2Var.s3;
                if (fh7Var2 != null) {
                    ArrayList arrayList2 = fh7Var2.f;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((eh7) obj2).y.clear();
                    }
                } else {
                    ArrayList arrayList3 = vf2Var.W5.C2;
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        while (i < size3) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ((eh7) obj3).y.clear();
                        }
                    }
                }
                vf2Var.invalidate();
                break;
            case 8:
                vf2Var.getMessageObject().C.N0 = true;
                vf2Var.sc.clear();
                vf2Var.invalidate();
                break;
            case 9:
                of2 of2Var2 = vf2Var.rb;
                if (of2Var2 != null) {
                    of2Var2.A0(vf2Var, false);
                    break;
                }
                break;
            case 10:
                vf2Var.jb.setState(new int[0]);
                vf2Var.invalidate();
                break;
            case 11:
                vf2Var.post(new df2(vf2Var, (byte) 7));
                break;
            case 12:
                of2 of2Var3 = vf2Var.rb;
                if (of2Var3 != null) {
                    of2Var3.Y0(vf2Var);
                    break;
                }
                break;
            case 13:
                int i3 = bi9.v;
                if (vf2Var != null) {
                    vf2Var.invalidate();
                }
                if (vf2Var.getParent() instanceof View) {
                    ((View) vf2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                int i4 = bi9.v;
                if (vf2Var != null) {
                    vf2Var.invalidate();
                }
                if (vf2Var.getParent() instanceof View) {
                    ((View) vf2Var.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
