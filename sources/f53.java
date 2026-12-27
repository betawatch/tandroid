// default package

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f53 implements Runnable {
    public final /* synthetic */ int H;
    public final /* synthetic */ e53 I;
    public final /* synthetic */ d01 J;
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ z17 c;
    public final /* synthetic */ String[] d;
    public final /* synthetic */ y71 e;
    public final /* synthetic */ p04 f;
    public final /* synthetic */ TreeSet h;
    public final /* synthetic */ o33 n;
    public final /* synthetic */ ond r;
    public final /* synthetic */ bqd s;
    public final /* synthetic */ int[] w;
    public final /* synthetic */ Runnable[] x;
    public final /* synthetic */ int[] y;

    public /* synthetic */ f53(boolean[] zArr, int[] iArr, z17 z17Var, String[] strArr, y71 y71Var, p04 p04Var, TreeSet treeSet, o33 o33Var, ond ondVar, bqd bqdVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, e53 e53Var, d01 d01Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = z17Var;
        this.d = strArr;
        this.e = y71Var;
        this.f = p04Var;
        this.h = treeSet;
        this.n = o33Var;
        this.r = ondVar;
        this.s = bqdVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.H = i;
        this.I = e53Var;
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
        final y71 y71Var = this.e;
        y71Var.setLoading(false);
        y71Var.setEnabled(false);
        String charSequence = this.f.getText().toString();
        StringBuilder s = jl4.s(charSequence);
        boolean a = j53.a(charSequence, "bot");
        final TreeSet treeSet = this.h;
        s.append((a || j53.c(charSequence, treeSet) != null) ? "" : "bot");
        final String sb = s.toString();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        final o33 o33Var = this.n;
        if (isEmpty) {
            o33Var.run();
            return;
        }
        int length = sb.length();
        final ond ondVar = this.r;
        final bqd bqdVar = this.s;
        if (length < 4 || sb.length() > 32) {
            ondVar.setText(oo6.M0(sb.length() < 4 ? 2131743103 : 2131743104, null));
            hrd.X(ondVar.getTextView(), fqd.k7, bqdVar);
            return;
        }
        ondVar.setText(oo6.M0(2131743115, null));
        hrd.X(ondVar.getTextView(), fqd.v6, bqdVar);
        final int[] iArr = this.w;
        final int i = iArr[0];
        final Runnable[] runnableArr = this.x;
        final int[] iArr2 = this.y;
        final int i2 = this.H;
        final e53 e53Var = this.I;
        final d01 d01Var = this.J;
        Runnable runnable = new Runnable() { // from class: a53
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
                    vvc vvcVar = new vvc();
                    final String str = sb;
                    vvcVar.username = str;
                    final int i5 = i2;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                    oc ocVar = new oc(b);
                    final int[] iArr4 = iArr2;
                    final String[] strArr2 = strArr;
                    final y71 y71Var2 = y71Var;
                    final o33 o33Var2 = o33Var;
                    final TreeSet treeSet2 = treeSet;
                    final e53 e53Var2 = e53Var;
                    final bqd bqdVar2 = bqdVar;
                    final ond ondVar2 = ondVar;
                    final d01 d01Var2 = d01Var;
                    iArr4[0] = connectionsManager.sendRequestTyped(vvcVar, ocVar, new xfe() { // from class: c53
                        @Override // xfe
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
                                y71 y71Var3 = y71Var2;
                                if (z) {
                                    strArr2[0] = str2;
                                    y71Var3.setEnabled(true);
                                    o33Var2.run();
                                    return;
                                }
                                String str3 = tL_error == null ? "USERNAME_OCCUPIED" : tL_error.text;
                                int i6 = i5;
                                TreeSet treeSet3 = treeSet2;
                                e53 e53Var3 = e53Var2;
                                bqd bqdVar3 = bqdVar2;
                                CharSequence d = j53.d(i6, str2, treeSet3, str3, e53Var3, bqdVar3);
                                CharSequence M0 = d != null ? d : oo6.M0(2131751650, null);
                                ond ondVar3 = ondVar2;
                                ondVar3.setText(M0);
                                hrd.X(ondVar3.getTextView(), fqd.k7, bqdVar3);
                                if (d != null || tL_error == null) {
                                    return;
                                }
                                y71Var3.setEnabled(true);
                                g09.v(d01Var2.H, bqdVar3, tL_error, false);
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
