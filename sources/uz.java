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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class uz implements u47 {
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

    public uz(Context context, m0 m0Var, nz nzVar, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = m0Var;
        this.w = nzVar;
        this.s = audioDeviceInfo;
        Handler handler = new Handler(egc.z(), null);
        this.d = handler;
        this.e = new sz(this);
        this.f = new ak(this, (byte) 2);
        yc9 yc9Var = rz.e;
        String str = Build.MANUFACTURER;
        Uri uriFor = (str.equals("Amazon") || str.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.h = uriFor != null ? new tz(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    @Override // u47
    public final boolean a() {
        return false;
    }

    @Override // u47
    public final void b(mpa mpaVar, r7 r7Var) {
        boolean z = mpaVar != null;
        this.a = z;
        ((tr1) this.b).setCenterMenuVisible(z);
        ((zr1) this.c).d0(this.a);
    }

    @Override // u47
    public final boolean c(r7 r7Var, RectF rectF) {
        ((zr1) this.c).l0(rectF);
        return true;
    }

    @Override // u47
    public final boolean d() {
        return true;
    }

    public final void e(int i, String str, boolean z, Runnable runnable) {
        int i2;
        int i3;
        a8 a8Var = new a8(0, (trb) this.r, ((tr1) this.b).getContext(), false, false);
        a8Var.setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
        a8Var.setMinimumWidth(hl.M(232.0f));
        a8Var.j(str, i, null);
        if (z) {
            i3 = xrb.p7;
            i2 = i3;
        } else {
            i2 = xrb.E8;
            i3 = xrb.F8;
        }
        a8Var.c(i2, i3);
        a8Var.h(0.12f, z ? xrb.p7 : xrb.E8);
        a8Var.setOnClickListener(new ub1((Object) this, (Object) runnable, (byte) 2));
        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.s).a(a8Var, rwe.o(-1, 48));
    }

    @Override // u47
    public final boolean f() {
        return true;
    }

    @Override // u47
    public final boolean g() {
        return false;
    }

    @Override // u47
    public final int getButtonsGlassBackgroundColor() {
        return ((mq1) this.n).Q1();
    }

    @Override // u47
    public final bl0 getButtonsGlassColorProvider() {
        return (mq1) this.n;
    }

    @Override // u47
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // u47
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // u47
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // u47
    public final bl0 getMenuGlassColorProvider() {
        return (bl0) this.h;
    }

    @Override // u47
    public final View getMenuHostView() {
        return ((zr1) this.c).a.U;
    }

    @Override // u47
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // u47
    public final trb getMenuResourcesProvider() {
        return (trb) this.r;
    }

    @Override // u47
    public final int getMenuRise() {
        return 0;
    }

    @Override // u47
    public final View getMenuView() {
        return ((tr1) this.b).getContainer();
    }

    @Override // u47
    public final mpa getOpenMenuOverlay() {
        if (this.a) {
            return (mpa) this.d;
        }
        return null;
    }

    @Override // u47
    public final boolean h() {
        return true;
    }

    @Override // u47
    public final jl0 i(mpa mpaVar) {
        jl0 c = ((ll0) this.e).c(mpaVar, null, false);
        c.q((bl0) this.h);
        tn8.r(c, hl.M(22.0f), 6.0f);
        return c;
    }

    public final List j() {
        hsa hsaVar;
        if (Build.VERSION.SDK_INT >= 32 && (hsaVar = (hsa) this.n) != null) {
            return hsaVar.b();
        }
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    public final void k(rz rzVar) {
        if (!this.a || rzVar.equals((rz) this.r)) {
            return;
        }
        this.r = rzVar;
        m40 m40Var = (m40) ((m0) this.c).b;
        m40Var.f();
        rz rzVar2 = m40Var.g;
        if (rzVar2 == null || rzVar.equals(rzVar2)) {
            return;
        }
        m40Var.g = rzVar;
        ka6 ka6Var = m40Var.e;
        if (ka6Var != null) {
            ka6Var.e(-1, new wz((byte) 6));
        }
    }

    public final void l() {
        List j = j();
        Context context = (Context) this.b;
        nz nzVar = (nz) this.w;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.s;
        yc9 yc9Var = rz.e;
        k(rz.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), nzVar, audioDeviceInfo, j));
    }

    @Override // u47
    public final void setMenuGlassFrostedProgress(float f) {
        h15 h15Var = (h15) this.f;
        if (h15Var != null) {
            h15Var.k(f);
        }
    }

    public uz(tr1 tr1Var, zr1 zr1Var, mpa mpaVar, ll0 ll0Var, h15 h15Var, bl0 bl0Var, mq1 mq1Var, trb trbVar) {
        this.b = tr1Var;
        this.c = zr1Var;
        this.d = mpaVar;
        this.e = ll0Var;
        this.f = h15Var;
        this.h = bl0Var;
        this.n = mq1Var;
        this.r = trbVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(tr1Var.getContext(), trbVar);
    }
}
