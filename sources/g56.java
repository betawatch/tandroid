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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class g56 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ g56(cq7 cq7Var, ef efVar, wx1 wx1Var, vo1 vo1Var, long j, d10 d10Var) {
        this.a = (byte) 1;
        this.d = cq7Var;
        this.b = efVar;
        this.e = wx1Var;
        this.f = vo1Var;
        this.c = j;
        this.g = d10Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d2  */
    @Override // cxc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        switch (this.a) {
            case 0:
                cn.g3(new p27(this.d, this.b, this.e, this.c, this.f, this.g, obj, (byte) 2));
                break;
            case 1:
                final cq7 cq7Var = (cq7) this.d;
                ef efVar = (ef) this.b;
                wx1 wx1Var = (wx1) this.e;
                vo1 vo1Var = (vo1) this.f;
                final long j = this.c;
                final d10 d10Var = (d10) this.g;
                final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                if (efVar != null) {
                    efVar.b(200L);
                }
                Context parentActivity = wx1Var.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = cn.X(LaunchActivity.N1);
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.N1;
                }
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                final Context context = parentActivity;
                e T = LaunchActivity.T();
                final z6c resourceProvider = T == null ? null : T.getResourceProvider();
                final boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(context);
                boolean z = cq7Var.r4.l.f && !TextUtils.isEmpty(cq7Var.r4.e3.f);
                boolean z2 = (contentsettings == null || !contentsettings.sensitive_can_change) && z;
                if (!z) {
                    if (contentsettings != null && contentsettings.sensitive_can_change) {
                        hl2 hl2Var = new hl2(1, resourceProvider, context);
                        hl2Var.setBackground(d7c.L0(false));
                        hl2Var.e(uo6.M0(2131748121, null), "", zArr[0], false, false);
                        hl2Var.setPadding(uo6.a0 ? cn.M(16.0f) : cn.M(8.0f), 0, uo6.a0 ? cn.M(8.0f) : cn.M(16.0f), 0);
                        frameLayout.addView(hl2Var, eff.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                        hl2Var.setOnClickListener(new zf(zArr, (byte) 10));
                        i = 1;
                        final boolean[] zArr2 = new boolean[i];
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, resourceProvider, context);
                        alertDialog$Builder.a.V = uo6.M0(2131748116, null);
                        alertDialog$Builder.a.X = uo6.M0(!z2 ? 2131748118 : 2131748119, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.a.K = (byte) 9;
                        alertDialog$Builder.g(uo6.M0(!z2 ? 2131748117 : 2131752532, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new ch(zArr2, vo1Var, (byte) 12));
                        if (!z2) {
                            final boolean z3 = z;
                            alertDialog$Builder.j(uo6.M0(2131748120, null), new we() { // from class: nn7
                                @Override // we
                                public final void y(ef efVar2, int i2) {
                                    TL_account.contentSettings contentsettings2;
                                    cq7 cq7Var2 = cq7.this;
                                    boolean z4 = z3;
                                    long j2 = j;
                                    boolean[] zArr3 = zArr2;
                                    d10 d10Var2 = d10Var;
                                    if (z4 || (zArr[0] && (contentsettings2 = contentsettings) != null && contentsettings2.sensitive_can_change)) {
                                        ThemeActivity.Q0(cq7Var2.currentAccount, resourceProvider, new ooc(cq7Var2, j2, zArr3, d10Var2, (byte) 6), context);
                                        return;
                                    }
                                    cq7Var2.T4.add(Long.valueOf(j2));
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
                alertDialog$Builder2.a.V = uo6.M0(2131748116, null);
                alertDialog$Builder2.a.X = uo6.M0(!z2 ? 2131748118 : 2131748119, null);
                alertDialog$Builder2.n(frameLayout);
                alertDialog$Builder2.a.K = (byte) 9;
                alertDialog$Builder2.g(uo6.M0(!z2 ? 2131748117 : 2131752532, null), null);
                alertDialog$Builder2.a.setOnDismissListener(new ch(zArr22, vo1Var, (byte) 12));
                if (!z2) {
                }
                alertDialog$Builder2.o();
                break;
            case 2:
                ndb ndbVar = (ndb) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                ef efVar2 = (ef) this.b;
                e85 e85Var = (e85) this.f;
                long j2 = this.c;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) this.g;
                Long l = (Long) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    efVar2.dismiss();
                    if (ndbVar.isShowing() && e85Var.isShowing()) {
                        int i2 = ndbVar.a;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cn.W2(uo6.a0(null, null, 2131749779, ndbVar.r1(), j2 >= 0 ? lvc.l(cq7.w1(i2).b2(Long.valueOf(j2))) : im3.r(i2, j2))));
                        if (l.longValue() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append(uo6.V(null, null, 2131742514, c.y(l.longValue(), false)));
                        }
                        ndbVar.b2(j2, 0L, spannableStringBuilder, false, new bj8(ndbVar, j2, stargiftdepositpayload, l, e85Var));
                        break;
                    }
                }
                break;
            default:
                cn.g3(new p27(this.d, obj, this.b, this.e, this.c, this.f, this.g, (byte) 6));
                break;
        }
    }

    public /* synthetic */ g56(ndb ndbVar, boolean[] zArr, ef efVar, e85 e85Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = ndbVar;
        this.e = zArr;
        this.b = efVar;
        this.f = e85Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public /* synthetic */ g56(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
