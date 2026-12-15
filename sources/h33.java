// default package

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h33 implements Runnable {
    public final /* synthetic */ int E;
    public final /* synthetic */ f33 F;
    public final /* synthetic */ vy0 G;
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ mv6 c;
    public final /* synthetic */ String[] d;
    public final /* synthetic */ o61 e;
    public final /* synthetic */ zw3 f;
    public final /* synthetic */ TreeSet h;
    public final /* synthetic */ g33 n;
    public final /* synthetic */ mvb r;
    public final /* synthetic */ yxb s;
    public final /* synthetic */ int[] w;
    public final /* synthetic */ Runnable[] x;
    public final /* synthetic */ int[] y;

    public /* synthetic */ h33(boolean[] zArr, int[] iArr, mv6 mv6Var, String[] strArr, o61 o61Var, zw3 zw3Var, TreeSet treeSet, g33 g33Var, mvb mvbVar, yxb yxbVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, f33 f33Var, vy0 vy0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = mv6Var;
        this.d = strArr;
        this.e = o61Var;
        this.f = zw3Var;
        this.h = treeSet;
        this.n = g33Var;
        this.r = mvbVar;
        this.s = yxbVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.E = i;
        this.F = f33Var;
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
        final o61 o61Var = this.e;
        o61Var.setLoading(false);
        o61Var.setEnabled(false);
        String charSequence = this.f.getText().toString();
        StringBuilder r = io4.r(charSequence);
        boolean a = l33.a(charSequence, "bot");
        final TreeSet treeSet = this.h;
        r.append((a || l33.c(charSequence, treeSet) != null) ? "" : "bot");
        final String sb = r.toString();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        final g33 g33Var = this.n;
        if (isEmpty) {
            g33Var.run();
            return;
        }
        int length = sb.length();
        final mvb mvbVar = this.r;
        final yxb yxbVar = this.s;
        if (length < 4 || sb.length() > 32) {
            mvbVar.setText(hi6.M0(sb.length() < 4 ? 2131743212 : 2131743213, null));
            ezb.X(mvbVar.getTextView(), cyb.k7, yxbVar);
            return;
        }
        mvbVar.setText(hi6.M0(2131743224, null));
        ezb.X(mvbVar.getTextView(), cyb.v6, yxbVar);
        final int[] iArr = this.w;
        final int i = iArr[0];
        final Runnable[] runnableArr = this.x;
        final int[] iArr2 = this.y;
        final int i2 = this.E;
        final f33 f33Var = this.F;
        final vy0 vy0Var = this.G;
        Runnable runnable = new Runnable() { // from class: b33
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
                    tc tcVar = new tc(b);
                    final int[] iArr4 = iArr2;
                    final String[] strArr2 = strArr;
                    final o61 o61Var2 = o61Var;
                    final g33 g33Var2 = g33Var;
                    final TreeSet treeSet2 = treeSet;
                    final f33 f33Var2 = f33Var;
                    final yxb yxbVar2 = yxbVar;
                    final mvb mvbVar2 = mvbVar;
                    final vy0 vy0Var2 = vy0Var;
                    iArr4[0] = connectionsManager.sendRequestTyped(checkusername, tcVar, new qmc() { // from class: d33
                        @Override // qmc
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
                                o61 o61Var3 = o61Var2;
                                if (z) {
                                    strArr2[0] = str2;
                                    o61Var3.setEnabled(true);
                                    g33Var2.run();
                                    return;
                                }
                                String str3 = tL_error == null ? "USERNAME_OCCUPIED" : tL_error.text;
                                int i6 = i5;
                                TreeSet treeSet3 = treeSet2;
                                f33 f33Var3 = f33Var2;
                                yxb yxbVar3 = yxbVar2;
                                CharSequence d = l33.d(i6, str2, treeSet3, str3, f33Var3, yxbVar3);
                                CharSequence M0 = d != null ? d : hi6.M0(2131751686, null);
                                mvb mvbVar3 = mvbVar2;
                                mvbVar3.setText(M0);
                                ezb.X(mvbVar3.getTextView(), cyb.k7, yxbVar3);
                                if (d != null || tL_error == null) {
                                    return;
                                }
                                o61Var3.setEnabled(true);
                                ct8.v(vy0Var2.E, yxbVar3, tL_error, false);
                            }
                        }
                    });
                }
            }
        };
        runnableArr[0] = runnable;
        bm.g3(runnable, 300L);
    }
}
