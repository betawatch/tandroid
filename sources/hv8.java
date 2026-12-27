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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class hv8 {
    public final ev8 a;
    public final rh3 b;
    public byte c = 0;
    public byte d = 0;
    public mu4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public hv8(rh3 rh3Var, ev8 ev8Var) {
        this.b = rh3Var;
        this.a = ev8Var;
    }

    public final void a(qhe qheVar) {
        mu4 mu4Var;
        if (this.c != 1 || (mu4Var = this.e) == null) {
            return;
        }
        this.e = null;
        this.c = (byte) 0;
        mu4Var.O = true;
        mu4Var.d();
        an.i3(new en4(mu4Var, qheVar, (byte) 16), 100L);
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
        mu4 mu4Var = this.e;
        rh3 rh3Var = this.b;
        ev8 ev8Var = this.a;
        if (mu4Var == null) {
            ev8Var.e0();
            rh3Var.g(this, b);
            return;
        }
        this.e = null;
        boolean z3 = z && b == 1;
        Objects.requireNonNull(ev8Var);
        vp8 vp8Var = new vp8(ev8Var, (byte) 16);
        if (!mu4Var.O) {
            mu4Var.O = true;
            mu4Var.d();
            z8b z8bVar = mu4Var.H;
            if (z8bVar != null) {
                z8bVar.d();
                mu4Var.I.d();
            }
            if (z3 && mu4Var.i) {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(d93.f);
                animatorSet.playTogether(ObjectAnimator.ofFloat(mu4Var.k, (Property<lu4, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(mu4Var.k, (Property<lu4, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(mu4Var.k, (Property<lu4, Float>) View.SCALE_Y, 0.1f));
                animatorSet.addListener(new v5((Object) mu4Var, (Object) vp8Var, (byte) 23));
                animatorSet.start();
            } else {
                mu4Var.f(vp8Var);
            }
        }
        rh3Var.g(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        mu4 mu4Var = this.e;
        if (mu4Var == null) {
            return null;
        }
        try {
            ImageView imageView = mu4Var.o;
            if (imageView != null && imageView.getVisibility() == 0 && (mu4Var.o.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) mu4Var.o.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                return bitmap.copy(bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888, false);
            }
            iv8 iv8Var = mu4Var.m;
            if (iv8Var == null || !iv8Var.isAvailable()) {
                return null;
            }
            return mu4Var.m.getBitmap();
        } catch (Throwable th) {
            mk4.g(th, true);
            return null;
        }
    }

    public final void e() {
        mu4 mu4Var = this.e;
        if (mu4Var != null) {
            mu4Var.l();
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

    public final iv8 i(Activity activity, Bitmap bitmap, boolean z) {
        rh3 rh3Var;
        ev8 ev8Var;
        int i;
        float f;
        byte b;
        if (this.c != 0) {
            yaf.f(this.c, "startFloating in state ");
            return null;
        }
        rh3 rh3Var2 = this.b;
        ArrayList arrayList = (ArrayList) rh3Var2.c;
        final byte b2 = 1;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            hv8 hv8Var = (hv8) arrayList.get(size);
            if (hv8Var != this && hv8Var.g() && hv8Var.a.N() == this.a.N()) {
                hv8Var.b();
            }
        }
        final mu4 mu4Var = new mu4(this, activity);
        this.e = mu4Var;
        RectF rectF = new RectF();
        ev8 ev8Var2 = mu4Var.b;
        boolean z2 = mu4Var.d;
        if (z2) {
            float M = an.M(126.0f);
            SharedPreferences sharedPreferences = ju4.c(true).a;
            float f2 = sharedPreferences.getFloat("x", -1.0f);
            float f3 = sharedPreferences.getFloat("y", -1.0f);
            float p = f2 != -1.0f ? mu4.p(f2, M) : (an.q.x - M) - mu4.n();
            float e = (f3 != -1.0f ? mu4.e(f3, M) : mu4.e(mu4.n() + a.getCurrentActionBarHeight(), M)) + an.m;
            rectF.set(p, e, p + M, M + e);
            mu4Var.E = 1.0f;
            mu4Var.D = 1.0f;
        } else {
            mu4.k(rectF, ev8Var2.R(), ev8Var2.q0());
            mu4Var.D = ju4.c(z2).a.getFloat("scale_factor", 1.0f);
            Point point = an.q;
            mu4Var.E = (Math.min(point.x, point.y) - (mu4.n() * 2.0f)) / mu4Var.i();
        }
        mu4Var.B = (int) rectF.width();
        mu4Var.C = (int) rectF.height();
        mu4Var.F = rectF.left;
        mu4Var.G = rectF.top - an.m;
        int R = ev8Var2.R();
        int q0 = ev8Var2.q0();
        float f4 = ((R <= 0 || q0 <= 0) ? 0.5625f : ((float) q0) / ((float) R)) < 1.0f ? 0.6f : 0.45f;
        yje yjeVar = mu4Var.J;
        yjeVar.q = f4;
        yjeVar.a();
        z8b z8bVar = new z8b(mu4Var, mu4.X);
        a9b a9bVar = new a9b();
        a9bVar.a(0.75f);
        a9bVar.b(650.0f);
        z8bVar.m = a9bVar;
        final byte b3 = 0;
        z8bVar.a(new fz3() { // from class: du4
            @Override // fz3
            public final void a(z8b z8bVar2, boolean z3, float f5, float f6) {
                byte b4 = b3;
                mu4 mu4Var2 = mu4Var;
                switch (b4) {
                    case 0:
                        ju4.c(mu4Var2.d).a.edit().putFloat("x", f5).apply();
                        mu4Var2.a.b.d();
                        break;
                    default:
                        ju4.c(mu4Var2.d).a.edit().putFloat("y", f5).apply();
                        mu4Var2.a.b.d();
                        break;
                }
            }
        });
        mu4Var.H = z8bVar;
        z8b z8bVar2 = new z8b(mu4Var, mu4.Y);
        a9b a9bVar2 = new a9b();
        a9bVar2.a(0.75f);
        a9bVar2.b(650.0f);
        z8bVar2.m = a9bVar2;
        z8bVar2.a(new fz3() { // from class: du4
            @Override // fz3
            public final void a(z8b z8bVar22, boolean z3, float f5, float f6) {
                byte b4 = b2;
                mu4 mu4Var2 = mu4Var;
                switch (b4) {
                    case 0:
                        ju4.c(mu4Var2.d).a.edit().putFloat("x", f5).apply();
                        mu4Var2.a.b.d();
                        break;
                    default:
                        ju4.c(mu4Var2.d).a.edit().putFloat("y", f5).apply();
                        mu4Var2.a.b.d();
                        break;
                }
            }
        });
        mu4Var.I = z8bVar2;
        Activity activity2 = mu4Var.c;
        int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new f83(mu4Var, b2));
        mu4Var.t = scaleGestureDetector;
        scaleGestureDetector.setQuickScaleEnabled(false);
        mu4Var.t.setStylusScaleEnabled(false);
        mu4Var.u = new bl3(activity2, new iu4(mu4Var, scaledTouchSlop));
        mu4Var.l = new eu4(mu4Var, activity2, b2);
        lu4 lu4Var = new lu4(mu4Var, activity2);
        mu4Var.k = lu4Var;
        lu4Var.addView(mu4Var.l, tzg.c(-1.0f, -1));
        eu4 eu4Var = mu4Var.l;
        if (z2) {
            eu4Var.setOutlineProvider(joe.a);
        } else {
            float M2 = an.M(10.0f);
            sk skVar = joe.a;
            eu4Var.setOutlineProvider(new hoe(0, M2));
            qsd.h(ord.Pg, null, mu4Var.l);
        }
        eu4 eu4Var2 = mu4Var.l;
        boolean z3 = mu4Var.e;
        eu4Var2.setClipToOutline(!z3);
        ImageView imageView = new ImageView(activity2);
        mu4Var.o = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        mu4Var.o.setVisibility(8);
        mu4Var.l.addView(mu4Var.o, tzg.c(-1.0f, -1));
        if (z2) {
            ku4 ku4Var = new ku4(mu4Var, activity2);
            mu4Var.s = ku4Var;
            mu4Var.l.addView(ku4Var, tzg.c(-1.0f, -1));
            rh3Var = rh3Var2;
            f = -1.0f;
            ev8Var = ev8Var2;
            i = -1;
        } else {
            yjeVar.n = new zo4(mu4Var, b2);
            mu4Var.p = new eu4(mu4Var, activity2, b3);
            eu4 eu4Var3 = mu4Var.p;
            Objects.requireNonNull(eu4Var3);
            mu4Var.K = new dha(new bp4(eu4Var3, (byte) 6), true);
            mu4Var.p.setWillNotDraw(false);
            mu4Var.p.setAlpha(0.0f);
            View view = new View(activity2);
            view.setBackgroundColor(1275068416);
            mu4Var.p.addView(view, tzg.c(-1.0f, -1));
            int M3 = an.M(8.0f);
            ImageView imageView2 = new ImageView(activity2);
            imageView2.setImageResource(R.drawable.pip_video_close);
            int i2 = ord.Qg;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            qsd.s(imageView2, i2, null, mode);
            rh3Var = rh3Var2;
            int i3 = ord.c6;
            ev8Var = ev8Var2;
            e4a d0 = ord.d0(ord.v0(null, i3, false), 1, -1);
            msd M4 = qsd.M(i3);
            imageView2.setBackground(d0);
            qsd.j(imageView2, d0, null, M4, null);
            imageView2.setPadding(M3, M3, M3, M3);
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: bu4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b4 = b3;
                    mu4 mu4Var2 = mu4Var;
                    switch (b4) {
                        case 0:
                            mu4Var2.a.c(true, true);
                            break;
                        case 1:
                            hv8 hv8Var2 = mu4Var2.a;
                            if (hv8Var2.c == 1) {
                                rh3 rh3Var3 = hv8Var2.b;
                                vp8 vp8Var = new vp8(hv8Var2, (byte) 17);
                                if (rh3Var3.b && (launchActivity = (LaunchActivity) rh3Var3.f) != null && !an.J1(launchActivity)) {
                                    vp8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) rh3Var3.d).add(vp8Var);
                                    if (((LaunchActivity) rh3Var3.f) != null && !rh3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) rh3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            mk4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            mu4Var2.r();
                            break;
                    }
                }
            });
            mu4Var.p.addView(imageView2, tzg.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView3 = new ImageView(activity2);
            imageView3.setImageResource(R.drawable.pip_video_expand);
            qsd.s(imageView3, i2, null, mode);
            final byte b4 = 1;
            e4a d02 = ord.d0(ord.v0(null, i3, false), 1, -1);
            msd M5 = qsd.M(i3);
            imageView3.setBackground(d02);
            qsd.j(imageView3, d02, null, M5, null);
            imageView3.setPadding(M3, M3, M3, M3);
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: bu4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b42 = b4;
                    mu4 mu4Var2 = mu4Var;
                    switch (b42) {
                        case 0:
                            mu4Var2.a.c(true, true);
                            break;
                        case 1:
                            hv8 hv8Var2 = mu4Var2.a;
                            if (hv8Var2.c == 1) {
                                rh3 rh3Var3 = hv8Var2.b;
                                vp8 vp8Var = new vp8(hv8Var2, (byte) 17);
                                if (rh3Var3.b && (launchActivity = (LaunchActivity) rh3Var3.f) != null && !an.J1(launchActivity)) {
                                    vp8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) rh3Var3.d).add(vp8Var);
                                    if (((LaunchActivity) rh3Var3.f) != null && !rh3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) rh3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            mk4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            mu4Var2.r();
                            break;
                    }
                }
            });
            mu4Var.p.addView(imageView3, tzg.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
            ImageView imageView4 = new ImageView(activity2);
            mu4Var.q = imageView4;
            qsd.s(imageView4, i2, null, mode);
            qsd.R(mu4Var.q, ord.d0(ord.v0(null, i3, false), 1, -1), null, qsd.M(i3), null);
            final byte b5 = 2;
            mu4Var.q.setOnClickListener(new View.OnClickListener() { // from class: bu4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b42 = b5;
                    mu4 mu4Var2 = mu4Var;
                    switch (b42) {
                        case 0:
                            mu4Var2.a.c(true, true);
                            break;
                        case 1:
                            hv8 hv8Var2 = mu4Var2.a;
                            if (hv8Var2.c == 1) {
                                rh3 rh3Var3 = hv8Var2.b;
                                vp8 vp8Var = new vp8(hv8Var2, (byte) 17);
                                if (rh3Var3.b && (launchActivity = (LaunchActivity) rh3Var3.f) != null && !an.J1(launchActivity)) {
                                    vp8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) rh3Var3.d).add(vp8Var);
                                    if (((LaunchActivity) rh3Var3.f) != null && !rh3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) rh3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            mk4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            mu4Var2.r();
                            break;
                    }
                }
            });
            mu4Var.q.setVisibility(ev8Var.F0() ? 0 : 8);
            mu4Var.p.addView(mu4Var.q, tzg.e(38, 38, 17));
            dd ddVar = new dd(mu4Var, activity2);
            mu4Var.r = ddVar;
            ddVar.setVisibility(ev8Var.F0() ? 0 : 8);
            i = -1;
            f = -1.0f;
            mu4Var.p.addView(mu4Var.r, tzg.c(-1.0f, -1));
            mu4Var.l.addView(mu4Var.p, tzg.c(-1.0f, -1));
        }
        View J = ev8Var.J();
        mu4Var.n = J;
        if (J != null) {
            an.F2(J);
            mu4Var.l.addView(mu4Var.n, 0, tzg.c(f, i));
        } else {
            iv8 iv8Var = new iv8(activity2);
            mu4Var.m = iv8Var;
            if (z2 && !z3) {
                iv8Var.setScaleX(1.0166667f);
                mu4Var.m.setScaleY(1.0166667f);
            }
            mu4Var.l.addView(mu4Var.m, 0, tzg.c(-1.0f, -1));
        }
        byte b6 = 3;
        if (bitmap != null && mu4Var.m != null) {
            mu4Var.o.setImageBitmap(bitmap);
            mu4Var.o.setVisibility(0);
            mu4Var.m.setFirstFrameCallback(new cu4(mu4Var, b6));
        }
        mu4Var.a();
        if (z) {
            mu4Var.k.setAlpha(0.0f);
            mu4Var.k.setScaleX(0.1f);
            mu4Var.k.setScaleY(0.1f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(250L);
            animatorSet.setInterpolator(d93.f);
            b = 1;
            animatorSet.playTogether(ObjectAnimator.ofFloat(mu4Var.k, (Property<lu4, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(mu4Var.k, (Property<lu4, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(mu4Var.k, (Property<lu4, Float>) View.SCALE_Y, 1.0f));
            animatorSet.start();
        } else {
            b = 1;
        }
        mu4Var.l();
        iv8 iv8Var2 = mu4Var.m;
        this.c = b;
        rh3Var.d();
        return iv8Var2;
    }
}
