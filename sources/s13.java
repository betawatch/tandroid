// default package

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s13 implements Runnable {
    public final /* synthetic */ int E;
    public final /* synthetic */ yd F;
    public final /* synthetic */ yx0 G;
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ ls6 c;
    public final /* synthetic */ String[] d;
    public final /* synthetic */ o51 e;
    public final /* synthetic */ iv3 f;
    public final /* synthetic */ TreeSet h;
    public final /* synthetic */ kw2 n;
    public final /* synthetic */ lqb r;
    public final /* synthetic */ ysb s;
    public final /* synthetic */ int[] w;
    public final /* synthetic */ Runnable[] x;
    public final /* synthetic */ int[] y;

    public /* synthetic */ s13(boolean[] zArr, int[] iArr, ls6 ls6Var, String[] strArr, o51 o51Var, iv3 iv3Var, TreeSet treeSet, kw2 kw2Var, lqb lqbVar, ysb ysbVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, yd ydVar, yx0 yx0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = ls6Var;
        this.d = strArr;
        this.e = o51Var;
        this.f = iv3Var;
        this.h = treeSet;
        this.n = kw2Var;
        this.r = lqbVar;
        this.s = ysbVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.E = i;
        this.F = ydVar;
        this.G = yx0Var;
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
        final o51 o51Var = this.e;
        o51Var.setLoading(false);
        o51Var.setEnabled(false);
        String charSequence = this.f.getText().toString();
        StringBuilder s = of4.s(charSequence);
        boolean a = w13.a(charSequence, "bot");
        final TreeSet treeSet = this.h;
        s.append((a || w13.c(charSequence, treeSet) != null) ? "" : "bot");
        final String sb = s.toString();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        final kw2 kw2Var = this.n;
        if (isEmpty) {
            kw2Var.run();
            return;
        }
        int length = sb.length();
        final lqb lqbVar = this.r;
        final ysb ysbVar = this.s;
        if (length < 4 || sb.length() > 32) {
            lqbVar.setText(ve6.M0(sb.length() < 4 ? 2131743301 : 2131743302, null));
            aub.X(lqbVar.getTextView(), ctb.q7, ysbVar);
            return;
        }
        lqbVar.setText(ve6.M0(2131743313, null));
        aub.X(lqbVar.getTextView(), ctb.B6, ysbVar);
        final int[] iArr = this.w;
        final int i = iArr[0];
        final Runnable[] runnableArr = this.x;
        final int[] iArr2 = this.y;
        final int i2 = this.E;
        final yd ydVar = this.F;
        final yx0 yx0Var = this.G;
        Runnable runnable = new Runnable() { // from class: o13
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
                    hc hcVar = new hc(b);
                    final int[] iArr4 = iArr2;
                    final String[] strArr2 = strArr;
                    final o51 o51Var2 = o51Var;
                    final kw2 kw2Var2 = kw2Var;
                    final TreeSet treeSet2 = treeSet;
                    final yd ydVar2 = ydVar;
                    final ysb ysbVar2 = ysbVar;
                    final lqb lqbVar2 = lqbVar;
                    final yx0 yx0Var2 = yx0Var;
                    iArr4[0] = connectionsManager.sendRequestTyped(checkusername, hcVar, new lhc() { // from class: q13
                        @Override // lhc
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
                                o51 o51Var3 = o51Var2;
                                if (z) {
                                    strArr2[0] = str2;
                                    o51Var3.setEnabled(true);
                                    kw2Var2.run();
                                    return;
                                }
                                String str3 = tL_error == null ? "USERNAME_OCCUPIED" : tL_error.text;
                                int i6 = i5;
                                TreeSet treeSet3 = treeSet2;
                                yd ydVar3 = ydVar2;
                                ysb ysbVar3 = ysbVar2;
                                CharSequence d = w13.d(i6, str2, treeSet3, str3, ydVar3, ysbVar3);
                                CharSequence M0 = d != null ? d : ve6.M0(2131751684, null);
                                lqb lqbVar3 = lqbVar2;
                                lqbVar3.setText(M0);
                                aub.X(lqbVar3.getTextView(), ctb.q7, ysbVar3);
                                if (d != null || tL_error == null) {
                                    return;
                                }
                                o51Var3.setEnabled(true);
                                yo8.u(yx0Var2.E, ysbVar3, tL_error, false);
                            }
                        }
                    });
                }
            }
        };
        runnableArr[0] = runnable;
        gl.e3(runnable, 300L);
    }
}
