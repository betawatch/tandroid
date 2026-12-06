// default package

import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class rca implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vea b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ k97 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ hea f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ hea n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ rca(vea veaVar, TLObject tLObject, k97 k97Var, String str, hea heaVar, boolean z, hea heaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = veaVar;
        this.c = tLObject;
        this.d = k97Var;
        this.e = str;
        this.f = heaVar;
        this.h = z;
        this.n = heaVar2;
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
