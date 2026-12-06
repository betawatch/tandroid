// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ar5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ar5(int i, String str, boolean z) {
        this.c = i;
        this.b = str;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        int i = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                yt7.f(i).k(yt7.X1, str, Boolean.valueOf(z));
                break;
            default:
                w8d w8dVar = (w8d) z8d.a.get(str);
                if (w8dVar != null && w8dVar.v != null) {
                    if (!z8d.g.contains(w8dVar)) {
                        w8dVar.M = i;
                        w8dVar.N = z;
                        ArrayList arrayList = z8d.f;
                        arrayList.remove(w8dVar);
                        arrayList.add(w8dVar);
                        z8d.o();
                        break;
                    } else {
                        w8dVar.M = i;
                        w8dVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ar5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
