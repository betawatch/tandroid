// default package

import java.util.HashMap;
import org.telegram.tgnet.TLMethod;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class lda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vfa b;
    public final /* synthetic */ TLMethod c;
    public final /* synthetic */ xa7 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ hfa f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ hfa n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ lda(vfa vfaVar, TLMethod tLMethod, xa7 xa7Var, String str, hfa hfaVar, boolean z, hfa hfaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = vfaVar;
        this.c = tLMethod;
        this.d = xa7Var;
        this.e = str;
        this.f = hfaVar;
        this.h = z;
        this.n = hfaVar2;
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
