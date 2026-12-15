// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bt5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ bt5(int i, String str, boolean z) {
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
                sv7.f(i).k(sv7.X1, str, Boolean.valueOf(z));
                break;
            default:
                mbd mbdVar = (mbd) pbd.a.get(str);
                if (mbdVar != null && mbdVar.v != null) {
                    if (!pbd.g.contains(mbdVar)) {
                        mbdVar.M = i;
                        mbdVar.N = z;
                        ArrayList arrayList = pbd.f;
                        arrayList.remove(mbdVar);
                        arrayList.add(mbdVar);
                        pbd.o();
                        break;
                    } else {
                        mbdVar.M = i;
                        mbdVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ bt5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
