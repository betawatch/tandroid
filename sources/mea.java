// default package

import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class mea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rga b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ bb7 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ dga f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ dga n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ mea(rga rgaVar, TLObject tLObject, bb7 bb7Var, String str, dga dgaVar, boolean z, dga dgaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = rgaVar;
        this.c = tLObject;
        this.d = bb7Var;
        this.e = str;
        this.f = dgaVar;
        this.h = z;
        this.n = dgaVar2;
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
