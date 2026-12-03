// default package

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m23 implements Runnable {
    public final /* synthetic */ int E;
    public final /* synthetic */ he F;
    public final /* synthetic */ ly0 G;
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ ft6 c;
    public final /* synthetic */ String[] d;
    public final /* synthetic */ b61 e;
    public final /* synthetic */ cw3 f;
    public final /* synthetic */ TreeSet h;
    public final /* synthetic */ ex2 n;
    public final /* synthetic */ grb r;
    public final /* synthetic */ stb s;
    public final /* synthetic */ int[] w;
    public final /* synthetic */ Runnable[] x;
    public final /* synthetic */ int[] y;

    public /* synthetic */ m23(boolean[] zArr, int[] iArr, ft6 ft6Var, String[] strArr, b61 b61Var, cw3 cw3Var, TreeSet treeSet, ex2 ex2Var, grb grbVar, stb stbVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, he heVar, ly0 ly0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = ft6Var;
        this.d = strArr;
        this.e = b61Var;
        this.f = cw3Var;
        this.h = treeSet;
        this.n = ex2Var;
        this.r = grbVar;
        this.s = stbVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.E = i;
        this.F = heVar;
        this.G = ly0Var;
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
        final b61 b61Var = this.e;
        b61Var.setLoading(false);
        b61Var.setEnabled(false);
        String charSequence = this.f.getText().toString();
        StringBuilder r = en4.r(charSequence);
        boolean a = q23.a(charSequence, "bot");
        final TreeSet treeSet = this.h;
        r.append((a || q23.c(charSequence, treeSet) != null) ? "" : "bot");
        final String sb = r.toString();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        final ex2 ex2Var = this.n;
        if (isEmpty) {
            ex2Var.run();
            return;
        }
        int length = sb.length();
        final grb grbVar = this.r;
        final stb stbVar = this.s;
        if (length < 4 || sb.length() > 32) {
            grbVar.setText(qf6.M0(sb.length() < 4 ? 2131743293 : 2131743294, null));
            uub.X(grbVar.getTextView(), wtb.q7, stbVar);
            return;
        }
        grbVar.setText(qf6.M0(2131743305, null));
        uub.X(grbVar.getTextView(), wtb.B6, stbVar);
        final int[] iArr = this.w;
        final int i = iArr[0];
        final Runnable[] runnableArr = this.x;
        final int[] iArr2 = this.y;
        final int i2 = this.E;
        final he heVar = this.F;
        final ly0 ly0Var = this.G;
        Runnable runnable = new Runnable() { // from class: i23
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
                    qc qcVar = new qc(b);
                    final int[] iArr4 = iArr2;
                    final String[] strArr2 = strArr;
                    final b61 b61Var2 = b61Var;
                    final ex2 ex2Var2 = ex2Var;
                    final TreeSet treeSet2 = treeSet;
                    final he heVar2 = heVar;
                    final stb stbVar2 = stbVar;
                    final grb grbVar2 = grbVar;
                    final ly0 ly0Var2 = ly0Var;
                    iArr4[0] = connectionsManager.sendRequestTyped(checkusername, qcVar, new jic() { // from class: k23
                        @Override // jic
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
                                b61 b61Var3 = b61Var2;
                                if (z) {
                                    strArr2[0] = str2;
                                    b61Var3.setEnabled(true);
                                    ex2Var2.run();
                                    return;
                                }
                                String str3 = tL_error == null ? "USERNAME_OCCUPIED" : tL_error.text;
                                int i6 = i5;
                                TreeSet treeSet3 = treeSet2;
                                he heVar3 = heVar2;
                                stb stbVar3 = stbVar2;
                                CharSequence d = q23.d(i6, str2, treeSet3, str3, heVar3, stbVar3);
                                CharSequence M0 = d != null ? d : qf6.M0(2131751684, null);
                                grb grbVar3 = grbVar2;
                                grbVar3.setText(M0);
                                uub.X(grbVar3.getTextView(), wtb.q7, stbVar3);
                                if (d != null || tL_error == null) {
                                    return;
                                }
                                b61Var3.setEnabled(true);
                                op8.u(ly0Var2.E, stbVar3, tL_error, false);
                            }
                        }
                    });
                }
            }
        };
        runnableArr[0] = runnable;
        pl.f3(runnable, 300L);
    }
}
