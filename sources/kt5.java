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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kt5 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ kt5(ce7 ce7Var, hd hdVar, cv1 cv1Var, in1 in1Var, long j, my myVar) {
        this.a = (byte) 1;
        this.d = ce7Var;
        this.b = hdVar;
        this.e = cv1Var;
        this.f = in1Var;
        this.c = j;
        this.g = myVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d2  */
    @Override // gfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        switch (this.a) {
            case 0:
                gl.d3(new wq6(this.d, this.b, this.e, this.c, this.f, this.g, obj, (byte) 2));
                break;
            case 1:
                final ce7 ce7Var = (ce7) this.d;
                hd hdVar = (hd) this.b;
                cv1 cv1Var = (cv1) this.e;
                in1 in1Var = (in1) this.f;
                final long j = this.c;
                final my myVar = (my) this.g;
                final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                if (hdVar != null) {
                    hdVar.b(200L);
                }
                Context parentActivity = cv1Var.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = gl.X(LaunchActivity.H1);
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.H1;
                }
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                final Context context = parentActivity;
                e S = LaunchActivity.S();
                final kqb resourceProvider = S == null ? null : S.getResourceProvider();
                final boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(context);
                boolean z = ce7Var.l4.l.f && !TextUtils.isEmpty(ce7Var.l4.X2.f);
                boolean z2 = (contentsettings == null || !contentsettings.sensitive_can_change) && z;
                if (!z) {
                    if (contentsettings != null && contentsettings.sensitive_can_change) {
                        bh2 bh2Var = new bh2(1, resourceProvider, context);
                        bh2Var.setBackground(pqb.L0(false));
                        bh2Var.e(sc6.M0(2131748228, null), "", zArr[0], false, false);
                        bh2Var.setPadding(sc6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, sc6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                        frameLayout.addView(bh2Var, que.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                        bh2Var.setOnClickListener(new ce(zArr, (byte) 10));
                        i = 1;
                        final boolean[] zArr2 = new boolean[i];
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, resourceProvider, context);
                        alertDialog$Builder.a.S = sc6.M0(2131748223, null);
                        alertDialog$Builder.a.U = sc6.M0(!z2 ? 2131748225 : 2131748226, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.a.H = (byte) 9;
                        alertDialog$Builder.g(sc6.M0(!z2 ? 2131748224 : 2131752562, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new ff(zArr2, in1Var, (byte) 12));
                        if (!z2) {
                            final boolean z3 = z;
                            alertDialog$Builder.j(sc6.M0(2131748227, null), new ed() { // from class: ib7
                                @Override // ed
                                public final void w(hd hdVar2, int i2) {
                                    TL_account.contentSettings contentsettings2;
                                    ce7 ce7Var2 = ce7.this;
                                    boolean z4 = z3;
                                    long j2 = j;
                                    boolean[] zArr3 = zArr2;
                                    my myVar2 = myVar;
                                    if (z4 || (zArr[0] && (contentsettings2 = contentsettings) != null && contentsettings2.sensitive_can_change)) {
                                        ThemeActivity.G0(ce7Var2.currentAccount, resourceProvider, new i7c(ce7Var2, j2, zArr3, myVar2, (byte) 6), context);
                                        return;
                                    }
                                    ce7Var2.L4.add(Long.valueOf(j2));
                                    zArr3[0] = true;
                                    myVar2.run();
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
                alertDialog$Builder2.a.S = sc6.M0(2131748223, null);
                alertDialog$Builder2.a.U = sc6.M0(!z2 ? 2131748225 : 2131748226, null);
                alertDialog$Builder2.n(frameLayout);
                alertDialog$Builder2.a.H = (byte) 9;
                alertDialog$Builder2.g(sc6.M0(!z2 ? 2131748224 : 2131752562, null), null);
                alertDialog$Builder2.a.setOnDismissListener(new ff(zArr22, in1Var, (byte) 12));
                if (!z2) {
                }
                alertDialog$Builder2.o();
                break;
            case 2:
                kxa kxaVar = (kxa) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                hd hdVar2 = (hd) this.b;
                yx4 yx4Var = (yx4) this.f;
                long j2 = this.c;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) this.g;
                Long l = (Long) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    hdVar2.dismiss();
                    if (kxaVar.isShowing() && yx4Var.isShowing()) {
                        int i2 = kxaVar.a;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(gl.T2(sc6.a0(null, null, 2131749851, kxaVar.t1(), j2 >= 0 ? cec.l(ce7.s1(i2).X1(Long.valueOf(j2))) : fg3.r(i2, j2))));
                        if (l.longValue() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append(sc6.V(null, null, 2131742714, c.w(l.longValue(), false)));
                        }
                        kxaVar.c2(j2, 0L, spannableStringBuilder, false, new e58(kxaVar, j2, stargiftdepositpayload, l, yx4Var));
                        break;
                    }
                }
                break;
            default:
                gl.d3(new wq6(this.d, obj, this.b, this.e, this.c, this.f, this.g, (byte) 6));
                break;
        }
    }

    public /* synthetic */ kt5(kxa kxaVar, boolean[] zArr, hd hdVar, yx4 yx4Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = kxaVar;
        this.e = zArr;
        this.b = hdVar;
        this.f = yx4Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public /* synthetic */ kt5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
