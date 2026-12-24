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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jz5 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ jz5(pk7 pk7Var, de deVar, zv1 zv1Var, an1 an1Var, long j, yz yzVar) {
        this.a = (byte) 1;
        this.d = pk7Var;
        this.b = deVar;
        this.e = zv1Var;
        this.f = an1Var;
        this.c = j;
        this.g = yzVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d2  */
    @Override // cqc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        switch (this.a) {
            case 0:
                bm.g3(new ax6(this.d, this.b, this.e, this.c, this.f, this.g, obj, (byte) 2));
                break;
            case 1:
                final pk7 pk7Var = (pk7) this.d;
                de deVar = (de) this.b;
                zv1 zv1Var = (zv1) this.e;
                an1 an1Var = (an1) this.f;
                final long j = this.c;
                final yz yzVar = (yz) this.g;
                final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                if (deVar != null) {
                    deVar.b(200L);
                }
                Context parentActivity = zv1Var.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = bm.X(LaunchActivity.L1);
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.L1;
                }
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                final Context context = parentActivity;
                e T = LaunchActivity.T();
                final k0c resourceProvider = T == null ? null : T.getResourceProvider();
                final boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(context);
                boolean z = pk7Var.n4.l.f && !TextUtils.isEmpty(pk7Var.n4.e3.f);
                boolean z2 = (contentsettings == null || !contentsettings.sensitive_can_change) && z;
                if (!z) {
                    if (contentsettings != null && contentsettings.sensitive_can_change) {
                        dj2 dj2Var = new dj2(1, resourceProvider, context);
                        dj2Var.setBackground(p0c.L0(false));
                        dj2Var.e(wi6.M0(2131748151, null), "", zArr[0], false, false);
                        dj2Var.setPadding(wi6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, wi6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                        frameLayout.addView(dj2Var, o6f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                        dj2Var.setOnClickListener(new xe(zArr, (byte) 10));
                        i = 1;
                        final boolean[] zArr2 = new boolean[i];
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, resourceProvider, context);
                        alertDialog$Builder.a.S = wi6.M0(2131748146, null);
                        alertDialog$Builder.a.U = wi6.M0(!z2 ? 2131748148 : 2131748149, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.a.H = (byte) 9;
                        alertDialog$Builder.g(wi6.M0(!z2 ? 2131748147 : 2131752564, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new bg(zArr2, an1Var, (byte) 12));
                        if (!z2) {
                            final boolean z3 = z;
                            alertDialog$Builder.j(wi6.M0(2131748150, null), new vd() { // from class: zh7
                                @Override // vd
                                public final void u(de deVar2, int i2) {
                                    TL_account.contentSettings contentsettings2;
                                    pk7 pk7Var2 = pk7.this;
                                    boolean z4 = z3;
                                    long j2 = j;
                                    boolean[] zArr3 = zArr2;
                                    yz yzVar2 = yzVar;
                                    if (z4 || (zArr[0] && (contentsettings2 = contentsettings) != null && contentsettings2.sensitive_can_change)) {
                                        ThemeActivity.J0(pk7Var2.currentAccount, resourceProvider, new qhc(pk7Var2, j2, zArr3, yzVar2, (byte) 6), context);
                                        return;
                                    }
                                    pk7Var2.P4.add(Long.valueOf(j2));
                                    zArr3[0] = true;
                                    yzVar2.run();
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
                alertDialog$Builder2.a.S = wi6.M0(2131748146, null);
                alertDialog$Builder2.a.U = wi6.M0(!z2 ? 2131748148 : 2131748149, null);
                alertDialog$Builder2.n(frameLayout);
                alertDialog$Builder2.a.H = (byte) 9;
                alertDialog$Builder2.g(wi6.M0(!z2 ? 2131748147 : 2131752564, null), null);
                alertDialog$Builder2.a.setOnDismissListener(new bg(zArr22, an1Var, (byte) 12));
                if (!z2) {
                }
                alertDialog$Builder2.o();
                break;
            case 2:
                o6b o6bVar = (o6b) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                de deVar2 = (de) this.b;
                e35 e35Var = (e35) this.f;
                long j2 = this.c;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) this.g;
                Long l = (Long) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    deVar2.dismiss();
                    if (o6bVar.isShowing() && e35Var.isShowing()) {
                        int i2 = o6bVar.a;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.W2(wi6.a0(null, null, 2131749813, o6bVar.r1(), j2 >= 0 ? moc.l(pk7.u1(i2).Z1(Long.valueOf(j2))) : qi3.r(i2, j2))));
                        if (l.longValue() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append(wi6.V(null, null, 2131742542, c.y(l.longValue(), false)));
                        }
                        o6bVar.b2(j2, 0L, spannableStringBuilder, false, new od8(o6bVar, j2, stargiftdepositpayload, l, e35Var));
                        break;
                    }
                }
                break;
            default:
                bm.g3(new ax6(this.d, obj, this.b, this.e, this.c, this.f, this.g, (byte) 6));
                break;
        }
    }

    public /* synthetic */ jz5(o6b o6bVar, boolean[] zArr, de deVar, e35 e35Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = o6bVar;
        this.e = zArr;
        this.b = deVar;
        this.f = e35Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public /* synthetic */ jz5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
