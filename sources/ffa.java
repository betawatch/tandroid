// default package

import java.util.HashMap;
import org.telegram.tgnet.TLMethod;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ffa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oha b;
    public final /* synthetic */ TLMethod c;
    public final /* synthetic */ dc7 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ aha f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ aha n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ ffa(oha ohaVar, TLMethod tLMethod, dc7 dc7Var, String str, aha ahaVar, boolean z, aha ahaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = ohaVar;
        this.c = tLMethod;
        this.d = dc7Var;
        this.e = str;
        this.f = ahaVar;
        this.h = z;
        this.n = ahaVar2;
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
