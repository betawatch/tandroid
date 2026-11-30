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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class og8 {
    public final lg8 a;
    public final oc3 b;
    public byte c = 0;
    public byte d = 0;
    public um4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public og8(oc3 oc3Var, lg8 lg8Var) {
        this.b = oc3Var;
        this.a = lg8Var;
    }

    public final void a(gfc gfcVar) {
        um4 um4Var;
        if (this.c != 1 || (um4Var = this.e) == null) {
            return;
        }
        this.e = null;
        this.c = (byte) 0;
        um4Var.N = true;
        um4Var.d();
        gl.e3(new pf4(um4Var, gfcVar, (byte) 8), 100L);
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
        um4 um4Var = this.e;
        oc3 oc3Var = this.b;
        lg8 lg8Var = this.a;
        if (um4Var == null) {
            lg8Var.g0();
            oc3Var.j(this, b);
            return;
        }
        this.e = null;
        boolean z3 = z && b == 1;
        Objects.requireNonNull(lg8Var);
        h58 h58Var = new h58(lg8Var, (byte) 25);
        if (!um4Var.N) {
            um4Var.N = true;
            um4Var.d();
            hsa hsaVar = um4Var.G;
            if (hsaVar != null) {
                hsaVar.d();
                um4Var.H.d();
            }
            if (z3 && um4Var.h) {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(t43.f);
                animatorSet.playTogether(ObjectAnimator.ofFloat(um4Var.j, (Property<tm4, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(um4Var.j, (Property<tm4, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(um4Var.j, (Property<tm4, Float>) View.SCALE_Y, 0.1f));
                animatorSet.addListener(new v5(um4Var, h58Var, (byte) 21));
                animatorSet.start();
            } else {
                um4Var.f(h58Var);
            }
        }
        oc3Var.j(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        um4 um4Var = this.e;
        if (um4Var == null) {
            return null;
        }
        try {
            ImageView imageView = um4Var.n;
            if (imageView != null && imageView.getVisibility() == 0 && (um4Var.n.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) um4Var.n.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                return bitmap.copy(bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888, false);
            }
            pg8 pg8Var = um4Var.l;
            if (pg8Var == null || !pg8Var.isAvailable()) {
                return null;
            }
            return um4Var.l.getBitmap();
        } catch (Throwable th) {
            yc4.g(th, true);
            return null;
        }
    }

    public final void e() {
        um4 um4Var = this.e;
        if (um4Var != null) {
            um4Var.l();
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

    public final pg8 i(Activity activity, Bitmap bitmap, boolean z) {
        oc3 oc3Var;
        float f;
        int i;
        byte b;
        if (this.c != 0) {
            m6d.e(this.c, "startFloating in state ");
            return null;
        }
        oc3 oc3Var2 = this.b;
        ArrayList arrayList = (ArrayList) oc3Var2.c;
        final byte b2 = 1;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            og8 og8Var = (og8) arrayList.get(size);
            if (og8Var != this && og8Var.g() && og8Var.a.S() == this.a.S()) {
                og8Var.b();
            }
        }
        final um4 um4Var = new um4(this, activity);
        this.e = um4Var;
        RectF rectF = new RectF();
        lg8 lg8Var = um4Var.b;
        boolean z2 = um4Var.d;
        if (z2) {
            float M = gl.M(126.0f);
            SharedPreferences sharedPreferences = (SharedPreferences) hk4.Q(true).b;
            float f2 = sharedPreferences.getFloat("x", -1.0f);
            float f3 = sharedPreferences.getFloat("y", -1.0f);
            float p = f2 != -1.0f ? um4.p(f2, M) : (gl.q.x - M) - um4.n();
            float e = (f3 != -1.0f ? um4.e(f3, M) : um4.e(um4.n() + a.getCurrentActionBarHeight(), M)) + gl.m;
            rectF.set(p, e, p + M, M + e);
            um4Var.D = 1.0f;
            um4Var.C = 1.0f;
        } else {
            um4.k(rectF, lg8Var.U(), lg8Var.q0());
            um4Var.C = ((SharedPreferences) hk4.Q(z2).b).getFloat("scale_factor", 1.0f);
            Point point = gl.q;
            um4Var.D = (Math.min(point.x, point.y) - (um4.n() * 2.0f)) / um4Var.i();
        }
        um4Var.A = (int) rectF.width();
        um4Var.B = (int) rectF.height();
        um4Var.E = rectF.left;
        um4Var.F = rectF.top - gl.m;
        int U = lg8Var.U();
        int q0 = lg8Var.q0();
        float f4 = ((U <= 0 || q0 <= 0) ? 0.5625f : ((float) q0) / ((float) U)) < 1.0f ? 0.6f : 0.45f;
        ihc ihcVar = um4Var.I;
        ihcVar.q = f4;
        ihcVar.a();
        hsa hsaVar = new hsa(um4Var, um4.W);
        isa isaVar = new isa();
        isaVar.a(0.75f);
        isaVar.b(650.0f);
        hsaVar.m = isaVar;
        final byte b3 = 0;
        hsaVar.a(new zs3() { // from class: km4
            @Override // zs3
            public final void a(hsa hsaVar2, boolean z3, float f5, float f6) {
                byte b4 = b3;
                um4 um4Var2 = um4Var;
                switch (b4) {
                    case 0:
                        ((SharedPreferences) hk4.Q(um4Var2.d).b).edit().putFloat("x", f5).apply();
                        um4Var2.a.b.d();
                        break;
                    default:
                        ((SharedPreferences) hk4.Q(um4Var2.d).b).edit().putFloat("y", f5).apply();
                        um4Var2.a.b.d();
                        break;
                }
            }
        });
        um4Var.G = hsaVar;
        hsa hsaVar2 = new hsa(um4Var, um4.X);
        isa isaVar2 = new isa();
        isaVar2.a(0.75f);
        isaVar2.b(650.0f);
        hsaVar2.m = isaVar2;
        hsaVar2.a(new zs3() { // from class: km4
            @Override // zs3
            public final void a(hsa hsaVar22, boolean z3, float f5, float f6) {
                byte b4 = b2;
                um4 um4Var2 = um4Var;
                switch (b4) {
                    case 0:
                        ((SharedPreferences) hk4.Q(um4Var2.d).b).edit().putFloat("x", f5).apply();
                        um4Var2.a.b.d();
                        break;
                    default:
                        ((SharedPreferences) hk4.Q(um4Var2.d).b).edit().putFloat("y", f5).apply();
                        um4Var2.a.b.d();
                        break;
                }
            }
        });
        um4Var.H = hsaVar2;
        Activity activity2 = um4Var.c;
        int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new v33(um4Var, b2));
        um4Var.s = scaleGestureDetector;
        scaleGestureDetector.setQuickScaleEnabled(false);
        um4Var.s.setStylusScaleEnabled(false);
        um4Var.t = new ui4(activity2, new qm4(um4Var, scaledTouchSlop));
        um4Var.k = new mm4(um4Var, activity2, b2);
        tm4 tm4Var = new tm4(um4Var, activity2);
        um4Var.j = tm4Var;
        tm4Var.addView(um4Var.k, que.c(-1.0f, -1));
        mm4 mm4Var = um4Var.k;
        if (z2) {
            mm4Var.setOutlineProvider(pkc.a);
        } else {
            float M2 = gl.M(10.0f);
            xi xiVar = pkc.a;
            mm4Var.setOutlineProvider(new nkc(0, M2));
            nrb.h(pqb.Xg, null, um4Var.k);
        }
        um4Var.k.setClipToOutline(true);
        ImageView imageView = new ImageView(activity2);
        um4Var.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        um4Var.n.setVisibility(8);
        um4Var.k.addView(um4Var.n, que.c(-1.0f, -1));
        byte b4 = 2;
        if (z2) {
            rm4 rm4Var = new rm4(um4Var, activity2);
            um4Var.r = rm4Var;
            um4Var.k.addView(rm4Var, que.c(-1.0f, -1));
            oc3Var = oc3Var2;
            f = -1.0f;
            i = -1;
        } else {
            ihcVar.n = new e44(um4Var, b4);
            um4Var.o = new mm4(um4Var, activity2, b3);
            mm4 mm4Var2 = um4Var.o;
            Objects.requireNonNull(mm4Var2);
            um4Var.J = new n1a(new lm4(mm4Var2, b3), true);
            um4Var.o.setWillNotDraw(false);
            um4Var.o.setAlpha(0.0f);
            View view = new View(activity2);
            view.setBackgroundColor(1275068416);
            um4Var.o.addView(view, que.c(-1.0f, -1));
            int M3 = gl.M(8.0f);
            ImageView imageView2 = new ImageView(activity2);
            imageView2.setImageResource(R.drawable.pip_video_close);
            int i2 = pqb.Yg;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            nrb.s(imageView2, i2, null, mode);
            int i3 = pqb.i6;
            oc3Var = oc3Var2;
            hf0 f0 = pqb.f0(pqb.w0(null, i3, false), 1, -1);
            jrb M4 = nrb.M(i3);
            imageView2.setBackground(f0);
            nrb.j(imageView2, f0, null, M4, null);
            imageView2.setPadding(M3, M3, M3, M3);
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: im4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b5 = b3;
                    um4 um4Var2 = um4Var;
                    switch (b5) {
                        case 0:
                            um4Var2.a.c(true, true);
                            break;
                        case 1:
                            og8 og8Var2 = um4Var2.a;
                            if (og8Var2.c == 1) {
                                oc3 oc3Var3 = og8Var2.b;
                                h58 h58Var = new h58(og8Var2, (byte) 26);
                                if (oc3Var3.b && (launchActivity = (LaunchActivity) oc3Var3.f) != null && !gl.G1(launchActivity)) {
                                    h58Var.run();
                                    break;
                                } else {
                                    ((ArrayList) oc3Var3.d).add(h58Var);
                                    if (((LaunchActivity) oc3Var3.f) != null && !oc3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) oc3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            yc4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            um4Var2.r();
                            break;
                    }
                }
            });
            um4Var.o.addView(imageView2, que.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView3 = new ImageView(activity2);
            imageView3.setImageResource(R.drawable.pip_video_expand);
            nrb.s(imageView3, i2, null, mode);
            final byte b5 = 1;
            hf0 f02 = pqb.f0(pqb.w0(null, i3, false), 1, -1);
            jrb M5 = nrb.M(i3);
            imageView3.setBackground(f02);
            nrb.j(imageView3, f02, null, M5, null);
            imageView3.setPadding(M3, M3, M3, M3);
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: im4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b52 = b5;
                    um4 um4Var2 = um4Var;
                    switch (b52) {
                        case 0:
                            um4Var2.a.c(true, true);
                            break;
                        case 1:
                            og8 og8Var2 = um4Var2.a;
                            if (og8Var2.c == 1) {
                                oc3 oc3Var3 = og8Var2.b;
                                h58 h58Var = new h58(og8Var2, (byte) 26);
                                if (oc3Var3.b && (launchActivity = (LaunchActivity) oc3Var3.f) != null && !gl.G1(launchActivity)) {
                                    h58Var.run();
                                    break;
                                } else {
                                    ((ArrayList) oc3Var3.d).add(h58Var);
                                    if (((LaunchActivity) oc3Var3.f) != null && !oc3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) oc3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            yc4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            um4Var2.r();
                            break;
                    }
                }
            });
            um4Var.o.addView(imageView3, que.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
            ImageView imageView4 = new ImageView(activity2);
            um4Var.p = imageView4;
            nrb.s(imageView4, i2, null, mode);
            nrb.R(um4Var.p, pqb.f0(pqb.w0(null, i3, false), 1, -1), null, nrb.M(i3), null);
            final byte b6 = 2;
            um4Var.p.setOnClickListener(new View.OnClickListener() { // from class: im4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b52 = b6;
                    um4 um4Var2 = um4Var;
                    switch (b52) {
                        case 0:
                            um4Var2.a.c(true, true);
                            break;
                        case 1:
                            og8 og8Var2 = um4Var2.a;
                            if (og8Var2.c == 1) {
                                oc3 oc3Var3 = og8Var2.b;
                                h58 h58Var = new h58(og8Var2, (byte) 26);
                                if (oc3Var3.b && (launchActivity = (LaunchActivity) oc3Var3.f) != null && !gl.G1(launchActivity)) {
                                    h58Var.run();
                                    break;
                                } else {
                                    ((ArrayList) oc3Var3.d).add(h58Var);
                                    if (((LaunchActivity) oc3Var3.f) != null && !oc3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) oc3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            yc4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            um4Var2.r();
                            break;
                    }
                }
            });
            um4Var.p.setVisibility(lg8Var.E0() ? 0 : 8);
            um4Var.o.addView(um4Var.p, que.e(38, 38, 17));
            sm4 sm4Var = new sm4(um4Var, activity2);
            um4Var.q = sm4Var;
            sm4Var.setVisibility(lg8Var.E0() ? 0 : 8);
            f = -1.0f;
            i = -1;
            um4Var.o.addView(um4Var.q, que.c(-1.0f, -1));
            um4Var.k.addView(um4Var.o, que.c(-1.0f, -1));
        }
        View P = lg8Var.P();
        um4Var.m = P;
        if (P != null) {
            gl.C2(P);
            um4Var.k.addView(um4Var.m, 0, que.c(f, i));
        } else {
            pg8 pg8Var = new pg8(activity2);
            um4Var.l = pg8Var;
            if (z2) {
                pg8Var.setScaleX(1.0166667f);
                um4Var.l.setScaleY(1.0166667f);
            }
            um4Var.k.addView(um4Var.l, 0, que.c(-1.0f, -1));
        }
        byte b7 = 3;
        if (bitmap != null && um4Var.l != null) {
            um4Var.n.setImageBitmap(bitmap);
            um4Var.n.setVisibility(0);
            um4Var.l.setFirstFrameCallback(new jm4(um4Var, b7));
        }
        um4Var.a();
        if (z) {
            um4Var.j.setAlpha(0.0f);
            um4Var.j.setScaleX(0.1f);
            um4Var.j.setScaleY(0.1f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(250L);
            animatorSet.setInterpolator(t43.f);
            b = 1;
            animatorSet.playTogether(ObjectAnimator.ofFloat(um4Var.j, (Property<tm4, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(um4Var.j, (Property<tm4, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(um4Var.j, (Property<tm4, Float>) View.SCALE_Y, 1.0f));
            animatorSet.start();
        } else {
            b = 1;
        }
        um4Var.l();
        pg8 pg8Var2 = um4Var.l;
        this.c = b;
        oc3Var.d();
        return pg8Var2;
    }
}
