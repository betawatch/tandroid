// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class lu2 extends o5d {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lu2(String str, i5d i5dVar, int i, byte b) {
        super(str, i5dVar, i);
        this.b = b;
    }

    @Override // o5d
    public final void a() {
        byte b = this.b;
        i5d i5dVar = this.a;
        switch (b) {
            case 0:
                try {
                    i5dVar.b();
                    break;
                } catch (j5d e) {
                    qk4 qk4Var = i5dVar.d;
                    qk4Var.f(e);
                    ArrayList arrayList = (ArrayList) qk4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        l75 l75Var = (l75) obj;
                        try {
                            try {
                                ol.d3(new et6((Object) l75Var.c, qk4Var.b, l75Var.a, (Object) "connect error: ".concat(m75.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            l75Var.getClass();
                        }
                    }
                    return;
                }
            default:
                i5dVar.d();
                break;
        }
    }
}
