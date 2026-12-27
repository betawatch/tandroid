// default package

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g53 implements Runnable {
    public final /* synthetic */ int H;
    public final /* synthetic */ f53 I;
    public final /* synthetic */ d01 J;
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ n27 c;
    public final /* synthetic */ String[] d;
    public final /* synthetic */ z71 e;
    public final /* synthetic */ q04 f;
    public final /* synthetic */ TreeSet h;
    public final /* synthetic */ p33 n;
    public final /* synthetic */ xod r;
    public final /* synthetic */ krd s;
    public final /* synthetic */ int[] w;
    public final /* synthetic */ Runnable[] x;
    public final /* synthetic */ int[] y;

    public /* synthetic */ g53(boolean[] zArr, int[] iArr, n27 n27Var, String[] strArr, z71 z71Var, q04 q04Var, TreeSet treeSet, p33 p33Var, xod xodVar, krd krdVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, f53 f53Var, d01 d01Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = n27Var;
        this.d = strArr;
        this.e = z71Var;
        this.f = q04Var;
        this.h = treeSet;
        this.n = p33Var;
        this.r = xodVar;
        this.s = krdVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.H = i;
        this.I = f53Var;
        this.J = d01Var;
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
        final z71 z71Var = this.e;
        z71Var.setLoading(false);
        z71Var.setEnabled(false);
        String charSequence = this.f.getText().toString();
        StringBuilder s = kl4.s(charSequence);
        boolean a = k53.a(charSequence, "bot");
        final TreeSet treeSet = this.h;
        s.append((a || k53.c(charSequence, treeSet) != null) ? "" : "bot");
        final String sb = s.toString();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        final p33 p33Var = this.n;
        if (isEmpty) {
            p33Var.run();
            return;
        }
        int length = sb.length();
        final xod xodVar = this.r;
        final krd krdVar = this.s;
        if (length < 4 || sb.length() > 32) {
            xodVar.setText(qo6.M0(sb.length() < 4 ? 2131743103 : 2131743104, null));
            qsd.X(xodVar.getTextView(), ord.k7, krdVar);
            return;
        }
        xodVar.setText(qo6.M0(2131743115, null));
        qsd.X(xodVar.getTextView(), ord.v6, krdVar);
        final int[] iArr = this.w;
        final int i = iArr[0];
        final Runnable[] runnableArr = this.x;
        final int[] iArr2 = this.y;
        final int i2 = this.H;
        final f53 f53Var = this.I;
        final d01 d01Var = this.J;
        Runnable runnable = new Runnable() { // from class: b53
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
                    dxc dxcVar = new dxc();
                    final String str = sb;
                    dxcVar.username = str;
                    final int i5 = i2;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                    oc ocVar = new oc(b);
                    final int[] iArr4 = iArr2;
                    final String[] strArr2 = strArr;
                    final z71 z71Var2 = z71Var;
                    final p33 p33Var2 = p33Var;
                    final TreeSet treeSet2 = treeSet;
                    final f53 f53Var2 = f53Var;
                    final krd krdVar2 = krdVar;
                    final xod xodVar2 = xodVar;
                    final d01 d01Var2 = d01Var;
                    iArr4[0] = connectionsManager.sendRequestTyped(dxcVar, ocVar, new jhe() { // from class: d53
                        @Override // jhe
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
                                z71 z71Var3 = z71Var2;
                                if (z) {
                                    strArr2[0] = str2;
                                    z71Var3.setEnabled(true);
                                    p33Var2.run();
                                    return;
                                }
                                String str3 = tL_error == null ? "USERNAME_OCCUPIED" : tL_error.text;
                                int i6 = i5;
                                TreeSet treeSet3 = treeSet2;
                                f53 f53Var3 = f53Var2;
                                krd krdVar3 = krdVar2;
                                CharSequence d = k53.d(i6, str2, treeSet3, str3, f53Var3, krdVar3);
                                CharSequence M0 = d != null ? d : qo6.M0(2131751650, null);
                                xod xodVar3 = xodVar2;
                                xodVar3.setText(M0);
                                qsd.X(xodVar3.getTextView(), ord.k7, krdVar3);
                                if (d != null || tL_error == null) {
                                    return;
                                }
                                z71Var3.setEnabled(true);
                                g19.v(d01Var2.H, krdVar3, tL_error, false);
                            }
                        }
                    });
                }
            }
        };
        runnableArr[0] = runnable;
        an.i3(runnable, 300L);
    }
}
