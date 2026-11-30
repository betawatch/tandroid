// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class at2 extends l3d {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ at2(String str, f3d f3dVar, int i, byte b) {
        super(str, f3dVar, i);
        this.b = b;
    }

    @Override // l3d
    public final void a() {
        byte b = this.b;
        f3d f3dVar = this.a;
        switch (b) {
            case 0:
                try {
                    f3dVar.b();
                    break;
                } catch (g3d e) {
                    zi4 zi4Var = f3dVar.d;
                    zi4Var.d(e);
                    ArrayList arrayList = (ArrayList) zi4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        t55 t55Var = (t55) obj;
                        try {
                            try {
                                hl.d3(new nr6((Object) t55Var.c, zi4Var.b, t55Var.a, (Object) "connect error: ".concat(u55.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            t55Var.getClass();
                        }
                    }
                    return;
                }
            default:
                f3dVar.d();
                break;
        }
    }
}
