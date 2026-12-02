// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class jc3 implements n94 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final t07 f = new t07(new jb3((byte) 12));
    public static final t07 h = new t07(new jb3((byte) 13));
    public de9 a;
    public mof b = new mof(17);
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
                arrayList.add(new kb(1));
                break;
            case 3:
                arrayList.add(new pj(1));
                break;
            case 4:
                k94 I = f.I(0);
                if (I == null) {
                    arrayList.add(new cm4());
                    break;
                } else {
                    arrayList.add(I);
                    break;
                }
            case 5:
                arrayList.add(new fp4());
                break;
            case 6:
                arrayList.add(new ap6(this.b, 0));
                break;
            case 7:
                arrayList.add(new dl7(1));
                break;
            case 8:
                mof mofVar = this.b;
                int g = 512 | ft4.g(3);
                mr5 mr5Var = or5.b;
                arrayList.add(new ft4(mofVar, g, null, de9.e, null));
                arrayList.add(new ll7(this.b, or7.p2));
                break;
            case 9:
                arrayList.add(new pv7());
                break;
            case 10:
                arrayList.add(new l29());
                break;
            case 11:
                if (this.a == null) {
                    mr5 mr5Var2 = or5.b;
                    this.a = de9.e;
                }
                arrayList.add(new obc(1, 0, this.b, new zxb(0L), new dd(0, this.a, (byte) 6)));
                break;
            case 12:
                x1d x1dVar = new x1d();
                x1dVar.c = (byte) 0;
                x1dVar.d = -1L;
                x1dVar.f = -1;
                x1dVar.g = -1L;
                arrayList.add(x1dVar);
                break;
            case 14:
                arrayList.add(new wi5(this.c ? 1 : 0, (byte) 1));
                break;
            case 15:
                k94 I2 = h.I(new Object[0]);
                if (I2 != null) {
                    arrayList.add(I2);
                    break;
                }
                break;
            case 16:
                arrayList.add(new cd0(0, this.b));
                break;
            case 17:
                arrayList.add(new km0((byte) 1));
                break;
            case 18:
                arrayList.add(new fd0((byte) 1));
                break;
            case 19:
                arrayList.add(new km0((byte) 0));
                break;
            case 20:
                arrayList.add(new wi5(this.d ? 1 : 0, (byte) 0));
                break;
            case 21:
                arrayList.add(new fd0((byte) 0));
                break;
        }
    }

    @Override // n94
    public final synchronized k94[] f(Uri uri, Map map) {
        ArrayList arrayList;
        int[] iArr = e;
        arrayList = new ArrayList(21);
        List list = (List) map.get("Content-Type");
        int a = dre.a((list == null || list.isEmpty()) ? null : (String) list.get(0));
        if (a != -1) {
            a(a, arrayList);
        }
        int b = dre.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (k94[]) arrayList.toArray(new k94[0]);
    }
}
