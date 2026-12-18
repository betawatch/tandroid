// default package

import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class jma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ noa b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ ug7 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ zna f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ zna n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ jma(noa noaVar, TLObject tLObject, ug7 ug7Var, String str, zna znaVar, boolean z, zna znaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = noaVar;
        this.c = tLObject;
        this.d = ug7Var;
        this.e = str;
        this.f = znaVar;
        this.h = z;
        this.n = znaVar2;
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
