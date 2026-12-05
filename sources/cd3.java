// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class cd3 implements ha4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final y17 f = new y17(new cc3((byte) 12));
    public static final y17 h = new y17(new cc3((byte) 13));
    public yf9 a;
    public arf b = new arf(17);
    public boolean c;
    public boolean d;

    public final void a(int i, ArrayList arrayList) {
        switch (i) {
            case 0:
                arrayList.add(new f4());
                break;
            case 1:
                arrayList.add(new h4());
                break;
            case 2:
                arrayList.add(new lb(1));
                break;
            case 3:
                arrayList.add(new yj(1));
                break;
            case 4:
                ea4 I = f.I(0);
                if (I == null) {
                    arrayList.add(new gn4());
                    break;
                } else {
                    arrayList.add(I);
                    break;
                }
            case 5:
                arrayList.add(new iq4());
                break;
            case 6:
                arrayList.add(new fq6(this.b, 0));
                break;
            case 7:
                arrayList.add(new em7(1));
                break;
            case 8:
                arf arfVar = this.b;
                int g = 512 | iu4.g(3);
                ps5 ps5Var = rs5.b;
                arrayList.add(new iu4(arfVar, g, null, yf9.e, null));
                arrayList.add(new mm7(this.b, rt7.p2));
                break;
            case 9:
                arrayList.add(new ox7());
                break;
            case 10:
                arrayList.add(new k49());
                break;
            case 11:
                if (this.a == null) {
                    ps5 ps5Var2 = rs5.b;
                    this.a = yf9.e;
                }
                arrayList.add(new wdc(1, 0, this.b, new h0c(0L), new md(0, this.a, (byte) 6)));
                break;
            case 12:
                l4d l4dVar = new l4d();
                l4dVar.c = (byte) 0;
                l4dVar.d = -1L;
                l4dVar.f = -1;
                l4dVar.g = -1L;
                arrayList.add(l4dVar);
                break;
            case 14:
                arrayList.add(new ak5(this.c ? 1 : 0, (byte) 1));
                break;
            case 15:
                ea4 I2 = h.I(new Object[0]);
                if (I2 != null) {
                    arrayList.add(I2);
                    break;
                }
                break;
            case 16:
                arrayList.add(new qd0(0, this.b));
                break;
            case 17:
                arrayList.add(new xm0((byte) 1));
                break;
            case 18:
                arrayList.add(new td0((byte) 1));
                break;
            case 19:
                arrayList.add(new xm0((byte) 0));
                break;
            case 20:
                arrayList.add(new ak5(this.d ? 1 : 0, (byte) 0));
                break;
            case 21:
                arrayList.add(new td0((byte) 0));
                break;
        }
    }

    @Override // ha4
    public final synchronized ea4[] g(Uri uri, Map map) {
        ArrayList arrayList;
        int[] iArr = e;
        arrayList = new ArrayList(21);
        List list = (List) map.get("Content-Type");
        int a = rte.a((list == null || list.isEmpty()) ? null : (String) list.get(0));
        if (a != -1) {
            a(a, arrayList);
        }
        int b = rte.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (ea4[]) arrayList.toArray(new ea4[0]);
    }
}
