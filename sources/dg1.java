// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class dg1 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ dg1(fg1 fg1Var, String str, int i, boolean z, a4d a4dVar, boolean z2) {
        this.f = fg1Var;
        this.d = str;
        this.b = i;
        this.c = z;
        this.g = a4dVar;
        this.e = z2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                nm.h3(new eg1((fg1) obj2, this.d, tLObject, this.b, this.c, tL_error, (a4d) obj, this.e));
                break;
            default:
                nm.h3(new zt7((xu7) obj2, tLObject, (tu7) obj, this.b, this.c, this.d, this.e));
                break;
        }
    }

    public /* synthetic */ dg1(xu7 xu7Var, tu7 tu7Var, int i, boolean z, String str, boolean z2) {
        this.f = xu7Var;
        this.g = tu7Var;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = z2;
    }
}
