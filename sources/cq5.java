// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class cq5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ cq5(int i, String str, boolean z) {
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
                ws7.f(i).k(ws7.X1, str, Boolean.valueOf(z));
                break;
            default:
                n9g n9gVar = (n9g) q9g.a.get(str);
                if (n9gVar != null && n9gVar.v != null) {
                    if (!q9g.g.contains(n9gVar)) {
                        n9gVar.M = i;
                        n9gVar.N = z;
                        ArrayList arrayList = q9g.f;
                        arrayList.remove(n9gVar);
                        arrayList.add(n9gVar);
                        q9g.o();
                        break;
                    } else {
                        n9gVar.M = i;
                        n9gVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ cq5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
