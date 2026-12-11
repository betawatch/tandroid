// default package

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class u23 implements Runnable {
    public final /* synthetic */ int E;
    public final /* synthetic */ t23 F;
    public final /* synthetic */ vy0 G;
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ ou6 c;
    public final /* synthetic */ String[] d;
    public final /* synthetic */ l61 e;
    public final /* synthetic */ jw3 f;
    public final /* synthetic */ TreeSet h;
    public final /* synthetic */ d13 n;
    public final /* synthetic */ rtb r;
    public final /* synthetic */ ewb s;
    public final /* synthetic */ int[] w;
    public final /* synthetic */ Runnable[] x;
    public final /* synthetic */ int[] y;

    public /* synthetic */ u23(boolean[] zArr, int[] iArr, ou6 ou6Var, String[] strArr, l61 l61Var, jw3 jw3Var, TreeSet treeSet, d13 d13Var, rtb rtbVar, ewb ewbVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, t23 t23Var, vy0 vy0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = ou6Var;
        this.d = strArr;
        this.e = l61Var;
        this.f = jw3Var;
        this.h = treeSet;
        this.n = d13Var;
        this.r = rtbVar;
        this.s = ewbVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.E = i;
        this.F = t23Var;
        this.G = vy0Var;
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
        final l61 l61Var = this.e;
        l61Var.setLoading(false);
        l61Var.setEnabled(false);
        String charSequence = this.f.getText().toString();
        StringBuilder r = ah4.r(charSequence);
        boolean a = y23.a(charSequence, "bot");
        final TreeSet treeSet = this.h;
        r.append((a || y23.c(charSequence, treeSet) != null) ? "" : "bot");
        final String sb = r.toString();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        final d13 d13Var = this.n;
        if (isEmpty) {
            d13Var.run();
            return;
        }
        int length = sb.length();
        final rtb rtbVar = this.r;
        final ewb ewbVar = this.s;
        if (length < 4 || sb.length() > 32) {
            rtbVar.setText(jh6.M0(sb.length() < 4 ? 2131743228 : 2131743229, null));
            hxb.X(rtbVar.getTextView(), jwb.q7, ewbVar);
            return;
        }
        rtbVar.setText(jh6.M0(2131743240, null));
        hxb.X(rtbVar.getTextView(), jwb.B6, ewbVar);
        final int[] iArr = this.w;
        final int i = iArr[0];
        final Runnable[] runnableArr = this.x;
        final int[] iArr2 = this.y;
        final int i2 = this.E;
        final t23 t23Var = this.F;
        final vy0 vy0Var = this.G;
        Runnable runnable = new Runnable() { // from class: p23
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
                    sc scVar = new sc(b);
                    final int[] iArr4 = iArr2;
                    final String[] strArr2 = strArr;
                    final l61 l61Var2 = l61Var;
                    final d13 d13Var2 = d13Var;
                    final TreeSet treeSet2 = treeSet;
                    final t23 t23Var2 = t23Var;
                    final ewb ewbVar2 = ewbVar;
                    final rtb rtbVar2 = rtbVar;
                    final vy0 vy0Var2 = vy0Var;
                    iArr4[0] = connectionsManager.sendRequestTyped(checkusername, scVar, new qkc() { // from class: r23
                        @Override // qkc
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
                                l61 l61Var3 = l61Var2;
                                if (z) {
                                    strArr2[0] = str2;
                                    l61Var3.setEnabled(true);
                                    d13Var2.run();
                                    return;
                                }
                                String str3 = tL_error == null ? "USERNAME_OCCUPIED" : tL_error.text;
                                int i6 = i5;
                                TreeSet treeSet3 = treeSet2;
                                t23 t23Var3 = t23Var2;
                                ewb ewbVar3 = ewbVar2;
                                CharSequence d = y23.d(i6, str2, treeSet3, str3, t23Var3, ewbVar3);
                                CharSequence M0 = d != null ? d : jh6.M0(2131751686, null);
                                rtb rtbVar3 = rtbVar2;
                                rtbVar3.setText(M0);
                                hxb.X(rtbVar3.getTextView(), jwb.q7, ewbVar3);
                                if (d != null || tL_error == null) {
                                    return;
                                }
                                l61Var3.setEnabled(true);
                                zr8.u(vy0Var2.E, ewbVar3, tL_error, false);
                            }
                        }
                    });
                }
            }
        };
        runnableArr[0] = runnable;
        am.g3(runnable, 300L);
    }
}
