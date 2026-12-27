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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class hu8 {
    public final eu8 a;
    public final qh3 b;
    public byte c = 0;
    public byte d = 0;
    public lu4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public hu8(qh3 qh3Var, eu8 eu8Var) {
        this.b = qh3Var;
        this.a = eu8Var;
    }

    public final void a(ege egeVar) {
        lu4 lu4Var;
        if (this.c != 1 || (lu4Var = this.e) == null) {
            return;
        }
        this.e = null;
        this.c = (byte) 0;
        lu4Var.O = true;
        lu4Var.d();
        an.i3(new dn4(lu4Var, egeVar, (byte) 16), 100L);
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
        lu4 lu4Var = this.e;
        qh3 qh3Var = this.b;
        eu8 eu8Var = this.a;
        if (lu4Var == null) {
            eu8Var.e0();
            qh3Var.g(this, b);
            return;
        }
        this.e = null;
        boolean z3 = z && b == 1;
        Objects.requireNonNull(eu8Var);
        vo8 vo8Var = new vo8(eu8Var, (byte) 16);
        if (!lu4Var.O) {
            lu4Var.O = true;
            lu4Var.d();
            a8b a8bVar = lu4Var.H;
            if (a8bVar != null) {
                a8bVar.d();
                lu4Var.I.d();
            }
            if (z3 && lu4Var.i) {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(c93.f);
                animatorSet.playTogether(ObjectAnimator.ofFloat(lu4Var.k, (Property<ku4, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(lu4Var.k, (Property<ku4, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(lu4Var.k, (Property<ku4, Float>) View.SCALE_Y, 0.1f));
                animatorSet.addListener(new v5((Object) lu4Var, (Object) vo8Var, (byte) 23));
                animatorSet.start();
            } else {
                lu4Var.f(vo8Var);
            }
        }
        qh3Var.g(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        lu4 lu4Var = this.e;
        if (lu4Var == null) {
            return null;
        }
        try {
            ImageView imageView = lu4Var.o;
            if (imageView != null && imageView.getVisibility() == 0 && (lu4Var.o.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) lu4Var.o.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                return bitmap.copy(bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888, false);
            }
            iu8 iu8Var = lu4Var.m;
            if (iu8Var == null || !iu8Var.isAvailable()) {
                return null;
            }
            return lu4Var.m.getBitmap();
        } catch (Throwable th) {
            lk4.g(th, true);
            return null;
        }
    }

    public final void e() {
        lu4 lu4Var = this.e;
        if (lu4Var != null) {
            lu4Var.l();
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

    public final iu8 i(Activity activity, Bitmap bitmap, boolean z) {
        qh3 qh3Var;
        eu8 eu8Var;
        int i;
        float f;
        byte b;
        if (this.c != 0) {
            j9f.f(this.c, "startFloating in state ");
            return null;
        }
        qh3 qh3Var2 = this.b;
        ArrayList arrayList = (ArrayList) qh3Var2.c;
        final byte b2 = 1;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            hu8 hu8Var = (hu8) arrayList.get(size);
            if (hu8Var != this && hu8Var.g() && hu8Var.a.N() == this.a.N()) {
                hu8Var.b();
            }
        }
        final lu4 lu4Var = new lu4(this, activity);
        this.e = lu4Var;
        RectF rectF = new RectF();
        eu8 eu8Var2 = lu4Var.b;
        boolean z2 = lu4Var.d;
        if (z2) {
            float M = an.M(126.0f);
            SharedPreferences sharedPreferences = iu4.c(true).a;
            float f2 = sharedPreferences.getFloat("x", -1.0f);
            float f3 = sharedPreferences.getFloat("y", -1.0f);
            float p = f2 != -1.0f ? lu4.p(f2, M) : (an.q.x - M) - lu4.n();
            float e = (f3 != -1.0f ? lu4.e(f3, M) : lu4.e(lu4.n() + a.getCurrentActionBarHeight(), M)) + an.m;
            rectF.set(p, e, p + M, M + e);
            lu4Var.E = 1.0f;
            lu4Var.D = 1.0f;
        } else {
            lu4.k(rectF, eu8Var2.R(), eu8Var2.q0());
            lu4Var.D = iu4.c(z2).a.getFloat("scale_factor", 1.0f);
            Point point = an.q;
            lu4Var.E = (Math.min(point.x, point.y) - (lu4.n() * 2.0f)) / lu4Var.i();
        }
        lu4Var.B = (int) rectF.width();
        lu4Var.C = (int) rectF.height();
        lu4Var.F = rectF.left;
        lu4Var.G = rectF.top - an.m;
        int R = eu8Var2.R();
        int q0 = eu8Var2.q0();
        float f4 = ((R <= 0 || q0 <= 0) ? 0.5625f : ((float) q0) / ((float) R)) < 1.0f ? 0.6f : 0.45f;
        jie jieVar = lu4Var.J;
        jieVar.q = f4;
        jieVar.a();
        a8b a8bVar = new a8b(lu4Var, lu4.X);
        b8b b8bVar = new b8b();
        b8bVar.a(0.75f);
        b8bVar.b(650.0f);
        a8bVar.m = b8bVar;
        final byte b3 = 0;
        a8bVar.a(new ez3() { // from class: cu4
            @Override // ez3
            public final void a(a8b a8bVar2, boolean z3, float f5, float f6) {
                byte b4 = b3;
                lu4 lu4Var2 = lu4Var;
                switch (b4) {
                    case 0:
                        iu4.c(lu4Var2.d).a.edit().putFloat("x", f5).apply();
                        lu4Var2.a.b.d();
                        break;
                    default:
                        iu4.c(lu4Var2.d).a.edit().putFloat("y", f5).apply();
                        lu4Var2.a.b.d();
                        break;
                }
            }
        });
        lu4Var.H = a8bVar;
        a8b a8bVar2 = new a8b(lu4Var, lu4.Y);
        b8b b8bVar2 = new b8b();
        b8bVar2.a(0.75f);
        b8bVar2.b(650.0f);
        a8bVar2.m = b8bVar2;
        a8bVar2.a(new ez3() { // from class: cu4
            @Override // ez3
            public final void a(a8b a8bVar22, boolean z3, float f5, float f6) {
                byte b4 = b2;
                lu4 lu4Var2 = lu4Var;
                switch (b4) {
                    case 0:
                        iu4.c(lu4Var2.d).a.edit().putFloat("x", f5).apply();
                        lu4Var2.a.b.d();
                        break;
                    default:
                        iu4.c(lu4Var2.d).a.edit().putFloat("y", f5).apply();
                        lu4Var2.a.b.d();
                        break;
                }
            }
        });
        lu4Var.I = a8bVar2;
        Activity activity2 = lu4Var.c;
        int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new e83(lu4Var, b2));
        lu4Var.t = scaleGestureDetector;
        scaleGestureDetector.setQuickScaleEnabled(false);
        lu4Var.t.setStylusScaleEnabled(false);
        lu4Var.u = new al3(activity2, new hu4(lu4Var, scaledTouchSlop));
        lu4Var.l = new du4(lu4Var, activity2, b2);
        ku4 ku4Var = new ku4(lu4Var, activity2);
        lu4Var.k = ku4Var;
        ku4Var.addView(lu4Var.l, hyg.c(-1.0f, -1));
        du4 du4Var = lu4Var.l;
        if (z2) {
            du4Var.setOutlineProvider(ume.a);
        } else {
            float M2 = an.M(10.0f);
            sk skVar = ume.a;
            du4Var.setOutlineProvider(new sme(0, M2));
            hrd.h(fqd.Pg, null, lu4Var.l);
        }
        du4 du4Var2 = lu4Var.l;
        boolean z3 = lu4Var.e;
        du4Var2.setClipToOutline(!z3);
        ImageView imageView = new ImageView(activity2);
        lu4Var.o = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        lu4Var.o.setVisibility(8);
        lu4Var.l.addView(lu4Var.o, hyg.c(-1.0f, -1));
        if (z2) {
            ju4 ju4Var = new ju4(lu4Var, activity2);
            lu4Var.s = ju4Var;
            lu4Var.l.addView(ju4Var, hyg.c(-1.0f, -1));
            qh3Var = qh3Var2;
            f = -1.0f;
            eu8Var = eu8Var2;
            i = -1;
        } else {
            jieVar.n = new yo4(lu4Var, b2);
            lu4Var.p = new du4(lu4Var, activity2, b3);
            du4 du4Var3 = lu4Var.p;
            Objects.requireNonNull(du4Var3);
            lu4Var.K = new ega(new ap4(du4Var3, (byte) 6), true);
            lu4Var.p.setWillNotDraw(false);
            lu4Var.p.setAlpha(0.0f);
            View view = new View(activity2);
            view.setBackgroundColor(1275068416);
            lu4Var.p.addView(view, hyg.c(-1.0f, -1));
            int M3 = an.M(8.0f);
            ImageView imageView2 = new ImageView(activity2);
            imageView2.setImageResource(R.drawable.pip_video_close);
            int i2 = fqd.Qg;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            hrd.s(imageView2, i2, null, mode);
            qh3Var = qh3Var2;
            int i3 = fqd.c6;
            eu8Var = eu8Var2;
            f3a d0 = fqd.d0(fqd.v0(null, i3, false), 1, -1);
            drd M4 = hrd.M(i3);
            imageView2.setBackground(d0);
            hrd.j(imageView2, d0, null, M4, null);
            imageView2.setPadding(M3, M3, M3, M3);
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: au4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b4 = b3;
                    lu4 lu4Var2 = lu4Var;
                    switch (b4) {
                        case 0:
                            lu4Var2.a.c(true, true);
                            break;
                        case 1:
                            hu8 hu8Var2 = lu4Var2.a;
                            if (hu8Var2.c == 1) {
                                qh3 qh3Var3 = hu8Var2.b;
                                vo8 vo8Var = new vo8(hu8Var2, (byte) 17);
                                if (qh3Var3.b && (launchActivity = (LaunchActivity) qh3Var3.f) != null && !an.J1(launchActivity)) {
                                    vo8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) qh3Var3.d).add(vo8Var);
                                    if (((LaunchActivity) qh3Var3.f) != null && !qh3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) qh3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            lk4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            lu4Var2.r();
                            break;
                    }
                }
            });
            lu4Var.p.addView(imageView2, hyg.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView3 = new ImageView(activity2);
            imageView3.setImageResource(R.drawable.pip_video_expand);
            hrd.s(imageView3, i2, null, mode);
            final byte b4 = 1;
            f3a d02 = fqd.d0(fqd.v0(null, i3, false), 1, -1);
            drd M5 = hrd.M(i3);
            imageView3.setBackground(d02);
            hrd.j(imageView3, d02, null, M5, null);
            imageView3.setPadding(M3, M3, M3, M3);
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: au4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b42 = b4;
                    lu4 lu4Var2 = lu4Var;
                    switch (b42) {
                        case 0:
                            lu4Var2.a.c(true, true);
                            break;
                        case 1:
                            hu8 hu8Var2 = lu4Var2.a;
                            if (hu8Var2.c == 1) {
                                qh3 qh3Var3 = hu8Var2.b;
                                vo8 vo8Var = new vo8(hu8Var2, (byte) 17);
                                if (qh3Var3.b && (launchActivity = (LaunchActivity) qh3Var3.f) != null && !an.J1(launchActivity)) {
                                    vo8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) qh3Var3.d).add(vo8Var);
                                    if (((LaunchActivity) qh3Var3.f) != null && !qh3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) qh3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            lk4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            lu4Var2.r();
                            break;
                    }
                }
            });
            lu4Var.p.addView(imageView3, hyg.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
            ImageView imageView4 = new ImageView(activity2);
            lu4Var.q = imageView4;
            hrd.s(imageView4, i2, null, mode);
            hrd.R(lu4Var.q, fqd.d0(fqd.v0(null, i3, false), 1, -1), null, hrd.M(i3), null);
            final byte b5 = 2;
            lu4Var.q.setOnClickListener(new View.OnClickListener() { // from class: au4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b42 = b5;
                    lu4 lu4Var2 = lu4Var;
                    switch (b42) {
                        case 0:
                            lu4Var2.a.c(true, true);
                            break;
                        case 1:
                            hu8 hu8Var2 = lu4Var2.a;
                            if (hu8Var2.c == 1) {
                                qh3 qh3Var3 = hu8Var2.b;
                                vo8 vo8Var = new vo8(hu8Var2, (byte) 17);
                                if (qh3Var3.b && (launchActivity = (LaunchActivity) qh3Var3.f) != null && !an.J1(launchActivity)) {
                                    vo8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) qh3Var3.d).add(vo8Var);
                                    if (((LaunchActivity) qh3Var3.f) != null && !qh3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) qh3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            lk4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            lu4Var2.r();
                            break;
                    }
                }
            });
            lu4Var.q.setVisibility(eu8Var.G0() ? 0 : 8);
            lu4Var.p.addView(lu4Var.q, hyg.e(38, 38, 17));
            dd ddVar = new dd(lu4Var, activity2);
            lu4Var.r = ddVar;
            ddVar.setVisibility(eu8Var.G0() ? 0 : 8);
            i = -1;
            f = -1.0f;
            lu4Var.p.addView(lu4Var.r, hyg.c(-1.0f, -1));
            lu4Var.l.addView(lu4Var.p, hyg.c(-1.0f, -1));
        }
        View J = eu8Var.J();
        lu4Var.n = J;
        if (J != null) {
            an.F2(J);
            lu4Var.l.addView(lu4Var.n, 0, hyg.c(f, i));
        } else {
            iu8 iu8Var = new iu8(activity2);
            lu4Var.m = iu8Var;
            if (z2 && !z3) {
                iu8Var.setScaleX(1.0166667f);
                lu4Var.m.setScaleY(1.0166667f);
            }
            lu4Var.l.addView(lu4Var.m, 0, hyg.c(-1.0f, -1));
        }
        byte b6 = 3;
        if (bitmap != null && lu4Var.m != null) {
            lu4Var.o.setImageBitmap(bitmap);
            lu4Var.o.setVisibility(0);
            lu4Var.m.setFirstFrameCallback(new bu4(lu4Var, b6));
        }
        lu4Var.a();
        if (z) {
            lu4Var.k.setAlpha(0.0f);
            lu4Var.k.setScaleX(0.1f);
            lu4Var.k.setScaleY(0.1f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(250L);
            animatorSet.setInterpolator(c93.f);
            b = 1;
            animatorSet.playTogether(ObjectAnimator.ofFloat(lu4Var.k, (Property<ku4, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(lu4Var.k, (Property<ku4, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(lu4Var.k, (Property<ku4, Float>) View.SCALE_Y, 1.0f));
            animatorSet.start();
        } else {
            b = 1;
        }
        lu4Var.l();
        iu8 iu8Var2 = lu4Var.m;
        this.c = b;
        qh3Var.d();
        return iu8Var2;
    }
}
