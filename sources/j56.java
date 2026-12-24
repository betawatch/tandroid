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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j56 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ j56(pq7 pq7Var, ef efVar, yx1 yx1Var, xo1 xo1Var, long j, d10 d10Var) {
        this.a = (byte) 1;
        this.d = pq7Var;
        this.b = efVar;
        this.e = yx1Var;
        this.f = xo1Var;
        this.c = j;
        this.g = d10Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d2  */
    @Override // kyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        switch (this.a) {
            case 0:
                cn.g3(new d37(this.d, this.b, this.e, this.c, this.f, this.g, obj, (byte) 2));
                break;
            case 1:
                final pq7 pq7Var = (pq7) this.d;
                ef efVar = (ef) this.b;
                yx1 yx1Var = (yx1) this.e;
                xo1 xo1Var = (xo1) this.f;
                final long j = this.c;
                final d10 d10Var = (d10) this.g;
                final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                if (efVar != null) {
                    efVar.b(200L);
                }
                Context parentActivity = yx1Var.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = cn.X(LaunchActivity.O1);
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.O1;
                }
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                final Context context = parentActivity;
                e T = LaunchActivity.T();
                final h8c resourceProvider = T == null ? null : T.getResourceProvider();
                final boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(context);
                boolean z = pq7Var.r4.l.f && !TextUtils.isEmpty(pq7Var.r4.e3.f);
                boolean z2 = (contentsettings == null || !contentsettings.sensitive_can_change) && z;
                if (!z) {
                    if (contentsettings != null && contentsettings.sensitive_can_change) {
                        jl2 jl2Var = new jl2(1, resourceProvider, context);
                        jl2Var.setBackground(l8c.L0(false));
                        jl2Var.e(xo6.M0(2131748118, null), "", zArr[0], false, false);
                        jl2Var.setPadding(xo6.a0 ? cn.M(16.0f) : cn.M(8.0f), 0, xo6.a0 ? cn.M(8.0f) : cn.M(16.0f), 0);
                        frameLayout.addView(jl2Var, mgf.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                        jl2Var.setOnClickListener(new zf(zArr, (byte) 10));
                        i = 1;
                        final boolean[] zArr2 = new boolean[i];
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, resourceProvider, context);
                        alertDialog$Builder.a.V = xo6.M0(2131748113, null);
                        alertDialog$Builder.a.X = xo6.M0(!z2 ? 2131748115 : 2131748116, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.a.K = (byte) 9;
                        alertDialog$Builder.g(xo6.M0(!z2 ? 2131748114 : 2131752532, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new ch(zArr2, xo1Var, (byte) 12));
                        if (!z2) {
                            final boolean z3 = z;
                            alertDialog$Builder.j(xo6.M0(2131748117, null), new we() { // from class: bo7
                                @Override // we
                                public final void y(ef efVar2, int i2) {
                                    TL_account.contentSettings contentsettings2;
                                    pq7 pq7Var2 = pq7.this;
                                    boolean z4 = z3;
                                    long j2 = j;
                                    boolean[] zArr3 = zArr2;
                                    d10 d10Var2 = d10Var;
                                    if (z4 || (zArr[0] && (contentsettings2 = contentsettings) != null && contentsettings2.sensitive_can_change)) {
                                        ThemeActivity.Q0(pq7Var2.currentAccount, resourceProvider, new xpc(pq7Var2, j2, zArr3, d10Var2, (byte) 6), context);
                                        return;
                                    }
                                    pq7Var2.T4.add(Long.valueOf(j2));
                                    zArr3[0] = true;
                                    d10Var2.run();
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
                alertDialog$Builder2.a.V = xo6.M0(2131748113, null);
                alertDialog$Builder2.a.X = xo6.M0(!z2 ? 2131748115 : 2131748116, null);
                alertDialog$Builder2.n(frameLayout);
                alertDialog$Builder2.a.K = (byte) 9;
                alertDialog$Builder2.g(xo6.M0(!z2 ? 2131748114 : 2131752532, null), null);
                alertDialog$Builder2.a.setOnDismissListener(new ch(zArr22, xo1Var, (byte) 12));
                if (!z2) {
                }
                alertDialog$Builder2.o();
                break;
            case 2:
                meb mebVar = (meb) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                ef efVar2 = (ef) this.b;
                g85 g85Var = (g85) this.f;
                long j2 = this.c;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) this.g;
                Long l = (Long) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    efVar2.dismiss();
                    if (mebVar.isShowing() && g85Var.isShowing()) {
                        int i2 = mebVar.a;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cn.W2(xo6.a0(null, null, 2131749780, mebVar.r1(), j2 >= 0 ? uwc.l(pq7.v1(i2).a2(Long.valueOf(j2))) : km3.r(i2, j2))));
                        if (l.longValue() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append(xo6.V(null, null, 2131742511, c.y(l.longValue(), false)));
                        }
                        mebVar.b2(j2, 0L, spannableStringBuilder, false, new dk8(mebVar, j2, stargiftdepositpayload, l, g85Var));
                        break;
                    }
                }
                break;
            default:
                cn.g3(new d37(this.d, obj, this.b, this.e, this.c, this.f, this.g, (byte) 6));
                break;
        }
    }

    public /* synthetic */ j56(meb mebVar, boolean[] zArr, ef efVar, g85 g85Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = mebVar;
        this.e = zArr;
        this.b = efVar;
        this.f = g85Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public /* synthetic */ j56(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
