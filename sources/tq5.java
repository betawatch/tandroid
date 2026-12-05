// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tq5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ tq5(int i, String str, boolean z) {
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
                rt7.f(i).k(rt7.X1, str, Boolean.valueOf(z));
                break;
            default:
                q8d q8dVar = (q8d) t8d.a.get(str);
                if (q8dVar != null && q8dVar.v != null) {
                    if (!t8d.g.contains(q8dVar)) {
                        q8dVar.M = i;
                        q8dVar.N = z;
                        ArrayList arrayList = t8d.f;
                        arrayList.remove(q8dVar);
                        arrayList.add(q8dVar);
                        t8d.o();
                        break;
                    } else {
                        q8dVar.M = i;
                        q8dVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ tq5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
