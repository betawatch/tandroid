// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class at5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ at5(int i, String str, boolean z) {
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
                rv7.f(i).k(rv7.X1, str, Boolean.valueOf(z));
                break;
            default:
                kbd kbdVar = (kbd) nbd.a.get(str);
                if (kbdVar != null && kbdVar.v != null) {
                    if (!nbd.g.contains(kbdVar)) {
                        kbdVar.M = i;
                        kbdVar.N = z;
                        ArrayList arrayList = nbd.f;
                        arrayList.remove(kbdVar);
                        arrayList.add(kbdVar);
                        nbd.o();
                        break;
                    } else {
                        kbdVar.M = i;
                        kbdVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ at5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
