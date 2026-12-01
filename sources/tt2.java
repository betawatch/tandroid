// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class tt2 extends o4d {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tt2(String str, i4d i4dVar, int i, byte b) {
        super(str, i4dVar, i);
        this.b = b;
    }

    @Override // o4d
    public final void a() {
        byte b = this.b;
        i4d i4dVar = this.a;
        switch (b) {
            case 0:
                try {
                    i4dVar.b();
                    break;
                } catch (j4d e) {
                    wj4 wj4Var = i4dVar.d;
                    wj4Var.f(e);
                    ArrayList arrayList = (ArrayList) wj4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        r65 r65Var = (r65) obj;
                        try {
                            try {
                                gl.d3(new ls6((Object) r65Var.c, wj4Var.b, r65Var.a, (Object) "connect error: ".concat(s65.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            r65Var.getClass();
                        }
                    }
                    return;
                }
            default:
                i4dVar.d();
                break;
        }
    }
}
