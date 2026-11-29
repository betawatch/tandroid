// default package

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u13 implements Runnable {
    public final /* synthetic */ int E;
    public final /* synthetic */ ze F;
    public final /* synthetic */ my0 G;
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ er6 c;
    public final /* synthetic */ String[] d;
    public final /* synthetic */ c61 e;
    public final /* synthetic */ iv3 f;
    public final /* synthetic */ TreeSet h;
    public final /* synthetic */ iw2 n;
    public final /* synthetic */ job r;
    public final /* synthetic */ wqb s;
    public final /* synthetic */ int[] w;
    public final /* synthetic */ Runnable[] x;
    public final /* synthetic */ int[] y;

    public /* synthetic */ u13(boolean[] zArr, int[] iArr, er6 er6Var, String[] strArr, c61 c61Var, iv3 iv3Var, TreeSet treeSet, iw2 iw2Var, job jobVar, wqb wqbVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, ze zeVar, my0 my0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = er6Var;
        this.d = strArr;
        this.e = c61Var;
        this.f = iv3Var;
        this.h = treeSet;
        this.n = iw2Var;
        this.r = jobVar;
        this.s = wqbVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.E = i;
        this.F = zeVar;
        this.G = my0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final boolean[] zArr = this.a;
        if (zArr[0] || this.b[0] >= 0) {
            return;
        }
        this.c.run();
        final String[] strArr = this.d;
        strArr[0] = null;
        final c61 c61Var = this.e;
        c61Var.setLoading(false);
        c61Var.setEnabled(false);
        String charSequence = this.f.getText().toString();
        StringBuilder r = te4.r(charSequence);
        boolean a = y13.a(charSequence, "bot");
        final TreeSet treeSet = this.h;
        r.append((a || y13.c(charSequence, treeSet) != null) ? "" : "bot");
        final String sb = r.toString();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        final iw2 iw2Var = this.n;
        if (isEmpty) {
            iw2Var.run();
            return;
        }
        int length = sb.length();
        final job jobVar = this.r;
        final wqb wqbVar = this.s;
        if (length < 4 || sb.length() > 32) {
            jobVar.setText(nd6.M0(sb.length() < 4 ? 2131743277 : 2131743278, null));
            asb.X(jobVar.getTextView(), brb.q7, wqbVar);
            return;
        }
        jobVar.setText(nd6.M0(2131743289, null));
        asb.X(jobVar.getTextView(), brb.B6, wqbVar);
        final int[] iArr = this.w;
        final int i = iArr[0];
        final Runnable[] runnableArr = this.x;
        final int[] iArr2 = this.y;
        final int i2 = this.E;
        final ze zeVar = this.F;
        final my0 my0Var = this.G;
        Runnable runnable = new Runnable() { // from class: q13
            @Override // java.lang.Runnable
            public final void run() {
                byte b = 0;
                runnableArr[0] = null;
                final boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return;
                }
                final int[] iArr3 = iArr;
                int i3 = iArr3[0];
                final int i4 = i;
                if (i4 == i3) {
                    TL_bots.checkUsername checkusername = new TL_bots.checkUsername();
                    final String str = sb;
                    checkusername.username = str;
                    final int i5 = i2;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                    lc lcVar = new lc(b);
                    final int[] iArr4 = iArr2;
                    final String[] strArr2 = strArr;
                    final c61 c61Var2 = c61Var;
                    final iw2 iw2Var2 = iw2Var;
                    final TreeSet treeSet2 = treeSet;
                    final ze zeVar2 = zeVar;
                    final wqb wqbVar2 = wqbVar;
                    final job jobVar2 = jobVar;
                    final my0 my0Var2 = my0Var;
                    iArr4[0] = connectionsManager.sendRequestTyped(checkusername, lcVar, new kfc() { // from class: s13
                        @Override // kfc
                        public final void a(Object obj, Object obj2) {
                            TLRPC.Bool bool = (TLRPC.Bool) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            if (zArr2[0]) {
                                return;
                            }
                            if (i4 == iArr3[0]) {
                                iArr4[0] = -1;
                                boolean z = bool instanceof TLRPC.TL_boolTrue;
                                String str2 = str;
                                c61 c61Var3 = c61Var2;
                                if (z) {
                                    strArr2[0] = str2;
                                    c61Var3.setEnabled(true);
                                    iw2Var2.run();
                                    return;
                                }
                                String str3 = tL_error == null ? "USERNAME_OCCUPIED" : tL_error.text;
                                int i6 = i5;
                                TreeSet treeSet3 = treeSet2;
                                ze zeVar3 = zeVar2;
                                wqb wqbVar3 = wqbVar2;
                                CharSequence d = y13.d(i6, str2, treeSet3, str3, zeVar3, wqbVar3);
                                CharSequence M0 = d != null ? d : nd6.M0(2131751660, null);
                                job jobVar3 = jobVar2;
                                jobVar3.setText(M0);
                                asb.X(jobVar3.getTextView(), brb.q7, wqbVar3);
                                if (d != null || tL_error == null) {
                                    return;
                                }
                                c61Var3.setEnabled(true);
                                um8.u(my0Var2.F, wqbVar3, tL_error, false);
                            }
                        }
                    });
                }
            }
        };
        runnableArr[0] = runnable;
        hm.d3(runnable, 300L);
    }
}
