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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class nm8 {
    public final km8 a;
    public final pe3 b;
    public byte c = 0;
    public byte d = 0;
    public gp4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public nm8(pe3 pe3Var, km8 km8Var) {
        this.b = pe3Var;
        this.a = km8Var;
    }

    public final void a(glc glcVar) {
        gp4 gp4Var;
        if (this.c != 1 || (gp4Var = this.e) == null) {
            return;
        }
        this.e = null;
        this.c = (byte) 0;
        gp4Var.N = true;
        gp4Var.d();
        bm.g3(new di4(gp4Var, glcVar, (byte) 10), 100L);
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
        gp4 gp4Var = this.e;
        pe3 pe3Var = this.b;
        km8 km8Var = this.a;
        if (gp4Var == null) {
            km8Var.m0();
            pe3Var.g(this, b);
            return;
        }
        this.e = null;
        boolean z3 = z && b == 1;
        Objects.requireNonNull(km8Var);
        mk8 mk8Var = new mk8(km8Var, (byte) 8);
        if (!gp4Var.N) {
            gp4Var.N = true;
            gp4Var.d();
            fya fyaVar = gp4Var.G;
            if (fyaVar != null) {
                fyaVar.d();
                gp4Var.H.d();
            }
            if (z3 && gp4Var.h) {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(t63.f);
                animatorSet.playTogether(ObjectAnimator.ofFloat(gp4Var.j, (Property<fp4, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(gp4Var.j, (Property<fp4, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(gp4Var.j, (Property<fp4, Float>) View.SCALE_Y, 0.1f));
                animatorSet.addListener(new v5(gp4Var, mk8Var, (byte) 22));
                animatorSet.start();
            } else {
                gp4Var.f(mk8Var);
            }
        }
        pe3Var.g(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        gp4 gp4Var = this.e;
        if (gp4Var == null) {
            return null;
        }
        try {
            ImageView imageView = gp4Var.n;
            if (imageView != null && imageView.getVisibility() == 0 && (gp4Var.n.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) gp4Var.n.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                return bitmap.copy(bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888, false);
            }
            om8 om8Var = gp4Var.l;
            if (om8Var == null || !om8Var.isAvailable()) {
                return null;
            }
            return gp4Var.l.getBitmap();
        } catch (Throwable th) {
            mf4.g(th, true);
            return null;
        }
    }

    public final void e() {
        gp4 gp4Var = this.e;
        if (gp4Var != null) {
            gp4Var.l();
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

    public final om8 i(Activity activity, Bitmap bitmap, boolean z) {
        pe3 pe3Var;
        float f;
        int i;
        byte b;
        if (this.c != 0) {
            c9d.g(this.c, "startFloating in state ");
            return null;
        }
        pe3 pe3Var2 = this.b;
        ArrayList arrayList = (ArrayList) pe3Var2.c;
        final byte b2 = 1;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            nm8 nm8Var = (nm8) arrayList.get(size);
            if (nm8Var != this && nm8Var.g() && nm8Var.a.W() == this.a.W()) {
                nm8Var.b();
            }
        }
        final gp4 gp4Var = new gp4(this, activity);
        this.e = gp4Var;
        RectF rectF = new RectF();
        km8 km8Var = gp4Var.b;
        boolean z2 = gp4Var.d;
        if (z2) {
            float M = bm.M(126.0f);
            SharedPreferences sharedPreferences = (SharedPreferences) tm4.P(true).b;
            float f2 = sharedPreferences.getFloat("x", -1.0f);
            float f3 = sharedPreferences.getFloat("y", -1.0f);
            float p = f2 != -1.0f ? gp4.p(f2, M) : (bm.q.x - M) - gp4.n();
            float e = (f3 != -1.0f ? gp4.e(f3, M) : gp4.e(gp4.n() + a.getCurrentActionBarHeight(), M)) + bm.m;
            rectF.set(p, e, p + M, M + e);
            gp4Var.D = 1.0f;
            gp4Var.C = 1.0f;
        } else {
            gp4.k(rectF, km8Var.Z(), km8Var.x0());
            gp4Var.C = ((SharedPreferences) tm4.P(z2).b).getFloat("scale_factor", 1.0f);
            Point point = bm.q;
            gp4Var.D = (Math.min(point.x, point.y) - (gp4.n() * 2.0f)) / gp4Var.i();
        }
        gp4Var.A = (int) rectF.width();
        gp4Var.B = (int) rectF.height();
        gp4Var.E = rectF.left;
        gp4Var.F = rectF.top - bm.m;
        int Z = km8Var.Z();
        int x0 = km8Var.x0();
        float f4 = ((Z <= 0 || x0 <= 0) ? 0.5625f : ((float) x0) / ((float) Z)) < 1.0f ? 0.6f : 0.45f;
        knc kncVar = gp4Var.I;
        kncVar.q = f4;
        kncVar.a();
        fya fyaVar = new fya(gp4Var, gp4.W);
        gya gyaVar = new gya();
        gyaVar.a(0.75f);
        gyaVar.b(650.0f);
        fyaVar.m = gyaVar;
        final byte b3 = 0;
        fyaVar.a(new bv3() { // from class: xo4
            @Override // bv3
            public final void a(fya fyaVar2, boolean z3, float f5, float f6) {
                byte b4 = b3;
                gp4 gp4Var2 = gp4Var;
                switch (b4) {
                    case 0:
                        ((SharedPreferences) tm4.P(gp4Var2.d).b).edit().putFloat("x", f5).apply();
                        gp4Var2.a.b.d();
                        break;
                    default:
                        ((SharedPreferences) tm4.P(gp4Var2.d).b).edit().putFloat("y", f5).apply();
                        gp4Var2.a.b.d();
                        break;
                }
            }
        });
        gp4Var.G = fyaVar;
        fya fyaVar2 = new fya(gp4Var, gp4.X);
        gya gyaVar2 = new gya();
        gyaVar2.a(0.75f);
        gyaVar2.b(650.0f);
        fyaVar2.m = gyaVar2;
        fyaVar2.a(new bv3() { // from class: xo4
            @Override // bv3
            public final void a(fya fyaVar22, boolean z3, float f5, float f6) {
                byte b4 = b2;
                gp4 gp4Var2 = gp4Var;
                switch (b4) {
                    case 0:
                        ((SharedPreferences) tm4.P(gp4Var2.d).b).edit().putFloat("x", f5).apply();
                        gp4Var2.a.b.d();
                        break;
                    default:
                        ((SharedPreferences) tm4.P(gp4Var2.d).b).edit().putFloat("y", f5).apply();
                        gp4Var2.a.b.d();
                        break;
                }
            }
        });
        gp4Var.H = fyaVar2;
        Activity activity2 = gp4Var.c;
        int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new v53(gp4Var, b2));
        gp4Var.s = scaleGestureDetector;
        scaleGestureDetector.setQuickScaleEnabled(false);
        gp4Var.s.setStylusScaleEnabled(false);
        gp4Var.t = new so4(activity2, new cp4(gp4Var, scaledTouchSlop));
        gp4Var.k = new yo4(gp4Var, activity2, b2);
        fp4 fp4Var = new fp4(gp4Var, activity2);
        gp4Var.j = fp4Var;
        fp4Var.addView(gp4Var.k, k1f.c(-1.0f, -1));
        yo4 yo4Var = gp4Var.k;
        if (z2) {
            yo4Var.setOutlineProvider(qqc.a);
        } else {
            float M2 = bm.M(10.0f);
            sj sjVar = qqc.a;
            yo4Var.setOutlineProvider(new oqc(0, M2));
            lxb.h(nwb.Vg, null, gp4Var.k);
        }
        gp4Var.k.setClipToOutline(true);
        ImageView imageView = new ImageView(activity2);
        gp4Var.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        gp4Var.n.setVisibility(8);
        gp4Var.k.addView(gp4Var.n, k1f.c(-1.0f, -1));
        if (z2) {
            dp4 dp4Var = new dp4(gp4Var, activity2);
            gp4Var.r = dp4Var;
            gp4Var.k.addView(dp4Var, k1f.c(-1.0f, -1));
            pe3Var = pe3Var2;
            f = -1.0f;
            i = -1;
        } else {
            kncVar.n = new a55(gp4Var, (byte) 28);
            gp4Var.o = new yo4(gp4Var, activity2, b3);
            yo4 yo4Var2 = gp4Var.o;
            Objects.requireNonNull(yo4Var2);
            gp4Var.J = new z6a(new ok4(yo4Var2, (byte) 5), true);
            gp4Var.o.setWillNotDraw(false);
            gp4Var.o.setAlpha(0.0f);
            View view = new View(activity2);
            view.setBackgroundColor(1275068416);
            gp4Var.o.addView(view, k1f.c(-1.0f, -1));
            int M3 = bm.M(8.0f);
            ImageView imageView2 = new ImageView(activity2);
            imageView2.setImageResource(R.drawable.pip_video_close);
            int i2 = nwb.Wg;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            lxb.s(imageView2, i2, null, mode);
            int i3 = nwb.i6;
            pe3Var = pe3Var2;
            pg0 f0 = nwb.f0(nwb.x0(null, i3, false), 1, -1);
            hxb M4 = lxb.M(i3);
            imageView2.setBackground(f0);
            lxb.j(imageView2, f0, null, M4, null);
            imageView2.setPadding(M3, M3, M3, M3);
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: vo4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b4 = b3;
                    gp4 gp4Var2 = gp4Var;
                    switch (b4) {
                        case 0:
                            gp4Var2.a.c(true, true);
                            break;
                        case 1:
                            nm8 nm8Var2 = gp4Var2.a;
                            if (nm8Var2.c == 1) {
                                pe3 pe3Var3 = nm8Var2.b;
                                mk8 mk8Var = new mk8(nm8Var2, (byte) 9);
                                if (pe3Var3.b && (launchActivity = (LaunchActivity) pe3Var3.f) != null && !bm.I1(launchActivity)) {
                                    mk8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) pe3Var3.d).add(mk8Var);
                                    if (((LaunchActivity) pe3Var3.f) != null && !pe3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) pe3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            mf4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            gp4Var2.r();
                            break;
                    }
                }
            });
            gp4Var.o.addView(imageView2, k1f.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView3 = new ImageView(activity2);
            imageView3.setImageResource(R.drawable.pip_video_expand);
            lxb.s(imageView3, i2, null, mode);
            final byte b4 = 1;
            pg0 f02 = nwb.f0(nwb.x0(null, i3, false), 1, -1);
            hxb M5 = lxb.M(i3);
            imageView3.setBackground(f02);
            lxb.j(imageView3, f02, null, M5, null);
            imageView3.setPadding(M3, M3, M3, M3);
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: vo4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b42 = b4;
                    gp4 gp4Var2 = gp4Var;
                    switch (b42) {
                        case 0:
                            gp4Var2.a.c(true, true);
                            break;
                        case 1:
                            nm8 nm8Var2 = gp4Var2.a;
                            if (nm8Var2.c == 1) {
                                pe3 pe3Var3 = nm8Var2.b;
                                mk8 mk8Var = new mk8(nm8Var2, (byte) 9);
                                if (pe3Var3.b && (launchActivity = (LaunchActivity) pe3Var3.f) != null && !bm.I1(launchActivity)) {
                                    mk8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) pe3Var3.d).add(mk8Var);
                                    if (((LaunchActivity) pe3Var3.f) != null && !pe3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) pe3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            mf4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            gp4Var2.r();
                            break;
                    }
                }
            });
            gp4Var.o.addView(imageView3, k1f.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
            ImageView imageView4 = new ImageView(activity2);
            gp4Var.p = imageView4;
            lxb.s(imageView4, i2, null, mode);
            lxb.R(gp4Var.p, nwb.f0(nwb.x0(null, i3, false), 1, -1), null, lxb.M(i3), null);
            final byte b5 = 2;
            gp4Var.p.setOnClickListener(new View.OnClickListener() { // from class: vo4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b42 = b5;
                    gp4 gp4Var2 = gp4Var;
                    switch (b42) {
                        case 0:
                            gp4Var2.a.c(true, true);
                            break;
                        case 1:
                            nm8 nm8Var2 = gp4Var2.a;
                            if (nm8Var2.c == 1) {
                                pe3 pe3Var3 = nm8Var2.b;
                                mk8 mk8Var = new mk8(nm8Var2, (byte) 9);
                                if (pe3Var3.b && (launchActivity = (LaunchActivity) pe3Var3.f) != null && !bm.I1(launchActivity)) {
                                    mk8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) pe3Var3.d).add(mk8Var);
                                    if (((LaunchActivity) pe3Var3.f) != null && !pe3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) pe3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            mf4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            gp4Var2.r();
                            break;
                    }
                }
            });
            gp4Var.p.setVisibility(km8Var.K0() ? 0 : 8);
            gp4Var.o.addView(gp4Var.p, k1f.e(38, 38, 17));
            ep4 ep4Var = new ep4(gp4Var, activity2);
            gp4Var.q = ep4Var;
            ep4Var.setVisibility(km8Var.K0() ? 0 : 8);
            f = -1.0f;
            i = -1;
            gp4Var.o.addView(gp4Var.q, k1f.c(-1.0f, -1));
            gp4Var.k.addView(gp4Var.o, k1f.c(-1.0f, -1));
        }
        View T = km8Var.T();
        gp4Var.m = T;
        if (T != null) {
            bm.E2(T);
            gp4Var.k.addView(gp4Var.m, 0, k1f.c(f, i));
        } else {
            om8 om8Var = new om8(activity2);
            gp4Var.l = om8Var;
            if (z2) {
                om8Var.setScaleX(1.0166667f);
                gp4Var.l.setScaleY(1.0166667f);
            }
            gp4Var.k.addView(gp4Var.l, 0, k1f.c(-1.0f, -1));
        }
        byte b6 = 3;
        if (bitmap != null && gp4Var.l != null) {
            gp4Var.n.setImageBitmap(bitmap);
            gp4Var.n.setVisibility(0);
            gp4Var.l.setFirstFrameCallback(new wo4(gp4Var, b6));
        }
        gp4Var.a();
        if (z) {
            gp4Var.j.setAlpha(0.0f);
            gp4Var.j.setScaleX(0.1f);
            gp4Var.j.setScaleY(0.1f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(250L);
            animatorSet.setInterpolator(t63.f);
            b = 1;
            animatorSet.playTogether(ObjectAnimator.ofFloat(gp4Var.j, (Property<fp4, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(gp4Var.j, (Property<fp4, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(gp4Var.j, (Property<fp4, Float>) View.SCALE_Y, 1.0f));
            animatorSet.start();
        } else {
            b = 1;
        }
        gp4Var.l();
        om8 om8Var2 = gp4Var.l;
        this.c = b;
        pe3Var.d();
        return om8Var2;
    }
}
