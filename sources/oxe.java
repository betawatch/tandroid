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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class oxe extends e implements ar3, fq7 {
    public lxe A0;
    public u4g A1;
    public final ixe[] B0;
    public Bitmap B1;
    public ixe C0;
    public Bitmap C1;
    public FrameLayout D0;
    public float D1;
    public FrameLayout E0;
    public jxe E1;
    public zh5 F0;
    public jxe F1;
    public AnimatorSet G0;
    public Object G1;
    public final int H;
    public wwe H0;
    public Bitmap H1;
    public final int I;
    public ywe I0;
    public boolean I1;
    public final int J;
    public ywe J0;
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
    public nxe N1;
    public final long O;
    public g4g[] O0;
    public long O1;
    public final long P;
    public g4g[] P0;
    public boolean P1;
    public final long Q;
    public final FrameLayout[] Q0;
    public boolean Q1;
    public final float R;
    public final TextView[] R0;
    public boolean R1;
    public final String S;
    public final TextView[] S0;
    public n39 S1;
    public final int T;
    public final FrameLayout[] T0;
    public t7 T1;
    public long U;
    public tve U0;
    public ValueAnimator U1;
    public p75 V;
    public mxe V0;
    public xb8 V1;
    public final sue W;
    public h66 W0;
    public xwe W1;
    public final sue X;
    public bh5 X0;
    public final aw4 X1;
    public final sue Y;
    public d01 Y0;
    public boolean Y1;
    public final sue Z;
    public ArrayList Z0;
    public boolean Z1;
    public final axe a;
    public q a0;
    public final HashMap a1;
    public usd a2;
    public final byte b;
    public int b0;
    public qbd b1;
    public float b2;
    public Scroller c;
    public int c0;
    public qbd c1;
    public float c2;
    public final boolean d;
    public final Runnable d0;
    public qbd d1;
    public float d2;
    public f52 e;
    public boolean e0;
    public int e1;
    public float e2;
    public t7 f;
    public c91 f0;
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
    public final dve j0;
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
    public yh1 m2;
    public int n;
    public ArrayList n0;
    public int n1;
    public float n2;
    public drf o0;
    public int o1;
    public ValueAnimator o2;
    public sz9 p0;
    public int p1;
    public UndoView q0;
    public float q1;
    public Drawable r;
    public FrameLayout r0;
    public float r1;
    public int s;
    public a89 s0;
    public float s1;
    public aaa t0;
    public float t1;
    public jq4 u0;
    public kxe u1;
    public n57 v0;
    public jm2 v1;
    public final cve w;
    public boolean w0;
    public AnimatorSet w1;
    public boolean x;
    public a x0;
    public final PorterDuff.Mode x1;
    public final int y;
    public m7 y0;
    public int y1;
    public uwe z0;
    public lf0 z1;

    /* JADX WARN: Multi-variable type inference failed */
    public oxe(dve dveVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        cve i2;
        this.a = new axe(this);
        this.d = true;
        this.n = 1;
        sue sueVar = new sue(this, 0, false);
        this.W = sueVar;
        sue sueVar2 = new sue(this, 0, true);
        this.X = sueVar2;
        sue sueVar3 = new sue(this, 1, false);
        this.Y = sueVar3;
        sue sueVar4 = new sue(this, 1, true);
        this.Z = sueVar4;
        this.c0 = -1;
        this.d0 = new lwe(this, (byte) 0);
        this.B0 = new ixe[2];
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
        this.X1 = new aw4(getParentActivity(), new abb((Object) this, (byte) 2));
        this.Y1 = false;
        this.Z1 = false;
        this.b = i;
        this.k0 = z3;
        this.j0 = dveVar;
        this.m0 = z;
        this.l0 = z2;
        if (i == 1) {
            i2 = dveVar.i(!z2);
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
            i2 = dveVar.i(false);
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
            eve.M = eve.B0();
            eve.O = true;
            eve.P = true;
            eve.q(dveVar, false, false);
        }
        jq7.e().k(jq7.D4, new Object[0]);
        sueVar.v = true;
        sueVar3.v = true;
        sueVar2.v = true;
        sueVar4.v = true;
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
        ywe yweVar;
        boolean z2;
        int i2;
        BlendMode blendMode;
        int i3 = Build.VERSION.SDK_INT;
        byte b = this.b;
        cve cveVar = this.w;
        if (i3 >= 29) {
            if (b == 0) {
                i2 = cveVar != null ? (int) cveVar.l : getThemedColor(eve.Ae);
            } else if (b == 1) {
                i2 = eve.C0(eve.Ae);
                long j = cveVar.l;
                int i4 = (int) j;
                if (i4 != 0) {
                    i2 = i4;
                }
            } else {
                if (this.G1 instanceof b5g) {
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
                    int C0 = eve.C0(eve.ze);
                    long j2 = cveVar.k;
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
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.I0, (Property<ywe, Float>) View.ALPHA, z2 ? 1.0f : 0.0f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.I0, (Property<ywe, Float>) View.SCALE_X, z2 ? 1.0f : 0.0f);
                    f = 1.0f;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.I0, (Property<ywe, Float>) View.SCALE_Y, z2 ? 1.0f : 0.0f);
                    g4g g4gVar = this.O0[0];
                    Property property = View.TRANSLATION_X;
                    c2 = 5;
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(g4gVar, (Property<g4g, Float>) property, z2 ? pm.M(34.0f) : 0.0f);
                    i = 0;
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.O0[1], (Property<g4g, Float>) property, z2 ? -pm.M(34.0f) : 0.0f);
                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.O0[c], (Property<g4g, Float>) property, z2 ? pm.M(34.0f) : 0.0f);
                    Animator[] animatorArr = new Animator[6];
                    animatorArr[0] = ofFloat;
                    animatorArr[1] = ofFloat2;
                    animatorArr[c] = ofFloat3;
                    animatorArr[3] = ofFloat4;
                    animatorArr[4] = ofFloat5;
                    animatorArr[5] = ofFloat6;
                    animatorSet2.playTogether(animatorArr);
                    this.M0.setDuration(180L);
                    this.M0.addListener(new cxe(this, b2));
                    this.M0.setInterpolator(q33.g);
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
                yweVar = this.J0;
                if (yweVar == null) {
                    int i6 = yweVar.getTag() != null ? 1 : i;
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
                        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.J0, (Property<ywe, Float>) View.ALPHA, f);
                        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.J0, (Property<ywe, Float>) View.SCALE_X, f);
                        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.J0, (Property<ywe, Float>) View.SCALE_Y, f);
                        g4g g4gVar2 = this.P0[0];
                        Property property2 = View.TRANSLATION_X;
                        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(g4gVar2, (Property<g4g, Float>) property2, -pm.M(34.0f));
                        ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(this.P0[1], (Property<g4g, Float>) property2, pm.M(34.0f));
                        int i7 = c2;
                        Animator[] animatorArr2 = new Animator[i7];
                        animatorArr2[0] = ofFloat7;
                        animatorArr2[1] = ofFloat8;
                        animatorArr2[c] = ofFloat9;
                        animatorArr2[3] = ofFloat10;
                        animatorArr2[4] = ofFloat11;
                        animatorSet4.playTogether(animatorArr2);
                        this.N0.setDuration(180L);
                        this.N0.addListener(new cxe(this, i7));
                        this.N0.setInterpolator(q33.g);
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
        yweVar = this.J0;
        if (yweVar == null) {
        }
    }

    public final void B1() {
        int childCount = this.U0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.U0.getChildAt(i);
            if (childAt instanceof x48) {
                ((x48) childAt).w(true);
            }
        }
    }

    @Override // ar3
    public final void F(boolean z) {
        x1();
    }

    @Override // ar3
    public final void T(String str) {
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
        ixe ixeVar = this.C0;
        byte b = 3;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(ixeVar, (Property<ixe, Float>) View.SCALE_X, this.D1), ObjectAnimator.ofFloat(this.C0, (Property<ixe, Float>) View.SCALE_Y, this.D1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(ixeVar, (Property<ixe, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.C0, (Property<ixe, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.C0, (Property<ixe, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.C0, (Property<ixe, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.G0.setInterpolator(q33.g);
        this.G0.addListener(new cxe(this, b));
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
        qbd qbdVar;
        File file2;
        String str;
        int i2;
        qbd qbdVar2;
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
        x8d c2;
        byte b = 2;
        if (this.O1 < 0) {
            usd usdVar = this.a2;
            if (usdVar != null && usdVar.level < b1()) {
                getMessagesController().I0().W(this.O1, this.a2, new owe(this, b));
                return;
            } else if (this.a2 == null) {
                return;
            }
        }
        if (!getUserConfig().p() && z) {
            showDialog(new gn8((e) this, 22, true));
            return;
        }
        dve dveVar = eve.I;
        String h = dveVar.h(null, this.K1);
        int i8 = 0;
        String h2 = this.K1 ? dveVar.h(null, false) : h;
        File e = h4g.e(h);
        Object obj3 = this.G1;
        if (obj3 instanceof qbd) {
            Bitmap bitmap = this.C1;
            if (bitmap != null) {
                try {
                    h4g.c(bitmap, Bitmap.CompressFormat.JPEG, e);
                } catch (Exception e2) {
                    xc4.g(e2, true);
                }
            } else {
                ImageReceiver imageReceiver = this.C0.getImageReceiver();
                if (imageReceiver.D() || imageReceiver.q0 != null) {
                    try {
                        h4g.c(imageReceiver.m(), Bitmap.CompressFormat.JPEG, e);
                    } catch (Exception e3) {
                        xc4.g(e3, true);
                    }
                }
                z2 = false;
                if (!z2) {
                    qbd qbdVar3 = (qbd) this.G1;
                    sc4.I(this.currentAccount);
                    try {
                        z2 = h4g.a(sc4.M(qbdVar3.document, null, true, true), e);
                    } catch (Exception e4) {
                        xc4.g(e4, true);
                        z2 = false;
                    }
                }
                j = 0;
            }
            z2 = true;
            if (!z2) {
            }
            j = 0;
        } else if (obj3 instanceof b5g) {
            qbd qbdVar4 = this.b1;
            if (qbdVar4 == null || qbdVar4.document == null) {
                j = 0;
            } else {
                try {
                    sc4.I(this.currentAccount);
                    j = 0;
                    try {
                        q4g.e(ck5.c(n4g.b(this.b1)), new p5b(sc4.M(this.b1.document, null, true, true), (byte) 4));
                    } catch (Throwable th) {
                        th = th;
                        xc4.g(th, true);
                        z2 = true;
                        z3 = false;
                        i = 4;
                        if (this.K1) {
                        }
                        obj = this.G1;
                        int i9 = 45;
                        if (obj instanceof qbd) {
                        }
                        zue zueVar = new zue();
                        zueVar.a = h2;
                        zueVar.b = h;
                        zueVar.c = str;
                        zueVar.i = this.K1;
                        zueVar.j = this.J1;
                        zueVar.d = i8;
                        zueVar.e = i4;
                        zueVar.f = i3;
                        zueVar.g = i5;
                        zueVar.h = i2;
                        if (this.R1) {
                        }
                        zueVar.k = this.q1;
                        obj2 = this.G1;
                        if (obj2 instanceof b5g) {
                        }
                        j2 = this.O1;
                        zueVar.n = j2;
                        if (j2 != j) {
                        }
                        zueVar.o = z;
                        rd7.w1(this.currentAccount).Q4(file2, zueVar, str == null && this.O1 == j, 0L);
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
            if (obj3 instanceof c5g) {
                c5g c5gVar = (c5g) obj3;
                if (c5gVar.b != 0 || "t".equals(c5gVar.a)) {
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
                            File file3 = c5gVar.e;
                            file = file3 != null ? file3 : c5gVar.d;
                        } else {
                            Bitmap createBitmap = Bitmap.createBitmap((int) this.e2, this.H1.getHeight(), Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(createBitmap);
                            i = 4;
                            canvas.translate(-((this.c2 / this.b2) * (this.H1.getWidth() - createBitmap.getWidth())), 0.0f);
                            canvas.drawBitmap(this.H1, 0.0f, 0.0f, (Paint) null);
                            File file4 = new File(sc4.B(4), Utilities.b.nextInt() + ".jpg");
                            c5gVar.d = file4;
                            h4g.c(createBitmap, Bitmap.CompressFormat.JPEG, file4);
                            createBitmap.recycle();
                            file = c5gVar.d;
                        }
                        z3 = file.equals(e);
                        if (z3) {
                            z2 = true;
                        } else {
                            try {
                                z2 = h4g.a(file, e);
                            } catch (Exception e6) {
                                e = e6;
                                xc4.g(e, true);
                                z2 = false;
                                if (this.K1) {
                                }
                                obj = this.G1;
                                int i92 = 45;
                                if (obj instanceof qbd) {
                                }
                                zue zueVar2 = new zue();
                                zueVar2.a = h2;
                                zueVar2.b = h;
                                zueVar2.c = str;
                                zueVar2.i = this.K1;
                                zueVar2.j = this.J1;
                                zueVar2.d = i8;
                                zueVar2.e = i4;
                                zueVar2.f = i3;
                                zueVar2.g = i5;
                                zueVar2.h = i2;
                                if (this.R1) {
                                }
                                zueVar2.k = this.q1;
                                obj2 = this.G1;
                                if (obj2 instanceof b5g) {
                                }
                                j2 = this.O1;
                                zueVar2.n = j2;
                                if (j2 != j) {
                                }
                                zueVar2.o = z;
                                rd7.w1(this.currentAccount).Q4(file2, zueVar2, str == null && this.O1 == j, 0L);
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
                        xc4.g(e, true);
                        z2 = false;
                        if (this.K1) {
                        }
                        obj = this.G1;
                        int i922 = 45;
                        if (obj instanceof qbd) {
                        }
                        zue zueVar22 = new zue();
                        zueVar22.a = h2;
                        zueVar22.b = h;
                        zueVar22.c = str;
                        zueVar22.i = this.K1;
                        zueVar22.j = this.J1;
                        zueVar22.d = i8;
                        zueVar22.e = i4;
                        zueVar22.f = i3;
                        zueVar22.g = i5;
                        zueVar22.h = i2;
                        if (this.R1) {
                        }
                        zueVar22.k = this.q1;
                        obj2 = this.G1;
                        if (obj2 instanceof b5g) {
                        }
                        j2 = this.O1;
                        zueVar22.n = j2;
                        if (j2 != j) {
                        }
                        zueVar22.o = z;
                        rd7.w1(this.currentAccount).Q4(file2, zueVar22, str == null && this.O1 == j, 0L);
                        if (z5) {
                        }
                        z7 = z6;
                        if (z7) {
                        }
                    }
                }
            } else {
                i = 4;
                if (obj3 instanceof zp6) {
                    zp6 zp6Var = (zp6) obj3;
                    TLRPC.Photo photo = zp6Var.K;
                    if (photo != null) {
                        qnc y = sc4.y(photo.sizes, this.M1, true, null, false);
                        sc4.I(this.currentAccount);
                        w = sc4.M(y, null, true, true);
                    } else {
                        w = uo5.w(zp6Var.C);
                    }
                    try {
                        z2 = h4g.a(w, e);
                    } catch (Exception e8) {
                        xc4.g(e8, true);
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
                    h4g.c(this.B1, Bitmap.CompressFormat.JPEG, h4g.e(h2));
                    z2 = true;
                } catch (Throwable th3) {
                    xc4.g(th3, true);
                    z2 = false;
                }
            }
            obj = this.G1;
            int i9222 = 45;
            if (obj instanceof qbd) {
                qbdVar = (qbd) obj;
                z4 = z3;
                str = qbdVar.slug;
                file2 = null;
                i3 = 0;
                f = 0.0f;
                i2 = 45;
                z5 = z2;
                i5 = 0;
                i4 = 0;
            } else if (obj instanceof b5g) {
                if ("d".equals(((b5g) obj).a)) {
                    i6 = 0;
                    i7 = 0;
                    str2 = "d";
                    f = 0.0f;
                    i4 = 0;
                } else {
                    qbd qbdVar5 = this.b1;
                    String str3 = qbdVar5 != null ? qbdVar5.slug : "c";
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
                qbdVar = null;
                file2 = null;
            } else {
                f = 0.0f;
                if (obj instanceof c5g) {
                    c5g c5gVar2 = (c5g) obj;
                    String str5 = c5gVar2.a;
                    z4 = z3;
                    file2 = c5gVar2.d;
                    str = str5;
                    i2 = 45;
                    qbdVar = null;
                } else {
                    if (obj instanceof zp6) {
                        zp6 zp6Var2 = (zp6) obj;
                        TLRPC.Photo photo2 = zp6Var2.K;
                        if (photo2 != null) {
                            qbdVar2 = null;
                            qnc y2 = sc4.y(photo2.sizes, this.M1, true, null, false);
                            sc4.I(this.currentAccount);
                            w2 = sc4.M(y2, null, true, true);
                        } else {
                            qbdVar2 = null;
                            w2 = uo5.w(zp6Var2.C);
                        }
                        z4 = z3;
                        file2 = w2;
                        str = "";
                        qbdVar = qbdVar2;
                    } else {
                        z4 = z3;
                        qbdVar = null;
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
            zue zueVar222 = new zue();
            zueVar222.a = h2;
            zueVar222.b = h;
            zueVar222.c = str;
            zueVar222.i = this.K1;
            zueVar222.j = this.J1;
            zueVar222.d = i8;
            zueVar222.e = i4;
            zueVar222.f = i3;
            zueVar222.g = i5;
            zueVar222.h = i2;
            if (this.R1) {
                float f3 = this.s1;
                if (f3 >= f) {
                    zueVar222.k = f3;
                    obj2 = this.G1;
                    if (obj2 instanceof b5g) {
                        b5g b5gVar = (b5g) obj2;
                        String str6 = ("c".equals(str) || "t".equals(str) || "d".equals(str)) ? null : str;
                        float f4 = b5gVar.h;
                        if (f4 < f && !eve.I.o()) {
                            f4 *= -1.0f;
                        }
                        if (b5gVar.k != null && b5gVar.b == i8 && b5gVar.c == i4 && b5gVar.d == i3 && b5gVar.e == i5 && TextUtils.equals(b5gVar.a, str6) && b5gVar.f == i2 && (this.b1 == null || Math.abs(f4 - this.q1) < 0.001f)) {
                            mbd mbdVar = b5gVar.k;
                            zueVar222.l = mbdVar.id;
                            zueVar222.m = mbdVar.access_hash;
                        }
                    }
                    j2 = this.O1;
                    zueVar222.n = j2;
                    if (j2 != j && (c2 = getMessagesController().c2(this.O1)) != null) {
                        zueVar222.t = c2.wallpaper;
                    }
                    zueVar222.o = z;
                    rd7.w1(this.currentAccount).Q4(file2, zueVar222, str == null && this.O1 == j, 0L);
                    if (z5) {
                        z6 = true;
                    } else {
                        if (this.O1 != j) {
                            if (file2 == null || getMessagesController().P2 != zueVar222) {
                                z8 = false;
                                le2.e(this.currentAccount).s(this.O1, null, zueVar222, this.v0, new ud((byte) 10));
                            } else {
                                qbdVar = new qbd();
                                obd obdVar = new obd();
                                qbdVar.settings = obdVar;
                                obdVar.intensity = (int) (zueVar222.k * 100.0f);
                                obdVar.blur = zueVar222.i;
                                obdVar.motion = zueVar222.j;
                                qbdVar.uploadingImage = file2.getAbsolutePath();
                                Bitmap createBitmap2 = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                                Canvas canvas2 = new Canvas(createBitmap2);
                                float max = Math.max(50.0f / this.C0.getMeasuredWidth(), 50.0f / this.C0.getMeasuredHeight());
                                canvas2.scale(max, max);
                                int measuredHeight = this.C0.getMeasuredHeight();
                                int measuredWidth = this.C0.getMeasuredWidth();
                                ixe ixeVar = this.C0;
                                if (measuredHeight > measuredWidth) {
                                    f2 = f;
                                    canvas2.translate(f2, (-(ixeVar.getMeasuredHeight() - this.C0.getMeasuredWidth())) / 2.0f);
                                } else {
                                    f2 = f;
                                    canvas2.translate((-(ixeVar.getMeasuredWidth() - this.C0.getMeasuredHeight())) / 2.0f, f2);
                                }
                                float f5 = this.s1;
                                this.s1 = f2;
                                this.C0.draw(canvas2);
                                this.s1 = f5;
                                Utilities.blurBitmap(createBitmap2, 3);
                                qbdVar.stripedThumb = createBitmap2;
                                ogc ogcVar = new ogc();
                                u6a.B(this.currentAccount);
                                ogcVar.random_id = u6a.D();
                                ogcVar.dialog_id = this.O1;
                                ogcVar.unread = true;
                                ogcVar.out = true;
                                int i12 = getUserConfig().i();
                                ogcVar.id = i12;
                                ogcVar.local_id = i12;
                                jlb O0 = getMessagesController().O0(Long.valueOf(-this.O1));
                                if (lc2.T(O0)) {
                                    qmc qmcVar = new qmc();
                                    ogcVar.from_id = qmcVar;
                                    qmcVar.channel_id = O0.id;
                                    qmc qmcVar2 = new qmc();
                                    ogcVar.peer_id = qmcVar2;
                                    qmcVar2.channel_id = O0.id;
                                } else {
                                    umc umcVar = new umc();
                                    ogcVar.from_id = umcVar;
                                    umcVar.user_id = getUserConfig().e();
                                    umc umcVar2 = new umc();
                                    ogcVar.peer_id = umcVar2;
                                    umcVar2.user_id = this.O1;
                                }
                                ogcVar.flags |= 256;
                                ogcVar.date = getConnectionsManager().getCurrentTime();
                                xbc xbcVar = new xbc();
                                ogcVar.action = xbcVar;
                                xbcVar.wallpaper = qbdVar;
                                xbcVar.for_both = z;
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(new n57(this.currentAccount, ogcVar, false, false));
                                new ArrayList().add(ogcVar);
                                rd7.w1(this.currentAccount).E5(0, this.O1, arrayList);
                                if (this.O1 >= j) {
                                    x8d c22 = getMessagesController().c2(this.O1);
                                    if (c22 != null) {
                                        c22.wallpaper = qbdVar;
                                        jq7.f(this.currentAccount).k(jq7.G0, Long.valueOf(this.O1), c22);
                                    }
                                } else {
                                    nlb P0 = getMessagesController().P0(-this.O1);
                                    if (P0 != null) {
                                        P0.wallpaper = qbdVar;
                                        jq7 f6 = jq7.f(this.currentAccount);
                                        z8 = false;
                                        Object[] objArr = new Object[i];
                                        objArr[0] = P0;
                                        objArr[1] = 0;
                                        Boolean bool = Boolean.FALSE;
                                        objArr[2] = bool;
                                        objArr[3] = bool;
                                        f6.k(jq7.V, objArr);
                                    }
                                }
                                z8 = false;
                            }
                            this.i2 = true;
                            nxe nxeVar = this.N1;
                            if (nxeVar != null) {
                                nxeVar.a(qbdVar);
                            }
                            finishFragment();
                            z7 = z8;
                            if (z7) {
                                nxe nxeVar2 = this.N1;
                                if (nxeVar2 != null) {
                                    nxeVar2.a(qbdVar);
                                }
                                finishFragment();
                                return;
                            }
                            return;
                        }
                        eve.Z = getThemedColor(eve.Wc);
                        eve.I.v("t".equals(zueVar222.c) ? null : zueVar222);
                        z6 = true;
                        eve.t1(true);
                        if (!z4) {
                            uo5.z().N(Utilities.a(e.getAbsolutePath()) + "@100_100");
                        }
                    }
                    z7 = z6;
                    if (z7) {
                    }
                }
            }
            zueVar222.k = this.q1;
            obj2 = this.G1;
            if (obj2 instanceof b5g) {
            }
            j2 = this.O1;
            zueVar222.n = j2;
            if (j2 != j) {
                zueVar222.t = c2.wallpaper;
            }
            zueVar222.o = z;
            rd7.w1(this.currentAccount).Q4(file2, zueVar222, str == null && this.O1 == j, 0L);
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
        if (obj instanceof qbd) {
        }
        zue zueVar2222 = new zue();
        zueVar2222.a = h2;
        zueVar2222.b = h;
        zueVar2222.c = str;
        zueVar2222.i = this.K1;
        zueVar2222.j = this.J1;
        zueVar2222.d = i8;
        zueVar2222.e = i4;
        zueVar2222.f = i3;
        zueVar2222.g = i5;
        zueVar2222.h = i2;
        if (this.R1) {
        }
        zueVar2222.k = this.q1;
        obj2 = this.G1;
        if (obj2 instanceof b5g) {
        }
        j2 = this.O1;
        zueVar2222.n = j2;
        if (j2 != j) {
        }
        zueVar2222.o = z;
        rd7.w1(this.currentAccount).Q4(file2, zueVar2222, str == null && this.O1 == j, 0L);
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
        eve.o();
        jq7.e().n(this, jq7.I4);
        cve cveVar = this.w;
        if (b == 1) {
            if (this.l0) {
                cveVar.c = this.y;
                cveVar.d = this.H;
                cveVar.e = this.I;
                cveVar.f = this.J;
                cveVar.g = this.K;
                cveVar.h = this.L;
                cveVar.i = this.M;
                cveVar.j = this.N;
                cveVar.k = this.O;
                cveVar.l = this.P;
                cveVar.m = this.Q;
                cveVar.n = this.T;
                cveVar.o = this.S;
                cveVar.p = this.R;
            }
            eve.y1(this.j0, false, true, false, false, false);
        } else {
            if (cveVar != null) {
                eve.y1(this.j0, false, this.m0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).W(false, false);
            if (this.m0) {
                dve dveVar = this.j0;
                if (dveVar.b != null && eve.H.get(dveVar.k()) == null) {
                    new File(dveVar.b).delete();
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
            cve cveVar = this.w;
            if (cveVar.c == this.y && cveVar.d == this.H && cveVar.e == this.I && cveVar.f == this.J && cveVar.g == this.K && cveVar.h == this.L && cveVar.i == this.M && cveVar.j == this.N && cveVar.k == this.O && cveVar.l == this.P && cveVar.m == this.Q && Math.abs(cveVar.p - this.R) <= 0.001f && cveVar.n == this.T) {
                String str = cveVar.o;
                qbd qbdVar = this.b1;
                if (str.equals(qbdVar != null ? qbdVar.slug : "")) {
                    if (this.b1 != null) {
                        if (cveVar.q == this.J1) {
                        }
                    }
                }
            }
            if (!z) {
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = md6.M0(2131745473, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(2131745474, null);
            alertDialog$Builder.j(md6.M0(2131745475, null), new nwe(this, (byte) 3));
            alertDialog$Builder.g(md6.M0(2131747112, null), new nwe(this, (byte) 4));
            showDialog(bfVar);
            return false;
        }
        return true;
    }

    public final void a1() {
        int themedColor;
        f52 f52Var = this.e;
        int i = 0;
        if (f52Var != null) {
            f52Var.J(getThemedColor(eve.A8));
            this.e.P(getThemedColor(eve.y8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(eve.X5)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        wwe wweVar = this.H0;
        if (wweVar != null) {
            wweVar.invalidate();
        }
        if (this.u1 != null) {
            hm5 hm5Var = this.parentLayout;
            if (hm5Var == null || hm5Var.getBottomSheet() == null) {
                setNavigationBarColor(getThemedColor(eve.b5));
            } else {
                this.parentLayout.getBottomSheet().E(getThemedColor(eve.b5));
                if (this.b == 2 && this.O1 != 0) {
                    this.parentLayout.getBottomSheet().u0(-16777216);
                }
            }
        }
        if (this.O0 != null) {
            int i2 = 0;
            while (true) {
                g4g[] g4gVarArr = this.O0;
                if (i2 >= g4gVarArr.length) {
                    break;
                }
                g4g g4gVar = g4gVarArr[i2];
                if (g4gVar != null) {
                    g4gVar.invalidate();
                }
                i2++;
            }
        }
        if (this.P0 != null) {
            while (true) {
                g4g[] g4gVarArr2 = this.P0;
                if (i >= g4gVarArr2.length) {
                    break;
                }
                g4g g4gVar2 = g4gVarArr2[i];
                if (g4gVar2 != null) {
                    g4gVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.j2;
        if (textView != null) {
            fwe.X(textView, eve.A6, this.a);
        }
        q qVar = this.a0;
        if (qVar != null) {
            qVar.invalidate();
        }
        jq4 jq4Var = this.u0;
        if (jq4Var != null) {
            jq4Var.updateColors();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.c5));
        hashSet.add(Integer.valueOf(eve.b5));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.Yb));
        hashSet.add(Integer.valueOf(eve.Zd));
        hashSet.add(Integer.valueOf(eve.dc));
        hashSet.add(Integer.valueOf(eve.Yd));
        hashSet.add(Integer.valueOf(eve.Qb));
        hashSet.add(Integer.valueOf(eve.Ld));
        hashSet.add(Integer.valueOf(eve.Ob));
        hashSet.add(Integer.valueOf(eve.Jd));
        hashSet.add(Integer.valueOf(eve.Lb));
        hashSet.add(Integer.valueOf(eve.Fd));
        hashSet.add(Integer.valueOf(eve.dd));
        hashSet.add(Integer.valueOf(eve.xb));
        hashSet.add(Integer.valueOf(eve.wb));
        hashSet.add(Integer.valueOf(eve.vb));
        hashSet.add(Integer.valueOf(eve.ub));
        hashSet.add(Integer.valueOf(eve.Qc));
        hashSet.add(Integer.valueOf(eve.Pc));
        hashSet.add(Integer.valueOf(eve.nb));
        hashSet.add(Integer.valueOf(eve.mb));
        hashSet.add(Integer.valueOf(eve.lb));
        hashSet.add(Integer.valueOf(eve.na));
        hashSet.add(Integer.valueOf(eve.Oc));
        hashSet.add(Integer.valueOf(eve.la));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.Ej));
        hashSet.add(Integer.valueOf(eve.Cj));
        hashSet.add(Integer.valueOf(eve.De));
        hashSet.add(Integer.valueOf(eve.Ee));
        hashSet.add(Integer.valueOf(eve.m8));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.v8));
    }

    public final int b1() {
        return lc2.U(this.currentAccount, -this.O1) ? getMessagesController().r4.y2.f() : getMessagesController().r4.q2.f();
    }

    public final ArrayList c1() {
        p20 p20Var = new p20(this, (byte) 22);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.o0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.m8));
        arrayList.add(new hwe(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.w8));
        arrayList.add(new hwe(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.x8));
        arrayList.add(new hwe(this.x0, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, p20Var, eve.A8));
        arrayList.add(new hwe(this.x0, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, p20Var, eve.y8));
        q qVar = this.a0;
        if (qVar != null) {
            t7 t7Var = qVar.M;
            EditTextBoldCursor[] editTextBoldCursorArr = qVar.I;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new hwe(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.F6));
                arrayList.add(new hwe(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.e6));
                arrayList.add(new hwe(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.f6));
            }
            arrayList.add(new hwe(qVar.J, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.C5));
            if (t7Var != null) {
                p20 p20Var2 = new p20(qVar, (byte) 5);
                arrayList.add(new hwe(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, p20Var2, eve.A6));
                arrayList.add(new hwe(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, p20Var2, eve.y8));
                arrayList.add(new hwe(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, p20Var2, eve.z8));
                arrayList.add(new hwe(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, p20Var2, eve.A8));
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
            sue sueVar = this.W;
            sue sueVar2 = this.Y;
            arrayList.add(new hwe(this.z0, 0, new Class[]{nb2.class}, (Paint) null, new Drawable[]{sueVar, sueVar2}, (gwe) null, eve.ob));
            arrayList.add(new hwe(this.z0, 0, new Class[]{nb2.class}, (Paint) null, new Drawable[]{sueVar, sueVar2}, (gwe) null, eve.pb));
            arrayList.add(new hwe(this.z0, 0, new Class[]{nb2.class}, (Paint) null, new Drawable[]{sueVar, sueVar2}, (gwe) null, eve.qb));
            arrayList.add(new hwe(this.z0, 0, new Class[]{nb2.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Hd));
            arrayList.add(new hwe(this.z0, 0, new Class[]{nb2.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Nb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((hwe) arrayList.get(i6)).n = this.a;
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (r7.pattern == false) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0fb6  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0e21  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0755  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0845  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x08c7  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x090f  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x091f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x08e0  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0927 A[EDGE_INSN: B:247:0x0927->B:248:0x0927 BREAK  A[LOOP:2: B:197:0x0841->B:224:0x091f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x092e  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0a51  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0db3  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0dbd  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0a5e  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0a4e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x083b  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x06e5  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01a7 A[LOOP:0: B:45:0x01a3->B:47:0x01a7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01d2 A[EDGE_INSN: B:48:0x01d2->B:49:0x01d2 BREAK  A[LOOP:0: B:45:0x01a3->B:47:0x01a7], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0e1e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0e5e  */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v31, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v36 */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        boolean z;
        hm5 hm5Var;
        final byte b;
        byte b2;
        int i;
        ixe[] ixeVarArr;
        boolean z2;
        int i2;
        float f;
        int i3;
        byte b3;
        float f2;
        Object obj;
        int i4;
        byte b4;
        byte b5;
        int i5;
        final int i6;
        axe axeVar;
        byte b6;
        byte b7;
        byte b8;
        final int i7;
        FrameLayout.LayoutParams e;
        float f3;
        float f4;
        Rect rect;
        ?? r14;
        final byte b9;
        hm5 hm5Var2;
        int i8;
        this.W.p = getResourceProvider();
        this.X.p = getResourceProvider();
        this.Y.p = getResourceProvider();
        this.Z.p = getResourceProvider();
        byte b10 = 1;
        this.hasOwnBackground = true;
        kxe kxeVar = this.u1;
        byte b11 = 0;
        boolean z3 = (kxeVar == null || this.O1 == 0) ? false : true;
        this.Q1 = z3;
        if (z3) {
            Object obj2 = this.G1;
            if (!(obj2 instanceof c5g)) {
                if (obj2 instanceof qbd) {
                    qbd qbdVar = (qbd) obj2;
                    if (qbdVar.document != null) {
                    }
                }
            }
            z = true;
            this.R1 = z;
            if (z) {
                this.t1 = kxeVar.a() ? 1.0f : 0.0f;
            }
            hm5Var = this.parentLayout;
            if (hm5Var != null && ((ActionBarLayout) hm5Var).y()) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.r0 = new FrameLayout(context);
            b = 3;
            if (this.R1 && yda.Q < 3) {
                pm.i3(new lwe(this, b), 2000L);
            }
            this.actionBar.y().a(0, R.drawable.outline_header_search).N().L(new gxe()).setSearchFieldHint(md6.L0(2131745365));
            this.actionBar.setBackButtonDrawable(new h37());
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitle(md6.L0(2131743523));
            nia niaVar = new nia((byte) 9, context, this);
            this.r0 = niaVar;
            fwe.h(eve.X5, getResourceProvider(), niaVar);
            this.r0.addView(this.actionBar, f2i.c(-2.0f, -1));
            a89 a89Var = new a89(context);
            this.s0 = a89Var;
            a89Var.setVerticalScrollBarEnabled(true);
            this.s0.setItemAnimator(null);
            this.s0.setLayoutAnimation(null);
            this.s0.setLayoutManager(new h66(1, false));
            this.s0.setVerticalScrollbarPosition(!md6.a0 ? 1 : 2);
            a89 a89Var2 = this.s0;
            b2 = this.b;
            a89Var2.setPadding(0, 0, 0, pm.M(b2 == 0 ? 12.0f : 0.0f));
            this.s0.setOnItemClickListener(new n5(b11));
            this.r0.addView(this.s0, f2i.e(-1, -1, 51));
            jq4 jq4Var = new jq4(context, this.resourceProvider);
            this.u0 = jq4Var;
            jq4Var.setImageResource(R.drawable.floating_pencil);
            this.r0.addView(this.u0, jq4.b());
            aaa aaaVar = new aaa(context);
            this.t0 = aaaVar;
            this.s0.setAdapter(aaaVar);
            this.y0 = new m7((byte) 4, context, (Object) this);
            this.A0 = new lxe(this, context);
            this.x0 = createActionBar(context);
            if (pm.S1()) {
                this.x0.setOccupyStatusBar(false);
            }
            this.x0.setBackButtonDrawable(new ye0(false));
            this.x0.setActionBarMenuOnItemClick(new yk8(this, (byte) 28));
            i = 0;
            while (true) {
                ixeVarArr = this.B0;
                if (i < 2) {
                    break;
                }
                ixeVarArr[i] = new ixe(this, (Activity) getContext());
                this.y0.addView(ixeVarArr[i], f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                i++;
            }
            ixe ixeVar = ixeVarArr[0];
            this.C0 = ixeVar;
            ixeVar.setVisibility(0);
            ixeVarArr[1].setVisibility(8);
            if (b2 == 2) {
                this.C0.getImageReceiver().k1 = new nwe(this, b11);
            }
            z2 = this.A0.e;
            dve dveVar = this.j0;
            if (!z2) {
                this.x0.setTitle("Telegram Beta Chat");
                this.x0.setSubtitle(md6.G(505, "Members", new Object[0]));
            } else if (b2 == 2) {
                long j = this.O1;
                a aVar = this.x0;
                if (j != 0) {
                    aVar.setTitle(md6.L0(2131742199));
                } else {
                    aVar.setTitle(md6.L0(2131753695));
                }
                t6 y = this.x0.y();
                Object obj3 = this.G1;
                if ((obj3 instanceof c5g) && ((c5g) obj3).e != null) {
                    y.a(7, R.drawable.msg_header_draw);
                }
                if (this.O1 == 0) {
                    boolean z4 = i21.a;
                    Object obj4 = this.G1;
                    if (((obj4 instanceof b5g) && !"d".equals(((b5g) obj4).a)) || (this.G1 instanceof qbd)) {
                        y.a(5, R.drawable.msg_header_share);
                    }
                }
                if (this.O1 != 0 && this.Q1) {
                    n39 n39Var = new n39(R.raw.sun, pm.M(28.0f), pm.M(28.0f), true, null);
                    this.S1 = n39Var;
                    this.T1 = y.c(6, n39Var);
                    this.S1.h = true;
                    kxe kxeVar2 = this.u1;
                    if (kxeVar2 == null || kxeVar2.a()) {
                        this.S1.I(35);
                        this.S1.L(36);
                    } else {
                        this.S1.L(0);
                        this.S1.I(0);
                    }
                    this.S1.d0 = true;
                    int t0 = eve.t0(eve.D9);
                    this.S1.M(t0, "Sunny");
                    this.S1.M(t0, "Path 6");
                    this.S1.M(t0, "Path");
                    this.S1.M(t0, "Path 5");
                    this.S1.j();
                }
            } else if (b2 == 1) {
                t6 y2 = this.x0.y();
                this.f = y2.d(4, md6.L0(2131745475));
                f52 f52Var = new f52(this, context, y2);
                this.e = f52Var;
                f52Var.setSubMenuOpenSide(1);
                this.e.g(2, md6.L0(2131751939));
                this.e.g(1, md6.L0(2131751938));
                this.e.g(3, md6.L0(2131751937));
                f52 f52Var2 = this.e;
                f52Var2.V = false;
                f52Var2.setForceSmoothKeyboard(true);
                this.x0.addView(this.e, f2i.d(-2, -1.0f, 51, pm.S1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
                final byte b12 = 2;
                this.e.setOnClickListener(new View.OnClickListener(this) { // from class: mwe
                    public final /* synthetic */ oxe b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b13 = b12;
                        oxe oxeVar = this.b;
                        switch (b13) {
                            case 0:
                                oxeVar.X0(false);
                                break;
                            case 1:
                                oxeVar.h1();
                                break;
                            case 2:
                                oxeVar.e.V(null, null);
                                break;
                            case 3:
                                oxeVar.W0(false);
                                break;
                            default:
                                oxeVar.W0(true);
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
                int i9 = eve.u8;
                fwe.X(textView2, i9, getResourceProvider());
                this.h.setTypeface(pm.o());
                this.h.setText(md6.L0(2131751938));
                Drawable mutate = context.getResources().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                fwe.x(this.h, mutate, i9, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                this.h.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
                this.h.setCompoundDrawablePadding(pm.M(4.0f));
                this.h.setPadding(0, 0, pm.M(10.0f), 0);
                this.e.addView(this.h, f2i.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 1.0f));
            } else {
                i1d i1dVar = dveVar.J;
                String l = i1dVar != null ? i1dVar.title : dveVar.l();
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf >= 0) {
                    l = l.substring(0, lastIndexOf);
                }
                this.x0.setTitle(l);
                i1d i1dVar2 = dveVar.J;
                if (i1dVar2 == null || (i2 = i1dVar2.installs_count) <= 0) {
                    this.x0.setSubtitle(md6.w((System.currentTimeMillis() / 1000) - 3600, null));
                } else {
                    this.x0.setSubtitle(md6.G(i2, "ThemeInstallCount", new Object[0]));
                }
            }
            this.z0 = new uwe(this, context);
            vwe vweVar = new vwe(this);
            vweVar.C = false;
            this.z0.setItemAnimator(vweVar);
            this.z0.setVerticalScrollBarEnabled(true);
            this.z0.setOverScrollMode(2);
            uwe uweVar = this.z0;
            if (b2 != 2) {
                uweVar.setPadding(0, pm.M(4.0f), 0, (pm.M(72 + ((this.P1 || this.O1 <= 0) ? 0 : 58)) - 12) + (e1() ? pm.n : 0));
            } else if (b2 == 1) {
                uweVar.setPadding(0, pm.M(4.0f), 0, pm.M(16.0f));
            } else {
                uweVar.setPadding(0, pm.M(4.0f), 0, pm.M(4.0f));
            }
            this.z0.setClipToPadding(false);
            this.z0.setLayoutManager(new h66(1, true));
            this.z0.setVerticalScrollbarPosition(!md6.a0 ? 1 : 2);
            m7 m7Var = this.y0;
            uwe uweVar2 = this.z0;
            if (b2 != 1) {
                m7Var.addView(uweVar2, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 273.0f));
                this.z0.setOnItemClickListener(new nwe(this, b10));
                f = 16.0f;
                i3 = -1;
            } else {
                f = 16.0f;
                i3 = -1;
                m7Var.addView(uweVar2, f2i.e(-1, -1, 51));
            }
            this.z0.setOnScrollListener(new uha(this, (byte) 11));
            this.y0.addView(this.x0, f2i.c(-2.0f, i3));
            u4g u4gVar = new u4g(context);
            this.A1 = u4gVar;
            u4gVar.n = new nwe(this, (byte) 2);
            cve cveVar = this.w;
            if (b2 != 1 || b2 == 2) {
                if (b2 != 2) {
                    wwe wweVar = new wwe(this, context, e1());
                    this.H0 = wweVar;
                    wweVar.setWillNotDraw(false);
                    this.H0.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(12.0f) + (e1() ? pm.n : 0));
                    this.y0.addView(this.H0, f2i.e(-1, 0, 81));
                    jxe jxeVar = new jxe(this, context);
                    this.E1 = jxeVar;
                    bai.b(jxeVar, 0.033f, 1.2f);
                    v1(false);
                    this.E1.setOnClickListener(new View.OnClickListener(this) { // from class: mwe
                        public final /* synthetic */ oxe b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b13 = b;
                            oxe oxeVar = this.b;
                            switch (b13) {
                                case 0:
                                    oxeVar.X0(false);
                                    break;
                                case 1:
                                    oxeVar.h1();
                                    break;
                                case 2:
                                    oxeVar.e.V(null, null);
                                    break;
                                case 3:
                                    oxeVar.W0(false);
                                    break;
                                default:
                                    oxeVar.W0(true);
                                    break;
                            }
                        }
                    });
                    b3 = b2;
                    if (this.O1 <= 0 || this.P1 || this.v0 != null) {
                        f2 = 14.0f;
                        this.H0.addView(this.E1, f2i.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    } else {
                        jxe jxeVar2 = new jxe(this, context);
                        this.F1 = jxeVar2;
                        bai.b(jxeVar2, 0.033f, 1.2f);
                        w8d b22 = getMessagesController().b2(Long.valueOf(this.O1));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
                        if (!getUserConfig().p()) {
                            spannableStringBuilder.append((CharSequence) "l ");
                            spannableStringBuilder.setSpan(new jm2(R.drawable.msg_mini_lock3), 0, 1, 33);
                        }
                        spannableStringBuilder.append((CharSequence) md6.Z(2131754164, hif.r(b22)));
                        this.F1.c(spannableStringBuilder);
                        try {
                            jxe jxeVar3 = this.F1;
                            jxeVar3.c(lw3.l(jxeVar3.a(), this.F1.a.g(), false));
                        } catch (Exception unused) {
                        }
                        jxe jxeVar4 = this.F1;
                        final byte b13 = 4;
                        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: mwe
                            public final /* synthetic */ oxe b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b132 = b13;
                                oxe oxeVar = this.b;
                                switch (b132) {
                                    case 0:
                                        oxeVar.X0(false);
                                        break;
                                    case 1:
                                        oxeVar.h1();
                                        break;
                                    case 2:
                                        oxeVar.e.V(null, null);
                                        break;
                                    case 3:
                                        oxeVar.W0(false);
                                        break;
                                    default:
                                        oxeVar.W0(true);
                                        break;
                                }
                            }
                        };
                        f2 = 14.0f;
                        jxeVar4.setOnClickListener(onClickListener);
                        this.H0.addView(this.E1, f2i.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 58.0f));
                        this.H0.addView(this.F1, f2i.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    }
                    if (this.R1) {
                        xb8 xb8Var = new xb8(this, (Activity) getContext());
                        this.V1 = xb8Var;
                        xb8Var.setPadding(pm.M(f), pm.M(f), pm.M(f), pm.M(f));
                        this.y0.addView(this.V1, f2i.e(jq7.y3, 76, 49));
                        xwe xweVar = new xwe(getContext(), 3);
                        this.W1 = xweVar;
                        xweVar.c(this.s1);
                        this.W1.b();
                        xwe xweVar2 = this.W1;
                        xweVar2.h = new owe(this, b11);
                        this.V1.addView(xweVar2);
                        kxe kxeVar3 = this.u1;
                        if (kxeVar3 != null) {
                            this.W1.setVisibility(kxeVar3.a() ? 0 : 8);
                            this.W1.setAlpha(this.u1.a() ? 1.0f : 0.0f);
                            this.W1.c(this.u1.a() ? this.s1 : 0.0f);
                        }
                    }
                } else {
                    b3 = b2;
                    f2 = 14.0f;
                }
                Rect rect2 = new Rect();
                Drawable e2 = b50.e(context, R.drawable.sheet_shadow_round);
                this.r = e2;
                e2.getPadding(rect2);
                Drawable drawable = this.r;
                int themedColor = getThemedColor(eve.X5);
                this.s = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                s98.n(new TextPaint(1), pm.M(f2));
                obj = this.G1;
                if (b3 != 1 || (obj instanceof b5g)) {
                    if ((obj instanceof b5g) || !"d".equals(((b5g) obj).a)) {
                        i4 = 3;
                        String[] strArr = new String[i4];
                        int[] iArr = new int[i4];
                        this.O0 = new g4g[i4];
                        if (i4 != 0) {
                            this.D0 = new FrameLayout(context);
                            if (b3 == 1 || (this.G1 instanceof b5g)) {
                                strArr[0] = md6.L0(2131753699);
                                strArr[1] = md6.L0(2131753696);
                                strArr[2] = md6.L0(2131753697);
                            } else {
                                strArr[0] = md6.L0(2131753704);
                                strArr[1] = md6.L0(2131753697);
                            }
                            int i10 = 0;
                            i5 = 0;
                            while (i10 < i4) {
                                byte b14 = b10;
                                int ceil = (int) Math.ceil(r9.measureText(strArr[i10]));
                                iArr[i10] = ceil;
                                i5 = Math.max(i5, ceil);
                                i10++;
                                b10 = b14;
                                b3 = b3;
                            }
                            b4 = b10;
                            b5 = b3;
                            ywe yweVar = new ywe(this, context, (byte) 0);
                            this.I0 = yweVar;
                            yweVar.setWillNotDraw(false);
                            this.I0.setVisibility(this.g1 != 0 ? 0 : 4);
                            this.I0.setScaleX(this.g1 != 0 ? 1.0f : 0.1f);
                            this.I0.setScaleY(this.g1 != 0 ? 1.0f : 0.1f);
                            this.I0.setAlpha(this.g1 != 0 ? 1.0f : 0.0f);
                            this.I0.setTag(this.g1 != 0 ? Integer.valueOf(b4) : null);
                            this.D0.addView(this.I0, f2i.e(48, 48, 17));
                            this.I0.setOnClickListener(new zwe(this, b11));
                            ImageView imageView = new ImageView(context);
                            this.K0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.K0.setImageResource(R.drawable.bg_rotate_large);
                            this.I0.addView(this.K0, f2i.e(-2, -2, 17));
                        } else {
                            b4 = 1;
                            b5 = b3;
                            i5 = 0;
                        }
                        i6 = 0;
                        while (true) {
                            axeVar = this.a;
                            if (i6 >= i4) {
                                break;
                            }
                            byte b15 = b5;
                            this.O0[i6] = new g4g(context, ((b15 == b4 || (this.G1 instanceof b5g)) && i6 == 0) ? false : true, this.C0, axeVar);
                            this.O0[i6].setBackgroundColor(this.e1);
                            g4g g4gVar = this.O0[i6];
                            String str = strArr[i6];
                            int i11 = iArr[i6];
                            g4gVar.h = str;
                            g4gVar.n = i11;
                            g4gVar.r = i5;
                            int i12 = 1;
                            if (b15 != 1) {
                                if (this.G1 instanceof b5g) {
                                    i12 = 1;
                                } else {
                                    g4gVar.a(i6 == 0 ? this.K1 : this.J1, false);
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
                                    final g4g g4gVar2 = this.O0[i6];
                                    final byte b16 = 0;
                                    g4gVar2.setOnClickListener(new View.OnClickListener(this) { // from class: pwe
                                        public final /* synthetic */ oxe b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b17 = b16;
                                            g4g g4gVar3 = g4gVar2;
                                            int i13 = i6;
                                            oxe oxeVar = this.b;
                                            switch (b17) {
                                                case 0:
                                                    byte b18 = oxeVar.b;
                                                    FrameLayout[] frameLayoutArr = oxeVar.Q0;
                                                    if (oxeVar.D0.getAlpha() == 1.0f && oxeVar.w1 == null) {
                                                        if ((b18 != 1 && !(oxeVar.G1 instanceof b5g)) || i13 != 2) {
                                                            if (i13 != 1 || (b18 != 1 && !(oxeVar.G1 instanceof b5g))) {
                                                                if (!(oxeVar.G1 instanceof b5g)) {
                                                                    if (b18 != 1) {
                                                                        g4gVar3.a(!g4gVar3.w, true);
                                                                        boolean z5 = g4gVar3.w;
                                                                        if (i13 != 0) {
                                                                            oxeVar.J1 = z5;
                                                                            oxeVar.A1.b(z5);
                                                                            oxeVar.V0();
                                                                            break;
                                                                        } else {
                                                                            oxeVar.K1 = z5;
                                                                            if (z5) {
                                                                                oxeVar.C0.getImageReceiver().Y0 = true;
                                                                            }
                                                                            oxeVar.w1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    oxeVar.t1(i13, frameLayoutArr[i13].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (oxeVar.O0[1].w) {
                                                                    oxeVar.d1 = oxeVar.b1;
                                                                    oxeVar.C0.setImageDrawable(null);
                                                                    oxeVar.b1 = null;
                                                                    oxeVar.J1 = false;
                                                                    oxeVar.x1();
                                                                    oxeVar.V0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b18 == 1) {
                                                                            oxeVar.t1(0, true, true);
                                                                        } else {
                                                                            oxeVar.t1(i13, frameLayoutArr[i13].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    oxeVar.m1(oxeVar.d1 != null ? -1 : 0);
                                                                    if (b18 == 1) {
                                                                        oxeVar.t1(1, true, true);
                                                                    } else {
                                                                        oxeVar.t1(i13, frameLayoutArr[i13].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                oxeVar.O0[1].a(oxeVar.b1 != null, true);
                                                                oxeVar.B1();
                                                                oxeVar.U0.n1();
                                                                oxeVar.z1();
                                                                break;
                                                            }
                                                        } else {
                                                            g4gVar3.a(!g4gVar3.w, true);
                                                            boolean z6 = g4gVar3.w;
                                                            oxeVar.J1 = z6;
                                                            oxeVar.A1.b(z6);
                                                            oxeVar.V0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (oxeVar.E0.getAlpha() == 1.0f && i13 == 0) {
                                                        g4gVar3.a(!g4gVar3.w, true);
                                                        oxeVar.w.i = g4gVar3.w;
                                                        eve.s1(true, true);
                                                        oxeVar.z0.n1();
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
                                    b5 = b15;
                                    b4 = 1;
                                }
                            }
                            if (i6 == i12) {
                                g4gVar.a((this.b1 == null && (cveVar == null || TextUtils.isEmpty(cveVar.o))) ? false : true, false);
                            } else if (i6 == 2) {
                                g4gVar.a(this.J1, false);
                            }
                            int M2 = pm.M(56.0f) + i5;
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(M2, -2);
                            layoutParams2.gravity = 17;
                            if (i4 != 3) {
                            }
                            this.D0.addView(this.O0[i6], layoutParams2);
                            final g4g g4gVar22 = this.O0[i6];
                            final byte b162 = 0;
                            g4gVar22.setOnClickListener(new View.OnClickListener(this) { // from class: pwe
                                public final /* synthetic */ oxe b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b17 = b162;
                                    g4g g4gVar3 = g4gVar22;
                                    int i13 = i6;
                                    oxe oxeVar = this.b;
                                    switch (b17) {
                                        case 0:
                                            byte b18 = oxeVar.b;
                                            FrameLayout[] frameLayoutArr = oxeVar.Q0;
                                            if (oxeVar.D0.getAlpha() == 1.0f && oxeVar.w1 == null) {
                                                if ((b18 != 1 && !(oxeVar.G1 instanceof b5g)) || i13 != 2) {
                                                    if (i13 != 1 || (b18 != 1 && !(oxeVar.G1 instanceof b5g))) {
                                                        if (!(oxeVar.G1 instanceof b5g)) {
                                                            if (b18 != 1) {
                                                                g4gVar3.a(!g4gVar3.w, true);
                                                                boolean z5 = g4gVar3.w;
                                                                if (i13 != 0) {
                                                                    oxeVar.J1 = z5;
                                                                    oxeVar.A1.b(z5);
                                                                    oxeVar.V0();
                                                                    break;
                                                                } else {
                                                                    oxeVar.K1 = z5;
                                                                    if (z5) {
                                                                        oxeVar.C0.getImageReceiver().Y0 = true;
                                                                    }
                                                                    oxeVar.w1();
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            oxeVar.t1(i13, frameLayoutArr[i13].getVisibility() != 0, true);
                                                            break;
                                                        }
                                                    } else {
                                                        if (oxeVar.O0[1].w) {
                                                            oxeVar.d1 = oxeVar.b1;
                                                            oxeVar.C0.setImageDrawable(null);
                                                            oxeVar.b1 = null;
                                                            oxeVar.J1 = false;
                                                            oxeVar.x1();
                                                            oxeVar.V0();
                                                            if (frameLayoutArr[1].getVisibility() == 0) {
                                                                if (b18 == 1) {
                                                                    oxeVar.t1(0, true, true);
                                                                } else {
                                                                    oxeVar.t1(i13, frameLayoutArr[i13].getVisibility() != 0, true);
                                                                }
                                                            }
                                                        } else {
                                                            oxeVar.m1(oxeVar.d1 != null ? -1 : 0);
                                                            if (b18 == 1) {
                                                                oxeVar.t1(1, true, true);
                                                            } else {
                                                                oxeVar.t1(i13, frameLayoutArr[i13].getVisibility() != 0, true);
                                                            }
                                                        }
                                                        oxeVar.O0[1].a(oxeVar.b1 != null, true);
                                                        oxeVar.B1();
                                                        oxeVar.U0.n1();
                                                        oxeVar.z1();
                                                        break;
                                                    }
                                                } else {
                                                    g4gVar3.a(!g4gVar3.w, true);
                                                    boolean z6 = g4gVar3.w;
                                                    oxeVar.J1 = z6;
                                                    oxeVar.A1.b(z6);
                                                    oxeVar.V0();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (oxeVar.E0.getAlpha() == 1.0f && i13 == 0) {
                                                g4gVar3.a(!g4gVar3.w, true);
                                                oxeVar.w.i = g4gVar3.w;
                                                eve.s1(true, true);
                                                oxeVar.z0.n1();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            if (i6 != 2) {
                            }
                            i6++;
                            b5 = b15;
                            b4 = 1;
                        }
                        b6 = b4;
                        b7 = b5;
                        if (b7 == b6) {
                            int[] iArr2 = new int[2];
                            this.P0 = new g4g[2];
                            this.E0 = new FrameLayout(context);
                            String[] strArr2 = {md6.L0(2131753706), md6.L0(2131753699)};
                            int i13 = 0;
                            int i14 = 0;
                            for (int i15 = 2; i13 < i15; i15 = 2) {
                                int ceil2 = (int) Math.ceil(r9.measureText(strArr2[i13]));
                                iArr2[i13] = ceil2;
                                i14 = Math.max(i14, ceil2);
                                i13++;
                            }
                            if (cveVar != null) {
                                ywe yweVar2 = new ywe(this, context, (byte) 1);
                                this.J0 = yweVar2;
                                yweVar2.setWillNotDraw(false);
                                this.J0.setVisibility(cveVar.f != 0 ? 0 : 4);
                                this.J0.setScaleX(cveVar.f != 0 ? 1.0f : 0.1f);
                                this.J0.setScaleY(cveVar.f != 0 ? 1.0f : 0.1f);
                                this.J0.setAlpha(cveVar.f != 0 ? 1.0f : 0.0f);
                                this.E0.addView(this.J0, f2i.e(48, 48, 17));
                                this.J0.setOnClickListener(new zwe(this, (byte) 1));
                                ImageView imageView2 = new ImageView(context);
                                this.L0 = imageView2;
                                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                                this.L0.setImageResource(R.drawable.bg_rotate_large);
                                this.J0.addView(this.L0, f2i.e(-2, -2, 17));
                                final int i16 = 0;
                                while (i16 < 2) {
                                    this.P0[i16] = new g4g(context, i16 == 0, this.C0, axeVar);
                                    g4g g4gVar3 = this.P0[i16];
                                    String str2 = strArr2[i16];
                                    int i17 = iArr2[i16];
                                    g4gVar3.h = str2;
                                    g4gVar3.n = i17;
                                    g4gVar3.r = i14;
                                    if (i16 == 0) {
                                        g4gVar3.a(cveVar.i, false);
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
                                    final g4g g4gVar4 = this.P0[i16];
                                    final byte b17 = 1;
                                    g4gVar4.setOnClickListener(new View.OnClickListener(this) { // from class: pwe
                                        public final /* synthetic */ oxe b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b172 = b17;
                                            g4g g4gVar32 = g4gVar4;
                                            int i132 = i16;
                                            oxe oxeVar = this.b;
                                            switch (b172) {
                                                case 0:
                                                    byte b18 = oxeVar.b;
                                                    FrameLayout[] frameLayoutArr = oxeVar.Q0;
                                                    if (oxeVar.D0.getAlpha() == 1.0f && oxeVar.w1 == null) {
                                                        if ((b18 != 1 && !(oxeVar.G1 instanceof b5g)) || i132 != 2) {
                                                            if (i132 != 1 || (b18 != 1 && !(oxeVar.G1 instanceof b5g))) {
                                                                if (!(oxeVar.G1 instanceof b5g)) {
                                                                    if (b18 != 1) {
                                                                        g4gVar32.a(!g4gVar32.w, true);
                                                                        boolean z5 = g4gVar32.w;
                                                                        if (i132 != 0) {
                                                                            oxeVar.J1 = z5;
                                                                            oxeVar.A1.b(z5);
                                                                            oxeVar.V0();
                                                                            break;
                                                                        } else {
                                                                            oxeVar.K1 = z5;
                                                                            if (z5) {
                                                                                oxeVar.C0.getImageReceiver().Y0 = true;
                                                                            }
                                                                            oxeVar.w1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    oxeVar.t1(i132, frameLayoutArr[i132].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (oxeVar.O0[1].w) {
                                                                    oxeVar.d1 = oxeVar.b1;
                                                                    oxeVar.C0.setImageDrawable(null);
                                                                    oxeVar.b1 = null;
                                                                    oxeVar.J1 = false;
                                                                    oxeVar.x1();
                                                                    oxeVar.V0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b18 == 1) {
                                                                            oxeVar.t1(0, true, true);
                                                                        } else {
                                                                            oxeVar.t1(i132, frameLayoutArr[i132].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    oxeVar.m1(oxeVar.d1 != null ? -1 : 0);
                                                                    if (b18 == 1) {
                                                                        oxeVar.t1(1, true, true);
                                                                    } else {
                                                                        oxeVar.t1(i132, frameLayoutArr[i132].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                oxeVar.O0[1].a(oxeVar.b1 != null, true);
                                                                oxeVar.B1();
                                                                oxeVar.U0.n1();
                                                                oxeVar.z1();
                                                                break;
                                                            }
                                                        } else {
                                                            g4gVar32.a(!g4gVar32.w, true);
                                                            boolean z6 = g4gVar32.w;
                                                            oxeVar.J1 = z6;
                                                            oxeVar.A1.b(z6);
                                                            oxeVar.V0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (oxeVar.E0.getAlpha() == 1.0f && i132 == 0) {
                                                        g4gVar32.a(!g4gVar32.w, true);
                                                        oxeVar.w.i = g4gVar32.w;
                                                        eve.s1(true, true);
                                                        oxeVar.z0.n1();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    i16++;
                                }
                            }
                            b8 = 1;
                        } else {
                            b8 = b6;
                        }
                        if (b7 != b8 || (this.G1 instanceof b5g)) {
                            this.K1 = false;
                            i7 = 0;
                            while (i7 < 2) {
                                bxe bxeVar = new bxe(this, context, i7, rect2);
                                ViewGroup[] viewGroupArr = this.Q0;
                                viewGroupArr[i7] = bxeVar;
                                if (i7 == 1 || b7 == 2) {
                                    bxeVar.setVisibility(4);
                                }
                                viewGroupArr[i7].setWillNotDraw(false);
                                int i18 = jq7.v4;
                                int i19 = jq7.m5;
                                if (b7 == 2) {
                                    if (i7 == 0) {
                                        i19 = 321;
                                    }
                                    e = f2i.e(-1, i19, 83);
                                } else {
                                    if (i7 == 0) {
                                        i19 = 273;
                                    }
                                    e = f2i.e(-1, i19, 83);
                                }
                                if (i7 == 0) {
                                    if (b7 == 2) {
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
                                if (i7 == 1 || b7 == 2) {
                                    sz9 sz9Var = new sz9(this, context, (byte) 2);
                                    ViewGroup[] viewGroupArr2 = this.T0;
                                    viewGroupArr2[i7] = sz9Var;
                                    sz9Var.setWillNotDraw(false);
                                    viewGroupArr2[i7].setPadding(0, pm.M(3.0f), 0, 0);
                                    viewGroupArr2[i7].setClickable(true);
                                    f4 = 21.0f;
                                    viewGroupArr[i7].addView(viewGroupArr2[i7], f2i.e(-1, 51, 80));
                                    TextView textView3 = new TextView(context);
                                    TextView[] textViewArr = this.R0;
                                    textViewArr[i7] = textView3;
                                    textView3.setTextSize(1, 15.0f);
                                    textViewArr[i7].setTypeface(pm.o());
                                    TextView textView4 = textViewArr[i7];
                                    int i20 = eve.mf;
                                    fwe.X(textView4, i20, getResourceProvider());
                                    textViewArr[i7].setText(md6.L0(2131752532));
                                    textViewArr[i7].setGravity(17);
                                    textViewArr[i7].setPadding(pm.M(21.0f), 0, pm.M(21.0f), 0);
                                    TextView textView5 = textViewArr[i7];
                                    int i21 = eve.c6;
                                    rect = rect2;
                                    fwe.R(textView5, eve.c0(getThemedColor(i21), 0), null, fwe.M(i21), getResourceProvider());
                                    viewGroupArr2[i7].addView(textViewArr[i7], f2i.e(-2, -1, 51));
                                    final byte b18 = 0;
                                    textViewArr[i7].setOnClickListener(new View.OnClickListener(this) { // from class: twe
                                        public final /* synthetic */ oxe b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b19 = b18;
                                            int i22 = i7;
                                            oxe oxeVar = this.b;
                                            switch (b19) {
                                                case 0:
                                                    if (oxeVar.w1 == null) {
                                                        if (i22 == 0) {
                                                            oxeVar.m1 = oxeVar.n1;
                                                            oxeVar.n1(oxeVar.l1, 3, true);
                                                            oxeVar.n1(oxeVar.k1, 2, true);
                                                            oxeVar.n1(oxeVar.j1, 1, true);
                                                            oxeVar.n1(oxeVar.f1, 0, true);
                                                        } else {
                                                            qbd qbdVar2 = oxeVar.c1;
                                                            oxeVar.b1 = qbdVar2;
                                                            ixe ixeVar2 = oxeVar.C0;
                                                            if (qbdVar2 == null) {
                                                                ixeVar2.setImageDrawable(null);
                                                            } else {
                                                                vo5 b20 = vo5.b(qbdVar2.document);
                                                                String str3 = oxeVar.L1;
                                                                qbd qbdVar3 = oxeVar.b1;
                                                                ixeVar2.i(1, qbdVar3.document.size, b20, null, qbdVar3, str3, null, "jpg");
                                                            }
                                                            oxeVar.O0[1].a(oxeVar.b1 != null, false);
                                                            float f5 = oxeVar.r1;
                                                            oxeVar.q1 = f5;
                                                            oxeVar.Y0.setProgress(f5);
                                                            oxeVar.C0.getImageReceiver().setAlpha(oxeVar.q1);
                                                            oxeVar.x1();
                                                            oxeVar.B1();
                                                        }
                                                        if (oxeVar.b != 2) {
                                                            if (oxeVar.b1 == null) {
                                                                if (oxeVar.J1) {
                                                                    oxeVar.J1 = false;
                                                                    oxeVar.O0[0].a(false, true);
                                                                    oxeVar.V0();
                                                                }
                                                                oxeVar.z1();
                                                            }
                                                            oxeVar.t1(0, true, true);
                                                            break;
                                                        } else {
                                                            oxeVar.t1(i22, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (oxeVar.w1 == null) {
                                                        if (oxeVar.b != 2) {
                                                            oxeVar.t1(0, true, true);
                                                            break;
                                                        } else {
                                                            oxeVar.t1(i22, false, true);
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
                                    fwe.X(textViewArr2[i7], i20, getResourceProvider());
                                    textViewArr2[i7].setText(md6.L0(2131754169));
                                    textViewArr2[i7].setGravity(17);
                                    textViewArr2[i7].setPadding(pm.M(21.0f), 0, pm.M(21.0f), 0);
                                    fwe.R(textViewArr2[i7], eve.c0(getThemedColor(i21), 0), null, fwe.M(i21), getResourceProvider());
                                    viewGroupArr2[i7].addView(textViewArr2[i7], f2i.e(-2, -1, 53));
                                    TextView textView7 = textViewArr2[i7];
                                    r14 = 1;
                                    final char c = 1 == true ? 1 : 0;
                                    textView7.setOnClickListener(new View.OnClickListener(this) { // from class: twe
                                        public final /* synthetic */ oxe b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b19 = c;
                                            int i22 = i7;
                                            oxe oxeVar = this.b;
                                            switch (b19) {
                                                case 0:
                                                    if (oxeVar.w1 == null) {
                                                        if (i22 == 0) {
                                                            oxeVar.m1 = oxeVar.n1;
                                                            oxeVar.n1(oxeVar.l1, 3, true);
                                                            oxeVar.n1(oxeVar.k1, 2, true);
                                                            oxeVar.n1(oxeVar.j1, 1, true);
                                                            oxeVar.n1(oxeVar.f1, 0, true);
                                                        } else {
                                                            qbd qbdVar2 = oxeVar.c1;
                                                            oxeVar.b1 = qbdVar2;
                                                            ixe ixeVar2 = oxeVar.C0;
                                                            if (qbdVar2 == null) {
                                                                ixeVar2.setImageDrawable(null);
                                                            } else {
                                                                vo5 b20 = vo5.b(qbdVar2.document);
                                                                String str3 = oxeVar.L1;
                                                                qbd qbdVar3 = oxeVar.b1;
                                                                ixeVar2.i(1, qbdVar3.document.size, b20, null, qbdVar3, str3, null, "jpg");
                                                            }
                                                            oxeVar.O0[1].a(oxeVar.b1 != null, false);
                                                            float f5 = oxeVar.r1;
                                                            oxeVar.q1 = f5;
                                                            oxeVar.Y0.setProgress(f5);
                                                            oxeVar.C0.getImageReceiver().setAlpha(oxeVar.q1);
                                                            oxeVar.x1();
                                                            oxeVar.B1();
                                                        }
                                                        if (oxeVar.b != 2) {
                                                            if (oxeVar.b1 == null) {
                                                                if (oxeVar.J1) {
                                                                    oxeVar.J1 = false;
                                                                    oxeVar.O0[0].a(false, true);
                                                                    oxeVar.V0();
                                                                }
                                                                oxeVar.z1();
                                                            }
                                                            oxeVar.t1(0, true, true);
                                                            break;
                                                        } else {
                                                            oxeVar.t1(i22, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (oxeVar.w1 == null) {
                                                        if (oxeVar.b != 2) {
                                                            oxeVar.t1(0, true, true);
                                                            break;
                                                        } else {
                                                            oxeVar.t1(i22, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                } else {
                                    rect = rect2;
                                    r14 = 1;
                                    f4 = 21.0f;
                                }
                                if (i7 == r14) {
                                    TextView textView8 = new TextView(context);
                                    this.j2 = textView8;
                                    textView8.setLines(r14);
                                    this.j2.setSingleLine(r14);
                                    this.j2.setText(md6.L0(2131753703));
                                    fwe.X(this.j2, eve.A6, getResourceProvider());
                                    this.j2.setTextSize(r14, 20.0f);
                                    this.j2.setTypeface(pm.o());
                                    this.j2.setPadding(pm.M(f4), pm.M(6.0f), pm.M(f4), pm.M(8.0f));
                                    this.j2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                                    this.j2.setGravity(16);
                                    viewGroupArr[i7].addView(this.j2, f2i.d(-1, 48.0f, 51, 0.0f, 21.0f, 0.0f, 0.0f));
                                    tve tveVar = new tve(context);
                                    this.U0 = tveVar;
                                    h66 h66Var = new h66(0, false);
                                    this.W0 = h66Var;
                                    tveVar.setLayoutManager(h66Var);
                                    tve tveVar2 = this.U0;
                                    mxe mxeVar = new mxe(this, context);
                                    this.V0 = mxeVar;
                                    tveVar2.setAdapter(mxeVar);
                                    this.U0.i(new ah3((byte) 16));
                                    viewGroupArr[i7].addView(this.U0, f2i.d(-1, 100.0f, 51, 0.0f, 76.0f, 0.0f, 0.0f));
                                    this.U0.setOnItemClickListener(new k09(this, (byte) 24));
                                    bh5 bh5Var = new bh5(context);
                                    this.X0 = bh5Var;
                                    bh5Var.setText(md6.L0(2131753698));
                                    viewGroupArr[i7].addView(this.X0, f2i.d(-1, -2.0f, 51, 0.0f, 175.0f, 0.0f, 0.0f));
                                    d01 d01Var = new d01(context, (axe) getResourceProvider());
                                    this.Y0 = d01Var;
                                    d01Var.setProgress(this.q1);
                                    this.Y0.setReportChanges(true);
                                    this.Y0.setDelegate(new pcb(this, (byte) 2));
                                    viewGroupArr[i7].addView(this.Y0, f2i.d(-1, 38.0f, 51, 5.0f, 211.0f, 5.0f, 0.0f));
                                } else {
                                    q qVar = new q(context, this.l0, new dk8(this, (byte) 26));
                                    this.a0 = qVar;
                                    qVar.setResourcesProvider(getResourceProvider());
                                    if (b7 == 1) {
                                        viewGroupArr[i7].addView(this.a0, f2i.e(-1, -1, 1));
                                        boolean o = dveVar.o();
                                        q qVar2 = this.a0;
                                        if (o) {
                                            qVar2.setMinBrightness(0.2f);
                                        } else {
                                            qVar2.setMinBrightness(0.05f);
                                            this.a0.setMaxBrightness(0.8f);
                                        }
                                        if (cveVar != null) {
                                            int i22 = cveVar.d != 0 ? 2 : 1;
                                            q qVar3 = this.a0;
                                            d1(1);
                                            qVar3.f(1, 2, i22, false);
                                            this.a0.e(cveVar.c, 0);
                                            int i23 = cveVar.d;
                                            if (i23 != 0) {
                                                this.a0.e(i23, 1);
                                            }
                                        }
                                    } else {
                                        viewGroupArr[i7].addView(this.a0, f2i.d(-1, -1.0f, 1, 0.0f, 0.0f, 0.0f, 48.0f));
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
                        if (b7 != 1 && !(this.G1 instanceof b5g)) {
                            this.C0.getImageReceiver().E0 = true;
                        }
                    }
                    i4 = 0;
                    String[] strArr3 = new String[i4];
                    int[] iArr3 = new int[i4];
                    this.O0 = new g4g[i4];
                    if (i4 != 0) {
                    }
                    i6 = 0;
                    while (true) {
                        axeVar = this.a;
                        if (i6 >= i4) {
                        }
                        i6++;
                        b5 = b15;
                        b4 = 1;
                    }
                    b6 = b4;
                    b7 = b5;
                    if (b7 == b6) {
                    }
                    if (b7 != b8) {
                    }
                    this.K1 = false;
                    i7 = 0;
                    while (i7 < 2) {
                    }
                    x1();
                    if (!this.C0.getImageReceiver().A()) {
                    }
                    if (b7 != 1) {
                        this.C0.getImageReceiver().E0 = true;
                    }
                } else {
                    if (!(obj instanceof c5g) || !"t".equals(((c5g) obj).a)) {
                        i4 = 2;
                        String[] strArr32 = new String[i4];
                        int[] iArr32 = new int[i4];
                        this.O0 = new g4g[i4];
                        if (i4 != 0) {
                        }
                        i6 = 0;
                        while (true) {
                            axeVar = this.a;
                            if (i6 >= i4) {
                            }
                            i6++;
                            b5 = b15;
                            b4 = 1;
                        }
                        b6 = b4;
                        b7 = b5;
                        if (b7 == b6) {
                        }
                        if (b7 != b8) {
                        }
                        this.K1 = false;
                        i7 = 0;
                        while (i7 < 2) {
                        }
                        x1();
                        if (!this.C0.getImageReceiver().A()) {
                        }
                        if (b7 != 1) {
                        }
                    }
                    i4 = 0;
                    String[] strArr322 = new String[i4];
                    int[] iArr322 = new int[i4];
                    this.O0 = new g4g[i4];
                    if (i4 != 0) {
                    }
                    i6 = 0;
                    while (true) {
                        axeVar = this.a;
                        if (i6 >= i4) {
                        }
                        i6++;
                        b5 = b15;
                        b4 = 1;
                    }
                    b6 = b4;
                    b7 = b5;
                    if (b7 == b6) {
                    }
                    if (b7 != b8) {
                    }
                    this.K1 = false;
                    i7 = 0;
                    while (i7 < 2) {
                    }
                    x1();
                    if (!this.C0.getImageReceiver().A()) {
                    }
                    if (b7 != 1) {
                    }
                }
            } else {
                b7 = b2;
            }
            this.z0.setAdapter(this.A0);
            sz9 sz9Var2 = new sz9(this, context, (byte) 3);
            this.p0 = sz9Var2;
            sz9Var2.setWillNotDraw(false);
            sz9 sz9Var3 = this.p0;
            this.fragmentView = sz9Var3;
            ViewTreeObserver viewTreeObserver = sz9Var3.getViewTreeObserver();
            p75 p75Var = new p75(this, (byte) 3);
            this.V = p75Var;
            viewTreeObserver.addOnGlobalLayoutListener(p75Var);
            drf drfVar = new drf(context);
            this.o0 = drfVar;
            drfVar.b(new sw(this, (byte) 7));
            this.o0.setAdapter(new uw(this, (byte) 5));
            pm.B3(this.o0, getThemedColor(eve.m8));
            this.p0.addView(this.o0, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b7 != 0 ? 48.0f : 0.0f));
            UndoView undoView = new UndoView(this, context);
            this.q0 = undoView;
            undoView.setAdditionalTranslationY(pm.M(51.0f));
            this.p0.addView(this.q0, f2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            if (b7 != 0) {
                View view = new View(context);
                fwe.h(eve.P5, getResourceProvider(), view);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, 1, 83);
                layoutParams4.bottomMargin = pm.M(48.0f);
                this.p0.addView(view, layoutParams4);
                FrameLayout frameLayout = new FrameLayout(context);
                this.g0 = frameLayout;
                boolean z5 = this.d;
                if (z5) {
                    int i24 = eve.X5;
                    frameLayout.setBackgroundColor(z5 ? eve.D0(i24) : getThemedColor(i24));
                } else {
                    fwe.h(eve.X5, getResourceProvider(), frameLayout);
                }
                this.p0.addView(this.g0, f2i.e(-1, 48, 83));
                c91 c91Var = new c91(this, context);
                this.f0 = c91Var;
                this.g0.addView(c91Var, f2i.e(22, 8, 17));
                TextView textView9 = new TextView(context);
                this.i0 = textView9;
                textView9.setTextSize(1, 14.0f);
                TextView textView10 = this.i0;
                if (z5) {
                    i8 = eve.mf;
                    textView10.setTextColor(z5 ? eve.D0(i8) : getThemedColor(i8));
                } else {
                    i8 = eve.mf;
                    fwe.X(textView10, i8, getResourceProvider());
                }
                this.i0.setGravity(17);
                this.i0.setBackgroundDrawable(eve.c0(251658240, 0));
                this.i0.setPadding(pm.M(29.0f), 0, pm.M(29.0f), 0);
                this.i0.setText(md6.L0(2131752532));
                this.i0.setTypeface(pm.o());
                this.g0.addView(this.i0, f2i.e(-2, -1, 51));
                final byte b19 = 0;
                this.i0.setOnClickListener(new View.OnClickListener(this) { // from class: mwe
                    public final /* synthetic */ oxe b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b132 = b19;
                        oxe oxeVar = this.b;
                        switch (b132) {
                            case 0:
                                oxeVar.X0(false);
                                break;
                            case 1:
                                oxeVar.h1();
                                break;
                            case 2:
                                oxeVar.e.V(null, null);
                                break;
                            case 3:
                                oxeVar.W0(false);
                                break;
                            default:
                                oxeVar.W0(true);
                                break;
                        }
                    }
                });
                TextView textView11 = new TextView(context);
                this.h0 = textView11;
                textView11.setTextSize(1, 14.0f);
                TextView textView12 = this.h0;
                if (z5) {
                    textView12.setTextColor(z5 ? eve.D0(i8) : getThemedColor(i8));
                } else {
                    fwe.X(textView12, i8, getResourceProvider());
                }
                this.h0.setGravity(17);
                this.h0.setBackgroundDrawable(eve.c0(251658240, 0));
                this.h0.setPadding(pm.M(29.0f), 0, pm.M(29.0f), 0);
                this.h0.setText(md6.L0(2131754169));
                this.h0.setTypeface(pm.o());
                this.g0.addView(this.h0, f2i.e(-2, -1, 53));
                b9 = 1;
                this.h0.setOnClickListener(new View.OnClickListener(this) { // from class: mwe
                    public final /* synthetic */ oxe b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b132 = b9;
                        oxe oxeVar = this.b;
                        switch (b132) {
                            case 0:
                                oxeVar.X0(false);
                                break;
                            case 1:
                                oxeVar.h1();
                                break;
                            case 2:
                                oxeVar.e.V(null, null);
                                break;
                            case 3:
                                oxeVar.W0(false);
                                break;
                            default:
                                oxeVar.W0(true);
                                break;
                        }
                    }
                });
            } else {
                b9 = 1;
            }
            if (b7 == b9 && !eve.c1() && cveVar != null && cveVar.j != 4294967296L) {
                k1();
            }
            this.n0 = c1();
            o1(true);
            A1(false);
            this.c = new Scroller(getContext());
            hm5Var2 = this.parentLayout;
            if (hm5Var2 != null && hm5Var2.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().E(getThemedColor(eve.b5));
                if (b7 == 2 && this.O1 != 0) {
                    this.parentLayout.getBottomSheet().u0(-16777216);
                }
            }
            return this.fragmentView;
        }
        z = false;
        this.R1 = z;
        if (z) {
        }
        hm5Var = this.parentLayout;
        if (hm5Var != null) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.r0 = new FrameLayout(context);
        b = 3;
        if (this.R1) {
            pm.i3(new lwe(this, b), 2000L);
        }
        this.actionBar.y().a(0, R.drawable.outline_header_search).N().L(new gxe()).setSearchFieldHint(md6.L0(2131745365));
        this.actionBar.setBackButtonDrawable(new h37());
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle(md6.L0(2131743523));
        nia niaVar2 = new nia((byte) 9, context, this);
        this.r0 = niaVar2;
        fwe.h(eve.X5, getResourceProvider(), niaVar2);
        this.r0.addView(this.actionBar, f2i.c(-2.0f, -1));
        a89 a89Var3 = new a89(context);
        this.s0 = a89Var3;
        a89Var3.setVerticalScrollBarEnabled(true);
        this.s0.setItemAnimator(null);
        this.s0.setLayoutAnimation(null);
        this.s0.setLayoutManager(new h66(1, false));
        this.s0.setVerticalScrollbarPosition(!md6.a0 ? 1 : 2);
        a89 a89Var22 = this.s0;
        b2 = this.b;
        a89Var22.setPadding(0, 0, 0, pm.M(b2 == 0 ? 12.0f : 0.0f));
        this.s0.setOnItemClickListener(new n5(b11));
        this.r0.addView(this.s0, f2i.e(-1, -1, 51));
        jq4 jq4Var2 = new jq4(context, this.resourceProvider);
        this.u0 = jq4Var2;
        jq4Var2.setImageResource(R.drawable.floating_pencil);
        this.r0.addView(this.u0, jq4.b());
        aaa aaaVar2 = new aaa(context);
        this.t0 = aaaVar2;
        this.s0.setAdapter(aaaVar2);
        this.y0 = new m7((byte) 4, context, (Object) this);
        this.A0 = new lxe(this, context);
        this.x0 = createActionBar(context);
        if (pm.S1()) {
        }
        this.x0.setBackButtonDrawable(new ye0(false));
        this.x0.setActionBarMenuOnItemClick(new yk8(this, (byte) 28));
        i = 0;
        while (true) {
            ixeVarArr = this.B0;
            if (i < 2) {
            }
            ixeVarArr[i] = new ixe(this, (Activity) getContext());
            this.y0.addView(ixeVarArr[i], f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
            i++;
        }
        ixe ixeVar2 = ixeVarArr[0];
        this.C0 = ixeVar2;
        ixeVar2.setVisibility(0);
        ixeVarArr[1].setVisibility(8);
        if (b2 == 2) {
        }
        z2 = this.A0.e;
        dve dveVar2 = this.j0;
        if (!z2) {
        }
        this.z0 = new uwe(this, context);
        vwe vweVar2 = new vwe(this);
        vweVar2.C = false;
        this.z0.setItemAnimator(vweVar2);
        this.z0.setVerticalScrollBarEnabled(true);
        this.z0.setOverScrollMode(2);
        uwe uweVar3 = this.z0;
        if (b2 != 2) {
        }
        this.z0.setClipToPadding(false);
        this.z0.setLayoutManager(new h66(1, true));
        this.z0.setVerticalScrollbarPosition(!md6.a0 ? 1 : 2);
        m7 m7Var2 = this.y0;
        uwe uweVar22 = this.z0;
        if (b2 != 1) {
        }
        this.z0.setOnScrollListener(new uha(this, (byte) 11));
        this.y0.addView(this.x0, f2i.c(-2.0f, i3));
        u4g u4gVar2 = new u4g(context);
        this.A1 = u4gVar2;
        u4gVar2.n = new nwe(this, (byte) 2);
        cve cveVar2 = this.w;
        if (b2 != 1) {
        }
        if (b2 != 2) {
        }
        Rect rect22 = new Rect();
        Drawable e22 = b50.e(context, R.drawable.sheet_shadow_round);
        this.r = e22;
        e22.getPadding(rect22);
        Drawable drawable3 = this.r;
        int themedColor2 = getThemedColor(eve.X5);
        this.s = themedColor2;
        drawable3.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
        s98.n(new TextPaint(1), pm.M(f2));
        obj = this.G1;
        if (b3 != 1) {
        }
        if (obj instanceof b5g) {
        }
        i4 = 3;
        String[] strArr3222 = new String[i4];
        int[] iArr3222 = new int[i4];
        this.O0 = new g4g[i4];
        if (i4 != 0) {
        }
        i6 = 0;
        while (true) {
            axeVar = this.a;
            if (i6 >= i4) {
            }
            i6++;
            b5 = b15;
            b4 = 1;
        }
        b6 = b4;
        b7 = b5;
        if (b7 == b6) {
        }
        if (b7 != b8) {
        }
        this.K1 = false;
        i7 = 0;
        while (i7 < 2) {
        }
        x1();
        if (!this.C0.getImageReceiver().A()) {
        }
        if (b7 != 1) {
        }
        this.z0.setAdapter(this.A0);
        sz9 sz9Var22 = new sz9(this, context, (byte) 3);
        this.p0 = sz9Var22;
        sz9Var22.setWillNotDraw(false);
        sz9 sz9Var32 = this.p0;
        this.fragmentView = sz9Var32;
        ViewTreeObserver viewTreeObserver2 = sz9Var32.getViewTreeObserver();
        p75 p75Var2 = new p75(this, (byte) 3);
        this.V = p75Var2;
        viewTreeObserver2.addOnGlobalLayoutListener(p75Var2);
        drf drfVar2 = new drf(context);
        this.o0 = drfVar2;
        drfVar2.b(new sw(this, (byte) 7));
        this.o0.setAdapter(new uw(this, (byte) 5));
        pm.B3(this.o0, getThemedColor(eve.m8));
        this.p0.addView(this.o0, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b7 != 0 ? 48.0f : 0.0f));
        UndoView undoView2 = new UndoView(this, context);
        this.q0 = undoView2;
        undoView2.setAdditionalTranslationY(pm.M(51.0f));
        this.p0.addView(this.q0, f2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        if (b7 != 0) {
        }
        if (b7 == b9) {
            k1();
        }
        this.n0 = c1();
        o1(true);
        A1(false);
        this.c = new Scroller(getContext());
        hm5Var2 = this.parentLayout;
        if (hm5Var2 != null) {
            this.parentLayout.getBottomSheet().E(getThemedColor(eve.b5));
            if (b7 == 2) {
                this.parentLayout.getBottomSheet().u0(-16777216);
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
    
        r5 = eve.C0(eve.ze);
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
    
        r5 = eve.C0(eve.Ae);
        r8 = r2.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0057, code lost:
    
        r5 = eve.C0(eve.Be);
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
            cve cveVar = this.w;
            if (i == 1 || i == 2) {
                long j = this.N;
                if (j == 0) {
                    int C0 = eve.C0(eve.ye);
                    int i2 = (int) cveVar.j;
                    if (i2 == 0) {
                        i2 = C0;
                    }
                }
            }
            if (i == 1 || i == 3) {
                if (this.y == cveVar.d) {
                    int i3 = cveVar.e;
                    int i4 = this.I;
                    if (i4 == 0 ? i3 == 0 || i3 == cveVar.c : i4 == i3) {
                        int i5 = cveVar.f;
                        int i6 = this.J;
                        if (i6 == 0 ? i5 == 0 : i6 == i5) {
                            int i7 = cveVar.g;
                            int i8 = this.K;
                            if (i8 == 0 ? i7 == 0 : i8 == i7) {
                                int i9 = cveVar.h;
                                int i10 = this.L;
                                if (i10 == 0 ? i9 == 0 : i10 == i9) {
                                    if (this.M == cveVar.i) {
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

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qbd qbdVar;
        String str;
        byte b = 1;
        if (i == jq7.v3) {
            if (this.O1 == ((Long) objArr[2]).longValue()) {
                this.a2 = (usd) objArr[0];
                v1(true);
                return;
            }
            return;
        }
        if (i == jq7.r4) {
            a89 a89Var = this.s0;
            if (a89Var != null) {
                int childCount = a89Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.s0.getChildAt(i3);
                    if (childAt instanceof fg3) {
                        ((fg3) childAt).h0(0, true);
                    }
                }
                return;
            }
            return;
        }
        if (i == jq7.s4) {
            uwe uweVar = this.z0;
            if (uweVar != null) {
                uweVar.n1();
                return;
            }
            return;
        }
        if (i == jq7.I4) {
            if (this.y0 != null) {
                o1(true);
                return;
            }
            return;
        }
        if (i == jq7.o4) {
            Object obj = this.G1;
            if (obj instanceof c5g) {
                c5g c5gVar = (c5g) obj;
                if (c5gVar.a == null) {
                    c5gVar.a = (String) objArr[0];
                    return;
                }
                return;
            }
            return;
        }
        long j = 0;
        if (i != jq7.n4) {
            if (i != jq7.D5 || this.O1 == 0) {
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
            mbd mbdVar = (mbd) arrayList.get(i4);
            if ((mbdVar instanceof qbd) && mbdVar.pattern) {
                dsb dsbVar = mbdVar.document;
                if (dsbVar != null && !hashMap.containsKey(Long.valueOf(dsbVar.id))) {
                    this.Z0.add(mbdVar);
                    hashMap.put(Long.valueOf(mbdVar.document.id), mbdVar);
                }
                cve cveVar = this.w;
                if (cveVar != null && (str = cveVar.o) != null && str.equals(mbdVar.slug)) {
                    this.b1 = (qbd) mbdVar;
                    o1(false);
                    x1();
                } else if (cveVar == null) {
                    qbd qbdVar2 = this.b1;
                    if (qbdVar2 != null) {
                        String str2 = qbdVar2.slug;
                        if (str2 != null) {
                            if (!str2.equals(mbdVar.slug)) {
                            }
                        }
                    }
                }
                z = true;
            }
        }
        if (!z && (qbdVar = this.b1) != null) {
            this.Z0.add(0, qbdVar);
        }
        mxe mxeVar = this.V0;
        if (mxeVar != null) {
            mxeVar.f();
        }
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            mbd mbdVar2 = (mbd) arrayList.get(i5);
            if (mbdVar2 instanceof qbd) {
                j = ut6.s(j, mbdVar2.id);
            }
        }
        jxd jxdVar = new jxd();
        jxdVar.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(jxdVar, new swe(this, b)), this.classGuid);
    }

    public boolean e1() {
        hm5 hm5Var = this.parentLayout;
        return (hm5Var == null || hm5Var.getBottomSheet() == null) ? false : true;
    }

    public final void f1() {
        xb8 xb8Var = this.V1;
        if (xb8Var != null) {
            xb8Var.invalidate();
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
                g4g[] g4gVarArr = this.O0;
                if (i3 >= g4gVarArr.length) {
                    break;
                }
                g4g g4gVar = g4gVarArr[i3];
                if (g4gVar != null) {
                    g4gVar.setDimAmount(this.R1 ? this.s1 * this.t1 : 0.0f);
                    this.O0[i3].invalidate();
                }
                i3++;
            }
        }
        if (this.s0 != null) {
            for (int i4 = 0; i4 < this.s0.getChildCount(); i4++) {
                View childAt = this.s0.getChildAt(i4);
                if (childAt instanceof pl1) {
                    r1((pl1) childAt);
                    childAt.invalidate();
                }
            }
        }
        if (this.z0 != null) {
            for (int i5 = 0; i5 < this.z0.getChildCount(); i5++) {
                View childAt2 = this.z0.getChildAt(i5);
                if (childAt2 instanceof pl1) {
                    r1((pl1) childAt2);
                    childAt2.invalidate();
                }
            }
        }
        jxe jxeVar = this.E1;
        if (jxeVar != null) {
            jxeVar.invalidate();
        }
        jxe jxeVar2 = this.F1;
        if (jxeVar2 != null) {
            jxeVar2.invalidate();
        }
        wwe wweVar = this.H0;
        if (wweVar != null) {
            wweVar.invalidate();
        }
    }

    public final void g1(ph1 ph1Var) {
        if (getParentActivity() == null) {
            return;
        }
        u56 u56Var = new u56(23, this.currentAccount, this.a, getParentActivity(), this);
        u56Var.n1(ph1Var);
        u56Var.m1(this.a2, true);
        u56Var.o1(this.O1);
        if (!e1()) {
            u56Var.K2 = new lwe(this, (byte) 1);
        }
        showDialog(u56Var);
    }

    @Override // ar3
    public final int getObserverTag() {
        return this.y1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ave getResourceProvider() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return this.Q1 ? c1() : super.getThemeDescriptions();
    }

    public final void h1() {
        dve dveVar = eve.M;
        if (dveVar == null) {
            return;
        }
        int i = dveVar.d0;
        cve i2 = i >= 0 ? (cve) dveVar.e0.get(i) : dveVar.i(false);
        if (this.w != null) {
            j1();
            eve.y1(this.j0, true, false, false, false, false);
            if (eve.M != null) {
                eve.O = false;
                eve.P = false;
                eve.M = null;
            }
            eve.q(this.j0, true, this.k0);
            ((ActionBarLayout) this.parentLayout).W(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).W(false, false);
            File file = new File(this.j0.b);
            dve dveVar2 = this.j0;
            eve.r(file, dveVar2.a, dveVar2.J, false);
            rd7.w1(this.j0.I).N4(this.j0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.j0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            jq7.e().k(jq7.y4, dveVar, i2, Boolean.valueOf(this.m0));
        }
        eve.M1(eVar);
    }

    public final void i1(TLObject tLObject) {
        qbd qbdVar;
        String str;
        boolean z = tLObject instanceof qfd;
        cve cveVar = this.w;
        byte b = 0;
        if (z) {
            qfd qfdVar = (qfd) tLObject;
            this.Z0.clear();
            HashMap hashMap = this.a1;
            hashMap.clear();
            int size = qfdVar.wallpapers.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                if (qfdVar.wallpapers.get(i) instanceof qbd) {
                    qbd qbdVar2 = (qbd) qfdVar.wallpapers.get(i);
                    if (qbdVar2.pattern) {
                        dsb dsbVar = qbdVar2.document;
                        if (dsbVar != null && !hashMap.containsKey(Long.valueOf(dsbVar.id))) {
                            this.Z0.add(qbdVar2);
                            hashMap.put(Long.valueOf(qbdVar2.document.id), qbdVar2);
                        }
                        if (cveVar != null && (str = cveVar.o) != null && str.equals(qbdVar2.slug)) {
                            this.b1 = qbdVar2;
                            o1(false);
                            x1();
                        } else if (cveVar == null) {
                            qbd qbdVar3 = this.b1;
                            if (qbdVar3 != null) {
                                String str2 = qbdVar3.slug;
                                if (str2 != null) {
                                    if (!str2.equals(qbdVar2.slug)) {
                                    }
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (!z2 && (qbdVar = this.b1) != null) {
                this.Z0.add(0, qbdVar);
            }
            mxe mxeVar = this.V0;
            if (mxeVar != null) {
                mxeVar.f();
            }
            hg7.c0(this.currentAccount).v1(1, qfdVar.wallpapers);
        }
        if (this.b1 != null || cveVar == null || TextUtils.isEmpty(cveVar.o)) {
            return;
        }
        ixd ixdVar = new ixd();
        q6c q6cVar = new q6c();
        q6cVar.slug = cveVar.o;
        ixdVar.wallpaper = q6cVar;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(ixdVar, new swe(this, b)), this.classGuid);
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
        qbd qbdVar;
        cve cveVar = this.w;
        if (cveVar == null || TextUtils.isEmpty(cveVar.o) || (qbdVar = this.b1) == null || qbdVar.document == null) {
            return;
        }
        try {
            sc4.I(this.currentAccount);
            q4g.e(ck5.c(cveVar.o), new p5b(sc4.M(this.b1.document, null, true, true), (byte) 3));
        } catch (Throwable th) {
            xc4.g(th, true);
        }
    }

    public final void k1() {
        l1(2, true);
    }

    public final void l1(int i, boolean z) {
        cve cveVar;
        int i2;
        if (getParentActivity() == null || this.n == i || this.w1 != null || (cveVar = this.w) == null) {
            return;
        }
        if (z && i == 2 && (eve.c1() || cveVar.j == 4294967296L)) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = md6.M0(2131752493, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            if (!eve.c1() || (eve.c1() && eve.I.m0.d != 0)) {
                bfVar.X = md6.M0(2131752492, null);
                alertDialog$Builder.j(md6.M0(2131745646, null), new nwe(this, (byte) 5));
                alertDialog$Builder.g(md6.M0(2131751694, null), new nwe(this, (byte) 6));
            } else {
                bfVar.X = md6.M0(2131752472, null);
                alertDialog$Builder.j(md6.M0(2131752495, null), new nwe(this, (byte) 7));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
            }
            showDialog(bfVar);
            return;
        }
        int i3 = this.n;
        this.n = i;
        if (i == 1) {
            i2 = i3;
            this.h.setText(md6.M0(2131751938, null));
            int i4 = cveVar.d != 0 ? 2 : 1;
            q qVar = this.a0;
            d1(1);
            qVar.f(1, 2, i4, false);
            this.a0.e(cveVar.c, 0);
            int i5 = cveVar.d;
            if (i5 != 0) {
                this.a0.e(i5, 1);
            }
            if (i2 == 2 || (i2 == 3 && cveVar.g != 0)) {
                this.A0.s(0);
            }
        } else if (i != 2) {
            if (i == 3) {
                this.h.setText(md6.M0(2131751937, null));
                int i6 = cveVar.f != 0 ? cveVar.h != 0 ? 4 : cveVar.g != 0 ? 3 : 2 : 1;
                q qVar2 = this.a0;
                d1(3);
                qVar2.f(2, 4, i6, true);
                this.a0.e(cveVar.h, 3);
                this.a0.e(cveVar.g, 2);
                this.a0.e(cveVar.f, 1);
                q qVar3 = this.a0;
                int i7 = cveVar.e;
                if (i7 == 0) {
                    i7 = cveVar.c;
                }
                qVar3.e(i7, 0);
                this.P0[1].b(0, cveVar.e);
                this.P0[1].b(1, cveVar.f);
                this.P0[1].b(2, cveVar.g);
                this.P0[1].b(3, cveVar.h);
                if (cveVar.g != 0) {
                    lxe lxeVar = this.A0;
                    if (i3 == 1) {
                        lxeVar.i(0);
                    } else {
                        lxeVar.g(0);
                    }
                } else if (i3 == 2) {
                    this.A0.s(0);
                }
                this.z0.C0(0, pm.M(60.0f), null);
                s1();
            }
            i2 = i3;
        } else {
            this.h.setText(md6.M0(2131751939, null));
            int themedColor = getThemedColor(eve.ye);
            int i8 = eve.ze;
            int themedColor2 = eve.e1(i8) ? getThemedColor(i8) : 0;
            int i9 = eve.Ae;
            int themedColor3 = eve.e1(i9) ? getThemedColor(i9) : 0;
            int i10 = eve.Be;
            int themedColor4 = eve.e1(i10) ? getThemedColor(i10) : 0;
            long j = cveVar.k;
            int i11 = (int) j;
            if (i11 == 0 && j != 0) {
                themedColor2 = 0;
            }
            long j2 = cveVar.l;
            int i12 = (int) j2;
            if (i12 == 0 && j2 != 0) {
                themedColor3 = 0;
            }
            long j3 = cveVar.m;
            int i13 = (int) j3;
            if (i13 == 0 && j3 != 0) {
                themedColor4 = 0;
            }
            int i14 = (int) cveVar.j;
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
            if (i2 == 1 || cveVar.g == 0) {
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
        qbd qbdVar = (i < 0 || i >= this.Z0.size()) ? this.d1 : (qbd) this.Z0.get(i);
        if (qbdVar == null) {
            return;
        }
        ValueAnimator valueAnimator = this.h2;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.h2.cancel();
        }
        ixe[] ixeVarArr = this.B0;
        ixe ixeVar = ixeVarArr[0];
        ixe ixeVar2 = ixeVarArr[1];
        ixeVarArr[0] = ixeVar2;
        ixeVarArr[1] = ixeVar;
        this.y0.removeView(ixeVar2);
        this.y0.addView(ixeVarArr[0], this.y0.indexOfChild(ixeVarArr[1]) + 1);
        ixe ixeVar3 = ixeVarArr[0];
        this.C0 = ixeVar3;
        ixeVar3.setBackground(ixeVarArr[1].getBackground());
        this.C0.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
        A1(false);
        y1();
        ixeVarArr[1].setVisibility(0);
        ixeVarArr[1].setAlpha(1.0f);
        this.C0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h2 = ofFloat;
        ofFloat.addUpdateListener(new uf0(this, (byte) 14));
        this.h2.addListener(new cxe(this, (byte) 0));
        this.h2.setInterpolator(q33.f);
        this.h2.setDuration(300L);
        this.h2.start();
        this.C0.getImageReceiver().v1 = (short) 300;
        this.C0.getImageReceiver().X(vo5.b(qbdVar.document), this.L1, null, null, null, qbdVar.document.size, "jpg", qbdVar, 1);
        this.C0.g();
        this.b1 = qbdVar;
        this.J1 = this.O0[2].w;
        x1();
    }

    public final void n1(int i, int i2, boolean z) {
        gi7 gi7Var;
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
                g4g[] g4gVarArr = this.O0;
                if (i3 >= g4gVarArr.length) {
                    break;
                }
                g4g g4gVar = g4gVarArr[i3];
                if (g4gVar != null) {
                    g4gVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.h1 != 0) {
            if (this.Y0 != null && eve.I.o()) {
                this.Y0.setTwoSided(true);
            }
            Drawable background = this.C0.getBackground();
            if (background instanceof gi7) {
                gi7Var = (gi7) background;
            } else {
                gi7Var = new gi7();
                gi7Var.t(this.C0);
                if (this.I1) {
                    gi7Var.p(false);
                }
            }
            gi7 gi7Var2 = gi7Var;
            gi7Var2.q(true, this.e1, this.g1, this.h1, this.i1);
            this.C0.setBackground(gi7Var2);
            this.o1 = gi7.g(this.e1, this.g1, this.h1, this.i1);
            this.p1 = 754974720;
        } else if (this.g1 != 0) {
            this.C0.setBackground(new GradientDrawable(pf0.c(this.m1), new int[]{this.e1, this.g1}));
            int X0 = pm.X0(pm.y0(this.e1, this.g1), false);
            this.p1 = X0;
            this.o1 = X0;
        } else {
            this.C0.setBackgroundColor(this.e1);
            int X02 = pm.X0(this.e1, false);
            this.p1 = X02;
            this.o1 = X02;
        }
        int i4 = eve.Wc;
        boolean e1 = eve.e1(i4);
        axe axeVar = this.a;
        if (!e1 || (this.C0.getBackground() instanceof gi7)) {
            axeVar.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        } else if (eve.r0() instanceof gi7) {
            getThemedColor(i4);
            axeVar.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        }
        ImageView imageView = this.K0;
        if (imageView != null) {
            fwe.s(imageView, eve.Tc, axeVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.L0;
        if (imageView2 != null) {
            fwe.s(imageView2, eve.Tc, axeVar, PorterDuff.Mode.MULTIPLY);
        }
        ixe ixeVar = this.C0;
        if (ixeVar != null) {
            ixeVar.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
            this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
            this.C0.invalidate();
            if (eve.I.o() && (this.C0.getBackground() instanceof gi7)) {
                d01 d01Var = this.Y0;
                if (d01Var != null) {
                    d01Var.setTwoSided(true);
                }
                if (this.q1 < 0.0f) {
                    this.C0.getImageReceiver().U(((gi7) this.C0.getBackground()).h);
                }
            } else {
                this.C0.getImageReceiver().U(null);
                d01 d01Var2 = this.Y0;
                if (d01Var2 != null) {
                    d01Var2.setTwoSided(false);
                }
            }
            d01 d01Var3 = this.Y0;
            if (d01Var3 != null) {
                d01Var3.setProgress(this.q1);
            }
        }
        uwe uweVar = this.z0;
        if (uweVar != null) {
            uweVar.n1();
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
        ixe ixeVar;
        ImageView imageView;
        ImageView imageView2;
        ColorDrawable colorDrawable;
        gi7 gi7Var;
        cve cveVar = this.w;
        byte b = 0;
        byte b2 = this.b;
        if (b2 == 0 && cveVar == null) {
            this.C0.setBackground(eve.q0());
        } else {
            if (b2 == 2) {
                Object obj = this.G1;
                if (obj instanceof qbd) {
                    qbd qbdVar = (qbd) obj;
                    qnc y = z ? sc4.y(qbdVar.document.thumbs, 100, false, null, false) : null;
                    BitmapDrawable bitmapDrawable = y instanceof znc ? new BitmapDrawable(uo5.B("b", y.bytes)) : null;
                    ixe ixeVar2 = this.C0;
                    ixeVar2.a.X(vo5.b(qbdVar.document), this.L1, vo5.c(y, qbdVar.document), "100_100_b", bitmapDrawable, qbdVar.document.size, "jpg", qbdVar, 1);
                    ixeVar2.g();
                } else if (obj instanceof b5g) {
                    b5g b5gVar = (b5g) obj;
                    int i4 = b5gVar.f;
                    int i5 = b5gVar.e;
                    int i6 = b5gVar.d;
                    int i7 = b5gVar.c;
                    int i8 = b5gVar.b;
                    this.m1 = i4;
                    n1(i8, 0, false);
                    if (i7 != 0) {
                        n1(i7, 1, false);
                    }
                    n1(i6, 2, false);
                    n1(i5, 3, false);
                    qbd qbdVar2 = this.b1;
                    if (qbdVar2 != null) {
                        ixe ixeVar3 = this.C0;
                        vo5 b3 = vo5.b(qbdVar2.document);
                        String str = this.L1;
                        qbd qbdVar3 = this.b1;
                        ixeVar3.i(1, qbdVar3.document.size, b3, null, qbdVar3, str, null, "jpg");
                    } else if ("d".equals(b5gVar.a)) {
                        Point point = pm.q;
                        this.C0.setImageBitmap(beb.d(R.raw.default_pattern, Math.min(point.x, point.y), Math.max(point.x, point.y), Build.VERSION.SDK_INT >= 29 ? 1459617792 : gi7.g(i8, i7, i6, i5)));
                    }
                } else if (obj instanceof c5g) {
                    Bitmap bitmap = this.H1;
                    if (bitmap != null) {
                        this.C0.setImageBitmap(bitmap);
                    } else {
                        c5g c5gVar = (c5g) obj;
                        File file = c5gVar.e;
                        if (file != null) {
                            this.C0.p(file.getAbsolutePath(), this.L1, null);
                        } else {
                            File file2 = c5gVar.d;
                            if (file2 != null) {
                                this.C0.p(file2.getAbsolutePath(), this.L1, null);
                            } else if ("t".equals(c5gVar.a)) {
                                this.C0.setImageDrawable(eve.Z0(false));
                            } else {
                                int i9 = c5gVar.b;
                                if (i9 != 0) {
                                    this.C0.setImageResource(i9);
                                }
                            }
                        }
                    }
                } else if (obj instanceof zp6) {
                    zp6 zp6Var = (zp6) obj;
                    TLRPC.Photo photo = zp6Var.K;
                    if (photo != null) {
                        qnc y2 = sc4.y(photo.sizes, 100, false, null, false);
                        qnc y3 = sc4.y(zp6Var.K.sizes, this.M1, true, null, false);
                        qnc qncVar = y3 != y2 ? y3 : null;
                        this.C0.i(1, qncVar != null ? qncVar.size : 0, vo5.h(qncVar, zp6Var.K), vo5.h(y2, zp6Var.K), zp6Var, this.L1, "100_100_b", "jpg");
                    } else {
                        ixe ixeVar4 = this.C0;
                        String str2 = zp6Var.C;
                        String str3 = this.L1;
                        String str4 = zp6Var.D;
                        ixeVar4.getClass();
                        ixeVar4.l(vo5.g(str2), str3, vo5.g(str4), "100_100_b", null, null, 0, null);
                    }
                }
            } else if (cveVar == null) {
                this.C0.setBackground(eve.q0());
            } else {
                lf0 lf0Var = this.z1;
                if (lf0Var != null) {
                    lf0Var.dispose();
                    this.z1 = null;
                }
                int C0 = eve.C0(eve.ye);
                int i10 = (int) cveVar.j;
                int i11 = i10 != 0 ? i10 : C0;
                int C02 = eve.C0(eve.ze);
                long j = cveVar.k;
                int i12 = (int) j;
                if (i12 != 0) {
                    C02 = i12;
                } else if (j != 0) {
                    C02 = 0;
                }
                int C03 = eve.C0(eve.Ae);
                long j2 = cveVar.l;
                int i13 = (int) j2;
                if (i13 != 0) {
                    C03 = i13;
                } else if (j2 != 0) {
                    C03 = 0;
                }
                int C04 = eve.C0(eve.Be);
                long j3 = cveVar.m;
                int i14 = (int) j3;
                if (i14 != 0) {
                    C04 = i14;
                } else if (j3 != 0) {
                    i = 0;
                    if (!TextUtils.isEmpty(cveVar.o) || eve.c1()) {
                        i2 = C02;
                        i3 = C03;
                        r0 = eve.r0();
                        if (r0 != null) {
                            if (r0 instanceof gi7) {
                                ((gi7) r0).t(this.C0);
                            }
                            this.C0.setBackground(r0);
                        }
                    } else {
                        if (C03 != 0) {
                            Drawable background = this.C0.getBackground();
                            if (background instanceof gi7) {
                                gi7Var = (gi7) background;
                            } else {
                                gi7Var = new gi7();
                                gi7Var.t(this.C0);
                                if (this.I1) {
                                    gi7Var.p(false);
                                }
                            }
                            gi7 gi7Var2 = gi7Var;
                            i2 = C02;
                            i3 = C03;
                            gi7Var2.q(true, i11, i2, i3, i);
                            colorDrawable = gi7Var2;
                        } else {
                            i2 = C02;
                            i3 = C03;
                            if (i2 != 0) {
                                pf0 pf0Var = new pf0(pf0.c(cveVar.n), new int[]{i11, i2});
                                this.z1 = pf0Var.f(mm9.I1(3), new exe(this, b), 100L);
                                colorDrawable = pf0Var;
                            } else {
                                colorDrawable = new ColorDrawable(i11);
                            }
                        }
                        this.C0.setBackground(colorDrawable);
                        qbd qbdVar4 = this.b1;
                        if (qbdVar4 != null) {
                            ixe ixeVar5 = this.C0;
                            vo5 b4 = vo5.b(qbdVar4.document);
                            String str5 = this.L1;
                            qbd qbdVar5 = this.b1;
                            ixeVar5.i(1, qbdVar5.document.size, b4, null, qbdVar5, str5, null, "jpg");
                        }
                    }
                    if (i2 != 0) {
                        int X0 = pm.X0(i11, false);
                        this.p1 = X0;
                        this.o1 = X0;
                    } else if (i3 != 0) {
                        this.o1 = gi7.g(i11, i2, i3, i);
                        this.p1 = 754974720;
                    } else {
                        int X02 = pm.X0(pm.y0(i11, i2), false);
                        this.p1 = X02;
                        this.o1 = X02;
                    }
                    ixeVar = this.C0;
                    if (ixeVar != null) {
                        ixeVar.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
                        this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
                        this.C0.invalidate();
                        if (eve.I.o() && (this.C0.getBackground() instanceof gi7)) {
                            d01 d01Var = this.Y0;
                            if (d01Var != null) {
                                d01Var.setTwoSided(true);
                            }
                            if (this.q1 < 0.0f) {
                                this.C0.getImageReceiver().U(((gi7) this.C0.getBackground()).h);
                            }
                        } else {
                            this.C0.getImageReceiver().U(null);
                            d01 d01Var2 = this.Y0;
                            if (d01Var2 != null) {
                                d01Var2.setTwoSided(false);
                            }
                        }
                        d01 d01Var3 = this.Y0;
                        if (d01Var3 != null) {
                            d01Var3.setProgress(this.q1);
                        }
                    }
                    if (this.O0 != null) {
                        int i15 = 0;
                        while (true) {
                            g4g[] g4gVarArr = this.O0;
                            if (i15 >= g4gVarArr.length) {
                                break;
                            }
                            g4gVarArr[i15].b(0, i11);
                            this.O0[i15].b(1, i2);
                            this.O0[i15].b(2, i3);
                            this.O0[i15].b(3, i);
                            i15++;
                        }
                    }
                    imageView = this.K0;
                    axe axeVar = this.a;
                    if (imageView != null) {
                        fwe.s(imageView, eve.Tc, axeVar, PorterDuff.Mode.MULTIPLY);
                    }
                    imageView2 = this.L0;
                    if (imageView2 != null) {
                        fwe.s(imageView2, eve.Tc, axeVar, PorterDuff.Mode.MULTIPLY);
                    }
                    f1();
                }
                i = C04;
                if (TextUtils.isEmpty(cveVar.o)) {
                }
                i2 = C02;
                i3 = C03;
                r0 = eve.r0();
                if (r0 != null) {
                }
                if (i2 != 0) {
                }
                ixeVar = this.C0;
                if (ixeVar != null) {
                }
                if (this.O0 != null) {
                }
                imageView = this.K0;
                axe axeVar2 = this.a;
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
        hm5 hm5Var = this.parentLayout;
        if (hm5Var == null || hm5Var.getBottomSheet() == null) {
            return;
        }
        this.parentLayout.getBottomSheet().E(getThemedColor(eve.b5));
        if (this.b != 2 || this.O1 == 0) {
            return;
        }
        this.parentLayout.getBottomSheet().u0(-16777216);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        jq7.f(this.currentAccount).b(this, jq7.v3);
        jq7.e().b(this, jq7.r4);
        jq7.e().b(this, jq7.s4);
        getNotificationCenter().b(this, jq7.D5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            jq7.e().b(this, jq7.I4);
        }
        if (b == 2 || b == 1) {
            eve.N = true;
        }
        if (b == 0 && this.w == null) {
            this.J1 = eve.f0;
        } else {
            Point point = pm.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / pm.p));
            sb.append("_");
            this.L1 = dja.k(sb, (int) (max / pm.p), "_f");
            this.M1 = Math.max(point.x, point.y);
            jq7.e().b(this, jq7.o4);
            jq7.e().b(this, jq7.n4);
            this.y1 = cr3.q(this.currentAccount).k();
            if (this.Z0 == null) {
                this.Z0 = new ArrayList();
                hg7.c0(this.currentAccount).q0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        jq7.f(this.currentAccount).n(this, jq7.v3);
        jq7.e().n(this, jq7.r4);
        jq7.e().n(this, jq7.s4);
        getNotificationCenter().n(this, jq7.D5);
        sz9 sz9Var = this.p0;
        if (sz9Var != null && this.V != null) {
            sz9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this.V);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.u1 == null) {
            pm.h3(new hja((byte) 12));
        }
        int i = jq7.I4;
        if (b == 2) {
            Bitmap bitmap = this.B1;
            if (bitmap != null) {
                bitmap.recycle();
                this.B1 = null;
            }
            this.a.k(null, null, null);
            jq7.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            jq7.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            jq7.e().n(this, jq7.o4);
            jq7.e().n(this, jq7.n4);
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
        eve.b = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        aaa aaaVar = this.t0;
        if (aaaVar != null) {
            aaaVar.f();
        }
        lxe lxeVar = this.A0;
        if (lxeVar != null) {
            lxeVar.f();
        }
        if (this.J1) {
            this.A1.b(true);
        }
        eve.b = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a1();
            try {
                drf drfVar = this.o0;
                if (drfVar != null) {
                    pm.B3(drfVar, getThemedColor(eve.m8));
                }
                d01 d01Var = this.Y0;
                if (d01Var != null) {
                    d01Var.setOuterColor(getThemedColor(eve.Ej));
                    this.Y0.invalidate();
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (z || this.b != 2) {
            return;
        }
        this.a.k(null, null, null);
        jq7.e().k(jq7.I4, new Object[0]);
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

    public final void r1(pl1 pl1Var) {
        float f;
        if (this.C0 == null) {
            return;
        }
        a8a a8aVar = this.a.c.a[0];
        Bitmap bitmap = a8aVar.g;
        if (bitmap == null || a8aVar.h != null) {
            f = this.c2 + 0.0f;
        } else {
            float width = bitmap.getWidth();
            f = ((this.C0.getMeasuredWidth() - (Math.max(this.C0.getMeasuredWidth() / width, this.C0.getMeasuredHeight() / bitmap.getHeight()) * width)) / 2.0f) + this.c2 + 0.0f;
        }
        pl1Var.d0(pl1Var.getY() - ((-this.C0.N) + 0.0f), f, this.R1 ? this.s1 * this.t1 : 0.0f, this.C0.getMeasuredHeight());
    }

    public final void s1() {
        if (this.y0 == null || this.P0 == null || this.w.g == 0) {
            return;
        }
        SharedPreferences g1 = rd7.g1();
        byte b = 0;
        if (g1.getBoolean("bganimationhint", false)) {
            return;
        }
        if (this.F0 == null) {
            zh5 zh5Var = new zh5(getParentActivity(), 8);
            this.F0 = zh5Var;
            zh5Var.setShowingDuration(5000L);
            this.F0.setAlpha(0.0f);
            this.F0.setVisibility(4);
            this.F0.setText(md6.M0(2131753705, null));
            this.F0.setExtraTranslationY(pm.M(6.0f));
            this.p0.addView(this.F0, f2i.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        pm.i3(new qwe(this, g1, b), 500L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(ave aveVar) {
        this.a.a = aveVar;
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
                    qbd qbdVar = this.b1;
                    if (qbdVar == null) {
                        indexOf = 0;
                    } else {
                        indexOf = arrayList.indexOf(qbdVar) + (b == 2 ? 1 : 0);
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
            d01 d01Var = this.Y0;
            if (!d01Var.Q) {
                float f = this.q1;
                if (f < 0.0f) {
                    float f2 = -f;
                    this.q1 = f2;
                    d01Var.setProgress(f2);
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
                arrayList2.add(ObjectAnimator.ofFloat(this.z0, (Property<uwe, Float>) View.TRANSLATION_Y, i == 1 ? -pm.M(21.0f) : 0.0f));
                g4g g4gVar = this.O0[2];
                Property property = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(g4gVar, (Property<g4g, Float>) property, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.O0[0], (Property<g4g, Float>) property, z3 ? 0.0f : 1.0f));
                if (i == 1) {
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property, 0.0f, 1.0f));
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i5], (Property<FrameLayout, Float>) property, 0.0f));
                }
                pm.x1(this.a0.I[1]);
            } else if (b == 2) {
                uwe uweVar = this.z0;
                Property property2 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(uweVar, (Property<uwe, Float>) property2, pm.M((this.F1 == null ? 0 : 58) + 72) + (-frameLayoutArr[i].getMeasuredHeight()) + (e1() ? pm.n : 0)));
                g4g g4gVar2 = this.O0[2];
                Property property3 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(g4gVar2, (Property<g4g, Float>) property3, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.O0[0], (Property<g4g, Float>) property3, z3 ? 0.0f : 1.0f));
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
            uwe uweVar2 = this.z0;
            Property property4 = View.TRANSLATION_Y;
            arrayList2.add(ObjectAnimator.ofFloat(uweVar2, (Property<uwe, Float>) property4, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property4, r6.getMeasuredHeight()));
            g4g g4gVar3 = this.O0[0];
            Property property5 = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(g4gVar3, (Property<g4g, Float>) property5, 1.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.O0[2], (Property<g4g, Float>) property5, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.C0, (Property<ixe, Float>) property5, 1.0f));
        }
        this.w1.playTogether(arrayList2);
        this.w1.addListener(new dxe(this, z, i5, i, z3));
        this.w1.setInterpolator(q33.g);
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
        yh1 yh1Var = new yh1(this, getParentActivity(), canvas, (this.T1.getMeasuredWidth() / 2.0f) + f, (this.T1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 2);
        this.m2 = yh1Var;
        yh1Var.setOnTouchListener(new a42((byte) 24));
        this.n2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o2 = ofFloat;
        ofFloat.addUpdateListener(new zh1(this, (byte) 3));
        this.o2.addListener(new cxe(this, (byte) 6));
        this.o2.setDuration(400L);
        this.o2.setInterpolator(tt3.e);
        this.o2.start();
        frameLayout.addView(this.m2, new ViewGroup.LayoutParams(-1, -1));
        pm.h3(new lwe(this, (byte) 2));
    }

    public final void v1(boolean z) {
        long j = this.O1;
        if (j > 0) {
            this.E1.c(md6.M0(2131754165, null));
            return;
        }
        if (j >= 0) {
            this.E1.c(md6.M0(2131754167, null));
            return;
        }
        jlb O0 = getMessagesController().O0(Long.valueOf(-this.O1));
        jxe jxeVar = this.E1;
        byte b = 1;
        if (O0 == null) {
            jxeVar.c(md6.a0(null, null, 2131754166, md6.M0(2131754900, null).toLowerCase()));
            return;
        }
        jxeVar.c(md6.a0(null, null, 2131754166, O0.title));
        usd usdVar = this.a2;
        if (usdVar != null && usdVar.level < b1()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
            jm2 jm2Var = this.v1;
            if (jm2Var == null) {
                jm2Var = new jm2(R.drawable.mini_switch_lock, 0);
                this.v1 = jm2Var;
                jm2Var.n = 1;
            }
            spannableStringBuilder.setSpan(jm2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) md6.G(b1(), "ReactionLevelRequiredBtn", new Object[0]));
            this.E1.b(spannableStringBuilder, z);
            return;
        }
        usd usdVar2 = this.a2;
        if (usdVar2 != null) {
            this.E1.b(null, z);
            return;
        }
        if (this.O1 >= 0 || this.Y1 || this.Z1 || usdVar2 != null) {
            return;
        }
        this.Y1 = true;
        getMessagesController().I0().B(this.O1, new owe(this, b));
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
        if (obj instanceof qbd) {
            qbd qbdVar = (qbd) obj;
            String t = sc4.t(null, qbdVar.document);
            if (TextUtils.isEmpty(t)) {
                return;
            }
            sc4.I(this.currentAccount);
            File M = sc4.M(qbdVar.document, null, true, true);
            j = qbdVar.document.size;
            str = t;
            file = M;
        } else {
            if (!(obj instanceof zp6)) {
                return;
            }
            zp6 zp6Var = (zp6) obj;
            TLRPC.Photo photo = zp6Var.K;
            if (photo != null) {
                qnc y = sc4.y(photo.sizes, this.M1, true, null, false);
                sc4.I(this.currentAccount);
                file = sc4.M(y, null, true, true);
                str = sc4.t(null, y);
                i = y.size;
            } else {
                file = uo5.w(zp6Var.C);
                str = file.getName();
                i = zp6Var.G;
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
            cr3.q(i2).v(this);
            this.C0.invalidate();
            if (b == 2) {
                if (j == 0 || this.O1 != 0) {
                    this.x0.setSubtitle(null);
                } else {
                    this.x0.setSubtitle(pm.j0(j, false, false));
                }
            }
        } else {
            cr3.q(i2).a(str, null, this);
            if (b == 2 && this.O1 == 0) {
                this.x0.setSubtitle(md6.M0(2131748414, null));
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
        jxe jxeVar = this.E1;
        if (jxeVar != null) {
            jxeVar.setAlpha(exists ? 1.0f : 0.5f);
        }
        jxe jxeVar2 = this.F1;
        if (jxeVar2 != null) {
            jxeVar2.setAlpha(exists ? 1.0f : 0.5f);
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
            if (this.C0.getBackground() instanceof gi7) {
                this.C0.getImageReceiver().U(((gi7) this.C0.getBackground()).h);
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
            if (this.b1 == null && (this.G1 instanceof b5g)) {
                this.O0[2].a(false, true);
            }
            this.O0[this.b1 != null ? (char) 2 : (char) 0].setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            g4g g4gVar = this.O0[2];
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(g4gVar, (Property<g4g, Float>) property, this.b1 != null ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.O0[0], (Property<g4g, Float>) property, this.b1 != null ? 0.0f : 1.0f));
            animatorSet.addListener(new cxe(this, b3));
            animatorSet.setInterpolator(q33.g);
            animatorSet.setDuration(200L);
            animatorSet.start();
            return;
        }
        boolean isEnabled = this.O0[0].isEnabled();
        qbd qbdVar = this.b1;
        if (isEnabled == (qbdVar != null)) {
            return;
        }
        if (qbdVar == null) {
            this.O0[0].a(false, true);
        }
        this.O0[0].setEnabled(this.b1 != null);
        if (this.b1 != null) {
            this.O0[0].setVisibility(0);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.O0[1].getLayoutParams();
        AnimatorSet animatorSet2 = new AnimatorSet();
        int M = (pm.M(9.0f) + layoutParams.width) / 2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.O0[0], (Property<g4g, Float>) View.ALPHA, this.b1 == null ? 0.0f : 1.0f));
        g4g g4gVar2 = this.O0[0];
        Property property2 = View.TRANSLATION_X;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(g4gVar2, (Property<g4g, Float>) property2, this.b1 != null ? 0.0f : M));
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.O0[1], (Property<g4g, Float>) property2, this.b1 == null ? -M : 0.0f));
        animatorSet2.setInterpolator(q33.g);
        animatorSet2.setDuration(200L);
        animatorSet2.addListener(new cxe(this, b));
        animatorSet2.start();
    }

    @Override // ar3
    public final void f(long j, long j2) {
    }

    @Override // ar3
    public final void o(long j, long j2) {
    }

    public oxe(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new axe(this);
        this.d = true;
        this.n = 1;
        sue sueVar = new sue(this, 0, false);
        this.W = sueVar;
        sue sueVar2 = new sue(this, 0, true);
        this.X = sueVar2;
        sue sueVar3 = new sue(this, 1, false);
        this.Y = sueVar3;
        sue sueVar4 = new sue(this, 1, true);
        this.Z = sueVar4;
        this.c0 = -1;
        this.d0 = new lwe(this, (byte) 0);
        this.B0 = new ixe[2];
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
        this.X1 = new aw4(getParentActivity(), new abb((Object) this, (byte) 2));
        this.Y1 = false;
        this.Z1 = false;
        this.b = (byte) 2;
        this.G1 = obj;
        this.H1 = bitmap;
        this.I1 = z;
        if (obj instanceof b5g) {
            b5g b5gVar = (b5g) obj;
            this.J1 = b5gVar.i;
            qbd qbdVar = b5gVar.g;
            this.b1 = qbdVar;
            if (qbdVar != null) {
                float f = b5gVar.h;
                this.q1 = f;
                if (f < 0.0f && !eve.I.o()) {
                    this.q1 *= -1.0f;
                }
            }
        }
        sueVar.v = true;
        sueVar3.v = true;
        sueVar2.v = true;
        sueVar4.v = true;
    }

    public oxe(dve dveVar) {
        this(dveVar, false, 0, false, false);
    }
}
