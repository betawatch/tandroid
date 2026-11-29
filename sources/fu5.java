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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fu5 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ fu5(ye7 ye7Var, ie ieVar, zv1 zv1Var, go1 go1Var, long j, mz mzVar) {
        this.a = (byte) 1;
        this.d = ye7Var;
        this.b = ieVar;
        this.e = zv1Var;
        this.f = go1Var;
        this.c = j;
        this.g = mzVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d2  */
    @Override // rfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        switch (this.a) {
            case 0:
                hm.c3(new qr6(this.d, this.b, this.e, this.c, this.f, this.g, obj, (byte) 2));
                break;
            case 1:
                final ye7 ye7Var = (ye7) this.d;
                ie ieVar = (ie) this.b;
                zv1 zv1Var = (zv1) this.e;
                go1 go1Var = (go1) this.f;
                final long j = this.c;
                final mz mzVar = (mz) this.g;
                final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                if (ieVar != null) {
                    ieVar.b(200L);
                }
                Context parentActivity = zv1Var.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = hm.W(LaunchActivity.H1);
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.H1;
                }
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                final Context context = parentActivity;
                e S = LaunchActivity.S();
                final wqb resourceProvider = S == null ? null : S.getResourceProvider();
                final boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(context);
                boolean z = ye7Var.m4.l.f && !TextUtils.isEmpty(ye7Var.m4.X2.f);
                boolean z2 = (contentsettings == null || !contentsettings.sensitive_can_change) && z;
                if (!z) {
                    if (contentsettings != null && contentsettings.sensitive_can_change) {
                        ai2 ai2Var = new ai2(1, resourceProvider, context);
                        ai2Var.setBackground(brb.L0(false));
                        ai2Var.e(nd6.M0(2131748204, null), "", zArr[0], false, false);
                        ai2Var.setPadding(nd6.a0 ? hm.L(16.0f) : hm.L(8.0f), 0, nd6.a0 ? hm.L(8.0f) : hm.L(16.0f), 0);
                        frameLayout.addView(ai2Var, dve.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                        ai2Var.setOnClickListener(new df(zArr, (byte) 10));
                        i = 1;
                        final boolean[] zArr2 = new boolean[i];
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, resourceProvider, context);
                        alertDialog$Builder.a.S = nd6.M0(2131748199, null);
                        alertDialog$Builder.a.U = nd6.M0(!z2 ? 2131748201 : 2131748202, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.a.H = (byte) 9;
                        alertDialog$Builder.g(nd6.M0(!z2 ? 2131748200 : 2131752538, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new hg(zArr2, go1Var, (byte) 12));
                        if (!z2) {
                            final boolean z3 = z;
                            alertDialog$Builder.j(nd6.M0(2131748203, null), new fe() { // from class: fc7
                                @Override // fe
                                public final void v(ie ieVar2, int i2) {
                                    TL_account.contentSettings contentsettings2;
                                    ye7 ye7Var2 = ye7.this;
                                    boolean z4 = z3;
                                    long j2 = j;
                                    boolean[] zArr3 = zArr2;
                                    mz mzVar2 = mzVar;
                                    if (z4 || (zArr[0] && (contentsettings2 = contentsettings) != null && contentsettings2.sensitive_can_change)) {
                                        ThemeActivity.H0(ye7Var2.currentAccount, resourceProvider, new s7c(ye7Var2, j2, zArr3, mzVar2, (byte) 6), context);
                                        return;
                                    }
                                    ye7Var2.M4.add(Long.valueOf(j2));
                                    zArr3[0] = true;
                                    mzVar2.run();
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
                alertDialog$Builder2.a.S = nd6.M0(2131748199, null);
                alertDialog$Builder2.a.U = nd6.M0(!z2 ? 2131748201 : 2131748202, null);
                alertDialog$Builder2.n(frameLayout);
                alertDialog$Builder2.a.H = (byte) 9;
                alertDialog$Builder2.g(nd6.M0(!z2 ? 2131748200 : 2131752538, null), null);
                alertDialog$Builder2.a.setOnDismissListener(new hg(zArr22, go1Var, (byte) 12));
                if (!z2) {
                }
                alertDialog$Builder2.o();
                break;
            case 2:
                sxa sxaVar = (sxa) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                ie ieVar2 = (ie) this.b;
                uy4 uy4Var = (uy4) this.f;
                long j2 = this.c;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) this.g;
                Long l = (Long) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    ieVar2.dismiss();
                    if (sxaVar.isShowing() && uy4Var.isShowing()) {
                        int i2 = sxaVar.a;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hm.S2(nd6.a0(null, null, 2131749827, sxaVar.t1(), j2 >= 0 ? nec.l(ye7.t1(i2).Y1(Long.valueOf(j2))) : fh3.r(i2, j2))));
                        if (l.longValue() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append(nd6.V(null, null, 2131742690, c.w(l.longValue(), false)));
                        }
                        sxaVar.c2(j2, 0L, spannableStringBuilder, false, new o58(sxaVar, j2, stargiftdepositpayload, l, uy4Var));
                        break;
                    }
                }
                break;
            default:
                hm.c3(new qr6(this.d, obj, this.b, this.e, this.c, this.f, this.g, (byte) 6));
                break;
        }
    }

    public /* synthetic */ fu5(sxa sxaVar, boolean[] zArr, ie ieVar, uy4 uy4Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = sxaVar;
        this.e = zArr;
        this.b = ieVar;
        this.f = uy4Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public /* synthetic */ fu5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
