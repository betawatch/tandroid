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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class sj8 {
    public final oj8 a;
    public final fe3 b;
    public byte c = 0;
    public byte d = 0;
    public ro4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public sj8(fe3 fe3Var, oj8 oj8Var) {
        this.b = fe3Var;
        this.a = oj8Var;
    }

    public final void a(qic qicVar) {
        ro4 ro4Var;
        if (this.c != 1 || (ro4Var = this.e) == null) {
            return;
        }
        this.e = null;
        this.c = (byte) 0;
        ro4Var.N = true;
        ro4Var.d();
        pl.f3(new ji4(ro4Var, qicVar, (byte) 7), 100L);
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
        ro4 ro4Var = this.e;
        fe3 fe3Var = this.b;
        oj8 oj8Var = this.a;
        if (ro4Var == null) {
            oj8Var.e0();
            fe3Var.g(this, b);
            return;
        }
        this.e = null;
        boolean z3 = z && b == 1;
        Objects.requireNonNull(oj8Var);
        v58 v58Var = new v58(oj8Var, (byte) 29);
        if (!ro4Var.N) {
            ro4Var.N = true;
            ro4Var.d();
            nva nvaVar = ro4Var.G;
            if (nvaVar != null) {
                nvaVar.d();
                ro4Var.H.d();
            }
            if (z3 && ro4Var.h) {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(k63.f);
                animatorSet.playTogether(ObjectAnimator.ofFloat(ro4Var.j, (Property<qo4, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(ro4Var.j, (Property<qo4, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(ro4Var.j, (Property<qo4, Float>) View.SCALE_Y, 0.1f));
                animatorSet.addListener(new v5(ro4Var, v58Var, (byte) 21));
                animatorSet.start();
            } else {
                ro4Var.f(v58Var);
            }
        }
        fe3Var.g(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        ro4 ro4Var = this.e;
        if (ro4Var == null) {
            return null;
        }
        try {
            ImageView imageView = ro4Var.n;
            if (imageView != null && imageView.getVisibility() == 0 && (ro4Var.n.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) ro4Var.n.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                return bitmap.copy(bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888, false);
            }
            tj8 tj8Var = ro4Var.l;
            if (tj8Var == null || !tj8Var.isAvailable()) {
                return null;
            }
            return ro4Var.l.getBitmap();
        } catch (Throwable th) {
            ve4.g(th, true);
            return null;
        }
    }

    public final void e() {
        ro4 ro4Var = this.e;
        if (ro4Var != null) {
            ro4Var.l();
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

    public final tj8 i(Activity activity, Bitmap bitmap, boolean z) {
        fe3 fe3Var;
        float f;
        int i;
        byte b;
        if (this.c != 0) {
            h7d.g(this.c, "startFloating in state ");
            return null;
        }
        fe3 fe3Var2 = this.b;
        ArrayList arrayList = (ArrayList) fe3Var2.c;
        final byte b2 = 1;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            sj8 sj8Var = (sj8) arrayList.get(size);
            if (sj8Var != this && sj8Var.g() && sj8Var.a.P() == this.a.P()) {
                sj8Var.b();
            }
        }
        final ro4 ro4Var = new ro4(this, activity);
        this.e = ro4Var;
        RectF rectF = new RectF();
        oj8 oj8Var = ro4Var.b;
        boolean z2 = ro4Var.d;
        if (z2) {
            float M = pl.M(126.0f);
            SharedPreferences sharedPreferences = (SharedPreferences) ap3.F(true).b;
            float f2 = sharedPreferences.getFloat("x", -1.0f);
            float f3 = sharedPreferences.getFloat("y", -1.0f);
            float p = f2 != -1.0f ? ro4.p(f2, M) : (pl.q.x - M) - ro4.n();
            float e = (f3 != -1.0f ? ro4.e(f3, M) : ro4.e(ro4.n() + a.getCurrentActionBarHeight(), M)) + pl.m;
            rectF.set(p, e, p + M, M + e);
            ro4Var.D = 1.0f;
            ro4Var.C = 1.0f;
        } else {
            ro4.k(rectF, oj8Var.S(), oj8Var.o0());
            ro4Var.C = ((SharedPreferences) ap3.F(z2).b).getFloat("scale_factor", 1.0f);
            Point point = pl.q;
            ro4Var.D = (Math.min(point.x, point.y) - (ro4.n() * 2.0f)) / ro4Var.i();
        }
        ro4Var.A = (int) rectF.width();
        ro4Var.B = (int) rectF.height();
        ro4Var.E = rectF.left;
        ro4Var.F = rectF.top - pl.m;
        int S = oj8Var.S();
        int o0 = oj8Var.o0();
        float f4 = ((S <= 0 || o0 <= 0) ? 0.5625f : ((float) o0) / ((float) S)) < 1.0f ? 0.6f : 0.45f;
        tkc tkcVar = ro4Var.I;
        tkcVar.q = f4;
        tkcVar.a();
        nva nvaVar = new nva(ro4Var, ro4.W);
        ova ovaVar = new ova();
        ovaVar.a(0.75f);
        ovaVar.b(650.0f);
        nvaVar.m = ovaVar;
        final byte b3 = 0;
        nvaVar.a(new su3() { // from class: io4
            @Override // su3
            public final void a(nva nvaVar2, boolean z3, float f5, float f6) {
                byte b4 = b3;
                ro4 ro4Var2 = ro4Var;
                switch (b4) {
                    case 0:
                        ((SharedPreferences) ap3.F(ro4Var2.d).b).edit().putFloat("x", f5).apply();
                        ro4Var2.a.b.d();
                        break;
                    default:
                        ((SharedPreferences) ap3.F(ro4Var2.d).b).edit().putFloat("y", f5).apply();
                        ro4Var2.a.b.d();
                        break;
                }
            }
        });
        ro4Var.G = nvaVar;
        nva nvaVar2 = new nva(ro4Var, ro4.X);
        ova ovaVar2 = new ova();
        ovaVar2.a(0.75f);
        ovaVar2.b(650.0f);
        nvaVar2.m = ovaVar2;
        nvaVar2.a(new su3() { // from class: io4
            @Override // su3
            public final void a(nva nvaVar22, boolean z3, float f5, float f6) {
                byte b4 = b2;
                ro4 ro4Var2 = ro4Var;
                switch (b4) {
                    case 0:
                        ((SharedPreferences) ap3.F(ro4Var2.d).b).edit().putFloat("x", f5).apply();
                        ro4Var2.a.b.d();
                        break;
                    default:
                        ((SharedPreferences) ap3.F(ro4Var2.d).b).edit().putFloat("y", f5).apply();
                        ro4Var2.a.b.d();
                        break;
                }
            }
        });
        ro4Var.H = nvaVar2;
        Activity activity2 = ro4Var.c;
        int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new m53(ro4Var, b2));
        ro4Var.s = scaleGestureDetector;
        scaleGestureDetector.setQuickScaleEnabled(false);
        ro4Var.s.setStylusScaleEnabled(false);
        ro4Var.t = new do4(activity2, new no4(ro4Var, scaledTouchSlop));
        ro4Var.k = new jo4(ro4Var, activity2, b2);
        qo4 qo4Var = new qo4(ro4Var, activity2);
        ro4Var.j = qo4Var;
        qo4Var.addView(ro4Var.k, sye.c(-1.0f, -1));
        jo4 jo4Var = ro4Var.k;
        if (z2) {
            jo4Var.setOutlineProvider(aoc.a);
        } else {
            float M2 = pl.M(10.0f);
            gj gjVar = aoc.a;
            jo4Var.setOutlineProvider(new ync(0, M2));
            uub.h(wtb.Xg, null, ro4Var.k);
        }
        ro4Var.k.setClipToOutline(true);
        ImageView imageView = new ImageView(activity2);
        ro4Var.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        ro4Var.n.setVisibility(8);
        ro4Var.k.addView(ro4Var.n, sye.c(-1.0f, -1));
        byte b4 = 2;
        if (z2) {
            oo4 oo4Var = new oo4(ro4Var, activity2);
            ro4Var.r = oo4Var;
            ro4Var.k.addView(oo4Var, sye.c(-1.0f, -1));
            fe3Var = fe3Var2;
            f = -1.0f;
            i = -1;
        } else {
            tkcVar.n = new gj4(ro4Var, b2);
            ro4Var.o = new jo4(ro4Var, activity2, b3);
            jo4 jo4Var2 = ro4Var.o;
            Objects.requireNonNull(jo4Var2);
            ro4Var.J = new n4a(new vl4(jo4Var2, b4), true);
            ro4Var.o.setWillNotDraw(false);
            ro4Var.o.setAlpha(0.0f);
            View view = new View(activity2);
            view.setBackgroundColor(1275068416);
            ro4Var.o.addView(view, sye.c(-1.0f, -1));
            int M3 = pl.M(8.0f);
            ImageView imageView2 = new ImageView(activity2);
            imageView2.setImageResource(R.drawable.pip_video_close);
            int i2 = wtb.Yg;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            uub.s(imageView2, i2, null, mode);
            int i3 = wtb.i6;
            fe3Var = fe3Var2;
            fg0 f0 = wtb.f0(wtb.w0(null, i3, false), 1, -1);
            qub M4 = uub.M(i3);
            imageView2.setBackground(f0);
            uub.j(imageView2, f0, null, M4, null);
            imageView2.setPadding(M3, M3, M3, M3);
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: go4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b5 = b3;
                    ro4 ro4Var2 = ro4Var;
                    switch (b5) {
                        case 0:
                            ro4Var2.a.c(true, true);
                            break;
                        case 1:
                            sj8 sj8Var2 = ro4Var2.a;
                            if (sj8Var2.c == 1) {
                                fe3 fe3Var3 = sj8Var2.b;
                                rj8 rj8Var = new rj8(sj8Var2, (byte) 0);
                                if (fe3Var3.b && (launchActivity = (LaunchActivity) fe3Var3.f) != null && !pl.H1(launchActivity)) {
                                    rj8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) fe3Var3.d).add(rj8Var);
                                    if (((LaunchActivity) fe3Var3.f) != null && !fe3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) fe3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            ve4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            ro4Var2.r();
                            break;
                    }
                }
            });
            ro4Var.o.addView(imageView2, sye.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView3 = new ImageView(activity2);
            imageView3.setImageResource(R.drawable.pip_video_expand);
            uub.s(imageView3, i2, null, mode);
            final byte b5 = 1;
            fg0 f02 = wtb.f0(wtb.w0(null, i3, false), 1, -1);
            qub M5 = uub.M(i3);
            imageView3.setBackground(f02);
            uub.j(imageView3, f02, null, M5, null);
            imageView3.setPadding(M3, M3, M3, M3);
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: go4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b52 = b5;
                    ro4 ro4Var2 = ro4Var;
                    switch (b52) {
                        case 0:
                            ro4Var2.a.c(true, true);
                            break;
                        case 1:
                            sj8 sj8Var2 = ro4Var2.a;
                            if (sj8Var2.c == 1) {
                                fe3 fe3Var3 = sj8Var2.b;
                                rj8 rj8Var = new rj8(sj8Var2, (byte) 0);
                                if (fe3Var3.b && (launchActivity = (LaunchActivity) fe3Var3.f) != null && !pl.H1(launchActivity)) {
                                    rj8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) fe3Var3.d).add(rj8Var);
                                    if (((LaunchActivity) fe3Var3.f) != null && !fe3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) fe3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            ve4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            ro4Var2.r();
                            break;
                    }
                }
            });
            ro4Var.o.addView(imageView3, sye.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
            ImageView imageView4 = new ImageView(activity2);
            ro4Var.p = imageView4;
            uub.s(imageView4, i2, null, mode);
            uub.R(ro4Var.p, wtb.f0(wtb.w0(null, i3, false), 1, -1), null, uub.M(i3), null);
            final byte b6 = 2;
            ro4Var.p.setOnClickListener(new View.OnClickListener() { // from class: go4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b52 = b6;
                    ro4 ro4Var2 = ro4Var;
                    switch (b52) {
                        case 0:
                            ro4Var2.a.c(true, true);
                            break;
                        case 1:
                            sj8 sj8Var2 = ro4Var2.a;
                            if (sj8Var2.c == 1) {
                                fe3 fe3Var3 = sj8Var2.b;
                                rj8 rj8Var = new rj8(sj8Var2, (byte) 0);
                                if (fe3Var3.b && (launchActivity = (LaunchActivity) fe3Var3.f) != null && !pl.H1(launchActivity)) {
                                    rj8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) fe3Var3.d).add(rj8Var);
                                    if (((LaunchActivity) fe3Var3.f) != null && !fe3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) fe3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            ve4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            ro4Var2.r();
                            break;
                    }
                }
            });
            ro4Var.p.setVisibility(oj8Var.B0() ? 0 : 8);
            ro4Var.o.addView(ro4Var.p, sye.e(38, 38, 17));
            po4 po4Var = new po4(ro4Var, activity2);
            ro4Var.q = po4Var;
            po4Var.setVisibility(oj8Var.B0() ? 0 : 8);
            f = -1.0f;
            i = -1;
            ro4Var.o.addView(ro4Var.q, sye.c(-1.0f, -1));
            ro4Var.k.addView(ro4Var.o, sye.c(-1.0f, -1));
        }
        View M6 = oj8Var.M();
        ro4Var.m = M6;
        if (M6 != null) {
            pl.D2(M6);
            ro4Var.k.addView(ro4Var.m, 0, sye.c(f, i));
        } else {
            tj8 tj8Var = new tj8(activity2);
            ro4Var.l = tj8Var;
            if (z2) {
                tj8Var.setScaleX(1.0166667f);
                ro4Var.l.setScaleY(1.0166667f);
            }
            ro4Var.k.addView(ro4Var.l, 0, sye.c(-1.0f, -1));
        }
        byte b7 = 3;
        if (bitmap != null && ro4Var.l != null) {
            ro4Var.n.setImageBitmap(bitmap);
            ro4Var.n.setVisibility(0);
            ro4Var.l.setFirstFrameCallback(new ho4(ro4Var, b7));
        }
        ro4Var.a();
        if (z) {
            ro4Var.j.setAlpha(0.0f);
            ro4Var.j.setScaleX(0.1f);
            ro4Var.j.setScaleY(0.1f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(250L);
            animatorSet.setInterpolator(k63.f);
            b = 1;
            animatorSet.playTogether(ObjectAnimator.ofFloat(ro4Var.j, (Property<qo4, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(ro4Var.j, (Property<qo4, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(ro4Var.j, (Property<qo4, Float>) View.SCALE_Y, 1.0f));
            animatorSet.start();
        } else {
            b = 1;
        }
        ro4Var.l();
        tj8 tj8Var2 = ro4Var.l;
        this.c = b;
        fe3Var.d();
        return tj8Var2;
    }
}
