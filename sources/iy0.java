// default package

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class iy0 implements kw0 {
    public boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ wie c;
    public final /* synthetic */ ny0 d;

    public iy0(ny0 ny0Var, Context context, wie wieVar) {
        this.d = ny0Var;
        this.b = context;
        this.c = wieVar;
    }

    @Override // kw0
    public final qt0 F0() {
        ny0 ny0Var = this.d;
        if (ny0Var.G0 == null) {
            qt0 qt0Var = new qt0(this.b);
            ny0Var.G0 = qt0Var;
            qt0Var.k = ny0Var.H.getWebView();
        }
        return ny0Var.G0;
    }

    @Override // kw0
    public final void H() {
        x0();
    }

    @Override // kw0
    public final void N(boolean z) {
        this.d.w0 = z;
    }

    @Override // kw0
    public final void P(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
        ny0 ny0Var = this.d;
        jy0 jy0Var = ny0Var.q0;
        uq0 uq0Var = new uq0();
        uq0Var.a = z;
        uq0Var.b = z2;
        uq0Var.c = z3;
        uq0Var.d = z4;
        uq0Var.e = str;
        uq0Var.f = j;
        uq0Var.g = i;
        uq0Var.h = i2;
        uq0Var.i = str2;
        int totalHeight = jy0Var.getTotalHeight();
        jy0Var.e.d = uq0Var;
        vq0.b(jy0Var.f[1].l, uq0Var, true);
        jy0Var.invalidate();
        if (totalHeight != jy0Var.getTotalHeight() && jy0Var.r != null) {
            int totalHeight2 = jy0Var.getTotalHeight();
            Runnable runnable = jy0Var.r;
            if (totalHeight < totalHeight2) {
                nm.i3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (ny0Var.i0) {
            ny0Var.I();
            ny0Var.L();
        }
    }

    @Override // kw0
    public final void Q(int i) {
        this.d.A(i, true);
    }

    @Override // kw0
    public final void Y(boolean z) {
        this.d.t(z);
    }

    @Override // kw0
    public final void g() {
        ny0 ny0Var = this.d;
        qzc b2 = gj7.w1(ny0Var.L).b2(Long.valueOf(ny0Var.M));
        v37 v37Var = new v37((byte) 10, false);
        v37Var.b = new gy0(this, (byte) 0);
        n41 V = new u41(ny0Var.u0, ny0Var.J).V(Arrays.asList(b2), nm.X2(ki6.a0(null, null, 2131753042, n6f.r(b2))), null, v37Var);
        V.j = 5000;
        V.k(true);
    }

    @Override // kw0
    public final void h0(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        ny0 ny0Var = this.d;
        jy0 jy0Var = ny0Var.q0;
        uq0 uq0Var = new uq0();
        uq0Var.a = z;
        uq0Var.b = z2;
        uq0Var.c = z3;
        uq0Var.d = z4;
        uq0Var.e = str;
        uq0Var.f = j;
        uq0Var.g = i;
        uq0Var.h = i2;
        uq0Var.i = null;
        int totalHeight = jy0Var.getTotalHeight();
        jy0Var.e.c = uq0Var;
        tq0[] tq0VarArr = jy0Var.f;
        tq0VarArr[0].l.a();
        if (uq0Var.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) uq0Var.e);
            spannableStringBuilder.setSpan(new nn(uq0Var.f, 1.4f, tq0VarArr[0].l.a.getFontMetricsInt()), 0, 1, 33);
            tq0VarArr[0].l.t(spannableStringBuilder, true, true);
        } else {
            tq0VarArr[0].l.t(uq0Var.e, true, true);
        }
        jy0Var.invalidate();
        if (totalHeight != jy0Var.getTotalHeight() && jy0Var.r != null) {
            int totalHeight2 = jy0Var.getTotalHeight();
            Runnable runnable = jy0Var.r;
            if (totalHeight < totalHeight2) {
                nm.i3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (ny0Var.i0) {
            ny0Var.I();
            ny0Var.L();
        }
    }

    @Override // kw0
    public final void i0(int i) {
        this.d.D(i, true);
    }

    @Override // kw0
    public final void j() {
        this.d.m(true);
    }

    @Override // kw0
    public final void j0() {
        ey0 ey0Var = this.d.x;
        if (ey0Var.c) {
            return;
        }
        ey0Var.d(ey0Var.getTopActionBarOffsetY() + (-ey0Var.getOffsetY()));
    }

    @Override // kw0
    public final void k(l4c l4cVar, String str, TLObject tLObject) {
        ny0 ny0Var = this.d;
        ey0 ey0Var = ny0Var.x;
        my0 my0Var = ny0Var.f;
        e lastFragment = ((LaunchActivity) ny0Var.p0).O().getLastFragment();
        m mVar = null;
        if (tLObject instanceof bfd) {
            nm.x1(my0Var);
            ze zeVar = new ze(3, null, ny0Var.getContext());
            zeVar.r(150L);
            o5b.v(ny0Var.L, false).X(null, l4cVar, (bfd) tLObject, new ce(zeVar, (byte) 4), new x0(this, str, (byte) 9));
            return;
        }
        if (tLObject instanceof yed) {
            yed yedVar = (yed) tLObject;
            gj7.w1(ny0Var.L).q4(yedVar.users, false);
            mVar = new m(yedVar, null, str, lastFragment);
        } else if (tLObject instanceof cfd) {
            mVar = new m((cfd) tLObject);
        }
        if (mVar != null) {
            ey0Var.d(ey0Var.getTopActionBarOffsetY() + (-ey0Var.getOffsetY()));
            nm.x1(my0Var);
            g38 g38Var = new g38(this.b);
            g38Var.show();
            mVar.d1 = new ag((Object) this, (Object) g38Var, (Object) str, (byte) 7);
            mVar.c1 = this.c;
            g38Var.c(mVar);
        }
    }

    @Override // kw0
    public final void k0(boolean z) {
        this.d.g0 = z;
    }

    @Override // kw0
    public final void l() {
        ny0 ny0Var = this.d;
        if (ny0Var.I0 != null) {
            oz0 P = LaunchActivity.N1.P();
            if (P != null) {
                P.e(ny0Var.I0);
            }
            ny0Var.I0 = null;
        }
    }

    @Override // kw0
    public final void m(TLRPC.Document document) {
        ny0 ny0Var = this.d;
        new u41(ny0Var.u0, ny0Var.J).q(document, ki6.M0(2131753030, null)).k(true);
    }

    @Override // kw0
    public final void m0(int i, int i2, boolean z) {
        ny0 ny0Var = this.d;
        ny0Var.z0 = i;
        ny0Var.y(i2, z, true);
    }

    @Override // kw0
    public final void p(String str) {
        ny0 ny0Var = this.d;
        if (ny0Var.o() || ny0Var.O != 0 || this.a) {
            return;
        }
        this.a = true;
        f3e f3eVar = new f3e();
        f3eVar.bot = gj7.w1(ny0Var.L).s1(ny0Var.M);
        f3eVar.random_id = Utilities.b.nextLong();
        f3eVar.button_text = ny0Var.R;
        f3eVar.data = str;
        ConnectionsManager.getInstance(ny0Var.L).sendRequest(f3eVar, new hy0(this, (byte) 0));
    }

    @Override // kw0
    public final void p0(boolean z) {
        ny0 ny0Var = this.d;
        wie wieVar = ny0Var.J;
        FrameLayout frameLayout = ny0Var.u0;
        qzc b2 = gj7.w1(ny0Var.L).b2(Long.valueOf(ny0Var.M));
        byte b = 1;
        if (z) {
            v37 v37Var = new v37((byte) 10, false);
            ki6.M0(2131743334, null);
            v37Var.b = new gy0(this, b);
            n41 V = new u41(frameLayout, wieVar).V(Arrays.asList(b2), nm.X2(ki6.a0(null, null, 2131753000, n6f.r(b2))), null, v37Var);
            V.j = 5000;
            V.k(true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ss6.v(null, null, 2131753002, new Object[]{n6f.r(b2)}, spannableStringBuilder);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) nm.I2(nm.m2(ki6.M0(2131753001, null), new gy0(this, (byte) 2)), true));
        n41 P = new u41(frameLayout, wieVar).P(R.raw.error, spannableStringBuilder);
        P.j = 5000;
        P.k(true);
    }

    @Override // kw0
    public final void s(ArrayList arrayList) {
        int size = arrayList.size();
        ny0 ny0Var = this.d;
        new u41(ny0Var.u0, ny0Var.J).Q(R.raw.forward, 36, nm.X2(size == 1 ? ki6.a0(null, null, 2131752916, gj7.w1(ny0Var.L).E1(((Long) arrayList.get(0)).longValue(), false)) : ki6.G(arrayList.size(), "BotSharedToMany", new Object[0]))).k(true);
    }

    @Override // kw0
    public final void u(qzc qzcVar, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        ny0 ny0Var = this.d;
        if (isEmpty) {
            Activity activity = ny0Var.p0;
            if (activity instanceof LaunchActivity) {
                e lastFragment = ((LaunchActivity) activity).O().getLastFragment();
                if (lastFragment instanceof yv1) {
                    ((yv1) lastFragment).e0.setFieldText("@" + n6f.p(qzcVar) + " " + str);
                    ny0Var.m(false);
                    return;
                }
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("dialogsType", 14);
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("allowGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowMegagroups", arrayList.contains("groups"));
        bundle.putBoolean("allowLegacyGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowUsers", arrayList.contains("users"));
        bundle.putBoolean("allowChannels", arrayList.contains("channels"));
        bundle.putBoolean("allowBots", arrayList.contains("bots"));
        zm3 zm3Var = new zm3(bundle);
        nm.x1(ny0Var.f);
        g38 g38Var = new g38(this.b);
        zm3Var.H2 = new yu((Object) this, (Object) qzcVar, (Object) g38Var, str, (byte) 2);
        g38Var.show();
        g38Var.c(zm3Var);
    }

    @Override // kw0
    public final void u0(int i) {
        i0(i);
    }

    @Override // kw0
    public final String v(boolean z, boolean z2) {
        ny0 ny0Var = this.d;
        boolean z3 = ny0Var.i0;
        if (z3 != z) {
            ny0Var.C(z, true, z2);
            return null;
        }
        if (z3) {
            return "ALREADY_FULLSCREEN";
        }
        return null;
    }

    @Override // kw0
    public final void v0(boolean z) {
        ey0 ey0Var = this.d.x;
        if (ey0Var != null) {
            ey0Var.setAllowSwipes(z);
        }
    }

    @Override // kw0
    public final boolean x() {
        ny0 ny0Var = this.d;
        if (ny0Var.o()) {
            return false;
        }
        return sy6.e0(ny0Var.L).m(ny0Var.M) || gj7.w1(ny0Var.L).Y3.contains(Long.valueOf(ny0Var.M));
    }

    @Override // kw0
    public final void x0() {
        this.d.m(false);
    }

    @Override // kw0
    public final void z(boolean z) {
        ny0 ny0Var = this.d;
        ImageView backButton = ny0Var.b0.getBackButton();
        ny0Var.B0 = z;
        nm.Q3(backButton, z ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
        ur0 ur0Var = ny0Var.r0;
        if (ur0Var != null) {
            ur0Var.O = z;
            ur0Var.invalidate();
        }
    }

    @Override // kw0
    public final void W(int i, boolean z) {
    }
}
