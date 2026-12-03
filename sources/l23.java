// default package

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l23 implements Runnable {
    public final /* synthetic */ int E;
    public final /* synthetic */ ge F;
    public final /* synthetic */ ky0 G;
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ dt6 c;
    public final /* synthetic */ String[] d;
    public final /* synthetic */ a61 e;
    public final /* synthetic */ bw3 f;
    public final /* synthetic */ TreeSet h;
    public final /* synthetic */ dx2 n;
    public final /* synthetic */ frb r;
    public final /* synthetic */ rtb s;
    public final /* synthetic */ int[] w;
    public final /* synthetic */ Runnable[] x;
    public final /* synthetic */ int[] y;

    public /* synthetic */ l23(boolean[] zArr, int[] iArr, dt6 dt6Var, String[] strArr, a61 a61Var, bw3 bw3Var, TreeSet treeSet, dx2 dx2Var, frb frbVar, rtb rtbVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, ge geVar, ky0 ky0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = dt6Var;
        this.d = strArr;
        this.e = a61Var;
        this.f = bw3Var;
        this.h = treeSet;
        this.n = dx2Var;
        this.r = frbVar;
        this.s = rtbVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.E = i;
        this.F = geVar;
        this.G = ky0Var;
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
        final a61 a61Var = this.e;
        a61Var.setLoading(false);
        a61Var.setEnabled(false);
        String charSequence = this.f.getText().toString();
        StringBuilder r = ig4.r(charSequence);
        boolean a = p23.a(charSequence, "bot");
        final TreeSet treeSet = this.h;
        r.append((a || p23.c(charSequence, treeSet) != null) ? "" : "bot");
        final String sb = r.toString();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        final dx2 dx2Var = this.n;
        if (isEmpty) {
            dx2Var.run();
            return;
        }
        int length = sb.length();
        final frb frbVar = this.r;
        final rtb rtbVar = this.s;
        if (length < 4 || sb.length() > 32) {
            frbVar.setText(of6.M0(sb.length() < 4 ? 2131743295 : 2131743296, null));
            uub.X(frbVar.getTextView(), wtb.q7, rtbVar);
            return;
        }
        frbVar.setText(of6.M0(2131743307, null));
        uub.X(frbVar.getTextView(), wtb.B6, rtbVar);
        final int[] iArr = this.w;
        final int i = iArr[0];
        final Runnable[] runnableArr = this.x;
        final int[] iArr2 = this.y;
        final int i2 = this.E;
        final ge geVar = this.F;
        final ky0 ky0Var = this.G;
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
                    pc pcVar = new pc(b);
                    final int[] iArr4 = iArr2;
                    final String[] strArr2 = strArr;
                    final a61 a61Var2 = a61Var;
                    final dx2 dx2Var2 = dx2Var;
                    final TreeSet treeSet2 = treeSet;
                    final ge geVar2 = geVar;
                    final rtb rtbVar2 = rtbVar;
                    final frb frbVar2 = frbVar;
                    final ky0 ky0Var2 = ky0Var;
                    iArr4[0] = connectionsManager.sendRequestTyped(checkusername, pcVar, new iic() { // from class: j23
                        @Override // iic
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
                                a61 a61Var3 = a61Var2;
                                if (z) {
                                    strArr2[0] = str2;
                                    a61Var3.setEnabled(true);
                                    dx2Var2.run();
                                    return;
                                }
                                String str3 = tL_error == null ? "USERNAME_OCCUPIED" : tL_error.text;
                                int i6 = i5;
                                TreeSet treeSet3 = treeSet2;
                                ge geVar3 = geVar2;
                                rtb rtbVar3 = rtbVar2;
                                CharSequence d = p23.d(i6, str2, treeSet3, str3, geVar3, rtbVar3);
                                CharSequence M0 = d != null ? d : of6.M0(2131751684, null);
                                frb frbVar3 = frbVar2;
                                frbVar3.setText(M0);
                                uub.X(frbVar3.getTextView(), wtb.q7, rtbVar3);
                                if (d != null || tL_error == null) {
                                    return;
                                }
                                a61Var3.setEnabled(true);
                                np8.u(ky0Var2.E, rtbVar3, tL_error, false);
                            }
                        }
                    });
                }
            }
        };
        runnableArr[0] = runnable;
        ol.e3(runnable, 300L);
    }
}
