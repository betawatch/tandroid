// default package

import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class f8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jaa b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ s67 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ v9a f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ v9a n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ f8a(jaa jaaVar, TLObject tLObject, s67 s67Var, String str, v9a v9aVar, boolean z, v9a v9aVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = jaaVar;
        this.c = tLObject;
        this.d = s67Var;
        this.e = str;
        this.f = v9aVar;
        this.h = z;
        this.n = v9aVar2;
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
