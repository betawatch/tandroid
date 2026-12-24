// default package

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_bots_checkUsername;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e33 implements Runnable {
    public final /* synthetic */ int E;
    public final /* synthetic */ d33 F;
    public final /* synthetic */ ry0 G;
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ rw6 c;
    public final /* synthetic */ String[] d;
    public final /* synthetic */ l61 e;
    public final /* synthetic */ bx3 f;
    public final /* synthetic */ TreeSet h;
    public final /* synthetic */ n13 n;
    public final /* synthetic */ wxb r;
    public final /* synthetic */ k0c s;
    public final /* synthetic */ int[] w;
    public final /* synthetic */ Runnable[] x;
    public final /* synthetic */ int[] y;

    public /* synthetic */ e33(boolean[] zArr, int[] iArr, rw6 rw6Var, String[] strArr, l61 l61Var, bx3 bx3Var, TreeSet treeSet, n13 n13Var, wxb wxbVar, k0c k0cVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, d33 d33Var, ry0 ry0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = rw6Var;
        this.d = strArr;
        this.e = l61Var;
        this.f = bx3Var;
        this.h = treeSet;
        this.n = n13Var;
        this.r = wxbVar;
        this.s = k0cVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.E = i;
        this.F = d33Var;
        this.G = ry0Var;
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
        StringBuilder r = ho4.r(charSequence);
        boolean a = i33.a(charSequence, "bot");
        final TreeSet treeSet = this.h;
        r.append((a || i33.c(charSequence, treeSet) != null) ? "" : "bot");
        final String sb = r.toString();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        final n13 n13Var = this.n;
        if (isEmpty) {
            n13Var.run();
            return;
        }
        int length = sb.length();
        final wxb wxbVar = this.r;
        final k0c k0cVar = this.s;
        if (length < 4 || sb.length() > 32) {
            wxbVar.setText(wi6.M0(sb.length() < 4 ? 2131743131 : 2131743132, null));
            r1c.X(wxbVar.getTextView(), p0c.k7, k0cVar);
            return;
        }
        wxbVar.setText(wi6.M0(2131743143, null));
        r1c.X(wxbVar.getTextView(), p0c.v6, k0cVar);
        final int[] iArr = this.w;
        final int i = iArr[0];
        final Runnable[] runnableArr = this.x;
        final int[] iArr2 = this.y;
        final int i2 = this.E;
        final d33 d33Var = this.F;
        final ry0 ry0Var = this.G;
        Runnable runnable = new Runnable() { // from class: z23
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
                    TLMethod_bots_checkUsername tLMethod_bots_checkUsername = new TLMethod_bots_checkUsername();
                    final String str = sb;
                    tLMethod_bots_checkUsername.username = str;
                    final int i5 = i2;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                    tc tcVar = new tc(b);
                    final int[] iArr4 = iArr2;
                    final String[] strArr2 = strArr;
                    final l61 l61Var2 = l61Var;
                    final n13 n13Var2 = n13Var;
                    final TreeSet treeSet2 = treeSet;
                    final d33 d33Var2 = d33Var;
                    final k0c k0cVar2 = k0cVar;
                    final wxb wxbVar2 = wxbVar;
                    final ry0 ry0Var2 = ry0Var;
                    iArr4[0] = connectionsManager.sendRequestTyped(tLMethod_bots_checkUsername, tcVar, new vpc() { // from class: b33
                        @Override // vpc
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
                                    n13Var2.run();
                                    return;
                                }
                                String str3 = tL_error == null ? "USERNAME_OCCUPIED" : tL_error.text;
                                int i6 = i5;
                                TreeSet treeSet3 = treeSet2;
                                d33 d33Var3 = d33Var2;
                                k0c k0cVar3 = k0cVar2;
                                CharSequence d = i33.d(i6, str2, treeSet3, str3, d33Var3, k0cVar3);
                                CharSequence M0 = d != null ? d : wi6.M0(2131751683, null);
                                wxb wxbVar3 = wxbVar2;
                                wxbVar3.setText(M0);
                                r1c.X(wxbVar3.getTextView(), p0c.k7, k0cVar3);
                                if (d != null || tL_error == null) {
                                    return;
                                }
                                l61Var3.setEnabled(true);
                                vu8.v(ry0Var2.E, k0cVar3, tL_error, false);
                            }
                        }
                    });
                }
            }
        };
        runnableArr[0] = runnable;
        bm.h3(runnable, 300L);
    }
}
