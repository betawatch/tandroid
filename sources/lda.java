// default package

import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class lda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfa b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ pa7 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ cfa f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ cfa n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ lda(qfa qfaVar, TLObject tLObject, pa7 pa7Var, String str, cfa cfaVar, boolean z, cfa cfaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = qfaVar;
        this.c = tLObject;
        this.d = pa7Var;
        this.e = str;
        this.f = cfaVar;
        this.h = z;
        this.n = cfaVar2;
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
