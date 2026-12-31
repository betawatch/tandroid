// default package

import java.util.HashMap;
import org.telegram.tgnet.TLMethod;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class baa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hba b;
    public final /* synthetic */ TLMethod c;
    public final /* synthetic */ z77 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ waa f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ waa n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ baa(hba hbaVar, TLMethod tLMethod, z77 z77Var, String str, waa waaVar, boolean z, waa waaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = hbaVar;
        this.c = tLMethod;
        this.d = z77Var;
        this.e = str;
        this.f = waaVar;
        this.h = z;
        this.n = waaVar2;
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
