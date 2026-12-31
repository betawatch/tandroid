// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class az7 implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ nxc c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TLRPC.TL_textWithEntities e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ wue h;
    public final /* synthetic */ yjf n;
    public final /* synthetic */ j41 r;
    public final /* synthetic */ Runnable s;
    public final /* synthetic */ Runnable w;
    public final /* synthetic */ nv8 x;
    public final /* synthetic */ yua y;

    public /* synthetic */ az7(Context context, int i, nxc nxcVar, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, wue wueVar, yjf yjfVar, j41 j41Var, Runnable runnable, Runnable runnable2, nv8 nv8Var, yua yuaVar) {
        this.a = context;
        this.b = i;
        this.c = nxcVar;
        this.d = j;
        this.e = tL_textWithEntities;
        this.f = z;
        this.h = wueVar;
        this.n = yjfVar;
        this.r = j41Var;
        this.s = runnable;
        this.w = runnable2;
        this.x = nv8Var;
        this.y = yuaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mz7.d(this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y);
    }
}
