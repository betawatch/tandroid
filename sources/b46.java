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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class b46 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ b46(ep7 ep7Var, ee eeVar, zw1 zw1Var, ko1 ko1Var, long j, d00 d00Var) {
        this.a = (byte) 1;
        this.d = ep7Var;
        this.b = eeVar;
        this.e = zw1Var;
        this.f = ko1Var;
        this.c = j;
        this.g = d00Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d2  */
    @Override // yvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        switch (this.a) {
            case 0:
                cm.f3(new u17(this.d, this.b, this.e, this.c, this.f, this.g, obj, (byte) 2));
                break;
            case 1:
                final ep7 ep7Var = (ep7) this.d;
                ee eeVar = (ee) this.b;
                zw1 zw1Var = (zw1) this.e;
                ko1 ko1Var = (ko1) this.f;
                final long j = this.c;
                final d00 d00Var = (d00) this.g;
                final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                if (eeVar != null) {
                    eeVar.b(200L);
                }
                Context parentActivity = zw1Var.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = cm.X(LaunchActivity.L1);
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.L1;
                }
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                final Context context = parentActivity;
                e S = LaunchActivity.S();
                final f6c resourceProvider = S == null ? null : S.getResourceProvider();
                final boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(context);
                boolean z = ep7Var.q4.l.f && !TextUtils.isEmpty(ep7Var.q4.Z2.f);
                boolean z2 = (contentsettings == null || !contentsettings.sensitive_can_change) && z;
                if (!z) {
                    if (contentsettings != null && contentsettings.sensitive_can_change) {
                        gk2 gk2Var = new gk2(1, resourceProvider, context);
                        gk2Var.setBackground(j6c.K0(false));
                        gk2Var.e(on6.M0(2131748164, null), "", zArr[0], false, false);
                        gk2Var.setPadding(on6.a0 ? cm.M(16.0f) : cm.M(8.0f), 0, on6.a0 ? cm.M(8.0f) : cm.M(16.0f), 0);
                        frameLayout.addView(gk2Var, zdf.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                        gk2Var.setOnClickListener(new ye(zArr, (byte) 10));
                        i = 1;
                        final boolean[] zArr2 = new boolean[i];
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, resourceProvider, context);
                        alertDialog$Builder.a.V = on6.M0(2131748159, null);
                        alertDialog$Builder.a.X = on6.M0(!z2 ? 2131748161 : 2131748162, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.a.K = (byte) 9;
                        alertDialog$Builder.g(on6.M0(!z2 ? 2131748160 : 2131752564, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new cg(zArr2, ko1Var, (byte) 12));
                        if (!z2) {
                            final boolean z3 = z;
                            alertDialog$Builder.j(on6.M0(2131748163, null), new wd() { // from class: ul7
                                @Override // wd
                                public final void p(ee eeVar2, int i2) {
                                    TL_account.contentSettings contentsettings2;
                                    ep7 ep7Var2 = ep7.this;
                                    boolean z4 = z3;
                                    long j2 = j;
                                    boolean[] zArr3 = zArr2;
                                    d00 d00Var2 = d00Var;
                                    if (z4 || (zArr[0] && (contentsettings2 = contentsettings) != null && contentsettings2.sensitive_can_change)) {
                                        ThemeActivity.Q0(ep7Var2.currentAccount, resourceProvider, new rnc(ep7Var2, j2, zArr3, d00Var2, (byte) 6), context);
                                        return;
                                    }
                                    ep7Var2.S4.add(Long.valueOf(j2));
                                    zArr3[0] = true;
                                    d00Var2.run();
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
                alertDialog$Builder2.a.V = on6.M0(2131748159, null);
                alertDialog$Builder2.a.X = on6.M0(!z2 ? 2131748161 : 2131748162, null);
                alertDialog$Builder2.n(frameLayout);
                alertDialog$Builder2.a.K = (byte) 9;
                alertDialog$Builder2.g(on6.M0(!z2 ? 2131748160 : 2131752564, null), null);
                alertDialog$Builder2.a.setOnDismissListener(new cg(zArr22, ko1Var, (byte) 12));
                if (!z2) {
                }
                alertDialog$Builder2.o();
                break;
            case 2:
                pcb pcbVar = (pcb) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                ee eeVar2 = (ee) this.b;
                y65 y65Var = (y65) this.f;
                long j2 = this.c;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) this.g;
                Long l = (Long) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    eeVar2.dismiss();
                    if (pcbVar.isShowing() && y65Var.isShowing()) {
                        int i2 = pcbVar.a;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cm.V2(on6.a0(null, null, 2131749826, pcbVar.p1(), j2 >= 0 ? muc.l(ep7.s1(i2).X1(Long.valueOf(j2))) : gl3.r(i2, j2))));
                        if (l.longValue() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append(on6.V(null, null, 2131742587, c.w(l.longValue(), false)));
                        }
                        pcbVar.Z1(j2, 0L, spannableStringBuilder, false, new qi8(pcbVar, j2, stargiftdepositpayload, l, y65Var));
                        break;
                    }
                }
                break;
            default:
                cm.f3(new u17(this.d, obj, this.b, this.e, this.c, this.f, this.g, (byte) 6));
                break;
        }
    }

    public /* synthetic */ b46(pcb pcbVar, boolean[] zArr, ee eeVar, y65 y65Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = pcbVar;
        this.e = zArr;
        this.b = eeVar;
        this.f = y65Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public /* synthetic */ b46(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
