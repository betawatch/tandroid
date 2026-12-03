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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fw5 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ fw5(yg7 yg7Var, pd pdVar, bw1 bw1Var, ho1 ho1Var, long j, lz lzVar) {
        this.a = (byte) 1;
        this.d = yg7Var;
        this.b = pdVar;
        this.e = bw1Var;
        this.f = ho1Var;
        this.c = j;
        this.g = lzVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d2  */
    @Override // pic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        switch (this.a) {
            case 0:
                ol.d3(new pt6(this.d, this.b, this.e, this.c, this.f, this.g, obj, (byte) 2));
                break;
            case 1:
                final yg7 yg7Var = (yg7) this.d;
                pd pdVar = (pd) this.b;
                bw1 bw1Var = (bw1) this.e;
                ho1 ho1Var = (ho1) this.f;
                final long j = this.c;
                final lz lzVar = (lz) this.g;
                final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                if (pdVar != null) {
                    pdVar.b(200L);
                }
                Context parentActivity = bw1Var.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = ol.X(LaunchActivity.H1);
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.H1;
                }
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                final Context context = parentActivity;
                e S = LaunchActivity.S();
                final rtb resourceProvider = S == null ? null : S.getResourceProvider();
                final boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(context);
                boolean z = yg7Var.l4.l.f && !TextUtils.isEmpty(yg7Var.l4.Z2.f);
                boolean z2 = (contentsettings == null || !contentsettings.sensitive_can_change) && z;
                if (!z) {
                    if (contentsettings != null && contentsettings.sensitive_can_change) {
                        ii2 ii2Var = new ii2(1, resourceProvider, context);
                        ii2Var.setBackground(wtb.L0(false));
                        ii2Var.e(of6.M0(2131748225, null), "", zArr[0], false, false);
                        ii2Var.setPadding(of6.a0 ? ol.M(16.0f) : ol.M(8.0f), 0, of6.a0 ? ol.M(8.0f) : ol.M(16.0f), 0);
                        frameLayout.addView(ii2Var, sye.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                        ii2Var.setOnClickListener(new ke(zArr, (byte) 10));
                        i = 1;
                        final boolean[] zArr2 = new boolean[i];
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, resourceProvider, context);
                        alertDialog$Builder.a.S = of6.M0(2131748220, null);
                        alertDialog$Builder.a.U = of6.M0(!z2 ? 2131748222 : 2131748223, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.a.H = (byte) 9;
                        alertDialog$Builder.g(of6.M0(!z2 ? 2131748221 : 2131752562, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new of(zArr2, ho1Var, (byte) 12));
                        if (!z2) {
                            final boolean z3 = z;
                            alertDialog$Builder.j(of6.M0(2131748224, null), new md() { // from class: de7
                                @Override // md
                                public final void n(pd pdVar2, int i2) {
                                    TL_account.contentSettings contentsettings2;
                                    yg7 yg7Var2 = yg7.this;
                                    boolean z4 = z3;
                                    long j2 = j;
                                    boolean[] zArr3 = zArr2;
                                    lz lzVar2 = lzVar;
                                    if (z4 || (zArr[0] && (contentsettings2 = contentsettings) != null && contentsettings2.sensitive_can_change)) {
                                        ThemeActivity.H0(yg7Var2.currentAccount, resourceProvider, new pac(yg7Var2, j2, zArr3, lzVar2, (byte) 6), context);
                                        return;
                                    }
                                    yg7Var2.L4.add(Long.valueOf(j2));
                                    zArr3[0] = true;
                                    lzVar2.run();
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
                alertDialog$Builder2.a.S = of6.M0(2131748220, null);
                alertDialog$Builder2.a.U = of6.M0(!z2 ? 2131748222 : 2131748223, null);
                alertDialog$Builder2.n(frameLayout);
                alertDialog$Builder2.a.H = (byte) 9;
                alertDialog$Builder2.g(of6.M0(!z2 ? 2131748221 : 2131752562, null), null);
                alertDialog$Builder2.a.setOnDismissListener(new of(zArr22, ho1Var, (byte) 12));
                if (!z2) {
                }
                alertDialog$Builder2.o();
                break;
            case 2:
                p0b p0bVar = (p0b) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                pd pdVar2 = (pd) this.b;
                j05 j05Var = (j05) this.f;
                long j2 = this.c;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) this.g;
                Long l = (Long) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    pdVar2.dismiss();
                    if (p0bVar.isShowing() && j05Var.isShowing()) {
                        int i2 = p0bVar.a;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ol.T2(of6.a0(null, null, 2131749851, p0bVar.n1(), j2 >= 0 ? lhc.l(yg7.s1(i2).X1(Long.valueOf(j2))) : uh3.r(i2, j2))));
                        if (l.longValue() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append(of6.V(null, null, 2131742708, c.w(l.longValue(), false)));
                        }
                        p0bVar.W1(j2, 0L, spannableStringBuilder, false, new f88(p0bVar, j2, stargiftdepositpayload, l, j05Var));
                        break;
                    }
                }
                break;
            default:
                ol.d3(new pt6(this.d, obj, this.b, this.e, this.c, this.f, this.g, (byte) 6));
                break;
        }
    }

    public /* synthetic */ fw5(p0b p0bVar, boolean[] zArr, pd pdVar, j05 j05Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = p0bVar;
        this.e = zArr;
        this.b = pdVar;
        this.f = j05Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public /* synthetic */ fw5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
