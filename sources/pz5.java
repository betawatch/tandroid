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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class pz5 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ pz5(mk7 mk7Var, ze zeVar, yv1 yv1Var, hn1 hn1Var, long j, m00 m00Var) {
        this.a = (byte) 1;
        this.d = mk7Var;
        this.b = zeVar;
        this.e = yv1Var;
        this.f = hn1Var;
        this.c = j;
        this.g = m00Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d4  */
    @Override // ubf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        switch (this.a) {
            case 0:
                nm.h3(new gx6(this.d, this.b, this.e, this.c, this.f, this.g, obj, (byte) 2));
                break;
            case 1:
                final mk7 mk7Var = (mk7) this.d;
                ze zeVar = (ze) this.b;
                yv1 yv1Var = (yv1) this.e;
                hn1 hn1Var = (hn1) this.f;
                final long j = this.c;
                final m00 m00Var = (m00) this.g;
                final z5d z5dVar = (z5d) obj;
                if (zeVar != null) {
                    zeVar.b(200L);
                }
                Context parentActivity = yv1Var.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = nm.X(LaunchActivity.N1);
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.N1;
                }
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                final Context context = parentActivity;
                e T = LaunchActivity.T();
                final ule resourceProvider = T == null ? null : T.getResourceProvider();
                final boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(context);
                boolean z = mk7Var.r4.l.f && !TextUtils.isEmpty((String) mk7Var.r4.h3.g);
                boolean z2 = (z5dVar == null || !z5dVar.sensitive_can_change) && z;
                if (!z) {
                    if (z5dVar != null && z5dVar.sensitive_can_change) {
                        oi2 oi2Var = new oi2(1, resourceProvider, context);
                        oi2Var.setBackground(yle.L0(false));
                        oi2Var.e(fj6.M0(2131748088, null), "", zArr[0], false, false);
                        oi2Var.setPadding(fj6.a0 ? nm.M(16.0f) : nm.M(8.0f), 0, fj6.a0 ? nm.M(8.0f) : nm.M(16.0f), 0);
                        frameLayout.addView(oi2Var, euh.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                        oi2Var.setOnClickListener(new kf(zArr, (byte) 10));
                        i = 1;
                        final boolean[] zArr2 = new boolean[i];
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, resourceProvider, context);
                        alertDialog$Builder.a.V = fj6.M0(2131748083, null);
                        alertDialog$Builder.a.X = fj6.M0(!z2 ? 2131748085 : 2131748086, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.a.K = (byte) 9;
                        alertDialog$Builder.g(fj6.M0(!z2 ? 2131748084 : 2131752532, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new yg(zArr2, hn1Var, (byte) 12));
                        if (!z2) {
                            final boolean z3 = z;
                            alertDialog$Builder.j(fj6.M0(2131748087, null), new re() { // from class: gh7
                                @Override // re
                                public final void u(ze zeVar2, int i2) {
                                    z5d z5dVar2;
                                    mk7 mk7Var2 = mk7.this;
                                    boolean z4 = z3;
                                    long j2 = j;
                                    boolean[] zArr3 = zArr2;
                                    m00 m00Var2 = m00Var;
                                    if (z4 || (zArr[0] && (z5dVar2 = z5dVar) != null && z5dVar2.sensitive_can_change)) {
                                        ThemeActivity.Q0(mk7Var2.currentAccount, resourceProvider, new k3f(mk7Var2, j2, zArr3, m00Var2, (byte) 6), context);
                                        return;
                                    }
                                    mk7Var2.T4.add(Long.valueOf(j2));
                                    zArr3[0] = true;
                                    m00Var2.run();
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
                alertDialog$Builder2.a.V = fj6.M0(2131748083, null);
                alertDialog$Builder2.a.X = fj6.M0(!z2 ? 2131748085 : 2131748086, null);
                alertDialog$Builder2.n(frameLayout);
                alertDialog$Builder2.a.K = (byte) 9;
                alertDialog$Builder2.g(fj6.M0(!z2 ? 2131748084 : 2131752532, null), null);
                alertDialog$Builder2.a.setOnDismissListener(new yg(zArr22, hn1Var, (byte) 12));
                if (!z2) {
                }
                alertDialog$Builder2.o();
                break;
            case 2:
                v4b v4bVar = (v4b) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                ze zeVar2 = (ze) this.b;
                a45 a45Var = (a45) this.f;
                long j2 = this.c;
                lid lidVar = (lid) this.g;
                Long l = (Long) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    zeVar2.dismiss();
                    if (v4bVar.isShowing() && a45Var.isShowing()) {
                        int i2 = v4bVar.a;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nm.X2(fj6.a0(null, null, 2131749779, v4bVar.r1(), j2 >= 0 ? faf.l(mk7.w1(i2).b2(Long.valueOf(j2))) : gj3.r(i2, j2))));
                        if (l.longValue() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append(fj6.V(null, null, 2131742479, c.y(l.longValue(), false)));
                        }
                        v4bVar.b2(j2, 0L, spannableStringBuilder, false, new md8(v4bVar, j2, lidVar, l, a45Var));
                        break;
                    }
                }
                break;
            default:
                nm.h3(new gx6(this.d, obj, this.b, this.e, this.c, this.f, this.g, (byte) 6));
                break;
        }
    }

    public /* synthetic */ pz5(v4b v4bVar, boolean[] zArr, ze zeVar, a45 a45Var, long j, lid lidVar) {
        this.a = (byte) 2;
        this.d = v4bVar;
        this.e = zArr;
        this.b = zeVar;
        this.f = a45Var;
        this.c = j;
        this.g = lidVar;
    }

    public /* synthetic */ pz5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
