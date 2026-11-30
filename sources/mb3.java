// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class mb3 implements q84 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final th2 f = new th2(new ma3((byte) 10));
    public static final th2 h = new th2(new ma3((byte) 11));
    public rb9 a;
    public rlf b = new rlf(17);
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
                n84 s = f.s(0);
                if (s == null) {
                    arrayList.add(new al4());
                    break;
                } else {
                    arrayList.add(s);
                    break;
                }
            case 5:
                arrayList.add(new eo4());
                break;
            case 6:
                arrayList.add(new an6(this.b, 0));
                break;
            case 7:
                arrayList.add(new aj7(1));
                break;
            case 8:
                rlf rlfVar = this.b;
                int g = 512 | es4.g(3);
                mp5 mp5Var = op5.b;
                arrayList.add(new es4(rlfVar, g, null, rb9.e, null));
                arrayList.add(new ij7(this.b, ep7.p2));
                break;
            case 9:
                arrayList.add(new ct7());
                break;
            case 10:
                arrayList.add(new yz8());
                break;
            case 11:
                if (this.a == null) {
                    mp5 mp5Var2 = op5.b;
                    this.a = rb9.e;
                }
                arrayList.add(new z8c(1, 0, this.b, new kvb(0L), new dd(0, this.a, (byte) 6)));
                break;
            case 12:
                czc czcVar = new czc();
                czcVar.c = (byte) 0;
                czcVar.d = -1L;
                czcVar.f = -1;
                czcVar.g = -1L;
                arrayList.add(czcVar);
                break;
            case 14:
                arrayList.add(new vg5(this.c ? 1 : 0, (byte) 1));
                break;
            case 15:
                n84 s2 = h.s(new Object[0]);
                if (s2 != null) {
                    arrayList.add(s2);
                    break;
                }
                break;
            case 16:
                arrayList.add(new sc0(0, this.b));
                break;
            case 17:
                arrayList.add(new zl0((byte) 1));
                break;
            case 18:
                arrayList.add(new vc0((byte) 1));
                break;
            case 19:
                arrayList.add(new zl0((byte) 0));
                break;
            case 20:
                arrayList.add(new vg5(this.d ? 1 : 0, (byte) 0));
                break;
            case 21:
                arrayList.add(new vc0((byte) 0));
                break;
        }
    }

    @Override // q84
    public final synchronized n84[] f(Uri uri, Map map) {
        ArrayList arrayList;
        int[] iArr = e;
        arrayList = new ArrayList(21);
        List list = (List) map.get("Content-Type");
        int a = wne.a((list == null || list.isEmpty()) ? null : (String) list.get(0));
        if (a != -1) {
            a(a, arrayList);
        }
        int b = wne.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (n84[]) arrayList.toArray(new n84[0]);
    }
}
