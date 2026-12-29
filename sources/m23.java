// default package

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class m23 implements Runnable {
    public final /* synthetic */ int H;
    public final /* synthetic */ l23 I;
    public final /* synthetic */ dz0 J;
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ ww6 c;
    public final /* synthetic */ String[] d;
    public final /* synthetic */ w61 e;
    public final /* synthetic */ qx3 f;
    public final /* synthetic */ TreeSet h;
    public final /* synthetic */ ex2 n;
    public final /* synthetic */ fje r;
    public final /* synthetic */ ule s;
    public final /* synthetic */ int[] w;
    public final /* synthetic */ Runnable[] x;
    public final /* synthetic */ int[] y;

    public /* synthetic */ m23(boolean[] zArr, int[] iArr, ww6 ww6Var, String[] strArr, w61 w61Var, qx3 qx3Var, TreeSet treeSet, ex2 ex2Var, fje fjeVar, ule uleVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, l23 l23Var, dz0 dz0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = ww6Var;
        this.d = strArr;
        this.e = w61Var;
        this.f = qx3Var;
        this.h = treeSet;
        this.n = ex2Var;
        this.r = fjeVar;
        this.s = uleVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.H = i;
        this.I = l23Var;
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
        final w61 w61Var = this.e;
        w61Var.setLoading(false);
        w61Var.setEnabled(false);
        String charSequence = this.f.getText().toString();
        StringBuilder s = sh4.s(charSequence);
        boolean a = q23.a(charSequence, "bot");
        final TreeSet treeSet = this.h;
        s.append((a || q23.c(charSequence, treeSet) != null) ? "" : "bot");
        final String sb = s.toString();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        final ex2 ex2Var = this.n;
        if (isEmpty) {
            ex2Var.run();
            return;
        }
        int length = sb.length();
        final fje fjeVar = this.r;
        final ule uleVar = this.s;
        if (length < 4 || sb.length() > 32) {
            fjeVar.setText(fj6.M0(sb.length() < 4 ? 2131743069 : 2131743070, null));
            ane.X(fjeVar.getTextView(), yle.k7, uleVar);
            return;
        }
        fjeVar.setText(fj6.M0(2131743081, null));
        ane.X(fjeVar.getTextView(), yle.v6, uleVar);
        final int[] iArr = this.w;
        final int i = iArr[0];
        final Runnable[] runnableArr = this.x;
        final int[] iArr2 = this.y;
        final int i2 = this.H;
        final l23 l23Var = this.I;
        final dz0 dz0Var = this.J;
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
                    bsd bsdVar = new bsd();
                    final String str = sb;
                    bsdVar.username = str;
                    final int i5 = i2;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                    lc lcVar = new lc(b);
                    final int[] iArr4 = iArr2;
                    final String[] strArr2 = strArr;
                    final w61 w61Var2 = w61Var;
                    final ex2 ex2Var2 = ex2Var;
                    final TreeSet treeSet2 = treeSet;
                    final l23 l23Var2 = l23Var;
                    final ule uleVar2 = uleVar;
                    final fje fjeVar2 = fjeVar;
                    final dz0 dz0Var2 = dz0Var;
                    iArr4[0] = connectionsManager.sendRequestTyped(bsdVar, lcVar, new nbf() { // from class: j23
                        @Override // nbf
                        public final void a(Object obj, Object obj2) {
                            TLEnumObject tLEnumObject = (TLEnumObject) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            if (zArr2[0]) {
                                return;
                            }
                            if (i4 == iArr3[0]) {
                                iArr4[0] = -1;
                                boolean d = mob.d(psb.b, tLEnumObject);
                                String str2 = str;
                                w61 w61Var3 = w61Var2;
                                if (d) {
                                    strArr2[0] = str2;
                                    w61Var3.setEnabled(true);
                                    ex2Var2.run();
                                    return;
                                }
                                String str3 = tL_error == null ? "USERNAME_OCCUPIED" : tL_error.text;
                                int i6 = i5;
                                TreeSet treeSet3 = treeSet2;
                                l23 l23Var3 = l23Var2;
                                ule uleVar3 = uleVar2;
                                CharSequence d2 = q23.d(i6, str2, treeSet3, str3, l23Var3, uleVar3);
                                CharSequence M0 = d2 != null ? d2 : fj6.M0(2131751650, null);
                                fje fjeVar3 = fjeVar2;
                                fjeVar3.setText(M0);
                                ane.X(fjeVar3.getTextView(), yle.k7, uleVar3);
                                if (d2 != null || tL_error == null) {
                                    return;
                                }
                                w61Var3.setEnabled(true);
                                nu8.v(dz0Var2.H, uleVar3, tL_error, false);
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
