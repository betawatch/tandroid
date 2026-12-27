// default package

import java.util.HashMap;
import org.telegram.tgnet.TLMethod;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class nna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wpa b;
    public final /* synthetic */ TLMethod c;
    public final /* synthetic */ vh7 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ ipa f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ ipa n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ nna(wpa wpaVar, TLMethod tLMethod, vh7 vh7Var, String str, ipa ipaVar, boolean z, ipa ipaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = wpaVar;
        this.c = tLMethod;
        this.d = vh7Var;
        this.e = str;
        this.f = ipaVar;
        this.h = z;
        this.n = ipaVar2;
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
