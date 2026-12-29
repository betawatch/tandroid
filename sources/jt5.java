// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jt5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ jt5(int i, String str, boolean z) {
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
                ex7.f(i).k(ex7.X1, str, Boolean.valueOf(z));
                break;
            default:
                w1g w1gVar = (w1g) z1g.a.get(str);
                if (w1gVar != null && w1gVar.v != null) {
                    if (!z1g.g.contains(w1gVar)) {
                        w1gVar.M = i;
                        w1gVar.N = z;
                        ArrayList arrayList = z1g.f;
                        arrayList.remove(w1gVar);
                        arrayList.add(w1gVar);
                        z1g.o();
                        break;
                    } else {
                        w1gVar.M = i;
                        w1gVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ jt5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
