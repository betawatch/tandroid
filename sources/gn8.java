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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class gn8 {
    public final dn8 a;
    public final bf3 b;
    public byte c = 0;
    public byte d = 0;
    public tp4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public gn8(bf3 bf3Var, dn8 dn8Var) {
        this.b = bf3Var;
        this.a = dn8Var;
    }

    public final void a(xmc xmcVar) {
        tp4 tp4Var;
        if (this.c != 1 || (tp4Var = this.e) == null) {
            return;
        }
        this.e = null;
        this.c = (byte) 0;
        tp4Var.N = true;
        tp4Var.d();
        bm.g3(new ri4(tp4Var, xmcVar, (byte) 8), 100L);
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
        tp4 tp4Var = this.e;
        bf3 bf3Var = this.b;
        dn8 dn8Var = this.a;
        if (tp4Var == null) {
            dn8Var.v1();
            bf3Var.j(this, b);
            return;
        }
        this.e = null;
        boolean z3 = z && b == 1;
        Objects.requireNonNull(dn8Var);
        gl8 gl8Var = new gl8(dn8Var, (byte) 8);
        if (!tp4Var.N) {
            tp4Var.N = true;
            tp4Var.d();
            mza mzaVar = tp4Var.G;
            if (mzaVar != null) {
                mzaVar.d();
                tp4Var.H.d();
            }
            if (z3 && tp4Var.h) {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(f73.f);
                animatorSet.playTogether(ObjectAnimator.ofFloat(tp4Var.j, (Property<sp4, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(tp4Var.j, (Property<sp4, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(tp4Var.j, (Property<sp4, Float>) View.SCALE_Y, 0.1f));
                animatorSet.addListener(new v5((Object) tp4Var, (Object) gl8Var, (byte) 23));
                animatorSet.start();
            } else {
                tp4Var.f(gl8Var);
            }
        }
        bf3Var.j(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        tp4 tp4Var = this.e;
        if (tp4Var == null) {
            return null;
        }
        try {
            ImageView imageView = tp4Var.n;
            if (imageView != null && imageView.getVisibility() == 0 && (tp4Var.n.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) tp4Var.n.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                return bitmap.copy(bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888, false);
            }
            hn8 hn8Var = tp4Var.l;
            if (hn8Var == null || !hn8Var.isAvailable()) {
                return null;
            }
            return tp4Var.l.getBitmap();
        } catch (Throwable th) {
            bg4.g(th, true);
            return null;
        }
    }

    public final void e() {
        tp4 tp4Var = this.e;
        if (tp4Var != null) {
            tp4Var.l();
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
            this.b.j(this, 0);
        }
    }

    public final hn8 i(Activity activity, Bitmap bitmap, boolean z) {
        bf3 bf3Var;
        float f;
        int i;
        byte b;
        if (this.c != 0) {
            xad.d(this.c, "startFloating in state ");
            return null;
        }
        bf3 bf3Var2 = this.b;
        ArrayList arrayList = (ArrayList) bf3Var2.c;
        final byte b2 = 1;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            gn8 gn8Var = (gn8) arrayList.get(size);
            if (gn8Var != this && gn8Var.g() && gn8Var.a.L0() == this.a.L0()) {
                gn8Var.b();
            }
        }
        final tp4 tp4Var = new tp4(this, activity);
        this.e = tp4Var;
        RectF rectF = new RectF();
        dn8 dn8Var = tp4Var.b;
        boolean z2 = tp4Var.d;
        if (z2) {
            float M = bm.M(126.0f);
            SharedPreferences sharedPreferences = (SharedPreferences) pd3.z(true).b;
            float f2 = sharedPreferences.getFloat("x", -1.0f);
            float f3 = sharedPreferences.getFloat("y", -1.0f);
            float p = f2 != -1.0f ? tp4.p(f2, M) : (bm.q.x - M) - tp4.n();
            float e = (f3 != -1.0f ? tp4.e(f3, M) : tp4.e(tp4.n() + a.getCurrentActionBarHeight(), M)) + bm.m;
            rectF.set(p, e, p + M, M + e);
            tp4Var.D = 1.0f;
            tp4Var.C = 1.0f;
        } else {
            tp4.k(rectF, dn8Var.U0(), dn8Var.R1());
            tp4Var.C = ((SharedPreferences) pd3.z(z2).b).getFloat("scale_factor", 1.0f);
            Point point = bm.q;
            tp4Var.D = (Math.min(point.x, point.y) - (tp4.n() * 2.0f)) / tp4Var.i();
        }
        tp4Var.A = (int) rectF.width();
        tp4Var.B = (int) rectF.height();
        tp4Var.E = rectF.left;
        tp4Var.F = rectF.top - bm.m;
        int U0 = dn8Var.U0();
        int R1 = dn8Var.R1();
        float f4 = ((U0 <= 0 || R1 <= 0) ? 0.5625f : ((float) R1) / ((float) U0)) < 1.0f ? 0.6f : 0.45f;
        apc apcVar = tp4Var.I;
        apcVar.q = f4;
        apcVar.a();
        mza mzaVar = new mza(tp4Var, tp4.W);
        nza nzaVar = new nza();
        nzaVar.a(0.75f);
        nzaVar.b(650.0f);
        mzaVar.m = nzaVar;
        final byte b3 = 0;
        mzaVar.a(new pv3() { // from class: lp4
            @Override // pv3
            public final void a(mza mzaVar2, boolean z3, float f5, float f6) {
                byte b4 = b3;
                tp4 tp4Var2 = tp4Var;
                switch (b4) {
                    case 0:
                        ((SharedPreferences) pd3.z(tp4Var2.d).b).edit().putFloat("x", f5).apply();
                        tp4Var2.a.b.d();
                        break;
                    default:
                        ((SharedPreferences) pd3.z(tp4Var2.d).b).edit().putFloat("y", f5).apply();
                        tp4Var2.a.b.d();
                        break;
                }
            }
        });
        tp4Var.G = mzaVar;
        mza mzaVar2 = new mza(tp4Var, tp4.X);
        nza nzaVar2 = new nza();
        nzaVar2.a(0.75f);
        nzaVar2.b(650.0f);
        mzaVar2.m = nzaVar2;
        mzaVar2.a(new pv3() { // from class: lp4
            @Override // pv3
            public final void a(mza mzaVar22, boolean z3, float f5, float f6) {
                byte b4 = b2;
                tp4 tp4Var2 = tp4Var;
                switch (b4) {
                    case 0:
                        ((SharedPreferences) pd3.z(tp4Var2.d).b).edit().putFloat("x", f5).apply();
                        tp4Var2.a.b.d();
                        break;
                    default:
                        ((SharedPreferences) pd3.z(tp4Var2.d).b).edit().putFloat("y", f5).apply();
                        tp4Var2.a.b.d();
                        break;
                }
            }
        });
        tp4Var.H = mzaVar2;
        Activity activity2 = tp4Var.c;
        int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new h63(tp4Var, b2));
        tp4Var.s = scaleGestureDetector;
        scaleGestureDetector.setQuickScaleEnabled(false);
        tp4Var.s.setStylusScaleEnabled(false);
        tp4Var.t = new xl4(activity2, new qp4(tp4Var, scaledTouchSlop));
        tp4Var.k = new mp4(tp4Var, activity2, b2);
        sp4 sp4Var = new sp4(tp4Var, activity2);
        tp4Var.j = sp4Var;
        sp4Var.addView(tp4Var.k, h3f.c(-1.0f, -1));
        mp4 mp4Var = tp4Var.k;
        if (z2) {
            mp4Var.setOutlineProvider(hsc.a);
        } else {
            float M2 = bm.M(10.0f);
            sj sjVar = hsc.a;
            mp4Var.setOutlineProvider(new fsc(0, M2));
            ezb.h(cyb.Pg, null, tp4Var.k);
        }
        tp4Var.k.setClipToOutline(true);
        ImageView imageView = new ImageView(activity2);
        tp4Var.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        tp4Var.n.setVisibility(8);
        tp4Var.k.addView(tp4Var.n, h3f.c(-1.0f, -1));
        byte b4 = 3;
        if (z2) {
            rp4 rp4Var = new rp4(tp4Var, activity2);
            tp4Var.r = rp4Var;
            tp4Var.k.addView(rp4Var, h3f.c(-1.0f, -1));
            bf3Var = bf3Var2;
            f = -1.0f;
            i = -1;
        } else {
            apcVar.n = new v64(tp4Var);
            tp4Var.o = new mp4(tp4Var, activity2, b3);
            mp4 mp4Var2 = tp4Var.o;
            Objects.requireNonNull(mp4Var2);
            tp4Var.J = new a8a(new kl4(mp4Var2, b4), true);
            tp4Var.o.setWillNotDraw(false);
            tp4Var.o.setAlpha(0.0f);
            View view = new View(activity2);
            view.setBackgroundColor(1275068416);
            tp4Var.o.addView(view, h3f.c(-1.0f, -1));
            int M3 = bm.M(8.0f);
            ImageView imageView2 = new ImageView(activity2);
            imageView2.setImageResource(R.drawable.pip_video_close);
            int i2 = cyb.Qg;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            ezb.s(imageView2, i2, null, mode);
            int i3 = cyb.c6;
            bf3Var = bf3Var2;
            wv9 c0 = cyb.c0(cyb.v0(null, i3, false), 1, -1);
            azb M4 = ezb.M(i3);
            imageView2.setBackground(c0);
            ezb.j(imageView2, c0, null, M4, null);
            imageView2.setPadding(M3, M3, M3, M3);
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: jp4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b5 = b3;
                    tp4 tp4Var2 = tp4Var;
                    switch (b5) {
                        case 0:
                            tp4Var2.a.c(true, true);
                            break;
                        case 1:
                            gn8 gn8Var2 = tp4Var2.a;
                            if (gn8Var2.c == 1) {
                                bf3 bf3Var3 = gn8Var2.b;
                                gl8 gl8Var = new gl8(gn8Var2, (byte) 9);
                                if (bf3Var3.b && (launchActivity = (LaunchActivity) bf3Var3.f) != null && !bm.I1(launchActivity)) {
                                    gl8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) bf3Var3.d).add(gl8Var);
                                    if (((LaunchActivity) bf3Var3.f) != null && !bf3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) bf3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            bg4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            tp4Var2.r();
                            break;
                    }
                }
            });
            tp4Var.o.addView(imageView2, h3f.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView3 = new ImageView(activity2);
            imageView3.setImageResource(R.drawable.pip_video_expand);
            ezb.s(imageView3, i2, null, mode);
            final byte b5 = 1;
            wv9 c02 = cyb.c0(cyb.v0(null, i3, false), 1, -1);
            azb M5 = ezb.M(i3);
            imageView3.setBackground(c02);
            ezb.j(imageView3, c02, null, M5, null);
            imageView3.setPadding(M3, M3, M3, M3);
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: jp4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b52 = b5;
                    tp4 tp4Var2 = tp4Var;
                    switch (b52) {
                        case 0:
                            tp4Var2.a.c(true, true);
                            break;
                        case 1:
                            gn8 gn8Var2 = tp4Var2.a;
                            if (gn8Var2.c == 1) {
                                bf3 bf3Var3 = gn8Var2.b;
                                gl8 gl8Var = new gl8(gn8Var2, (byte) 9);
                                if (bf3Var3.b && (launchActivity = (LaunchActivity) bf3Var3.f) != null && !bm.I1(launchActivity)) {
                                    gl8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) bf3Var3.d).add(gl8Var);
                                    if (((LaunchActivity) bf3Var3.f) != null && !bf3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) bf3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            bg4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            tp4Var2.r();
                            break;
                    }
                }
            });
            tp4Var.o.addView(imageView3, h3f.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
            ImageView imageView4 = new ImageView(activity2);
            tp4Var.p = imageView4;
            ezb.s(imageView4, i2, null, mode);
            ezb.R(tp4Var.p, cyb.c0(cyb.v0(null, i3, false), 1, -1), null, ezb.M(i3), null);
            final byte b6 = 2;
            tp4Var.p.setOnClickListener(new View.OnClickListener() { // from class: jp4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b52 = b6;
                    tp4 tp4Var2 = tp4Var;
                    switch (b52) {
                        case 0:
                            tp4Var2.a.c(true, true);
                            break;
                        case 1:
                            gn8 gn8Var2 = tp4Var2.a;
                            if (gn8Var2.c == 1) {
                                bf3 bf3Var3 = gn8Var2.b;
                                gl8 gl8Var = new gl8(gn8Var2, (byte) 9);
                                if (bf3Var3.b && (launchActivity = (LaunchActivity) bf3Var3.f) != null && !bm.I1(launchActivity)) {
                                    gl8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) bf3Var3.d).add(gl8Var);
                                    if (((LaunchActivity) bf3Var3.f) != null && !bf3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) bf3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            bg4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            tp4Var2.r();
                            break;
                    }
                }
            });
            tp4Var.p.setVisibility(dn8Var.C2() ? 0 : 8);
            tp4Var.o.addView(tp4Var.p, h3f.e(38, 38, 17));
            ls1 ls1Var = new ls1(tp4Var, activity2);
            tp4Var.q = ls1Var;
            ls1Var.setVisibility(dn8Var.C2() ? 0 : 8);
            f = -1.0f;
            i = -1;
            tp4Var.o.addView(tp4Var.q, h3f.c(-1.0f, -1));
            tp4Var.k.addView(tp4Var.o, h3f.c(-1.0f, -1));
        }
        View E0 = dn8Var.E0();
        tp4Var.m = E0;
        if (E0 != null) {
            bm.E2(E0);
            tp4Var.k.addView(tp4Var.m, 0, h3f.c(f, i));
        } else {
            hn8 hn8Var = new hn8(activity2);
            tp4Var.l = hn8Var;
            if (z2) {
                hn8Var.setScaleX(1.0166667f);
                tp4Var.l.setScaleY(1.0166667f);
            }
            tp4Var.k.addView(tp4Var.l, 0, h3f.c(-1.0f, -1));
        }
        if (bitmap != null && tp4Var.l != null) {
            tp4Var.n.setImageBitmap(bitmap);
            tp4Var.n.setVisibility(0);
            tp4Var.l.setFirstFrameCallback(new kp4(tp4Var, (byte) 3));
        }
        tp4Var.a();
        if (z) {
            tp4Var.j.setAlpha(0.0f);
            tp4Var.j.setScaleX(0.1f);
            tp4Var.j.setScaleY(0.1f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(250L);
            animatorSet.setInterpolator(f73.f);
            b = 1;
            animatorSet.playTogether(ObjectAnimator.ofFloat(tp4Var.j, (Property<sp4, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(tp4Var.j, (Property<sp4, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(tp4Var.j, (Property<sp4, Float>) View.SCALE_Y, 1.0f));
            animatorSet.start();
        } else {
            b = 1;
        }
        tp4Var.l();
        hn8 hn8Var2 = tp4Var.l;
        this.c = b;
        bf3Var.d();
        return hn8Var2;
    }
}
