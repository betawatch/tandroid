// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dt5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ dt5(int i, String str, boolean z) {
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
                uv7.f(i).k(uv7.X1, str, Boolean.valueOf(z));
                break;
            default:
                obd obdVar = (obd) rbd.a.get(str);
                if (obdVar != null && obdVar.v != null) {
                    if (!rbd.g.contains(obdVar)) {
                        obdVar.M = i;
                        obdVar.N = z;
                        ArrayList arrayList = rbd.f;
                        arrayList.remove(obdVar);
                        arrayList.add(obdVar);
                        rbd.o();
                        break;
                    } else {
                        obdVar.M = i;
                        obdVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ dt5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
