// default package

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.RectF;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.provider.Settings;
import android.view.View;
import java.util.List;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class u00 implements x67 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public Object n;
    public Object r;
    public Object s;
    public Object w;

    public u00(Context context, m0 m0Var, o00 o00Var, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = m0Var;
        this.w = o00Var;
        this.s = audioDeviceInfo;
        Handler handler = new Handler(wjc.z(), null);
        this.d = handler;
        this.e = new s00(this);
        this.f = new ik(this, (byte) 2);
        yf9 yf9Var = r00.e;
        String str = Build.MANUFACTURER;
        Uri uriFor = (str.equals("Amazon") || str.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.h = uriFor != null ? new t00(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    @Override // x67
    public final boolean a() {
        return false;
    }

    @Override // x67
    public final void b(wsa wsaVar, s7 s7Var) {
        boolean z = wsaVar != null;
        this.a = z;
        ((rs1) this.b).setCenterMenuVisible(z);
        ((xs1) this.c).D(this.a);
    }

    @Override // x67
    public final boolean c(s7 s7Var, RectF rectF) {
        ((xs1) this.c).F(rectF);
        return true;
    }

    @Override // x67
    public final boolean d() {
        return true;
    }

    @Override // x67
    public final boolean e(s7 s7Var) {
        return false;
    }

    public final void f(int i, String str, boolean z, Runnable runnable) {
        int i2;
        int i3;
        b8 b8Var = new b8(0, (hvb) this.r, ((rs1) this.b).getContext(), false, false);
        b8Var.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
        b8Var.setMinimumWidth(pl.M(232.0f));
        b8Var.j(str, i, null);
        if (z) {
            i3 = lvb.p7;
            i2 = i3;
        } else {
            i2 = lvb.E8;
            i3 = lvb.F8;
        }
        b8Var.c(i2, i3);
        b8Var.h(0.12f, z ? lvb.p7 : lvb.E8);
        b8Var.setOnClickListener(new sc1((Object) this, (Object) runnable, (byte) 2));
        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.s).a(b8Var, j0f.o(-1, 48));
    }

    @Override // x67
    public final boolean g() {
        return true;
    }

    @Override // x67
    public final int getButtonsGlassBackgroundColor() {
        return ((lr1) this.n).Q1();
    }

    @Override // x67
    public final zl0 getButtonsGlassColorProvider() {
        return (lr1) this.n;
    }

    @Override // x67
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // x67
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // x67
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // x67
    public final zl0 getMenuGlassColorProvider() {
        return (zl0) this.h;
    }

    @Override // x67
    public final View getMenuHostView() {
        return ((xs1) this.c).a.U;
    }

    @Override // x67
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // x67
    public final hvb getMenuResourcesProvider() {
        return (hvb) this.r;
    }

    @Override // x67
    public final int getMenuRise() {
        return 0;
    }

    @Override // x67
    public final View getMenuView() {
        return ((rs1) this.b).getContainer();
    }

    @Override // x67
    public final wsa getOpenMenuOverlay() {
        if (this.a) {
            return (wsa) this.d;
        }
        return null;
    }

    @Override // x67
    public final boolean h() {
        return false;
    }

    @Override // x67
    public final boolean i() {
        return true;
    }

    @Override // x67
    public final boolean j(s7 s7Var) {
        return true;
    }

    @Override // x67
    public final hm0 k(wsa wsaVar) {
        hm0 c = ((jm0) this.e).c(wsaVar, null, false);
        c.q((zl0) this.h);
        xq8.r(c, pl.M(22.0f), 6.0f);
        return c;
    }

    @Override // x67
    public final boolean l() {
        return false;
    }

    public final List m() {
        sva svaVar;
        if (Build.VERSION.SDK_INT >= 32 && (svaVar = (sva) this.n) != null) {
            return svaVar.b();
        }
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    public final void n(r00 r00Var) {
        if (!this.a || r00Var.equals((r00) this.r)) {
            return;
        }
        this.r = r00Var;
        k50 k50Var = (k50) ((m0) this.c).b;
        k50Var.f();
        r00 r00Var2 = k50Var.g;
        if (r00Var2 == null || r00Var.equals(r00Var2)) {
            return;
        }
        k50Var.g = r00Var;
        nc6 nc6Var = k50Var.e;
        if (nc6Var != null) {
            nc6Var.e(-1, new w00((byte) 6));
        }
    }

    public final void o() {
        List m = m();
        Context context = (Context) this.b;
        o00 o00Var = (o00) this.w;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.s;
        yf9 yf9Var = r00.e;
        n(r00.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), o00Var, audioDeviceInfo, m));
    }

    @Override // x67
    public final void setMenuGlassFrostedProgress(float f) {
        i35 i35Var = (i35) this.f;
        if (i35Var != null) {
            i35Var.k(f);
        }
    }

    public u00(rs1 rs1Var, xs1 xs1Var, wsa wsaVar, jm0 jm0Var, i35 i35Var, zl0 zl0Var, lr1 lr1Var, hvb hvbVar) {
        this.b = rs1Var;
        this.c = xs1Var;
        this.d = wsaVar;
        this.e = jm0Var;
        this.f = i35Var;
        this.h = zl0Var;
        this.n = lr1Var;
        this.r = hvbVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(rs1Var.getContext(), hvbVar);
    }
}
