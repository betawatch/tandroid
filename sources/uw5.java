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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class uw5 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ uw5(qh7 qh7Var, wd wdVar, gw1 gw1Var, nn1 nn1Var, long j, rz rzVar) {
        this.a = (byte) 1;
        this.d = qh7Var;
        this.b = wdVar;
        this.e = gw1Var;
        this.f = nn1Var;
        this.c = j;
        this.g = rzVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d2  */
    @Override // mkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        switch (this.a) {
            case 0:
                ul.e3(new hu6(this.d, this.b, this.e, this.c, this.f, this.g, obj, (byte) 2));
                break;
            case 1:
                final qh7 qh7Var = (qh7) this.d;
                wd wdVar = (wd) this.b;
                gw1 gw1Var = (gw1) this.e;
                nn1 nn1Var = (nn1) this.f;
                final long j = this.c;
                final rz rzVar = (rz) this.g;
                final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                if (wdVar != null) {
                    wdVar.d(200L);
                }
                Context parentActivity = gw1Var.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = ul.X(LaunchActivity.H1);
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.H1;
                }
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                final Context context = parentActivity;
                e S = LaunchActivity.S();
                final nvb resourceProvider = S == null ? null : S.getResourceProvider();
                final boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(context);
                boolean z = qh7Var.n4.l.f && !TextUtils.isEmpty(qh7Var.n4.a3.f);
                boolean z2 = (contentsettings == null || !contentsettings.sensitive_can_change) && z;
                if (!z) {
                    if (contentsettings != null && contentsettings.sensitive_can_change) {
                        ni2 ni2Var = new ni2(1, resourceProvider, context);
                        ni2Var.setBackground(svb.M0(false));
                        ni2Var.e(fg6.M0(2131748226, null), "", zArr[0], false, false);
                        ni2Var.setPadding(fg6.a0 ? ul.M(16.0f) : ul.M(8.0f), 0, fg6.a0 ? ul.M(8.0f) : ul.M(16.0f), 0);
                        frameLayout.addView(ni2Var, n0f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                        ni2Var.setOnClickListener(new re(zArr, (byte) 10));
                        i = 1;
                        final boolean[] zArr2 = new boolean[i];
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, resourceProvider, context);
                        alertDialog$Builder.a.S = fg6.M0(2131748221, null);
                        alertDialog$Builder.a.U = fg6.M0(!z2 ? 2131748223 : 2131748224, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.a.H = (byte) 9;
                        alertDialog$Builder.g(fg6.M0(!z2 ? 2131748222 : 2131752563, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new vf(zArr2, nn1Var, (byte) 12));
                        if (!z2) {
                            final boolean z3 = z;
                            alertDialog$Builder.j(fg6.M0(2131748225, null), new td() { // from class: je7
                                @Override // td
                                public final void r(wd wdVar2, int i2) {
                                    TL_account.contentSettings contentsettings2;
                                    qh7 qh7Var2 = qh7.this;
                                    boolean z4 = z3;
                                    long j2 = j;
                                    boolean[] zArr3 = zArr2;
                                    rz rzVar2 = rzVar;
                                    if (z4 || (zArr[0] && (contentsettings2 = contentsettings) != null && contentsettings2.sensitive_can_change)) {
                                        ThemeActivity.H0(qh7Var2.currentAccount, resourceProvider, new jcc(qh7Var2, j2, zArr3, rzVar2, (byte) 6), context);
                                        return;
                                    }
                                    qh7Var2.P4.add(Long.valueOf(j2));
                                    zArr3[0] = true;
                                    rzVar2.run();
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
                alertDialog$Builder2.a.S = fg6.M0(2131748221, null);
                alertDialog$Builder2.a.U = fg6.M0(!z2 ? 2131748223 : 2131748224, null);
                alertDialog$Builder2.n(frameLayout);
                alertDialog$Builder2.a.H = (byte) 9;
                alertDialog$Builder2.g(fg6.M0(!z2 ? 2131748222 : 2131752563, null), null);
                alertDialog$Builder2.a.setOnDismissListener(new vf(zArr22, nn1Var, (byte) 12));
                if (!z2) {
                }
                alertDialog$Builder2.o();
                break;
            case 2:
                m2b m2bVar = (m2b) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                wd wdVar2 = (wd) this.b;
                z05 z05Var = (z05) this.f;
                long j2 = this.c;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) this.g;
                Long l = (Long) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    wdVar2.dismiss();
                    if (m2bVar.isShowing() && z05Var.isShowing()) {
                        int i2 = m2bVar.a;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ul.U2(fg6.a0(null, null, 2131749852, m2bVar.n1(), j2 >= 0 ? ijc.l(qh7.s1(i2).X1(Long.valueOf(j2))) : ai3.r(i2, j2))));
                        if (l.longValue() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append(fg6.V(null, null, 2131742664, c.w(l.longValue(), false)));
                        }
                        m2bVar.W1(j2, 0L, spannableStringBuilder, false, new v98(m2bVar, j2, stargiftdepositpayload, l, z05Var));
                        break;
                    }
                }
                break;
            default:
                ul.e3(new hu6(this.d, obj, this.b, this.e, this.c, this.f, this.g, (byte) 6));
                break;
        }
    }

    public /* synthetic */ uw5(m2b m2bVar, boolean[] zArr, wd wdVar, z05 z05Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = m2bVar;
        this.e = zArr;
        this.b = wdVar;
        this.f = z05Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public /* synthetic */ uw5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
