// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ew5 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ew5(gg7 gg7Var, bf bfVar, wu1 wu1Var, om1 om1Var, long j, i00 i00Var) {
        this.a = (byte) 1;
        this.d = gg7Var;
        this.b = bfVar;
        this.e = wu1Var;
        this.f = om1Var;
        this.c = j;
        this.g = i00Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d4  */
    @Override // yjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        switch (this.a) {
            case 0:
                pm.h3(new gt6(this.d, this.b, this.e, this.c, this.f, this.g, obj, (byte) 2));
                break;
            case 1:
                final gg7 gg7Var = (gg7) this.d;
                bf bfVar = (bf) this.b;
                wu1 wu1Var = (wu1) this.e;
                om1 om1Var = (om1) this.f;
                final long j = this.c;
                final i00 i00Var = (i00) this.g;
                final bed bedVar = (bed) obj;
                if (bfVar != null) {
                    bfVar.b(200L);
                }
                Context parentActivity = wu1Var.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = pm.X(LaunchActivity.N1);
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.N1;
                }
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                final Context context = parentActivity;
                e T = LaunchActivity.T();
                final wue resourceProvider = T == null ? null : T.getResourceProvider();
                final boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(context);
                boolean z = gg7Var.r4.l.f && !TextUtils.isEmpty((String) gg7Var.r4.h3.g);
                boolean z2 = (bedVar == null || !bedVar.sensitive_can_change) && z;
                if (!z) {
                    if (bedVar != null && bedVar.sensitive_can_change) {
                        bh2 bh2Var = new bh2(1, resourceProvider, context);
                        bh2Var.setBackground(ave.L0(false));
                        bh2Var.e(rf6.M0(2131748088, null), "", zArr[0], false, false);
                        bh2Var.setPadding(rf6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, rf6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                        frameLayout.addView(bh2Var, g2i.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                        bh2Var.setOnClickListener(new nf(zArr, (byte) 10));
                        i = 1;
                        final boolean[] zArr2 = new boolean[i];
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, resourceProvider, context);
                        alertDialog$Builder.a.V = rf6.M0(2131748083, null);
                        alertDialog$Builder.a.X = rf6.M0(!z2 ? 2131748085 : 2131748086, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.a.K = (byte) 9;
                        alertDialog$Builder.g(rf6.M0(!z2 ? 2131748084 : 2131752532, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new ah(zArr2, om1Var, (byte) 12));
                        if (!z2) {
                            final boolean z3 = z;
                            alertDialog$Builder.j(rf6.M0(2131748087, null), new te() { // from class: gd7
                                @Override // te
                                public final void q(bf bfVar2, int i2) {
                                    bed bedVar2;
                                    gg7 gg7Var2 = gg7.this;
                                    boolean z4 = z3;
                                    long j2 = j;
                                    boolean[] zArr3 = zArr2;
                                    i00 i00Var2 = i00Var;
                                    if (z4 || (zArr[0] && (bedVar2 = bedVar) != null && bedVar2.sensitive_can_change)) {
                                        ThemeActivity.Q0(gg7Var2.currentAccount, resourceProvider, new sbf(gg7Var2, j2, zArr3, i00Var2, (byte) 6), context);
                                        return;
                                    }
                                    gg7Var2.T4.add(Long.valueOf(j2));
                                    zArr3[0] = true;
                                    i00Var2.run();
                                }
                            });
                        }
                        alertDialog$Builder.o();
                        break;
                    }
                } else {
                    zArr[0] = true;
                }
                i = 1;
                final boolean[] zArr22 = new boolean[i];
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, resourceProvider, context);
                alertDialog$Builder2.a.V = rf6.M0(2131748083, null);
                alertDialog$Builder2.a.X = rf6.M0(!z2 ? 2131748085 : 2131748086, null);
                alertDialog$Builder2.n(frameLayout);
                alertDialog$Builder2.a.K = (byte) 9;
                alertDialog$Builder2.g(rf6.M0(!z2 ? 2131748084 : 2131752532, null), null);
                alertDialog$Builder2.a.setOnDismissListener(new ah(zArr22, om1Var, (byte) 12));
                if (!z2) {
                }
                alertDialog$Builder2.o();
                break;
            case 2:
                zxa zxaVar = (zxa) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                bf bfVar2 = (bf) this.b;
                i15 i15Var = (i15) this.f;
                long j2 = this.c;
                drd drdVar = (drd) this.g;
                Long l = (Long) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    bfVar2.dismiss();
                    if (zxaVar.isShowing() && i15Var.isShowing()) {
                        int i2 = zxaVar.a;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pm.X2(rf6.a0(null, null, 2131749779, zxaVar.s1(), j2 >= 0 ? iif.l(gg7.w1(i2).b2(Long.valueOf(j2))) : nth.r(i2, j2))));
                        if (l.longValue() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append(rf6.V(null, null, 2131742477, c.y(l.longValue(), false)));
                        }
                        zxaVar.c2(j2, 0L, spannableStringBuilder, false, new x88(zxaVar, j2, drdVar, l, i15Var));
                        break;
                    }
                }
                break;
            default:
                pm.h3(new gt6(this.d, obj, this.b, this.e, this.c, this.f, this.g, (byte) 6));
                break;
        }
    }

    public /* synthetic */ ew5(zxa zxaVar, boolean[] zArr, bf bfVar, i15 i15Var, long j, drd drdVar) {
        this.a = (byte) 2;
        this.d = zxaVar;
        this.e = zArr;
        this.b = bfVar;
        this.f = i15Var;
        this.c = j;
        this.g = drdVar;
    }

    public /* synthetic */ ew5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
