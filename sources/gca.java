// default package

import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class gca implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kea b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ e97 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ wda f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ wda n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ gca(kea keaVar, TLObject tLObject, e97 e97Var, String str, wda wdaVar, boolean z, wda wdaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = keaVar;
        this.c = tLObject;
        this.d = e97Var;
        this.e = str;
        this.f = wdaVar;
        this.h = z;
        this.n = wdaVar2;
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
