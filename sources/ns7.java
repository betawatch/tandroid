// default package

import java.util.HashSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ns7 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ss7 b;

    public /* synthetic */ ns7(ss7 ss7Var, byte b) {
        this.a = b;
        this.b = ss7Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        ss7 ss7Var = this.b;
        switch (b) {
            case 0:
                ss7Var.f0((HashSet) obj);
                break;
            case 1:
                ss7Var.l0((String) obj);
                break;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = ss7Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                ss7Var.d0();
                break;
            case 3:
                ss7Var.g0((String) obj);
                break;
            case 4:
                ss7Var.h0((String) obj);
                break;
            default:
                ss7Var.f = true;
                ss7Var.I = ((Integer) obj).intValue();
                break;
        }
    }
}
