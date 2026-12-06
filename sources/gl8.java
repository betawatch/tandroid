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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class gl8 {
    public final dl8 a;
    public final ke3 b;
    public byte c = 0;
    public byte d = 0;
    public ap4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public gl8(ke3 ke3Var, dl8 dl8Var) {
        this.b = ke3Var;
        this.a = dl8Var;
    }

    public final void a(mkc mkcVar) {
        ap4 ap4Var;
        if (this.c != 1 || (ap4Var = this.e) == null) {
            return;
        }
        this.e = null;
        this.c = (byte) 0;
        ap4Var.N = true;
        ap4Var.d();
        ul.f3(new zh4(ap4Var, mkcVar, (byte) 9), 100L);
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
        ap4 ap4Var = this.e;
        ke3 ke3Var = this.b;
        dl8 dl8Var = this.a;
        if (ap4Var == null) {
            dl8Var.m0();
            ke3Var.g(this, b);
            return;
        }
        this.e = null;
        boolean z3 = z && b == 1;
        Objects.requireNonNull(dl8Var);
        dk8 dk8Var = new dk8(dl8Var, (byte) 4);
        if (!ap4Var.N) {
            ap4Var.N = true;
            ap4Var.d();
            jxa jxaVar = ap4Var.G;
            if (jxaVar != null) {
                jxaVar.d();
                ap4Var.H.d();
            }
            if (z3 && ap4Var.h) {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(n63.f);
                animatorSet.playTogether(ObjectAnimator.ofFloat(ap4Var.j, (Property<zo4, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(ap4Var.j, (Property<zo4, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(ap4Var.j, (Property<zo4, Float>) View.SCALE_Y, 0.1f));
                animatorSet.addListener(new v5(ap4Var, dk8Var, (byte) 22));
                animatorSet.start();
            } else {
                ap4Var.f(dk8Var);
            }
        }
        ke3Var.g(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        ap4 ap4Var = this.e;
        if (ap4Var == null) {
            return null;
        }
        try {
            ImageView imageView = ap4Var.n;
            if (imageView != null && imageView.getVisibility() == 0 && (ap4Var.n.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) ap4Var.n.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                return bitmap.copy(bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888, false);
            }
            hl8 hl8Var = ap4Var.l;
            if (hl8Var == null || !hl8Var.isAvailable()) {
                return null;
            }
            return ap4Var.l.getBitmap();
        } catch (Throwable th) {
            if4.g(th, true);
            return null;
        }
    }

    public final void e() {
        ap4 ap4Var = this.e;
        if (ap4Var != null) {
            ap4Var.l();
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

    public final hl8 i(Activity activity, Bitmap bitmap, boolean z) {
        ke3 ke3Var;
        float f;
        int i;
        byte b;
        if (this.c != 0) {
            i8d.g(this.c, "startFloating in state ");
            return null;
        }
        ke3 ke3Var2 = this.b;
        ArrayList arrayList = (ArrayList) ke3Var2.c;
        final byte b2 = 1;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            gl8 gl8Var = (gl8) arrayList.get(size);
            if (gl8Var != this && gl8Var.g() && gl8Var.a.W() == this.a.W()) {
                gl8Var.b();
            }
        }
        final ap4 ap4Var = new ap4(this, activity);
        this.e = ap4Var;
        RectF rectF = new RectF();
        dl8 dl8Var = ap4Var.b;
        boolean z2 = ap4Var.d;
        if (z2) {
            float M = ul.M(126.0f);
            SharedPreferences sharedPreferences = (SharedPreferences) pm4.V(true).a;
            float f2 = sharedPreferences.getFloat("x", -1.0f);
            float f3 = sharedPreferences.getFloat("y", -1.0f);
            float p = f2 != -1.0f ? ap4.p(f2, M) : (ul.q.x - M) - ap4.n();
            float e = (f3 != -1.0f ? ap4.e(f3, M) : ap4.e(ap4.n() + a.getCurrentActionBarHeight(), M)) + ul.m;
            rectF.set(p, e, p + M, M + e);
            ap4Var.D = 1.0f;
            ap4Var.C = 1.0f;
        } else {
            ap4.k(rectF, dl8Var.Z(), dl8Var.x0());
            ap4Var.C = ((SharedPreferences) pm4.V(z2).a).getFloat("scale_factor", 1.0f);
            Point point = ul.q;
            ap4Var.D = (Math.min(point.x, point.y) - (ap4.n() * 2.0f)) / ap4Var.i();
        }
        ap4Var.A = (int) rectF.width();
        ap4Var.B = (int) rectF.height();
        ap4Var.E = rectF.left;
        ap4Var.F = rectF.top - ul.m;
        int Z = dl8Var.Z();
        int x0 = dl8Var.x0();
        float f4 = ((Z <= 0 || x0 <= 0) ? 0.5625f : ((float) x0) / ((float) Z)) < 1.0f ? 0.6f : 0.45f;
        omc omcVar = ap4Var.I;
        omcVar.q = f4;
        omcVar.a();
        jxa jxaVar = new jxa(ap4Var, ap4.W);
        kxa kxaVar = new kxa();
        kxaVar.a(0.75f);
        kxaVar.b(650.0f);
        jxaVar.m = kxaVar;
        final byte b3 = 0;
        jxaVar.a(new xu3() { // from class: ro4
            @Override // xu3
            public final void a(jxa jxaVar2, boolean z3, float f5, float f6) {
                byte b4 = b3;
                ap4 ap4Var2 = ap4Var;
                switch (b4) {
                    case 0:
                        ((SharedPreferences) pm4.V(ap4Var2.d).a).edit().putFloat("x", f5).apply();
                        ap4Var2.a.b.d();
                        break;
                    default:
                        ((SharedPreferences) pm4.V(ap4Var2.d).a).edit().putFloat("y", f5).apply();
                        ap4Var2.a.b.d();
                        break;
                }
            }
        });
        ap4Var.G = jxaVar;
        jxa jxaVar2 = new jxa(ap4Var, ap4.X);
        kxa kxaVar2 = new kxa();
        kxaVar2.a(0.75f);
        kxaVar2.b(650.0f);
        jxaVar2.m = kxaVar2;
        jxaVar2.a(new xu3() { // from class: ro4
            @Override // xu3
            public final void a(jxa jxaVar22, boolean z3, float f5, float f6) {
                byte b4 = b2;
                ap4 ap4Var2 = ap4Var;
                switch (b4) {
                    case 0:
                        ((SharedPreferences) pm4.V(ap4Var2.d).a).edit().putFloat("x", f5).apply();
                        ap4Var2.a.b.d();
                        break;
                    default:
                        ((SharedPreferences) pm4.V(ap4Var2.d).a).edit().putFloat("y", f5).apply();
                        ap4Var2.a.b.d();
                        break;
                }
            }
        });
        ap4Var.H = jxaVar2;
        Activity activity2 = ap4Var.c;
        int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new p53(ap4Var, b2));
        ap4Var.s = scaleGestureDetector;
        scaleGestureDetector.setQuickScaleEnabled(false);
        ap4Var.s.setStylusScaleEnabled(false);
        ap4Var.t = new kt4(activity2, new wo4(ap4Var, scaledTouchSlop));
        ap4Var.k = new so4(ap4Var, activity2, b2);
        zo4 zo4Var = new zo4(ap4Var, activity2);
        ap4Var.j = zo4Var;
        zo4Var.addView(ap4Var.k, n0f.c(-1.0f, -1));
        so4 so4Var = ap4Var.k;
        if (z2) {
            so4Var.setOutlineProvider(wpc.a);
        } else {
            float M2 = ul.M(10.0f);
            mj mjVar = wpc.a;
            so4Var.setOutlineProvider(new upc(0, M2));
            qwb.h(svb.Vg, null, ap4Var.k);
        }
        ap4Var.k.setClipToOutline(true);
        ImageView imageView = new ImageView(activity2);
        ap4Var.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        ap4Var.n.setVisibility(8);
        ap4Var.k.addView(ap4Var.n, n0f.c(-1.0f, -1));
        byte b4 = 3;
        if (z2) {
            xo4 xo4Var = new xo4(ap4Var, activity2);
            ap4Var.r = xo4Var;
            ap4Var.k.addView(xo4Var, n0f.c(-1.0f, -1));
            ke3Var = ke3Var2;
            f = -1.0f;
            i = -1;
        } else {
            omcVar.n = new v35(ap4Var, (byte) 28);
            ap4Var.o = new so4(ap4Var, activity2, b3);
            so4 so4Var2 = ap4Var.o;
            Objects.requireNonNull(so4Var2);
            ap4Var.J = new f6a(new sk4(so4Var2, b4), true);
            ap4Var.o.setWillNotDraw(false);
            ap4Var.o.setAlpha(0.0f);
            View view = new View(activity2);
            view.setBackgroundColor(1275068416);
            ap4Var.o.addView(view, n0f.c(-1.0f, -1));
            int M3 = ul.M(8.0f);
            ImageView imageView2 = new ImageView(activity2);
            imageView2.setImageResource(R.drawable.pip_video_close);
            int i2 = svb.Wg;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            qwb.s(imageView2, i2, null, mode);
            int i3 = svb.i6;
            ke3Var = ke3Var2;
            kg0 f0 = svb.f0(svb.x0(null, i3, false), 1, -1);
            mwb M4 = qwb.M(i3);
            imageView2.setBackground(f0);
            qwb.j(imageView2, f0, null, M4, null);
            imageView2.setPadding(M3, M3, M3, M3);
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: po4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b5 = b3;
                    ap4 ap4Var2 = ap4Var;
                    switch (b5) {
                        case 0:
                            ap4Var2.a.c(true, true);
                            break;
                        case 1:
                            gl8 gl8Var2 = ap4Var2.a;
                            if (gl8Var2.c == 1) {
                                ke3 ke3Var3 = gl8Var2.b;
                                dk8 dk8Var = new dk8(gl8Var2, (byte) 5);
                                if (ke3Var3.b && (launchActivity = (LaunchActivity) ke3Var3.f) != null && !ul.H1(launchActivity)) {
                                    dk8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) ke3Var3.d).add(dk8Var);
                                    if (((LaunchActivity) ke3Var3.f) != null && !ke3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ke3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            if4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            ap4Var2.r();
                            break;
                    }
                }
            });
            ap4Var.o.addView(imageView2, n0f.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView3 = new ImageView(activity2);
            imageView3.setImageResource(R.drawable.pip_video_expand);
            qwb.s(imageView3, i2, null, mode);
            final byte b5 = 1;
            kg0 f02 = svb.f0(svb.x0(null, i3, false), 1, -1);
            mwb M5 = qwb.M(i3);
            imageView3.setBackground(f02);
            qwb.j(imageView3, f02, null, M5, null);
            imageView3.setPadding(M3, M3, M3, M3);
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: po4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b52 = b5;
                    ap4 ap4Var2 = ap4Var;
                    switch (b52) {
                        case 0:
                            ap4Var2.a.c(true, true);
                            break;
                        case 1:
                            gl8 gl8Var2 = ap4Var2.a;
                            if (gl8Var2.c == 1) {
                                ke3 ke3Var3 = gl8Var2.b;
                                dk8 dk8Var = new dk8(gl8Var2, (byte) 5);
                                if (ke3Var3.b && (launchActivity = (LaunchActivity) ke3Var3.f) != null && !ul.H1(launchActivity)) {
                                    dk8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) ke3Var3.d).add(dk8Var);
                                    if (((LaunchActivity) ke3Var3.f) != null && !ke3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ke3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            if4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            ap4Var2.r();
                            break;
                    }
                }
            });
            ap4Var.o.addView(imageView3, n0f.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
            ImageView imageView4 = new ImageView(activity2);
            ap4Var.p = imageView4;
            qwb.s(imageView4, i2, null, mode);
            qwb.R(ap4Var.p, svb.f0(svb.x0(null, i3, false), 1, -1), null, qwb.M(i3), null);
            final byte b6 = 2;
            ap4Var.p.setOnClickListener(new View.OnClickListener() { // from class: po4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b52 = b6;
                    ap4 ap4Var2 = ap4Var;
                    switch (b52) {
                        case 0:
                            ap4Var2.a.c(true, true);
                            break;
                        case 1:
                            gl8 gl8Var2 = ap4Var2.a;
                            if (gl8Var2.c == 1) {
                                ke3 ke3Var3 = gl8Var2.b;
                                dk8 dk8Var = new dk8(gl8Var2, (byte) 5);
                                if (ke3Var3.b && (launchActivity = (LaunchActivity) ke3Var3.f) != null && !ul.H1(launchActivity)) {
                                    dk8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) ke3Var3.d).add(dk8Var);
                                    if (((LaunchActivity) ke3Var3.f) != null && !ke3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ke3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            if4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            ap4Var2.r();
                            break;
                    }
                }
            });
            ap4Var.p.setVisibility(dl8Var.K0() ? 0 : 8);
            ap4Var.o.addView(ap4Var.p, n0f.e(38, 38, 17));
            yo4 yo4Var = new yo4(ap4Var, activity2);
            ap4Var.q = yo4Var;
            yo4Var.setVisibility(dl8Var.K0() ? 0 : 8);
            f = -1.0f;
            i = -1;
            ap4Var.o.addView(ap4Var.q, n0f.c(-1.0f, -1));
            ap4Var.k.addView(ap4Var.o, n0f.c(-1.0f, -1));
        }
        View T = dl8Var.T();
        ap4Var.m = T;
        if (T != null) {
            ul.D2(T);
            ap4Var.k.addView(ap4Var.m, 0, n0f.c(f, i));
        } else {
            hl8 hl8Var = new hl8(activity2);
            ap4Var.l = hl8Var;
            if (z2) {
                hl8Var.setScaleX(1.0166667f);
                ap4Var.l.setScaleY(1.0166667f);
            }
            ap4Var.k.addView(ap4Var.l, 0, n0f.c(-1.0f, -1));
        }
        if (bitmap != null && ap4Var.l != null) {
            ap4Var.n.setImageBitmap(bitmap);
            ap4Var.n.setVisibility(0);
            ap4Var.l.setFirstFrameCallback(new qo4(ap4Var, (byte) 3));
        }
        ap4Var.a();
        if (z) {
            ap4Var.j.setAlpha(0.0f);
            ap4Var.j.setScaleX(0.1f);
            ap4Var.j.setScaleY(0.1f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(250L);
            animatorSet.setInterpolator(n63.f);
            b = 1;
            animatorSet.playTogether(ObjectAnimator.ofFloat(ap4Var.j, (Property<zo4, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(ap4Var.j, (Property<zo4, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(ap4Var.j, (Property<zo4, Float>) View.SCALE_Y, 1.0f));
            animatorSet.start();
        } else {
            b = 1;
        }
        ap4Var.l();
        hl8 hl8Var2 = ap4Var.l;
        this.c = b;
        ke3Var.d();
        return hl8Var2;
    }
}
