// default package

import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class jaa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oca b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ z77 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ aca f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ aca n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ jaa(oca ocaVar, TLObject tLObject, z77 z77Var, String str, aca acaVar, boolean z, aca acaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = ocaVar;
        this.c = tLObject;
        this.d = z77Var;
        this.e = str;
        this.f = acaVar;
        this.h = z;
        this.n = acaVar2;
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
