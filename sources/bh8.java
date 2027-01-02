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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class bh8 {
    public final yg8 a;
    public final cc3 b;
    public byte c = 0;
    public byte d = 0;
    public jm4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public bh8(cc3 cc3Var, yg8 yg8Var) {
        this.b = cc3Var;
        this.a = yg8Var;
    }

    public final void a(xjf xjfVar) {
        jm4 jm4Var;
        if (this.c != 1 || (jm4Var = this.e) == null) {
            return;
        }
        this.e = null;
        this.c = (byte) 0;
        jm4Var.O = true;
        jm4Var.d();
        pm.i3(new of4(jm4Var, xjfVar, (byte) 16), 100L);
        this.b.c();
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
        jm4 jm4Var = this.e;
        cc3 cc3Var = this.b;
        yg8 yg8Var = this.a;
        if (jm4Var == null) {
            yg8Var.X();
            cc3Var.h(this, b);
            return;
        }
        this.e = null;
        boolean z3 = z && b == 1;
        Objects.requireNonNull(yg8Var);
        rb8 rb8Var = new rb8(yg8Var, (byte) 16);
        if (!jm4Var.O) {
            jm4Var.O = true;
            jm4Var.d();
            eoa eoaVar = jm4Var.H;
            if (eoaVar != null) {
                eoaVar.d();
                jm4Var.I.d();
            }
            if (z3 && jm4Var.i) {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(q33.f);
                animatorSet.playTogether(ObjectAnimator.ofFloat(jm4Var.k, (Property<im4, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(jm4Var.k, (Property<im4, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(jm4Var.k, (Property<im4, Float>) View.SCALE_Y, 0.1f));
                animatorSet.addListener(new w5((Object) jm4Var, (Object) rb8Var, (byte) 23));
                animatorSet.start();
            } else {
                jm4Var.f(rb8Var);
            }
        }
        cc3Var.h(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        jm4 jm4Var = this.e;
        if (jm4Var == null) {
            return null;
        }
        try {
            ImageView imageView = jm4Var.o;
            if (imageView != null && imageView.getVisibility() == 0 && (jm4Var.o.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) jm4Var.o.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                return bitmap.copy(bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888, false);
            }
            ch8 ch8Var = jm4Var.m;
            if (ch8Var == null || !ch8Var.isAvailable()) {
                return null;
            }
            return jm4Var.m.getBitmap();
        } catch (Throwable th) {
            xc4.g(th, true);
            return null;
        }
    }

    public final void e() {
        jm4 jm4Var = this.e;
        if (jm4Var != null) {
            jm4Var.l();
        }
        this.b.c();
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
            this.b.h(this, 0);
        }
    }

    public final ch8 i(Activity activity, Bitmap bitmap, boolean z) {
        cc3 cc3Var;
        yg8 yg8Var;
        int i;
        float f;
        byte b;
        if (this.c != 0) {
            tag.g(this.c, "startFloating in state ");
            return null;
        }
        cc3 cc3Var2 = this.b;
        ArrayList arrayList = (ArrayList) cc3Var2.c;
        final byte b2 = 1;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            bh8 bh8Var = (bh8) arrayList.get(size);
            if (bh8Var != this && bh8Var.g() && bh8Var.a.M() == this.a.M()) {
                bh8Var.b();
            }
        }
        final jm4 jm4Var = new jm4(this, activity);
        this.e = jm4Var;
        RectF rectF = new RectF();
        yg8 yg8Var2 = jm4Var.b;
        boolean z2 = jm4Var.d;
        if (z2) {
            float M = pm.M(126.0f);
            SharedPreferences sharedPreferences = gm4.c(true).a;
            float f2 = sharedPreferences.getFloat("x", -1.0f);
            float f3 = sharedPreferences.getFloat("y", -1.0f);
            float p = f2 != -1.0f ? jm4.p(f2, M) : (pm.q.x - M) - jm4.n();
            float e = (f3 != -1.0f ? jm4.e(f3, M) : jm4.e(jm4.n() + a.getCurrentActionBarHeight(), M)) + pm.m;
            rectF.set(p, e, p + M, M + e);
            jm4Var.E = 1.0f;
            jm4Var.D = 1.0f;
        } else {
            jm4.k(rectF, yg8Var2.Q(), yg8Var2.f0());
            jm4Var.D = gm4.c(z2).a.getFloat("scale_factor", 1.0f);
            Point point = pm.q;
            jm4Var.E = (Math.min(point.x, point.y) - (jm4.n() * 2.0f)) / jm4Var.i();
        }
        jm4Var.B = (int) rectF.width();
        jm4Var.C = (int) rectF.height();
        jm4Var.F = rectF.left;
        jm4Var.G = rectF.top - pm.m;
        int Q = yg8Var2.Q();
        int f0 = yg8Var2.f0();
        float f4 = ((Q <= 0 || f0 <= 0) ? 0.5625f : ((float) f0) / ((float) Q)) < 1.0f ? 0.6f : 0.45f;
        imf imfVar = jm4Var.J;
        imfVar.q = f4;
        imfVar.a();
        eoa eoaVar = new eoa(jm4Var, jm4.X);
        foa foaVar = new foa();
        foaVar.a(0.75f);
        foaVar.b(650.0f);
        eoaVar.m = foaVar;
        final byte b3 = 0;
        eoaVar.a(new ft3() { // from class: am4
            @Override // ft3
            public final void a(eoa eoaVar2, boolean z3, float f5, float f6) {
                byte b4 = b3;
                jm4 jm4Var2 = jm4Var;
                switch (b4) {
                    case 0:
                        gm4.c(jm4Var2.d).a.edit().putFloat("x", f5).apply();
                        jm4Var2.a.b.c();
                        break;
                    default:
                        gm4.c(jm4Var2.d).a.edit().putFloat("y", f5).apply();
                        jm4Var2.a.b.c();
                        break;
                }
            }
        });
        jm4Var.H = eoaVar;
        eoa eoaVar2 = new eoa(jm4Var, jm4.Y);
        foa foaVar2 = new foa();
        foaVar2.a(0.75f);
        foaVar2.b(650.0f);
        eoaVar2.m = foaVar2;
        eoaVar2.a(new ft3() { // from class: am4
            @Override // ft3
            public final void a(eoa eoaVar22, boolean z3, float f5, float f6) {
                byte b4 = b2;
                jm4 jm4Var2 = jm4Var;
                switch (b4) {
                    case 0:
                        gm4.c(jm4Var2.d).a.edit().putFloat("x", f5).apply();
                        jm4Var2.a.b.c();
                        break;
                    default:
                        gm4.c(jm4Var2.d).a.edit().putFloat("y", f5).apply();
                        jm4Var2.a.b.c();
                        break;
                }
            }
        });
        jm4Var.I = eoaVar2;
        Activity activity2 = jm4Var.c;
        int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new s23(jm4Var, b2));
        jm4Var.t = scaleGestureDetector;
        scaleGestureDetector.setQuickScaleEnabled(false);
        jm4Var.t.setStylusScaleEnabled(false);
        jm4Var.u = new o53(activity2, new fm4(jm4Var, scaledTouchSlop));
        jm4Var.l = new bm4(jm4Var, activity2, b2);
        im4 im4Var = new im4(jm4Var, activity2);
        jm4Var.k = im4Var;
        im4Var.addView(jm4Var.l, f2i.c(-1.0f, -1));
        bm4 bm4Var = jm4Var.l;
        if (z2) {
            bm4Var.setOutlineProvider(xqf.a);
        } else {
            float M2 = pm.M(10.0f);
            jk jkVar = xqf.a;
            bm4Var.setOutlineProvider(new vqf(0, M2));
            fwe.h(eve.Pg, null, jm4Var.l);
        }
        bm4 bm4Var2 = jm4Var.l;
        boolean z3 = jm4Var.e;
        bm4Var2.setClipToOutline(!z3);
        ImageView imageView = new ImageView(activity2);
        jm4Var.o = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        jm4Var.o.setVisibility(8);
        jm4Var.l.addView(jm4Var.o, f2i.c(-1.0f, -1));
        if (z2) {
            hm4 hm4Var = new hm4(jm4Var, activity2);
            jm4Var.s = hm4Var;
            jm4Var.l.addView(hm4Var, f2i.c(-1.0f, -1));
            cc3Var = cc3Var2;
            f = -1.0f;
            yg8Var = yg8Var2;
            i = -1;
        } else {
            imfVar.n = new se3((Object) jm4Var, (byte) 7);
            jm4Var.p = new bm4(jm4Var, activity2, b3);
            bm4 bm4Var3 = jm4Var.p;
            Objects.requireNonNull(bm4Var3);
            jm4Var.K = new ty9(new sh4(bm4Var3, (byte) 5), true);
            jm4Var.p.setWillNotDraw(false);
            jm4Var.p.setAlpha(0.0f);
            View view = new View(activity2);
            view.setBackgroundColor(1275068416);
            jm4Var.p.addView(view, f2i.c(-1.0f, -1));
            int M3 = pm.M(8.0f);
            ImageView imageView2 = new ImageView(activity2);
            imageView2.setImageResource(R.drawable.pip_video_close);
            int i2 = eve.Qg;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            fwe.s(imageView2, i2, null, mode);
            cc3Var = cc3Var2;
            int i3 = eve.c6;
            yg8Var = yg8Var2;
            km9 d0 = eve.d0(eve.v0(null, i3, false), 1, -1);
            bwe M4 = fwe.M(i3);
            imageView2.setBackground(d0);
            fwe.j(imageView2, d0, null, M4, null);
            imageView2.setPadding(M3, M3, M3, M3);
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: yl4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b4 = b3;
                    jm4 jm4Var2 = jm4Var;
                    switch (b4) {
                        case 0:
                            jm4Var2.a.c(true, true);
                            break;
                        case 1:
                            bh8 bh8Var2 = jm4Var2.a;
                            if (bh8Var2.c == 1) {
                                cc3 cc3Var3 = bh8Var2.b;
                                rb8 rb8Var = new rb8(bh8Var2, (byte) 17);
                                if (cc3Var3.b && (launchActivity = (LaunchActivity) cc3Var3.f) != null && !pm.J1(launchActivity)) {
                                    rb8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) cc3Var3.d).add(rb8Var);
                                    if (((LaunchActivity) cc3Var3.f) != null && !cc3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) cc3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            xc4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            jm4Var2.r();
                            break;
                    }
                }
            });
            jm4Var.p.addView(imageView2, f2i.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView3 = new ImageView(activity2);
            imageView3.setImageResource(R.drawable.pip_video_expand);
            fwe.s(imageView3, i2, null, mode);
            final byte b4 = 1;
            km9 d02 = eve.d0(eve.v0(null, i3, false), 1, -1);
            bwe M5 = fwe.M(i3);
            imageView3.setBackground(d02);
            fwe.j(imageView3, d02, null, M5, null);
            imageView3.setPadding(M3, M3, M3, M3);
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: yl4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b42 = b4;
                    jm4 jm4Var2 = jm4Var;
                    switch (b42) {
                        case 0:
                            jm4Var2.a.c(true, true);
                            break;
                        case 1:
                            bh8 bh8Var2 = jm4Var2.a;
                            if (bh8Var2.c == 1) {
                                cc3 cc3Var3 = bh8Var2.b;
                                rb8 rb8Var = new rb8(bh8Var2, (byte) 17);
                                if (cc3Var3.b && (launchActivity = (LaunchActivity) cc3Var3.f) != null && !pm.J1(launchActivity)) {
                                    rb8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) cc3Var3.d).add(rb8Var);
                                    if (((LaunchActivity) cc3Var3.f) != null && !cc3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) cc3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            xc4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            jm4Var2.r();
                            break;
                    }
                }
            });
            jm4Var.p.addView(imageView3, f2i.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
            ImageView imageView4 = new ImageView(activity2);
            jm4Var.q = imageView4;
            fwe.s(imageView4, i2, null, mode);
            fwe.R(jm4Var.q, eve.d0(eve.v0(null, i3, false), 1, -1), null, fwe.M(i3), null);
            final byte b5 = 2;
            jm4Var.q.setOnClickListener(new View.OnClickListener() { // from class: yl4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b42 = b5;
                    jm4 jm4Var2 = jm4Var;
                    switch (b42) {
                        case 0:
                            jm4Var2.a.c(true, true);
                            break;
                        case 1:
                            bh8 bh8Var2 = jm4Var2.a;
                            if (bh8Var2.c == 1) {
                                cc3 cc3Var3 = bh8Var2.b;
                                rb8 rb8Var = new rb8(bh8Var2, (byte) 17);
                                if (cc3Var3.b && (launchActivity = (LaunchActivity) cc3Var3.f) != null && !pm.J1(launchActivity)) {
                                    rb8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) cc3Var3.d).add(rb8Var);
                                    if (((LaunchActivity) cc3Var3.f) != null && !cc3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) cc3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            xc4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            jm4Var2.r();
                            break;
                    }
                }
            });
            jm4Var.q.setVisibility(yg8Var.s0() ? 0 : 8);
            jm4Var.p.addView(jm4Var.q, f2i.e(38, 38, 17));
            bd bdVar = new bd(jm4Var, activity2);
            jm4Var.r = bdVar;
            bdVar.setVisibility(yg8Var.s0() ? 0 : 8);
            i = -1;
            f = -1.0f;
            jm4Var.p.addView(jm4Var.r, f2i.c(-1.0f, -1));
            jm4Var.l.addView(jm4Var.p, f2i.c(-1.0f, -1));
        }
        View H = yg8Var.H();
        jm4Var.n = H;
        if (H != null) {
            pm.F2(H);
            jm4Var.l.addView(jm4Var.n, 0, f2i.c(f, i));
        } else {
            ch8 ch8Var = new ch8(activity2);
            jm4Var.m = ch8Var;
            if (z2 && !z3) {
                ch8Var.setScaleX(1.0166667f);
                jm4Var.m.setScaleY(1.0166667f);
            }
            jm4Var.l.addView(jm4Var.m, 0, f2i.c(-1.0f, -1));
        }
        byte b6 = 3;
        if (bitmap != null && jm4Var.m != null) {
            jm4Var.o.setImageBitmap(bitmap);
            jm4Var.o.setVisibility(0);
            jm4Var.m.setFirstFrameCallback(new zl4(jm4Var, b6));
        }
        jm4Var.a();
        if (z) {
            jm4Var.k.setAlpha(0.0f);
            jm4Var.k.setScaleX(0.1f);
            jm4Var.k.setScaleY(0.1f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(250L);
            animatorSet.setInterpolator(q33.f);
            b = 1;
            animatorSet.playTogether(ObjectAnimator.ofFloat(jm4Var.k, (Property<im4, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(jm4Var.k, (Property<im4, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(jm4Var.k, (Property<im4, Float>) View.SCALE_Y, 1.0f));
            animatorSet.start();
        } else {
            b = 1;
        }
        jm4Var.l();
        ch8 ch8Var2 = jm4Var.m;
        this.c = b;
        cc3Var.c();
        return ch8Var2;
    }
}
