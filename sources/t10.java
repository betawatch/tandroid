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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class t10 implements s87 {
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

    public t10(Context context, l0 l0Var, n10 n10Var, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = l0Var;
        this.w = n10Var;
        this.s = audioDeviceInfo;
        Handler handler = new Handler(t7f.B(), null);
        this.d = handler;
        this.e = new r10(this);
        this.f = new gl(this, (byte) 2);
        oh9 oh9Var = q10.e;
        String str = Build.MANUFACTURER;
        Uri uriFor = (str.equals("Amazon") || str.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.h = uriFor != null ? new s10(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    @Override // s87
    public final boolean a() {
        return false;
    }

    @Override // s87
    public final void b(vta vtaVar, r7 r7Var) {
        boolean z = vtaVar != null;
        this.a = z;
        ((vs1) this.b).setCenterMenuVisible(z);
        ((uq1) this.c).D0(this.a);
    }

    @Override // s87
    public final boolean c(r7 r7Var, RectF rectF) {
        ((uq1) this.c).K0(rectF);
        return true;
    }

    @Override // s87
    public final boolean d() {
        return false;
    }

    public final void e(int i, String str, boolean z, Runnable runnable) {
        int i2;
        int i3;
        a8 a8Var = new a8(0, (wie) this.r, ((vs1) this.b).getContext(), false, false);
        a8Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        a8Var.setMinimumWidth(nm.M(232.0f));
        a8Var.k(str, i, null);
        if (z) {
            i3 = aje.j7;
            i2 = i3;
        } else {
            i2 = aje.y8;
            i3 = aje.z8;
        }
        a8Var.c(i2, i3);
        a8Var.i(0.12f, z ? aje.j7 : aje.y8);
        a8Var.setOnClickListener(new gd1((Object) this, (Object) runnable, (byte) 2));
        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.s).a(a8Var, nqh.o(-1, 48));
    }

    @Override // s87
    public final boolean f() {
        return true;
    }

    @Override // s87
    public final boolean g(r7 r7Var) {
        return false;
    }

    @Override // s87
    public final int getButtonsGlassBackgroundColor() {
        return ((sr1) this.n).l();
    }

    @Override // s87
    public final an0 getButtonsGlassColorProvider() {
        return (sr1) this.n;
    }

    @Override // s87
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // s87
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // s87
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // s87
    public final an0 getMenuGlassColorProvider() {
        return (an0) this.h;
    }

    @Override // s87
    public final View getMenuHostView() {
        return ((uq1) this.c).a.Y;
    }

    @Override // s87
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // s87
    public final View getMenuLiftedView() {
        return null;
    }

    @Override // s87
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // s87
    public final wie getMenuResourcesProvider() {
        return (wie) this.r;
    }

    @Override // s87
    public final int getMenuRise() {
        return 0;
    }

    @Override // s87
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // s87
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // s87
    public final View getMenuView() {
        return ((vs1) this.b).getContainer();
    }

    @Override // s87
    public final vta getOpenMenuOverlay() {
        if (this.a) {
            return (vta) this.d;
        }
        return null;
    }

    @Override // s87
    public final boolean h() {
        return true;
    }

    @Override // s87
    public final boolean i() {
        return false;
    }

    @Override // s87
    public final /* synthetic */ float j(RectF rectF) {
        ss6.a(this, rectF);
        return 0.0f;
    }

    @Override // s87
    public final boolean k() {
        return true;
    }

    @Override // s87
    public final boolean l(r7 r7Var) {
        return true;
    }

    @Override // s87
    public final in0 m(vta vtaVar) {
        in0 c = ((kn0) this.e).c(vtaVar, null, false);
        c.q((an0) this.h);
        vs8.s(c, nm.M(22.0f), 6.0f);
        return c;
    }

    @Override // s87
    public final boolean n() {
        return false;
    }

    public final List o() {
        owa owaVar;
        if (Build.VERSION.SDK_INT >= 32 && (owaVar = (owa) this.n) != null) {
            return owaVar.b();
        }
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    public final void p(q10 q10Var) {
        if (!this.a || q10Var.equals((q10) this.r)) {
            return;
        }
        this.r = q10Var;
        p60 p60Var = (p60) ((l0) this.c).b;
        p60Var.f();
        q10 q10Var2 = p60Var.g;
        if (q10Var2 == null || q10Var.equals(q10Var2)) {
            return;
        }
        p60Var.g = q10Var;
        ze6 ze6Var = p60Var.e;
        if (ze6Var != null) {
            ze6Var.e(-1, new jz((byte) 8));
        }
    }

    public final void q() {
        List o = o();
        Context context = (Context) this.b;
        n10 n10Var = (n10) this.w;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.s;
        oh9 oh9Var = q10.e;
        p(q10.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), n10Var, audioDeviceInfo, o));
    }

    @Override // s87
    public final void setMenuGlassFrostedProgress(float f) {
        a75 a75Var = (a75) this.f;
        if (a75Var != null) {
            a75Var.k(f);
        }
    }

    public t10(vs1 vs1Var, uq1 uq1Var, vta vtaVar, kn0 kn0Var, a75 a75Var, an0 an0Var, sr1 sr1Var, wie wieVar) {
        this.b = vs1Var;
        this.c = uq1Var;
        this.d = vtaVar;
        this.e = kn0Var;
        this.f = a75Var;
        this.h = an0Var;
        this.n = sr1Var;
        this.r = wieVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(vs1Var.getContext(), wieVar);
    }
}
