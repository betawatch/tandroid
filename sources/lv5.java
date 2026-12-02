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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lv5 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ lv5(fg7 fg7Var, hd hdVar, ov1 ov1Var, un1 un1Var, long j, yy yyVar) {
        this.a = (byte) 1;
        this.d = fg7Var;
        this.b = hdVar;
        this.e = ov1Var;
        this.f = un1Var;
        this.c = j;
        this.g = yyVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d2  */
    @Override // vhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        switch (this.a) {
            case 0:
                gl.d3(new ws6(this.d, this.b, this.e, this.c, this.f, this.g, obj, (byte) 2));
                break;
            case 1:
                final fg7 fg7Var = (fg7) this.d;
                hd hdVar = (hd) this.b;
                ov1 ov1Var = (ov1) this.e;
                un1 un1Var = (un1) this.f;
                final long j = this.c;
                final yy yyVar = (yy) this.g;
                final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                if (hdVar != null) {
                    hdVar.b(200L);
                }
                Context parentActivity = ov1Var.getParentActivity();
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
                final atb resourceProvider = S == null ? null : S.getResourceProvider();
                final boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(context);
                boolean z = fg7Var.l4.l.f && !TextUtils.isEmpty(fg7Var.l4.Y2.f);
                boolean z2 = (contentsettings == null || !contentsettings.sensitive_can_change) && z;
                if (!z) {
                    if (contentsettings != null && contentsettings.sensitive_can_change) {
                        vh2 vh2Var = new vh2(1, resourceProvider, context);
                        vh2Var.setBackground(etb.L0(false));
                        vh2Var.e(ue6.M0(2131748225, null), "", zArr[0], false, false);
                        vh2Var.setPadding(ue6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, ue6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                        frameLayout.addView(vh2Var, vxe.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                        vh2Var.setOnClickListener(new ce(zArr, (byte) 10));
                        i = 1;
                        final boolean[] zArr2 = new boolean[i];
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, resourceProvider, context);
                        alertDialog$Builder.a.S = ue6.M0(2131748220, null);
                        alertDialog$Builder.a.U = ue6.M0(!z2 ? 2131748222 : 2131748223, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.a.H = (byte) 9;
                        alertDialog$Builder.g(ue6.M0(!z2 ? 2131748221 : 2131752562, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new ff(zArr2, un1Var, (byte) 12));
                        if (!z2) {
                            final boolean z3 = z;
                            alertDialog$Builder.j(ue6.M0(2131748224, null), new ed() { // from class: ld7
                                @Override // ed
                                public final void r(hd hdVar2, int i2) {
                                    TL_account.contentSettings contentsettings2;
                                    fg7 fg7Var2 = fg7.this;
                                    boolean z4 = z3;
                                    long j2 = j;
                                    boolean[] zArr3 = zArr2;
                                    yy yyVar2 = yyVar;
                                    if (z4 || (zArr[0] && (contentsettings2 = contentsettings) != null && contentsettings2.sensitive_can_change)) {
                                        ThemeActivity.H0(fg7Var2.currentAccount, resourceProvider, new x9c(fg7Var2, j2, zArr3, yyVar2, (byte) 6), context);
                                        return;
                                    }
                                    fg7Var2.L4.add(Long.valueOf(j2));
                                    zArr3[0] = true;
                                    yyVar2.run();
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
                alertDialog$Builder2.a.S = ue6.M0(2131748220, null);
                alertDialog$Builder2.a.U = ue6.M0(!z2 ? 2131748222 : 2131748223, null);
                alertDialog$Builder2.n(frameLayout);
                alertDialog$Builder2.a.H = (byte) 9;
                alertDialog$Builder2.g(ue6.M0(!z2 ? 2131748221 : 2131752562, null), null);
                alertDialog$Builder2.a.setOnDismissListener(new ff(zArr22, un1Var, (byte) 12));
                if (!z2) {
                }
                alertDialog$Builder2.o();
                break;
            case 2:
                xza xzaVar = (xza) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                hd hdVar2 = (hd) this.b;
                pz4 pz4Var = (pz4) this.f;
                long j2 = this.c;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) this.g;
                Long l = (Long) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    hdVar2.dismiss();
                    if (xzaVar.isShowing() && pz4Var.isShowing()) {
                        int i2 = xzaVar.a;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(gl.T2(ue6.a0(null, null, 2131749851, xzaVar.n1(), j2 >= 0 ? rgc.l(fg7.s1(i2).X1(Long.valueOf(j2))) : bh3.r(i2, j2))));
                        if (l.longValue() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append(ue6.V(null, null, 2131742709, c.w(l.longValue(), false)));
                        }
                        xzaVar.W1(j2, 0L, spannableStringBuilder, false, new q78(xzaVar, j2, stargiftdepositpayload, l, pz4Var));
                        break;
                    }
                }
                break;
            default:
                gl.d3(new ws6(this.d, obj, this.b, this.e, this.c, this.f, this.g, (byte) 6));
                break;
        }
    }

    public /* synthetic */ lv5(xza xzaVar, boolean[] zArr, hd hdVar, pz4 pz4Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = xzaVar;
        this.e = zArr;
        this.b = hdVar;
        this.f = pz4Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public /* synthetic */ lv5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
