// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class cz7 implements yjf {
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.TL_textWithEntities d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ wue f;
    public final /* synthetic */ yjf g;
    public final /* synthetic */ j41 h;
    public final /* synthetic */ Runnable i;
    public final /* synthetic */ Runnable j;
    public final /* synthetic */ nv8 k;
    public final /* synthetic */ yua l;

    public /* synthetic */ cz7(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, wue wueVar, yjf yjfVar, j41 j41Var, Runnable runnable, Runnable runnable2, nv8 nv8Var, yua yuaVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = wueVar;
        this.g = yjfVar;
        this.h = j41Var;
        this.i = runnable;
        this.j = runnable2;
        this.k = nv8Var;
        this.l = yuaVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        yua yuaVar = this.l;
        mz7.d(this.a, this.b, (nxc) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, yuaVar);
    }
}
