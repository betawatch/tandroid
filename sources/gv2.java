// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class gv2 extends z9d {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gv2(String str, t9d t9dVar, int i, byte b) {
        super(str, t9dVar, i);
        this.b = b;
    }

    @Override // z9d
    public final void a() {
        byte b = this.b;
        t9d t9dVar = this.a;
        switch (b) {
            case 0:
                try {
                    t9dVar.b();
                    break;
                } catch (u9d e) {
                    vl4 vl4Var = t9dVar.d;
                    vl4Var.d(e);
                    ArrayList arrayList = (ArrayList) vl4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        x95 x95Var = (x95) obj;
                        try {
                            try {
                                bm.f3(new mv6((Object) x95Var.c, vl4Var.b, x95Var.a, (Object) "connect error: ".concat(y95.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            x95Var.getClass();
                        }
                    }
                    return;
                }
            default:
                t9dVar.d();
                break;
        }
    }
}
