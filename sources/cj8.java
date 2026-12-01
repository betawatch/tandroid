// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.util.Property;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ImageView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class cj8 {
    public final yi8 a;
    public final ld3 b;
    public byte c = 0;
    public byte d = 0;
    public wn4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public cj8(ld3 ld3Var, yi8 yi8Var) {
        this.b = ld3Var;
        this.a = yi8Var;
    }

    public final void a(vhc vhcVar) {
        wn4 wn4Var;
        if (this.c != 1 || (wn4Var = this.e) == null) {
            return;
        }
        this.e = null;
        this.c = (byte) 0;
        wn4Var.N = true;
        wn4Var.d();
        gl.e3(new nh4(wn4Var, vhcVar, (byte) 7), 100L);
        this.b.d();
    }

    public final void b() {
        c(true, false);
    }

    public final void c(boolean z, boolean z2) {
        byte b = this.c;
        if (b == 3) {
            return;
        }
        this.c = (byte) 3;
        this.f = z2;
        wn4 wn4Var = this.e;
        ld3 ld3Var = this.b;
        yi8 yi8Var = this.a;
        if (wn4Var == null) {
            yi8Var.d0();
            ld3Var.g(this, b);
            return;
        }
        this.e = null;
        byte b2 = 0;
        boolean z3 = z && b == 1;
        Objects.requireNonNull(yi8Var);
        bj8 bj8Var = new bj8(yi8Var, b2);
        if (!wn4Var.N) {
            wn4Var.N = true;
            wn4Var.d();
            uua uuaVar = wn4Var.G;
            if (uuaVar != null) {
                uuaVar.d();
                wn4Var.H.d();
            }
            if (z3 && wn4Var.h) {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(q53.f);
                animatorSet.playTogether(ObjectAnimator.ofFloat(wn4Var.j, (Property<vn4, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(wn4Var.j, (Property<vn4, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(wn4Var.j, (Property<vn4, Float>) View.SCALE_Y, 0.1f));
                animatorSet.addListener(new v5(wn4Var, bj8Var, (byte) 21));
                animatorSet.start();
            } else {
                wn4Var.f(bj8Var);
            }
        }
        ld3Var.g(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        wn4 wn4Var = this.e;
        if (wn4Var == null) {
            return null;
        }
        try {
            ImageView imageView = wn4Var.n;
            if (imageView != null && imageView.getVisibility() == 0 && (wn4Var.n.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) wn4Var.n.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                return bitmap.copy(bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888, false);
            }
            dj8 dj8Var = wn4Var.l;
            if (dj8Var == null || !dj8Var.isAvailable()) {
                return null;
            }
            return wn4Var.l.getBitmap();
        } catch (Throwable th) {
            zd4.g(th, true);
            return null;
        }
    }

    public final void e() {
        wn4 wn4Var = this.e;
        if (wn4Var != null) {
            wn4Var.l();
        }
        this.b.d();
    }

    public final boolean f() {
        return this.c != 3;
    }

    public final boolean g() {
        if (this.e == null) {
            return false;
        }
        byte b = this.c;
        return b == 1 || (b == 2 && this.d == 1);
    }

    public final void h() {
        byte b = this.c;
        if (b == 3) {
            return;
        }
        if (b != 0) {
            b();
        } else {
            this.c = (byte) 3;
            this.b.g(this, 0);
        }
    }

    public final dj8 i(Activity activity, Bitmap bitmap, boolean z) {
        ld3 ld3Var;
        float f;
        int i;
        byte b;
        if (this.c != 0) {
            u5d.g(this.c, "startFloating in state ");
            return null;
        }
        ld3 ld3Var2 = this.b;
        ArrayList arrayList = (ArrayList) ld3Var2.c;
        final byte b2 = 1;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            cj8 cj8Var = (cj8) arrayList.get(size);
            if (cj8Var != this && cj8Var.g() && cj8Var.a.O() == this.a.O()) {
                cj8Var.b();
            }
        }
        final wn4 wn4Var = new wn4(this, activity);
        this.e = wn4Var;
        RectF rectF = new RectF();
        yi8 yi8Var = wn4Var.b;
        boolean z2 = wn4Var.d;
        if (z2) {
            float M = gl.M(126.0f);
            SharedPreferences sharedPreferences = sn4.b(true).a;
            float f2 = sharedPreferences.getFloat("x", -1.0f);
            float f3 = sharedPreferences.getFloat("y", -1.0f);
            float p = f2 != -1.0f ? wn4.p(f2, M) : (gl.q.x - M) - wn4.n();
            float e = (f3 != -1.0f ? wn4.e(f3, M) : wn4.e(wn4.n() + a.getCurrentActionBarHeight(), M)) + gl.m;
            rectF.set(p, e, p + M, M + e);
            wn4Var.D = 1.0f;
            wn4Var.C = 1.0f;
        } else {
            wn4.k(rectF, yi8Var.R(), yi8Var.n0());
            wn4Var.C = sn4.b(z2).a.getFloat("scale_factor", 1.0f);
            Point point = gl.q;
            wn4Var.D = (Math.min(point.x, point.y) - (wn4.n() * 2.0f)) / wn4Var.i();
        }
        wn4Var.A = (int) rectF.width();
        wn4Var.B = (int) rectF.height();
        wn4Var.E = rectF.left;
        wn4Var.F = rectF.top - gl.m;
        int R = yi8Var.R();
        int n0 = yi8Var.n0();
        float f4 = ((R <= 0 || n0 <= 0) ? 0.5625f : ((float) n0) / ((float) R)) < 1.0f ? 0.6f : 0.45f;
        yjc yjcVar = wn4Var.I;
        yjcVar.q = f4;
        yjcVar.a();
        uua uuaVar = new uua(wn4Var, wn4.W);
        vua vuaVar = new vua();
        vuaVar.a(0.75f);
        vuaVar.b(650.0f);
        uuaVar.m = vuaVar;
        final byte b3 = 0;
        uuaVar.a(new xt3() { // from class: mn4
            @Override // xt3
            public final void a(uua uuaVar2, boolean z3, float f5, float f6) {
                byte b4 = b3;
                wn4 wn4Var2 = wn4Var;
                switch (b4) {
                    case 0:
                        sn4.b(wn4Var2.d).a.edit().putFloat("x", f5).apply();
                        wn4Var2.a.b.d();
                        break;
                    default:
                        sn4.b(wn4Var2.d).a.edit().putFloat("y", f5).apply();
                        wn4Var2.a.b.d();
                        break;
                }
            }
        });
        wn4Var.G = uuaVar;
        uua uuaVar2 = new uua(wn4Var, wn4.X);
        vua vuaVar2 = new vua();
        vuaVar2.a(0.75f);
        vuaVar2.b(650.0f);
        uuaVar2.m = vuaVar2;
        uuaVar2.a(new xt3() { // from class: mn4
            @Override // xt3
            public final void a(uua uuaVar22, boolean z3, float f5, float f6) {
                byte b4 = b2;
                wn4 wn4Var2 = wn4Var;
                switch (b4) {
                    case 0:
                        sn4.b(wn4Var2.d).a.edit().putFloat("x", f5).apply();
                        wn4Var2.a.b.d();
                        break;
                    default:
                        sn4.b(wn4Var2.d).a.edit().putFloat("y", f5).apply();
                        wn4Var2.a.b.d();
                        break;
                }
            }
        });
        wn4Var.H = uuaVar2;
        Activity activity2 = wn4Var.c;
        int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new s43(wn4Var, b2));
        wn4Var.s = scaleGestureDetector;
        scaleGestureDetector.setQuickScaleEnabled(false);
        wn4Var.s.setStylusScaleEnabled(false);
        wn4Var.t = new th4(activity2, new rn4(wn4Var, scaledTouchSlop));
        wn4Var.k = new nn4(wn4Var, activity2, b2);
        vn4 vn4Var = new vn4(wn4Var, activity2);
        wn4Var.j = vn4Var;
        vn4Var.addView(wn4Var.k, vxe.c(-1.0f, -1));
        nn4 nn4Var = wn4Var.k;
        if (z2) {
            nn4Var.setOutlineProvider(fnc.a);
        } else {
            float M2 = gl.M(10.0f);
            xi xiVar = fnc.a;
            nn4Var.setOutlineProvider(new dnc(0, M2));
            cub.h(etb.Xg, null, wn4Var.k);
        }
        wn4Var.k.setClipToOutline(true);
        ImageView imageView = new ImageView(activity2);
        wn4Var.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        wn4Var.n.setVisibility(8);
        wn4Var.k.addView(wn4Var.n, vxe.c(-1.0f, -1));
        byte b4 = 3;
        if (z2) {
            tn4 tn4Var = new tn4(wn4Var, activity2);
            wn4Var.r = tn4Var;
            wn4Var.k.addView(tn4Var, vxe.c(-1.0f, -1));
            ld3Var = ld3Var2;
            f = -1.0f;
            i = -1;
        } else {
            yjcVar.n = new li4(wn4Var, b2);
            wn4Var.o = new nn4(wn4Var, activity2, b3);
            nn4 nn4Var2 = wn4Var.o;
            Objects.requireNonNull(nn4Var2);
            wn4Var.J = new x3a(new lj4(nn4Var2, b4), true);
            wn4Var.o.setWillNotDraw(false);
            wn4Var.o.setAlpha(0.0f);
            View view = new View(activity2);
            view.setBackgroundColor(1275068416);
            wn4Var.o.addView(view, vxe.c(-1.0f, -1));
            int M3 = gl.M(8.0f);
            ImageView imageView2 = new ImageView(activity2);
            imageView2.setImageResource(R.drawable.pip_video_close);
            int i2 = etb.Yg;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            cub.s(imageView2, i2, null, mode);
            int i3 = etb.i6;
            ld3Var = ld3Var2;
            rf0 f0 = etb.f0(etb.w0(null, i3, false), 1, -1);
            ytb M4 = cub.M(i3);
            imageView2.setBackground(f0);
            cub.j(imageView2, f0, null, M4, null);
            imageView2.setPadding(M3, M3, M3, M3);
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: kn4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b5 = b3;
                    byte b6 = 1;
                    wn4 wn4Var2 = wn4Var;
                    switch (b5) {
                        case 0:
                            wn4Var2.a.c(true, true);
                            break;
                        case 1:
                            cj8 cj8Var2 = wn4Var2.a;
                            if (cj8Var2.c == 1) {
                                ld3 ld3Var3 = cj8Var2.b;
                                bj8 bj8Var = new bj8(cj8Var2, b6);
                                if (ld3Var3.b && (launchActivity = (LaunchActivity) ld3Var3.f) != null && !gl.G1(launchActivity)) {
                                    bj8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) ld3Var3.d).add(bj8Var);
                                    if (((LaunchActivity) ld3Var3.f) != null && !ld3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ld3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            zd4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            wn4Var2.r();
                            break;
                    }
                }
            });
            wn4Var.o.addView(imageView2, vxe.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView3 = new ImageView(activity2);
            imageView3.setImageResource(R.drawable.pip_video_expand);
            cub.s(imageView3, i2, null, mode);
            final byte b5 = 1;
            rf0 f02 = etb.f0(etb.w0(null, i3, false), 1, -1);
            ytb M5 = cub.M(i3);
            imageView3.setBackground(f02);
            cub.j(imageView3, f02, null, M5, null);
            imageView3.setPadding(M3, M3, M3, M3);
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: kn4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b52 = b5;
                    byte b6 = 1;
                    wn4 wn4Var2 = wn4Var;
                    switch (b52) {
                        case 0:
                            wn4Var2.a.c(true, true);
                            break;
                        case 1:
                            cj8 cj8Var2 = wn4Var2.a;
                            if (cj8Var2.c == 1) {
                                ld3 ld3Var3 = cj8Var2.b;
                                bj8 bj8Var = new bj8(cj8Var2, b6);
                                if (ld3Var3.b && (launchActivity = (LaunchActivity) ld3Var3.f) != null && !gl.G1(launchActivity)) {
                                    bj8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) ld3Var3.d).add(bj8Var);
                                    if (((LaunchActivity) ld3Var3.f) != null && !ld3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ld3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            zd4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            wn4Var2.r();
                            break;
                    }
                }
            });
            wn4Var.o.addView(imageView3, vxe.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
            ImageView imageView4 = new ImageView(activity2);
            wn4Var.p = imageView4;
            cub.s(imageView4, i2, null, mode);
            cub.R(wn4Var.p, etb.f0(etb.w0(null, i3, false), 1, -1), null, cub.M(i3), null);
            final byte b6 = 2;
            wn4Var.p.setOnClickListener(new View.OnClickListener() { // from class: kn4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b52 = b6;
                    byte b62 = 1;
                    wn4 wn4Var2 = wn4Var;
                    switch (b52) {
                        case 0:
                            wn4Var2.a.c(true, true);
                            break;
                        case 1:
                            cj8 cj8Var2 = wn4Var2.a;
                            if (cj8Var2.c == 1) {
                                ld3 ld3Var3 = cj8Var2.b;
                                bj8 bj8Var = new bj8(cj8Var2, b62);
                                if (ld3Var3.b && (launchActivity = (LaunchActivity) ld3Var3.f) != null && !gl.G1(launchActivity)) {
                                    bj8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) ld3Var3.d).add(bj8Var);
                                    if (((LaunchActivity) ld3Var3.f) != null && !ld3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ld3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            zd4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            wn4Var2.r();
                            break;
                    }
                }
            });
            wn4Var.p.setVisibility(yi8Var.B0() ? 0 : 8);
            wn4Var.o.addView(wn4Var.p, vxe.e(38, 38, 17));
            un4 un4Var = new un4(wn4Var, activity2);
            wn4Var.q = un4Var;
            un4Var.setVisibility(yi8Var.B0() ? 0 : 8);
            f = -1.0f;
            i = -1;
            wn4Var.o.addView(wn4Var.q, vxe.c(-1.0f, -1));
            wn4Var.k.addView(wn4Var.o, vxe.c(-1.0f, -1));
        }
        View L = yi8Var.L();
        wn4Var.m = L;
        if (L != null) {
            gl.C2(L);
            wn4Var.k.addView(wn4Var.m, 0, vxe.c(f, i));
        } else {
            dj8 dj8Var = new dj8(activity2);
            wn4Var.l = dj8Var;
            if (z2) {
                dj8Var.setScaleX(1.0166667f);
                wn4Var.l.setScaleY(1.0166667f);
            }
            wn4Var.k.addView(wn4Var.l, 0, vxe.c(-1.0f, -1));
        }
        if (bitmap != null && wn4Var.l != null) {
            wn4Var.n.setImageBitmap(bitmap);
            wn4Var.n.setVisibility(0);
            wn4Var.l.setFirstFrameCallback(new ln4(wn4Var, (byte) 3));
        }
        wn4Var.a();
        if (z) {
            wn4Var.j.setAlpha(0.0f);
            wn4Var.j.setScaleX(0.1f);
            wn4Var.j.setScaleY(0.1f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(250L);
            animatorSet.setInterpolator(q53.f);
            b = 1;
            animatorSet.playTogether(ObjectAnimator.ofFloat(wn4Var.j, (Property<vn4, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(wn4Var.j, (Property<vn4, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(wn4Var.j, (Property<vn4, Float>) View.SCALE_Y, 1.0f));
            animatorSet.start();
        } else {
            b = 1;
        }
        wn4Var.l();
        dj8 dj8Var2 = wn4Var.l;
        this.c = b;
        ld3Var.d();
        return dj8Var2;
    }
}
