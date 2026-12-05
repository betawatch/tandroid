// default package

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l23 implements Runnable {
    public final /* synthetic */ int E;
    public final /* synthetic */ he F;
    public final /* synthetic */ ly0 G;
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ pt6 c;
    public final /* synthetic */ String[] d;
    public final /* synthetic */ b61 e;
    public final /* synthetic */ dw3 f;
    public final /* synthetic */ TreeSet h;
    public final /* synthetic */ dx2 n;
    public final /* synthetic */ tsb r;
    public final /* synthetic */ hvb s;
    public final /* synthetic */ int[] w;
    public final /* synthetic */ Runnable[] x;
    public final /* synthetic */ int[] y;

    public /* synthetic */ l23(boolean[] zArr, int[] iArr, pt6 pt6Var, String[] strArr, b61 b61Var, dw3 dw3Var, TreeSet treeSet, dx2 dx2Var, tsb tsbVar, hvb hvbVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, he heVar, ly0 ly0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = pt6Var;
        this.d = strArr;
        this.e = b61Var;
        this.f = dw3Var;
        this.h = treeSet;
        this.n = dx2Var;
        this.r = tsbVar;
        this.s = hvbVar;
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
        StringBuilder s = tg4.s(charSequence);
        boolean a = p23.a(charSequence, "bot");
        final TreeSet treeSet = this.h;
        s.append((a || p23.c(charSequence, treeSet) != null) ? "" : "bot");
        final String sb = s.toString();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        final dx2 dx2Var = this.n;
        if (isEmpty) {
            dx2Var.run();
            return;
        }
        int length = sb.length();
        final tsb tsbVar = this.r;
        final hvb hvbVar = this.s;
        if (length < 4 || sb.length() > 32) {
            tsbVar.setText(ag6.M0(sb.length() < 4 ? 2131743250 : 2131743251, null));
            jwb.X(tsbVar.getTextView(), lvb.q7, hvbVar);
            return;
        }
        tsbVar.setText(ag6.M0(2131743262, null));
        jwb.X(tsbVar.getTextView(), lvb.B6, hvbVar);
        final int[] iArr = this.w;
        final int i = iArr[0];
        final Runnable[] runnableArr = this.x;
        final int[] iArr2 = this.y;
        final int i2 = this.E;
        final he heVar = this.F;
        final ly0 ly0Var = this.G;
        Runnable runnable = new Runnable() { // from class: h23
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
                    final dx2 dx2Var2 = dx2Var;
                    final TreeSet treeSet2 = treeSet;
                    final he heVar2 = heVar;
                    final hvb hvbVar2 = hvbVar;
                    final tsb tsbVar2 = tsbVar;
                    final ly0 ly0Var2 = ly0Var;
                    iArr4[0] = connectionsManager.sendRequestTyped(checkusername, qcVar, new yjc() { // from class: j23
                        @Override // yjc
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
                                    dx2Var2.run();
                                    return;
                                }
                                String str3 = tL_error == null ? "USERNAME_OCCUPIED" : tL_error.text;
                                int i6 = i5;
                                TreeSet treeSet3 = treeSet2;
                                he heVar3 = heVar2;
                                hvb hvbVar3 = hvbVar2;
                                CharSequence d = p23.d(i6, str2, treeSet3, str3, heVar3, hvbVar3);
                                CharSequence M0 = d != null ? d : ag6.M0(2131751684, null);
                                tsb tsbVar3 = tsbVar2;
                                tsbVar3.setText(M0);
                                jwb.X(tsbVar3.getTextView(), lvb.q7, hvbVar3);
                                if (d != null || tL_error == null) {
                                    return;
                                }
                                b61Var3.setEnabled(true);
                                xq8.u(ly0Var2.E, hvbVar3, tL_error, false);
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
