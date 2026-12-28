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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nz5 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ nz5(gj7 gj7Var, ze zeVar, yv1 yv1Var, gn1 gn1Var, long j, m00 m00Var) {
        this.a = (byte) 1;
        this.d = gj7Var;
        this.b = zeVar;
        this.e = yv1Var;
        this.f = gn1Var;
        this.c = j;
        this.g = m00Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d4  */
    @Override // d8f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        switch (this.a) {
            case 0:
                nm.h3(new aw6(this.d, this.b, this.e, this.c, this.f, this.g, obj, (byte) 2));
                break;
            case 1:
                final gj7 gj7Var = (gj7) this.d;
                ze zeVar = (ze) this.b;
                yv1 yv1Var = (yv1) this.e;
                gn1 gn1Var = (gn1) this.f;
                final long j = this.c;
                final m00 m00Var = (m00) this.g;
                final f3d f3dVar = (f3d) obj;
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
                final wie resourceProvider = T == null ? null : T.getResourceProvider();
                final boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(context);
                boolean z = gj7Var.r4.l.f && !TextUtils.isEmpty((String) gj7Var.r4.f3.g);
                boolean z2 = (f3dVar == null || !f3dVar.sensitive_can_change) && z;
                if (!z) {
                    if (f3dVar != null && f3dVar.sensitive_can_change) {
                        ni2 ni2Var = new ni2(1, resourceProvider, context);
                        ni2Var.setBackground(aje.L0(false));
                        ni2Var.e(ki6.M0(2131748121, null), "", zArr[0], false, false);
                        ni2Var.setPadding(ki6.a0 ? nm.M(16.0f) : nm.M(8.0f), 0, ki6.a0 ? nm.M(8.0f) : nm.M(16.0f), 0);
                        frameLayout.addView(ni2Var, nqh.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                        ni2Var.setOnClickListener(new kf(zArr, (byte) 10));
                        i = 1;
                        final boolean[] zArr2 = new boolean[i];
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, resourceProvider, context);
                        alertDialog$Builder.a.V = ki6.M0(2131748116, null);
                        alertDialog$Builder.a.X = ki6.M0(!z2 ? 2131748118 : 2131748119, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.a.K = (byte) 9;
                        alertDialog$Builder.g(ki6.M0(!z2 ? 2131748117 : 2131752532, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new yg(zArr2, gn1Var, (byte) 12));
                        if (!z2) {
                            final boolean z3 = z;
                            alertDialog$Builder.j(ki6.M0(2131748120, null), new re() { // from class: zf7
                                @Override // re
                                public final void u(ze zeVar2, int i2) {
                                    f3d f3dVar2;
                                    gj7 gj7Var2 = gj7.this;
                                    boolean z4 = z3;
                                    long j2 = j;
                                    boolean[] zArr3 = zArr2;
                                    m00 m00Var2 = m00Var;
                                    if (z4 || (zArr[0] && (f3dVar2 = f3dVar) != null && f3dVar2.sensitive_can_change)) {
                                        ThemeActivity.Q0(gj7Var2.currentAccount, resourceProvider, new yze(gj7Var2, j2, zArr3, m00Var2, (byte) 6), context);
                                        return;
                                    }
                                    gj7Var2.T4.add(Long.valueOf(j2));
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
                alertDialog$Builder2.a.V = ki6.M0(2131748116, null);
                alertDialog$Builder2.a.X = ki6.M0(!z2 ? 2131748118 : 2131748119, null);
                alertDialog$Builder2.n(frameLayout);
                alertDialog$Builder2.a.K = (byte) 9;
                alertDialog$Builder2.g(ki6.M0(!z2 ? 2131748117 : 2131752532, null), null);
                alertDialog$Builder2.a.setOnDismissListener(new yg(zArr22, gn1Var, (byte) 12));
                if (!z2) {
                }
                alertDialog$Builder2.o();
                break;
            case 2:
                c3b c3bVar = (c3b) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                ze zeVar2 = (ze) this.b;
                z35 z35Var = (z35) this.f;
                long j2 = this.c;
                rfd rfdVar = (rfd) this.g;
                Long l = (Long) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    zeVar2.dismiss();
                    if (c3bVar.isShowing() && z35Var.isShowing()) {
                        int i2 = c3bVar.a;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nm.X2(ki6.a0(null, null, 2131749779, c3bVar.r1(), j2 >= 0 ? n6f.l(gj7.w1(i2).b2(Long.valueOf(j2))) : fj3.r(i2, j2))));
                        if (l.longValue() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append(ki6.V(null, null, 2131742514, c.y(l.longValue(), false)));
                        }
                        c3bVar.b2(j2, 0L, spannableStringBuilder, false, new sb8(c3bVar, j2, rfdVar, l, z35Var));
                        break;
                    }
                }
                break;
            default:
                nm.h3(new aw6(this.d, obj, this.b, this.e, this.c, this.f, this.g, (byte) 6));
                break;
        }
    }

    public /* synthetic */ nz5(c3b c3bVar, boolean[] zArr, ze zeVar, z35 z35Var, long j, rfd rfdVar) {
        this.a = (byte) 2;
        this.d = c3bVar;
        this.e = zArr;
        this.b = zeVar;
        this.f = z35Var;
        this.c = j;
        this.g = rfdVar;
    }

    public /* synthetic */ nz5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
