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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b56 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ b56(kq7 kq7Var, df dfVar, rx1 rx1Var, ro1 ro1Var, long j, b10 b10Var) {
        this.a = (byte) 1;
        this.d = kq7Var;
        this.b = dfVar;
        this.e = rx1Var;
        this.f = ro1Var;
        this.c = j;
        this.g = b10Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d2  */
    @Override // qhe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        switch (this.a) {
            case 0:
                an.h3(new w27(this.d, this.b, this.e, this.c, this.f, this.g, obj, (byte) 2));
                break;
            case 1:
                final kq7 kq7Var = (kq7) this.d;
                df dfVar = (df) this.b;
                rx1 rx1Var = (rx1) this.e;
                ro1 ro1Var = (ro1) this.f;
                final long j = this.c;
                final b10 b10Var = (b10) this.g;
                final ahc ahcVar = (ahc) obj;
                if (dfVar != null) {
                    dfVar.b(200L);
                }
                Context parentActivity = rx1Var.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = an.X(LaunchActivity.N1);
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.N1;
                }
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                final Context context = parentActivity;
                e T = LaunchActivity.T();
                final krd resourceProvider = T == null ? null : T.getResourceProvider();
                final boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(context);
                boolean z = kq7Var.r4.l.f && !TextUtils.isEmpty(kq7Var.r4.g3.f);
                boolean z2 = (ahcVar == null || !ahcVar.sensitive_can_change) && z;
                if (!z) {
                    if (ahcVar != null && ahcVar.sensitive_can_change) {
                        al2 al2Var = new al2(1, resourceProvider, context);
                        al2Var.setBackground(ord.L0(false));
                        al2Var.e(qo6.M0(2131748121, null), "", zArr[0], false, false);
                        al2Var.setPadding(qo6.a0 ? an.M(16.0f) : an.M(8.0f), 0, qo6.a0 ? an.M(8.0f) : an.M(16.0f), 0);
                        frameLayout.addView(al2Var, tzg.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                        al2Var.setOnClickListener(new yf(zArr, (byte) 10));
                        i = 1;
                        final boolean[] zArr2 = new boolean[i];
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, resourceProvider, context);
                        alertDialog$Builder.a.V = qo6.M0(2131748116, null);
                        alertDialog$Builder.a.X = qo6.M0(!z2 ? 2131748118 : 2131748119, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.a.K = (byte) 9;
                        alertDialog$Builder.g(qo6.M0(!z2 ? 2131748117 : 2131752532, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new bh(zArr2, ro1Var, (byte) 12));
                        if (!z2) {
                            final boolean z3 = z;
                            alertDialog$Builder.j(qo6.M0(2131748120, null), new ve() { // from class: in7
                                @Override // ve
                                public final void o(df dfVar2, int i2) {
                                    ahc ahcVar2;
                                    kq7 kq7Var2 = kq7.this;
                                    boolean z4 = z3;
                                    long j2 = j;
                                    boolean[] zArr3 = zArr2;
                                    b10 b10Var2 = b10Var;
                                    if (z4 || (zArr[0] && (ahcVar2 = ahcVar) != null && ahcVar2.sensitive_can_change)) {
                                        ThemeActivity.Q0(kq7Var2.currentAccount, resourceProvider, new b9e(kq7Var2, j2, zArr3, b10Var2, (byte) 6), context);
                                        return;
                                    }
                                    kq7Var2.T4.add(Long.valueOf(j2));
                                    zArr3[0] = true;
                                    b10Var2.run();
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
                alertDialog$Builder2.a.V = qo6.M0(2131748116, null);
                alertDialog$Builder2.a.X = qo6.M0(!z2 ? 2131748118 : 2131748119, null);
                alertDialog$Builder2.n(frameLayout);
                alertDialog$Builder2.a.K = (byte) 9;
                alertDialog$Builder2.g(qo6.M0(!z2 ? 2131748117 : 2131752532, null), null);
                alertDialog$Builder2.a.setOnDismissListener(new bh(zArr22, ro1Var, (byte) 12));
                if (!z2) {
                }
                alertDialog$Builder2.o();
                break;
            case 2:
                geb gebVar = (geb) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                df dfVar2 = (df) this.b;
                b85 b85Var = (b85) this.f;
                long j2 = this.c;
                qoc qocVar = (qoc) this.g;
                Long l = (Long) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    dfVar2.dismiss();
                    if (gebVar.isShowing() && b85Var.isShowing()) {
                        int i2 = gebVar.a;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(an.X2(qo6.a0(null, null, 2131749779, gebVar.r1(), j2 >= 0 ? zfe.l(kq7.w1(i2).b2(Long.valueOf(j2))) : dm3.r(i2, j2))));
                        if (l.longValue() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append(qo6.V(null, null, 2131742514, c.y(l.longValue(), false)));
                        }
                        gebVar.b2(j2, 0L, spannableStringBuilder, false, new yj8(gebVar, j2, qocVar, l, b85Var));
                        break;
                    }
                }
                break;
            default:
                an.h3(new w27(this.d, obj, this.b, this.e, this.c, this.f, this.g, (byte) 6));
                break;
        }
    }

    public /* synthetic */ b56(geb gebVar, boolean[] zArr, df dfVar, b85 b85Var, long j, qoc qocVar) {
        this.a = (byte) 2;
        this.d = gebVar;
        this.e = zArr;
        this.b = dfVar;
        this.f = b85Var;
        this.c = j;
        this.g = qocVar;
    }

    public /* synthetic */ b56(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
