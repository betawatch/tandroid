// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qp5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ qp5(int i, String str, boolean z) {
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
                or7.f(i).k(or7.V1, str, Boolean.valueOf(z));
                break;
            default:
                b6d b6dVar = (b6d) e6d.a.get(str);
                if (b6dVar != null && b6dVar.v != null) {
                    if (!e6d.g.contains(b6dVar)) {
                        b6dVar.M = i;
                        b6dVar.N = z;
                        ArrayList arrayList = e6d.f;
                        arrayList.remove(b6dVar);
                        arrayList.add(b6dVar);
                        e6d.o();
                        break;
                    } else {
                        b6dVar.M = i;
                        b6dVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ qp5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
