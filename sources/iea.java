// default package

import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class iea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nga b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ xa7 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ zfa f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ zfa n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ iea(nga ngaVar, TLObject tLObject, xa7 xa7Var, String str, zfa zfaVar, boolean z, zfa zfaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = ngaVar;
        this.c = tLObject;
        this.d = xa7Var;
        this.e = str;
        this.f = zfaVar;
        this.h = z;
        this.n = zfaVar2;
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
