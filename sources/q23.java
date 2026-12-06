// default package

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class q23 implements Runnable {
    public final /* synthetic */ int E;
    public final /* synthetic */ ne F;
    public final /* synthetic */ qy0 G;
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ vt6 c;
    public final /* synthetic */ String[] d;
    public final /* synthetic */ g61 e;
    public final /* synthetic */ hw3 f;
    public final /* synthetic */ TreeSet h;
    public final /* synthetic */ ix2 n;
    public final /* synthetic */ atb r;
    public final /* synthetic */ nvb s;
    public final /* synthetic */ int[] w;
    public final /* synthetic */ Runnable[] x;
    public final /* synthetic */ int[] y;

    public /* synthetic */ q23(boolean[] zArr, int[] iArr, vt6 vt6Var, String[] strArr, g61 g61Var, hw3 hw3Var, TreeSet treeSet, ix2 ix2Var, atb atbVar, nvb nvbVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, ne neVar, qy0 qy0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = vt6Var;
        this.d = strArr;
        this.e = g61Var;
        this.f = hw3Var;
        this.h = treeSet;
        this.n = ix2Var;
        this.r = atbVar;
        this.s = nvbVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.E = i;
        this.F = neVar;
        this.G = qy0Var;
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
        final g61 g61Var = this.e;
        g61Var.setLoading(false);
        g61Var.setEnabled(false);
        String charSequence = this.f.getText().toString();
        StringBuilder r = xg4.r(charSequence);
        boolean a = u23.a(charSequence, "bot");
        final TreeSet treeSet = this.h;
        r.append((a || u23.c(charSequence, treeSet) != null) ? "" : "bot");
        final String sb = r.toString();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        final ix2 ix2Var = this.n;
        if (isEmpty) {
            ix2Var.run();
            return;
        }
        int length = sb.length();
        final atb atbVar = this.r;
        final nvb nvbVar = this.s;
        if (length < 4 || sb.length() > 32) {
            atbVar.setText(fg6.M0(sb.length() < 4 ? 2131743251 : 2131743252, null));
            qwb.X(atbVar.getTextView(), svb.q7, nvbVar);
            return;
        }
        atbVar.setText(fg6.M0(2131743263, null));
        qwb.X(atbVar.getTextView(), svb.B6, nvbVar);
        final int[] iArr = this.w;
        final int i = iArr[0];
        final Runnable[] runnableArr = this.x;
        final int[] iArr2 = this.y;
        final int i2 = this.E;
        final ne neVar = this.F;
        final qy0 qy0Var = this.G;
        Runnable runnable = new Runnable() { // from class: m23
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
                    final g61 g61Var2 = g61Var;
                    final ix2 ix2Var2 = ix2Var;
                    final TreeSet treeSet2 = treeSet;
                    final ne neVar2 = neVar;
                    final nvb nvbVar2 = nvbVar;
                    final atb atbVar2 = atbVar;
                    final qy0 qy0Var2 = qy0Var;
                    iArr4[0] = connectionsManager.sendRequestTyped(checkusername, scVar, new fkc() { // from class: o23
                        @Override // fkc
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
                                g61 g61Var3 = g61Var2;
                                if (z) {
                                    strArr2[0] = str2;
                                    g61Var3.setEnabled(true);
                                    ix2Var2.run();
                                    return;
                                }
                                String str3 = tL_error == null ? "USERNAME_OCCUPIED" : tL_error.text;
                                int i6 = i5;
                                TreeSet treeSet3 = treeSet2;
                                ne neVar3 = neVar2;
                                nvb nvbVar3 = nvbVar2;
                                CharSequence d = u23.d(i6, str2, treeSet3, str3, neVar3, nvbVar3);
                                CharSequence M0 = d != null ? d : fg6.M0(2131751685, null);
                                atb atbVar3 = atbVar2;
                                atbVar3.setText(M0);
                                qwb.X(atbVar3.getTextView(), svb.q7, nvbVar3);
                                if (d != null || tL_error == null) {
                                    return;
                                }
                                g61Var3.setEnabled(true);
                                er8.u(qy0Var2.E, nvbVar3, tL_error, false);
                            }
                        }
                    });
                }
            }
        };
        runnableArr[0] = runnable;
        ul.f3(runnable, 300L);
    }
}
