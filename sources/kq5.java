// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kq5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ kq5(int i, String str, boolean z) {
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
                ds7.f(i).k(ds7.V1, str, Boolean.valueOf(z));
                break;
            default:
                x6d x6dVar = (x6d) b7d.a.get(str);
                if (x6dVar != null && x6dVar.v != null) {
                    if (!b7d.g.contains(x6dVar)) {
                        x6dVar.M = i;
                        x6dVar.N = z;
                        ArrayList arrayList = b7d.f;
                        arrayList.remove(x6dVar);
                        arrayList.add(x6dVar);
                        b7d.o();
                        break;
                    } else {
                        x6dVar.M = i;
                        x6dVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ kq5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
