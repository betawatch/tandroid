// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ip2 implements qi7, ni7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ss7 d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ip2(bf bfVar, e eVar, int i, long j, boolean z) {
        this.d = bfVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override // qi7
    public final void run(long j) {
        bf bfVar = (bf) this.d;
        e eVar = (e) this.e;
        bfVar.dismiss();
        if (j == 0) {
            return;
        }
        gg7.w1(this.a).b3(-j, this.b, false, this.c, new f00((Object) eVar, j, (byte) 1));
    }

    @Override // ni7
    public final void s(boolean z) {
        jl3 jl3Var = (jl3) this.d;
        iqb iqbVar = (iqb) this.e;
        jl3Var.h4(this.a, this.b, iqbVar, this.c, z);
    }

    public /* synthetic */ ip2(jl3 jl3Var, int i, iqb iqbVar, long j, boolean z) {
        this.d = jl3Var;
        this.a = i;
        this.e = iqbVar;
        this.b = j;
        this.c = z;
    }
}
