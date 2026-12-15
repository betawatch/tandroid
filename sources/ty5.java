// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ty5 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ty5(ij7 ij7Var, de deVar, gw1 gw1Var, on1 on1Var, long j, xz xzVar) {
        this.a = (byte) 1;
        this.d = ij7Var;
        this.b = deVar;
        this.e = gw1Var;
        this.f = on1Var;
        this.c = j;
        this.g = xzVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d2  */
    @Override // qmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        switch (this.a) {
            case 0:
                bm.f3(new vv6(this.d, this.b, this.e, this.c, this.f, this.g, obj, (byte) 2));
                break;
            case 1:
                final ij7 ij7Var = (ij7) this.d;
                de deVar = (de) this.b;
                gw1 gw1Var = (gw1) this.e;
                on1 on1Var = (on1) this.f;
                final long j = this.c;
                final xz xzVar = (xz) this.g;
                final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                if (deVar != null) {
                    deVar.b(200L);
                }
                Context parentActivity = gw1Var.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = bm.X(LaunchActivity.I1);
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.I1;
                }
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                final Context context = parentActivity;
                e S = LaunchActivity.S();
                final rxb resourceProvider = S == null ? null : S.getResourceProvider();
                final boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(context);
                boolean z = ij7Var.n4.l.f && !TextUtils.isEmpty(ij7Var.n4.Y2.f);
                boolean z2 = (contentsettings == null || !contentsettings.sensitive_can_change) && z;
                if (!z) {
                    if (contentsettings != null && contentsettings.sensitive_can_change) {
                        dj2 dj2Var = new dj2(1, resourceProvider, context);
                        dj2Var.setBackground(vxb.K0(false));
                        dj2Var.e(fi6.M0(2131748200, null), "", zArr[0], false, false);
                        dj2Var.setPadding(fi6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, fi6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                        frameLayout.addView(dj2Var, x2f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                        dj2Var.setOnClickListener(new xe(zArr, (byte) 10));
                        i = 1;
                        final boolean[] zArr2 = new boolean[i];
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, resourceProvider, context);
                        alertDialog$Builder.a.S = fi6.M0(2131748195, null);
                        alertDialog$Builder.a.U = fi6.M0(!z2 ? 2131748197 : 2131748198, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.a.H = (byte) 9;
                        alertDialog$Builder.g(fi6.M0(!z2 ? 2131748196 : 2131752564, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new bg(zArr2, on1Var, (byte) 12));
                        if (!z2) {
                            final boolean z3 = z;
                            alertDialog$Builder.j(fi6.M0(2131748199, null), new vd() { // from class: zf7
                                @Override // vd
                                public final void o(de deVar2, int i2) {
                                    TL_account.contentSettings contentsettings2;
                                    ij7 ij7Var2 = ij7.this;
                                    boolean z4 = z3;
                                    long j2 = j;
                                    boolean[] zArr3 = zArr2;
                                    xz xzVar2 = xzVar;
                                    if (z4 || (zArr[0] && (contentsettings2 = contentsettings) != null && contentsettings2.sensitive_can_change)) {
                                        ThemeActivity.J0(ij7Var2.currentAccount, resourceProvider, new qec(ij7Var2, j2, zArr3, xzVar2, (byte) 6), context);
                                        return;
                                    }
                                    ij7Var2.P4.add(Long.valueOf(j2));
                                    zArr3[0] = true;
                                    xzVar2.run();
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
                alertDialog$Builder2.a.S = fi6.M0(2131748195, null);
                alertDialog$Builder2.a.U = fi6.M0(!z2 ? 2131748197 : 2131748198, null);
                alertDialog$Builder2.n(frameLayout);
                alertDialog$Builder2.a.H = (byte) 9;
                alertDialog$Builder2.g(fi6.M0(!z2 ? 2131748196 : 2131752564, null), null);
                alertDialog$Builder2.a.setOnDismissListener(new bg(zArr22, on1Var, (byte) 12));
                if (!z2) {
                }
                alertDialog$Builder2.o();
                break;
            case 2:
                p4b p4bVar = (p4b) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                de deVar2 = (de) this.b;
                r25 r25Var = (r25) this.f;
                long j2 = this.c;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) this.g;
                Long l = (Long) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    deVar2.dismiss();
                    if (p4bVar.isShowing() && r25Var.isShowing()) {
                        int i2 = p4bVar.a;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.V2(fi6.a0(null, null, 2131749850, p4bVar.o1(), j2 >= 0 ? klc.l(ij7.s1(i2).X1(Long.valueOf(j2))) : ri3.r(i2, j2))));
                        if (l.longValue() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append(fi6.V(null, null, 2131742624, c.w(l.longValue(), false)));
                        }
                        p4bVar.Y1(j2, 0L, spannableStringBuilder, false, new tb8(p4bVar, j2, stargiftdepositpayload, l, r25Var));
                        break;
                    }
                }
                break;
            default:
                bm.f3(new vv6(this.d, obj, this.b, this.e, this.c, this.f, this.g, (byte) 6));
                break;
        }
    }

    public /* synthetic */ ty5(p4b p4bVar, boolean[] zArr, de deVar, r25 r25Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = p4bVar;
        this.e = zArr;
        this.b = deVar;
        this.f = r25Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public /* synthetic */ ty5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
