// default package

import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class f9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kba b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ a77 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ vaa f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ vaa n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ f9a(kba kbaVar, TLObject tLObject, a77 a77Var, String str, vaa vaaVar, boolean z, vaa vaaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = kbaVar;
        this.c = tLObject;
        this.d = a77Var;
        this.e = str;
        this.f = vaaVar;
        this.h = z;
        this.n = vaaVar2;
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
