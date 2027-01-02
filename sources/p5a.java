// default package

import java.util.HashMap;
import org.telegram.tgnet.TLMethod;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class p5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u6a b;
    public final /* synthetic */ TLMethod c;
    public final /* synthetic */ n57 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ k6a f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ k6a n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ p5a(u6a u6aVar, TLMethod tLMethod, n57 n57Var, String str, k6a k6aVar, boolean z, k6a k6aVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = u6aVar;
        this.c = tLMethod;
        this.d = n57Var;
        this.e = str;
        this.f = k6aVar;
        this.h = z;
        this.n = k6aVar2;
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
