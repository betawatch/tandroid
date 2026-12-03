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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hw5 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ hw5(ah7 ah7Var, qd qdVar, cw1 cw1Var, no1 no1Var, long j, mz mzVar) {
        this.a = (byte) 1;
        this.d = ah7Var;
        this.b = qdVar;
        this.e = cw1Var;
        this.f = no1Var;
        this.c = j;
        this.g = mzVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d2  */
    @Override // qic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        switch (this.a) {
            case 0:
                pl.e3(new rt6(this.d, this.b, this.e, this.c, this.f, this.g, obj, (byte) 2));
                break;
            case 1:
                final ah7 ah7Var = (ah7) this.d;
                qd qdVar = (qd) this.b;
                cw1 cw1Var = (cw1) this.e;
                no1 no1Var = (no1) this.f;
                final long j = this.c;
                final mz mzVar = (mz) this.g;
                final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                if (qdVar != null) {
                    qdVar.b(200L);
                }
                Context parentActivity = cw1Var.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = pl.X(LaunchActivity.H1);
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.H1;
                }
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                final Context context = parentActivity;
                e S = LaunchActivity.S();
                final stb resourceProvider = S == null ? null : S.getResourceProvider();
                final boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(context);
                boolean z = ah7Var.n4.l.f && !TextUtils.isEmpty(ah7Var.n4.Z2.f);
                boolean z2 = (contentsettings == null || !contentsettings.sensitive_can_change) && z;
                if (!z) {
                    if (contentsettings != null && contentsettings.sensitive_can_change) {
                        ji2 ji2Var = new ji2(1, resourceProvider, context);
                        ji2Var.setBackground(wtb.L0(false));
                        ji2Var.e(qf6.M0(2131748225, null), "", zArr[0], false, false);
                        ji2Var.setPadding(qf6.a0 ? pl.M(16.0f) : pl.M(8.0f), 0, qf6.a0 ? pl.M(8.0f) : pl.M(16.0f), 0);
                        frameLayout.addView(ji2Var, sye.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                        ji2Var.setOnClickListener(new le(zArr, (byte) 10));
                        i = 1;
                        final boolean[] zArr2 = new boolean[i];
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, resourceProvider, context);
                        alertDialog$Builder.a.S = qf6.M0(2131748220, null);
                        alertDialog$Builder.a.U = qf6.M0(!z2 ? 2131748222 : 2131748223, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.a.H = (byte) 9;
                        alertDialog$Builder.g(qf6.M0(!z2 ? 2131748221 : 2131752562, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new pf(zArr2, no1Var, (byte) 12));
                        if (!z2) {
                            final boolean z3 = z;
                            alertDialog$Builder.j(qf6.M0(2131748224, null), new nd() { // from class: he7
                                @Override // nd
                                public final void n(qd qdVar2, int i2) {
                                    TL_account.contentSettings contentsettings2;
                                    ah7 ah7Var2 = ah7.this;
                                    boolean z4 = z3;
                                    long j2 = j;
                                    boolean[] zArr3 = zArr2;
                                    mz mzVar2 = mzVar;
                                    if (z4 || (zArr[0] && (contentsettings2 = contentsettings) != null && contentsettings2.sensitive_can_change)) {
                                        ThemeActivity.H0(ah7Var2.currentAccount, resourceProvider, new qac(ah7Var2, j2, zArr3, mzVar2, (byte) 6), context);
                                        return;
                                    }
                                    ah7Var2.N4.add(Long.valueOf(j2));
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
                alertDialog$Builder2.a.S = qf6.M0(2131748220, null);
                alertDialog$Builder2.a.U = qf6.M0(!z2 ? 2131748222 : 2131748223, null);
                alertDialog$Builder2.n(frameLayout);
                alertDialog$Builder2.a.H = (byte) 9;
                alertDialog$Builder2.g(qf6.M0(!z2 ? 2131748221 : 2131752562, null), null);
                alertDialog$Builder2.a.setOnDismissListener(new pf(zArr22, no1Var, (byte) 12));
                if (!z2) {
                }
                alertDialog$Builder2.o();
                break;
            case 2:
                q0b q0bVar = (q0b) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                qd qdVar2 = (qd) this.b;
                l05 l05Var = (l05) this.f;
                long j2 = this.c;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) this.g;
                Long l = (Long) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    qdVar2.dismiss();
                    if (q0bVar.isShowing() && l05Var.isShowing()) {
                        int i2 = q0bVar.a;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pl.U2(qf6.a0(null, null, 2131749851, q0bVar.n1(), j2 >= 0 ? mhc.l(ah7.s1(i2).X1(Long.valueOf(j2))) : vh3.r(i2, j2))));
                        if (l.longValue() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append(qf6.V(null, null, 2131742705, c.w(l.longValue(), false)));
                        }
                        q0bVar.W1(j2, 0L, spannableStringBuilder, false, new g88(q0bVar, j2, stargiftdepositpayload, l, l05Var));
                        break;
                    }
                }
                break;
            default:
                pl.e3(new rt6(this.d, obj, this.b, this.e, this.c, this.f, this.g, (byte) 6));
                break;
        }
    }

    public /* synthetic */ hw5(q0b q0bVar, boolean[] zArr, qd qdVar, l05 l05Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = q0bVar;
        this.e = zArr;
        this.b = qdVar;
        this.f = l05Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public /* synthetic */ hw5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
