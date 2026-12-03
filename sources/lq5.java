// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class lq5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ lq5(int i, String str, boolean z) {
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
                y6d y6dVar = (y6d) c7d.a.get(str);
                if (y6dVar != null && y6dVar.v != null) {
                    if (!c7d.g.contains(y6dVar)) {
                        y6dVar.M = i;
                        y6dVar.N = z;
                        ArrayList arrayList = c7d.f;
                        arrayList.remove(y6dVar);
                        arrayList.add(y6dVar);
                        c7d.o();
                        break;
                    } else {
                        y6dVar.M = i;
                        y6dVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ lq5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
