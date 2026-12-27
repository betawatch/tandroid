// default package

import java.util.HashMap;
import org.telegram.tgnet.TLMethod;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class nma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xoa b;
    public final /* synthetic */ TLMethod c;
    public final /* synthetic */ hh7 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ joa f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ joa n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ nma(xoa xoaVar, TLMethod tLMethod, hh7 hh7Var, String str, joa joaVar, boolean z, joa joaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = xoaVar;
        this.c = tLMethod;
        this.d = hh7Var;
        this.e = str;
        this.f = joaVar;
        this.h = z;
        this.n = joaVar2;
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
