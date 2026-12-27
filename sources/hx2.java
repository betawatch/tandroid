// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hx2 extends f6f {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hx2(String str, z5f z5fVar, int i, byte b) {
        super(str, z5fVar, i);
        this.b = b;
    }

    @Override // f6f
    public final void a() {
        byte b = this.b;
        z5f z5fVar = this.a;
        switch (b) {
            case 0:
                try {
                    z5fVar.b();
                    break;
                } catch (a6f e) {
                    mq4 mq4Var = z5fVar.d;
                    mq4Var.d(e);
                    ArrayList arrayList = (ArrayList) mq4Var.q();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        qf5 qf5Var = (qf5) obj;
                        try {
                            try {
                                an.h3(new n27((Object) qf5Var.c, mq4Var.b, qf5Var.a, (Object) "connect error: ".concat(rf5.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            qf5Var.getClass();
                        }
                    }
                    return;
                }
            default:
                z5fVar.d();
                break;
        }
    }
}
