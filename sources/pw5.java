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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pw5 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ pw5(kh7 kh7Var, qd qdVar, bw1 bw1Var, hn1 hn1Var, long j, mz mzVar) {
        this.a = (byte) 1;
        this.d = kh7Var;
        this.b = qdVar;
        this.e = bw1Var;
        this.f = hn1Var;
        this.c = j;
        this.g = mzVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d2  */
    @Override // fkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        switch (this.a) {
            case 0:
                pl.e3(new bu6(this.d, this.b, this.e, this.c, this.f, this.g, obj, (byte) 2));
                break;
            case 1:
                final kh7 kh7Var = (kh7) this.d;
                qd qdVar = (qd) this.b;
                bw1 bw1Var = (bw1) this.e;
                hn1 hn1Var = (hn1) this.f;
                final long j = this.c;
                final mz mzVar = (mz) this.g;
                final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                if (qdVar != null) {
                    qdVar.b(200L);
                }
                Context parentActivity = bw1Var.getParentActivity();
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
                final hvb resourceProvider = S == null ? null : S.getResourceProvider();
                final boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(context);
                boolean z = kh7Var.n4.l.f && !TextUtils.isEmpty(kh7Var.n4.a3.f);
                boolean z2 = (contentsettings == null || !contentsettings.sensitive_can_change) && z;
                if (!z) {
                    if (contentsettings != null && contentsettings.sensitive_can_change) {
                        ii2 ii2Var = new ii2(1, resourceProvider, context);
                        ii2Var.setBackground(lvb.L0(false));
                        ii2Var.e(ag6.M0(2131748225, null), "", zArr[0], false, false);
                        ii2Var.setPadding(ag6.a0 ? pl.M(16.0f) : pl.M(8.0f), 0, ag6.a0 ? pl.M(8.0f) : pl.M(16.0f), 0);
                        frameLayout.addView(ii2Var, j0f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                        ii2Var.setOnClickListener(new le(zArr, (byte) 10));
                        i = 1;
                        final boolean[] zArr2 = new boolean[i];
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, resourceProvider, context);
                        alertDialog$Builder.a.S = ag6.M0(2131748220, null);
                        alertDialog$Builder.a.U = ag6.M0(!z2 ? 2131748222 : 2131748223, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.a.H = (byte) 9;
                        alertDialog$Builder.g(ag6.M0(!z2 ? 2131748221 : 2131752562, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new pf(zArr2, hn1Var, (byte) 12));
                        if (!z2) {
                            final boolean z3 = z;
                            alertDialog$Builder.j(ag6.M0(2131748224, null), new nd() { // from class: oe7
                                @Override // nd
                                public final void n(qd qdVar2, int i2) {
                                    TL_account.contentSettings contentsettings2;
                                    kh7 kh7Var2 = kh7.this;
                                    boolean z4 = z3;
                                    long j2 = j;
                                    boolean[] zArr3 = zArr2;
                                    mz mzVar2 = mzVar;
                                    if (z4 || (zArr[0] && (contentsettings2 = contentsettings) != null && contentsettings2.sensitive_can_change)) {
                                        ThemeActivity.H0(kh7Var2.currentAccount, resourceProvider, new dcc(kh7Var2, j2, zArr3, mzVar2, (byte) 6), context);
                                        return;
                                    }
                                    kh7Var2.N4.add(Long.valueOf(j2));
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
                alertDialog$Builder2.a.S = ag6.M0(2131748220, null);
                alertDialog$Builder2.a.U = ag6.M0(!z2 ? 2131748222 : 2131748223, null);
                alertDialog$Builder2.n(frameLayout);
                alertDialog$Builder2.a.H = (byte) 9;
                alertDialog$Builder2.g(ag6.M0(!z2 ? 2131748221 : 2131752562, null), null);
                alertDialog$Builder2.a.setOnDismissListener(new pf(zArr22, hn1Var, (byte) 12));
                if (!z2) {
                }
                alertDialog$Builder2.o();
                break;
            case 2:
                d2b d2bVar = (d2b) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                qd qdVar2 = (qd) this.b;
                t05 t05Var = (t05) this.f;
                long j2 = this.c;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) this.g;
                Long l = (Long) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    qdVar2.dismiss();
                    if (d2bVar.isShowing() && t05Var.isShowing()) {
                        int i2 = d2bVar.a;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pl.U2(ag6.a0(null, null, 2131749851, d2bVar.n1(), j2 >= 0 ? bjc.l(kh7.s1(i2).X1(Long.valueOf(j2))) : uh3.r(i2, j2))));
                        if (l.longValue() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append(ag6.V(null, null, 2131742663, c.w(l.longValue(), false)));
                        }
                        d2bVar.W1(j2, 0L, spannableStringBuilder, false, new o98(d2bVar, j2, stargiftdepositpayload, l, t05Var));
                        break;
                    }
                }
                break;
            default:
                pl.e3(new bu6(this.d, obj, this.b, this.e, this.c, this.f, this.g, (byte) 6));
                break;
        }
    }

    public /* synthetic */ pw5(d2b d2bVar, boolean[] zArr, qd qdVar, t05 t05Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = d2bVar;
        this.e = zArr;
        this.b = qdVar;
        this.f = t05Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public /* synthetic */ pw5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
