// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fz5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ fz5(int i, String str, boolean z) {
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
                j38.f(i).k(j38.X1, str, Boolean.valueOf(z));
                break;
            default:
                lod lodVar = (lod) ood.a.get(str);
                if (lodVar != null && lodVar.v != null) {
                    if (!ood.g.contains(lodVar)) {
                        lodVar.M = i;
                        lodVar.N = z;
                        ArrayList arrayList = ood.f;
                        arrayList.remove(lodVar);
                        arrayList.add(lodVar);
                        ood.o();
                        break;
                    } else {
                        lodVar.M = i;
                        lodVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ fz5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
