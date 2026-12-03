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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class rj8 {
    public final nj8 a;
    public final ee3 b;
    public byte c = 0;
    public byte d = 0;
    public po4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public rj8(ee3 ee3Var, nj8 nj8Var) {
        this.b = ee3Var;
        this.a = nj8Var;
    }

    public final void a(pic picVar) {
        po4 po4Var;
        if (this.c != 1 || (po4Var = this.e) == null) {
            return;
        }
        this.e = null;
        this.c = (byte) 0;
        po4Var.N = true;
        po4Var.d();
        ol.e3(new ii4(po4Var, picVar, (byte) 7), 100L);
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
        po4 po4Var = this.e;
        ee3 ee3Var = this.b;
        nj8 nj8Var = this.a;
        if (po4Var == null) {
            nj8Var.e0();
            ee3Var.g(this, b);
            return;
        }
        this.e = null;
        boolean z3 = z && b == 1;
        Objects.requireNonNull(nj8Var);
        u58 u58Var = new u58(nj8Var, (byte) 29);
        if (!po4Var.N) {
            po4Var.N = true;
            po4Var.d();
            mva mvaVar = po4Var.G;
            if (mvaVar != null) {
                mvaVar.d();
                po4Var.H.d();
            }
            if (z3 && po4Var.h) {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(j63.f);
                animatorSet.playTogether(ObjectAnimator.ofFloat(po4Var.j, (Property<oo4, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(po4Var.j, (Property<oo4, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(po4Var.j, (Property<oo4, Float>) View.SCALE_Y, 0.1f));
                animatorSet.addListener(new v5(po4Var, u58Var, (byte) 21));
                animatorSet.start();
            } else {
                po4Var.f(u58Var);
            }
        }
        ee3Var.g(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        po4 po4Var = this.e;
        if (po4Var == null) {
            return null;
        }
        try {
            ImageView imageView = po4Var.n;
            if (imageView != null && imageView.getVisibility() == 0 && (po4Var.n.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) po4Var.n.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                return bitmap.copy(bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888, false);
            }
            sj8 sj8Var = po4Var.l;
            if (sj8Var == null || !sj8Var.isAvailable()) {
                return null;
            }
            return po4Var.l.getBitmap();
        } catch (Throwable th) {
            ue4.g(th, true);
            return null;
        }
    }

    public final void e() {
        po4 po4Var = this.e;
        if (po4Var != null) {
            po4Var.l();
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

    public final sj8 i(Activity activity, Bitmap bitmap, boolean z) {
        ee3 ee3Var;
        float f;
        int i;
        byte b;
        if (this.c != 0) {
            g7d.g(this.c, "startFloating in state ");
            return null;
        }
        ee3 ee3Var2 = this.b;
        ArrayList arrayList = (ArrayList) ee3Var2.c;
        final byte b2 = 1;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            rj8 rj8Var = (rj8) arrayList.get(size);
            if (rj8Var != this && rj8Var.g() && rj8Var.a.P() == this.a.P()) {
                rj8Var.b();
            }
        }
        final po4 po4Var = new po4(this, activity);
        this.e = po4Var;
        RectF rectF = new RectF();
        nj8 nj8Var = po4Var.b;
        boolean z2 = po4Var.d;
        if (z2) {
            float M = ol.M(126.0f);
            SharedPreferences sharedPreferences = (SharedPreferences) zo3.F(true).b;
            float f2 = sharedPreferences.getFloat("x", -1.0f);
            float f3 = sharedPreferences.getFloat("y", -1.0f);
            float p = f2 != -1.0f ? po4.p(f2, M) : (ol.q.x - M) - po4.n();
            float e = (f3 != -1.0f ? po4.e(f3, M) : po4.e(po4.n() + a.getCurrentActionBarHeight(), M)) + ol.m;
            rectF.set(p, e, p + M, M + e);
            po4Var.D = 1.0f;
            po4Var.C = 1.0f;
        } else {
            po4.k(rectF, nj8Var.S(), nj8Var.o0());
            po4Var.C = ((SharedPreferences) zo3.F(z2).b).getFloat("scale_factor", 1.0f);
            Point point = ol.q;
            po4Var.D = (Math.min(point.x, point.y) - (po4.n() * 2.0f)) / po4Var.i();
        }
        po4Var.A = (int) rectF.width();
        po4Var.B = (int) rectF.height();
        po4Var.E = rectF.left;
        po4Var.F = rectF.top - ol.m;
        int S = nj8Var.S();
        int o0 = nj8Var.o0();
        float f4 = ((S <= 0 || o0 <= 0) ? 0.5625f : ((float) o0) / ((float) S)) < 1.0f ? 0.6f : 0.45f;
        skc skcVar = po4Var.I;
        skcVar.q = f4;
        skcVar.a();
        mva mvaVar = new mva(po4Var, po4.W);
        nva nvaVar = new nva();
        nvaVar.a(0.75f);
        nvaVar.b(650.0f);
        mvaVar.m = nvaVar;
        final byte b3 = 0;
        mvaVar.a(new ru3() { // from class: go4
            @Override // ru3
            public final void a(mva mvaVar2, boolean z3, float f5, float f6) {
                byte b4 = b3;
                po4 po4Var2 = po4Var;
                switch (b4) {
                    case 0:
                        ((SharedPreferences) zo3.F(po4Var2.d).b).edit().putFloat("x", f5).apply();
                        po4Var2.a.b.d();
                        break;
                    default:
                        ((SharedPreferences) zo3.F(po4Var2.d).b).edit().putFloat("y", f5).apply();
                        po4Var2.a.b.d();
                        break;
                }
            }
        });
        po4Var.G = mvaVar;
        mva mvaVar2 = new mva(po4Var, po4.X);
        nva nvaVar2 = new nva();
        nvaVar2.a(0.75f);
        nvaVar2.b(650.0f);
        mvaVar2.m = nvaVar2;
        mvaVar2.a(new ru3() { // from class: go4
            @Override // ru3
            public final void a(mva mvaVar22, boolean z3, float f5, float f6) {
                byte b4 = b2;
                po4 po4Var2 = po4Var;
                switch (b4) {
                    case 0:
                        ((SharedPreferences) zo3.F(po4Var2.d).b).edit().putFloat("x", f5).apply();
                        po4Var2.a.b.d();
                        break;
                    default:
                        ((SharedPreferences) zo3.F(po4Var2.d).b).edit().putFloat("y", f5).apply();
                        po4Var2.a.b.d();
                        break;
                }
            }
        });
        po4Var.H = mvaVar2;
        Activity activity2 = po4Var.c;
        int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new l53(po4Var, b2));
        po4Var.s = scaleGestureDetector;
        scaleGestureDetector.setQuickScaleEnabled(false);
        po4Var.s.setStylusScaleEnabled(false);
        po4Var.t = new bo4(activity2, new lo4(po4Var, scaledTouchSlop));
        po4Var.k = new ho4(po4Var, activity2, b2);
        oo4 oo4Var = new oo4(po4Var, activity2);
        po4Var.j = oo4Var;
        oo4Var.addView(po4Var.k, sye.c(-1.0f, -1));
        ho4 ho4Var = po4Var.k;
        if (z2) {
            ho4Var.setOutlineProvider(znc.a);
        } else {
            float M2 = ol.M(10.0f);
            fj fjVar = znc.a;
            ho4Var.setOutlineProvider(new xnc(0, M2));
            uub.h(wtb.Xg, null, po4Var.k);
        }
        po4Var.k.setClipToOutline(true);
        ImageView imageView = new ImageView(activity2);
        po4Var.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        po4Var.n.setVisibility(8);
        po4Var.k.addView(po4Var.n, sye.c(-1.0f, -1));
        byte b4 = 2;
        if (z2) {
            mo4 mo4Var = new mo4(po4Var, activity2);
            po4Var.r = mo4Var;
            po4Var.k.addView(mo4Var, sye.c(-1.0f, -1));
            ee3Var = ee3Var2;
            f = -1.0f;
            i = -1;
        } else {
            skcVar.n = new fj4(po4Var, b2);
            po4Var.o = new ho4(po4Var, activity2, b3);
            ho4 ho4Var2 = po4Var.o;
            Objects.requireNonNull(ho4Var2);
            po4Var.J = new m4a(new ul4(ho4Var2, b4), true);
            po4Var.o.setWillNotDraw(false);
            po4Var.o.setAlpha(0.0f);
            View view = new View(activity2);
            view.setBackgroundColor(1275068416);
            po4Var.o.addView(view, sye.c(-1.0f, -1));
            int M3 = ol.M(8.0f);
            ImageView imageView2 = new ImageView(activity2);
            imageView2.setImageResource(R.drawable.pip_video_close);
            int i2 = wtb.Yg;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            uub.s(imageView2, i2, null, mode);
            int i3 = wtb.i6;
            ee3Var = ee3Var2;
            eg0 f0 = wtb.f0(wtb.w0(null, i3, false), 1, -1);
            qub M4 = uub.M(i3);
            imageView2.setBackground(f0);
            uub.j(imageView2, f0, null, M4, null);
            imageView2.setPadding(M3, M3, M3, M3);
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: eo4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b5 = b3;
                    po4 po4Var2 = po4Var;
                    switch (b5) {
                        case 0:
                            po4Var2.a.c(true, true);
                            break;
                        case 1:
                            rj8 rj8Var2 = po4Var2.a;
                            if (rj8Var2.c == 1) {
                                ee3 ee3Var3 = rj8Var2.b;
                                qj8 qj8Var = new qj8(rj8Var2, (byte) 0);
                                if (ee3Var3.b && (launchActivity = (LaunchActivity) ee3Var3.f) != null && !ol.G1(launchActivity)) {
                                    qj8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) ee3Var3.d).add(qj8Var);
                                    if (((LaunchActivity) ee3Var3.f) != null && !ee3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ee3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            ue4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            po4Var2.r();
                            break;
                    }
                }
            });
            po4Var.o.addView(imageView2, sye.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView3 = new ImageView(activity2);
            imageView3.setImageResource(R.drawable.pip_video_expand);
            uub.s(imageView3, i2, null, mode);
            final byte b5 = 1;
            eg0 f02 = wtb.f0(wtb.w0(null, i3, false), 1, -1);
            qub M5 = uub.M(i3);
            imageView3.setBackground(f02);
            uub.j(imageView3, f02, null, M5, null);
            imageView3.setPadding(M3, M3, M3, M3);
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: eo4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b52 = b5;
                    po4 po4Var2 = po4Var;
                    switch (b52) {
                        case 0:
                            po4Var2.a.c(true, true);
                            break;
                        case 1:
                            rj8 rj8Var2 = po4Var2.a;
                            if (rj8Var2.c == 1) {
                                ee3 ee3Var3 = rj8Var2.b;
                                qj8 qj8Var = new qj8(rj8Var2, (byte) 0);
                                if (ee3Var3.b && (launchActivity = (LaunchActivity) ee3Var3.f) != null && !ol.G1(launchActivity)) {
                                    qj8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) ee3Var3.d).add(qj8Var);
                                    if (((LaunchActivity) ee3Var3.f) != null && !ee3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ee3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            ue4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            po4Var2.r();
                            break;
                    }
                }
            });
            po4Var.o.addView(imageView3, sye.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
            ImageView imageView4 = new ImageView(activity2);
            po4Var.p = imageView4;
            uub.s(imageView4, i2, null, mode);
            uub.R(po4Var.p, wtb.f0(wtb.w0(null, i3, false), 1, -1), null, uub.M(i3), null);
            final byte b6 = 2;
            po4Var.p.setOnClickListener(new View.OnClickListener() { // from class: eo4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b52 = b6;
                    po4 po4Var2 = po4Var;
                    switch (b52) {
                        case 0:
                            po4Var2.a.c(true, true);
                            break;
                        case 1:
                            rj8 rj8Var2 = po4Var2.a;
                            if (rj8Var2.c == 1) {
                                ee3 ee3Var3 = rj8Var2.b;
                                qj8 qj8Var = new qj8(rj8Var2, (byte) 0);
                                if (ee3Var3.b && (launchActivity = (LaunchActivity) ee3Var3.f) != null && !ol.G1(launchActivity)) {
                                    qj8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) ee3Var3.d).add(qj8Var);
                                    if (((LaunchActivity) ee3Var3.f) != null && !ee3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ee3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            ue4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            po4Var2.r();
                            break;
                    }
                }
            });
            po4Var.p.setVisibility(nj8Var.B0() ? 0 : 8);
            po4Var.o.addView(po4Var.p, sye.e(38, 38, 17));
            no4 no4Var = new no4(po4Var, activity2);
            po4Var.q = no4Var;
            no4Var.setVisibility(nj8Var.B0() ? 0 : 8);
            f = -1.0f;
            i = -1;
            po4Var.o.addView(po4Var.q, sye.c(-1.0f, -1));
            po4Var.k.addView(po4Var.o, sye.c(-1.0f, -1));
        }
        View M6 = nj8Var.M();
        po4Var.m = M6;
        if (M6 != null) {
            ol.C2(M6);
            po4Var.k.addView(po4Var.m, 0, sye.c(f, i));
        } else {
            sj8 sj8Var = new sj8(activity2);
            po4Var.l = sj8Var;
            if (z2) {
                sj8Var.setScaleX(1.0166667f);
                po4Var.l.setScaleY(1.0166667f);
            }
            po4Var.k.addView(po4Var.l, 0, sye.c(-1.0f, -1));
        }
        byte b7 = 3;
        if (bitmap != null && po4Var.l != null) {
            po4Var.n.setImageBitmap(bitmap);
            po4Var.n.setVisibility(0);
            po4Var.l.setFirstFrameCallback(new fo4(po4Var, b7));
        }
        po4Var.a();
        if (z) {
            po4Var.j.setAlpha(0.0f);
            po4Var.j.setScaleX(0.1f);
            po4Var.j.setScaleY(0.1f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(250L);
            animatorSet.setInterpolator(j63.f);
            b = 1;
            animatorSet.playTogether(ObjectAnimator.ofFloat(po4Var.j, (Property<oo4, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(po4Var.j, (Property<oo4, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(po4Var.j, (Property<oo4, Float>) View.SCALE_Y, 1.0f));
            animatorSet.start();
        } else {
            b = 1;
        }
        po4Var.l();
        sj8 sj8Var2 = po4Var.l;
        this.c = b;
        ee3Var.d();
        return sj8Var2;
    }
}
