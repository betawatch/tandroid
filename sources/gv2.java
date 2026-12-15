// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gv2 extends bad {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gv2(String str, v9d v9dVar, int i, byte b) {
        super(str, v9dVar, i);
        this.b = b;
    }

    @Override // bad
    public final void a() {
        byte b = this.b;
        v9d v9dVar = this.a;
        switch (b) {
            case 0:
                try {
                    v9dVar.b();
                    break;
                } catch (w9d e) {
                    wl4 wl4Var = v9dVar.d;
                    wl4Var.d(e);
                    ArrayList arrayList = (ArrayList) wl4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        y95 y95Var = (y95) obj;
                        try {
                            try {
                                bm.f3(new nv6((Object) y95Var.c, wl4Var.b, y95Var.a, (Object) "connect error: ".concat(z95.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            y95Var.getClass();
                        }
                    }
                    return;
                }
            default:
                v9dVar.d();
                break;
        }
    }
}
