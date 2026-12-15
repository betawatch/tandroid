// default package

import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class lea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qga b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ ab7 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ cga f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ cga n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ lea(qga qgaVar, TLObject tLObject, ab7 ab7Var, String str, cga cgaVar, boolean z, cga cgaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = qgaVar;
        this.c = tLObject;
        this.d = ab7Var;
        this.e = str;
        this.f = cgaVar;
        this.h = z;
        this.n = cgaVar2;
        this.r = obj;
        this.s = hashMap;
        this.w = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.N(this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w);
                break;
            case 1:
                this.b.N(this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w);
                break;
            default:
                this.b.N(this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w);
                break;
        }
    }
}
