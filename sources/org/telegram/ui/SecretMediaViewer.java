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
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class SecretMediaViewer implements nu7, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener {
    public static volatile SecretMediaViewer w1;
    public float A0;
    public float B0;
    public float C0;
    public float D0;
    public oj8 E;
    public float E0;
    public boolean F;
    public float F0;
    public e30 G;
    public int[] G0;
    public AnimatorSet H;
    public boolean H0;
    public boolean I;
    public long I0;
    public boolean J;
    public AnimatorSet J0;
    public boolean K;
    public GestureDetector K0;
    public boolean L;
    public au1 M;
    public float M0;
    public int N;
    public int O;
    public float O0;
    public boc P;
    public float P0;
    public ly8 Q;
    public float Q0;
    public kua R;
    public float R0;
    public View S;
    public float S0;
    public t5a T;
    public float T0;
    public ImageView U;
    public float U0;
    public dn8 V;
    public float V0;
    public FrameLayout W;
    public float W0;
    public wi8 X;
    public float X0;
    public lk8 Y;
    public boolean Y0;
    public wj8 Z;
    public boolean Z0;
    public int a;
    public int a0;
    public boolean a1;
    private float animationValue;
    public Activity b;
    public boolean b0;
    public boolean b1;
    public WindowManager.LayoutParams c;
    public boolean c0;
    public u76 d;
    public float d0;
    public boolean d1;
    public f6a e;
    public long e0;
    public boolean e1;
    public View f;
    public WindowInsets f0;
    public r2a f1;
    public ca7 g0;
    public boolean g1;
    public ys5 h0;
    public boolean i0;
    public v76 k1;
    public byte l0;
    public boolean l1;
    public long m0;
    public int m1;
    public s5a n;
    public Runnable n0;
    public boolean n1;
    public boolean o0;
    public Runnable o1;
    public float p0;
    public boolean p1;
    public float q0;
    public xl5 r;
    public float r0;
    public float[] r1;
    public boolean s;
    public float s0;
    public float t0;
    public float u0;
    public float v0;
    public boolean v1;
    public long w;
    public float w0;
    public fy x;
    public TextureView y;
    public float y0;
    public float z0;
    public final ImageReceiver h = new ImageReceiver(null);
    public boolean j0 = true;
    public final PhotoBackgroundDrawable k0 = new PhotoBackgroundDrawable();
    public float x0 = 1.0f;
    public final DecelerateInterpolator L0 = new DecelerateInterpolator(1.5f);
    public float N0 = 1.0f;
    public boolean c1 = true;
    public final m5a h1 = new m5a(this, 2);
    public final int[] i1 = new int[2];
    public final int[] j1 = new int[2];
    public final m5a q1 = new m5a(this, 3);
    private Path s1 = new Path();
    public final on t1 = new on("videoCrossfadeAlpha", 14);
    public final on u1 = new on("animationValue", 15);

    public static SecretMediaViewer d() {
        SecretMediaViewer secretMediaViewer;
        SecretMediaViewer secretMediaViewer2 = w1;
        if (secretMediaViewer2 != null) {
            return secretMediaViewer2;
        }
        synchronized (PhotoViewer.class) {
            secretMediaViewer = w1;
            if (secretMediaViewer == null) {
                secretMediaViewer = new SecretMediaViewer();
                w1 = secretMediaViewer;
            }
        }
        return secretMediaViewer;
    }

    public static boolean e() {
        return w1 != null;
    }

    public final void a(float f, float f2, float f3, boolean z) {
        if (this.x0 == f && this.v0 == f2 && this.w0 == f3) {
            return;
        }
        this.d1 = z;
        this.A0 = f;
        this.y0 = f2;
        this.z0 = f3;
        this.I0 = System.currentTimeMillis();
        AnimatorSet animatorSet = new AnimatorSet();
        this.J0 = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, "animationValue", 0.0f, 1.0f));
        this.J0.setInterpolator(this.L0);
        this.J0.setDuration(250L);
        this.J0.addListener(new r5a(this, (byte) 3));
        this.J0.start();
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
        float f = this.v0;
        float f2 = this.w0;
        o(this.x0);
        float f3 = this.v0;
        float f4 = this.U0;
        if (f3 >= f4) {
            f4 = this.V0;
        }
        f = f4;
        float f5 = this.w0;
        float f6 = this.W0;
        if (f5 >= f6) {
            f6 = this.X0;
        }
        f2 = f6;
        a(this.x0, f, f2, z);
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
        vk8 vk8Var;
        oj8 oj8Var;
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
        if (this.b != null && this.i0) {
            if (this.l0 != 0 && Math.abs(this.m0 - System.currentTimeMillis()) >= 500) {
                Runnable runnable3 = this.n0;
                if (runnable3 != null) {
                    runnable3.run();
                    this.n0 = null;
                }
                this.l0 = (byte) 0;
            }
            if (this.l0 == 0 && (!this.p1 || !z2)) {
                Activity activity = this.b;
                byte b2 = 1;
                if (activity != null) {
                    am.k3(activity, this.n1);
                    Activity activity2 = this.b;
                    int i2 = this.m1;
                    if (activity2 != null) {
                        am.s3(activity2.getWindow(), i2, true, null);
                    }
                    Activity activity3 = this.b;
                    boolean z4 = activity3 instanceof LaunchActivity;
                    int i3 = this.m1;
                    if (z4) {
                        ((LaunchActivity) activity3).z(i3);
                    } else if (activity3 != null) {
                        am.s3(activity3.getWindow(), i3, true, null);
                    }
                }
                v76 v76Var = this.k1;
                if (v76Var != null) {
                    v76Var.a();
                    this.k1 = null;
                }
                ru7.f(this.a).n(this, ru7.v);
                ru7.f(this.a).n(this, ru7.n0);
                ru7.f(this.a).n(this, ru7.k0);
                this.j0 = false;
                System.currentTimeMillis();
                au1 au1Var = this.M;
                if (au1Var != null) {
                    ca7 ca7Var = this.g0;
                    TLRPC.MessageMedia messageMedia = ca7Var.k.media;
                    if (!(messageMedia.photo instanceof TLRPC.TL_photoEmpty) && !(messageMedia.document instanceof TLRPC.TL_documentEmpty)) {
                        vk8Var = au1Var.M(ca7Var, null, 0, true, false);
                        oj8Var = this.E;
                        if (oj8Var != null) {
                            oj8Var.f0();
                        }
                        PhotoBackgroundDrawable photoBackgroundDrawable = this.k0;
                        if (z) {
                            l(false, true);
                            AnimatorSet animatorSet = new AnimatorSet();
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.e, (Property<f6a, Float>) View.SCALE_X, 0.9f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.e, (Property<f6a, Float>) View.SCALE_Y, 0.9f);
                            ObjectAnimator ofInt = ObjectAnimator.ofInt(photoBackgroundDrawable, so.d, 0);
                            e30 e30Var = this.G;
                            Property property = View.ALPHA;
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(e30Var, (Property<e30, Float>) property, 0.0f);
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.Z, (Property<wj8, Float>) property, 0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.f, (Property<View, Float>) property, 0.0f);
                            t5a t5aVar = this.T;
                            animatorSet.playTogether(ofFloat, ofFloat2, ofInt, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(t5aVar, t5aVar.n, 0.0f), ObjectAnimator.ofFloat(this.T, (Property<t5a, Float>) property, 0.0f));
                            this.l0 = (byte) 2;
                            this.n0 = new m5a(this, vk8Var, b2);
                            animatorSet.setDuration(200L);
                            animatorSet.addListener(new r5a(this, (byte) 2));
                            this.m0 = System.currentTimeMillis();
                            runnable = null;
                            this.e.setLayerType(2, null);
                            animatorSet.start();
                        } else {
                            this.l0 = (byte) 3;
                            this.e.invalidate();
                            this.J0 = new AnimatorSet();
                            if (vk8Var != null) {
                                ImageReceiver imageReceiver = vk8Var.a;
                                Drawable drawable = imageReceiver.b0;
                                c2 = 7;
                                if (drawable instanceof BitmapDrawable) {
                                    bitmap = ((BitmapDrawable) drawable).getBitmap();
                                } else {
                                    Drawable drawable2 = imageReceiver.n0;
                                    bitmap = drawable2 instanceof BitmapDrawable ? ((BitmapDrawable) drawable2).getBitmap() : null;
                                }
                                if (bitmap == null || z2 || this.o1 != null) {
                                    c = 3;
                                } else {
                                    vk8Var.a.v0(false, true);
                                    RectF rectF = vk8Var.a.Q0;
                                    float f = rectF.right - rectF.left;
                                    c3 = 6;
                                    float f2 = rectF.bottom - rectF.top;
                                    Point point = am.q;
                                    c4 = 5;
                                    c5 = 4;
                                    c = 3;
                                    this.A0 = Math.max(f / point.x, f2 / (point.y + am.m));
                                    float f3 = vk8Var.b;
                                    float f4 = rectF.left;
                                    this.y0 = ((f / 2.0f) + (f3 + f4)) - (r8 / 2);
                                    this.z0 = ((f2 / 2.0f) + (vk8Var.c + rectF.top)) - (r7 / 2);
                                    this.F0 = Math.abs(f4 - vk8Var.a.L0);
                                    int abs = (int) Math.abs(rectF.top - vk8Var.a.M0);
                                    vk8Var.d.getLocationInWindow(new int[2]);
                                    float f5 = (r8[1] - (vk8Var.c + rectF.top)) + vk8Var.j;
                                    this.B0 = f5;
                                    float f6 = abs;
                                    this.B0 = Math.max(0.0f, Math.max(f5, f6));
                                    float height = (((vk8Var.c + rectF.top) + ((int) f2)) - (vk8Var.d.getHeight() + r8[1])) + vk8Var.i;
                                    this.C0 = height;
                                    this.C0 = Math.max(0.0f, Math.max(height, f6));
                                    this.D0 = 0.0f;
                                    this.D0 = Math.max(0.0f, Math.max(0.0f, f6));
                                    this.E0 = 0.0f;
                                    this.E0 = Math.max(0.0f, Math.max(0.0f, f6));
                                    this.I0 = System.currentTimeMillis();
                                    this.d1 = true;
                                    this.H0 = false;
                                    l(false, true);
                                    z3 = this.K;
                                    on onVar = this.u1;
                                    if (z3) {
                                        b = 0;
                                        ImageReceiver imageReceiver2 = this.h;
                                        imageReceiver2.m1 = true;
                                        AnimatorSet animatorSet2 = this.J0;
                                        ObjectAnimator ofInt2 = ObjectAnimator.ofInt(photoBackgroundDrawable, so.d, 0);
                                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this, onVar, 0.0f, 1.0f);
                                        e30 e30Var2 = this.G;
                                        Property property2 = View.ALPHA;
                                        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(e30Var2, (Property<e30, Float>) property2, 0.0f);
                                        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.Z, (Property<wj8, Float>) property2, 0.0f);
                                        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.f, (Property<View, Float>) property2, 0.0f);
                                        t5a t5aVar2 = this.T;
                                        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(t5aVar2, t5aVar2.n, 0.0f);
                                        ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(this.T, (Property<t5a, Float>) property2, 0.0f);
                                        i = 2;
                                        ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(this.r, (Property<xl5, Float>) property2, 0.0f);
                                        ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(imageReceiver2, so.c, 0.0f);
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
                                        this.c0 = false;
                                        this.b0 = false;
                                        AnimatorSet animatorSet3 = this.J0;
                                        ObjectAnimator ofInt3 = ObjectAnimator.ofInt(photoBackgroundDrawable, so.d, 0);
                                        ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(this, onVar, 0.0f, 1.0f);
                                        e30 e30Var3 = this.G;
                                        Property property3 = View.ALPHA;
                                        ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(e30Var3, (Property<e30, Float>) property3, 0.0f);
                                        ObjectAnimator ofFloat16 = ObjectAnimator.ofFloat(this.Z, (Property<wj8, Float>) property3, 0.0f);
                                        ObjectAnimator ofFloat17 = ObjectAnimator.ofFloat(this.f, (Property<View, Float>) property3, 0.0f);
                                        t5a t5aVar3 = this.T;
                                        ObjectAnimator ofFloat18 = ObjectAnimator.ofFloat(t5aVar3, t5aVar3.n, 0.0f);
                                        ObjectAnimator ofFloat19 = ObjectAnimator.ofFloat(this.T, (Property<t5a, Float>) property3, 0.0f);
                                        b = 0;
                                        ObjectAnimator ofFloat20 = ObjectAnimator.ofFloat(this.r, (Property<xl5, Float>) property3, 0.0f);
                                        ObjectAnimator ofFloat21 = ObjectAnimator.ofFloat(this, this.t1, 0.0f);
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
                                    this.n0 = new m5a(this, vk8Var, b);
                                    this.J0.setInterpolator(new DecelerateInterpolator());
                                    this.J0.setDuration(250L);
                                    this.J0.addListener(new hj8((Object) this, (Object) vk8Var, (byte) 14));
                                    this.m0 = System.currentTimeMillis();
                                    this.e.setLayerType(i, null);
                                    this.J0.start();
                                    runnable = null;
                                }
                            } else {
                                c = 3;
                                c2 = 7;
                            }
                            c3 = 6;
                            c4 = 5;
                            c5 = 4;
                            int i4 = am.q.y + am.m;
                            if (this.w0 < 0.0f) {
                                i4 = -i4;
                            }
                            this.z0 = i4;
                            this.H0 = false;
                            l(false, true);
                            z3 = this.K;
                            on onVar2 = this.u1;
                            if (z3) {
                            }
                            this.n0 = new m5a(this, vk8Var, b);
                            this.J0.setInterpolator(new DecelerateInterpolator());
                            this.J0.setDuration(250L);
                            this.J0.addListener(new hj8((Object) this, (Object) vk8Var, (byte) 14));
                            this.m0 = System.currentTimeMillis();
                            this.e.setLayerType(i, null);
                            this.J0.start();
                            runnable = null;
                        }
                        runnable2 = this.o1;
                        if (runnable2 != null) {
                            runnable2.run();
                            this.o1 = runnable;
                        }
                        return true;
                    }
                }
                vk8Var = null;
                oj8Var = this.E;
                if (oj8Var != null) {
                }
                PhotoBackgroundDrawable photoBackgroundDrawable2 = this.k0;
                if (z) {
                }
                runnable2 = this.o1;
                if (runnable2 != null) {
                }
                return true;
            }
        }
        return false;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.v) {
            if (((Boolean) objArr[2]).booleanValue() || this.g0 == null || ((Long) objArr[1]).longValue() != 0 || !((ArrayList) objArr[0]).contains(Integer.valueOf(this.g0.f1()))) {
                return;
            }
            if (this.K && !this.I) {
                this.J = true;
                return;
            } else {
                if (c(true, true)) {
                    return;
                }
                this.g1 = true;
                return;
            }
        }
        if (i != ru7.k0) {
            if (i == ru7.n0) {
                if (this.g0.f1() == ((TLRPC.Message) objArr[0]).id) {
                    if (this.K && !this.I) {
                        this.J = true;
                        return;
                    } else {
                        if (c(true, true)) {
                            return;
                        }
                        this.g1 = true;
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (this.g0 == null || this.n == null || ((Long) objArr[0]).longValue() != this.w) {
            return;
        }
        SparseArray sparseArray = (SparseArray) objArr[1];
        for (int i3 = 0; i3 < sparseArray.size(); i3++) {
            int keyAt = sparseArray.keyAt(i3);
            ArrayList arrayList = (ArrayList) sparseArray.get(keyAt);
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                if (this.g0.f1() == ((Integer) arrayList.get(i4)).intValue()) {
                    this.g0.k.destroyTime = keyAt;
                    this.n.invalidate();
                    return;
                }
            }
        }
    }

    public final /* synthetic */ WindowInsets f(WindowInsets windowInsets) {
        WindowInsets windowInsets2 = this.f0;
        this.f0 = windowInsets;
        if (windowInsets2 == null || !windowInsets2.toString().equals(windowInsets.toString())) {
            this.d.requestLayout();
        }
        return Build.VERSION.SDK_INT >= 30 ? WindowInsets.CONSUMED : windowInsets.consumeSystemWindowInsets();
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0289  */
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
        int q;
        int o;
        int i;
        float f15;
        float f16;
        int i2;
        if (this.i0) {
            if (this.J0 != null) {
                r2a r2aVar = this.f1;
                if (!r2aVar.q) {
                    r2aVar.a();
                }
                float f17 = this.x0;
                float f18 = this.A0;
                float f19 = this.animationValue;
                f4 = ((f18 - f17) * f19) + f17;
                float f20 = this.w0;
                f5 = ah4.A(this.z0, f20, f19, f20);
                float f21 = this.v0;
                f6 = ah4.A(this.y0, f21, f19, f21);
                float f22 = this.q0;
                f7 = ah4.A(this.B0, f22, f19, f22);
                float f23 = this.r0;
                f8 = ah4.A(this.C0, f23, f19, f23);
                float f24 = this.s0;
                f = -1.0f;
                f9 = ah4.A(this.D0, f24, f19, f24);
                float f25 = this.t0;
                f2 = 1.0f;
                f10 = ah4.A(this.E0, f25, f19, f25);
                float f26 = this.u0;
                f3 = 0.0f;
                f11 = ah4.A(this.F0, f26, f19, f26);
                f12 = (f18 == 1.0f && f17 == 1.0f && f21 == 0.0f) ? f5 : -1.0f;
                this.e.invalidate();
            } else {
                f = -1.0f;
                f2 = 1.0f;
                f3 = 0.0f;
                if (this.I0 != 0) {
                    this.v0 = this.y0;
                    this.w0 = this.z0;
                    this.r0 = this.C0;
                    this.q0 = this.B0;
                    this.s0 = this.D0;
                    this.t0 = this.E0;
                    this.u0 = this.F0;
                    float f27 = this.A0;
                    this.x0 = f27;
                    this.I0 = 0L;
                    o(f27);
                    this.d1 = false;
                }
                r2a r2aVar2 = this.f1;
                if (!r2aVar2.q && r2aVar2.b()) {
                    r2a r2aVar3 = this.f1;
                    float f28 = r2aVar3.b;
                    if (f28 < this.V0 && f28 > this.U0) {
                        this.v0 = r2aVar3.j;
                    }
                    float f29 = r2aVar3.c;
                    if (f29 < this.X0 && f29 > this.W0) {
                        this.w0 = r2aVar3.k;
                    }
                    this.e.invalidate();
                }
                f4 = this.x0;
                f5 = this.w0;
                f6 = this.v0;
                f7 = this.q0;
                f8 = this.r0;
                f9 = this.s0;
                f10 = this.t0;
                f11 = this.u0;
                f12 = !this.Z0 ? f5 : -1.0f;
            }
            if (this.G0 != null) {
                int i3 = 8;
                if (this.r1 == null) {
                    this.r1 = new float[8];
                }
                boolean z3 = this.H0;
                float f30 = this.animationValue;
                if (!z3) {
                    f30 = f2 - f30;
                }
                int i4 = 0;
                z = true;
                while (i4 < i3) {
                    float[] fArr = this.r1;
                    float f31 = f3;
                    float U1 = am.U1(this.G0[i4 / 2] * 2.0f, f31, f30);
                    fArr[i4 + 1] = U1;
                    fArr[i4] = U1;
                    if (this.r1[i4] > f31) {
                        z = false;
                    }
                    i4 += 2;
                    i3 = 8;
                    f3 = 0.0f;
                }
            } else {
                z = true;
            }
            if (this.l0 != 3) {
                float f32 = this.x0;
                PhotoBackgroundDrawable photoBackgroundDrawable = this.k0;
                if (f32 != f2 || f12 == f || this.d1) {
                    photoBackgroundDrawable.setAlpha(ru7.d4);
                } else {
                    float height = this.e.getHeight() / 4.0f;
                    photoBackgroundDrawable.setAlpha((int) Math.max(127.0f, (f2 - (Math.min(Math.abs(f12), height) / height)) * 255.0f));
                }
                if (!this.d1) {
                    float f33 = this.V0;
                    if (f6 > f33) {
                        float width = (f6 - f33) / canvas.getWidth();
                        float f34 = f2;
                        float min = Math.min(f34, width);
                        f14 = min * 0.3f;
                        f13 = f34 - min;
                        f6 = this.V0;
                        fy fyVar = this.x;
                        z2 = fyVar == null && fyVar.getVisibility() == 0;
                        canvas.save();
                        float f35 = f4 - f14;
                        canvas.translate((this.e.getWidth() / 2) + f6, (this.e.getHeight() / 2) + f5);
                        canvas.scale(f35, f35);
                        ImageReceiver imageReceiver = this.h;
                        q = imageReceiver.q();
                        o = imageReceiver.o();
                        i = this.N;
                        if (i != 0 && (i2 = this.O) != 0) {
                            q = i;
                            o = i2;
                        }
                        if (z2 && this.b0 && Math.abs((q / o) - (this.y.getMeasuredWidth() / this.y.getMeasuredHeight())) > 0.01f) {
                            q = this.y.getMeasuredWidth();
                            o = this.y.getMeasuredHeight();
                        }
                        float f36 = o;
                        float f37 = q;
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
                            this.s1.reset();
                            RectF rectF = am.P;
                            rectF.set(f39, (f9 / f35) + f16, f40, f41 - (f10 / f35));
                            this.s1.addRoundRect(rectF, this.r1, Path.Direction.CW);
                            canvas.clipPath(this.s1);
                        }
                        if (z2 || !this.b0 || !this.c0 || this.d0 != 1.0f) {
                            imageReceiver.setAlpha(f13);
                            imageReceiver.i0(f15, f16, i5, i6);
                            imageReceiver.h(canvas, null);
                        }
                        if (z2) {
                            if (!this.c0 && this.b0) {
                                this.c0 = true;
                                this.d0 = 0.0f;
                                this.e0 = System.currentTimeMillis();
                            }
                            canvas.translate(f15, f16);
                            this.y.setAlpha(f13 * this.d0);
                            this.x.draw(canvas);
                            if (this.c0 && this.d0 < 1.0f) {
                                long currentTimeMillis = System.currentTimeMillis();
                                long j = currentTimeMillis - this.e0;
                                this.e0 = currentTimeMillis;
                                this.d0 = (j / 200.0f) + this.d0;
                                this.e.invalidate();
                                if (this.d0 > 1.0f) {
                                    this.d0 = 1.0f;
                                }
                            }
                        }
                        canvas.restore();
                    }
                }
            }
            f13 = 1.0f;
            f14 = 0.0f;
            fy fyVar2 = this.x;
            if (fyVar2 == null) {
            }
            canvas.save();
            float f352 = f4 - f14;
            canvas.translate((this.e.getWidth() / 2) + f6, (this.e.getHeight() / 2) + f5);
            canvas.scale(f352, f352);
            ImageReceiver imageReceiver2 = this.h;
            q = imageReceiver2.q();
            o = imageReceiver2.o();
            i = this.N;
            if (i != 0) {
                q = i;
                o = i2;
            }
            if (z2) {
                q = this.y.getMeasuredWidth();
                o = this.y.getMeasuredHeight();
            }
            float f362 = o;
            float f372 = q;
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
            imageReceiver2.i0(f15, f16, i52, i62);
            imageReceiver2.h(canvas, null);
            if (z2) {
            }
            canvas.restore();
        }
    }

    public float getAnimationValue() {
        return this.animationValue;
    }

    public float getVideoCrossfadeAlpha() {
        return this.d0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v3 */
    public final void h(ca7 ca7Var, au1 au1Var, on1 on1Var, sg2 sg2Var) {
        vk8 M;
        ?? r17;
        String str;
        Bitmap bitmap;
        int i;
        PhotoBackgroundDrawable photoBackgroundDrawable;
        float f;
        boolean z;
        File O;
        if (this.b == null || !ca7Var.o5() || au1Var == null || (M = au1Var.M(ca7Var, null, 0, true, false)) == null) {
            return;
        }
        this.p1 = ca7Var.k.ttl == Integer.MAX_VALUE;
        this.o1 = sg2Var;
        this.M = au1Var;
        System.currentTimeMillis();
        this.j0 = true;
        this.i0 = true;
        this.o0 = false;
        fy fyVar = this.x;
        if (fyVar != null) {
            fyVar.setVisibility(4);
        }
        j();
        this.M0 = 0.0f;
        this.N0 = 1.0f;
        this.O0 = 0.0f;
        this.P0 = 0.0f;
        this.Q0 = 0.0f;
        this.R0 = 0.0f;
        this.S0 = 0.0f;
        this.T0 = 0.0f;
        this.Y0 = false;
        this.Z0 = false;
        this.a1 = false;
        this.b1 = false;
        this.c1 = true;
        o(this.x0);
        PhotoBackgroundDrawable photoBackgroundDrawable2 = this.k0;
        photoBackgroundDrawable2.setAlpha(0);
        this.e.setAlpha(1.0f);
        this.e.setVisibility(0);
        this.n.setAlpha(1.0f);
        this.K = false;
        this.I = false;
        this.J = false;
        this.L = true;
        ImageReceiver imageReceiver = this.h;
        imageReceiver.m1 = false;
        this.N = 0;
        this.O = 0;
        RectF rectF = new RectF(M.a.Q0);
        rectF.left = Math.max(rectF.left, M.a.L0);
        rectF.top = Math.max(rectF.top, M.a.M0);
        rectF.right = Math.min(rectF.right, M.a.w());
        rectF.bottom = Math.min(rectF.bottom, M.a.x());
        float width = rectF.width();
        float height = rectF.height();
        Point point = am.q;
        this.x0 = Math.max(width / point.x, height / (point.y + am.m));
        int[] iArr = M.h;
        if (iArr != null) {
            this.G0 = new int[iArr.length];
            r17 = 1;
            int i2 = 0;
            while (true) {
                int[] iArr2 = M.h;
                if (i2 >= iArr2.length) {
                    break;
                }
                this.G0[i2] = iArr2[i2];
                i2++;
            }
        } else {
            r17 = 1;
            this.G0 = null;
        }
        float f2 = M.b;
        float f3 = rectF.left;
        this.v0 = ((width / 2.0f) + (f2 + f3)) - (r10 / 2);
        this.w0 = ((height / 2.0f) + (M.c + rectF.top)) - (r8 / 2);
        this.u0 = Math.abs(f3 - M.a.L0);
        int abs = (int) Math.abs(rectF.top - M.a.M0);
        M.d.getLocationInWindow(new int[2]);
        float f4 = (r8[r17] - (M.c + rectF.top)) + M.j;
        this.q0 = f4;
        float f5 = abs;
        this.q0 = Math.max(0.0f, Math.max(f4, f5));
        float height2 = (((M.c + rectF.top) + ((int) height)) - (M.d.getHeight() + r8[r17])) + M.i;
        this.r0 = height2;
        this.r0 = Math.max(0.0f, Math.max(height2, f5));
        this.s0 = 0.0f;
        this.s0 = Math.max(0.0f, Math.max(0.0f, f5));
        this.t0 = 0.0f;
        this.t0 = Math.max(0.0f, Math.max(0.0f, f5));
        this.I0 = System.currentTimeMillis();
        this.y0 = 0.0f;
        this.z0 = 0.0f;
        this.C0 = 0.0f;
        this.E0 = 0.0f;
        this.F0 = 0.0f;
        this.B0 = 0.0f;
        this.D0 = 0.0f;
        this.A0 = 1.0f;
        boolean z2 = r17;
        this.H0 = z2;
        this.d1 = z2;
        v76 v76Var = this.k1;
        if (v76Var != null) {
            v76Var.a();
            this.k1 = null;
        }
        this.k1 = LaunchActivity.c0();
        ru7.f(this.a).a(this, ru7.v);
        ru7.f(this.a).a(this, ru7.n0);
        ru7.f(this.a).a(this, ru7.k0);
        this.w = ca7.C1(ca7Var.k.peer_id);
        this.g0 = ca7Var;
        TLRPC.Document F0 = ca7Var.F0();
        ys5 ys5Var = this.h0;
        if (ys5Var != null) {
            ys5Var.a();
            this.h0 = null;
        }
        ImageReceiver imageReceiver2 = M.a;
        Drawable drawable = imageReceiver2.b0;
        if (drawable instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) drawable).getBitmap();
            str = imageReceiver2.Z;
        } else {
            Drawable drawable2 = imageReceiver2.n0;
            if (drawable2 instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable2).getBitmap();
                str = null;
            } else {
                str = null;
                bitmap = null;
            }
        }
        this.h0 = bitmap != null ? new ys5(bitmap, str, 0) : null;
        this.T.setVisibility(8);
        if (F0 != null) {
            int i3 = 0;
            while (true) {
                if (i3 >= F0.attributes.size()) {
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i3);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) documentAttribute;
                    this.N = tL_documentAttributeVideo.w;
                    this.O = tL_documentAttributeVideo.h;
                    break;
                }
                i3++;
            }
            if (ca7.t3(F0, false)) {
                this.G.setTitle(jh6.M0(2131751368, null));
                String str2 = ca7Var.k.attachPath;
                f = 1.0f;
                photoBackgroundDrawable = photoBackgroundDrawable2;
                i = 2;
                imageReceiver.c0((str2 == null || !ca7Var.y0) ? vs5.b(F0) : vs5.g(str2), null, this.h0 != null ? new BitmapDrawable(this.h0.c) : null, -1L, null, ca7Var, 1);
            } else {
                i = 2;
                photoBackgroundDrawable = photoBackgroundDrawable2;
                f = 1.0f;
                this.a0 = 1;
                this.G.setTitle(jh6.M0(2131751366, null));
                File file = new File(ca7Var.k.attachPath);
                if (file.exists()) {
                    i(file);
                } else {
                    boolean E3 = ca7Var.E3();
                    int i4 = this.a;
                    if (E3) {
                        gf4.H(i4);
                        O = gf4.L(F0, null, true, true);
                    } else {
                        gf4.H(i4);
                        O = gf4.O(ca7Var.k, false, true);
                    }
                    File file2 = new File(O.getAbsolutePath() + ".enc");
                    if (file2.exists()) {
                        O = file2;
                    }
                    i(O);
                }
                this.K = true;
                this.T.setVisibility(0);
                imageReceiver.c0(null, null, this.h0 != null ? new BitmapDrawable(this.h0.c) : null, -1L, null, ca7Var, 2);
            }
        } else {
            i = 2;
            photoBackgroundDrawable = photoBackgroundDrawable2;
            f = 1.0f;
            this.G.setTitle(jh6.M0(2131751367, null));
            TLRPC.PhotoSize x = gf4.x(ca7Var.p0, am.a1(false), false, null, false);
            imageReceiver.c0(vs5.f(x, ca7Var.n0), null, this.h0 != null ? new BitmapDrawable(this.h0.c) : null, -1L, null, ca7Var, 2);
            if (x != null) {
                this.N = x.w;
                this.O = x.h;
            }
        }
        k(ca7Var, "", false);
        k(ca7Var, ca7Var.z, true);
        n(true, false);
        l(false, false);
        this.V.a(true, true);
        boolean z3 = this.p1;
        s5a s5aVar = this.n;
        if (z3) {
            s5aVar.e = true;
            TextPaint textPaint = s5aVar.r;
            textPaint.setTextSize(am.M(13.0f));
            textPaint.setTypeface(am.q1("fonts/num.otf"));
            textPaint.setColor(-1);
            StaticLayout staticLayout = new StaticLayout("1", textPaint, 999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            s5aVar.s = staticLayout;
            s5aVar.w = staticLayout.getLineCount() > 0 ? s5aVar.s.getLineWidth(0) : 0.0f;
            s5aVar.x = s5aVar.s.getHeight();
            s5aVar.invalidate();
            this.n.setOnClickListener(new mt8(this, (byte) 23));
        } else {
            s5aVar.setOnClickListener(null);
        }
        try {
            if (this.d.getParent() != null) {
                ((WindowManager) this.b.getSystemService("window")).removeView(this.d);
            }
            z = true;
        } catch (Exception e) {
            z = true;
            lf4.g(e, true);
        }
        ((WindowManager) this.b.getSystemService("window")).addView(this.d, this.c);
        this.n.invalidate();
        this.s = z;
        Window window = this.b.getWindow();
        this.n1 = am.P0(window);
        am.k3(this.b, false);
        am.m3(this.d, false);
        Activity activity = this.b;
        if (activity instanceof LaunchActivity) {
            this.m1 = Build.VERSION.SDK_INT >= 26 ? ((LaunchActivity) activity).getWindow().getNavigationBarColor() : 0;
            ((LaunchActivity) this.b).z(-16777216);
        } else {
            this.m1 = window.getNavigationBarColor();
            Activity activity2 = this.b;
            if (activity2 != null) {
                am.s3(activity2.getWindow(), -16777216, true, null);
            }
        }
        AnimatorSet animatorSet = new AnimatorSet();
        this.J0 = animatorSet;
        e30 e30Var = this.G;
        Property property = View.ALPHA;
        float[] fArr = new float[i];
        // fill-array-data instruction
        fArr[0] = 0.0f;
        fArr[1] = 1.0f;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(e30Var, (Property<e30, Float>) property, fArr);
        float[] fArr2 = new float[i];
        // fill-array-data instruction
        fArr2[0] = 0.0f;
        fArr2[1] = 1.0f;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.Z, (Property<wj8, Float>) property, fArr2);
        float[] fArr3 = new float[i];
        // fill-array-data instruction
        fArr3[0] = 0.0f;
        fArr3[1] = 1.0f;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.r, (Property<xl5, Float>) property, fArr3);
        ObjectAnimator ofInt = ObjectAnimator.ofInt(photoBackgroundDrawable, so.d, 0, ru7.d4);
        float[] fArr4 = new float[i];
        // fill-array-data instruction
        fArr4[0] = 0.0f;
        fArr4[1] = 1.0f;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this, this.u1, fArr4);
        t5a t5aVar = this.T;
        int i5 = i;
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(t5aVar, t5aVar.n, f);
        t5a t5aVar2 = this.T;
        if (!this.K) {
            f = 0.0f;
        }
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(t5aVar2, (Property<t5a, Float>) property, f);
        Animator[] animatorArr = new Animator[7];
        animatorArr[0] = ofFloat;
        animatorArr[1] = ofFloat2;
        animatorArr[i5] = ofFloat3;
        animatorArr[3] = ofInt;
        animatorArr[4] = ofFloat4;
        animatorArr[5] = ofFloat5;
        animatorArr[6] = ofFloat6;
        animatorSet.playTogether(animatorArr);
        this.l0 = (byte) 3;
        this.n0 = new ep9((Object) this, (Object) on1Var, (Object) ca7Var, (byte) 14);
        this.J0.setDuration(250L);
        this.J0.addListener(new r5a(this, (byte) 0));
        this.m0 = System.currentTimeMillis();
        if (uma.o() == 0) {
            this.e.setLayerType(i5, null);
        }
        this.J0.setInterpolator(new DecelerateInterpolator());
        photoBackgroundDrawable.b = 0;
        photoBackgroundDrawable.a = new nx9((Object) this, (Object) M, (byte) 10);
        this.J0.start();
    }

    public final void i(File file) {
        if (this.b == null) {
            return;
        }
        j();
        boolean z = false;
        if (this.y == null) {
            fy fyVar = new fy(this.b);
            this.x = fyVar;
            fyVar.setVisibility(0);
            this.e.addView(this.x, 0, b1f.e(-1, -1, 17));
            TextureView textureView = new TextureView(this.b);
            this.y = textureView;
            textureView.setOpaque(false);
            this.x.addView(this.y, b1f.e(-1, -1, 17));
        }
        this.b0 = false;
        this.c0 = false;
        this.y.setAlpha(1.0f);
        oj8 oj8Var = this.E;
        byte b = 1;
        if (oj8Var == null) {
            oj8 oj8Var2 = new oj8(this, b);
            this.E = oj8Var2;
            oj8Var2.z0(this.y);
            oj8Var = this.E;
            oj8Var.K = new bq4(this, file, z, (byte) 23);
        }
        oj8Var.i0(Uri.fromFile(file), "other");
        this.E.t0(true);
        this.V.a(true, true);
    }

    public final void j() {
        oj8 oj8Var = this.E;
        if (oj8Var != null) {
            this.a0 = 0;
            oj8Var.l0();
            this.E = null;
        }
        try {
            Activity activity = this.b;
            if (activity != null) {
                activity.getWindow().clearFlags(128);
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
        fy fyVar = this.x;
        if (fyVar != null) {
            this.e.removeView(fyVar);
            this.x = null;
        }
        if (this.y != null) {
            this.y = null;
        }
        this.F = false;
    }

    public final void k(ca7 ca7Var, CharSequence charSequence, boolean z) {
        boolean z2;
        CharSequence cloneSpans = an.cloneSpans(charSequence, 3);
        if (this.Z == null) {
            FrameLayout frameLayout = new FrameLayout(this.e.getContext());
            this.W = frameLayout;
            this.Y.setContainer(frameLayout);
            wj8 wj8Var = new wj8(this, this.e.getContext(), this.Y, this.W, (byte) 1);
            this.Z = wj8Var;
            this.Y.setScrollView(wj8Var);
            this.W.setClipChildren(false);
            this.Z.addView(this.W, new ViewGroup.LayoutParams(-1, -2));
            this.e.addView(this.Z, b1f.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
            this.X.m(this.e.getContext()).bringToFront();
        }
        boolean z3 = true;
        if (this.Y.getParent() != this.W) {
            this.Y.setMeasureAllChildren(true);
            this.W.addView(this.Y, -1, -2);
        }
        boolean isEmpty = TextUtils.isEmpty(cloneSpans);
        boolean isEmpty2 = TextUtils.isEmpty(this.Y.getCurrentView().getText());
        lk8 lk8Var = this.Y;
        TextView nextView = z ? lk8Var.getNextView() : lk8Var.getCurrentView();
        int maxLines = nextView.getMaxLines();
        if (maxLines == 1) {
            this.Y.getCurrentView().setSingleLine(false);
            this.Y.getNextView().setSingleLine(false);
        }
        if (maxLines != Integer.MAX_VALUE) {
            this.Y.getCurrentView().setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
            this.Y.getNextView().setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
            this.Y.getCurrentView().setEllipsize(null);
            this.Y.getNextView().setEllipsize(null);
        }
        nextView.setScrollX(0);
        wj8 wj8Var2 = this.Z;
        wj8Var2.l0 = false;
        if (z) {
            TransitionManager.endTransitions(wj8Var2);
            TransitionSet duration = new TransitionSet().addTransition(new p5a(this, isEmpty2, isEmpty, (byte) 1)).addTransition(new p5a(this, isEmpty2, isEmpty, (byte) 0)).setDuration(200L);
            if (!isEmpty2) {
                this.Z.l0 = true;
                duration.addTransition(new zj8(this, (byte) 2));
            } else if (!isEmpty) {
                duration.addTarget((View) this.Y);
            }
            TransitionManager.beginDelayedTransition(this.Z, duration);
            z2 = true;
        } else {
            this.Y.getCurrentView().setText((CharSequence) null);
            wj8 wj8Var3 = this.Z;
            if (wj8Var3 != null) {
                wj8Var3.scrollTo(0, 0);
            }
            z2 = false;
        }
        if (isEmpty) {
            this.Y.a(null, z, false);
            this.Y.getCurrentView().setTextColor(-1);
            lk8 lk8Var2 = this.Y;
            if (z2 && !isEmpty2) {
                z3 = false;
            }
            lk8Var2.b(4, z3);
            this.Y.setTag(null);
        } else {
            jwb.O();
            TLRPC.Message message = ca7Var.k;
            if (message == null || message.translatedText == null || !TextUtils.equals(message.translatedToLanguage, xbc.C0())) {
                if (ca7Var.k.entities.isEmpty()) {
                    cloneSpans = ay3.m(new SpannableStringBuilder(cloneSpans), nextView.getPaint().getFontMetricsInt(), false, null, 0);
                } else {
                    SpannableString spannableString = new SpannableString(cloneSpans);
                    ca7Var.c(spannableString, true, false);
                    if (ca7.L4(ca7Var.k)) {
                        ca7.h(ca7Var.P3(), spannableString, false, 3, (int) ca7Var.M0(), false);
                    }
                    cloneSpans = ay3.m(spannableString, nextView.getPaint().getFontMetricsInt(), false, null, 0);
                }
            }
            this.Y.setTag(cloneSpans);
            try {
                this.Y.a(cloneSpans, z, false);
                wj8 wj8Var4 = this.Z;
                if (wj8Var4 != null) {
                    wj8Var4.H(wj8Var4.getWidth(), wj8Var4.getHeight());
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
            nextView.setScrollY(0);
            nextView.setTextColor(-1);
            this.Y.setVisibility(this.j0 ? 0 : 4);
        }
        if (this.Y.getCurrentView() instanceof kk8) {
            ((kk8) this.Y.getCurrentView()).setLoading(false);
        }
    }

    public final void l(boolean z, boolean z2) {
        boolean z3 = this.K && z;
        if (this.l1 == z3 && z2) {
            return;
        }
        this.l1 = z3;
        this.U.animate().cancel();
        ImageView imageView = this.U;
        if (z2) {
            imageView.animate().scaleX(z3 ? 1.0f : 0.6f).scaleY(z3 ? 1.0f : 0.6f).alpha(z3 ? 1.0f : 0.0f).setDuration(340L).setInterpolator(r63.h).start();
            return;
        }
        imageView.setScaleX(z3 ? 1.0f : 0.6f);
        this.U.setScaleY(z3 ? 1.0f : 0.6f);
        this.U.setAlpha(z3 ? 1.0f : 0.0f);
    }

    public final void m() {
        this.r.q(true);
        String M0 = jh6.M0(this.K ? 2131743151 : 2131746920, null);
        xl5 xl5Var = this.r;
        xl5Var.h = xl5.a(M0, xl5Var.getTextPaint());
        this.r.u(M0);
        this.r.n(12.0f, 7.0f, 11.0f, 7.0f);
        xl5 xl5Var2 = this.r;
        xl5Var2.getClass();
        xl5Var2.f0 = am.M(2.0f);
        xl5 xl5Var3 = this.r;
        xl5Var3.getClass();
        xl5Var3.e0 = 0.0f;
        z99 z99Var = new z99(R.raw.fire_on, am.M(34.0f), am.M(34.0f));
        z99Var.start();
        xl5Var3.m(z99Var);
        this.r.w();
        li7.e1().edit().putInt("viewoncehint", li7.e1().getInt("viewoncehint", 0) + 1).commit();
    }

    public final void n(boolean z, boolean z2) {
        m5a m5aVar = this.q1;
        am.r(m5aVar);
        if (z && this.K) {
            am.g3(m5aVar, 3000L);
        }
        if (z) {
            this.G.setVisibility(0);
        }
        this.G.setEnabled(z);
        this.j0 = z;
        l(z, z2);
        if (!z2) {
            this.G.setAlpha(z ? 1.0f : 0.0f);
            this.Z.setAlpha(z ? 1.0f : 0.0f);
            this.S.setAlpha(z ? 1.0f : 0.0f);
            this.f.setAlpha(z ? 1.0f : 0.0f);
            if (z) {
                return;
            }
            this.G.setVisibility(8);
            this.Z.scrollTo(0, 0);
            return;
        }
        ArrayList arrayList = new ArrayList();
        e30 e30Var = this.G;
        Property property = View.ALPHA;
        byte b = 1;
        arrayList.add(ObjectAnimator.ofFloat(e30Var, (Property<e30, Float>) property, z ? 1.0f : 0.0f));
        t5a t5aVar = this.T;
        arrayList.add(ObjectAnimator.ofFloat(t5aVar, t5aVar.n, z ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.Z, (Property<wj8, Float>) property, z ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.S, (Property<View, Float>) property, z ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f, (Property<View, Float>) property, z ? 1.0f : 0.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        this.H = animatorSet;
        animatorSet.playTogether(arrayList);
        if (!z) {
            this.H.addListener(new r5a(this, b));
        }
        this.H.setDuration(200L);
        this.H.start();
    }

    public final void o(float f) {
        ImageReceiver imageReceiver = this.h;
        int width = ((int) ((imageReceiver.N0 * f) - this.e.getWidth())) / 2;
        int height = ((int) ((imageReceiver.O0 * f) - this.e.getHeight())) / 2;
        if (width > 0) {
            this.U0 = -width;
            this.V0 = width;
        } else {
            this.V0 = 0.0f;
            this.U0 = 0.0f;
        }
        if (height > 0) {
            this.W0 = -height;
            this.X0 = height;
        } else {
            this.X0 = 0.0f;
            this.W0 = 0.0f;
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
        float f = this.x0;
        if ((f == 1.0f && (this.w0 != 0.0f || this.v0 != 0.0f)) || this.I0 != 0 || this.l0 != 0) {
            return false;
        }
        if (f == 1.0f) {
            float x = gp9.x(3.0f, this.x0, (motionEvent.getX() - (this.e.getWidth() / 2)) - this.v0, motionEvent.getX() - (this.e.getWidth() / 2));
            float x2 = gp9.x(3.0f, this.x0, (motionEvent.getY() - (this.e.getHeight() / 2)) - this.w0, motionEvent.getY() - (this.e.getHeight() / 2));
            o(3.0f);
            float f2 = this.U0;
            if (x >= f2) {
                f2 = this.V0;
            }
            x = f2;
            float f3 = this.W0;
            if (x2 >= f3) {
                f3 = this.X0;
            }
            x2 = f3;
            a(3.0f, x, x2, true);
        } else {
            a(1.0f, 0.0f, 0.0f, true);
        }
        this.a1 = true;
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
        if (this.x0 == 1.0f) {
            return false;
        }
        this.f1.a();
        this.f1.c(Math.round(this.v0), Math.round(this.w0), Math.round(f), Math.round(f2), (int) this.U0, (int) this.V0, (int) this.W0, (int) this.X0);
        this.e.postInvalidate();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        if (this.e1) {
            return false;
        }
        if (this.E == null || !this.j0 || motionEvent.getX() < this.U.getX() || motionEvent.getY() < this.U.getY() || motionEvent.getX() > this.U.getX() + this.U.getMeasuredWidth() || motionEvent.getX() > this.U.getX() + this.U.getMeasuredWidth()) {
            n(!this.j0, true);
            return true;
        }
        this.E.t0(!r5.d.s());
        if (this.E.d.s()) {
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
        this.d0 = f;
        this.e.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
    public class PhotoBackgroundDrawable extends ColorDrawable {
        public nx9 a;
        public int b;

        public PhotoBackgroundDrawable() {
            super(-16777216);
        }

        @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            nx9 nx9Var;
            super.draw(canvas);
            if (getAlpha() != 0) {
                if (this.b != 2 || (nx9Var = this.a) == null) {
                    invalidateSelf();
                } else {
                    nx9Var.run();
                    this.a = null;
                }
                this.b++;
            }
        }

        @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            SecretMediaViewer secretMediaViewer = SecretMediaViewer.this;
            v76 v76Var = secretMediaViewer.k1;
            if (v76Var != null) {
                v76Var.b(secretMediaViewer.i0 && i == 255);
            }
            super.setAlpha(i);
        }

        @Override // android.graphics.drawable.Drawable
        public final void setBounds(Rect rect) {
            rect.bottom += am.n;
            super.setBounds(rect);
        }

        @Override // android.graphics.drawable.Drawable
        public final void setBounds(int i, int i2, int i3, int i4) {
            super.setBounds(i, i2, i3, i4 + am.n);
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
