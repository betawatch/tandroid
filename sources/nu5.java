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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nu5 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ nu5(ef7 ef7Var, id idVar, cv1 cv1Var, in1 in1Var, long j, my myVar) {
        this.a = (byte) 1;
        this.d = ef7Var;
        this.b = idVar;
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
    @Override // ngc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        switch (this.a) {
            case 0:
                hl.d3(new zr6(this.d, this.b, this.e, this.c, this.f, this.g, obj, (byte) 2));
                break;
            case 1:
                final ef7 ef7Var = (ef7) this.d;
                id idVar = (id) this.b;
                cv1 cv1Var = (cv1) this.e;
                in1 in1Var = (in1) this.f;
                final long j = this.c;
                final my myVar = (my) this.g;
                final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                if (idVar != null) {
                    idVar.b(200L);
                }
                Context parentActivity = cv1Var.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = hl.X(LaunchActivity.H1);
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.H1;
                }
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                final Context context = parentActivity;
                e S = LaunchActivity.S();
                final trb resourceProvider = S == null ? null : S.getResourceProvider();
                final boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(context);
                boolean z = ef7Var.l4.l.f && !TextUtils.isEmpty(ef7Var.l4.Y2.f);
                boolean z2 = (contentsettings == null || !contentsettings.sensitive_can_change) && z;
                if (!z) {
                    if (contentsettings != null && contentsettings.sensitive_can_change) {
                        ch2 ch2Var = new ch2(1, resourceProvider, context);
                        ch2Var.setBackground(xrb.L0(false));
                        ch2Var.e(xd6.M0(2131748228, null), "", zArr[0], false, false);
                        ch2Var.setPadding(xd6.a0 ? hl.M(16.0f) : hl.M(8.0f), 0, xd6.a0 ? hl.M(8.0f) : hl.M(16.0f), 0);
                        frameLayout.addView(ch2Var, rwe.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                        ch2Var.setOnClickListener(new de(zArr, (byte) 10));
                        i = 1;
                        final boolean[] zArr2 = new boolean[i];
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, resourceProvider, context);
                        alertDialog$Builder.a.S = xd6.M0(2131748223, null);
                        alertDialog$Builder.a.U = xd6.M0(!z2 ? 2131748225 : 2131748226, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.a.H = (byte) 9;
                        alertDialog$Builder.g(xd6.M0(!z2 ? 2131748224 : 2131752562, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new gf(zArr2, in1Var, (byte) 12));
                        if (!z2) {
                            final boolean z3 = z;
                            alertDialog$Builder.j(xd6.M0(2131748227, null), new fd() { // from class: kc7
                                @Override // fd
                                public final void u(id idVar2, int i2) {
                                    TL_account.contentSettings contentsettings2;
                                    ef7 ef7Var2 = ef7.this;
                                    boolean z4 = z3;
                                    long j2 = j;
                                    boolean[] zArr3 = zArr2;
                                    my myVar2 = myVar;
                                    if (z4 || (zArr[0] && (contentsettings2 = contentsettings) != null && contentsettings2.sensitive_can_change)) {
                                        ThemeActivity.G0(ef7Var2.currentAccount, resourceProvider, new p8c(ef7Var2, j2, zArr3, myVar2, (byte) 6), context);
                                        return;
                                    }
                                    ef7Var2.L4.add(Long.valueOf(j2));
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
                alertDialog$Builder2.a.S = xd6.M0(2131748223, null);
                alertDialog$Builder2.a.U = xd6.M0(!z2 ? 2131748225 : 2131748226, null);
                alertDialog$Builder2.n(frameLayout);
                alertDialog$Builder2.a.H = (byte) 9;
                alertDialog$Builder2.g(xd6.M0(!z2 ? 2131748224 : 2131752562, null), null);
                alertDialog$Builder2.a.setOnDismissListener(new gf(zArr22, in1Var, (byte) 12));
                if (!z2) {
                }
                alertDialog$Builder2.o();
                break;
            case 2:
                sya syaVar = (sya) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                id idVar2 = (id) this.b;
                ty4 ty4Var = (ty4) this.f;
                long j2 = this.c;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) this.g;
                Long l = (Long) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    idVar2.dismiss();
                    if (syaVar.isShowing() && ty4Var.isShowing()) {
                        int i2 = syaVar.a;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hl.T2(xd6.a0(null, null, 2131749851, syaVar.t1(), j2 >= 0 ? jfc.l(ef7.s1(i2).X1(Long.valueOf(j2))) : ig3.r(i2, j2))));
                        if (l.longValue() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append(xd6.V(null, null, 2131742714, c.w(l.longValue(), false)));
                        }
                        syaVar.c2(j2, 0L, spannableStringBuilder, false, new m68(syaVar, j2, stargiftdepositpayload, l, ty4Var));
                        break;
                    }
                }
                break;
            default:
                hl.d3(new zr6(this.d, obj, this.b, this.e, this.c, this.f, this.g, (byte) 6));
                break;
        }
    }

    public /* synthetic */ nu5(sya syaVar, boolean[] zArr, id idVar, ty4 ty4Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = syaVar;
        this.e = zArr;
        this.b = idVar;
        this.f = ty4Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public /* synthetic */ nu5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
