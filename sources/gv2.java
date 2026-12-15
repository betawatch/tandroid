// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gv2 extends dad {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gv2(String str, x9d x9dVar, int i, byte b) {
        super(str, x9dVar, i);
        this.b = b;
    }

    @Override // dad
    public final void a() {
        byte b = this.b;
        x9d x9dVar = this.a;
        switch (b) {
            case 0:
                try {
                    x9dVar.b();
                    break;
                } catch (y9d e) {
                    wl4 wl4Var = x9dVar.d;
                    wl4Var.d(e);
                    ArrayList arrayList = (ArrayList) wl4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        aa5 aa5Var = (aa5) obj;
                        try {
                            try {
                                bm.f3(new pv6((Object) aa5Var.c, wl4Var.b, aa5Var.a, (Object) "connect error: ".concat(ba5.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            aa5Var.getClass();
                        }
                    }
                    return;
                }
            default:
                x9dVar.d();
                break;
        }
    }
}
