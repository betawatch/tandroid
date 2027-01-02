// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hw7 implements Runnable {
    public final /* synthetic */ cqa H;
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ kxc c;
    public final /* synthetic */ long d;
    public final /* synthetic */ ave e;
    public final /* synthetic */ xjf f;
    public final /* synthetic */ d41 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ h1d r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ Runnable w;
    public final /* synthetic */ Runnable x;
    public final /* synthetic */ xs8 y;

    public /* synthetic */ hw7(Context context, int i, kxc kxcVar, long j, ave aveVar, xjf xjfVar, d41 d41Var, long j2, h1d h1dVar, boolean z, Runnable runnable, Runnable runnable2, xs8 xs8Var, cqa cqaVar) {
        this.a = context;
        this.b = i;
        this.c = kxcVar;
        this.d = j;
        this.e = aveVar;
        this.f = xjfVar;
        this.h = d41Var;
        this.n = j2;
        this.r = h1dVar;
        this.s = z;
        this.w = runnable;
        this.x = runnable2;
        this.y = xs8Var;
        this.H = cqaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.a;
        int i = this.b;
        long j = this.n;
        h1d h1dVar = this.r;
        boolean z = this.s;
        ave aveVar = this.e;
        xjf xjfVar = this.f;
        d41 d41Var = this.h;
        kw7 kw7Var = new kw7(context, i, j, h1dVar, z, aveVar, xjfVar, d41Var, this.w, this.x, this.y, this.H);
        kxc kxcVar = this.c;
        Boolean valueOf = Boolean.valueOf(kxcVar.fixed_sale);
        xjfVar.a(Boolean.TRUE);
        vie vieVar = new vie();
        vieVar.slug = kxcVar.slug;
        ConnectionsManager.getInstance(i).sendRequest(vieVar, new n45(xjfVar, i, context, aveVar, d41Var, valueOf, this.d, kw7Var));
    }
}
