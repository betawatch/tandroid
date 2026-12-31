// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Scroller;
import android.widget.TextView;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.q;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class kxe extends e implements js3, ss7 {
    public hxe A0;
    public w4g A1;
    public final exe[] B0;
    public Bitmap B1;
    public exe C0;
    public Bitmap C1;
    public FrameLayout D0;
    public float D1;
    public FrameLayout E0;
    public fxe E1;
    public xj5 F0;
    public fxe F1;
    public AnimatorSet G0;
    public Object G1;
    public final int H;
    public swe H0;
    public Bitmap H1;
    public final int I;
    public uwe I0;
    public boolean I1;
    public final int J;
    public uwe J0;
    public boolean J1;
    public final int K;
    public ImageView K0;
    public boolean K1;
    public final int L;
    public ImageView L0;
    public String L1;
    public final boolean M;
    public AnimatorSet M0;
    public int M1;
    public final long N;
    public AnimatorSet N0;
    public jxe N1;
    public final long O;
    public j4g[] O0;
    public long O1;
    public final long P;
    public j4g[] P0;
    public boolean P1;
    public final long Q;
    public final FrameLayout[] Q0;
    public boolean Q1;
    public final float R;
    public final TextView[] R0;
    public boolean R1;
    public final String S;
    public final TextView[] S0;
    public a79 S1;
    public final int T;
    public final FrameLayout[] T0;
    public t7 T1;
    public long U;
    public pve U0;
    public ValueAnimator U1;
    public l95 V;
    public ixe V0;
    public qe8 V1;
    public final oue W;
    public l86 W0;
    public twe W1;
    public final oue X;
    public xi5 X0;
    public final ux4 X1;
    public final oue Y;
    public i01 Y0;
    public boolean Y1;
    public final oue Z;
    public ArrayList Z0;
    public boolean Z1;
    public final wwe a;
    public q a0;
    public final HashMap a1;
    public osd a2;
    public final byte b;
    public int b0;
    public mbd b1;
    public float b2;
    public Scroller c;
    public int c0;
    public mbd c1;
    public float c2;
    public final boolean d;
    public final Runnable d0;
    public mbd d1;
    public float d2;
    public s52 e;
    public boolean e0;
    public int e1;
    public float e2;
    public t7 f;
    public i91 f0;
    public int f1;
    public boolean f2;
    public FrameLayout g0;
    public int g1;
    public int g2;
    public TextView h;
    public TextView h0;
    public int h1;
    public ValueAnimator h2;
    public TextView i0;
    public int i1;
    public boolean i2;
    public final zue j0;
    public int j1;
    public TextView j2;
    public final boolean k0;
    public int k1;
    public WeakReference k2;
    public final boolean l0;
    public int l1;
    public BitmapDrawable l2;
    public final boolean m0;
    public int m1;
    public ei1 m2;
    public int n;
    public ArrayList n0;
    public int n1;
    public float n2;
    public erf o0;
    public int o1;
    public ValueAnimator o2;
    public c4a p0;
    public int p1;
    public UndoView q0;
    public float q1;
    public Drawable r;
    public FrameLayout r0;
    public float r1;
    public int s;
    public rb9 s0;
    public float s1;
    public qma t0;
    public float t1;
    public ds4 u0;
    public gxe u1;
    public z77 v0;
    public fn2 v1;
    public final yue w;
    public boolean w0;
    public AnimatorSet w1;
    public boolean x;
    public a x0;
    public final PorterDuff.Mode x1;
    public final int y;
    public m7 y0;
    public int y1;
    public qwe z0;
    public mf0 z1;

    /* JADX WARN: Multi-variable type inference failed */
    public kxe(zue zueVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        yue i2;
        this.a = new wwe(this);
        this.d = true;
        this.n = 1;
        oue oueVar = new oue(this, 0, false);
        this.W = oueVar;
        oue oueVar2 = new oue(this, 0, true);
        this.X = oueVar2;
        oue oueVar3 = new oue(this, 1, false);
        this.Y = oueVar3;
        oue oueVar4 = new oue(this, 1, true);
        this.Z = oueVar4;
        this.c0 = -1;
        this.d0 = new hwe(this, (byte) 0);
        this.B0 = new exe[2];
        this.Q0 = new FrameLayout[2];
        this.R0 = new TextView[2];
        this.S0 = new TextView[2];
        this.T0 = new FrameLayout[2];
        this.a1 = new HashMap();
        this.q1 = 0.5f;
        this.s1 = 0.0f;
        this.x1 = PorterDuff.Mode.SRC_IN;
        this.D1 = 1.0f;
        this.L1 = "640_360";
        this.M1 = 1920;
        this.P1 = true;
        this.X1 = new ux4(getParentActivity(), new m59(this, (byte) 20));
        this.Y1 = false;
        this.Z1 = false;
        this.b = i;
        this.k0 = z3;
        this.j0 = zueVar;
        this.m0 = z;
        this.l0 = z2;
        if (i == 1) {
            i2 = zueVar.i(!z2);
            this.w = i2;
            if (i2 != null) {
                this.d = false;
                this.y = i2.c;
                this.H = i2.d;
                this.I = i2.e;
                this.J = i2.f;
                this.K = i2.g;
                this.L = i2.h;
                this.M = i2.i;
                this.N = i2.j;
                this.O = i2.k;
                this.P = i2.l;
                this.Q = i2.m;
                this.R = i2.p;
                this.S = i2.o;
                this.T = i2.n;
            }
        } else {
            if (i == 0) {
                this.d = false;
            }
            i2 = zueVar.i(false);
            this.w = i2;
            if (i2 != null) {
                this.b1 = i2.s;
            }
        }
        if (i2 != null) {
            this.J1 = i2.q;
            if (!TextUtils.isEmpty(i2.o)) {
                this.q1 = i2.p;
            }
            ave.M = ave.B0();
            ave.O = true;
            ave.P = true;
            ave.q(zueVar, false, false);
        }
        ws7.e().k(ws7.D4, new Object[0]);
        oueVar.v = true;
        oueVar3.v = true;
        oueVar2.v = true;
        oueVar4.v = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r12 != 0) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A1(boolean z) {
        char c;
        int i;
        float f;
        char c2;
        uwe uweVar;
        boolean z2;
        int i2;
        BlendMode blendMode;
        int i3 = Build.VERSION.SDK_INT;
        byte b = this.b;
        yue yueVar = this.w;
        if (i3 >= 29) {
            if (b == 0) {
                i2 = yueVar != null ? (int) yueVar.l : getThemedColor(ave.Ae);
            } else if (b == 1) {
                i2 = ave.C0(ave.Ae);
                long j = yueVar.l;
                int i4 = (int) j;
                if (i4 != 0) {
                    i2 = i4;
                }
            } else {
                if (this.G1 instanceof g5g) {
                    i2 = this.h1;
                }
                i2 = 0;
            }
            if (i2 == 0 || this.q1 < 0.0f) {
                this.C0.getImageReceiver().O(null);
            } else {
                ImageReceiver imageReceiver = this.C0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.O(blendMode);
            }
        }
        byte b2 = 4;
        if (this.I0 != null) {
            if (b == 2) {
                z2 = this.g1 != 0;
                c = 2;
            } else {
                if (b == 1) {
                    int C0 = ave.C0(ave.ze);
                    long j2 = yueVar.k;
                    c = 2;
                    int i5 = (int) j2;
                    if (i5 != 0) {
                        C0 = i5;
                    } else if (j2 != 0) {
                        C0 = 0;
                    }
                    if (C0 != 0) {
                        z2 = true;
                    }
                } else {
                    c = 2;
                }
                z2 = false;
            }
            boolean z3 = this.I0.getTag() != null;
            this.I0.setTag(z2 ? 1 : null);
            if (z3 != z2) {
                if (z2) {
                    this.I0.setVisibility(0);
                }
                AnimatorSet animatorSet = this.M0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                if (z) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.M0 = animatorSet2;
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.I0, (Property<uwe, Float>) View.ALPHA, z2 ? 1.0f : 0.0f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.I0, (Property<uwe, Float>) View.SCALE_X, z2 ? 1.0f : 0.0f);
                    f = 1.0f;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.I0, (Property<uwe, Float>) View.SCALE_Y, z2 ? 1.0f : 0.0f);
                    j4g j4gVar = this.O0[0];
                    Property property = View.TRANSLATION_X;
                    c2 = 5;
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(j4gVar, (Property<j4g, Float>) property, z2 ? pm.M(34.0f) : 0.0f);
                    i = 0;
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.O0[1], (Property<j4g, Float>) property, z2 ? -pm.M(34.0f) : 0.0f);
                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.O0[c], (Property<j4g, Float>) property, z2 ? pm.M(34.0f) : 0.0f);
                    Animator[] animatorArr = new Animator[6];
                    animatorArr[0] = ofFloat;
                    animatorArr[1] = ofFloat2;
                    animatorArr[c] = ofFloat3;
                    animatorArr[3] = ofFloat4;
                    animatorArr[4] = ofFloat5;
                    animatorArr[5] = ofFloat6;
                    animatorSet2.playTogether(animatorArr);
                    this.M0.setDuration(180L);
                    this.M0.addListener(new ywe(this, b2));
                    this.M0.setInterpolator(t43.g);
                    this.M0.start();
                } else {
                    i = 0;
                    f = 1.0f;
                    c2 = 5;
                    this.I0.setAlpha(z2 ? 1.0f : 0.0f);
                    this.I0.setScaleX(z2 ? 1.0f : 0.0f);
                    this.I0.setScaleY(z2 ? 1.0f : 0.0f);
                    this.O0[0].setTranslationX(z2 ? pm.M(34.0f) : 0.0f);
                    this.O0[1].setTranslationX(z2 ? -pm.M(34.0f) : 0.0f);
                    this.O0[c].setTranslationX(z2 ? pm.M(34.0f) : 0.0f);
                }
                uweVar = this.J0;
                if (uweVar == null) {
                    int i6 = uweVar.getTag() != null ? 1 : i;
                    this.J0.setTag(1);
                    if (i6 != 1) {
                        this.J0.setVisibility(i);
                        AnimatorSet animatorSet3 = this.N0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        if (!z) {
                            float f2 = f;
                            this.J0.setAlpha(f2);
                            this.J0.setScaleX(f2);
                            this.J0.setScaleY(f2);
                            this.P0[0].setTranslationX(-pm.M(34.0f));
                            this.P0[1].setTranslationX(pm.M(34.0f));
                            return;
                        }
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.N0 = animatorSet4;
                        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.J0, (Property<uwe, Float>) View.ALPHA, f);
                        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.J0, (Property<uwe, Float>) View.SCALE_X, f);
                        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.J0, (Property<uwe, Float>) View.SCALE_Y, f);
                        j4g j4gVar2 = this.P0[0];
                        Property property2 = View.TRANSLATION_X;
                        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(j4gVar2, (Property<j4g, Float>) property2, -pm.M(34.0f));
                        ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(this.P0[1], (Property<j4g, Float>) property2, pm.M(34.0f));
                        int i7 = c2;
                        Animator[] animatorArr2 = new Animator[i7];
                        animatorArr2[0] = ofFloat7;
                        animatorArr2[1] = ofFloat8;
                        animatorArr2[c] = ofFloat9;
                        animatorArr2[3] = ofFloat10;
                        animatorArr2[4] = ofFloat11;
                        animatorSet4.playTogether(animatorArr2);
                        this.N0.setDuration(180L);
                        this.N0.addListener(new ywe(this, i7));
                        this.N0.setInterpolator(t43.g);
                        this.N0.start();
                        return;
                    }
                    return;
                }
                return;
            }
        } else {
            c = 2;
        }
        i = 0;
        f = 1.0f;
        c2 = 5;
        uweVar = this.J0;
        if (uweVar == null) {
        }
    }

    public final void B1() {
        int childCount = this.U0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.U0.getChildAt(i);
            if (childAt instanceof m78) {
                ((m78) childAt).w(true);
            }
        }
    }

    @Override // js3
    public final void G(boolean z) {
        x1();
    }

    @Override // js3
    public final void S(String str) {
        x1();
    }

    public final void V0() {
        AnimatorSet animatorSet = this.G0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.G0 = animatorSet2;
        boolean z = this.J1;
        exe exeVar = this.C0;
        byte b = 3;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(exeVar, (Property<exe, Float>) View.SCALE_X, this.D1), ObjectAnimator.ofFloat(this.C0, (Property<exe, Float>) View.SCALE_Y, this.D1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(exeVar, (Property<exe, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.C0, (Property<exe, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.C0, (Property<exe, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.C0, (Property<exe, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.G0.setInterpolator(t43.g);
        this.G0.addListener(new ywe(this, b));
        this.G0.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x036a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W0(boolean z) {
        long j;
        int i;
        boolean z2;
        boolean z3;
        File w;
        File file;
        Object obj;
        float f;
        boolean z4;
        mbd mbdVar;
        File file2;
        String str;
        int i2;
        mbd mbdVar2;
        File w2;
        int i3;
        int i4;
        boolean z5;
        int i5;
        int i6;
        int i7;
        String str2;
        Object obj2;
        long j2;
        boolean z6;
        boolean z7;
        boolean z8;
        float f2;
        t8d c2;
        byte b = 2;
        if (this.O1 < 0) {
            osd osdVar = this.a2;
            if (osdVar != null && osdVar.level < b1()) {
                getMessagesController().I0().G(this.O1, this.a2, new kwe(this, b));
                return;
            } else if (this.a2 == null) {
                return;
            }
        }
        if (!getUserConfig().p() && z) {
            showDialog(new gq8((e) this, 22, true));
            return;
        }
        zue zueVar = ave.I;
        String h = zueVar.h(null, this.K1);
        int i8 = 0;
        String h2 = this.K1 ? zueVar.h(null, false) : h;
        File e = k4g.e(h);
        Object obj3 = this.G1;
        if (obj3 instanceof mbd) {
            Bitmap bitmap = this.C1;
            if (bitmap != null) {
                try {
                    k4g.c(bitmap, Bitmap.CompressFormat.JPEG, e);
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
            } else {
                ImageReceiver imageReceiver = this.C0.getImageReceiver();
                if (imageReceiver.D() || imageReceiver.q0 != null) {
                    try {
                        k4g.c(imageReceiver.m(), Bitmap.CompressFormat.JPEG, e);
                    } catch (Exception e3) {
                        qe4.g(e3, true);
                    }
                }
                z2 = false;
                if (!z2) {
                    mbd mbdVar3 = (mbd) this.G1;
                    le4.I(this.currentAccount);
                    try {
                        z2 = k4g.a(le4.M(mbdVar3.document, null, true, true), e);
                    } catch (Exception e4) {
                        qe4.g(e4, true);
                        z2 = false;
                    }
                }
                j = 0;
            }
            z2 = true;
            if (!z2) {
            }
            j = 0;
        } else if (obj3 instanceof g5g) {
            mbd mbdVar4 = this.b1;
            if (mbdVar4 == null || mbdVar4.document == null) {
                j = 0;
            } else {
                try {
                    le4.I(this.currentAccount);
                    j = 0;
                    try {
                        s4g.e(am5.c(q4g.b(this.b1)), new yab(le4.M(this.b1.document, null, true, true), (byte) 4));
                    } catch (Throwable th) {
                        th = th;
                        qe4.g(th, true);
                        z2 = true;
                        z3 = false;
                        i = 4;
                        if (this.K1) {
                        }
                        obj = this.G1;
                        int i9 = 45;
                        if (obj instanceof mbd) {
                        }
                        vue vueVar = new vue();
                        vueVar.a = h2;
                        vueVar.b = h;
                        vueVar.c = str;
                        vueVar.i = this.K1;
                        vueVar.j = this.J1;
                        vueVar.d = i8;
                        vueVar.e = i4;
                        vueVar.f = i3;
                        vueVar.g = i5;
                        vueVar.h = i2;
                        if (this.R1) {
                        }
                        vueVar.k = this.q1;
                        obj2 = this.G1;
                        if (obj2 instanceof g5g) {
                        }
                        j2 = this.O1;
                        vueVar.n = j2;
                        if (j2 != j) {
                        }
                        vueVar.o = z;
                        gg7.w1(this.currentAccount).Q4(file2, vueVar, str == null && this.O1 == j, 0L);
                        if (z5) {
                        }
                        z7 = z6;
                        if (z7) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = 0;
                }
            }
            z2 = true;
        } else {
            j = 0;
            if (obj3 instanceof h5g) {
                h5g h5gVar = (h5g) obj3;
                if (h5gVar.b != 0 || "t".equals(h5gVar.a)) {
                    i = 4;
                    z2 = true;
                    z3 = false;
                } else {
                    try {
                    } catch (Exception e5) {
                        e = e5;
                        i = 4;
                    }
                    try {
                        if (!this.f2 || this.c2 == this.d2) {
                            i = 4;
                            File file3 = h5gVar.e;
                            file = file3 != null ? file3 : h5gVar.d;
                        } else {
                            Bitmap createBitmap = Bitmap.createBitmap((int) this.e2, this.H1.getHeight(), Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(createBitmap);
                            i = 4;
                            canvas.translate(-((this.c2 / this.b2) * (this.H1.getWidth() - createBitmap.getWidth())), 0.0f);
                            canvas.drawBitmap(this.H1, 0.0f, 0.0f, (Paint) null);
                            File file4 = new File(le4.B(4), Utilities.b.nextInt() + ".jpg");
                            h5gVar.d = file4;
                            k4g.c(createBitmap, Bitmap.CompressFormat.JPEG, file4);
                            createBitmap.recycle();
                            file = h5gVar.d;
                        }
                        z3 = file.equals(e);
                        if (z3) {
                            z2 = true;
                        } else {
                            try {
                                z2 = k4g.a(file, e);
                            } catch (Exception e6) {
                                e = e6;
                                qe4.g(e, true);
                                z2 = false;
                                if (this.K1) {
                                }
                                obj = this.G1;
                                int i92 = 45;
                                if (obj instanceof mbd) {
                                }
                                vue vueVar2 = new vue();
                                vueVar2.a = h2;
                                vueVar2.b = h;
                                vueVar2.c = str;
                                vueVar2.i = this.K1;
                                vueVar2.j = this.J1;
                                vueVar2.d = i8;
                                vueVar2.e = i4;
                                vueVar2.f = i3;
                                vueVar2.g = i5;
                                vueVar2.h = i2;
                                if (this.R1) {
                                }
                                vueVar2.k = this.q1;
                                obj2 = this.G1;
                                if (obj2 instanceof g5g) {
                                }
                                j2 = this.O1;
                                vueVar2.n = j2;
                                if (j2 != j) {
                                }
                                vueVar2.o = z;
                                gg7.w1(this.currentAccount).Q4(file2, vueVar2, str == null && this.O1 == j, 0L);
                                if (z5) {
                                }
                                z7 = z6;
                                if (z7) {
                                }
                            }
                        }
                    } catch (Exception e7) {
                        e = e7;
                        z3 = false;
                        qe4.g(e, true);
                        z2 = false;
                        if (this.K1) {
                        }
                        obj = this.G1;
                        int i922 = 45;
                        if (obj instanceof mbd) {
                        }
                        vue vueVar22 = new vue();
                        vueVar22.a = h2;
                        vueVar22.b = h;
                        vueVar22.c = str;
                        vueVar22.i = this.K1;
                        vueVar22.j = this.J1;
                        vueVar22.d = i8;
                        vueVar22.e = i4;
                        vueVar22.f = i3;
                        vueVar22.g = i5;
                        vueVar22.h = i2;
                        if (this.R1) {
                        }
                        vueVar22.k = this.q1;
                        obj2 = this.G1;
                        if (obj2 instanceof g5g) {
                        }
                        j2 = this.O1;
                        vueVar22.n = j2;
                        if (j2 != j) {
                        }
                        vueVar22.o = z;
                        gg7.w1(this.currentAccount).Q4(file2, vueVar22, str == null && this.O1 == j, 0L);
                        if (z5) {
                        }
                        z7 = z6;
                        if (z7) {
                        }
                    }
                }
            } else {
                i = 4;
                if (obj3 instanceof hs6) {
                    hs6 hs6Var = (hs6) obj3;
                    TLRPC.Photo photo = hs6Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize y = le4.y(photo.sizes, this.M1, true, null, false);
                        le4.I(this.currentAccount);
                        w = le4.M(y, null, true, true);
                    } else {
                        w = sq5.w(hs6Var.C);
                    }
                    try {
                        z2 = k4g.a(w, e);
                    } catch (Exception e8) {
                        qe4.g(e8, true);
                        z2 = false;
                    }
                    z3 = false;
                } else {
                    z2 = false;
                    z3 = false;
                }
            }
            if (this.K1) {
                try {
                    k4g.c(this.B1, Bitmap.CompressFormat.JPEG, k4g.e(h2));
                    z2 = true;
                } catch (Throwable th3) {
                    qe4.g(th3, true);
                    z2 = false;
                }
            }
            obj = this.G1;
            int i9222 = 45;
            if (obj instanceof mbd) {
                mbdVar = (mbd) obj;
                z4 = z3;
                str = mbdVar.slug;
                file2 = null;
                i3 = 0;
                f = 0.0f;
                i2 = 45;
                z5 = z2;
                i5 = 0;
                i4 = 0;
            } else if (obj instanceof g5g) {
                if ("d".equals(((g5g) obj).a)) {
                    i6 = 0;
                    i7 = 0;
                    str2 = "d";
                    f = 0.0f;
                    i4 = 0;
                } else {
                    mbd mbdVar5 = this.b1;
                    String str3 = mbdVar5 != null ? mbdVar5.slug : "c";
                    int i10 = this.e1;
                    f = 0.0f;
                    i4 = this.g1;
                    i6 = this.h1;
                    i7 = this.i1;
                    i9222 = this.m1;
                    i8 = i10;
                    str2 = str3;
                }
                int i11 = i9222;
                z5 = z2;
                i5 = i7;
                i2 = i11;
                String str4 = str2;
                i3 = i6;
                str = str4;
                z4 = z3;
                mbdVar = null;
                file2 = null;
            } else {
                f = 0.0f;
                if (obj instanceof h5g) {
                    h5g h5gVar2 = (h5g) obj;
                    String str5 = h5gVar2.a;
                    z4 = z3;
                    file2 = h5gVar2.d;
                    str = str5;
                    i2 = 45;
                    mbdVar = null;
                } else {
                    if (obj instanceof hs6) {
                        hs6 hs6Var2 = (hs6) obj;
                        TLRPC.Photo photo2 = hs6Var2.K;
                        if (photo2 != null) {
                            mbdVar2 = null;
                            TLRPC.PhotoSize y2 = le4.y(photo2.sizes, this.M1, true, null, false);
                            le4.I(this.currentAccount);
                            w2 = le4.M(y2, null, true, true);
                        } else {
                            mbdVar2 = null;
                            w2 = sq5.w(hs6Var2.C);
                        }
                        z4 = z3;
                        file2 = w2;
                        str = "";
                        mbdVar = mbdVar2;
                    } else {
                        z4 = z3;
                        mbdVar = null;
                        file2 = null;
                        str = "d";
                    }
                    i2 = 45;
                }
                i3 = 0;
                i8 = 0;
                i4 = 0;
                z5 = z2;
                i5 = 0;
            }
            vue vueVar222 = new vue();
            vueVar222.a = h2;
            vueVar222.b = h;
            vueVar222.c = str;
            vueVar222.i = this.K1;
            vueVar222.j = this.J1;
            vueVar222.d = i8;
            vueVar222.e = i4;
            vueVar222.f = i3;
            vueVar222.g = i5;
            vueVar222.h = i2;
            if (this.R1) {
                float f3 = this.s1;
                if (f3 >= f) {
                    vueVar222.k = f3;
                    obj2 = this.G1;
                    if (obj2 instanceof g5g) {
                        g5g g5gVar = (g5g) obj2;
                        String str6 = ("c".equals(str) || "t".equals(str) || "d".equals(str)) ? null : str;
                        float f4 = g5gVar.h;
                        if (f4 < f && !ave.I.o()) {
                            f4 *= -1.0f;
                        }
                        if (g5gVar.k != null && g5gVar.b == i8 && g5gVar.c == i4 && g5gVar.d == i3 && g5gVar.e == i5 && TextUtils.equals(g5gVar.a, str6) && g5gVar.f == i2 && (this.b1 == null || Math.abs(f4 - this.q1) < 0.001f)) {
                            ibd ibdVar = g5gVar.k;
                            vueVar222.l = ibdVar.id;
                            vueVar222.m = ibdVar.access_hash;
                        }
                    }
                    j2 = this.O1;
                    vueVar222.n = j2;
                    if (j2 != j && (c2 = getMessagesController().c2(this.O1)) != null) {
                        vueVar222.t = c2.wallpaper;
                    }
                    vueVar222.o = z;
                    gg7.w1(this.currentAccount).Q4(file2, vueVar222, str == null && this.O1 == j, 0L);
                    if (z5) {
                        z6 = true;
                    } else {
                        if (this.O1 != j) {
                            if (file2 == null || getMessagesController().P2 != vueVar222) {
                                z8 = false;
                                gf2.e(this.currentAccount).s(this.O1, null, vueVar222, this.v0, new ud((byte) 10));
                            } else {
                                mbdVar = new mbd();
                                kbd kbdVar = new kbd();
                                mbdVar.settings = kbdVar;
                                kbdVar.intensity = (int) (vueVar222.k * 100.0f);
                                kbdVar.blur = vueVar222.i;
                                kbdVar.motion = vueVar222.j;
                                mbdVar.uploadingImage = file2.getAbsolutePath();
                                Bitmap createBitmap2 = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                                Canvas canvas2 = new Canvas(createBitmap2);
                                float max = Math.max(50.0f / this.C0.getMeasuredWidth(), 50.0f / this.C0.getMeasuredHeight());
                                canvas2.scale(max, max);
                                int measuredHeight = this.C0.getMeasuredHeight();
                                int measuredWidth = this.C0.getMeasuredWidth();
                                exe exeVar = this.C0;
                                if (measuredHeight > measuredWidth) {
                                    f2 = f;
                                    canvas2.translate(f2, (-(exeVar.getMeasuredHeight() - this.C0.getMeasuredWidth())) / 2.0f);
                                } else {
                                    f2 = f;
                                    canvas2.translate((-(exeVar.getMeasuredWidth() - this.C0.getMeasuredHeight())) / 2.0f, f2);
                                }
                                float f5 = this.s1;
                                this.s1 = f2;
                                this.C0.draw(canvas2);
                                this.s1 = f5;
                                Utilities.blurBitmap(createBitmap2, 3);
                                mbdVar.stripedThumb = createBitmap2;
                                whc whcVar = new whc();
                                hba.B(this.currentAccount);
                                whcVar.random_id = hba.D();
                                whcVar.dialog_id = this.O1;
                                whcVar.unread = true;
                                whcVar.out = true;
                                int i12 = getUserConfig().i();
                                whcVar.id = i12;
                                whcVar.local_id = i12;
                                iqb O0 = getMessagesController().O0(Long.valueOf(-this.O1));
                                if (gd2.T(O0)) {
                                    snc sncVar = new snc();
                                    whcVar.from_id = sncVar;
                                    sncVar.channel_id = O0.id;
                                    snc sncVar2 = new snc();
                                    whcVar.peer_id = sncVar2;
                                    sncVar2.channel_id = O0.id;
                                } else {
                                    wnc wncVar = new wnc();
                                    whcVar.from_id = wncVar;
                                    wncVar.user_id = getUserConfig().e();
                                    wnc wncVar2 = new wnc();
                                    whcVar.peer_id = wncVar2;
                                    wncVar2.user_id = this.O1;
                                }
                                whcVar.flags |= 256;
                                whcVar.date = getConnectionsManager().getCurrentTime();
                                cdc cdcVar = new cdc();
                                whcVar.action = cdcVar;
                                cdcVar.wallpaper = mbdVar;
                                cdcVar.for_both = z;
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(new z77(this.currentAccount, whcVar, false, false));
                                new ArrayList().add(whcVar);
                                gg7.w1(this.currentAccount).E5(0, this.O1, arrayList);
                                if (this.O1 >= j) {
                                    t8d c22 = getMessagesController().c2(this.O1);
                                    if (c22 != null) {
                                        c22.wallpaper = mbdVar;
                                        ws7.f(this.currentAccount).k(ws7.G0, Long.valueOf(this.O1), c22);
                                    }
                                } else {
                                    lqb P0 = getMessagesController().P0(-this.O1);
                                    if (P0 != null) {
                                        P0.wallpaper = mbdVar;
                                        ws7 f6 = ws7.f(this.currentAccount);
                                        z8 = false;
                                        Object[] objArr = new Object[i];
                                        objArr[0] = P0;
                                        objArr[1] = 0;
                                        Boolean bool = Boolean.FALSE;
                                        objArr[2] = bool;
                                        objArr[3] = bool;
                                        f6.k(ws7.V, objArr);
                                    }
                                }
                                z8 = false;
                            }
                            this.i2 = true;
                            jxe jxeVar = this.N1;
                            if (jxeVar != null) {
                                jxeVar.a(mbdVar);
                            }
                            finishFragment();
                            z7 = z8;
                            if (z7) {
                                jxe jxeVar2 = this.N1;
                                if (jxeVar2 != null) {
                                    jxeVar2.a(mbdVar);
                                }
                                finishFragment();
                                return;
                            }
                            return;
                        }
                        ave.Z = getThemedColor(ave.Wc);
                        ave.I.v("t".equals(vueVar222.c) ? null : vueVar222);
                        z6 = true;
                        ave.t1(true);
                        if (!z4) {
                            sq5.z().N(Utilities.a(e.getAbsolutePath()) + "@100_100");
                        }
                    }
                    z7 = z6;
                    if (z7) {
                    }
                }
            }
            vueVar222.k = this.q1;
            obj2 = this.G1;
            if (obj2 instanceof g5g) {
            }
            j2 = this.O1;
            vueVar222.n = j2;
            if (j2 != j) {
                vueVar222.t = c2.wallpaper;
            }
            vueVar222.o = z;
            gg7.w1(this.currentAccount).Q4(file2, vueVar222, str == null && this.O1 == j, 0L);
            if (z5) {
            }
            z7 = z6;
            if (z7) {
            }
        }
        z3 = false;
        i = 4;
        if (this.K1) {
        }
        obj = this.G1;
        int i92222 = 45;
        if (obj instanceof mbd) {
        }
        vue vueVar2222 = new vue();
        vueVar2222.a = h2;
        vueVar2222.b = h;
        vueVar2222.c = str;
        vueVar2222.i = this.K1;
        vueVar2222.j = this.J1;
        vueVar2222.d = i8;
        vueVar2222.e = i4;
        vueVar2222.f = i3;
        vueVar2222.g = i5;
        vueVar2222.h = i2;
        if (this.R1) {
        }
        vueVar2222.k = this.q1;
        obj2 = this.G1;
        if (obj2 instanceof g5g) {
        }
        j2 = this.O1;
        vueVar2222.n = j2;
        if (j2 != j) {
        }
        vueVar2222.o = z;
        gg7.w1(this.currentAccount).Q4(file2, vueVar2222, str == null && this.O1 == j, 0L);
        if (z5) {
        }
        z7 = z6;
        if (z7) {
        }
    }

    public final void X0(boolean z) {
        byte b = this.b;
        if (b == 2) {
            if (z) {
                return;
            }
            finishFragment();
            return;
        }
        ave.o();
        ws7.e().n(this, ws7.I4);
        yue yueVar = this.w;
        if (b == 1) {
            if (this.l0) {
                yueVar.c = this.y;
                yueVar.d = this.H;
                yueVar.e = this.I;
                yueVar.f = this.J;
                yueVar.g = this.K;
                yueVar.h = this.L;
                yueVar.i = this.M;
                yueVar.j = this.N;
                yueVar.k = this.O;
                yueVar.l = this.P;
                yueVar.m = this.Q;
                yueVar.n = this.T;
                yueVar.o = this.S;
                yueVar.p = this.R;
            }
            ave.y1(this.j0, false, true, false, false, false);
        } else {
            if (yueVar != null) {
                ave.y1(this.j0, false, this.m0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).W(false, false);
            if (this.m0) {
                zue zueVar = this.j0;
                if (zueVar.b != null && ave.H.get(zueVar.k()) == null) {
                    new File(zueVar.b).delete();
                }
            }
        }
        if (z) {
            return;
        }
        finishFragment();
    }

    public final BitmapDrawable Y0(Drawable drawable) {
        WeakReference weakReference = this.k2;
        if (weakReference != null && weakReference.get() == drawable) {
            return this.l2;
        }
        WeakReference weakReference2 = this.k2;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.k2 = null;
        if (drawable == null || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0) {
            this.l2 = null;
            return null;
        }
        this.k2 = new WeakReference(drawable);
        int intrinsicWidth = (int) ((drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) * 24.0f);
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, 24, Bitmap.Config.ARGB_8888);
        drawable.setBounds(0, 0, intrinsicWidth, 24);
        ColorFilter colorFilter = drawable.getColorFilter();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(1.3f);
        pm.p2(colorMatrix, 0.94f);
        drawable.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        drawable.draw(new Canvas(createBitmap));
        drawable.setColorFilter(colorFilter);
        Utilities.blurBitmap(createBitmap, 3);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getParentActivity().getResources(), createBitmap);
        this.l2 = bitmapDrawable;
        bitmapDrawable.setFilterBitmap(true);
        return this.l2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0088, code lost:
    
        if (r0.p == r6.q1) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z0(boolean z) {
        if (this.b == 1) {
            yue yueVar = this.w;
            if (yueVar.c == this.y && yueVar.d == this.H && yueVar.e == this.I && yueVar.f == this.J && yueVar.g == this.K && yueVar.h == this.L && yueVar.i == this.M && yueVar.j == this.N && yueVar.k == this.O && yueVar.l == this.P && yueVar.m == this.Q && Math.abs(yueVar.p - this.R) <= 0.001f && yueVar.n == this.T) {
                String str = yueVar.o;
                mbd mbdVar = this.b1;
                if (str.equals(mbdVar != null ? mbdVar.slug : "")) {
                    if (this.b1 != null) {
                        if (yueVar.q == this.J1) {
                        }
                    }
                }
            }
            if (!z) {
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = rf6.M0(2131745473, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131745474, null);
            alertDialog$Builder.j(rf6.M0(2131745475, null), new jwe(this, (byte) 3));
            alertDialog$Builder.g(rf6.M0(2131747112, null), new jwe(this, (byte) 4));
            showDialog(bfVar);
            return false;
        }
        return true;
    }

    public final void a1() {
        int themedColor;
        s52 s52Var = this.e;
        int i = 0;
        if (s52Var != null) {
            s52Var.J(getThemedColor(ave.A8));
            this.e.P(getThemedColor(ave.y8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(ave.X5)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        swe sweVar = this.H0;
        if (sweVar != null) {
            sweVar.invalidate();
        }
        if (this.u1 != null) {
            fo5 fo5Var = this.parentLayout;
            if (fo5Var == null || fo5Var.getBottomSheet() == null) {
                setNavigationBarColor(getThemedColor(ave.b5));
            } else {
                this.parentLayout.getBottomSheet().E(getThemedColor(ave.b5));
                if (this.b == 2 && this.O1 != 0) {
                    this.parentLayout.getBottomSheet().t0(-16777216);
                }
            }
        }
        if (this.O0 != null) {
            int i2 = 0;
            while (true) {
                j4g[] j4gVarArr = this.O0;
                if (i2 >= j4gVarArr.length) {
                    break;
                }
                j4g j4gVar = j4gVarArr[i2];
                if (j4gVar != null) {
                    j4gVar.invalidate();
                }
                i2++;
            }
        }
        if (this.P0 != null) {
            while (true) {
                j4g[] j4gVarArr2 = this.P0;
                if (i >= j4gVarArr2.length) {
                    break;
                }
                j4g j4gVar2 = j4gVarArr2[i];
                if (j4gVar2 != null) {
                    j4gVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.j2;
        if (textView != null) {
            bwe.X(textView, ave.A6, this.a);
        }
        q qVar = this.a0;
        if (qVar != null) {
            qVar.invalidate();
        }
        ds4 ds4Var = this.u0;
        if (ds4Var != null) {
            ds4Var.updateColors();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.c5));
        hashSet.add(Integer.valueOf(ave.b5));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.Yb));
        hashSet.add(Integer.valueOf(ave.Zd));
        hashSet.add(Integer.valueOf(ave.dc));
        hashSet.add(Integer.valueOf(ave.Yd));
        hashSet.add(Integer.valueOf(ave.Qb));
        hashSet.add(Integer.valueOf(ave.Ld));
        hashSet.add(Integer.valueOf(ave.Ob));
        hashSet.add(Integer.valueOf(ave.Jd));
        hashSet.add(Integer.valueOf(ave.Lb));
        hashSet.add(Integer.valueOf(ave.Fd));
        hashSet.add(Integer.valueOf(ave.dd));
        hashSet.add(Integer.valueOf(ave.xb));
        hashSet.add(Integer.valueOf(ave.wb));
        hashSet.add(Integer.valueOf(ave.vb));
        hashSet.add(Integer.valueOf(ave.ub));
        hashSet.add(Integer.valueOf(ave.Qc));
        hashSet.add(Integer.valueOf(ave.Pc));
        hashSet.add(Integer.valueOf(ave.nb));
        hashSet.add(Integer.valueOf(ave.mb));
        hashSet.add(Integer.valueOf(ave.lb));
        hashSet.add(Integer.valueOf(ave.na));
        hashSet.add(Integer.valueOf(ave.Oc));
        hashSet.add(Integer.valueOf(ave.la));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.Ej));
        hashSet.add(Integer.valueOf(ave.Cj));
        hashSet.add(Integer.valueOf(ave.De));
        hashSet.add(Integer.valueOf(ave.Ee));
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.v8));
    }

    public final int b1() {
        return gd2.U(this.currentAccount, -this.O1) ? getMessagesController().r4.y2.f() : getMessagesController().r4.q2.f();
    }

    public final ArrayList c1() {
        q20 q20Var = new q20(this, (byte) 22);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.o0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.m8));
        arrayList.add(new dwe(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.w8));
        arrayList.add(new dwe(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.x8));
        arrayList.add(new dwe(this.x0, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var, ave.A8));
        arrayList.add(new dwe(this.x0, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var, ave.y8));
        q qVar = this.a0;
        if (qVar != null) {
            t7 t7Var = qVar.M;
            EditTextBoldCursor[] editTextBoldCursorArr = qVar.I;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new dwe(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.F6));
                arrayList.add(new dwe(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.e6));
                arrayList.add(new dwe(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.f6));
            }
            arrayList.add(new dwe(qVar.J, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.C5));
            if (t7Var != null) {
                q20 q20Var2 = new q20(qVar, (byte) 5);
                arrayList.add(new dwe(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var2, ave.A6));
                arrayList.add(new dwe(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var2, ave.y8));
                arrayList.add(new dwe(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var2, ave.z8));
                arrayList.add(new dwe(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var2, ave.A8));
            }
        }
        FrameLayout[] frameLayoutArr = this.Q0;
        if (frameLayoutArr != null) {
            for (int i2 = 0; i2 < frameLayoutArr.length; i2++) {
            }
            for (int i3 = 0; i3 < this.T0.length; i3++) {
            }
            for (int i4 = 0; i4 < this.S0.length; i4++) {
            }
            for (int i5 = 0; i5 < this.R0.length; i5++) {
            }
            oue oueVar = this.W;
            oue oueVar2 = this.Y;
            arrayList.add(new dwe(this.z0, 0, new Class[]{hc2.class}, (Paint) null, new Drawable[]{oueVar, oueVar2}, (cwe) null, ave.ob));
            arrayList.add(new dwe(this.z0, 0, new Class[]{hc2.class}, (Paint) null, new Drawable[]{oueVar, oueVar2}, (cwe) null, ave.pb));
            arrayList.add(new dwe(this.z0, 0, new Class[]{hc2.class}, (Paint) null, new Drawable[]{oueVar, oueVar2}, (cwe) null, ave.qb));
            arrayList.add(new dwe(this.z0, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Hd));
            arrayList.add(new dwe(this.z0, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Nb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((dwe) arrayList.get(i6)).n = this.a;
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (r7.pattern == false) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0fb9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0e24  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x075e  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x084a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x08c8  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0910  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0920 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x08e1  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0927 A[EDGE_INSN: B:246:0x0927->B:247:0x0927 BREAK  A[LOOP:2: B:197:0x0846->B:223:0x0920], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x092c  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0a55  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0db6  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0dc0  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0a62  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0a52  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0840  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x06ee  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01a7 A[LOOP:0: B:45:0x01a3->B:47:0x01a7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01d2 A[EDGE_INSN: B:48:0x01d2->B:49:0x01d2 BREAK  A[LOOP:0: B:45:0x01a3->B:47:0x01a7], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0e21  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0e61  */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v26 */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        boolean z;
        fo5 fo5Var;
        byte b;
        byte b2;
        int i;
        exe[] exeVarArr;
        boolean z2;
        zue zueVar;
        byte b3;
        int i2;
        float f;
        int i3;
        yue yueVar;
        float f2;
        Object obj;
        int i4;
        byte b4;
        String[] strArr;
        int i5;
        final int i6;
        wwe wweVar;
        byte b5;
        byte b6;
        final int i7;
        FrameLayout.LayoutParams e;
        float f3;
        float f4;
        Rect rect;
        ?? r11;
        final byte b7;
        fo5 fo5Var2;
        int i8;
        this.W.p = getResourceProvider();
        this.X.p = getResourceProvider();
        this.Y.p = getResourceProvider();
        this.Z.p = getResourceProvider();
        byte b8 = 1;
        this.hasOwnBackground = true;
        gxe gxeVar = this.u1;
        byte b9 = 0;
        boolean z3 = (gxeVar == null || this.O1 == 0) ? false : true;
        this.Q1 = z3;
        if (z3) {
            Object obj2 = this.G1;
            if (!(obj2 instanceof h5g)) {
                if (obj2 instanceof mbd) {
                    mbd mbdVar = (mbd) obj2;
                    if (mbdVar.document != null) {
                    }
                }
            }
            z = true;
            this.R1 = z;
            if (z) {
                this.t1 = gxeVar.a() ? 1.0f : 0.0f;
            }
            fo5Var = this.parentLayout;
            if (fo5Var != null && ((ActionBarLayout) fo5Var).y()) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.r0 = new FrameLayout(context);
            b = 3;
            if (this.R1 && oia.Q < 3) {
                pm.i3(new hwe(this, b), 2000L);
            }
            this.actionBar.y().a(0, R.drawable.outline_header_search).N().L(new cxe()).setSearchFieldHint(rf6.L0(2131745365));
            this.actionBar.setBackButtonDrawable(new r57());
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitle(rf6.L0(2131743585));
            kna knaVar = new kna((byte) 9, context, this);
            this.r0 = knaVar;
            bwe.h(ave.X5, getResourceProvider(), knaVar);
            this.r0.addView(this.actionBar, g2i.c(-2.0f, -1));
            rb9 rb9Var = new rb9(context);
            this.s0 = rb9Var;
            rb9Var.setVerticalScrollBarEnabled(true);
            this.s0.setItemAnimator(null);
            this.s0.setLayoutAnimation(null);
            this.s0.setLayoutManager(new l86(1, false));
            this.s0.setVerticalScrollbarPosition(!rf6.a0 ? 1 : 2);
            rb9 rb9Var2 = this.s0;
            b2 = this.b;
            rb9Var2.setPadding(0, 0, 0, pm.M(b2 == 0 ? 12.0f : 0.0f));
            this.s0.setOnItemClickListener(new n5(b9));
            this.r0.addView(this.s0, g2i.e(-1, -1, 51));
            ds4 ds4Var = new ds4(context, this.resourceProvider);
            this.u0 = ds4Var;
            ds4Var.setImageResource(R.drawable.floating_pencil);
            this.r0.addView(this.u0, ds4.b());
            qma qmaVar = new qma(context);
            this.t0 = qmaVar;
            this.s0.setAdapter(qmaVar);
            this.y0 = new m7((byte) 4, context, (Object) this);
            this.A0 = new hxe(this, context);
            this.x0 = createActionBar(context);
            if (pm.S1()) {
                this.x0.setOccupyStatusBar(false);
            }
            this.x0.setBackButtonDrawable(new ze0(false));
            this.x0.setActionBarMenuOnItemClick(new po8(this, (byte) 26));
            i = 0;
            while (true) {
                exeVarArr = this.B0;
                if (i < 2) {
                    break;
                }
                exeVarArr[i] = new exe(this, (Activity) getContext());
                this.y0.addView(exeVarArr[i], g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                i++;
            }
            exe exeVar = exeVarArr[0];
            this.C0 = exeVar;
            exeVar.setVisibility(0);
            exeVarArr[1].setVisibility(8);
            if (b2 == 2) {
                this.C0.getImageReceiver().k1 = new jwe(this, b9);
            }
            z2 = this.A0.e;
            zue zueVar2 = this.j0;
            if (z2) {
                zueVar = zueVar2;
                if (b2 == 2) {
                    long j = this.O1;
                    a aVar = this.x0;
                    if (j != 0) {
                        aVar.setTitle(rf6.L0(2131742261));
                    } else {
                        aVar.setTitle(rf6.L0(2131753695));
                    }
                    t6 y = this.x0.y();
                    Object obj3 = this.G1;
                    if ((obj3 instanceof h5g) && ((h5g) obj3).e != null) {
                        y.a(7, R.drawable.msg_header_draw);
                    }
                    b3 = b2;
                    if (this.O1 == 0) {
                        boolean z4 = n21.a;
                        Object obj4 = this.G1;
                        if (((obj4 instanceof g5g) && !"d".equals(((g5g) obj4).a)) || (this.G1 instanceof mbd)) {
                            y.a(5, R.drawable.msg_header_share);
                        }
                    }
                    if (this.O1 != 0 && this.Q1) {
                        a79 a79Var = new a79(R.raw.sun, pm.M(28.0f), pm.M(28.0f), true, null);
                        this.S1 = a79Var;
                        this.T1 = y.c(6, a79Var);
                        this.S1.h = true;
                        gxe gxeVar2 = this.u1;
                        if (gxeVar2 == null || gxeVar2.a()) {
                            this.S1.I(35);
                            this.S1.L(36);
                        } else {
                            this.S1.L(0);
                            this.S1.I(0);
                        }
                        this.S1.d0 = true;
                        int t0 = ave.t0(ave.D9);
                        this.S1.M(t0, "Sunny");
                        this.S1.M(t0, "Path 6");
                        this.S1.M(t0, "Path");
                        this.S1.M(t0, "Path 5");
                        this.S1.j();
                    }
                } else {
                    b3 = b2;
                    if (b3 == 1) {
                        t6 y2 = this.x0.y();
                        this.f = y2.d(4, rf6.L0(2131745475));
                        s52 s52Var = new s52(this, context, y2);
                        this.e = s52Var;
                        s52Var.setSubMenuOpenSide(1);
                        this.e.g(2, rf6.L0(2131751939));
                        this.e.g(1, rf6.L0(2131751938));
                        this.e.g(3, rf6.L0(2131751937));
                        s52 s52Var2 = this.e;
                        s52Var2.V = false;
                        s52Var2.setForceSmoothKeyboard(true);
                        this.x0.addView(this.e, g2i.d(-2, -1.0f, 51, pm.S1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
                        final byte b10 = 2;
                        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: iwe
                            public final /* synthetic */ kxe b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b11 = b10;
                                kxe kxeVar = this.b;
                                switch (b11) {
                                    case 0:
                                        kxeVar.X0(false);
                                        break;
                                    case 1:
                                        kxeVar.h1();
                                        break;
                                    case 2:
                                        kxeVar.e.V(null, null);
                                        break;
                                    case 3:
                                        kxeVar.W0(false);
                                        break;
                                    default:
                                        kxeVar.W0(true);
                                        break;
                                }
                            }
                        });
                        TextView textView = new TextView(context);
                        this.h = textView;
                        textView.setImportantForAccessibility(2);
                        this.h.setGravity(3);
                        this.h.setSingleLine(true);
                        this.h.setLines(1);
                        this.h.setMaxLines(1);
                        this.h.setEllipsize(TextUtils.TruncateAt.END);
                        TextView textView2 = this.h;
                        int i9 = ave.u8;
                        bwe.X(textView2, i9, getResourceProvider());
                        this.h.setTypeface(pm.o());
                        this.h.setText(rf6.L0(2131751938));
                        Drawable mutate = context.getResources().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                        bwe.x(this.h, mutate, i9, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        this.h.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
                        this.h.setCompoundDrawablePadding(pm.M(4.0f));
                        this.h.setPadding(0, 0, pm.M(10.0f), 0);
                        this.e.addView(this.h, g2i.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 1.0f));
                    } else {
                        c1d c1dVar = zueVar.J;
                        String l = c1dVar != null ? c1dVar.title : zueVar.l();
                        int lastIndexOf = l.lastIndexOf(".attheme");
                        if (lastIndexOf >= 0) {
                            l = l.substring(0, lastIndexOf);
                        }
                        this.x0.setTitle(l);
                        c1d c1dVar2 = zueVar.J;
                        if (c1dVar2 == null || (i2 = c1dVar2.installs_count) <= 0) {
                            this.x0.setSubtitle(rf6.w((System.currentTimeMillis() / 1000) - 3600, null));
                        } else {
                            this.x0.setSubtitle(rf6.G(i2, "ThemeInstallCount", new Object[0]));
                        }
                    }
                }
            } else {
                this.x0.setTitle("Telegram Beta Chat");
                this.x0.setSubtitle(rf6.G(505, "Members", new Object[0]));
                zueVar = zueVar2;
                b3 = b2;
            }
            this.z0 = new qwe(this, context);
            rwe rweVar = new rwe(this);
            rweVar.C = false;
            this.z0.setItemAnimator(rweVar);
            this.z0.setVerticalScrollBarEnabled(true);
            this.z0.setOverScrollMode(2);
            qwe qweVar = this.z0;
            if (b3 != 2) {
                qweVar.setPadding(0, pm.M(4.0f), 0, (pm.M(72 + ((this.P1 || this.O1 <= 0) ? 0 : 58)) - 12) + (e1() ? pm.n : 0));
            } else if (b3 == 1) {
                qweVar.setPadding(0, pm.M(4.0f), 0, pm.M(16.0f));
            } else {
                qweVar.setPadding(0, pm.M(4.0f), 0, pm.M(4.0f));
            }
            this.z0.setClipToPadding(false);
            this.z0.setLayoutManager(new l86(1, true));
            this.z0.setVerticalScrollbarPosition(!rf6.a0 ? 1 : 2);
            m7 m7Var = this.y0;
            qwe qweVar2 = this.z0;
            if (b3 != 1) {
                m7Var.addView(qweVar2, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 273.0f));
                this.z0.setOnItemClickListener(new jwe(this, b8));
                f = 16.0f;
                i3 = -1;
            } else {
                f = 16.0f;
                i3 = -1;
                m7Var.addView(qweVar2, g2i.e(-1, -1, 51));
            }
            this.z0.setOnScrollListener(new pma(this, (byte) 11));
            this.y0.addView(this.x0, g2i.c(-2.0f, i3));
            w4g w4gVar = new w4g(context);
            this.A1 = w4gVar;
            w4gVar.n = new jwe(this, (byte) 2);
            yue yueVar2 = this.w;
            if (b3 != 1 || b3 == 2) {
                if (b3 != 2) {
                    swe sweVar = new swe(this, context, e1());
                    this.H0 = sweVar;
                    sweVar.setWillNotDraw(false);
                    this.H0.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(12.0f) + (e1() ? pm.n : 0));
                    this.y0.addView(this.H0, g2i.e(-1, 0, 81));
                    fxe fxeVar = new fxe(this, context);
                    this.E1 = fxeVar;
                    u8i.b(fxeVar, 0.033f, 1.2f);
                    v1(false);
                    final byte b11 = 3;
                    this.E1.setOnClickListener(new View.OnClickListener(this) { // from class: iwe
                        public final /* synthetic */ kxe b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b112 = b11;
                            kxe kxeVar = this.b;
                            switch (b112) {
                                case 0:
                                    kxeVar.X0(false);
                                    break;
                                case 1:
                                    kxeVar.h1();
                                    break;
                                case 2:
                                    kxeVar.e.V(null, null);
                                    break;
                                case 3:
                                    kxeVar.W0(false);
                                    break;
                                default:
                                    kxeVar.W0(true);
                                    break;
                            }
                        }
                    });
                    yueVar = yueVar2;
                    if (this.O1 <= 0 || this.P1 || this.v0 != null) {
                        f2 = 14.0f;
                        this.H0.addView(this.E1, g2i.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    } else {
                        fxe fxeVar2 = new fxe(this, context);
                        this.F1 = fxeVar2;
                        u8i.b(fxeVar2, 0.033f, 1.2f);
                        s8d b22 = getMessagesController().b2(Long.valueOf(this.O1));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
                        if (!getUserConfig().p()) {
                            spannableStringBuilder.append((CharSequence) "l ");
                            spannableStringBuilder.setSpan(new fn2(R.drawable.msg_mini_lock3), 0, 1, 33);
                        }
                        spannableStringBuilder.append((CharSequence) rf6.Z(2131754164, iif.r(b22)));
                        this.F1.c(spannableStringBuilder);
                        try {
                            fxe fxeVar3 = this.F1;
                            fxeVar3.c(wx3.l(fxeVar3.a(), this.F1.a.g(), false));
                        } catch (Exception unused) {
                        }
                        fxe fxeVar4 = this.F1;
                        final byte b12 = 4;
                        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: iwe
                            public final /* synthetic */ kxe b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b112 = b12;
                                kxe kxeVar = this.b;
                                switch (b112) {
                                    case 0:
                                        kxeVar.X0(false);
                                        break;
                                    case 1:
                                        kxeVar.h1();
                                        break;
                                    case 2:
                                        kxeVar.e.V(null, null);
                                        break;
                                    case 3:
                                        kxeVar.W0(false);
                                        break;
                                    default:
                                        kxeVar.W0(true);
                                        break;
                                }
                            }
                        };
                        f2 = 14.0f;
                        fxeVar4.setOnClickListener(onClickListener);
                        this.H0.addView(this.E1, g2i.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 58.0f));
                        this.H0.addView(this.F1, g2i.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    }
                    if (this.R1) {
                        qe8 qe8Var = new qe8(this, (Activity) getContext());
                        this.V1 = qe8Var;
                        qe8Var.setPadding(pm.M(f), pm.M(f), pm.M(f), pm.M(f));
                        this.y0.addView(this.V1, g2i.e(ws7.y3, 76, 49));
                        twe tweVar = new twe(getContext(), 3);
                        this.W1 = tweVar;
                        tweVar.c(this.s1);
                        this.W1.b();
                        twe tweVar2 = this.W1;
                        tweVar2.h = new kwe(this, b9);
                        this.V1.addView(tweVar2);
                        gxe gxeVar3 = this.u1;
                        if (gxeVar3 != null) {
                            this.W1.setVisibility(gxeVar3.a() ? 0 : 8);
                            this.W1.setAlpha(this.u1.a() ? 1.0f : 0.0f);
                            this.W1.c(this.u1.a() ? this.s1 : 0.0f);
                        }
                    }
                } else {
                    yueVar = yueVar2;
                    f2 = 14.0f;
                }
                Rect rect2 = new Rect();
                Drawable e2 = c50.e(context, R.drawable.sheet_shadow_round);
                this.r = e2;
                e2.getPadding(rect2);
                Drawable drawable = this.r;
                int themedColor = getThemedColor(ave.X5);
                this.s = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                dd8.n(new TextPaint(1), pm.M(f2));
                obj = this.G1;
                if (b3 != 1 || (obj instanceof g5g)) {
                    if ((obj instanceof g5g) || !"d".equals(((g5g) obj).a)) {
                        i4 = 3;
                        String[] strArr2 = new String[i4];
                        int[] iArr = new int[i4];
                        this.O0 = new j4g[i4];
                        if (i4 != 0) {
                            this.D0 = new FrameLayout(context);
                            if (b3 == 1 || (this.G1 instanceof g5g)) {
                                strArr2[0] = rf6.L0(2131753699);
                                strArr2[1] = rf6.L0(2131753696);
                                strArr2[2] = rf6.L0(2131753697);
                            } else {
                                strArr2[0] = rf6.L0(2131753704);
                                strArr2[1] = rf6.L0(2131753697);
                            }
                            b4 = 1;
                            i5 = 0;
                            int i10 = 0;
                            while (i10 < i4) {
                                int ceil = (int) Math.ceil(r8.measureText(strArr2[i10]));
                                iArr[i10] = ceil;
                                i5 = Math.max(i5, ceil);
                                i10++;
                                strArr2 = strArr2;
                            }
                            strArr = strArr2;
                            uwe uweVar = new uwe(this, context, (byte) 0);
                            this.I0 = uweVar;
                            uweVar.setWillNotDraw(false);
                            this.I0.setVisibility(this.g1 != 0 ? 0 : 4);
                            this.I0.setScaleX(this.g1 != 0 ? 1.0f : 0.1f);
                            this.I0.setScaleY(this.g1 != 0 ? 1.0f : 0.1f);
                            this.I0.setAlpha(this.g1 != 0 ? 1.0f : 0.0f);
                            this.I0.setTag(this.g1 != 0 ? 1 : null);
                            this.D0.addView(this.I0, g2i.e(48, 48, 17));
                            this.I0.setOnClickListener(new vwe(this, b9));
                            ImageView imageView = new ImageView(context);
                            this.K0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.K0.setImageResource(R.drawable.bg_rotate_large);
                            this.I0.addView(this.K0, g2i.e(-2, -2, 17));
                        } else {
                            b4 = 1;
                            strArr = strArr2;
                            i5 = 0;
                        }
                        i6 = 0;
                        while (true) {
                            wweVar = this.a;
                            if (i6 >= i4) {
                                break;
                            }
                            this.O0[i6] = new j4g(context, ((b3 == b4 || (this.G1 instanceof g5g)) && i6 == 0) ? b9 : 1, this.C0, wweVar);
                            this.O0[i6].setBackgroundColor(this.e1);
                            j4g j4gVar = this.O0[i6];
                            String str = strArr[i6];
                            int i11 = iArr[i6];
                            j4gVar.h = str;
                            j4gVar.n = i11;
                            j4gVar.r = i5;
                            int i12 = 1;
                            if (b3 != 1) {
                                if (this.G1 instanceof g5g) {
                                    i12 = 1;
                                } else {
                                    j4gVar.a(i6 == 0 ? this.K1 : this.J1, false);
                                    int M = pm.M(56.0f) + i5;
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, -2);
                                    layoutParams.gravity = 17;
                                    if (i4 != 3) {
                                        if (i6 == 0 || i6 == 2) {
                                            layoutParams.leftMargin = pm.M(10.0f) + (M / 2);
                                        } else {
                                            layoutParams.rightMargin = pm.M(10.0f) + (M / 2);
                                        }
                                    } else if (i6 == 1) {
                                        layoutParams.leftMargin = pm.M(10.0f) + (M / 2);
                                    } else {
                                        layoutParams.rightMargin = pm.M(10.0f) + (M / 2);
                                    }
                                    this.D0.addView(this.O0[i6], layoutParams);
                                    final j4g j4gVar2 = this.O0[i6];
                                    final byte b13 = 0;
                                    j4gVar2.setOnClickListener(new View.OnClickListener(this) { // from class: lwe
                                        public final /* synthetic */ kxe b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b14 = b13;
                                            j4g j4gVar3 = j4gVar2;
                                            int i13 = i6;
                                            kxe kxeVar = this.b;
                                            switch (b14) {
                                                case 0:
                                                    byte b15 = kxeVar.b;
                                                    FrameLayout[] frameLayoutArr = kxeVar.Q0;
                                                    if (kxeVar.D0.getAlpha() == 1.0f && kxeVar.w1 == null) {
                                                        if ((b15 != 1 && !(kxeVar.G1 instanceof g5g)) || i13 != 2) {
                                                            if (i13 != 1 || (b15 != 1 && !(kxeVar.G1 instanceof g5g))) {
                                                                if (!(kxeVar.G1 instanceof g5g)) {
                                                                    if (b15 != 1) {
                                                                        j4gVar3.a(!j4gVar3.w, true);
                                                                        boolean z5 = j4gVar3.w;
                                                                        if (i13 != 0) {
                                                                            kxeVar.J1 = z5;
                                                                            kxeVar.A1.b(z5);
                                                                            kxeVar.V0();
                                                                            break;
                                                                        } else {
                                                                            kxeVar.K1 = z5;
                                                                            if (z5) {
                                                                                kxeVar.C0.getImageReceiver().Y0 = true;
                                                                            }
                                                                            kxeVar.w1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    kxeVar.t1(i13, frameLayoutArr[i13].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (kxeVar.O0[1].w) {
                                                                    kxeVar.d1 = kxeVar.b1;
                                                                    kxeVar.C0.setImageDrawable(null);
                                                                    kxeVar.b1 = null;
                                                                    kxeVar.J1 = false;
                                                                    kxeVar.x1();
                                                                    kxeVar.V0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b15 == 1) {
                                                                            kxeVar.t1(0, true, true);
                                                                        } else {
                                                                            kxeVar.t1(i13, frameLayoutArr[i13].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    kxeVar.m1(kxeVar.d1 != null ? -1 : 0);
                                                                    if (b15 == 1) {
                                                                        kxeVar.t1(1, true, true);
                                                                    } else {
                                                                        kxeVar.t1(i13, frameLayoutArr[i13].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                kxeVar.O0[1].a(kxeVar.b1 != null, true);
                                                                kxeVar.B1();
                                                                kxeVar.U0.n1();
                                                                kxeVar.z1();
                                                                break;
                                                            }
                                                        } else {
                                                            j4gVar3.a(!j4gVar3.w, true);
                                                            boolean z6 = j4gVar3.w;
                                                            kxeVar.J1 = z6;
                                                            kxeVar.A1.b(z6);
                                                            kxeVar.V0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (kxeVar.E0.getAlpha() == 1.0f && i13 == 0) {
                                                        j4gVar3.a(!j4gVar3.w, true);
                                                        kxeVar.w.i = j4gVar3.w;
                                                        ave.s1(true, true);
                                                        kxeVar.z0.n1();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    if (i6 != 2) {
                                        this.O0[i6].setAlpha(0.0f);
                                        this.O0[i6].setVisibility(4);
                                    }
                                    i6++;
                                    b9 = 0;
                                    b4 = 1;
                                }
                            }
                            if (i6 == i12) {
                                j4gVar.a((this.b1 == null && (yueVar == null || TextUtils.isEmpty(yueVar.o))) ? false : true, false);
                            } else if (i6 == 2) {
                                j4gVar.a(this.J1, false);
                            }
                            int M2 = pm.M(56.0f) + i5;
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(M2, -2);
                            layoutParams2.gravity = 17;
                            if (i4 != 3) {
                            }
                            this.D0.addView(this.O0[i6], layoutParams2);
                            final j4g j4gVar22 = this.O0[i6];
                            final byte b132 = 0;
                            j4gVar22.setOnClickListener(new View.OnClickListener(this) { // from class: lwe
                                public final /* synthetic */ kxe b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b14 = b132;
                                    j4g j4gVar3 = j4gVar22;
                                    int i13 = i6;
                                    kxe kxeVar = this.b;
                                    switch (b14) {
                                        case 0:
                                            byte b15 = kxeVar.b;
                                            FrameLayout[] frameLayoutArr = kxeVar.Q0;
                                            if (kxeVar.D0.getAlpha() == 1.0f && kxeVar.w1 == null) {
                                                if ((b15 != 1 && !(kxeVar.G1 instanceof g5g)) || i13 != 2) {
                                                    if (i13 != 1 || (b15 != 1 && !(kxeVar.G1 instanceof g5g))) {
                                                        if (!(kxeVar.G1 instanceof g5g)) {
                                                            if (b15 != 1) {
                                                                j4gVar3.a(!j4gVar3.w, true);
                                                                boolean z5 = j4gVar3.w;
                                                                if (i13 != 0) {
                                                                    kxeVar.J1 = z5;
                                                                    kxeVar.A1.b(z5);
                                                                    kxeVar.V0();
                                                                    break;
                                                                } else {
                                                                    kxeVar.K1 = z5;
                                                                    if (z5) {
                                                                        kxeVar.C0.getImageReceiver().Y0 = true;
                                                                    }
                                                                    kxeVar.w1();
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            kxeVar.t1(i13, frameLayoutArr[i13].getVisibility() != 0, true);
                                                            break;
                                                        }
                                                    } else {
                                                        if (kxeVar.O0[1].w) {
                                                            kxeVar.d1 = kxeVar.b1;
                                                            kxeVar.C0.setImageDrawable(null);
                                                            kxeVar.b1 = null;
                                                            kxeVar.J1 = false;
                                                            kxeVar.x1();
                                                            kxeVar.V0();
                                                            if (frameLayoutArr[1].getVisibility() == 0) {
                                                                if (b15 == 1) {
                                                                    kxeVar.t1(0, true, true);
                                                                } else {
                                                                    kxeVar.t1(i13, frameLayoutArr[i13].getVisibility() != 0, true);
                                                                }
                                                            }
                                                        } else {
                                                            kxeVar.m1(kxeVar.d1 != null ? -1 : 0);
                                                            if (b15 == 1) {
                                                                kxeVar.t1(1, true, true);
                                                            } else {
                                                                kxeVar.t1(i13, frameLayoutArr[i13].getVisibility() != 0, true);
                                                            }
                                                        }
                                                        kxeVar.O0[1].a(kxeVar.b1 != null, true);
                                                        kxeVar.B1();
                                                        kxeVar.U0.n1();
                                                        kxeVar.z1();
                                                        break;
                                                    }
                                                } else {
                                                    j4gVar3.a(!j4gVar3.w, true);
                                                    boolean z6 = j4gVar3.w;
                                                    kxeVar.J1 = z6;
                                                    kxeVar.A1.b(z6);
                                                    kxeVar.V0();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (kxeVar.E0.getAlpha() == 1.0f && i13 == 0) {
                                                j4gVar3.a(!j4gVar3.w, true);
                                                kxeVar.w.i = j4gVar3.w;
                                                ave.s1(true, true);
                                                kxeVar.z0.n1();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            if (i6 != 2) {
                            }
                            i6++;
                            b9 = 0;
                            b4 = 1;
                        }
                        b5 = b4;
                        if (b3 == b5) {
                            int[] iArr2 = new int[2];
                            this.P0 = new j4g[2];
                            this.E0 = new FrameLayout(context);
                            String[] strArr3 = {rf6.L0(2131753706), rf6.L0(2131753699)};
                            int i13 = 0;
                            int i14 = 0;
                            for (int i15 = 2; i13 < i15; i15 = 2) {
                                int ceil2 = (int) Math.ceil(r8.measureText(strArr3[i13]));
                                iArr2[i13] = ceil2;
                                i14 = Math.max(i14, ceil2);
                                i13++;
                                strArr3 = strArr3;
                            }
                            String[] strArr4 = strArr3;
                            if (yueVar != null) {
                                uwe uweVar2 = new uwe(this, context, (byte) 1);
                                this.J0 = uweVar2;
                                uweVar2.setWillNotDraw(false);
                                this.J0.setVisibility(yueVar.f != 0 ? 0 : 4);
                                this.J0.setScaleX(yueVar.f != 0 ? 1.0f : 0.1f);
                                this.J0.setScaleY(yueVar.f != 0 ? 1.0f : 0.1f);
                                this.J0.setAlpha(yueVar.f != 0 ? 1.0f : 0.0f);
                                this.E0.addView(this.J0, g2i.e(48, 48, 17));
                                this.J0.setOnClickListener(new vwe(this, (byte) 1));
                                ImageView imageView2 = new ImageView(context);
                                this.L0 = imageView2;
                                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                                this.L0.setImageResource(R.drawable.bg_rotate_large);
                                this.J0.addView(this.L0, g2i.e(-2, -2, 17));
                                final int i16 = 0;
                                while (i16 < 2) {
                                    this.P0[i16] = new j4g(context, i16 == 0, this.C0, wweVar);
                                    j4g j4gVar3 = this.P0[i16];
                                    String str2 = strArr4[i16];
                                    int i17 = iArr2[i16];
                                    j4gVar3.h = str2;
                                    j4gVar3.n = i17;
                                    j4gVar3.r = i14;
                                    if (i16 == 0) {
                                        j4gVar3.a(yueVar.i, false);
                                    }
                                    int M3 = pm.M(56.0f) + i14;
                                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(M3, -2);
                                    layoutParams3.gravity = 17;
                                    if (i16 == 1) {
                                        layoutParams3.leftMargin = pm.M(10.0f) + (M3 / 2);
                                    } else {
                                        layoutParams3.rightMargin = pm.M(10.0f) + (M3 / 2);
                                    }
                                    this.E0.addView(this.P0[i16], layoutParams3);
                                    final j4g j4gVar4 = this.P0[i16];
                                    final byte b14 = 1;
                                    j4gVar4.setOnClickListener(new View.OnClickListener(this) { // from class: lwe
                                        public final /* synthetic */ kxe b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b142 = b14;
                                            j4g j4gVar32 = j4gVar4;
                                            int i132 = i16;
                                            kxe kxeVar = this.b;
                                            switch (b142) {
                                                case 0:
                                                    byte b15 = kxeVar.b;
                                                    FrameLayout[] frameLayoutArr = kxeVar.Q0;
                                                    if (kxeVar.D0.getAlpha() == 1.0f && kxeVar.w1 == null) {
                                                        if ((b15 != 1 && !(kxeVar.G1 instanceof g5g)) || i132 != 2) {
                                                            if (i132 != 1 || (b15 != 1 && !(kxeVar.G1 instanceof g5g))) {
                                                                if (!(kxeVar.G1 instanceof g5g)) {
                                                                    if (b15 != 1) {
                                                                        j4gVar32.a(!j4gVar32.w, true);
                                                                        boolean z5 = j4gVar32.w;
                                                                        if (i132 != 0) {
                                                                            kxeVar.J1 = z5;
                                                                            kxeVar.A1.b(z5);
                                                                            kxeVar.V0();
                                                                            break;
                                                                        } else {
                                                                            kxeVar.K1 = z5;
                                                                            if (z5) {
                                                                                kxeVar.C0.getImageReceiver().Y0 = true;
                                                                            }
                                                                            kxeVar.w1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    kxeVar.t1(i132, frameLayoutArr[i132].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (kxeVar.O0[1].w) {
                                                                    kxeVar.d1 = kxeVar.b1;
                                                                    kxeVar.C0.setImageDrawable(null);
                                                                    kxeVar.b1 = null;
                                                                    kxeVar.J1 = false;
                                                                    kxeVar.x1();
                                                                    kxeVar.V0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b15 == 1) {
                                                                            kxeVar.t1(0, true, true);
                                                                        } else {
                                                                            kxeVar.t1(i132, frameLayoutArr[i132].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    kxeVar.m1(kxeVar.d1 != null ? -1 : 0);
                                                                    if (b15 == 1) {
                                                                        kxeVar.t1(1, true, true);
                                                                    } else {
                                                                        kxeVar.t1(i132, frameLayoutArr[i132].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                kxeVar.O0[1].a(kxeVar.b1 != null, true);
                                                                kxeVar.B1();
                                                                kxeVar.U0.n1();
                                                                kxeVar.z1();
                                                                break;
                                                            }
                                                        } else {
                                                            j4gVar32.a(!j4gVar32.w, true);
                                                            boolean z6 = j4gVar32.w;
                                                            kxeVar.J1 = z6;
                                                            kxeVar.A1.b(z6);
                                                            kxeVar.V0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (kxeVar.E0.getAlpha() == 1.0f && i132 == 0) {
                                                        j4gVar32.a(!j4gVar32.w, true);
                                                        kxeVar.w.i = j4gVar32.w;
                                                        ave.s1(true, true);
                                                        kxeVar.z0.n1();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    i16++;
                                }
                            }
                            b6 = 1;
                        } else {
                            b6 = b5;
                        }
                        if (b3 != b6 || (this.G1 instanceof g5g)) {
                            this.K1 = false;
                            i7 = 0;
                            while (i7 < 2) {
                                xwe xweVar = new xwe(this, context, i7, rect2);
                                ViewGroup[] viewGroupArr = this.Q0;
                                viewGroupArr[i7] = xweVar;
                                if (i7 == 1 || b3 == 2) {
                                    xweVar.setVisibility(4);
                                }
                                viewGroupArr[i7].setWillNotDraw(false);
                                int i18 = ws7.v4;
                                int i19 = ws7.m5;
                                if (b3 == 2) {
                                    if (i7 == 0) {
                                        i19 = 321;
                                    }
                                    e = g2i.e(-1, i19, 83);
                                } else {
                                    if (i7 == 0) {
                                        i19 = 273;
                                    }
                                    e = g2i.e(-1, i19, 83);
                                }
                                if (i7 == 0) {
                                    if (b3 == 2) {
                                        i18 = 321;
                                    }
                                    f3 = i18;
                                } else {
                                    f3 = 316.0f;
                                }
                                e.height = pm.M(f3);
                                if (e1()) {
                                    e.height += pm.n;
                                }
                                if (i7 == 0) {
                                    Drawable drawable2 = this.r;
                                    Rect rect3 = pm.Q;
                                    drawable2.getPadding(rect3);
                                    e.height = pm.M(12.0f) + rect3.top + e.height;
                                }
                                viewGroupArr[i7].setPadding(0, i7 == 0 ? pm.M(12.0f) + rect2.top : 0, 0, e1() ? pm.n : 0);
                                this.y0.addView(viewGroupArr[i7], e);
                                if (i7 == 1 || b3 == 2) {
                                    c4a c4aVar = new c4a(this, context, (byte) 2);
                                    ViewGroup[] viewGroupArr2 = this.T0;
                                    viewGroupArr2[i7] = c4aVar;
                                    c4aVar.setWillNotDraw(false);
                                    viewGroupArr2[i7].setPadding(0, pm.M(3.0f), 0, 0);
                                    viewGroupArr2[i7].setClickable(true);
                                    f4 = 21.0f;
                                    viewGroupArr[i7].addView(viewGroupArr2[i7], g2i.e(-1, 51, 80));
                                    TextView textView3 = new TextView(context);
                                    TextView[] textViewArr = this.R0;
                                    textViewArr[i7] = textView3;
                                    textView3.setTextSize(1, 15.0f);
                                    textViewArr[i7].setTypeface(pm.o());
                                    TextView textView4 = textViewArr[i7];
                                    int i20 = ave.mf;
                                    bwe.X(textView4, i20, getResourceProvider());
                                    textViewArr[i7].setText(rf6.L0(2131752532));
                                    textViewArr[i7].setGravity(17);
                                    textViewArr[i7].setPadding(pm.M(21.0f), 0, pm.M(21.0f), 0);
                                    TextView textView5 = textViewArr[i7];
                                    int i21 = ave.c6;
                                    rect = rect2;
                                    bwe.R(textView5, ave.c0(getThemedColor(i21), 0), null, bwe.M(i21), getResourceProvider());
                                    viewGroupArr2[i7].addView(textViewArr[i7], g2i.e(-2, -1, 51));
                                    final byte b15 = 0;
                                    textViewArr[i7].setOnClickListener(new View.OnClickListener(this) { // from class: pwe
                                        public final /* synthetic */ kxe b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b16 = b15;
                                            int i22 = i7;
                                            kxe kxeVar = this.b;
                                            switch (b16) {
                                                case 0:
                                                    if (kxeVar.w1 == null) {
                                                        if (i22 == 0) {
                                                            kxeVar.m1 = kxeVar.n1;
                                                            kxeVar.n1(kxeVar.l1, 3, true);
                                                            kxeVar.n1(kxeVar.k1, 2, true);
                                                            kxeVar.n1(kxeVar.j1, 1, true);
                                                            kxeVar.n1(kxeVar.f1, 0, true);
                                                        } else {
                                                            mbd mbdVar2 = kxeVar.c1;
                                                            kxeVar.b1 = mbdVar2;
                                                            exe exeVar2 = kxeVar.C0;
                                                            if (mbdVar2 == null) {
                                                                exeVar2.setImageDrawable(null);
                                                            } else {
                                                                tq5 c = tq5.c(mbdVar2.document);
                                                                String str3 = kxeVar.L1;
                                                                mbd mbdVar3 = kxeVar.b1;
                                                                exeVar2.h(1, mbdVar3.document.size, c, null, mbdVar3, str3, null, "jpg");
                                                            }
                                                            kxeVar.O0[1].a(kxeVar.b1 != null, false);
                                                            float f5 = kxeVar.r1;
                                                            kxeVar.q1 = f5;
                                                            kxeVar.Y0.setProgress(f5);
                                                            kxeVar.C0.getImageReceiver().setAlpha(kxeVar.q1);
                                                            kxeVar.x1();
                                                            kxeVar.B1();
                                                        }
                                                        if (kxeVar.b != 2) {
                                                            if (kxeVar.b1 == null) {
                                                                if (kxeVar.J1) {
                                                                    kxeVar.J1 = false;
                                                                    kxeVar.O0[0].a(false, true);
                                                                    kxeVar.V0();
                                                                }
                                                                kxeVar.z1();
                                                            }
                                                            kxeVar.t1(0, true, true);
                                                            break;
                                                        } else {
                                                            kxeVar.t1(i22, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (kxeVar.w1 == null) {
                                                        if (kxeVar.b != 2) {
                                                            kxeVar.t1(0, true, true);
                                                            break;
                                                        } else {
                                                            kxeVar.t1(i22, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    TextView textView6 = new TextView(context);
                                    TextView[] textViewArr2 = this.S0;
                                    textViewArr2[i7] = textView6;
                                    textView6.setTextSize(1, 15.0f);
                                    textViewArr2[i7].setTypeface(pm.o());
                                    bwe.X(textViewArr2[i7], i20, getResourceProvider());
                                    textViewArr2[i7].setText(rf6.L0(2131754169));
                                    textViewArr2[i7].setGravity(17);
                                    textViewArr2[i7].setPadding(pm.M(21.0f), 0, pm.M(21.0f), 0);
                                    bwe.R(textViewArr2[i7], ave.c0(getThemedColor(i21), 0), null, bwe.M(i21), getResourceProvider());
                                    viewGroupArr2[i7].addView(textViewArr2[i7], g2i.e(-2, -1, 53));
                                    TextView textView7 = textViewArr2[i7];
                                    r11 = 1;
                                    final char c = 1 == true ? 1 : 0;
                                    textView7.setOnClickListener(new View.OnClickListener(this) { // from class: pwe
                                        public final /* synthetic */ kxe b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b16 = c;
                                            int i22 = i7;
                                            kxe kxeVar = this.b;
                                            switch (b16) {
                                                case 0:
                                                    if (kxeVar.w1 == null) {
                                                        if (i22 == 0) {
                                                            kxeVar.m1 = kxeVar.n1;
                                                            kxeVar.n1(kxeVar.l1, 3, true);
                                                            kxeVar.n1(kxeVar.k1, 2, true);
                                                            kxeVar.n1(kxeVar.j1, 1, true);
                                                            kxeVar.n1(kxeVar.f1, 0, true);
                                                        } else {
                                                            mbd mbdVar2 = kxeVar.c1;
                                                            kxeVar.b1 = mbdVar2;
                                                            exe exeVar2 = kxeVar.C0;
                                                            if (mbdVar2 == null) {
                                                                exeVar2.setImageDrawable(null);
                                                            } else {
                                                                tq5 c2 = tq5.c(mbdVar2.document);
                                                                String str3 = kxeVar.L1;
                                                                mbd mbdVar3 = kxeVar.b1;
                                                                exeVar2.h(1, mbdVar3.document.size, c2, null, mbdVar3, str3, null, "jpg");
                                                            }
                                                            kxeVar.O0[1].a(kxeVar.b1 != null, false);
                                                            float f5 = kxeVar.r1;
                                                            kxeVar.q1 = f5;
                                                            kxeVar.Y0.setProgress(f5);
                                                            kxeVar.C0.getImageReceiver().setAlpha(kxeVar.q1);
                                                            kxeVar.x1();
                                                            kxeVar.B1();
                                                        }
                                                        if (kxeVar.b != 2) {
                                                            if (kxeVar.b1 == null) {
                                                                if (kxeVar.J1) {
                                                                    kxeVar.J1 = false;
                                                                    kxeVar.O0[0].a(false, true);
                                                                    kxeVar.V0();
                                                                }
                                                                kxeVar.z1();
                                                            }
                                                            kxeVar.t1(0, true, true);
                                                            break;
                                                        } else {
                                                            kxeVar.t1(i22, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (kxeVar.w1 == null) {
                                                        if (kxeVar.b != 2) {
                                                            kxeVar.t1(0, true, true);
                                                            break;
                                                        } else {
                                                            kxeVar.t1(i22, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                } else {
                                    rect = rect2;
                                    r11 = 1;
                                    f4 = 21.0f;
                                }
                                if (i7 == r11) {
                                    TextView textView8 = new TextView(context);
                                    this.j2 = textView8;
                                    textView8.setLines(r11);
                                    this.j2.setSingleLine(r11);
                                    this.j2.setText(rf6.L0(2131753703));
                                    bwe.X(this.j2, ave.A6, getResourceProvider());
                                    this.j2.setTextSize(r11, 20.0f);
                                    this.j2.setTypeface(pm.o());
                                    this.j2.setPadding(pm.M(f4), pm.M(6.0f), pm.M(f4), pm.M(8.0f));
                                    this.j2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                                    this.j2.setGravity(16);
                                    viewGroupArr[i7].addView(this.j2, g2i.d(-1, 48.0f, 51, 0.0f, 21.0f, 0.0f, 0.0f));
                                    pve pveVar = new pve(context);
                                    this.U0 = pveVar;
                                    l86 l86Var = new l86(0, false);
                                    this.W0 = l86Var;
                                    pveVar.setLayoutManager(l86Var);
                                    pve pveVar2 = this.U0;
                                    ixe ixeVar = new ixe(this, context);
                                    this.V0 = ixeVar;
                                    pveVar2.setAdapter(ixeVar);
                                    this.U0.i(new di3((byte) 16));
                                    viewGroupArr[i7].addView(this.U0, g2i.d(-1, 100.0f, 51, 0.0f, 76.0f, 0.0f, 0.0f));
                                    this.U0.setOnItemClickListener(new t39(this, (byte) 24));
                                    xi5 xi5Var = new xi5(context);
                                    this.X0 = xi5Var;
                                    xi5Var.setText(rf6.L0(2131753698));
                                    viewGroupArr[i7].addView(this.X0, g2i.d(-1, -2.0f, 51, 0.0f, 175.0f, 0.0f, 0.0f));
                                    i01 i01Var = new i01(context, (wwe) getResourceProvider());
                                    this.Y0 = i01Var;
                                    i01Var.setProgress(this.q1);
                                    this.Y0.setReportChanges(true);
                                    this.Y0.setDelegate(new w6b((Object) this, (byte) 3));
                                    viewGroupArr[i7].addView(this.Y0, g2i.d(-1, 38.0f, 51, 5.0f, 211.0f, 5.0f, 0.0f));
                                } else {
                                    q qVar = new q(context, this.l0, new ina((Object) this, (byte) 6));
                                    this.a0 = qVar;
                                    qVar.setResourcesProvider(getResourceProvider());
                                    if (b3 == 1) {
                                        viewGroupArr[i7].addView(this.a0, g2i.e(-1, -1, 1));
                                        boolean o = zueVar.o();
                                        q qVar2 = this.a0;
                                        if (o) {
                                            qVar2.setMinBrightness(0.2f);
                                        } else {
                                            qVar2.setMinBrightness(0.05f);
                                            this.a0.setMaxBrightness(0.8f);
                                        }
                                        if (yueVar != null) {
                                            int i22 = yueVar.d != 0 ? 2 : 1;
                                            q qVar3 = this.a0;
                                            d1(1);
                                            qVar3.f(1, 2, i22, false);
                                            this.a0.e(yueVar.c, 0);
                                            int i23 = yueVar.d;
                                            if (i23 != 0) {
                                                this.a0.e(i23, 1);
                                            }
                                        }
                                    } else {
                                        viewGroupArr[i7].addView(this.a0, g2i.d(-1, -1.0f, 1, 0.0f, 0.0f, 0.0f, 48.0f));
                                    }
                                }
                                i7++;
                                rect2 = rect;
                            }
                        }
                        x1();
                        if (!this.C0.getImageReceiver().A()) {
                            this.y0.setBackgroundColor(-16777216);
                        }
                        if (b3 != 1 && !(this.G1 instanceof g5g)) {
                            this.C0.getImageReceiver().E0 = true;
                        }
                    }
                    i4 = 0;
                    String[] strArr22 = new String[i4];
                    int[] iArr3 = new int[i4];
                    this.O0 = new j4g[i4];
                    if (i4 != 0) {
                    }
                    i6 = 0;
                    while (true) {
                        wweVar = this.a;
                        if (i6 >= i4) {
                        }
                        i6++;
                        b9 = 0;
                        b4 = 1;
                    }
                    b5 = b4;
                    if (b3 == b5) {
                    }
                    if (b3 != b6) {
                    }
                    this.K1 = false;
                    i7 = 0;
                    while (i7 < 2) {
                    }
                    x1();
                    if (!this.C0.getImageReceiver().A()) {
                    }
                    if (b3 != 1) {
                        this.C0.getImageReceiver().E0 = true;
                    }
                } else {
                    if (!(obj instanceof h5g) || !"t".equals(((h5g) obj).a)) {
                        i4 = 2;
                        String[] strArr222 = new String[i4];
                        int[] iArr32 = new int[i4];
                        this.O0 = new j4g[i4];
                        if (i4 != 0) {
                        }
                        i6 = 0;
                        while (true) {
                            wweVar = this.a;
                            if (i6 >= i4) {
                            }
                            i6++;
                            b9 = 0;
                            b4 = 1;
                        }
                        b5 = b4;
                        if (b3 == b5) {
                        }
                        if (b3 != b6) {
                        }
                        this.K1 = false;
                        i7 = 0;
                        while (i7 < 2) {
                        }
                        x1();
                        if (!this.C0.getImageReceiver().A()) {
                        }
                        if (b3 != 1) {
                        }
                    }
                    i4 = 0;
                    String[] strArr2222 = new String[i4];
                    int[] iArr322 = new int[i4];
                    this.O0 = new j4g[i4];
                    if (i4 != 0) {
                    }
                    i6 = 0;
                    while (true) {
                        wweVar = this.a;
                        if (i6 >= i4) {
                        }
                        i6++;
                        b9 = 0;
                        b4 = 1;
                    }
                    b5 = b4;
                    if (b3 == b5) {
                    }
                    if (b3 != b6) {
                    }
                    this.K1 = false;
                    i7 = 0;
                    while (i7 < 2) {
                    }
                    x1();
                    if (!this.C0.getImageReceiver().A()) {
                    }
                    if (b3 != 1) {
                    }
                }
            } else {
                yueVar = yueVar2;
            }
            this.z0.setAdapter(this.A0);
            c4a c4aVar2 = new c4a(this, context, (byte) 3);
            this.p0 = c4aVar2;
            c4aVar2.setWillNotDraw(false);
            c4a c4aVar3 = this.p0;
            this.fragmentView = c4aVar3;
            ViewTreeObserver viewTreeObserver = c4aVar3.getViewTreeObserver();
            l95 l95Var = new l95(this, (byte) 3);
            this.V = l95Var;
            viewTreeObserver.addOnGlobalLayoutListener(l95Var);
            erf erfVar = new erf(context);
            this.o0 = erfVar;
            erfVar.b(new sw(this, (byte) 7));
            this.o0.setAdapter(new uw(this, (byte) 5));
            pm.B3(this.o0, getThemedColor(ave.m8));
            this.p0.addView(this.o0, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b3 != 0 ? 48.0f : 0.0f));
            UndoView undoView = new UndoView(this, context);
            this.q0 = undoView;
            undoView.setAdditionalTranslationY(pm.M(51.0f));
            this.p0.addView(this.q0, g2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            if (b3 != 0) {
                View view = new View(context);
                bwe.h(ave.P5, getResourceProvider(), view);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, 1, 83);
                layoutParams4.bottomMargin = pm.M(48.0f);
                this.p0.addView(view, layoutParams4);
                FrameLayout frameLayout = new FrameLayout(context);
                this.g0 = frameLayout;
                boolean z5 = this.d;
                if (z5) {
                    int i24 = ave.X5;
                    frameLayout.setBackgroundColor(z5 ? ave.D0(i24) : getThemedColor(i24));
                } else {
                    bwe.h(ave.X5, getResourceProvider(), frameLayout);
                }
                this.p0.addView(this.g0, g2i.e(-1, 48, 83));
                i91 i91Var = new i91(this, context);
                this.f0 = i91Var;
                this.g0.addView(i91Var, g2i.e(22, 8, 17));
                TextView textView9 = new TextView(context);
                this.i0 = textView9;
                textView9.setTextSize(1, 14.0f);
                TextView textView10 = this.i0;
                if (z5) {
                    i8 = ave.mf;
                    textView10.setTextColor(z5 ? ave.D0(i8) : getThemedColor(i8));
                } else {
                    i8 = ave.mf;
                    bwe.X(textView10, i8, getResourceProvider());
                }
                this.i0.setGravity(17);
                this.i0.setBackgroundDrawable(ave.c0(251658240, 0));
                this.i0.setPadding(pm.M(29.0f), 0, pm.M(29.0f), 0);
                this.i0.setText(rf6.L0(2131752532));
                this.i0.setTypeface(pm.o());
                this.g0.addView(this.i0, g2i.e(-2, -1, 51));
                final byte b16 = 0;
                this.i0.setOnClickListener(new View.OnClickListener(this) { // from class: iwe
                    public final /* synthetic */ kxe b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b112 = b16;
                        kxe kxeVar = this.b;
                        switch (b112) {
                            case 0:
                                kxeVar.X0(false);
                                break;
                            case 1:
                                kxeVar.h1();
                                break;
                            case 2:
                                kxeVar.e.V(null, null);
                                break;
                            case 3:
                                kxeVar.W0(false);
                                break;
                            default:
                                kxeVar.W0(true);
                                break;
                        }
                    }
                });
                TextView textView11 = new TextView(context);
                this.h0 = textView11;
                textView11.setTextSize(1, 14.0f);
                TextView textView12 = this.h0;
                if (z5) {
                    textView12.setTextColor(z5 ? ave.D0(i8) : getThemedColor(i8));
                } else {
                    bwe.X(textView12, i8, getResourceProvider());
                }
                this.h0.setGravity(17);
                this.h0.setBackgroundDrawable(ave.c0(251658240, 0));
                this.h0.setPadding(pm.M(29.0f), 0, pm.M(29.0f), 0);
                this.h0.setText(rf6.L0(2131754169));
                this.h0.setTypeface(pm.o());
                this.g0.addView(this.h0, g2i.e(-2, -1, 53));
                b7 = 1;
                this.h0.setOnClickListener(new View.OnClickListener(this) { // from class: iwe
                    public final /* synthetic */ kxe b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b112 = b7;
                        kxe kxeVar = this.b;
                        switch (b112) {
                            case 0:
                                kxeVar.X0(false);
                                break;
                            case 1:
                                kxeVar.h1();
                                break;
                            case 2:
                                kxeVar.e.V(null, null);
                                break;
                            case 3:
                                kxeVar.W0(false);
                                break;
                            default:
                                kxeVar.W0(true);
                                break;
                        }
                    }
                });
            } else {
                b7 = 1;
            }
            if (b3 == b7 && !ave.c1() && yueVar != null && yueVar.j != 4294967296L) {
                k1();
            }
            this.n0 = c1();
            o1(true);
            A1(false);
            this.c = new Scroller(getContext());
            fo5Var2 = this.parentLayout;
            if (fo5Var2 != null && fo5Var2.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().E(getThemedColor(ave.b5));
                if (b3 == 2 && this.O1 != 0) {
                    this.parentLayout.getBottomSheet().t0(-16777216);
                }
            }
            return this.fragmentView;
        }
        z = false;
        this.R1 = z;
        if (z) {
        }
        fo5Var = this.parentLayout;
        if (fo5Var != null) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.r0 = new FrameLayout(context);
        b = 3;
        if (this.R1) {
            pm.i3(new hwe(this, b), 2000L);
        }
        this.actionBar.y().a(0, R.drawable.outline_header_search).N().L(new cxe()).setSearchFieldHint(rf6.L0(2131745365));
        this.actionBar.setBackButtonDrawable(new r57());
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle(rf6.L0(2131743585));
        kna knaVar2 = new kna((byte) 9, context, this);
        this.r0 = knaVar2;
        bwe.h(ave.X5, getResourceProvider(), knaVar2);
        this.r0.addView(this.actionBar, g2i.c(-2.0f, -1));
        rb9 rb9Var3 = new rb9(context);
        this.s0 = rb9Var3;
        rb9Var3.setVerticalScrollBarEnabled(true);
        this.s0.setItemAnimator(null);
        this.s0.setLayoutAnimation(null);
        this.s0.setLayoutManager(new l86(1, false));
        this.s0.setVerticalScrollbarPosition(!rf6.a0 ? 1 : 2);
        rb9 rb9Var22 = this.s0;
        b2 = this.b;
        rb9Var22.setPadding(0, 0, 0, pm.M(b2 == 0 ? 12.0f : 0.0f));
        this.s0.setOnItemClickListener(new n5(b9));
        this.r0.addView(this.s0, g2i.e(-1, -1, 51));
        ds4 ds4Var2 = new ds4(context, this.resourceProvider);
        this.u0 = ds4Var2;
        ds4Var2.setImageResource(R.drawable.floating_pencil);
        this.r0.addView(this.u0, ds4.b());
        qma qmaVar2 = new qma(context);
        this.t0 = qmaVar2;
        this.s0.setAdapter(qmaVar2);
        this.y0 = new m7((byte) 4, context, (Object) this);
        this.A0 = new hxe(this, context);
        this.x0 = createActionBar(context);
        if (pm.S1()) {
        }
        this.x0.setBackButtonDrawable(new ze0(false));
        this.x0.setActionBarMenuOnItemClick(new po8(this, (byte) 26));
        i = 0;
        while (true) {
            exeVarArr = this.B0;
            if (i < 2) {
            }
            exeVarArr[i] = new exe(this, (Activity) getContext());
            this.y0.addView(exeVarArr[i], g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
            i++;
        }
        exe exeVar2 = exeVarArr[0];
        this.C0 = exeVar2;
        exeVar2.setVisibility(0);
        exeVarArr[1].setVisibility(8);
        if (b2 == 2) {
        }
        z2 = this.A0.e;
        zue zueVar22 = this.j0;
        if (z2) {
        }
        this.z0 = new qwe(this, context);
        rwe rweVar2 = new rwe(this);
        rweVar2.C = false;
        this.z0.setItemAnimator(rweVar2);
        this.z0.setVerticalScrollBarEnabled(true);
        this.z0.setOverScrollMode(2);
        qwe qweVar3 = this.z0;
        if (b3 != 2) {
        }
        this.z0.setClipToPadding(false);
        this.z0.setLayoutManager(new l86(1, true));
        this.z0.setVerticalScrollbarPosition(!rf6.a0 ? 1 : 2);
        m7 m7Var2 = this.y0;
        qwe qweVar22 = this.z0;
        if (b3 != 1) {
        }
        this.z0.setOnScrollListener(new pma(this, (byte) 11));
        this.y0.addView(this.x0, g2i.c(-2.0f, i3));
        w4g w4gVar2 = new w4g(context);
        this.A1 = w4gVar2;
        w4gVar2.n = new jwe(this, (byte) 2);
        yue yueVar22 = this.w;
        if (b3 != 1) {
        }
        if (b3 != 2) {
        }
        Rect rect22 = new Rect();
        Drawable e22 = c50.e(context, R.drawable.sheet_shadow_round);
        this.r = e22;
        e22.getPadding(rect22);
        Drawable drawable3 = this.r;
        int themedColor2 = getThemedColor(ave.X5);
        this.s = themedColor2;
        drawable3.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
        dd8.n(new TextPaint(1), pm.M(f2));
        obj = this.G1;
        if (b3 != 1) {
        }
        if (obj instanceof g5g) {
        }
        i4 = 3;
        String[] strArr22222 = new String[i4];
        int[] iArr3222 = new int[i4];
        this.O0 = new j4g[i4];
        if (i4 != 0) {
        }
        i6 = 0;
        while (true) {
            wweVar = this.a;
            if (i6 >= i4) {
            }
            i6++;
            b9 = 0;
            b4 = 1;
        }
        b5 = b4;
        if (b3 == b5) {
        }
        if (b3 != b6) {
        }
        this.K1 = false;
        i7 = 0;
        while (i7 < 2) {
        }
        x1();
        if (!this.C0.getImageReceiver().A()) {
        }
        if (b3 != 1) {
        }
        this.z0.setAdapter(this.A0);
        c4a c4aVar22 = new c4a(this, context, (byte) 3);
        this.p0 = c4aVar22;
        c4aVar22.setWillNotDraw(false);
        c4a c4aVar32 = this.p0;
        this.fragmentView = c4aVar32;
        ViewTreeObserver viewTreeObserver2 = c4aVar32.getViewTreeObserver();
        l95 l95Var2 = new l95(this, (byte) 3);
        this.V = l95Var2;
        viewTreeObserver2.addOnGlobalLayoutListener(l95Var2);
        erf erfVar2 = new erf(context);
        this.o0 = erfVar2;
        erfVar2.b(new sw(this, (byte) 7));
        this.o0.setAdapter(new uw(this, (byte) 5));
        pm.B3(this.o0, getThemedColor(ave.m8));
        this.p0.addView(this.o0, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b3 != 0 ? 48.0f : 0.0f));
        UndoView undoView2 = new UndoView(this, context);
        this.q0 = undoView2;
        undoView2.setAdditionalTranslationY(pm.M(51.0f));
        this.p0.addView(this.q0, g2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        if (b3 != 0) {
        }
        if (b3 == b7) {
            k1();
        }
        this.n0 = c1();
        o1(true);
        A1(false);
        this.c = new Scroller(getContext());
        fo5Var2 = this.parentLayout;
        if (fo5Var2 != null) {
            this.parentLayout.getBottomSheet().E(getThemedColor(ave.b5));
            if (b3 == 2) {
                this.parentLayout.getBottomSheet().t0(-16777216);
            }
        }
        return this.fragmentView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x001a, code lost:
    
        if (r4 != r2.j) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x002c, code lost:
    
        r4 = r13.O;
        r9 = r13.Q;
        r11 = r13.P;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0034, code lost:
    
        if (r4 != 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0038, code lost:
    
        if (r11 != 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x003c, code lost:
    
        if (r9 != 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x003e, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x003f, code lost:
    
        if (r4 >= 3) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0041, code lost:
    
        if (r4 != 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0043, code lost:
    
        r5 = ave.C0(ave.ze);
        r8 = r2.k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x005f, code lost:
    
        r10 = (int) r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0060, code lost:
    
        if (r10 != 0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0064, code lost:
    
        if (r8 == 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0066, code lost:
    
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0068, code lost:
    
        r10 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0069, code lost:
    
        if (r10 != r5) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x006b, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x004c, code lost:
    
        if (r4 != 1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x004e, code lost:
    
        r5 = ave.C0(ave.Ae);
        r8 = r2.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0057, code lost:
    
        r5 = ave.C0(ave.Be);
        r8 = r2.m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0084, code lost:
    
        if (r2.n != r13.T) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0072, code lost:
    
        if (r4 != r2.k) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0078, code lost:
    
        if (r11 != r2.l) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x007e, code lost:
    
        if (r9 != r2.m) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x002a, code lost:
    
        if (r5 == r4) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d1(int i) {
        if (!this.l0) {
            yue yueVar = this.w;
            if (i == 1 || i == 2) {
                long j = this.N;
                if (j == 0) {
                    int C0 = ave.C0(ave.ye);
                    int i2 = (int) yueVar.j;
                    if (i2 == 0) {
                        i2 = C0;
                    }
                }
            }
            if (i == 1 || i == 3) {
                if (this.y == yueVar.d) {
                    int i3 = yueVar.e;
                    int i4 = this.I;
                    if (i4 == 0 ? i3 == 0 || i3 == yueVar.c : i4 == i3) {
                        int i5 = yueVar.f;
                        int i6 = this.J;
                        if (i6 == 0 ? i5 == 0 : i6 == i5) {
                            int i7 = yueVar.g;
                            int i8 = this.K;
                            if (i8 == 0 ? i7 == 0 : i8 == i7) {
                                int i9 = yueVar.h;
                                int i10 = this.L;
                                if (i10 == 0 ? i9 == 0 : i10 == i9) {
                                    if (this.M == yueVar.i) {
                                    }
                                }
                            }
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        mbd mbdVar;
        String str;
        byte b = 1;
        if (i == ws7.v3) {
            if (this.O1 == ((Long) objArr[2]).longValue()) {
                this.a2 = (osd) objArr[0];
                v1(true);
                return;
            }
            return;
        }
        if (i == ws7.r4) {
            rb9 rb9Var = this.s0;
            if (rb9Var != null) {
                int childCount = rb9Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.s0.getChildAt(i3);
                    if (childAt instanceof hh3) {
                        ((hh3) childAt).h0(0, true);
                    }
                }
                return;
            }
            return;
        }
        if (i == ws7.s4) {
            qwe qweVar = this.z0;
            if (qweVar != null) {
                qweVar.n1();
                return;
            }
            return;
        }
        if (i == ws7.I4) {
            if (this.y0 != null) {
                o1(true);
                return;
            }
            return;
        }
        if (i == ws7.o4) {
            Object obj = this.G1;
            if (obj instanceof h5g) {
                h5g h5gVar = (h5g) obj;
                if (h5gVar.a == null) {
                    h5gVar.a = (String) objArr[0];
                    return;
                }
                return;
            }
            return;
        }
        long j = 0;
        if (i != ws7.n4) {
            if (i != ws7.D5 || this.O1 == 0) {
                return;
            }
            finishFragment();
            return;
        }
        ArrayList arrayList = (ArrayList) objArr[0];
        this.Z0.clear();
        HashMap hashMap = this.a1;
        hashMap.clear();
        int size = arrayList.size();
        boolean z = false;
        for (int i4 = 0; i4 < size; i4++) {
            ibd ibdVar = (ibd) arrayList.get(i4);
            if ((ibdVar instanceof mbd) && ibdVar.pattern) {
                TLRPC.Document document = ibdVar.document;
                if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                    this.Z0.add(ibdVar);
                    hashMap.put(Long.valueOf(ibdVar.document.id), ibdVar);
                }
                yue yueVar = this.w;
                if (yueVar != null && (str = yueVar.o) != null && str.equals(ibdVar.slug)) {
                    this.b1 = (mbd) ibdVar;
                    o1(false);
                    x1();
                } else if (yueVar == null) {
                    mbd mbdVar2 = this.b1;
                    if (mbdVar2 != null) {
                        String str2 = mbdVar2.slug;
                        if (str2 != null) {
                            if (!str2.equals(ibdVar.slug)) {
                            }
                        }
                    }
                }
                z = true;
            }
        }
        if (!z && (mbdVar = this.b1) != null) {
            this.Z0.add(0, mbdVar);
        }
        ixe ixeVar = this.V0;
        if (ixeVar != null) {
            ixeVar.f();
        }
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            ibd ibdVar2 = (ibd) arrayList.get(i5);
            if (ibdVar2 instanceof mbd) {
                j = cw6.s(j, ibdVar2.id);
            }
        }
        exd exdVar = new exd();
        exdVar.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(exdVar, new owe(this, b)), this.classGuid);
    }

    public boolean e1() {
        fo5 fo5Var = this.parentLayout;
        return (fo5Var == null || fo5Var.getBottomSheet() == null) ? false : true;
    }

    public final void f1() {
        qe8 qe8Var = this.V1;
        if (qe8Var != null) {
            qe8Var.invalidate();
        }
        FrameLayout frameLayout = this.D0;
        if (frameLayout != null) {
            int childCount = frameLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.D0.getChildAt(i).invalidate();
            }
        }
        FrameLayout frameLayout2 = this.E0;
        if (frameLayout2 != null) {
            int childCount2 = frameLayout2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                this.E0.getChildAt(i2).invalidate();
            }
        }
        if (this.O0 != null) {
            int i3 = 0;
            while (true) {
                j4g[] j4gVarArr = this.O0;
                if (i3 >= j4gVarArr.length) {
                    break;
                }
                j4g j4gVar = j4gVarArr[i3];
                if (j4gVar != null) {
                    j4gVar.setDimAmount(this.R1 ? this.s1 * this.t1 : 0.0f);
                    this.O0[i3].invalidate();
                }
                i3++;
            }
        }
        if (this.s0 != null) {
            for (int i4 = 0; i4 < this.s0.getChildCount(); i4++) {
                View childAt = this.s0.getChildAt(i4);
                if (childAt instanceof wl1) {
                    r1((wl1) childAt);
                    childAt.invalidate();
                }
            }
        }
        if (this.z0 != null) {
            for (int i5 = 0; i5 < this.z0.getChildCount(); i5++) {
                View childAt2 = this.z0.getChildAt(i5);
                if (childAt2 instanceof wl1) {
                    r1((wl1) childAt2);
                    childAt2.invalidate();
                }
            }
        }
        fxe fxeVar = this.E1;
        if (fxeVar != null) {
            fxeVar.invalidate();
        }
        fxe fxeVar2 = this.F1;
        if (fxeVar2 != null) {
            fxeVar2.invalidate();
        }
        swe sweVar = this.H0;
        if (sweVar != null) {
            sweVar.invalidate();
        }
    }

    public final void g1(vh1 vh1Var) {
        if (getParentActivity() == null) {
            return;
        }
        z76 z76Var = new z76(23, this.currentAccount, this.a, getParentActivity(), this);
        z76Var.n1(vh1Var);
        z76Var.m1(this.a2, true);
        z76Var.o1(this.O1);
        if (!e1()) {
            z76Var.K2 = new hwe(this, (byte) 1);
        }
        showDialog(z76Var);
    }

    @Override // js3
    public final int getObserverTag() {
        return this.y1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final wue getResourceProvider() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return this.Q1 ? c1() : super.getThemeDescriptions();
    }

    public final void h1() {
        zue zueVar = ave.M;
        if (zueVar == null) {
            return;
        }
        int i = zueVar.d0;
        yue i2 = i >= 0 ? (yue) zueVar.e0.get(i) : zueVar.i(false);
        if (this.w != null) {
            j1();
            ave.y1(this.j0, true, false, false, false, false);
            if (ave.M != null) {
                ave.O = false;
                ave.P = false;
                ave.M = null;
            }
            ave.q(this.j0, true, this.k0);
            ((ActionBarLayout) this.parentLayout).W(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).W(false, false);
            File file = new File(this.j0.b);
            zue zueVar2 = this.j0;
            ave.r(file, zueVar2.a, zueVar2.J, false);
            gg7.w1(this.j0.I).N4(this.j0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.j0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            ws7.e().k(ws7.y4, zueVar, i2, Boolean.valueOf(this.m0));
        }
        ave.M1(eVar);
    }

    public final void i1(TLObject tLObject) {
        mbd mbdVar;
        String str;
        boolean z = tLObject instanceof nfd;
        yue yueVar = this.w;
        byte b = 0;
        if (z) {
            nfd nfdVar = (nfd) tLObject;
            this.Z0.clear();
            HashMap hashMap = this.a1;
            hashMap.clear();
            int size = nfdVar.wallpapers.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                if (nfdVar.wallpapers.get(i) instanceof mbd) {
                    mbd mbdVar2 = (mbd) nfdVar.wallpapers.get(i);
                    if (mbdVar2.pattern) {
                        TLRPC.Document document = mbdVar2.document;
                        if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                            this.Z0.add(mbdVar2);
                            hashMap.put(Long.valueOf(mbdVar2.document.id), mbdVar2);
                        }
                        if (yueVar != null && (str = yueVar.o) != null && str.equals(mbdVar2.slug)) {
                            this.b1 = mbdVar2;
                            o1(false);
                            x1();
                        } else if (yueVar == null) {
                            mbd mbdVar3 = this.b1;
                            if (mbdVar3 != null) {
                                String str2 = mbdVar3.slug;
                                if (str2 != null) {
                                    if (!str2.equals(mbdVar2.slug)) {
                                    }
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (!z2 && (mbdVar = this.b1) != null) {
                this.Z0.add(0, mbdVar);
            }
            ixe ixeVar = this.V0;
            if (ixeVar != null) {
                ixeVar.f();
            }
            wi7.c0(this.currentAccount).v1(1, nfdVar.wallpapers);
        }
        if (this.b1 != null || yueVar == null || TextUtils.isEmpty(yueVar.o)) {
            return;
        }
        dxd dxdVar = new dxd();
        g8c g8cVar = new g8c();
        g8cVar.slug = yueVar.o;
        dxdVar.wallpaper = g8cVar;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(dxdVar, new owe(this, b)), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.b != 2) {
            return false;
        }
        if (!this.f2 || motionEvent == null) {
            return true;
        }
        return motionEvent.getY() <= ((float) (a.getCurrentActionBarHeight() + pm.m));
    }

    public final void j1() {
        mbd mbdVar;
        yue yueVar = this.w;
        if (yueVar == null || TextUtils.isEmpty(yueVar.o) || (mbdVar = this.b1) == null || mbdVar.document == null) {
            return;
        }
        try {
            le4.I(this.currentAccount);
            s4g.e(am5.c(yueVar.o), new yab(le4.M(this.b1.document, null, true, true), (byte) 3));
        } catch (Throwable th) {
            qe4.g(th, true);
        }
    }

    public final void k1() {
        l1(2, true);
    }

    public final void l1(int i, boolean z) {
        yue yueVar;
        int i2;
        if (getParentActivity() == null || this.n == i || this.w1 != null || (yueVar = this.w) == null) {
            return;
        }
        if (z && i == 2 && (ave.c1() || yueVar.j == 4294967296L)) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = rf6.M0(2131752493, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            if (!ave.c1() || (ave.c1() && ave.I.m0.d != 0)) {
                bfVar.X = rf6.M0(2131752492, null);
                alertDialog$Builder.j(rf6.M0(2131745646, null), new jwe(this, (byte) 5));
                alertDialog$Builder.g(rf6.M0(2131751694, null), new jwe(this, (byte) 6));
            } else {
                bfVar.X = rf6.M0(2131752472, null);
                alertDialog$Builder.j(rf6.M0(2131752495, null), new jwe(this, (byte) 7));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            }
            showDialog(bfVar);
            return;
        }
        int i3 = this.n;
        this.n = i;
        if (i == 1) {
            i2 = i3;
            this.h.setText(rf6.M0(2131751938, null));
            int i4 = yueVar.d != 0 ? 2 : 1;
            q qVar = this.a0;
            d1(1);
            qVar.f(1, 2, i4, false);
            this.a0.e(yueVar.c, 0);
            int i5 = yueVar.d;
            if (i5 != 0) {
                this.a0.e(i5, 1);
            }
            if (i2 == 2 || (i2 == 3 && yueVar.g != 0)) {
                this.A0.s(0);
            }
        } else if (i != 2) {
            if (i == 3) {
                this.h.setText(rf6.M0(2131751937, null));
                int i6 = yueVar.f != 0 ? yueVar.h != 0 ? 4 : yueVar.g != 0 ? 3 : 2 : 1;
                q qVar2 = this.a0;
                d1(3);
                qVar2.f(2, 4, i6, true);
                this.a0.e(yueVar.h, 3);
                this.a0.e(yueVar.g, 2);
                this.a0.e(yueVar.f, 1);
                q qVar3 = this.a0;
                int i7 = yueVar.e;
                if (i7 == 0) {
                    i7 = yueVar.c;
                }
                qVar3.e(i7, 0);
                this.P0[1].b(0, yueVar.e);
                this.P0[1].b(1, yueVar.f);
                this.P0[1].b(2, yueVar.g);
                this.P0[1].b(3, yueVar.h);
                if (yueVar.g != 0) {
                    hxe hxeVar = this.A0;
                    if (i3 == 1) {
                        hxeVar.i(0);
                    } else {
                        hxeVar.g(0);
                    }
                } else if (i3 == 2) {
                    this.A0.s(0);
                }
                this.z0.C0(0, pm.M(60.0f), null);
                s1();
            }
            i2 = i3;
        } else {
            this.h.setText(rf6.M0(2131751939, null));
            int themedColor = getThemedColor(ave.ye);
            int i8 = ave.ze;
            int themedColor2 = ave.e1(i8) ? getThemedColor(i8) : 0;
            int i9 = ave.Ae;
            int themedColor3 = ave.e1(i9) ? getThemedColor(i9) : 0;
            int i10 = ave.Be;
            int themedColor4 = ave.e1(i10) ? getThemedColor(i10) : 0;
            long j = yueVar.k;
            int i11 = (int) j;
            if (i11 == 0 && j != 0) {
                themedColor2 = 0;
            }
            long j2 = yueVar.l;
            int i12 = (int) j2;
            if (i12 == 0 && j2 != 0) {
                themedColor3 = 0;
            }
            long j3 = yueVar.m;
            int i13 = (int) j3;
            if (i13 == 0 && j3 != 0) {
                themedColor4 = 0;
            }
            int i14 = (int) yueVar.j;
            int i15 = (i11 == 0 && themedColor2 == 0) ? 1 : (i13 == 0 && themedColor4 == 0) ? (i12 == 0 && themedColor3 == 0) ? 2 : 3 : 4;
            q qVar4 = this.a0;
            d1(2);
            qVar4.f(2, 4, i15, false);
            q qVar5 = this.a0;
            if (i13 == 0) {
                i13 = themedColor4;
            }
            qVar5.e(i13, 3);
            q qVar6 = this.a0;
            if (i12 == 0) {
                i12 = themedColor3;
            }
            qVar6.e(i12, 2);
            q qVar7 = this.a0;
            if (i11 == 0) {
                i11 = themedColor2;
            }
            qVar7.e(i11, 1);
            q qVar8 = this.a0;
            if (i14 != 0) {
                themedColor = i14;
            }
            qVar8.e(themedColor, 0);
            i2 = i3;
            if (i2 == 1 || yueVar.g == 0) {
                this.A0.i(0);
            } else {
                this.A0.g(0);
            }
            this.z0.C0(0, pm.M(60.0f), null);
        }
        if (i != 1 && i != 3) {
            this.a0.setMinBrightness(0.0f);
            this.a0.setMaxBrightness(1.0f);
            return;
        }
        if (i2 == 2 && this.Q0[1].getVisibility() == 0) {
            t1(0, true, true);
        }
        if (i != 1) {
            this.a0.setMinBrightness(0.0f);
            this.a0.setMaxBrightness(1.0f);
            return;
        }
        boolean o = this.j0.o();
        q qVar9 = this.a0;
        if (o) {
            qVar9.setMinBrightness(0.2f);
        } else {
            qVar9.setMinBrightness(0.05f);
            this.a0.setMaxBrightness(0.8f);
        }
    }

    public final void m1(int i) {
        mbd mbdVar = (i < 0 || i >= this.Z0.size()) ? this.d1 : (mbd) this.Z0.get(i);
        if (mbdVar == null) {
            return;
        }
        ValueAnimator valueAnimator = this.h2;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.h2.cancel();
        }
        exe[] exeVarArr = this.B0;
        exe exeVar = exeVarArr[0];
        exe exeVar2 = exeVarArr[1];
        exeVarArr[0] = exeVar2;
        exeVarArr[1] = exeVar;
        this.y0.removeView(exeVar2);
        this.y0.addView(exeVarArr[0], this.y0.indexOfChild(exeVarArr[1]) + 1);
        exe exeVar3 = exeVarArr[0];
        this.C0 = exeVar3;
        exeVar3.setBackground(exeVarArr[1].getBackground());
        this.C0.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
        A1(false);
        y1();
        exeVarArr[1].setVisibility(0);
        exeVarArr[1].setAlpha(1.0f);
        this.C0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h2 = ofFloat;
        ofFloat.addUpdateListener(new vf0(this, (byte) 14));
        this.h2.addListener(new ywe(this, (byte) 0));
        this.h2.setInterpolator(t43.f);
        this.h2.setDuration(300L);
        this.h2.start();
        this.C0.getImageReceiver().v1 = (short) 300;
        this.C0.getImageReceiver().X(tq5.c(mbdVar.document), this.L1, null, null, null, mbdVar.document.size, "jpg", mbdVar, 1);
        this.C0.f();
        this.b1 = mbdVar;
        this.J1 = this.O0[2].w;
        x1();
    }

    public final void n1(int i, int i2, boolean z) {
        vk7 vk7Var;
        if (i2 == 0) {
            this.e1 = i;
        } else if (i2 == 1) {
            this.g1 = i;
        } else if (i2 == 2) {
            this.h1 = i;
        } else if (i2 == 3) {
            this.i1 = i;
        }
        A1(z);
        if (this.O0 != null) {
            int i3 = 0;
            while (true) {
                j4g[] j4gVarArr = this.O0;
                if (i3 >= j4gVarArr.length) {
                    break;
                }
                j4g j4gVar = j4gVarArr[i3];
                if (j4gVar != null) {
                    j4gVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.h1 != 0) {
            if (this.Y0 != null && ave.I.o()) {
                this.Y0.setTwoSided(true);
            }
            Drawable background = this.C0.getBackground();
            if (background instanceof vk7) {
                vk7Var = (vk7) background;
            } else {
                vk7Var = new vk7();
                vk7Var.t(this.C0);
                if (this.I1) {
                    vk7Var.p(false);
                }
            }
            vk7 vk7Var2 = vk7Var;
            vk7Var2.q(true, this.e1, this.g1, this.h1, this.i1);
            this.C0.setBackground(vk7Var2);
            this.o1 = vk7.g(this.e1, this.g1, this.h1, this.i1);
            this.p1 = 754974720;
        } else if (this.g1 != 0) {
            this.C0.setBackground(new GradientDrawable(qf0.c(this.m1), new int[]{this.e1, this.g1}));
            int X0 = pm.X0(pm.y0(this.e1, this.g1), false);
            this.p1 = X0;
            this.o1 = X0;
        } else {
            this.C0.setBackgroundColor(this.e1);
            int X02 = pm.X0(this.e1, false);
            this.p1 = X02;
            this.o1 = X02;
        }
        int i4 = ave.Wc;
        boolean e1 = ave.e1(i4);
        wwe wweVar = this.a;
        if (!e1 || (this.C0.getBackground() instanceof vk7)) {
            wweVar.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        } else if (ave.r0() instanceof vk7) {
            getThemedColor(i4);
            wweVar.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        }
        ImageView imageView = this.K0;
        if (imageView != null) {
            bwe.s(imageView, ave.Tc, wweVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.L0;
        if (imageView2 != null) {
            bwe.s(imageView2, ave.Tc, wweVar, PorterDuff.Mode.MULTIPLY);
        }
        exe exeVar = this.C0;
        if (exeVar != null) {
            exeVar.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
            this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
            this.C0.invalidate();
            if (ave.I.o() && (this.C0.getBackground() instanceof vk7)) {
                i01 i01Var = this.Y0;
                if (i01Var != null) {
                    i01Var.setTwoSided(true);
                }
                if (this.q1 < 0.0f) {
                    this.C0.getImageReceiver().U(((vk7) this.C0.getBackground()).h);
                }
            } else {
                this.C0.getImageReceiver().U(null);
                i01 i01Var2 = this.Y0;
                if (i01Var2 != null) {
                    i01Var2.setTwoSided(false);
                }
            }
            i01 i01Var3 = this.Y0;
            if (i01Var3 != null) {
                i01Var3.setProgress(this.q1);
            }
        }
        qwe qweVar = this.z0;
        if (qweVar != null) {
            qweVar.n1();
        }
        FrameLayout frameLayout = this.D0;
        if (frameLayout != null) {
            int childCount = frameLayout.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                this.D0.getChildAt(i5).invalidate();
            }
        }
        FrameLayout frameLayout2 = this.E0;
        if (frameLayout2 != null) {
            int childCount2 = frameLayout2.getChildCount();
            for (int i6 = 0; i6 < childCount2; i6++) {
                this.E0.getChildAt(i6).invalidate();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x028a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o1(boolean z) {
        int i;
        int i2;
        int i3;
        Drawable r0;
        exe exeVar;
        ImageView imageView;
        ImageView imageView2;
        ColorDrawable colorDrawable;
        vk7 vk7Var;
        yue yueVar = this.w;
        byte b = 0;
        byte b2 = this.b;
        if (b2 == 0 && yueVar == null) {
            this.C0.setBackground(ave.q0());
        } else {
            if (b2 == 2) {
                Object obj = this.G1;
                if (obj instanceof mbd) {
                    mbd mbdVar = (mbd) obj;
                    TLRPC.PhotoSize y = z ? le4.y(mbdVar.document.thumbs, 100, false, null, false) : null;
                    BitmapDrawable bitmapDrawable = y instanceof TLRPC.TL_photoStrippedSize ? new BitmapDrawable(sq5.B("b", y.bytes)) : null;
                    exe exeVar2 = this.C0;
                    exeVar2.a.X(tq5.c(mbdVar.document), this.L1, tq5.d(y, mbdVar.document), "100_100_b", bitmapDrawable, mbdVar.document.size, "jpg", mbdVar, 1);
                    exeVar2.f();
                } else if (obj instanceof g5g) {
                    g5g g5gVar = (g5g) obj;
                    int i4 = g5gVar.f;
                    int i5 = g5gVar.e;
                    int i6 = g5gVar.d;
                    int i7 = g5gVar.c;
                    int i8 = g5gVar.b;
                    this.m1 = i4;
                    n1(i8, 0, false);
                    if (i7 != 0) {
                        n1(i7, 1, false);
                    }
                    n1(i6, 2, false);
                    n1(i5, 3, false);
                    mbd mbdVar2 = this.b1;
                    if (mbdVar2 != null) {
                        exe exeVar3 = this.C0;
                        tq5 c = tq5.c(mbdVar2.document);
                        String str = this.L1;
                        mbd mbdVar3 = this.b1;
                        exeVar3.h(1, mbdVar3.document.size, c, null, mbdVar3, str, null, "jpg");
                    } else if ("d".equals(g5gVar.a)) {
                        Point point = pm.q;
                        this.C0.setImageBitmap(jjb.d(R.raw.default_pattern, Math.min(point.x, point.y), Math.max(point.x, point.y), Build.VERSION.SDK_INT >= 29 ? 1459617792 : vk7.g(i8, i7, i6, i5)));
                    }
                } else if (obj instanceof h5g) {
                    Bitmap bitmap = this.H1;
                    if (bitmap != null) {
                        this.C0.setImageBitmap(bitmap);
                    } else {
                        h5g h5gVar = (h5g) obj;
                        File file = h5gVar.e;
                        if (file != null) {
                            this.C0.p(file.getAbsolutePath(), this.L1, null);
                        } else {
                            File file2 = h5gVar.d;
                            if (file2 != null) {
                                this.C0.p(file2.getAbsolutePath(), this.L1, null);
                            } else if ("t".equals(h5gVar.a)) {
                                this.C0.setImageDrawable(ave.Z0(false));
                            } else {
                                int i9 = h5gVar.b;
                                if (i9 != 0) {
                                    this.C0.setImageResource(i9);
                                }
                            }
                        }
                    }
                } else if (obj instanceof hs6) {
                    hs6 hs6Var = (hs6) obj;
                    TLRPC.Photo photo = hs6Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize y2 = le4.y(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize y3 = le4.y(hs6Var.K.sizes, this.M1, true, null, false);
                        TLRPC.PhotoSize photoSize = y3 != y2 ? y3 : null;
                        this.C0.h(1, photoSize != null ? photoSize.size : 0, tq5.j(photoSize, hs6Var.K), tq5.j(y2, hs6Var.K), hs6Var, this.L1, "100_100_b", "jpg");
                    } else {
                        exe exeVar4 = this.C0;
                        String str2 = hs6Var.C;
                        String str3 = this.L1;
                        String str4 = hs6Var.D;
                        exeVar4.getClass();
                        exeVar4.l(tq5.g(str2), str3, tq5.g(str4), "100_100_b", null, null, 0, null);
                    }
                }
            } else if (yueVar == null) {
                this.C0.setBackground(ave.q0());
            } else {
                mf0 mf0Var = this.z1;
                if (mf0Var != null) {
                    mf0Var.dispose();
                    this.z1 = null;
                }
                int C0 = ave.C0(ave.ye);
                int i10 = (int) yueVar.j;
                int i11 = i10 != 0 ? i10 : C0;
                int C02 = ave.C0(ave.ze);
                long j = yueVar.k;
                int i12 = (int) j;
                if (i12 != 0) {
                    C02 = i12;
                } else if (j != 0) {
                    C02 = 0;
                }
                int C03 = ave.C0(ave.Ae);
                long j2 = yueVar.l;
                int i13 = (int) j2;
                if (i13 != 0) {
                    C03 = i13;
                } else if (j2 != 0) {
                    C03 = 0;
                }
                int C04 = ave.C0(ave.Be);
                long j3 = yueVar.m;
                int i14 = (int) j3;
                if (i14 != 0) {
                    C04 = i14;
                } else if (j3 != 0) {
                    i = 0;
                    if (!TextUtils.isEmpty(yueVar.o) || ave.c1()) {
                        i2 = C02;
                        i3 = C03;
                        r0 = ave.r0();
                        if (r0 != null) {
                            if (r0 instanceof vk7) {
                                ((vk7) r0).t(this.C0);
                            }
                            this.C0.setBackground(r0);
                        }
                    } else {
                        if (C03 != 0) {
                            Drawable background = this.C0.getBackground();
                            if (background instanceof vk7) {
                                vk7Var = (vk7) background;
                            } else {
                                vk7Var = new vk7();
                                vk7Var.t(this.C0);
                                if (this.I1) {
                                    vk7Var.p(false);
                                }
                            }
                            vk7 vk7Var2 = vk7Var;
                            i2 = C02;
                            i3 = C03;
                            vk7Var2.q(true, i11, i2, i3, i);
                            colorDrawable = vk7Var2;
                        } else {
                            i2 = C02;
                            i3 = C03;
                            if (i2 != 0) {
                                qf0 qf0Var = new qf0(qf0.c(yueVar.n), new int[]{i11, i2});
                                this.z1 = qf0Var.f(tq9.m0(3), new axe(this, b), 100L);
                                colorDrawable = qf0Var;
                            } else {
                                colorDrawable = new ColorDrawable(i11);
                            }
                        }
                        this.C0.setBackground(colorDrawable);
                        mbd mbdVar4 = this.b1;
                        if (mbdVar4 != null) {
                            exe exeVar5 = this.C0;
                            tq5 c2 = tq5.c(mbdVar4.document);
                            String str5 = this.L1;
                            mbd mbdVar5 = this.b1;
                            exeVar5.h(1, mbdVar5.document.size, c2, null, mbdVar5, str5, null, "jpg");
                        }
                    }
                    if (i2 != 0) {
                        int X0 = pm.X0(i11, false);
                        this.p1 = X0;
                        this.o1 = X0;
                    } else if (i3 != 0) {
                        this.o1 = vk7.g(i11, i2, i3, i);
                        this.p1 = 754974720;
                    } else {
                        int X02 = pm.X0(pm.y0(i11, i2), false);
                        this.p1 = X02;
                        this.o1 = X02;
                    }
                    exeVar = this.C0;
                    if (exeVar != null) {
                        exeVar.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
                        this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
                        this.C0.invalidate();
                        if (ave.I.o() && (this.C0.getBackground() instanceof vk7)) {
                            i01 i01Var = this.Y0;
                            if (i01Var != null) {
                                i01Var.setTwoSided(true);
                            }
                            if (this.q1 < 0.0f) {
                                this.C0.getImageReceiver().U(((vk7) this.C0.getBackground()).h);
                            }
                        } else {
                            this.C0.getImageReceiver().U(null);
                            i01 i01Var2 = this.Y0;
                            if (i01Var2 != null) {
                                i01Var2.setTwoSided(false);
                            }
                        }
                        i01 i01Var3 = this.Y0;
                        if (i01Var3 != null) {
                            i01Var3.setProgress(this.q1);
                        }
                    }
                    if (this.O0 != null) {
                        int i15 = 0;
                        while (true) {
                            j4g[] j4gVarArr = this.O0;
                            if (i15 >= j4gVarArr.length) {
                                break;
                            }
                            j4gVarArr[i15].b(0, i11);
                            this.O0[i15].b(1, i2);
                            this.O0[i15].b(2, i3);
                            this.O0[i15].b(3, i);
                            i15++;
                        }
                    }
                    imageView = this.K0;
                    wwe wweVar = this.a;
                    if (imageView != null) {
                        bwe.s(imageView, ave.Tc, wweVar, PorterDuff.Mode.MULTIPLY);
                    }
                    imageView2 = this.L0;
                    if (imageView2 != null) {
                        bwe.s(imageView2, ave.Tc, wweVar, PorterDuff.Mode.MULTIPLY);
                    }
                    f1();
                }
                i = C04;
                if (TextUtils.isEmpty(yueVar.o)) {
                }
                i2 = C02;
                i3 = C03;
                r0 = ave.r0();
                if (r0 != null) {
                }
                if (i2 != 0) {
                }
                exeVar = this.C0;
                if (exeVar != null) {
                }
                if (this.O0 != null) {
                }
                imageView = this.K0;
                wwe wweVar2 = this.a;
                if (imageView != null) {
                }
                imageView2 = this.L0;
                if (imageView2 != null) {
                }
                f1();
            }
        }
        this.I1 = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!Z0(z)) {
            return false;
        }
        X0(true);
        return super.onBackPressed(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBottomSheetCreated() {
        super.onBottomSheetCreated();
        fo5 fo5Var = this.parentLayout;
        if (fo5Var == null || fo5Var.getBottomSheet() == null) {
            return;
        }
        this.parentLayout.getBottomSheet().E(getThemedColor(ave.b5));
        if (this.b != 2 || this.O1 == 0) {
            return;
        }
        this.parentLayout.getBottomSheet().t0(-16777216);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ws7.f(this.currentAccount).b(this, ws7.v3);
        ws7.e().b(this, ws7.r4);
        ws7.e().b(this, ws7.s4);
        getNotificationCenter().b(this, ws7.D5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            ws7.e().b(this, ws7.I4);
        }
        if (b == 2 || b == 1) {
            ave.N = true;
        }
        if (b == 0 && this.w == null) {
            this.J1 = ave.f0;
        } else {
            Point point = pm.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / pm.p));
            sb.append("_");
            this.L1 = loa.l(sb, (int) (max / pm.p), "_f");
            this.M1 = Math.max(point.x, point.y);
            ws7.e().b(this, ws7.o4);
            ws7.e().b(this, ws7.n4);
            this.y1 = ls3.q(this.currentAccount).k();
            if (this.Z0 == null) {
                this.Z0 = new ArrayList();
                wi7.c0(this.currentAccount).q0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ws7.f(this.currentAccount).n(this, ws7.v3);
        ws7.e().n(this, ws7.r4);
        ws7.e().n(this, ws7.s4);
        getNotificationCenter().n(this, ws7.D5);
        c4a c4aVar = this.p0;
        if (c4aVar != null && this.V != null) {
            c4aVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.V);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.u1 == null) {
            pm.h3(new doa((byte) 12));
        }
        int i = ws7.I4;
        if (b == 2) {
            Bitmap bitmap = this.B1;
            if (bitmap != null) {
                bitmap.recycle();
                this.B1 = null;
            }
            this.a.k(null, null, null);
            ws7.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            ws7.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            ws7.e().n(this, ws7.o4);
            ws7.e().n(this, ws7.n4);
        }
        super.onFragmentDestroy();
        Y0(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.J1) {
            this.A1.b(false);
        }
        ave.b = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        qma qmaVar = this.t0;
        if (qmaVar != null) {
            qmaVar.f();
        }
        hxe hxeVar = this.A0;
        if (hxeVar != null) {
            hxeVar.f();
        }
        if (this.J1) {
            this.A1.b(true);
        }
        ave.b = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a1();
            try {
                erf erfVar = this.o0;
                if (erfVar != null) {
                    pm.B3(erfVar, getThemedColor(ave.m8));
                }
                i01 i01Var = this.Y0;
                if (i01Var != null) {
                    i01Var.setOuterColor(getThemedColor(ave.Ej));
                    this.Y0.invalidate();
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (z || this.b != 2) {
            return;
        }
        this.a.k(null, null, null);
        ws7.e().k(ws7.I4, new Object[0]);
    }

    public final void p1(long j) {
        this.O1 = j;
        this.P1 = j == 0 || j == getUserConfig().e();
    }

    public final void q1(boolean z, boolean z2, float f) {
        this.K1 = z;
        this.J1 = z2;
        this.s1 = Math.min(f, 1.0f);
    }

    public final void r1(wl1 wl1Var) {
        float f;
        if (this.C0 == null) {
            return;
        }
        nca ncaVar = this.a.c.a[0];
        Bitmap bitmap = ncaVar.g;
        if (bitmap == null || ncaVar.h != null) {
            f = this.c2 + 0.0f;
        } else {
            float width = bitmap.getWidth();
            f = ((this.C0.getMeasuredWidth() - (Math.max(this.C0.getMeasuredWidth() / width, this.C0.getMeasuredHeight() / bitmap.getHeight()) * width)) / 2.0f) + this.c2 + 0.0f;
        }
        wl1Var.e0(wl1Var.getY() - ((-this.C0.N) + 0.0f), f, this.R1 ? this.s1 * this.t1 : 0.0f, this.C0.getMeasuredHeight());
    }

    public final void s1() {
        if (this.y0 == null || this.P0 == null || this.w.g == 0) {
            return;
        }
        SharedPreferences g1 = gg7.g1();
        byte b = 0;
        if (g1.getBoolean("bganimationhint", false)) {
            return;
        }
        if (this.F0 == null) {
            xj5 xj5Var = new xj5(getParentActivity(), 8);
            this.F0 = xj5Var;
            xj5Var.setShowingDuration(5000L);
            this.F0.setAlpha(0.0f);
            this.F0.setVisibility(4);
            this.F0.setText(rf6.M0(2131753705, null));
            this.F0.setExtraTranslationY(pm.M(6.0f));
            this.p0.addView(this.F0, g2i.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        pm.i3(new mwe(this, g1, b), 500L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(wue wueVar) {
        this.a.a = wueVar;
    }

    public final void t1(int i, boolean z, boolean z2) {
        int indexOf;
        boolean z3 = z && i == 1 && this.b1 != null;
        byte b = this.b;
        if (z) {
            if (i != 0) {
                this.c1 = this.b1;
                this.r1 = this.q1;
                this.V0.f();
                ArrayList arrayList = this.Z0;
                if (arrayList != null) {
                    mbd mbdVar = this.b1;
                    if (mbdVar == null) {
                        indexOf = 0;
                    } else {
                        indexOf = arrayList.indexOf(mbdVar) + (b == 2 ? 1 : 0);
                    }
                    this.W0.g1(indexOf, (this.U0.getMeasuredWidth() - pm.M(124.0f)) / 2);
                }
            } else if (b == 2) {
                this.f1 = this.e1;
                int i2 = this.g1;
                this.j1 = i2;
                int i3 = this.h1;
                this.k1 = i3;
                int i4 = this.i1;
                this.l1 = i4;
                this.n1 = this.T;
                this.a0.f(0, 4, i4 != 0 ? 4 : i3 != 0 ? 3 : i2 != 0 ? 2 : 1, false);
                this.a0.e(this.i1, 3);
                this.a0.e(this.h1, 2);
                this.a0.e(this.g1, 1);
                this.a0.e(this.e1, 0);
            }
        }
        if (b == 1 || b == 2) {
            this.O0[z3 ? (char) 2 : (char) 0].setVisibility(0);
        }
        if (i == 1) {
            i01 i01Var = this.Y0;
            if (!i01Var.Q) {
                float f = this.q1;
                if (f < 0.0f) {
                    float f2 = -f;
                    this.q1 = f2;
                    i01Var.setProgress(f2);
                }
            }
        }
        FrameLayout[] frameLayoutArr = this.Q0;
        if (!z2) {
            char c = i == 0 ? (char) 1 : (char) 0;
            if (z) {
                frameLayoutArr[i].setVisibility(0);
                if (b == 1) {
                    this.z0.setTranslationY(i == 1 ? -pm.M(21.0f) : 0.0f);
                    this.O0[2].setAlpha(z3 ? 1.0f : 0.0f);
                    this.O0[0].setAlpha(z3 ? 0.0f : 1.0f);
                    if (i == 1) {
                        frameLayoutArr[i].setAlpha(1.0f);
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        frameLayoutArr[c].setAlpha(0.0f);
                    }
                    pm.x1(this.a0.I[1]);
                } else if (b == 2) {
                    this.z0.setTranslationY(pm.M((this.F1 == null ? 0 : 58) + 72) + (-pm.M(i == 0 ? 343.0f : 316.0f)) + (e1() ? pm.n : 0));
                    this.O0[2].setAlpha(z3 ? 1.0f : 0.0f);
                    this.O0[0].setAlpha(z3 ? 0.0f : 1.0f);
                    if (frameLayoutArr[c].getVisibility() == 0) {
                        frameLayoutArr[c].setAlpha(0.0f);
                        frameLayoutArr[i].setAlpha(1.0f);
                        frameLayoutArr[i].setTranslationY(0.0f);
                    } else {
                        frameLayoutArr[i].setTranslationY(0.0f);
                    }
                } else {
                    if (i == 1) {
                        frameLayoutArr[i].setAlpha(1.0f);
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        frameLayoutArr[c].setAlpha(0.0f);
                    }
                    pm.x1(this.a0.I[1]);
                }
            } else {
                this.z0.setTranslationY(0.0f);
                frameLayoutArr[i].setTranslationY(r9.getMeasuredHeight());
                this.O0[0].setAlpha(1.0f);
                this.O0[2].setAlpha(1.0f);
                this.C0.setAlpha(1.0f);
            }
            if (!z) {
                frameLayoutArr[i].setVisibility(4);
            } else if (frameLayoutArr[c].getVisibility() == 0) {
                frameLayoutArr[c].setAlpha(1.0f);
                frameLayoutArr[c].setVisibility(4);
            }
            if (b == 1 || b == 2) {
                this.O0[z3 ? (char) 0 : (char) 2].setVisibility(4);
                return;
            } else {
                if (i == 1) {
                    frameLayoutArr[c].setAlpha(0.0f);
                    return;
                }
                return;
            }
        }
        this.w1 = new AnimatorSet();
        ArrayList arrayList2 = new ArrayList();
        int i5 = i == 0 ? 1 : 0;
        if (z) {
            frameLayoutArr[i].setVisibility(0);
            if (b == 1) {
                arrayList2.add(ObjectAnimator.ofFloat(this.z0, (Property<qwe, Float>) View.TRANSLATION_Y, i == 1 ? -pm.M(21.0f) : 0.0f));
                j4g j4gVar = this.O0[2];
                Property property = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(j4gVar, (Property<j4g, Float>) property, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.O0[0], (Property<j4g, Float>) property, z3 ? 0.0f : 1.0f));
                if (i == 1) {
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property, 0.0f, 1.0f));
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i5], (Property<FrameLayout, Float>) property, 0.0f));
                }
                pm.x1(this.a0.I[1]);
            } else if (b == 2) {
                qwe qweVar = this.z0;
                Property property2 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(qweVar, (Property<qwe, Float>) property2, pm.M((this.F1 == null ? 0 : 58) + 72) + (-frameLayoutArr[i].getMeasuredHeight()) + (e1() ? pm.n : 0)));
                j4g j4gVar2 = this.O0[2];
                Property property3 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(j4gVar2, (Property<j4g, Float>) property3, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.O0[0], (Property<j4g, Float>) property3, z3 ? 0.0f : 1.0f));
                if (frameLayoutArr[i5].getVisibility() == 0) {
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i5], (Property<FrameLayout, Float>) property3, 0.0f));
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property3, 0.0f, 1.0f));
                    frameLayoutArr[i].setTranslationY(0.0f);
                } else {
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property2, r6.getMeasuredHeight(), 0.0f));
                }
            } else {
                if (i == 1) {
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i5], (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                }
                pm.x1(this.a0.I[1]);
            }
        } else {
            qwe qweVar2 = this.z0;
            Property property4 = View.TRANSLATION_Y;
            arrayList2.add(ObjectAnimator.ofFloat(qweVar2, (Property<qwe, Float>) property4, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property4, r6.getMeasuredHeight()));
            j4g j4gVar3 = this.O0[0];
            Property property5 = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(j4gVar3, (Property<j4g, Float>) property5, 1.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.O0[2], (Property<j4g, Float>) property5, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.C0, (Property<exe, Float>) property5, 1.0f));
        }
        this.w1.playTogether(arrayList2);
        this.w1.addListener(new zwe(this, z, i5, i, z3));
        this.w1.setInterpolator(t43.g);
        this.w1.setDuration(200L);
        this.w1.start();
    }

    public final void u1() {
        if (this.m2 != null) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) (e1() ? this.parentLayout.getBottomSheet().getWindow() : getParentActivity().getWindow()).getDecorView();
        Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        this.T1.setAlpha(0.0f);
        frameLayout.draw(canvas);
        this.T1.setAlpha(1.0f);
        Paint paint = new Paint(1);
        paint.setColor(-16777216);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint2 = new Paint(1);
        paint2.setFilterBitmap(true);
        int[] iArr = new int[2];
        this.T1.getLocationInWindow(iArr);
        float f = iArr[0];
        float f2 = iArr[1];
        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + pm.n;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        ei1 ei1Var = new ei1(this, getParentActivity(), canvas, (this.T1.getMeasuredWidth() / 2.0f) + f, (this.T1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 2);
        this.m2 = ei1Var;
        ei1Var.setOnTouchListener(new n42((byte) 24));
        this.n2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o2 = ofFloat;
        ofFloat.addUpdateListener(new fi1(this, (byte) 3));
        this.o2.addListener(new ywe(this, (byte) 6));
        this.o2.setDuration(400L);
        this.o2.setInterpolator(dv3.e);
        this.o2.start();
        frameLayout.addView(this.m2, new ViewGroup.LayoutParams(-1, -1));
        pm.h3(new hwe(this, (byte) 2));
    }

    public final void v1(boolean z) {
        long j = this.O1;
        if (j > 0) {
            this.E1.c(rf6.M0(2131754165, null));
            return;
        }
        if (j >= 0) {
            this.E1.c(rf6.M0(2131754167, null));
            return;
        }
        iqb O0 = getMessagesController().O0(Long.valueOf(-this.O1));
        fxe fxeVar = this.E1;
        byte b = 1;
        if (O0 == null) {
            fxeVar.c(rf6.a0(null, null, 2131754166, rf6.M0(2131754900, null).toLowerCase()));
            return;
        }
        fxeVar.c(rf6.a0(null, null, 2131754166, O0.title));
        osd osdVar = this.a2;
        if (osdVar != null && osdVar.level < b1()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
            fn2 fn2Var = this.v1;
            if (fn2Var == null) {
                fn2Var = new fn2(R.drawable.mini_switch_lock, 0);
                this.v1 = fn2Var;
                fn2Var.n = 1;
            }
            spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) rf6.G(b1(), "ReactionLevelRequiredBtn", new Object[0]));
            this.E1.b(spannableStringBuilder, z);
            return;
        }
        osd osdVar2 = this.a2;
        if (osdVar2 != null) {
            this.E1.b(null, z);
            return;
        }
        if (this.O1 >= 0 || this.Y1 || this.Z1 || osdVar2 != null) {
            return;
        }
        this.Y1 = true;
        getMessagesController().I0().j(this.O1, new kwe(this, b));
    }

    public final void w1() {
        if (this.K1 && this.B1 == null) {
            Bitmap bitmap = this.H1;
            if (bitmap != null) {
                this.C1 = bitmap;
                this.B1 = Utilities.e(bitmap);
            } else {
                ImageReceiver imageReceiver = this.C0.getImageReceiver();
                if (imageReceiver.D() || imageReceiver.q0 != null) {
                    this.C1 = imageReceiver.m();
                    this.B1 = Utilities.e(imageReceiver.m());
                }
            }
        }
        if (!this.K1) {
            o1(false);
            return;
        }
        Bitmap bitmap2 = this.B1;
        if (bitmap2 != null) {
            this.C0.setImageBitmap(bitmap2);
        }
    }

    public final void x1() {
        long j;
        String str;
        File file;
        FrameLayout frameLayout;
        int i;
        Object obj = this.b1;
        if (obj == null) {
            obj = this.G1;
        }
        if (obj instanceof mbd) {
            mbd mbdVar = (mbd) obj;
            String t = le4.t(null, mbdVar.document);
            if (TextUtils.isEmpty(t)) {
                return;
            }
            le4.I(this.currentAccount);
            File M = le4.M(mbdVar.document, null, true, true);
            j = mbdVar.document.size;
            str = t;
            file = M;
        } else {
            if (!(obj instanceof hs6)) {
                return;
            }
            hs6 hs6Var = (hs6) obj;
            TLRPC.Photo photo = hs6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize y = le4.y(photo.sizes, this.M1, true, null, false);
                le4.I(this.currentAccount);
                file = le4.M(y, null, true, true);
                str = le4.t(null, y);
                i = y.size;
            } else {
                file = sq5.w(hs6Var.C);
                str = file.getName();
                i = hs6Var.G;
            }
            j = i;
            if (TextUtils.isEmpty(str)) {
                return;
            }
        }
        boolean exists = file.exists();
        int i2 = this.currentAccount;
        byte b = this.b;
        if (exists) {
            ls3.q(i2).v(this);
            this.C0.invalidate();
            if (b == 2) {
                if (j == 0 || this.O1 != 0) {
                    this.x0.setSubtitle(null);
                } else {
                    this.x0.setSubtitle(pm.j0(j, false, false));
                }
            }
        } else {
            ls3.q(i2).a(str, null, this);
            if (b == 2 && this.O1 == 0) {
                this.x0.setSubtitle(rf6.M0(2131748414, null));
            }
            this.C0.invalidate();
        }
        if (this.b1 == null && (frameLayout = this.D0) != null) {
            frameLayout.setAlpha(exists ? 1.0f : 0.5f);
        }
        if (b == 0) {
            this.h0.setEnabled(exists);
            this.h0.setAlpha(exists ? 1.0f : 0.5f);
            return;
        }
        if (b != 2) {
            this.f.setEnabled(exists);
            this.f.setAlpha(exists ? 1.0f : 0.5f);
            return;
        }
        this.H0.setEnabled(exists);
        fxe fxeVar = this.E1;
        if (fxeVar != null) {
            fxeVar.setAlpha(exists ? 1.0f : 0.5f);
        }
        fxe fxeVar2 = this.F1;
        if (fxeVar2 != null) {
            fxeVar2.setAlpha(exists ? 1.0f : 0.5f);
        }
    }

    public final void y1() {
        this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
        this.C0.invalidate();
        this.U0.n1();
        if (this.q1 >= 0.0f) {
            this.C0.getImageReceiver().U(null);
        } else {
            if (Build.VERSION.SDK_INT >= 29) {
                this.C0.getImageReceiver().O(null);
            }
            if (this.C0.getBackground() instanceof vk7) {
                this.C0.getImageReceiver().U(((vk7) this.C0.getBackground()).h);
            }
        }
        this.a.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        f1();
    }

    public final void z1() {
        byte b = 2;
        byte b2 = this.b;
        byte b3 = 1;
        if (b2 == 1 || b2 == 2) {
            if (this.b1 == null && (this.G1 instanceof g5g)) {
                this.O0[2].a(false, true);
            }
            this.O0[this.b1 != null ? (char) 2 : (char) 0].setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            j4g j4gVar = this.O0[2];
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(j4gVar, (Property<j4g, Float>) property, this.b1 != null ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.O0[0], (Property<j4g, Float>) property, this.b1 != null ? 0.0f : 1.0f));
            animatorSet.addListener(new ywe(this, b3));
            animatorSet.setInterpolator(t43.g);
            animatorSet.setDuration(200L);
            animatorSet.start();
            return;
        }
        boolean isEnabled = this.O0[0].isEnabled();
        mbd mbdVar = this.b1;
        if (isEnabled == (mbdVar != null)) {
            return;
        }
        if (mbdVar == null) {
            this.O0[0].a(false, true);
        }
        this.O0[0].setEnabled(this.b1 != null);
        if (this.b1 != null) {
            this.O0[0].setVisibility(0);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.O0[1].getLayoutParams();
        AnimatorSet animatorSet2 = new AnimatorSet();
        int M = (pm.M(9.0f) + layoutParams.width) / 2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.O0[0], (Property<j4g, Float>) View.ALPHA, this.b1 == null ? 0.0f : 1.0f));
        j4g j4gVar2 = this.O0[0];
        Property property2 = View.TRANSLATION_X;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(j4gVar2, (Property<j4g, Float>) property2, this.b1 != null ? 0.0f : M));
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.O0[1], (Property<j4g, Float>) property2, this.b1 == null ? -M : 0.0f));
        animatorSet2.setInterpolator(t43.g);
        animatorSet2.setDuration(200L);
        animatorSet2.addListener(new ywe(this, b));
        animatorSet2.start();
    }

    @Override // js3
    public final void i(long j, long j2) {
    }

    @Override // js3
    public final void m(long j, long j2) {
    }

    public kxe(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new wwe(this);
        this.d = true;
        this.n = 1;
        oue oueVar = new oue(this, 0, false);
        this.W = oueVar;
        oue oueVar2 = new oue(this, 0, true);
        this.X = oueVar2;
        oue oueVar3 = new oue(this, 1, false);
        this.Y = oueVar3;
        oue oueVar4 = new oue(this, 1, true);
        this.Z = oueVar4;
        this.c0 = -1;
        this.d0 = new hwe(this, (byte) 0);
        this.B0 = new exe[2];
        this.Q0 = new FrameLayout[2];
        this.R0 = new TextView[2];
        this.S0 = new TextView[2];
        this.T0 = new FrameLayout[2];
        this.a1 = new HashMap();
        this.q1 = 0.5f;
        this.s1 = 0.0f;
        this.x1 = PorterDuff.Mode.SRC_IN;
        this.D1 = 1.0f;
        this.L1 = "640_360";
        this.M1 = 1920;
        this.P1 = true;
        this.X1 = new ux4(getParentActivity(), new m59(this, (byte) 20));
        this.Y1 = false;
        this.Z1 = false;
        this.b = (byte) 2;
        this.G1 = obj;
        this.H1 = bitmap;
        this.I1 = z;
        if (obj instanceof g5g) {
            g5g g5gVar = (g5g) obj;
            this.J1 = g5gVar.i;
            mbd mbdVar = g5gVar.g;
            this.b1 = mbdVar;
            if (mbdVar != null) {
                float f = g5gVar.h;
                this.q1 = f;
                if (f < 0.0f && !ave.I.o()) {
                    this.q1 *= -1.0f;
                }
            }
        }
        oueVar.v = true;
        oueVar3.v = true;
        oueVar2.v = true;
        oueVar4.v = true;
    }

    public kxe(zue zueVar) {
        this(zueVar, false, 0, false, false);
    }
}
