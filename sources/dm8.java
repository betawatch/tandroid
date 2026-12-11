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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class dm8 {
    public final am8 a;
    public final ne3 b;
    public byte c = 0;
    public byte d = 0;
    public ep4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public dm8(ne3 ne3Var, am8 am8Var) {
        this.b = ne3Var;
        this.a = am8Var;
    }

    public final void a(xkc xkcVar) {
        ep4 ep4Var;
        if (this.c != 1 || (ep4Var = this.e) == null) {
            return;
        }
        this.e = null;
        this.c = (byte) 0;
        ep4Var.N = true;
        ep4Var.d();
        am.g3(new ci4(ep4Var, xkcVar, (byte) 10), 100L);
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
        ep4 ep4Var = this.e;
        ne3 ne3Var = this.b;
        am8 am8Var = this.a;
        if (ep4Var == null) {
            am8Var.l0();
            ne3Var.g(this, b);
            return;
        }
        this.e = null;
        boolean z3 = z && b == 1;
        Objects.requireNonNull(am8Var);
        ok8 ok8Var = new ok8(am8Var, (byte) 6);
        if (!ep4Var.N) {
            ep4Var.N = true;
            ep4Var.d();
            zxa zxaVar = ep4Var.G;
            if (zxaVar != null) {
                zxaVar.d();
                ep4Var.H.d();
            }
            if (z3 && ep4Var.h) {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(r63.f);
                animatorSet.playTogether(ObjectAnimator.ofFloat(ep4Var.j, (Property<dp4, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(ep4Var.j, (Property<dp4, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(ep4Var.j, (Property<dp4, Float>) View.SCALE_Y, 0.1f));
                animatorSet.addListener(new v5(ep4Var, ok8Var, (byte) 22));
                animatorSet.start();
            } else {
                ep4Var.f(ok8Var);
            }
        }
        ne3Var.g(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        ep4 ep4Var = this.e;
        if (ep4Var == null) {
            return null;
        }
        try {
            ImageView imageView = ep4Var.n;
            if (imageView != null && imageView.getVisibility() == 0 && (ep4Var.n.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) ep4Var.n.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                return bitmap.copy(bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888, false);
            }
            em8 em8Var = ep4Var.l;
            if (em8Var == null || !em8Var.isAvailable()) {
                return null;
            }
            return ep4Var.l.getBitmap();
        } catch (Throwable th) {
            lf4.g(th, true);
            return null;
        }
    }

    public final void e() {
        ep4 ep4Var = this.e;
        if (ep4Var != null) {
            ep4Var.l();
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

    public final em8 i(Activity activity, Bitmap bitmap, boolean z) {
        ne3 ne3Var;
        float f;
        int i;
        byte b;
        if (this.c != 0) {
            t8d.g(this.c, "startFloating in state ");
            return null;
        }
        ne3 ne3Var2 = this.b;
        ArrayList arrayList = (ArrayList) ne3Var2.c;
        final byte b2 = 1;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            dm8 dm8Var = (dm8) arrayList.get(size);
            if (dm8Var != this && dm8Var.g() && dm8Var.a.U() == this.a.U()) {
                dm8Var.b();
            }
        }
        final ep4 ep4Var = new ep4(this, activity);
        this.e = ep4Var;
        RectF rectF = new RectF();
        am8 am8Var = ep4Var.b;
        boolean z2 = ep4Var.d;
        if (z2) {
            float M = am.M(126.0f);
            SharedPreferences sharedPreferences = (SharedPreferences) w64.J(true).b;
            float f2 = sharedPreferences.getFloat("x", -1.0f);
            float f3 = sharedPreferences.getFloat("y", -1.0f);
            float p = f2 != -1.0f ? ep4.p(f2, M) : (am.q.x - M) - ep4.n();
            float e = (f3 != -1.0f ? ep4.e(f3, M) : ep4.e(ep4.n() + a.getCurrentActionBarHeight(), M)) + am.m;
            rectF.set(p, e, p + M, M + e);
            ep4Var.D = 1.0f;
            ep4Var.C = 1.0f;
        } else {
            ep4.k(rectF, am8Var.X(), am8Var.v0());
            ep4Var.C = ((SharedPreferences) w64.J(z2).b).getFloat("scale_factor", 1.0f);
            Point point = am.q;
            ep4Var.D = (Math.min(point.x, point.y) - (ep4.n() * 2.0f)) / ep4Var.i();
        }
        ep4Var.A = (int) rectF.width();
        ep4Var.B = (int) rectF.height();
        ep4Var.E = rectF.left;
        ep4Var.F = rectF.top - am.m;
        int X = am8Var.X();
        int v0 = am8Var.v0();
        float f4 = ((X <= 0 || v0 <= 0) ? 0.5625f : ((float) v0) / ((float) X)) < 1.0f ? 0.6f : 0.45f;
        zmc zmcVar = ep4Var.I;
        zmcVar.q = f4;
        zmcVar.a();
        zxa zxaVar = new zxa(ep4Var, ep4.W);
        aya ayaVar = new aya();
        ayaVar.a(0.75f);
        ayaVar.b(650.0f);
        zxaVar.m = ayaVar;
        final byte b3 = 0;
        zxaVar.a(new zu3() { // from class: vo4
            @Override // zu3
            public final void a(zxa zxaVar2, boolean z3, float f5, float f6) {
                byte b4 = b3;
                ep4 ep4Var2 = ep4Var;
                switch (b4) {
                    case 0:
                        ((SharedPreferences) w64.J(ep4Var2.d).b).edit().putFloat("x", f5).apply();
                        ep4Var2.a.b.d();
                        break;
                    default:
                        ((SharedPreferences) w64.J(ep4Var2.d).b).edit().putFloat("y", f5).apply();
                        ep4Var2.a.b.d();
                        break;
                }
            }
        });
        ep4Var.G = zxaVar;
        zxa zxaVar2 = new zxa(ep4Var, ep4.X);
        aya ayaVar2 = new aya();
        ayaVar2.a(0.75f);
        ayaVar2.b(650.0f);
        zxaVar2.m = ayaVar2;
        zxaVar2.a(new zu3() { // from class: vo4
            @Override // zu3
            public final void a(zxa zxaVar22, boolean z3, float f5, float f6) {
                byte b4 = b2;
                ep4 ep4Var2 = ep4Var;
                switch (b4) {
                    case 0:
                        ((SharedPreferences) w64.J(ep4Var2.d).b).edit().putFloat("x", f5).apply();
                        ep4Var2.a.b.d();
                        break;
                    default:
                        ((SharedPreferences) w64.J(ep4Var2.d).b).edit().putFloat("y", f5).apply();
                        ep4Var2.a.b.d();
                        break;
                }
            }
        });
        ep4Var.H = zxaVar2;
        Activity activity2 = ep4Var.c;
        int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new t53(ep4Var, b2));
        ep4Var.s = scaleGestureDetector;
        scaleGestureDetector.setQuickScaleEnabled(false);
        ep4Var.s.setStylusScaleEnabled(false);
        ep4Var.t = new fj4(activity2, new ap4(ep4Var, scaledTouchSlop));
        ep4Var.k = new wo4(ep4Var, activity2, b2);
        dp4 dp4Var = new dp4(ep4Var, activity2);
        ep4Var.j = dp4Var;
        dp4Var.addView(ep4Var.k, b1f.c(-1.0f, -1));
        wo4 wo4Var = ep4Var.k;
        if (z2) {
            wo4Var.setOutlineProvider(gqc.a);
        } else {
            float M2 = am.M(10.0f);
            rj rjVar = gqc.a;
            wo4Var.setOutlineProvider(new eqc(0, M2));
            hxb.h(jwb.Vg, null, ep4Var.k);
        }
        ep4Var.k.setClipToOutline(true);
        ImageView imageView = new ImageView(activity2);
        ep4Var.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        ep4Var.n.setVisibility(8);
        ep4Var.k.addView(ep4Var.n, b1f.c(-1.0f, -1));
        byte b4 = 3;
        if (z2) {
            bp4 bp4Var = new bp4(ep4Var, activity2);
            ep4Var.r = bp4Var;
            ep4Var.k.addView(bp4Var, b1f.c(-1.0f, -1));
            ne3Var = ne3Var2;
            f = -1.0f;
            i = -1;
        } else {
            zmcVar.n = new no6(ep4Var);
            ep4Var.o = new wo4(ep4Var, activity2, b3);
            wo4 wo4Var2 = ep4Var.o;
            Objects.requireNonNull(wo4Var2);
            ep4Var.J = new t6a(new wk4(wo4Var2, b4), true);
            ep4Var.o.setWillNotDraw(false);
            ep4Var.o.setAlpha(0.0f);
            View view = new View(activity2);
            view.setBackgroundColor(1275068416);
            ep4Var.o.addView(view, b1f.c(-1.0f, -1));
            int M3 = am.M(8.0f);
            ImageView imageView2 = new ImageView(activity2);
            imageView2.setImageResource(R.drawable.pip_video_close);
            int i2 = jwb.Wg;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            hxb.s(imageView2, i2, null, mode);
            int i3 = jwb.i6;
            ne3Var = ne3Var2;
            pg0 f0 = jwb.f0(jwb.x0(null, i3, false), 1, -1);
            dxb M4 = hxb.M(i3);
            imageView2.setBackground(f0);
            hxb.j(imageView2, f0, null, M4, null);
            imageView2.setPadding(M3, M3, M3, M3);
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: to4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b5 = b3;
                    ep4 ep4Var2 = ep4Var;
                    switch (b5) {
                        case 0:
                            ep4Var2.a.c(true, true);
                            break;
                        case 1:
                            dm8 dm8Var2 = ep4Var2.a;
                            if (dm8Var2.c == 1) {
                                ne3 ne3Var3 = dm8Var2.b;
                                ok8 ok8Var = new ok8(dm8Var2, (byte) 7);
                                if (ne3Var3.b && (launchActivity = (LaunchActivity) ne3Var3.f) != null && !am.I1(launchActivity)) {
                                    ok8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) ne3Var3.d).add(ok8Var);
                                    if (((LaunchActivity) ne3Var3.f) != null && !ne3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ne3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            lf4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            ep4Var2.r();
                            break;
                    }
                }
            });
            ep4Var.o.addView(imageView2, b1f.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView3 = new ImageView(activity2);
            imageView3.setImageResource(R.drawable.pip_video_expand);
            hxb.s(imageView3, i2, null, mode);
            final byte b5 = 1;
            pg0 f02 = jwb.f0(jwb.x0(null, i3, false), 1, -1);
            dxb M5 = hxb.M(i3);
            imageView3.setBackground(f02);
            hxb.j(imageView3, f02, null, M5, null);
            imageView3.setPadding(M3, M3, M3, M3);
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: to4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b52 = b5;
                    ep4 ep4Var2 = ep4Var;
                    switch (b52) {
                        case 0:
                            ep4Var2.a.c(true, true);
                            break;
                        case 1:
                            dm8 dm8Var2 = ep4Var2.a;
                            if (dm8Var2.c == 1) {
                                ne3 ne3Var3 = dm8Var2.b;
                                ok8 ok8Var = new ok8(dm8Var2, (byte) 7);
                                if (ne3Var3.b && (launchActivity = (LaunchActivity) ne3Var3.f) != null && !am.I1(launchActivity)) {
                                    ok8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) ne3Var3.d).add(ok8Var);
                                    if (((LaunchActivity) ne3Var3.f) != null && !ne3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ne3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            lf4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            ep4Var2.r();
                            break;
                    }
                }
            });
            ep4Var.o.addView(imageView3, b1f.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
            ImageView imageView4 = new ImageView(activity2);
            ep4Var.p = imageView4;
            hxb.s(imageView4, i2, null, mode);
            hxb.R(ep4Var.p, jwb.f0(jwb.x0(null, i3, false), 1, -1), null, hxb.M(i3), null);
            final byte b6 = 2;
            ep4Var.p.setOnClickListener(new View.OnClickListener() { // from class: to4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b52 = b6;
                    ep4 ep4Var2 = ep4Var;
                    switch (b52) {
                        case 0:
                            ep4Var2.a.c(true, true);
                            break;
                        case 1:
                            dm8 dm8Var2 = ep4Var2.a;
                            if (dm8Var2.c == 1) {
                                ne3 ne3Var3 = dm8Var2.b;
                                ok8 ok8Var = new ok8(dm8Var2, (byte) 7);
                                if (ne3Var3.b && (launchActivity = (LaunchActivity) ne3Var3.f) != null && !am.I1(launchActivity)) {
                                    ok8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) ne3Var3.d).add(ok8Var);
                                    if (((LaunchActivity) ne3Var3.f) != null && !ne3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ne3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            lf4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            ep4Var2.r();
                            break;
                    }
                }
            });
            ep4Var.p.setVisibility(am8Var.K0() ? 0 : 8);
            ep4Var.o.addView(ep4Var.p, b1f.e(38, 38, 17));
            cp4 cp4Var = new cp4(ep4Var, activity2);
            ep4Var.q = cp4Var;
            cp4Var.setVisibility(am8Var.K0() ? 0 : 8);
            f = -1.0f;
            i = -1;
            ep4Var.o.addView(ep4Var.q, b1f.c(-1.0f, -1));
            ep4Var.k.addView(ep4Var.o, b1f.c(-1.0f, -1));
        }
        View R = am8Var.R();
        ep4Var.m = R;
        if (R != null) {
            am.E2(R);
            ep4Var.k.addView(ep4Var.m, 0, b1f.c(f, i));
        } else {
            em8 em8Var = new em8(activity2);
            ep4Var.l = em8Var;
            if (z2) {
                em8Var.setScaleX(1.0166667f);
                ep4Var.l.setScaleY(1.0166667f);
            }
            ep4Var.k.addView(ep4Var.l, 0, b1f.c(-1.0f, -1));
        }
        if (bitmap != null && ep4Var.l != null) {
            ep4Var.n.setImageBitmap(bitmap);
            ep4Var.n.setVisibility(0);
            ep4Var.l.setFirstFrameCallback(new uo4(ep4Var, (byte) 3));
        }
        ep4Var.a();
        if (z) {
            ep4Var.j.setAlpha(0.0f);
            ep4Var.j.setScaleX(0.1f);
            ep4Var.j.setScaleY(0.1f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(250L);
            animatorSet.setInterpolator(r63.f);
            b = 1;
            animatorSet.playTogether(ObjectAnimator.ofFloat(ep4Var.j, (Property<dp4, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(ep4Var.j, (Property<dp4, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(ep4Var.j, (Property<dp4, Float>) View.SCALE_Y, 1.0f));
            animatorSet.start();
        } else {
            b = 1;
        }
        ep4Var.l();
        em8 em8Var2 = ep4Var.l;
        this.c = b;
        ne3Var.d();
        return em8Var2;
    }
}
