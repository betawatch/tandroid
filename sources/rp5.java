// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rp5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ rp5(int i, String str, boolean z) {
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
                nr7.f(i).k(nr7.V1, str, Boolean.valueOf(z));
                break;
            default:
                z5d z5dVar = (z5d) d6d.a.get(str);
                if (z5dVar != null && z5dVar.v != null) {
                    if (!d6d.g.contains(z5dVar)) {
                        z5dVar.M = i;
                        z5dVar.N = z;
                        ArrayList arrayList = d6d.f;
                        arrayList.remove(z5dVar);
                        arrayList.add(z5dVar);
                        d6d.o();
                        break;
                    } else {
                        z5dVar.M = i;
                        z5dVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ rp5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
