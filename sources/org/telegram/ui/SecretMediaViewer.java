package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.Property;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class SecretMediaViewer implements r28, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener {
    public static volatile SecretMediaViewer z1;
    public float B0;
    public float C0;
    public float D0;
    public float E0;
    public float F0;
    public float G0;
    public yr8 H;
    public float H0;
    public boolean I;
    public float I0;
    public p40 J;
    public int[] J0;
    public AnimatorSet K;
    public boolean K0;
    public boolean L;
    public long L0;
    public boolean M;
    public AnimatorSet M0;
    public boolean N;
    public GestureDetector N0;
    public boolean O;
    public ov1 P;
    public float P0;
    public int Q;
    public int R;
    public float R0;
    public i1d S;
    public float S0;
    public a79 T;
    public float T0;
    public q4b U;
    public float U0;
    public View V;
    public float V0;
    public jfa W;
    public float W0;
    public ImageView X;
    public float X0;
    public mv8 Y;
    public float Y0;
    public FrameLayout Z;
    public float Z0;
    public int a;
    public hr8 a0;
    public float a1;
    private float animationValue;
    public Activity b;
    public us8 b0;
    public boolean b1;
    public WindowManager.LayoutParams c;
    public gs8 c0;
    public boolean c1;
    public ff6 d;
    public int d0;
    public boolean d1;
    public xfa e;
    public boolean e0;
    public boolean e1;
    public View f;
    public boolean f0;
    public float g0;
    public boolean g1;
    public long h0;
    public boolean h1;
    public WindowInsets i0;
    public hca i1;
    public qh7 j0;
    public boolean j1;
    public vz5 k0;
    public boolean l0;
    public ifa n;
    public gf6 n1;
    public byte o0;
    public boolean o1;
    public long p0;
    public int p1;
    public Runnable q0;
    public boolean q1;
    public ss5 r;
    public boolean r0;
    public Runnable r1;
    public boolean s;
    public float s0;
    public boolean s1;
    public float t0;
    public float u0;
    public float[] u1;
    public float v0;
    public long w;
    public float w0;
    public iz x;
    public float x0;
    public TextureView y;
    public float y0;
    public boolean y1;
    public float z0;
    public final ImageReceiver h = new ImageReceiver(null);
    public boolean m0 = true;
    public final PhotoBackgroundDrawable n0 = new PhotoBackgroundDrawable();
    public float A0 = 1.0f;
    public final DecelerateInterpolator O0 = new DecelerateInterpolator(1.5f);
    public float Q0 = 1.0f;
    public boolean f1 = true;
    public final cfa k1 = new cfa(this, 2);
    public final int[] l1 = new int[2];
    public final int[] m1 = new int[2];
    public final cfa t1 = new cfa(this, 3);
    private Path v1 = new Path();
    public final ro w1 = new ro("videoCrossfadeAlpha", 14);
    public final ro x1 = new ro("animationValue", 15);

    public static SecretMediaViewer d() {
        SecretMediaViewer secretMediaViewer;
        SecretMediaViewer secretMediaViewer2 = z1;
        if (secretMediaViewer2 != null) {
            return secretMediaViewer2;
        }
        synchronized (PhotoViewer.class) {
            secretMediaViewer = z1;
            if (secretMediaViewer == null) {
                secretMediaViewer = new SecretMediaViewer();
                z1 = secretMediaViewer;
            }
        }
        return secretMediaViewer;
    }

    public static boolean e() {
        return z1 != null;
    }

    public final void a(float f, float f2, float f3, boolean z) {
        if (this.A0 == f && this.y0 == f2 && this.z0 == f3) {
            return;
        }
        this.g1 = z;
        this.D0 = f;
        this.B0 = f2;
        this.C0 = f3;
        this.L0 = System.currentTimeMillis();
        AnimatorSet animatorSet = new AnimatorSet();
        this.M0 = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, "animationValue", 0.0f, 1.0f));
        this.M0.setInterpolator(this.O0);
        this.M0.setDuration(250L);
        this.M0.addListener(new hfa(this, (byte) 3));
        this.M0.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0015, code lost:
    
        if (r2 > r3) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0024, code lost:
    
        if (r2 > r3) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(boolean z) {
        float f = this.y0;
        float f2 = this.z0;
        o(this.A0);
        float f3 = this.y0;
        float f4 = this.X0;
        if (f3 >= f4) {
            f4 = this.Y0;
        }
        f = f4;
        float f5 = this.z0;
        float f6 = this.Z0;
        if (f5 >= f6) {
            f6 = this.a1;
        }
        f2 = f6;
        a(this.A0, f, f2, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0335  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(boolean z, boolean z2) {
        dt8 dt8Var;
        yr8 yr8Var;
        Runnable runnable;
        Runnable runnable2;
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        boolean z3;
        byte b;
        int i;
        Bitmap bitmap;
        if (this.b != null && this.l0) {
            if (this.o0 != 0 && Math.abs(this.p0 - System.currentTimeMillis()) >= 500) {
                Runnable runnable3 = this.q0;
                if (runnable3 != null) {
                    runnable3.run();
                    this.q0 = null;
                }
                this.o0 = (byte) 0;
            }
            if (this.o0 == 0 && (!this.s1 || !z2)) {
                Activity activity = this.b;
                byte b2 = 1;
                if (activity != null) {
                    cn.l3(activity, this.q1);
                    Activity activity2 = this.b;
                    int i2 = this.p1;
                    if (activity2 != null) {
                        cn.t3(activity2.getWindow(), i2, true, null);
                    }
                    Activity activity3 = this.b;
                    boolean z4 = activity3 instanceof LaunchActivity;
                    int i3 = this.p1;
                    if (z4) {
                        ((LaunchActivity) activity3).z(i3);
                    } else if (activity3 != null) {
                        cn.t3(activity3.getWindow(), i3, true, null);
                    }
                }
                gf6 gf6Var = this.n1;
                if (gf6Var != null) {
                    gf6Var.a();
                    this.n1 = null;
                }
                v28.f(this.a).n(this, v28.v);
                v28.f(this.a).n(this, v28.n0);
                v28.f(this.a).n(this, v28.k0);
                this.m0 = false;
                System.currentTimeMillis();
                ov1 ov1Var = this.P;
                if (ov1Var != null) {
                    qh7 qh7Var = this.j0;
                    TLRPC.MessageMedia messageMedia = qh7Var.k.media;
                    if (!(messageMedia.photo instanceof TLRPC.TL_photoEmpty) && !(messageMedia.document instanceof TLRPC.TL_documentEmpty)) {
                        dt8Var = ov1Var.M(qh7Var, null, 0, true, false);
                        yr8Var = this.H;
                        if (yr8Var != null) {
                            yr8Var.f0();
                        }
                        PhotoBackgroundDrawable photoBackgroundDrawable = this.n0;
                        if (z) {
                            l(false, true);
                            AnimatorSet animatorSet = new AnimatorSet();
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.e, (Property<xfa, Float>) View.SCALE_X, 0.9f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.e, (Property<xfa, Float>) View.SCALE_Y, 0.9f);
                            ObjectAnimator ofInt = ObjectAnimator.ofInt(photoBackgroundDrawable, up.d, 0);
                            p40 p40Var = this.J;
                            Property property = View.ALPHA;
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(p40Var, (Property<p40, Float>) property, 0.0f);
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.c0, (Property<gs8, Float>) property, 0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.f, (Property<View, Float>) property, 0.0f);
                            jfa jfaVar = this.W;
                            animatorSet.playTogether(ofFloat, ofFloat2, ofInt, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(jfaVar, jfaVar.n, 0.0f), ObjectAnimator.ofFloat(this.W, (Property<jfa, Float>) property, 0.0f));
                            this.o0 = (byte) 2;
                            this.q0 = new cfa(this, dt8Var, b2);
                            animatorSet.setDuration(200L);
                            animatorSet.addListener(new hfa(this, (byte) 2));
                            this.p0 = System.currentTimeMillis();
                            runnable = null;
                            this.e.setLayerType(2, null);
                            animatorSet.start();
                        } else {
                            this.o0 = (byte) 3;
                            this.e.invalidate();
                            this.M0 = new AnimatorSet();
                            if (dt8Var != null) {
                                ImageReceiver imageReceiver = dt8Var.a;
                                Drawable drawable = imageReceiver.e0;
                                c2 = 7;
                                if (drawable instanceof BitmapDrawable) {
                                    bitmap = ((BitmapDrawable) drawable).getBitmap();
                                } else {
                                    Drawable drawable2 = imageReceiver.q0;
                                    bitmap = drawable2 instanceof BitmapDrawable ? ((BitmapDrawable) drawable2).getBitmap() : null;
                                }
                                if (bitmap == null || z2 || this.r1 != null) {
                                    c = 3;
                                } else {
                                    dt8Var.a.u0(false, true);
                                    RectF rectF = dt8Var.a.T0;
                                    float f = rectF.right - rectF.left;
                                    c3 = 6;
                                    float f2 = rectF.bottom - rectF.top;
                                    Point point = cn.q;
                                    c4 = 5;
                                    c5 = 4;
                                    c = 3;
                                    this.D0 = Math.max(f / point.x, f2 / (point.y + cn.m));
                                    float f3 = dt8Var.b;
                                    float f4 = rectF.left;
                                    this.B0 = ((f / 2.0f) + (f3 + f4)) - (r8 / 2);
                                    this.C0 = ((f2 / 2.0f) + (dt8Var.c + rectF.top)) - (r7 / 2);
                                    this.I0 = Math.abs(f4 - dt8Var.a.O0);
                                    int abs = (int) Math.abs(rectF.top - dt8Var.a.P0);
                                    dt8Var.d.getLocationInWindow(new int[2]);
                                    float f5 = (r8[1] - (dt8Var.c + rectF.top)) + dt8Var.j;
                                    this.E0 = f5;
                                    float f6 = abs;
                                    this.E0 = Math.max(0.0f, Math.max(f5, f6));
                                    float height = (((dt8Var.c + rectF.top) + ((int) f2)) - (dt8Var.d.getHeight() + r8[1])) + dt8Var.i;
                                    this.F0 = height;
                                    this.F0 = Math.max(0.0f, Math.max(height, f6));
                                    this.G0 = 0.0f;
                                    this.G0 = Math.max(0.0f, Math.max(0.0f, f6));
                                    this.H0 = 0.0f;
                                    this.H0 = Math.max(0.0f, Math.max(0.0f, f6));
                                    this.L0 = System.currentTimeMillis();
                                    this.g1 = true;
                                    this.K0 = false;
                                    l(false, true);
                                    z3 = this.N;
                                    ro roVar = this.x1;
                                    if (z3) {
                                        b = 0;
                                        ImageReceiver imageReceiver2 = this.h;
                                        imageReceiver2.o1 = true;
                                        AnimatorSet animatorSet2 = this.M0;
                                        ObjectAnimator ofInt2 = ObjectAnimator.ofInt(photoBackgroundDrawable, up.d, 0);
                                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this, roVar, 0.0f, 1.0f);
                                        p40 p40Var2 = this.J;
                                        Property property2 = View.ALPHA;
                                        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(p40Var2, (Property<p40, Float>) property2, 0.0f);
                                        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.c0, (Property<gs8, Float>) property2, 0.0f);
                                        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.f, (Property<View, Float>) property2, 0.0f);
                                        jfa jfaVar2 = this.W;
                                        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(jfaVar2, jfaVar2.n, 0.0f);
                                        ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(this.W, (Property<jfa, Float>) property2, 0.0f);
                                        i = 2;
                                        ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(this.r, (Property<ss5, Float>) property2, 0.0f);
                                        ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(imageReceiver2, up.c, 0.0f);
                                        Animator[] animatorArr = new Animator[9];
                                        animatorArr[0] = ofInt2;
                                        animatorArr[1] = ofFloat6;
                                        animatorArr[2] = ofFloat7;
                                        animatorArr[c] = ofFloat8;
                                        animatorArr[c5] = ofFloat9;
                                        animatorArr[c4] = ofFloat10;
                                        animatorArr[c3] = ofFloat11;
                                        animatorArr[c2] = ofFloat12;
                                        animatorArr[8] = ofFloat13;
                                        animatorSet2.playTogether(animatorArr);
                                    } else {
                                        this.f0 = false;
                                        this.e0 = false;
                                        AnimatorSet animatorSet3 = this.M0;
                                        ObjectAnimator ofInt3 = ObjectAnimator.ofInt(photoBackgroundDrawable, up.d, 0);
                                        ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(this, roVar, 0.0f, 1.0f);
                                        p40 p40Var3 = this.J;
                                        Property property3 = View.ALPHA;
                                        ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(p40Var3, (Property<p40, Float>) property3, 0.0f);
                                        ObjectAnimator ofFloat16 = ObjectAnimator.ofFloat(this.c0, (Property<gs8, Float>) property3, 0.0f);
                                        ObjectAnimator ofFloat17 = ObjectAnimator.ofFloat(this.f, (Property<View, Float>) property3, 0.0f);
                                        jfa jfaVar3 = this.W;
                                        ObjectAnimator ofFloat18 = ObjectAnimator.ofFloat(jfaVar3, jfaVar3.n, 0.0f);
                                        ObjectAnimator ofFloat19 = ObjectAnimator.ofFloat(this.W, (Property<jfa, Float>) property3, 0.0f);
                                        b = 0;
                                        ObjectAnimator ofFloat20 = ObjectAnimator.ofFloat(this.r, (Property<ss5, Float>) property3, 0.0f);
                                        ObjectAnimator ofFloat21 = ObjectAnimator.ofFloat(this, this.w1, 0.0f);
                                        Animator[] animatorArr2 = new Animator[9];
                                        animatorArr2[0] = ofInt3;
                                        animatorArr2[1] = ofFloat14;
                                        animatorArr2[2] = ofFloat15;
                                        animatorArr2[c] = ofFloat16;
                                        animatorArr2[c5] = ofFloat17;
                                        animatorArr2[c4] = ofFloat18;
                                        animatorArr2[c3] = ofFloat19;
                                        animatorArr2[c2] = ofFloat20;
                                        animatorArr2[8] = ofFloat21;
                                        animatorSet3.playTogether(animatorArr2);
                                        i = 2;
                                    }
                                    this.q0 = new cfa(this, dt8Var, b);
                                    this.M0.setInterpolator(new DecelerateInterpolator());
                                    this.M0.setDuration(250L);
                                    this.M0.addListener(new fg8((Object) this, (Object) dt8Var, (byte) 15));
                                    this.p0 = System.currentTimeMillis();
                                    this.e.setLayerType(i, null);
                                    this.M0.start();
                                    runnable = null;
                                }
                            } else {
                                c = 3;
                                c2 = 7;
                            }
                            c3 = 6;
                            c4 = 5;
                            c5 = 4;
                            int i4 = cn.q.y + cn.m;
                            if (this.z0 < 0.0f) {
                                i4 = -i4;
                            }
                            this.C0 = i4;
                            this.K0 = false;
                            l(false, true);
                            z3 = this.N;
                            ro roVar2 = this.x1;
                            if (z3) {
                            }
                            this.q0 = new cfa(this, dt8Var, b);
                            this.M0.setInterpolator(new DecelerateInterpolator());
                            this.M0.setDuration(250L);
                            this.M0.addListener(new fg8((Object) this, (Object) dt8Var, (byte) 15));
                            this.p0 = System.currentTimeMillis();
                            this.e.setLayerType(i, null);
                            this.M0.start();
                            runnable = null;
                        }
                        runnable2 = this.r1;
                        if (runnable2 != null) {
                            runnable2.run();
                            this.r1 = runnable;
                        }
                        return true;
                    }
                }
                dt8Var = null;
                yr8Var = this.H;
                if (yr8Var != null) {
                }
                PhotoBackgroundDrawable photoBackgroundDrawable2 = this.n0;
                if (z) {
                }
                runnable2 = this.r1;
                if (runnable2 != null) {
                }
                return true;
            }
        }
        return false;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.v) {
            if (((Boolean) objArr[2]).booleanValue() || this.j0 == null || ((Long) objArr[1]).longValue() != 0 || !((ArrayList) objArr[0]).contains(Integer.valueOf(this.j0.i1()))) {
                return;
            }
            if (this.N && !this.L) {
                this.M = true;
                return;
            } else {
                if (c(true, true)) {
                    return;
                }
                this.j1 = true;
                return;
            }
        }
        if (i != v28.k0) {
            if (i == v28.n0) {
                if (this.j0.i1() == ((TLRPC.Message) objArr[0]).id) {
                    if (this.N && !this.L) {
                        this.M = true;
                        return;
                    } else {
                        if (c(true, true)) {
                            return;
                        }
                        this.j1 = true;
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (this.j0 == null || this.n == null || ((Long) objArr[0]).longValue() != this.w) {
            return;
        }
        SparseArray sparseArray = (SparseArray) objArr[1];
        for (int i3 = 0; i3 < sparseArray.size(); i3++) {
            int keyAt = sparseArray.keyAt(i3);
            ArrayList arrayList = (ArrayList) sparseArray.get(keyAt);
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                if (this.j0.i1() == ((Integer) arrayList.get(i4)).intValue()) {
                    this.j0.k.destroyTime = keyAt;
                    this.n.invalidate();
                    return;
                }
            }
        }
    }

    public final /* synthetic */ WindowInsets f(WindowInsets windowInsets) {
        WindowInsets windowInsets2 = this.i0;
        this.i0 = windowInsets;
        if (windowInsets2 == null || !windowInsets2.toString().equals(windowInsets.toString())) {
            this.d.requestLayout();
        }
        return Build.VERSION.SDK_INT >= 30 ? WindowInsets.CONSUMED : windowInsets.consumeSystemWindowInsets();
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0288  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        boolean z;
        float f13;
        float f14;
        boolean z2;
        int p;
        int n;
        int i;
        float f15;
        float f16;
        int i2;
        if (this.l0) {
            if (this.M0 != null) {
                hca hcaVar = this.i1;
                if (!hcaVar.q) {
                    hcaVar.a();
                }
                float f17 = this.A0;
                float f18 = this.D0;
                float f19 = this.animationValue;
                f4 = ((f18 - f17) * f19) + f17;
                float f20 = this.z0;
                f5 = pl4.z(this.C0, f20, f19, f20);
                float f21 = this.y0;
                f6 = pl4.z(this.B0, f21, f19, f21);
                float f22 = this.t0;
                f7 = pl4.z(this.E0, f22, f19, f22);
                float f23 = this.u0;
                f8 = pl4.z(this.F0, f23, f19, f23);
                float f24 = this.v0;
                f = -1.0f;
                f9 = pl4.z(this.G0, f24, f19, f24);
                float f25 = this.w0;
                f2 = 1.0f;
                f10 = pl4.z(this.H0, f25, f19, f25);
                float f26 = this.x0;
                f3 = 0.0f;
                f11 = pl4.z(this.I0, f26, f19, f26);
                f12 = (f18 == 1.0f && f17 == 1.0f && f21 == 0.0f) ? f5 : -1.0f;
                this.e.invalidate();
            } else {
                f = -1.0f;
                f2 = 1.0f;
                f3 = 0.0f;
                if (this.L0 != 0) {
                    this.y0 = this.B0;
                    this.z0 = this.C0;
                    this.u0 = this.F0;
                    this.t0 = this.E0;
                    this.v0 = this.G0;
                    this.w0 = this.H0;
                    this.x0 = this.I0;
                    float f27 = this.D0;
                    this.A0 = f27;
                    this.L0 = 0L;
                    o(f27);
                    this.g1 = false;
                }
                hca hcaVar2 = this.i1;
                if (!hcaVar2.q && hcaVar2.b()) {
                    hca hcaVar3 = this.i1;
                    float f28 = hcaVar3.b;
                    if (f28 < this.Y0 && f28 > this.X0) {
                        this.y0 = hcaVar3.j;
                    }
                    float f29 = hcaVar3.c;
                    if (f29 < this.a1 && f29 > this.Z0) {
                        this.z0 = hcaVar3.k;
                    }
                    this.e.invalidate();
                }
                f4 = this.A0;
                f5 = this.z0;
                f6 = this.y0;
                f7 = this.t0;
                f8 = this.u0;
                f9 = this.v0;
                f10 = this.w0;
                f11 = this.x0;
                f12 = !this.c1 ? f5 : -1.0f;
            }
            if (this.J0 != null) {
                int i3 = 8;
                if (this.u1 == null) {
                    this.u1 = new float[8];
                }
                boolean z3 = this.K0;
                float f30 = this.animationValue;
                if (!z3) {
                    f30 = f2 - f30;
                }
                int i4 = 0;
                z = true;
                while (i4 < i3) {
                    float[] fArr = this.u1;
                    float f31 = f3;
                    float V1 = cn.V1(this.J0[i4 / 2] * 2.0f, f31, f30);
                    fArr[i4 + 1] = V1;
                    fArr[i4] = V1;
                    if (this.u1[i4] > f31) {
                        z = false;
                    }
                    i4 += 2;
                    i3 = 8;
                    f3 = 0.0f;
                }
            } else {
                z = true;
            }
            if (this.o0 != 3) {
                float f32 = this.A0;
                PhotoBackgroundDrawable photoBackgroundDrawable = this.n0;
                if (f32 != f2 || f12 == f || this.g1) {
                    photoBackgroundDrawable.setAlpha(v28.d4);
                } else {
                    float height = this.e.getHeight() / 4.0f;
                    photoBackgroundDrawable.setAlpha((int) Math.max(127.0f, (f2 - (Math.min(Math.abs(f12), height) / height)) * 255.0f));
                }
                if (!this.g1) {
                    float f33 = this.Y0;
                    if (f6 > f33) {
                        float width = (f6 - f33) / canvas.getWidth();
                        float f34 = f2;
                        float min = Math.min(f34, width);
                        f14 = min * 0.3f;
                        f13 = f34 - min;
                        f6 = this.Y0;
                        iz izVar = this.x;
                        z2 = izVar == null && izVar.getVisibility() == 0;
                        canvas.save();
                        float f35 = f4 - f14;
                        canvas.translate((this.e.getWidth() / 2) + f6, (this.e.getHeight() / 2) + f5);
                        canvas.scale(f35, f35);
                        ImageReceiver imageReceiver = this.h;
                        p = imageReceiver.p();
                        n = imageReceiver.n();
                        i = this.Q;
                        if (i != 0 && (i2 = this.R) != 0) {
                            p = i;
                            n = i2;
                        }
                        if (z2 && this.e0 && Math.abs((p / n) - (this.y.getMeasuredWidth() / this.y.getMeasuredHeight())) > 0.01f) {
                            p = this.y.getMeasuredWidth();
                            n = this.y.getMeasuredHeight();
                        }
                        float f36 = n;
                        float f37 = p;
                        float min2 = Math.min(this.e.getHeight() / f36, this.e.getWidth() / f37);
                        int i5 = (int) (f37 * min2);
                        int i6 = (int) (f36 * min2);
                        f15 = (-i5) / 2;
                        float f38 = f11 / f35;
                        float f39 = f15 + f38;
                        f16 = (-i6) / 2;
                        float f40 = (i5 / 2) - f38;
                        float f41 = i6 / 2;
                        canvas.clipRect(f39, (f7 / f35) + f16, f40, f41 - (f8 / f35));
                        if (!z) {
                            this.v1.reset();
                            RectF rectF = cn.P;
                            rectF.set(f39, (f9 / f35) + f16, f40, f41 - (f10 / f35));
                            this.v1.addRoundRect(rectF, this.u1, Path.Direction.CW);
                            canvas.clipPath(this.v1);
                        }
                        if (z2 || !this.e0 || !this.f0 || this.g0 != 1.0f) {
                            imageReceiver.setAlpha(f13);
                            imageReceiver.h0(f15, f16, i5, i6);
                            imageReceiver.g(canvas);
                        }
                        if (z2) {
                            if (!this.f0 && this.e0) {
                                this.f0 = true;
                                this.g0 = 0.0f;
                                this.h0 = System.currentTimeMillis();
                            }
                            canvas.translate(f15, f16);
                            this.y.setAlpha(f13 * this.g0);
                            this.x.draw(canvas);
                            if (this.f0 && this.g0 < 1.0f) {
                                long currentTimeMillis = System.currentTimeMillis();
                                long j = currentTimeMillis - this.h0;
                                this.h0 = currentTimeMillis;
                                this.g0 = (j / 200.0f) + this.g0;
                                this.e.invalidate();
                                if (this.g0 > 1.0f) {
                                    this.g0 = 1.0f;
                                }
                            }
                        }
                        canvas.restore();
                    }
                }
            }
            f13 = 1.0f;
            f14 = 0.0f;
            iz izVar2 = this.x;
            if (izVar2 == null) {
            }
            canvas.save();
            float f352 = f4 - f14;
            canvas.translate((this.e.getWidth() / 2) + f6, (this.e.getHeight() / 2) + f5);
            canvas.scale(f352, f352);
            ImageReceiver imageReceiver2 = this.h;
            p = imageReceiver2.p();
            n = imageReceiver2.n();
            i = this.Q;
            if (i != 0) {
                p = i;
                n = i2;
            }
            if (z2) {
                p = this.y.getMeasuredWidth();
                n = this.y.getMeasuredHeight();
            }
            float f362 = n;
            float f372 = p;
            float min22 = Math.min(this.e.getHeight() / f362, this.e.getWidth() / f372);
            int i52 = (int) (f372 * min22);
            int i62 = (int) (f362 * min22);
            f15 = (-i52) / 2;
            float f382 = f11 / f352;
            float f392 = f15 + f382;
            f16 = (-i62) / 2;
            float f402 = (i52 / 2) - f382;
            float f412 = i62 / 2;
            canvas.clipRect(f392, (f7 / f352) + f16, f402, f412 - (f8 / f352));
            if (!z) {
            }
            if (z2) {
            }
            imageReceiver2.setAlpha(f13);
            imageReceiver2.h0(f15, f16, i52, i62);
            imageReceiver2.g(canvas);
            if (z2) {
            }
            canvas.restore();
        }
    }

    public float getAnimationValue() {
        return this.animationValue;
    }

    public float getVideoCrossfadeAlpha() {
        return this.g0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v3 */
    public final void h(qh7 qh7Var, ov1 ov1Var, fp1 fp1Var, gj2 gj2Var) {
        dt8 M;
        ?? r17;
        String str;
        Bitmap bitmap;
        int i;
        PhotoBackgroundDrawable photoBackgroundDrawable;
        float f;
        boolean z;
        File P;
        if (this.b == null || !qh7Var.A5() || ov1Var == null || (M = ov1Var.M(qh7Var, null, 0, true, false)) == null) {
            return;
        }
        this.s1 = qh7Var.k.ttl == Integer.MAX_VALUE;
        this.r1 = gj2Var;
        this.P = ov1Var;
        System.currentTimeMillis();
        this.m0 = true;
        this.l0 = true;
        this.r0 = false;
        iz izVar = this.x;
        if (izVar != null) {
            izVar.setVisibility(4);
        }
        j();
        this.P0 = 0.0f;
        this.Q0 = 1.0f;
        this.R0 = 0.0f;
        this.S0 = 0.0f;
        this.T0 = 0.0f;
        this.U0 = 0.0f;
        this.V0 = 0.0f;
        this.W0 = 0.0f;
        this.b1 = false;
        this.c1 = false;
        this.d1 = false;
        this.e1 = false;
        this.f1 = true;
        o(this.A0);
        PhotoBackgroundDrawable photoBackgroundDrawable2 = this.n0;
        photoBackgroundDrawable2.setAlpha(0);
        this.e.setAlpha(1.0f);
        this.e.setVisibility(0);
        this.n.setAlpha(1.0f);
        this.N = false;
        this.L = false;
        this.M = false;
        this.O = true;
        ImageReceiver imageReceiver = this.h;
        imageReceiver.o1 = false;
        this.Q = 0;
        this.R = 0;
        RectF rectF = new RectF(M.a.T0);
        rectF.left = Math.max(rectF.left, M.a.O0);
        rectF.top = Math.max(rectF.top, M.a.P0);
        rectF.right = Math.min(rectF.right, M.a.v());
        rectF.bottom = Math.min(rectF.bottom, M.a.w());
        float width = rectF.width();
        float height = rectF.height();
        Point point = cn.q;
        this.A0 = Math.max(width / point.x, height / (point.y + cn.m));
        int[] iArr = M.h;
        if (iArr != null) {
            this.J0 = new int[iArr.length];
            r17 = 1;
            int i2 = 0;
            while (true) {
                int[] iArr2 = M.h;
                if (i2 >= iArr2.length) {
                    break;
                }
                this.J0[i2] = iArr2[i2];
                i2++;
            }
        } else {
            r17 = 1;
            this.J0 = null;
        }
        float f2 = M.b;
        float f3 = rectF.left;
        this.y0 = ((width / 2.0f) + (f2 + f3)) - (r10 / 2);
        this.z0 = ((height / 2.0f) + (M.c + rectF.top)) - (r8 / 2);
        this.x0 = Math.abs(f3 - M.a.O0);
        int abs = (int) Math.abs(rectF.top - M.a.P0);
        M.d.getLocationInWindow(new int[2]);
        float f4 = (r8[r17] - (M.c + rectF.top)) + M.j;
        this.t0 = f4;
        float f5 = abs;
        this.t0 = Math.max(0.0f, Math.max(f4, f5));
        float height2 = (((M.c + rectF.top) + ((int) height)) - (M.d.getHeight() + r8[r17])) + M.i;
        this.u0 = height2;
        this.u0 = Math.max(0.0f, Math.max(height2, f5));
        this.v0 = 0.0f;
        this.v0 = Math.max(0.0f, Math.max(0.0f, f5));
        this.w0 = 0.0f;
        this.w0 = Math.max(0.0f, Math.max(0.0f, f5));
        this.L0 = System.currentTimeMillis();
        this.B0 = 0.0f;
        this.C0 = 0.0f;
        this.F0 = 0.0f;
        this.H0 = 0.0f;
        this.I0 = 0.0f;
        this.E0 = 0.0f;
        this.G0 = 0.0f;
        this.D0 = 1.0f;
        boolean z2 = r17;
        this.K0 = z2;
        this.g1 = z2;
        gf6 gf6Var = this.n1;
        if (gf6Var != null) {
            gf6Var.a();
            this.n1 = null;
        }
        this.n1 = LaunchActivity.d0();
        v28.f(this.a).a(this, v28.v);
        v28.f(this.a).a(this, v28.n0);
        v28.f(this.a).a(this, v28.k0);
        this.w = qh7.F1(qh7Var.k.peer_id);
        this.j0 = qh7Var;
        TLRPC.Document I0 = qh7Var.I0();
        vz5 vz5Var = this.k0;
        if (vz5Var != null) {
            vz5Var.a();
            this.k0 = null;
        }
        ImageReceiver imageReceiver2 = M.a;
        Drawable drawable = imageReceiver2.e0;
        if (drawable instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) drawable).getBitmap();
            str = imageReceiver2.c0;
        } else {
            Drawable drawable2 = imageReceiver2.q0;
            if (drawable2 instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable2).getBitmap();
                str = null;
            } else {
                str = null;
                bitmap = null;
            }
        }
        this.k0 = bitmap != null ? new vz5(bitmap, str, 0) : null;
        this.W.setVisibility(8);
        if (I0 != null) {
            int i3 = 0;
            while (true) {
                if (i3 >= I0.attributes.size()) {
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i3);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) documentAttribute;
                    this.Q = tL_documentAttributeVideo.w;
                    this.R = tL_documentAttributeVideo.h;
                    break;
                }
                i3++;
            }
            if (qh7.E3(I0, false)) {
                this.J.setTitle(uo6.M0(2131751332, null));
                String str2 = qh7Var.k.attachPath;
                f = 1.0f;
                photoBackgroundDrawable = photoBackgroundDrawable2;
                i = 2;
                imageReceiver.b0((str2 == null || !qh7Var.y0) ? tz5.b(I0) : tz5.g(str2), null, this.k0 != null ? new BitmapDrawable(this.k0.c) : null, -1L, null, qh7Var, 1);
            } else {
                i = 2;
                photoBackgroundDrawable = photoBackgroundDrawable2;
                f = 1.0f;
                this.d0 = 1;
                this.J.setTitle(uo6.M0(2131751330, null));
                File file = new File(qh7Var.k.attachPath);
                if (file.exists()) {
                    i(file);
                } else {
                    boolean P3 = qh7Var.P3();
                    int i4 = this.a;
                    if (P3) {
                        mk4.I(i4);
                        P = mk4.M(I0, null, true, true);
                    } else {
                        mk4.I(i4);
                        P = mk4.P(qh7Var.k, false, true);
                    }
                    File file2 = new File(P.getAbsolutePath() + ".enc");
                    if (file2.exists()) {
                        P = file2;
                    }
                    i(P);
                }
                this.N = true;
                this.W.setVisibility(0);
                imageReceiver.b0(null, null, this.k0 != null ? new BitmapDrawable(this.k0.c) : null, -1L, null, qh7Var, 2);
            }
        } else {
            i = 2;
            photoBackgroundDrawable = photoBackgroundDrawable2;
            f = 1.0f;
            this.J.setTitle(uo6.M0(2131751331, null));
            TLRPC.PhotoSize y = mk4.y(qh7Var.p0, cn.b1(false), false, null, false);
            imageReceiver.b0(tz5.f(y, qh7Var.n0), null, this.k0 != null ? new BitmapDrawable(this.k0.c) : null, -1L, null, qh7Var, 2);
            if (y != null) {
                this.Q = y.w;
                this.R = y.h;
            }
        }
        k(qh7Var, "", false);
        k(qh7Var, qh7Var.z, true);
        n(true, false);
        l(false, false);
        this.Y.a(true, true);
        boolean z3 = this.s1;
        ifa ifaVar = this.n;
        if (z3) {
            ifaVar.e = true;
            TextPaint textPaint = ifaVar.r;
            textPaint.setTextSize(cn.M(13.0f));
            textPaint.setTypeface(cn.r1("fonts/num.otf"));
            textPaint.setColor(-1);
            StaticLayout staticLayout = new StaticLayout("1", textPaint, 999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            ifaVar.s = staticLayout;
            ifaVar.w = staticLayout.getLineCount() > 0 ? ifaVar.s.getLineWidth(0) : 0.0f;
            ifaVar.x = ifaVar.s.getHeight();
            ifaVar.invalidate();
            this.n.setOnClickListener(new uy8(this, (byte) 25));
        } else {
            ifaVar.setOnClickListener(null);
        }
        try {
            if (this.d.getParent() != null) {
                ((WindowManager) this.b.getSystemService("window")).removeView(this.d);
            }
            z = true;
        } catch (Exception e) {
            z = true;
            rk4.g(e, true);
        }
        ((WindowManager) this.b.getSystemService("window")).addView(this.d, this.c);
        this.n.invalidate();
        this.s = z;
        Window window = this.b.getWindow();
        this.q1 = cn.Q0(window);
        cn.l3(this.b, false);
        cn.n3(this.d, false);
        Activity activity = this.b;
        if (activity instanceof LaunchActivity) {
            this.p1 = Build.VERSION.SDK_INT >= 26 ? ((LaunchActivity) activity).getWindow().getNavigationBarColor() : 0;
            ((LaunchActivity) this.b).z(-16777216);
        } else {
            this.p1 = window.getNavigationBarColor();
            Activity activity2 = this.b;
            if (activity2 != null) {
                cn.t3(activity2.getWindow(), -16777216, true, null);
            }
        }
        AnimatorSet animatorSet = new AnimatorSet();
        this.M0 = animatorSet;
        p40 p40Var = this.J;
        Property property = View.ALPHA;
        float[] fArr = new float[i];
        // fill-array-data instruction
        fArr[0] = 0.0f;
        fArr[1] = 1.0f;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(p40Var, (Property<p40, Float>) property, fArr);
        float[] fArr2 = new float[i];
        // fill-array-data instruction
        fArr2[0] = 0.0f;
        fArr2[1] = 1.0f;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.c0, (Property<gs8, Float>) property, fArr2);
        float[] fArr3 = new float[i];
        // fill-array-data instruction
        fArr3[0] = 0.0f;
        fArr3[1] = 1.0f;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.r, (Property<ss5, Float>) property, fArr3);
        ObjectAnimator ofInt = ObjectAnimator.ofInt(photoBackgroundDrawable, up.d, 0, v28.d4);
        float[] fArr4 = new float[i];
        // fill-array-data instruction
        fArr4[0] = 0.0f;
        fArr4[1] = 1.0f;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this, this.x1, fArr4);
        jfa jfaVar = this.W;
        int i5 = i;
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(jfaVar, jfaVar.n, f);
        jfa jfaVar2 = this.W;
        if (!this.N) {
            f = 0.0f;
        }
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(jfaVar2, (Property<jfa, Float>) property, f);
        Animator[] animatorArr = new Animator[7];
        animatorArr[0] = ofFloat;
        animatorArr[1] = ofFloat2;
        animatorArr[i5] = ofFloat3;
        animatorArr[3] = ofInt;
        animatorArr[4] = ofFloat4;
        animatorArr[5] = ofFloat5;
        animatorArr[6] = ofFloat6;
        animatorSet.playTogether(animatorArr);
        this.o0 = (byte) 3;
        this.q0 = new ig9((Object) this, (Object) fp1Var, (Object) qh7Var, (byte) 23);
        this.M0.setDuration(250L);
        this.M0.addListener(new hfa(this, (byte) 0));
        this.p0 = System.currentTimeMillis();
        if (xwa.o() == 0) {
            this.e.setLayerType(i5, null);
        }
        this.M0.setInterpolator(new DecelerateInterpolator());
        photoBackgroundDrawable.b = 0;
        photoBackgroundDrawable.a = new qy9(this, M, (byte) 24);
        this.M0.start();
    }

    public final void i(File file) {
        if (this.b == null) {
            return;
        }
        j();
        boolean z = false;
        if (this.y == null) {
            iz izVar = new iz(this.b);
            this.x = izVar;
            izVar.setVisibility(0);
            this.e.addView(this.x, 0, eff.e(-1, -1, 17));
            TextureView textureView = new TextureView(this.b);
            this.y = textureView;
            textureView.setOpaque(false);
            this.x.addView(this.y, eff.e(-1, -1, 17));
        }
        this.e0 = false;
        this.f0 = false;
        this.y.setAlpha(1.0f);
        yr8 yr8Var = this.H;
        byte b = 1;
        if (yr8Var == null) {
            yr8 yr8Var2 = new yr8(this, b);
            this.H = yr8Var2;
            yr8Var2.z0(this.y);
            yr8Var = this.H;
            yr8Var.N = new at4(this, file, z, (byte) 27);
        }
        yr8Var.i0(Uri.fromFile(file), "other");
        this.H.t0(true);
        this.Y.a(true, true);
    }

    public final void j() {
        yr8 yr8Var = this.H;
        if (yr8Var != null) {
            this.d0 = 0;
            yr8Var.l0();
            this.H = null;
        }
        try {
            Activity activity = this.b;
            if (activity != null) {
                activity.getWindow().clearFlags(128);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        iz izVar = this.x;
        if (izVar != null) {
            this.e.removeView(izVar);
            this.x = null;
        }
        if (this.y != null) {
            this.y = null;
        }
        this.I = false;
    }

    public final void k(qh7 qh7Var, CharSequence charSequence, boolean z) {
        boolean z2;
        CharSequence cloneSpans = co.cloneSpans(charSequence, 3);
        if (this.c0 == null) {
            FrameLayout frameLayout = new FrameLayout(this.e.getContext());
            this.Z = frameLayout;
            this.b0.setContainer(frameLayout);
            gs8 gs8Var = new gs8(this, this.e.getContext(), this.b0, this.Z, (byte) 1);
            this.c0 = gs8Var;
            this.b0.setScrollView(gs8Var);
            this.Z.setClipChildren(false);
            this.c0.addView(this.Z, new ViewGroup.LayoutParams(-1, -2));
            this.e.addView(this.c0, eff.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
            this.a0.m(this.e.getContext()).bringToFront();
        }
        boolean z3 = true;
        if (this.b0.getParent() != this.Z) {
            this.b0.setMeasureAllChildren(true);
            this.Z.addView(this.b0, -1, -2);
        }
        boolean isEmpty = TextUtils.isEmpty(cloneSpans);
        boolean isEmpty2 = TextUtils.isEmpty(this.b0.getCurrentView().getText());
        us8 us8Var = this.b0;
        TextView nextView = z ? us8Var.getNextView() : us8Var.getCurrentView();
        int maxLines = nextView.getMaxLines();
        if (maxLines == 1) {
            this.b0.getCurrentView().setSingleLine(false);
            this.b0.getNextView().setSingleLine(false);
        }
        if (maxLines != Integer.MAX_VALUE) {
            this.b0.getCurrentView().setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
            this.b0.getNextView().setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
            this.b0.getCurrentView().setEllipsize(null);
            this.b0.getNextView().setEllipsize(null);
        }
        nextView.setScrollX(0);
        gs8 gs8Var2 = this.c0;
        gs8Var2.o0 = false;
        if (z) {
            TransitionManager.endTransitions(gs8Var2);
            TransitionSet duration = new TransitionSet().addTransition(new ffa(this, isEmpty2, isEmpty, (byte) 1)).addTransition(new ffa(this, isEmpty2, isEmpty, (byte) 0)).setDuration(200L);
            if (!isEmpty2) {
                this.c0.o0 = true;
                duration.addTransition(new js8(this, (byte) 2));
            } else if (!isEmpty) {
                duration.addTarget((View) this.b0);
            }
            TransitionManager.beginDelayedTransition(this.c0, duration);
            z2 = true;
        } else {
            this.b0.getCurrentView().setText((CharSequence) null);
            gs8 gs8Var3 = this.c0;
            if (gs8Var3 != null) {
                gs8Var3.scrollTo(0, 0);
            }
            z2 = false;
        }
        if (isEmpty) {
            this.b0.a(null, z, false);
            this.b0.getCurrentView().setTextColor(-1);
            us8 us8Var2 = this.b0;
            if (z2 && !isEmpty2) {
                z3 = false;
            }
            us8Var2.b(4, z3);
            this.b0.setTag(null);
        } else {
            d7c.M();
            TLRPC.Message message = qh7Var.k;
            if (message == null || message.translatedText == null || !TextUtils.equals(message.translatedToLanguage, onc.D0())) {
                if (qh7Var.k.entities.isEmpty()) {
                    cloneSpans = s24.m(new SpannableStringBuilder(cloneSpans), nextView.getPaint().getFontMetricsInt(), false, null, 0);
                } else {
                    SpannableString spannableString = new SpannableString(cloneSpans);
                    qh7Var.c(spannableString, true, false);
                    if (qh7.X4(qh7Var.k)) {
                        qh7.h(qh7Var.a4(), spannableString, false, 3, (int) qh7Var.P0(), false);
                    }
                    cloneSpans = s24.m(spannableString, nextView.getPaint().getFontMetricsInt(), false, null, 0);
                }
            }
            this.b0.setTag(cloneSpans);
            try {
                this.b0.a(cloneSpans, z, false);
                gs8 gs8Var4 = this.c0;
                if (gs8Var4 != null) {
                    gs8Var4.H(gs8Var4.getWidth(), gs8Var4.getHeight());
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
            nextView.setScrollY(0);
            nextView.setTextColor(-1);
            this.b0.setVisibility(this.m0 ? 0 : 4);
        }
        if (this.b0.getCurrentView() instanceof ts8) {
            ((ts8) this.b0.getCurrentView()).setLoading(false);
        }
    }

    public final void l(boolean z, boolean z2) {
        boolean z3 = this.N && z;
        if (this.o1 == z3 && z2) {
            return;
        }
        this.o1 = z3;
        this.X.animate().cancel();
        ImageView imageView = this.X;
        if (z2) {
            imageView.animate().scaleX(z3 ? 1.0f : 0.6f).scaleY(z3 ? 1.0f : 0.6f).alpha(z3 ? 1.0f : 0.0f).setDuration(340L).setInterpolator(k93.h).start();
            return;
        }
        imageView.setScaleX(z3 ? 1.0f : 0.6f);
        this.X.setScaleY(z3 ? 1.0f : 0.6f);
        this.X.setAlpha(z3 ? 1.0f : 0.0f);
    }

    public final void m() {
        this.r.r(true);
        String M0 = uo6.M0(this.N ? 2131743026 : 2131746827, null);
        ss5 ss5Var = this.r;
        ss5Var.h = ss5.a(M0, ss5Var.getTextPaint());
        this.r.v(M0);
        this.r.o(12.0f, 7.0f, 11.0f, 7.0f);
        ss5 ss5Var2 = this.r;
        ss5Var2.getClass();
        ss5Var2.i0 = cn.M(2.0f);
        ss5 ss5Var3 = this.r;
        ss5Var3.getClass();
        ss5Var3.h0 = 0.0f;
        ss5Var3.m();
        this.r.y();
        cq7.g1().edit().putInt("viewoncehint", cq7.g1().getInt("viewoncehint", 0) + 1).commit();
    }

    public final void n(boolean z, boolean z2) {
        cfa cfaVar = this.t1;
        cn.r(cfaVar);
        if (z && this.N) {
            cn.h3(cfaVar, 3000L);
        }
        if (z) {
            this.J.setVisibility(0);
        }
        this.J.setEnabled(z);
        this.m0 = z;
        l(z, z2);
        if (!z2) {
            this.J.setAlpha(z ? 1.0f : 0.0f);
            this.c0.setAlpha(z ? 1.0f : 0.0f);
            this.V.setAlpha(z ? 1.0f : 0.0f);
            this.f.setAlpha(z ? 1.0f : 0.0f);
            if (z) {
                return;
            }
            this.J.setVisibility(8);
            this.c0.scrollTo(0, 0);
            return;
        }
        ArrayList arrayList = new ArrayList();
        p40 p40Var = this.J;
        Property property = View.ALPHA;
        byte b = 1;
        arrayList.add(ObjectAnimator.ofFloat(p40Var, (Property<p40, Float>) property, z ? 1.0f : 0.0f));
        jfa jfaVar = this.W;
        arrayList.add(ObjectAnimator.ofFloat(jfaVar, jfaVar.n, z ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.c0, (Property<gs8, Float>) property, z ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.V, (Property<View, Float>) property, z ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f, (Property<View, Float>) property, z ? 1.0f : 0.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        this.K = animatorSet;
        animatorSet.playTogether(arrayList);
        if (!z) {
            this.K.addListener(new hfa(this, b));
        }
        this.K.setDuration(200L);
        this.K.start();
    }

    public final void o(float f) {
        ImageReceiver imageReceiver = this.h;
        int width = ((int) ((imageReceiver.Q0 * f) - this.e.getWidth())) / 2;
        int height = ((int) ((imageReceiver.R0 * f) - this.e.getHeight())) / 2;
        if (width > 0) {
            this.X0 = -width;
            this.Y0 = width;
        } else {
            this.Y0 = 0.0f;
            this.X0 = 0.0f;
        }
        if (height > 0) {
            this.Z0 = -height;
            this.a1 = height;
        } else {
            this.a1 = 0.0f;
            this.Z0 = 0.0f;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x007d, code lost:
    
        if (r0 > r1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008a, code lost:
    
        if (r8 > r1) goto L23;
     */
    @Override // android.view.GestureDetector.OnDoubleTapListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        float f = this.A0;
        if ((f == 1.0f && (this.z0 != 0.0f || this.y0 != 0.0f)) || this.L0 != 0 || this.o0 != 0) {
            return false;
        }
        if (f == 1.0f) {
            float x = bxb.x(3.0f, this.A0, (motionEvent.getX() - (this.e.getWidth() / 2)) - this.y0, motionEvent.getX() - (this.e.getWidth() / 2));
            float x2 = bxb.x(3.0f, this.A0, (motionEvent.getY() - (this.e.getHeight() / 2)) - this.z0, motionEvent.getY() - (this.e.getHeight() / 2));
            o(3.0f);
            float f2 = this.X0;
            if (x >= f2) {
                f2 = this.Y0;
            }
            x = f2;
            float f3 = this.Z0;
            if (x2 >= f3) {
                f3 = this.a1;
            }
            x2 = f3;
            a(3.0f, x, x2, true);
        } else {
            a(1.0f, 0.0f, 0.0f, true);
        }
        this.d1 = true;
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (this.A0 == 1.0f) {
            return false;
        }
        this.i1.a();
        this.i1.c(Math.round(this.y0), Math.round(this.z0), Math.round(f), Math.round(f2), (int) this.X0, (int) this.Y0, (int) this.Z0, (int) this.a1);
        this.e.postInvalidate();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        if (this.h1) {
            return false;
        }
        if (this.H == null || !this.m0 || motionEvent.getX() < this.X.getX() || motionEvent.getY() < this.X.getY() || motionEvent.getX() > this.X.getX() + this.X.getMeasuredWidth() || motionEvent.getX() > this.X.getX() + this.X.getMeasuredWidth()) {
            n(!this.m0, true);
            return true;
        }
        this.H.t0(!r5.d.s());
        if (this.H.d.s()) {
            n(true, true);
            return true;
        }
        l(true, true);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    public void setAnimationValue(float f) {
        this.animationValue = f;
        this.e.invalidate();
    }

    public void setVideoCrossfadeAlpha(float f) {
        this.g0 = f;
        this.e.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public class PhotoBackgroundDrawable extends ColorDrawable {
        public qy9 a;
        public int b;

        public PhotoBackgroundDrawable() {
            super(-16777216);
        }

        @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            qy9 qy9Var;
            super.draw(canvas);
            if (getAlpha() != 0) {
                if (this.b != 2 || (qy9Var = this.a) == null) {
                    invalidateSelf();
                } else {
                    qy9Var.run();
                    this.a = null;
                }
                this.b++;
            }
        }

        @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            SecretMediaViewer secretMediaViewer = SecretMediaViewer.this;
            gf6 gf6Var = secretMediaViewer.n1;
            if (gf6Var != null) {
                gf6Var.b(secretMediaViewer.l0 && i == 255);
            }
            super.setAlpha(i);
        }

        @Override // android.graphics.drawable.Drawable
        public final void setBounds(Rect rect) {
            rect.bottom += cn.n;
            super.setBounds(rect);
        }

        @Override // android.graphics.drawable.Drawable
        public final void setBounds(int i, int i2, int i3, int i4) {
            super.setBounds(i, i2, i3, i4 + cn.n);
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
