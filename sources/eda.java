// default package

import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class eda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ifa b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ ca7 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ uea f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ uea n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ eda(ifa ifaVar, TLObject tLObject, ca7 ca7Var, String str, uea ueaVar, boolean z, uea ueaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = ifaVar;
        this.c = tLObject;
        this.d = ca7Var;
        this.e = str;
        this.f = ueaVar;
        this.h = z;
        this.n = ueaVar2;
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
