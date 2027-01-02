// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class cu5 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ cu5(rd7 rd7Var, bf bfVar, ku1 ku1Var, hm1 hm1Var, long j, h00 h00Var) {
        this.a = (byte) 1;
        this.d = rd7Var;
        this.b = bfVar;
        this.e = ku1Var;
        this.f = hm1Var;
        this.c = j;
        this.g = h00Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d4  */
    @Override // xjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        switch (this.a) {
            case 0:
                pm.h3(new br6(this.d, this.b, this.e, this.c, this.f, this.g, obj, (byte) 2));
                break;
            case 1:
                final rd7 rd7Var = (rd7) this.d;
                bf bfVar = (bf) this.b;
                ku1 ku1Var = (ku1) this.e;
                hm1 hm1Var = (hm1) this.f;
                final long j = this.c;
                final h00 h00Var = (h00) this.g;
                final eed eedVar = (eed) obj;
                if (bfVar != null) {
                    bfVar.b(200L);
                }
                Context parentActivity = ku1Var.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = pm.X(LaunchActivity.N1);
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.N1;
                }
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                final Context context = parentActivity;
                e T = LaunchActivity.T();
                final ave resourceProvider = T == null ? null : T.getResourceProvider();
                final boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(context);
                boolean z = rd7Var.r4.l.f && !TextUtils.isEmpty((String) rd7Var.r4.h3.g);
                boolean z2 = (eedVar == null || !eedVar.sensitive_can_change) && z;
                if (!z) {
                    if (eedVar != null && eedVar.sensitive_can_change) {
                        gg2 gg2Var = new gg2(1, resourceProvider, context);
                        gg2Var.setBackground(eve.L0(false));
                        gg2Var.e(md6.M0(2131748088, null), "", zArr[0], false, false);
                        gg2Var.setPadding(md6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, md6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                        frameLayout.addView(gg2Var, f2i.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                        gg2Var.setOnClickListener(new kf(zArr, (byte) 10));
                        i = 1;
                        final boolean[] zArr2 = new boolean[i];
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, resourceProvider, context);
                        alertDialog$Builder.a.V = md6.M0(2131748083, null);
                        alertDialog$Builder.a.X = md6.M0(!z2 ? 2131748085 : 2131748086, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.a.K = (byte) 9;
                        alertDialog$Builder.g(md6.M0(!z2 ? 2131748084 : 2131752532, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new ch(zArr2, hm1Var, (byte) 12));
                        if (!z2) {
                            final boolean z3 = z;
                            alertDialog$Builder.j(md6.M0(2131748087, null), new te() { // from class: ta7
                                @Override // te
                                public final void r(bf bfVar2, int i2) {
                                    eed eedVar2;
                                    rd7 rd7Var2 = rd7.this;
                                    boolean z4 = z3;
                                    long j2 = j;
                                    boolean[] zArr3 = zArr2;
                                    h00 h00Var2 = h00Var;
                                    if (z4 || (zArr[0] && (eedVar2 = eedVar) != null && eedVar2.sensitive_can_change)) {
                                        ThemeActivity.Q0(rd7Var2.currentAccount, resourceProvider, new tbf((Object) rd7Var2, j2, (Object) zArr3, (Object) h00Var2, (byte) 6), context);
                                        return;
                                    }
                                    rd7Var2.T4.add(Long.valueOf(j2));
                                    zArr3[0] = true;
                                    h00Var2.run();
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
                alertDialog$Builder2.a.V = md6.M0(2131748083, null);
                alertDialog$Builder2.a.X = md6.M0(!z2 ? 2131748085 : 2131748086, null);
                alertDialog$Builder2.n(frameLayout);
                alertDialog$Builder2.a.K = (byte) 9;
                alertDialog$Builder2.g(md6.M0(!z2 ? 2131748084 : 2131752532, null), null);
                alertDialog$Builder2.a.setOnDismissListener(new ch(zArr22, hm1Var, (byte) 12));
                if (!z2) {
                }
                alertDialog$Builder2.o();
                break;
            case 2:
                bta btaVar = (bta) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                bf bfVar2 = (bf) this.b;
                mz4 mz4Var = (mz4) this.f;
                long j2 = this.c;
                ird irdVar = (ird) this.g;
                Long l = (Long) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    bfVar2.dismiss();
                    if (btaVar.isShowing() && mz4Var.isShowing()) {
                        int i2 = btaVar.a;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pm.X2(md6.a0(null, null, 2131749779, btaVar.s1(), j2 >= 0 ? hif.l(rd7.w1(i2).b2(Long.valueOf(j2))) : pth.r(i2, j2))));
                        if (l.longValue() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append(md6.V(null, null, 2131742415, c.y(l.longValue(), false)));
                        }
                        btaVar.c2(j2, 0L, spannableStringBuilder, false, new g68(btaVar, j2, irdVar, l, mz4Var));
                        break;
                    }
                }
                break;
            default:
                pm.h3(new br6(this.d, obj, this.b, this.e, this.c, this.f, this.g, (byte) 6));
                break;
        }
    }

    public /* synthetic */ cu5(bta btaVar, boolean[] zArr, bf bfVar, mz4 mz4Var, long j, ird irdVar) {
        this.a = (byte) 2;
        this.d = btaVar;
        this.e = zArr;
        this.b = bfVar;
        this.f = mz4Var;
        this.c = j;
        this.g = irdVar;
    }

    public /* synthetic */ cu5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
