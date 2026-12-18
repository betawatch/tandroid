// default package

import android.R;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class le2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bf2 b;

    public /* synthetic */ le2(bf2 bf2Var, byte b) {
        this.a = b;
        this.b = bf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        bf2 bf2Var = this.b;
        switch (b) {
            case 0:
                bf2Var.t2();
                break;
            case 1:
                if (bf2Var.A4.a <= 0) {
                    boolean z = bf2Var.R.p;
                    break;
                }
                break;
            case 2:
                bf2Var.o3();
                break;
            case 3:
                kf8 kf8Var = bf2Var.w;
                kf8Var.z(bf2Var.wc);
                kf8Var.z(bf2Var.xc);
                bf2Var.o3();
                ug7 ug7Var = bf2Var.W5;
                if (ug7Var != null) {
                    ug7Var.n0(null);
                    ug7 ug7Var2 = bf2Var.W5;
                    if (ug7Var2.z != null) {
                        ug7Var2.z = null;
                        ug7Var2.k0();
                    }
                    ve2 ve2Var = bf2Var.rb;
                    if (ve2Var != null) {
                        ve2Var.B0(bf2Var, true);
                        break;
                    }
                }
                break;
            case 4:
                if (bf2Var.m8 && !bf2Var.n8 && bf2Var.o8) {
                    bf2Var.n8 = true;
                    bf2Var.jb.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                    break;
                }
                break;
            case 5:
                bf2Var.jb.setState(new int[0]);
                bf2Var.invalidate();
                break;
            case 6:
                bf2Var.invalidate();
                break;
            case 7:
                bf2Var.V5 = false;
                bf2Var.getMessageObject().N0 = true;
                sg7 sg7Var = bf2Var.w3;
                if (sg7Var != null) {
                    ArrayList arrayList = sg7Var.f;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((rg7) obj).y.clear();
                    }
                }
                sg7 sg7Var2 = bf2Var.s3;
                if (sg7Var2 != null) {
                    ArrayList arrayList2 = sg7Var2.f;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((rg7) obj2).y.clear();
                    }
                } else {
                    ArrayList arrayList3 = bf2Var.W5.B2;
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        while (i < size3) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ((rg7) obj3).y.clear();
                        }
                    }
                }
                bf2Var.invalidate();
                break;
            case 8:
                bf2Var.getMessageObject().C.N0 = true;
                bf2Var.sc.clear();
                bf2Var.invalidate();
                break;
            case 9:
                ve2 ve2Var2 = bf2Var.rb;
                if (ve2Var2 != null) {
                    ve2Var2.B0(bf2Var, false);
                    break;
                }
                break;
            case 10:
                bf2Var.jb.setState(new int[0]);
                bf2Var.invalidate();
                break;
            case 11:
                bf2Var.post(new le2(bf2Var, (byte) 7));
                break;
            case 12:
                ve2 ve2Var3 = bf2Var.rb;
                if (ve2Var3 != null) {
                    ve2Var3.Y0(bf2Var);
                    break;
                }
                break;
            case 13:
                int i3 = mh9.v;
                if (bf2Var != null) {
                    bf2Var.invalidate();
                }
                if (bf2Var.getParent() instanceof View) {
                    ((View) bf2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                int i4 = mh9.v;
                if (bf2Var != null) {
                    bf2Var.invalidate();
                }
                if (bf2Var.getParent() instanceof View) {
                    ((View) bf2Var.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
