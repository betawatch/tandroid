// default package

import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class oea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tga b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ db7 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ fga f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ fga n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ oea(tga tgaVar, TLObject tLObject, db7 db7Var, String str, fga fgaVar, boolean z, fga fgaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = tgaVar;
        this.c = tLObject;
        this.d = db7Var;
        this.e = str;
        this.f = fgaVar;
        this.h = z;
        this.n = fgaVar2;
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
