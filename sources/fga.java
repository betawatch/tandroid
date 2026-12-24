// default package

import java.util.HashMap;
import org.telegram.tgnet.TLMethod;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class fga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pia b;
    public final /* synthetic */ TLMethod c;
    public final /* synthetic */ fc7 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ bia f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ bia n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ fga(pia piaVar, TLMethod tLMethod, fc7 fc7Var, String str, bia biaVar, boolean z, bia biaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = piaVar;
        this.c = tLMethod;
        this.d = fc7Var;
        this.e = str;
        this.f = biaVar;
        this.h = z;
        this.n = biaVar2;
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
