// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo2 implements bg7, yf7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ fq7 d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mo2(bf bfVar, e eVar, int i, long j, boolean z) {
        this.d = bfVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override // yf7
    public final void o(boolean z) {
        dk3 dk3Var = (dk3) this.d;
        jlb jlbVar = (jlb) this.e;
        dk3Var.h4(this.a, this.b, jlbVar, this.c, z);
    }

    @Override // bg7
    public final void run(long j) {
        bf bfVar = (bf) this.d;
        e eVar = (e) this.e;
        bfVar.dismiss();
        if (j == 0) {
            return;
        }
        rd7.w1(this.a).b3(-j, this.b, false, this.c, new e00((Object) eVar, j, (byte) 1));
    }

    public /* synthetic */ mo2(dk3 dk3Var, int i, jlb jlbVar, long j, boolean z) {
        this.d = dk3Var;
        this.a = i;
        this.e = jlbVar;
        this.b = j;
        this.c = z;
    }
}
