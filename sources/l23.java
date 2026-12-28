// default package

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l23 implements Runnable {
    public final /* synthetic */ int H;
    public final /* synthetic */ k23 I;
    public final /* synthetic */ dz0 J;
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ qv6 c;
    public final /* synthetic */ String[] d;
    public final /* synthetic */ v61 e;
    public final /* synthetic */ px3 f;
    public final /* synthetic */ TreeSet h;
    public final /* synthetic */ u03 n;
    public final /* synthetic */ jge r;
    public final /* synthetic */ wie s;
    public final /* synthetic */ int[] w;
    public final /* synthetic */ Runnable[] x;
    public final /* synthetic */ int[] y;

    public /* synthetic */ l23(boolean[] zArr, int[] iArr, qv6 qv6Var, String[] strArr, v61 v61Var, px3 px3Var, TreeSet treeSet, u03 u03Var, jge jgeVar, wie wieVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, k23 k23Var, dz0 dz0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = qv6Var;
        this.d = strArr;
        this.e = v61Var;
        this.f = px3Var;
        this.h = treeSet;
        this.n = u03Var;
        this.r = jgeVar;
        this.s = wieVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.H = i;
        this.I = k23Var;
        this.J = dz0Var;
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
        final v61 v61Var = this.e;
        v61Var.setLoading(false);
        v61Var.setEnabled(false);
        String charSequence = this.f.getText().toString();
        StringBuilder s = rh4.s(charSequence);
        boolean a = p23.a(charSequence, "bot");
        final TreeSet treeSet = this.h;
        s.append((a || p23.c(charSequence, treeSet) != null) ? "" : "bot");
        final String sb = s.toString();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        final u03 u03Var = this.n;
        if (isEmpty) {
            u03Var.run();
            return;
        }
        int length = sb.length();
        final jge jgeVar = this.r;
        final wie wieVar = this.s;
        if (length < 4 || sb.length() > 32) {
            jgeVar.setText(ki6.M0(sb.length() < 4 ? 2131743103 : 2131743104, null));
            cke.X(jgeVar.getTextView(), aje.k7, wieVar);
            return;
        }
        jgeVar.setText(ki6.M0(2131743115, null));
        cke.X(jgeVar.getTextView(), aje.v6, wieVar);
        final int[] iArr = this.w;
        final int i = iArr[0];
        final Runnable[] runnableArr = this.x;
        final int[] iArr2 = this.y;
        final int i2 = this.H;
        final k23 k23Var = this.I;
        final dz0 dz0Var = this.J;
        Runnable runnable = new Runnable() { // from class: g23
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
                    gpd gpdVar = new gpd();
                    final String str = sb;
                    gpdVar.username = str;
                    final int i5 = i2;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                    lc lcVar = new lc(b);
                    final int[] iArr4 = iArr2;
                    final String[] strArr2 = strArr;
                    final v61 v61Var2 = v61Var;
                    final u03 u03Var2 = u03Var;
                    final TreeSet treeSet2 = treeSet;
                    final k23 k23Var2 = k23Var;
                    final wie wieVar2 = wieVar;
                    final jge jgeVar2 = jgeVar;
                    final dz0 dz0Var2 = dz0Var;
                    iArr4[0] = connectionsManager.sendRequestTyped(gpdVar, lcVar, new w7f() { // from class: i23
                        @Override // w7f
                        public final void a(Object obj, Object obj2) {
                            TLEnumObject tLEnumObject = (TLEnumObject) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            if (zArr2[0]) {
                                return;
                            }
                            if (i4 == iArr3[0]) {
                                iArr4[0] = -1;
                                boolean d = emb.d(hqb.b, tLEnumObject);
                                String str2 = str;
                                v61 v61Var3 = v61Var2;
                                if (d) {
                                    strArr2[0] = str2;
                                    v61Var3.setEnabled(true);
                                    u03Var2.run();
                                    return;
                                }
                                String str3 = tL_error == null ? "USERNAME_OCCUPIED" : tL_error.text;
                                int i6 = i5;
                                TreeSet treeSet3 = treeSet2;
                                k23 k23Var3 = k23Var2;
                                wie wieVar3 = wieVar2;
                                CharSequence d2 = p23.d(i6, str2, treeSet3, str3, k23Var3, wieVar3);
                                CharSequence M0 = d2 != null ? d2 : ki6.M0(2131751650, null);
                                jge jgeVar3 = jgeVar2;
                                jgeVar3.setText(M0);
                                cke.X(jgeVar3.getTextView(), aje.k7, wieVar3);
                                if (d2 != null || tL_error == null) {
                                    return;
                                }
                                v61Var3.setEnabled(true);
                                vs8.v(dz0Var2.H, wieVar3, tL_error, false);
                            }
                        }
                    });
                }
            }
        };
        runnableArr[0] = runnable;
        nm.i3(runnable, 300L);
    }
}
