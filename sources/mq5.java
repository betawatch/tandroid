// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mq5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ mq5(int i, String str, boolean z) {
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
                es7.f(i).k(es7.V1, str, Boolean.valueOf(z));
                break;
            default:
                z6d z6dVar = (z6d) c7d.a.get(str);
                if (z6dVar != null && z6dVar.v != null) {
                    if (!c7d.g.contains(z6dVar)) {
                        z6dVar.M = i;
                        z6dVar.N = z;
                        ArrayList arrayList = c7d.f;
                        arrayList.remove(z6dVar);
                        arrayList.add(z6dVar);
                        c7d.o();
                        break;
                    } else {
                        z6dVar.M = i;
                        z6dVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ mq5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
