// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lq1 implements fq7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ er6 b;
    public final /* synthetic */ ku1 c;
    public final /* synthetic */ ku1 d;

    public lq1(ku1 ku1Var, int i, er6 er6Var, ku1 ku1Var2) {
        this.d = ku1Var;
        this.a = i;
        this.b = er6Var;
        this.c = ku1Var2;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = jq7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            pm.i3(new kq1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            jq7.f(i3).n(this, i4);
        }
    }
}
