// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class n0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0a b;

    public /* synthetic */ n0a(p0a p0aVar, byte b) {
        this.a = b;
        this.b = p0aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p0a p0aVar = this.b;
        switch (b) {
            case 0:
                p0aVar.o = false;
                p0aVar.l = false;
                break;
            case 1:
                p0aVar.o = false;
                break;
            case 2:
                p0aVar.k();
                break;
            case 3:
                p0aVar.g(false);
                break;
            default:
                if (!p0aVar.o) {
                    p0aVar.o = true;
                    ArrayList arrayList = new ArrayList(p0aVar.j);
                    gk7 a0 = gk7.a0(p0aVar.a);
                    a0.a.b(new et9(p0aVar, a0, arrayList, (byte) 8));
                    break;
                }
                break;
        }
    }
}
