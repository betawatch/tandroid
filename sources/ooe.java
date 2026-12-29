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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class ooe extends e implements zt3, ax7 {
    public loe A0;
    public dxf A1;
    public final foe[] B0;
    public Bitmap B1;
    public foe C0;
    public Bitmap C1;
    public FrameLayout D0;
    public float D1;
    public FrameLayout E0;
    public goe E1;
    public bn5 F0;
    public goe F1;
    public AnimatorSet G0;
    public Object G1;
    public final int H;
    public rne H0;
    public Bitmap H1;
    public final int I;
    public tne I0;
    public boolean I1;
    public final int J;
    public tne J0;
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
    public noe N1;
    public final long O;
    public pwf[] O0;
    public long O1;
    public final long P;
    public pwf[] P0;
    public boolean P1;
    public final long Q;
    public final FrameLayout[] Q0;
    public boolean Q1;
    public final float R;
    public final TextView[] R0;
    public boolean R1;
    public final String S;
    public final TextView[] S0;
    public ic9 S1;
    public final int T;
    public final FrameLayout[] T0;
    public r7 T1;
    public long U;
    public ome U0;
    public ValueAnimator U1;
    public fc5 V;
    public moe V0;
    public lj8 V1;
    public final mle W;
    public xb6 W0;
    public sne W1;
    public final mle X;
    public bm5 X0;
    public final k05 X1;
    public final mle Y;
    public t01 Y0;
    public boolean Y1;
    public final mle Z;
    public ArrayList Z0;
    public boolean Z1;
    public final vne a;
    public q a0;
    public final HashMap a1;
    public ujd a2;
    public final byte b;
    public int b0;
    public q4d b1;
    public float b2;
    public Scroller c;
    public int c0;
    public q4d c1;
    public float c2;
    public final boolean d;
    public final Runnable d0;
    public q4d d1;
    public float d2;
    public w62 e;
    public boolean e0;
    public int e1;
    public float e2;
    public r7 f;
    public u91 f0;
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
    public final xle j0;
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
    public ui1 m2;
    public int n;
    public ArrayList n0;
    public int n1;
    public float n2;
    public ajf o0;
    public int o1;
    public ValueAnimator o2;
    public daa p0;
    public int p1;
    public UndoView q0;
    public float q1;
    public Drawable r;
    public FrameLayout r0;
    public float r1;
    public int s;
    public ch9 s0;
    public float s1;
    public n82 t0;
    public float t1;
    public ru4 u0;
    public hoe u1;
    public dc7 v0;
    public to2 v1;
    public final wle w;
    public boolean w0;
    public AnimatorSet w1;
    public boolean x;
    public a x0;
    public final PorterDuff.Mode x1;
    public final int y;
    public k7 y0;
    public int y1;
    public pne z0;
    public sf0 z1;

    /* JADX WARN: Multi-variable type inference failed */
    public ooe(xle xleVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        wle i2;
        this.a = new vne(this);
        this.d = true;
        this.n = 1;
        mle mleVar = new mle(this, 0, false);
        this.W = mleVar;
        mle mleVar2 = new mle(this, 0, true);
        this.X = mleVar2;
        mle mleVar3 = new mle(this, 1, false);
        this.Y = mleVar3;
        mle mleVar4 = new mle(this, 1, true);
        this.Z = mleVar4;
        this.c0 = -1;
        this.d0 = new gne(this, (byte) 0);
        this.B0 = new foe[2];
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
        this.X1 = new k05(getParentActivity(), new whe(this, (byte) 1));
        this.Y1 = false;
        this.Z1 = false;
        this.b = i;
        this.k0 = z3;
        this.j0 = xleVar;
        this.m0 = z;
        this.l0 = z2;
        if (i == 1) {
            i2 = xleVar.i(!z2);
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
            i2 = xleVar.i(false);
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
            yle.M = yle.B0();
            yle.O = true;
            yle.P = true;
            yle.q(xleVar, false, false);
        }
        ex7.e().k(ex7.D4, new Object[0]);
        mleVar.v = true;
        mleVar3.v = true;
        mleVar2.v = true;
        mleVar4.v = true;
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
        tne tneVar;
        boolean z2;
        int i2;
        BlendMode blendMode;
        int i3 = Build.VERSION.SDK_INT;
        byte b = this.b;
        wle wleVar = this.w;
        if (i3 >= 29) {
            if (b == 0) {
                i2 = wleVar != null ? (int) wleVar.l : getThemedColor(yle.Ae);
            } else if (b == 1) {
                i2 = yle.C0(yle.Ae);
                long j = wleVar.l;
                int i4 = (int) j;
                if (i4 != 0) {
                    i2 = i4;
                }
            } else {
                if (this.G1 instanceof mxf) {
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
                    int C0 = yle.C0(yle.ze);
                    long j2 = wleVar.k;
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
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.I0, (Property<tne, Float>) View.ALPHA, z2 ? 1.0f : 0.0f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.I0, (Property<tne, Float>) View.SCALE_X, z2 ? 1.0f : 0.0f);
                    f = 1.0f;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.I0, (Property<tne, Float>) View.SCALE_Y, z2 ? 1.0f : 0.0f);
                    pwf pwfVar = this.O0[0];
                    Property property = View.TRANSLATION_X;
                    c2 = 5;
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(pwfVar, (Property<pwf, Float>) property, z2 ? nm.M(34.0f) : 0.0f);
                    i = 0;
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.O0[1], (Property<pwf, Float>) property, z2 ? -nm.M(34.0f) : 0.0f);
                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.O0[c], (Property<pwf, Float>) property, z2 ? nm.M(34.0f) : 0.0f);
                    Animator[] animatorArr = new Animator[6];
                    animatorArr[0] = ofFloat;
                    animatorArr[1] = ofFloat2;
                    animatorArr[c] = ofFloat3;
                    animatorArr[3] = ofFloat4;
                    animatorArr[4] = ofFloat5;
                    animatorArr[5] = ofFloat6;
                    animatorSet2.playTogether(animatorArr);
                    this.M0.setDuration(180L);
                    this.M0.addListener(new yne(this, b2));
                    this.M0.setInterpolator(i63.g);
                    this.M0.start();
                } else {
                    i = 0;
                    f = 1.0f;
                    c2 = 5;
                    this.I0.setAlpha(z2 ? 1.0f : 0.0f);
                    this.I0.setScaleX(z2 ? 1.0f : 0.0f);
                    this.I0.setScaleY(z2 ? 1.0f : 0.0f);
                    this.O0[0].setTranslationX(z2 ? nm.M(34.0f) : 0.0f);
                    this.O0[1].setTranslationX(z2 ? -nm.M(34.0f) : 0.0f);
                    this.O0[c].setTranslationX(z2 ? nm.M(34.0f) : 0.0f);
                }
                tneVar = this.J0;
                if (tneVar == null) {
                    int i6 = tneVar.getTag() != null ? 1 : i;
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
                            this.P0[0].setTranslationX(-nm.M(34.0f));
                            this.P0[1].setTranslationX(nm.M(34.0f));
                            return;
                        }
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.N0 = animatorSet4;
                        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.J0, (Property<tne, Float>) View.ALPHA, f);
                        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.J0, (Property<tne, Float>) View.SCALE_X, f);
                        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.J0, (Property<tne, Float>) View.SCALE_Y, f);
                        pwf pwfVar2 = this.P0[0];
                        Property property2 = View.TRANSLATION_X;
                        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(pwfVar2, (Property<pwf, Float>) property2, -nm.M(34.0f));
                        ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(this.P0[1], (Property<pwf, Float>) property2, nm.M(34.0f));
                        int i7 = c2;
                        Animator[] animatorArr2 = new Animator[i7];
                        animatorArr2[0] = ofFloat7;
                        animatorArr2[1] = ofFloat8;
                        animatorArr2[c] = ofFloat9;
                        animatorArr2[3] = ofFloat10;
                        animatorArr2[4] = ofFloat11;
                        animatorSet4.playTogether(animatorArr2);
                        this.N0.setDuration(180L);
                        this.N0.addListener(new yne(this, i7));
                        this.N0.setInterpolator(i63.g);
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
        tneVar = this.J0;
        if (tneVar == null) {
        }
    }

    public final void B1() {
        int childCount = this.U0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.U0.getChildAt(i);
            if (childAt instanceof cc8) {
                ((cc8) childAt).w(true);
            }
        }
    }

    @Override // zt3
    public final void H(boolean z) {
        x1();
    }

    @Override // zt3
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
        foe foeVar = this.C0;
        byte b = 3;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(foeVar, (Property<foe, Float>) View.SCALE_X, this.D1), ObjectAnimator.ofFloat(this.C0, (Property<foe, Float>) View.SCALE_Y, this.D1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(foeVar, (Property<foe, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.C0, (Property<foe, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.C0, (Property<foe, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.C0, (Property<foe, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.G0.setInterpolator(i63.g);
        this.G0.addListener(new yne(this, b));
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
        q4d q4dVar;
        File file2;
        String str;
        int i2;
        q4d q4dVar2;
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
        l2d c2;
        byte b = 2;
        if (this.O1 < 0) {
            ujd ujdVar = this.a2;
            if (ujdVar != null && ujdVar.level < b1()) {
                getMessagesController().I0().b(this.O1, this.a2, new jne(this, b));
                return;
            } else if (this.a2 == null) {
                return;
            }
        }
        if (!getUserConfig().p() && z) {
            showDialog(new dv8((e) this, 22, true));
            return;
        }
        xle xleVar = yle.I;
        String h = xleVar.h(null, this.K1);
        int i8 = 0;
        String h2 = this.K1 ? xleVar.h(null, false) : h;
        File e = qwf.e(h);
        Object obj3 = this.G1;
        if (obj3 instanceof q4d) {
            Bitmap bitmap = this.C1;
            if (bitmap != null) {
                try {
                    qwf.c(bitmap, Bitmap.CompressFormat.JPEG, e);
                } catch (Exception e2) {
                    ug4.g(e2, true);
                }
            } else {
                ImageReceiver imageReceiver = this.C0.getImageReceiver();
                if (imageReceiver.D() || imageReceiver.q0 != null) {
                    try {
                        qwf.c(imageReceiver.m(), Bitmap.CompressFormat.JPEG, e);
                    } catch (Exception e3) {
                        ug4.g(e3, true);
                    }
                }
                z2 = false;
                if (!z2) {
                    q4d q4dVar3 = (q4d) this.G1;
                    pg4.I(this.currentAccount);
                    try {
                        z2 = qwf.a(pg4.M(q4dVar3.document, null, true, true), e);
                    } catch (Exception e4) {
                        ug4.g(e4, true);
                        z2 = false;
                    }
                }
                j = 0;
            }
            z2 = true;
            if (!z2) {
            }
            j = 0;
        } else if (obj3 instanceof mxf) {
            q4d q4dVar4 = this.b1;
            if (q4dVar4 == null || q4dVar4.document == null) {
                j = 0;
            } else {
                try {
                    pg4.I(this.currentAccount);
                    j = 0;
                    try {
                        zwf.e(ep5.c(wwf.b(this.b1)), new cib(pg4.M(this.b1.document, null, true, true), (byte) 4));
                    } catch (Throwable th) {
                        th = th;
                        ug4.g(th, true);
                        z2 = true;
                        z3 = false;
                        i = 4;
                        if (this.K1) {
                        }
                        obj = this.G1;
                        int i9 = 45;
                        if (obj instanceof q4d) {
                        }
                        tle tleVar = new tle();
                        tleVar.a = h2;
                        tleVar.b = h;
                        tleVar.c = str;
                        tleVar.i = this.K1;
                        tleVar.j = this.J1;
                        tleVar.d = i8;
                        tleVar.e = i4;
                        tleVar.f = i3;
                        tleVar.g = i5;
                        tleVar.h = i2;
                        if (this.R1) {
                        }
                        tleVar.k = this.q1;
                        obj2 = this.G1;
                        if (obj2 instanceof mxf) {
                        }
                        j2 = this.O1;
                        tleVar.n = j2;
                        if (j2 != j) {
                        }
                        tleVar.o = z;
                        mk7.w1(this.currentAccount).Q4(file2, tleVar, str == null && this.O1 == j, 0L);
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
            if (obj3 instanceof nxf) {
                nxf nxfVar = (nxf) obj3;
                if (nxfVar.b != 0 || "t".equals(nxfVar.a)) {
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
                            File file3 = nxfVar.e;
                            file = file3 != null ? file3 : nxfVar.d;
                        } else {
                            Bitmap createBitmap = Bitmap.createBitmap((int) this.e2, this.H1.getHeight(), Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(createBitmap);
                            i = 4;
                            canvas.translate(-((this.c2 / this.b2) * (this.H1.getWidth() - createBitmap.getWidth())), 0.0f);
                            canvas.drawBitmap(this.H1, 0.0f, 0.0f, (Paint) null);
                            File file4 = new File(pg4.B(4), Utilities.b.nextInt() + ".jpg");
                            nxfVar.d = file4;
                            qwf.c(createBitmap, Bitmap.CompressFormat.JPEG, file4);
                            createBitmap.recycle();
                            file = nxfVar.d;
                        }
                        z3 = file.equals(e);
                        if (z3) {
                            z2 = true;
                        } else {
                            try {
                                z2 = qwf.a(file, e);
                            } catch (Exception e6) {
                                e = e6;
                                ug4.g(e, true);
                                z2 = false;
                                if (this.K1) {
                                }
                                obj = this.G1;
                                int i92 = 45;
                                if (obj instanceof q4d) {
                                }
                                tle tleVar2 = new tle();
                                tleVar2.a = h2;
                                tleVar2.b = h;
                                tleVar2.c = str;
                                tleVar2.i = this.K1;
                                tleVar2.j = this.J1;
                                tleVar2.d = i8;
                                tleVar2.e = i4;
                                tleVar2.f = i3;
                                tleVar2.g = i5;
                                tleVar2.h = i2;
                                if (this.R1) {
                                }
                                tleVar2.k = this.q1;
                                obj2 = this.G1;
                                if (obj2 instanceof mxf) {
                                }
                                j2 = this.O1;
                                tleVar2.n = j2;
                                if (j2 != j) {
                                }
                                tleVar2.o = z;
                                mk7.w1(this.currentAccount).Q4(file2, tleVar2, str == null && this.O1 == j, 0L);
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
                        ug4.g(e, true);
                        z2 = false;
                        if (this.K1) {
                        }
                        obj = this.G1;
                        int i922 = 45;
                        if (obj instanceof q4d) {
                        }
                        tle tleVar22 = new tle();
                        tleVar22.a = h2;
                        tleVar22.b = h;
                        tleVar22.c = str;
                        tleVar22.i = this.K1;
                        tleVar22.j = this.J1;
                        tleVar22.d = i8;
                        tleVar22.e = i4;
                        tleVar22.f = i3;
                        tleVar22.g = i5;
                        tleVar22.h = i2;
                        if (this.R1) {
                        }
                        tleVar22.k = this.q1;
                        obj2 = this.G1;
                        if (obj2 instanceof mxf) {
                        }
                        j2 = this.O1;
                        tleVar22.n = j2;
                        if (j2 != j) {
                        }
                        tleVar22.o = z;
                        mk7.w1(this.currentAccount).Q4(file2, tleVar22, str == null && this.O1 == j, 0L);
                        if (z5) {
                        }
                        z7 = z6;
                        if (z7) {
                        }
                    }
                }
            } else {
                i = 4;
                if (obj3 instanceof fw6) {
                    fw6 fw6Var = (fw6) obj3;
                    TLRPC.Photo photo = fw6Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize y = pg4.y(photo.sizes, this.M1, true, null, false);
                        pg4.I(this.currentAccount);
                        w = pg4.M(y, null, true, true);
                    } else {
                        w = zt5.w(fw6Var.C);
                    }
                    try {
                        z2 = qwf.a(w, e);
                    } catch (Exception e8) {
                        ug4.g(e8, true);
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
                    qwf.c(this.B1, Bitmap.CompressFormat.JPEG, qwf.e(h2));
                    z2 = true;
                } catch (Throwable th3) {
                    ug4.g(th3, true);
                    z2 = false;
                }
            }
            obj = this.G1;
            int i9222 = 45;
            if (obj instanceof q4d) {
                q4dVar = (q4d) obj;
                z4 = z3;
                str = q4dVar.slug;
                file2 = null;
                i3 = 0;
                f = 0.0f;
                i2 = 45;
                z5 = z2;
                i5 = 0;
                i4 = 0;
            } else if (obj instanceof mxf) {
                if ("d".equals(((mxf) obj).a)) {
                    i6 = 0;
                    i7 = 0;
                    str2 = "d";
                    f = 0.0f;
                    i4 = 0;
                } else {
                    q4d q4dVar5 = this.b1;
                    String str3 = q4dVar5 != null ? q4dVar5.slug : "c";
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
                q4dVar = null;
                file2 = null;
            } else {
                f = 0.0f;
                if (obj instanceof nxf) {
                    nxf nxfVar2 = (nxf) obj;
                    String str5 = nxfVar2.a;
                    z4 = z3;
                    file2 = nxfVar2.d;
                    str = str5;
                    i2 = 45;
                    q4dVar = null;
                } else {
                    if (obj instanceof fw6) {
                        fw6 fw6Var2 = (fw6) obj;
                        TLRPC.Photo photo2 = fw6Var2.K;
                        if (photo2 != null) {
                            q4dVar2 = null;
                            TLRPC.PhotoSize y2 = pg4.y(photo2.sizes, this.M1, true, null, false);
                            pg4.I(this.currentAccount);
                            w2 = pg4.M(y2, null, true, true);
                        } else {
                            q4dVar2 = null;
                            w2 = zt5.w(fw6Var2.C);
                        }
                        z4 = z3;
                        file2 = w2;
                        str = "";
                        q4dVar = q4dVar2;
                    } else {
                        z4 = z3;
                        q4dVar = null;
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
            tle tleVar222 = new tle();
            tleVar222.a = h2;
            tleVar222.b = h;
            tleVar222.c = str;
            tleVar222.i = this.K1;
            tleVar222.j = this.J1;
            tleVar222.d = i8;
            tleVar222.e = i4;
            tleVar222.f = i3;
            tleVar222.g = i5;
            tleVar222.h = i2;
            if (this.R1) {
                float f3 = this.s1;
                if (f3 >= f) {
                    tleVar222.k = f3;
                    obj2 = this.G1;
                    if (obj2 instanceof mxf) {
                        mxf mxfVar = (mxf) obj2;
                        String str6 = ("c".equals(str) || "t".equals(str) || "d".equals(str)) ? null : str;
                        float f4 = mxfVar.h;
                        if (f4 < f && !yle.I.o()) {
                            f4 *= -1.0f;
                        }
                        if (mxfVar.k != null && mxfVar.b == i8 && mxfVar.c == i4 && mxfVar.d == i3 && mxfVar.e == i5 && TextUtils.equals(mxfVar.a, str6) && mxfVar.f == i2 && (this.b1 == null || Math.abs(f4 - this.q1) < 0.001f)) {
                            m4d m4dVar = mxfVar.k;
                            tleVar222.l = m4dVar.id;
                            tleVar222.m = m4dVar.access_hash;
                        }
                    }
                    j2 = this.O1;
                    tleVar222.n = j2;
                    if (j2 != j && (c2 = getMessagesController().c2(this.O1)) != null) {
                        tleVar222.t = c2.wallpaper;
                    }
                    tleVar222.o = z;
                    mk7.w1(this.currentAccount).Q4(file2, tleVar222, str == null && this.O1 == j, 0L);
                    if (z5) {
                        z6 = true;
                    } else {
                        if (this.O1 != j) {
                            if (file2 == null || getMessagesController().P2 != tleVar222) {
                                z8 = false;
                                tg2.e(this.currentAccount).s(this.O1, null, tleVar222, this.v0, new sd((byte) 10));
                            } else {
                                q4dVar = new q4d();
                                o4d o4dVar = new o4d();
                                q4dVar.settings = o4dVar;
                                o4dVar.intensity = (int) (tleVar222.k * 100.0f);
                                o4dVar.blur = tleVar222.i;
                                o4dVar.motion = tleVar222.j;
                                q4dVar.uploadingImage = file2.getAbsolutePath();
                                Bitmap createBitmap2 = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                                Canvas canvas2 = new Canvas(createBitmap2);
                                float max = Math.max(50.0f / this.C0.getMeasuredWidth(), 50.0f / this.C0.getMeasuredHeight());
                                canvas2.scale(max, max);
                                int measuredHeight = this.C0.getMeasuredHeight();
                                int measuredWidth = this.C0.getMeasuredWidth();
                                foe foeVar = this.C0;
                                if (measuredHeight > measuredWidth) {
                                    f2 = f;
                                    canvas2.translate(f2, (-(foeVar.getMeasuredHeight() - this.C0.getMeasuredWidth())) / 2.0f);
                                } else {
                                    f2 = f;
                                    canvas2.translate((-(foeVar.getMeasuredWidth() - this.C0.getMeasuredHeight())) / 2.0f, f2);
                                }
                                float f5 = this.s1;
                                this.s1 = f2;
                                this.C0.draw(canvas2);
                                this.s1 = f5;
                                Utilities.blurBitmap(createBitmap2, 3);
                                q4dVar.stripedThumb = createBitmap2;
                                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                                oha.B(this.currentAccount);
                                tL_messageService.random_id = oha.D();
                                tL_messageService.dialog_id = this.O1;
                                tL_messageService.unread = true;
                                tL_messageService.out = true;
                                int i12 = getUserConfig().i();
                                tL_messageService.id = i12;
                                tL_messageService.local_id = i12;
                                bxb O0 = getMessagesController().O0(Long.valueOf(-this.O1));
                                if (qe2.T(O0)) {
                                    hlc hlcVar = new hlc();
                                    tL_messageService.from_id = hlcVar;
                                    hlcVar.channel_id = O0.id;
                                    hlc hlcVar2 = new hlc();
                                    tL_messageService.peer_id = hlcVar2;
                                    hlcVar2.channel_id = O0.id;
                                } else {
                                    llc llcVar = new llc();
                                    tL_messageService.from_id = llcVar;
                                    llcVar.user_id = getUserConfig().e();
                                    llc llcVar2 = new llc();
                                    tL_messageService.peer_id = llcVar2;
                                    llcVar2.user_id = this.O1;
                                }
                                tL_messageService.flags |= 256;
                                tL_messageService.date = getConnectionsManager().getCurrentTime();
                                qgc qgcVar = new qgc();
                                tL_messageService.action = qgcVar;
                                qgcVar.wallpaper = q4dVar;
                                qgcVar.for_both = z;
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(new dc7(this.currentAccount, tL_messageService, false, false));
                                new ArrayList().add(tL_messageService);
                                mk7.w1(this.currentAccount).E5(0, this.O1, arrayList);
                                if (this.O1 >= j) {
                                    l2d c22 = getMessagesController().c2(this.O1);
                                    if (c22 != null) {
                                        c22.wallpaper = q4dVar;
                                        ex7.f(this.currentAccount).k(ex7.G0, Long.valueOf(this.O1), c22);
                                    }
                                } else {
                                    dxb P0 = getMessagesController().P0(-this.O1);
                                    if (P0 != null) {
                                        P0.wallpaper = q4dVar;
                                        ex7 f6 = ex7.f(this.currentAccount);
                                        z8 = false;
                                        Object[] objArr = new Object[i];
                                        objArr[0] = P0;
                                        objArr[1] = 0;
                                        Boolean bool = Boolean.FALSE;
                                        objArr[2] = bool;
                                        objArr[3] = bool;
                                        f6.k(ex7.V, objArr);
                                    }
                                }
                                z8 = false;
                            }
                            this.i2 = true;
                            noe noeVar = this.N1;
                            if (noeVar != null) {
                                noeVar.a(q4dVar);
                            }
                            finishFragment();
                            z7 = z8;
                            if (z7) {
                                noe noeVar2 = this.N1;
                                if (noeVar2 != null) {
                                    noeVar2.a(q4dVar);
                                }
                                finishFragment();
                                return;
                            }
                            return;
                        }
                        yle.Z = getThemedColor(yle.Wc);
                        yle.I.v("t".equals(tleVar222.c) ? null : tleVar222);
                        z6 = true;
                        yle.t1(true);
                        if (!z4) {
                            zt5.z().N(Utilities.a(e.getAbsolutePath()) + "@100_100");
                        }
                    }
                    z7 = z6;
                    if (z7) {
                    }
                }
            }
            tleVar222.k = this.q1;
            obj2 = this.G1;
            if (obj2 instanceof mxf) {
            }
            j2 = this.O1;
            tleVar222.n = j2;
            if (j2 != j) {
                tleVar222.t = c2.wallpaper;
            }
            tleVar222.o = z;
            mk7.w1(this.currentAccount).Q4(file2, tleVar222, str == null && this.O1 == j, 0L);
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
        if (obj instanceof q4d) {
        }
        tle tleVar2222 = new tle();
        tleVar2222.a = h2;
        tleVar2222.b = h;
        tleVar2222.c = str;
        tleVar2222.i = this.K1;
        tleVar2222.j = this.J1;
        tleVar2222.d = i8;
        tleVar2222.e = i4;
        tleVar2222.f = i3;
        tleVar2222.g = i5;
        tleVar2222.h = i2;
        if (this.R1) {
        }
        tleVar2222.k = this.q1;
        obj2 = this.G1;
        if (obj2 instanceof mxf) {
        }
        j2 = this.O1;
        tleVar2222.n = j2;
        if (j2 != j) {
        }
        tleVar2222.o = z;
        mk7.w1(this.currentAccount).Q4(file2, tleVar2222, str == null && this.O1 == j, 0L);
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
        yle.o();
        ex7.e().n(this, ex7.I4);
        wle wleVar = this.w;
        if (b == 1) {
            if (this.l0) {
                wleVar.c = this.y;
                wleVar.d = this.H;
                wleVar.e = this.I;
                wleVar.f = this.J;
                wleVar.g = this.K;
                wleVar.h = this.L;
                wleVar.i = this.M;
                wleVar.j = this.N;
                wleVar.k = this.O;
                wleVar.l = this.P;
                wleVar.m = this.Q;
                wleVar.n = this.T;
                wleVar.o = this.S;
                wleVar.p = this.R;
            }
            yle.y1(this.j0, false, true, false, false, false);
        } else {
            if (wleVar != null) {
                yle.y1(this.j0, false, this.m0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).W(false, false);
            if (this.m0) {
                xle xleVar = this.j0;
                if (xleVar.b != null && yle.H.get(xleVar.k()) == null) {
                    new File(xleVar.b).delete();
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
        nm.p2(colorMatrix, 0.94f);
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
            wle wleVar = this.w;
            if (wleVar.c == this.y && wleVar.d == this.H && wleVar.e == this.I && wleVar.f == this.J && wleVar.g == this.K && wleVar.h == this.L && wleVar.i == this.M && wleVar.j == this.N && wleVar.k == this.O && wleVar.l == this.P && wleVar.m == this.Q && Math.abs(wleVar.p - this.R) <= 0.001f && wleVar.n == this.T) {
                String str = wleVar.o;
                q4d q4dVar = this.b1;
                if (str.equals(q4dVar != null ? q4dVar.slug : "")) {
                    if (this.b1 != null) {
                        if (wleVar.q == this.J1) {
                        }
                    }
                }
            }
            if (!z) {
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fj6.M0(2131745473, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131745474, null);
            alertDialog$Builder.j(fj6.M0(2131745475, null), new ine(this, (byte) 3));
            alertDialog$Builder.g(fj6.M0(2131747112, null), new ine(this, (byte) 4));
            showDialog(zeVar);
            return false;
        }
        return true;
    }

    public final void a1() {
        int themedColor;
        w62 w62Var = this.e;
        int i = 0;
        if (w62Var != null) {
            w62Var.J(getThemedColor(yle.A8));
            this.e.P(getThemedColor(yle.y8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(yle.X5)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        rne rneVar = this.H0;
        if (rneVar != null) {
            rneVar.invalidate();
        }
        if (this.u1 != null) {
            lr5 lr5Var = this.parentLayout;
            if (lr5Var == null || lr5Var.getBottomSheet() == null) {
                setNavigationBarColor(getThemedColor(yle.b5));
            } else {
                this.parentLayout.getBottomSheet().E(getThemedColor(yle.b5));
                if (this.b == 2 && this.O1 != 0) {
                    this.parentLayout.getBottomSheet().u0(-16777216);
                }
            }
        }
        if (this.O0 != null) {
            int i2 = 0;
            while (true) {
                pwf[] pwfVarArr = this.O0;
                if (i2 >= pwfVarArr.length) {
                    break;
                }
                pwf pwfVar = pwfVarArr[i2];
                if (pwfVar != null) {
                    pwfVar.invalidate();
                }
                i2++;
            }
        }
        if (this.P0 != null) {
            while (true) {
                pwf[] pwfVarArr2 = this.P0;
                if (i >= pwfVarArr2.length) {
                    break;
                }
                pwf pwfVar2 = pwfVarArr2[i];
                if (pwfVar2 != null) {
                    pwfVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.j2;
        if (textView != null) {
            ane.X(textView, yle.A6, this.a);
        }
        q qVar = this.a0;
        if (qVar != null) {
            qVar.invalidate();
        }
        ru4 ru4Var = this.u0;
        if (ru4Var != null) {
            ru4Var.updateColors();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.c5));
        hashSet.add(Integer.valueOf(yle.b5));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.Yb));
        hashSet.add(Integer.valueOf(yle.Zd));
        hashSet.add(Integer.valueOf(yle.dc));
        hashSet.add(Integer.valueOf(yle.Yd));
        hashSet.add(Integer.valueOf(yle.Qb));
        hashSet.add(Integer.valueOf(yle.Ld));
        hashSet.add(Integer.valueOf(yle.Ob));
        hashSet.add(Integer.valueOf(yle.Jd));
        hashSet.add(Integer.valueOf(yle.Lb));
        hashSet.add(Integer.valueOf(yle.Fd));
        hashSet.add(Integer.valueOf(yle.dd));
        hashSet.add(Integer.valueOf(yle.xb));
        hashSet.add(Integer.valueOf(yle.wb));
        hashSet.add(Integer.valueOf(yle.vb));
        hashSet.add(Integer.valueOf(yle.ub));
        hashSet.add(Integer.valueOf(yle.Qc));
        hashSet.add(Integer.valueOf(yle.Pc));
        hashSet.add(Integer.valueOf(yle.nb));
        hashSet.add(Integer.valueOf(yle.mb));
        hashSet.add(Integer.valueOf(yle.lb));
        hashSet.add(Integer.valueOf(yle.na));
        hashSet.add(Integer.valueOf(yle.Oc));
        hashSet.add(Integer.valueOf(yle.la));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.Ej));
        hashSet.add(Integer.valueOf(yle.Cj));
        hashSet.add(Integer.valueOf(yle.De));
        hashSet.add(Integer.valueOf(yle.Ee));
        hashSet.add(Integer.valueOf(yle.m8));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.v8));
    }

    public final int b1() {
        return qe2.U(this.currentAccount, -this.O1) ? getMessagesController().r4.y2.f() : getMessagesController().r4.q2.f();
    }

    public final ArrayList c1() {
        v20 v20Var = new v20(this, (byte) 22);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.o0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.m8));
        arrayList.add(new cne(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.w8));
        arrayList.add(new cne(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.x8));
        arrayList.add(new cne(this.x0, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, yle.A8));
        arrayList.add(new cne(this.x0, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, yle.y8));
        q qVar = this.a0;
        if (qVar != null) {
            r7 r7Var = qVar.M;
            EditTextBoldCursor[] editTextBoldCursorArr = qVar.I;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new cne(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.F6));
                arrayList.add(new cne(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.e6));
                arrayList.add(new cne(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.f6));
            }
            arrayList.add(new cne(qVar.J, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.C5));
            if (r7Var != null) {
                v20 v20Var2 = new v20(qVar, (byte) 5);
                arrayList.add(new cne(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var2, yle.A6));
                arrayList.add(new cne(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var2, yle.y8));
                arrayList.add(new cne(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var2, yle.z8));
                arrayList.add(new cne(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var2, yle.A8));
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
            mle mleVar = this.W;
            mle mleVar2 = this.Y;
            arrayList.add(new cne(this.z0, 0, new Class[]{pd2.class}, (Paint) null, new Drawable[]{mleVar, mleVar2}, (bne) null, yle.ob));
            arrayList.add(new cne(this.z0, 0, new Class[]{pd2.class}, (Paint) null, new Drawable[]{mleVar, mleVar2}, (bne) null, yle.pb));
            arrayList.add(new cne(this.z0, 0, new Class[]{pd2.class}, (Paint) null, new Drawable[]{mleVar, mleVar2}, (bne) null, yle.qb));
            arrayList.add(new cne(this.z0, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Hd));
            arrayList.add(new cne(this.z0, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Nb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((cne) arrayList.get(i6)).n = this.a;
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (r7.pattern == false) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0f9d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0e08  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0744  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x082f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x08b0  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x08f8  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0908 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x08c9  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0910 A[EDGE_INSN: B:245:0x0910->B:246:0x0910 BREAK  A[LOOP:2: B:195:0x082b->B:222:0x0908], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0914  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0a3a  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0d9a  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0da4  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0a47  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0a37  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0827  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01a4 A[LOOP:0: B:44:0x01a0->B:46:0x01a4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01cf A[EDGE_INSN: B:47:0x01cf->B:48:0x01cf BREAK  A[LOOP:0: B:44:0x01a0->B:46:0x01a4], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0e05  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0e45  */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v21 */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        boolean z;
        lr5 lr5Var;
        final byte b;
        byte b2;
        int i;
        foe[] foeVarArr;
        boolean z2;
        int i2;
        String str;
        float f;
        int i3;
        int i4;
        Object obj;
        int i5;
        byte b3;
        int i6;
        final int i7;
        vne vneVar;
        byte b4;
        Rect rect;
        final int i8;
        FrameLayout.LayoutParams e;
        float f2;
        float f3;
        ViewGroup[] viewGroupArr;
        ?? r15;
        final byte b5;
        lr5 lr5Var2;
        int i9;
        this.W.p = getResourceProvider();
        this.X.p = getResourceProvider();
        this.Y.p = getResourceProvider();
        this.Z.p = getResourceProvider();
        byte b6 = 1;
        this.hasOwnBackground = true;
        hoe hoeVar = this.u1;
        byte b7 = 0;
        boolean z3 = (hoeVar == null || this.O1 == 0) ? false : true;
        this.Q1 = z3;
        if (z3) {
            Object obj2 = this.G1;
            if (!(obj2 instanceof nxf)) {
                if (obj2 instanceof q4d) {
                    q4d q4dVar = (q4d) obj2;
                    if (q4dVar.document != null) {
                    }
                }
            }
            z = true;
            this.R1 = z;
            if (z) {
                this.t1 = hoeVar.a() ? 1.0f : 0.0f;
            }
            lr5Var = this.parentLayout;
            if (lr5Var != null && ((ActionBarLayout) lr5Var).y()) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.r0 = new FrameLayout(context);
            b = 3;
            if (this.R1 && apa.Q < 3) {
                nm.i3(new gne(this, b), 2000L);
            }
            this.actionBar.y().a(0, R.drawable.outline_header_search).N().L(new coe()).setSearchFieldHint(fj6.L0(2131745365));
            this.actionBar.setBackButtonDrawable(new r97());
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitle(fj6.L0(2131743587));
            c3b c3bVar = new c3b((byte) 7, context, this);
            this.r0 = c3bVar;
            ane.h(yle.X5, getResourceProvider(), c3bVar);
            this.r0.addView(this.actionBar, euh.c(-2.0f, -1));
            ch9 ch9Var = new ch9(context);
            this.s0 = ch9Var;
            ch9Var.setVerticalScrollBarEnabled(true);
            this.s0.setItemAnimator(null);
            this.s0.setLayoutAnimation(null);
            this.s0.setLayoutManager(new xb6(1, false));
            final byte b8 = 2;
            this.s0.setVerticalScrollbarPosition(!fj6.a0 ? 1 : 2);
            ch9 ch9Var2 = this.s0;
            b2 = this.b;
            ch9Var2.setPadding(0, 0, 0, nm.M(b2 == 0 ? 12.0f : 0.0f));
            this.s0.setOnItemClickListener(new l5(b7));
            this.r0.addView(this.s0, euh.e(-1, -1, 51));
            ru4 ru4Var = new ru4(context, this.resourceProvider);
            this.u0 = ru4Var;
            ru4Var.setImageResource(R.drawable.floating_pencil);
            this.r0.addView(this.u0, ru4.b());
            n82 n82Var = new n82(context);
            this.t0 = n82Var;
            this.s0.setAdapter(n82Var);
            final byte b9 = 4;
            this.y0 = new k7(b9, context, this);
            this.A0 = new loe(this, context);
            this.x0 = createActionBar(context);
            if (nm.S1()) {
                this.x0.setOccupyStatusBar(false);
            }
            this.x0.setBackButtonDrawable(new ff0(false));
            this.x0.setActionBarMenuOnItemClick(new sv8(this, (byte) 23));
            i = 0;
            while (true) {
                foeVarArr = this.B0;
                if (i < 2) {
                    break;
                }
                foeVarArr[i] = new foe(this, (Activity) getContext());
                this.y0.addView(foeVarArr[i], euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                i++;
            }
            foe foeVar = foeVarArr[0];
            this.C0 = foeVar;
            foeVar.setVisibility(0);
            foeVarArr[1].setVisibility(8);
            if (b2 == 2) {
                this.C0.getImageReceiver().k1 = new ine(this, b7);
            }
            z2 = this.A0.e;
            xle xleVar = this.j0;
            if (!z2) {
                this.x0.setTitle("Telegram Beta Chat");
                this.x0.setSubtitle(fj6.G(505, "Members", new Object[0]));
            } else if (b2 == 2) {
                long j = this.O1;
                a aVar = this.x0;
                if (j != 0) {
                    aVar.setTitle(fj6.L0(2131742263));
                } else {
                    aVar.setTitle(fj6.L0(2131753695));
                }
                r6 y = this.x0.y();
                Object obj3 = this.G1;
                if ((obj3 instanceof nxf) && ((nxf) obj3).e != null) {
                    y.a(7, R.drawable.msg_header_draw);
                }
                if (this.O1 == 0) {
                    boolean z4 = z21.a;
                    Object obj4 = this.G1;
                    if (((obj4 instanceof mxf) && !"d".equals(((mxf) obj4).a)) || (this.G1 instanceof q4d)) {
                        y.a(5, R.drawable.msg_header_share);
                    }
                }
                if (this.O1 != 0 && this.Q1) {
                    ic9 ic9Var = new ic9(R.raw.sun, nm.M(28.0f), nm.M(28.0f), true, null);
                    this.S1 = ic9Var;
                    this.T1 = y.c(6, ic9Var);
                    this.S1.h = true;
                    hoe hoeVar2 = this.u1;
                    if (hoeVar2 == null || hoeVar2.a()) {
                        this.S1.I(35);
                        this.S1.L(36);
                    } else {
                        this.S1.L(0);
                        this.S1.I(0);
                    }
                    this.S1.d0 = true;
                    int t0 = yle.t0(yle.D9);
                    this.S1.M(t0, "Sunny");
                    this.S1.M(t0, "Path 6");
                    this.S1.M(t0, "Path");
                    this.S1.M(t0, "Path 5");
                    this.S1.j();
                }
            } else if (b2 == 1) {
                r6 y2 = this.x0.y();
                this.f = y2.d(4, fj6.L0(2131745475));
                w62 w62Var = new w62(this, context, y2);
                this.e = w62Var;
                w62Var.setSubMenuOpenSide(1);
                this.e.g(2, fj6.L0(2131751939));
                this.e.g(1, fj6.L0(2131751938));
                this.e.g(3, fj6.L0(2131751937));
                w62 w62Var2 = this.e;
                w62Var2.V = false;
                w62Var2.setForceSmoothKeyboard(true);
                this.x0.addView(this.e, euh.d(-2, -1.0f, 51, nm.S1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
                this.e.setOnClickListener(new View.OnClickListener(this) { // from class: hne
                    public final /* synthetic */ ooe b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b10 = b8;
                        ooe ooeVar = this.b;
                        switch (b10) {
                            case 0:
                                ooeVar.X0(false);
                                break;
                            case 1:
                                ooeVar.h1();
                                break;
                            case 2:
                                ooeVar.e.V(null, null);
                                break;
                            case 3:
                                ooeVar.W0(false);
                                break;
                            default:
                                ooeVar.W0(true);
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
                int i10 = yle.u8;
                ane.X(textView2, i10, getResourceProvider());
                this.h.setTypeface(nm.o());
                this.h.setText(fj6.L0(2131751938));
                Drawable mutate = context.getResources().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                ane.x(this.h, mutate, i10, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                this.h.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
                this.h.setCompoundDrawablePadding(nm.M(4.0f));
                this.h.setPadding(0, 0, nm.M(10.0f), 0);
                this.e.addView(this.h, euh.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 1.0f));
            } else {
                TLRPC.TL_theme tL_theme = xleVar.J;
                String l = tL_theme != null ? tL_theme.title : xleVar.l();
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf >= 0) {
                    l = l.substring(0, lastIndexOf);
                }
                this.x0.setTitle(l);
                TLRPC.TL_theme tL_theme2 = xleVar.J;
                if (tL_theme2 == null || (i2 = tL_theme2.installs_count) <= 0) {
                    this.x0.setSubtitle(fj6.w((System.currentTimeMillis() / 1000) - 3600, null));
                } else {
                    this.x0.setSubtitle(fj6.G(i2, "ThemeInstallCount", new Object[0]));
                }
            }
            this.z0 = new pne(this, context);
            qne qneVar = new qne(this);
            qneVar.C = false;
            this.z0.setItemAnimator(qneVar);
            this.z0.setVerticalScrollBarEnabled(true);
            this.z0.setOverScrollMode(2);
            pne pneVar = this.z0;
            if (b2 != 2) {
                str = "d";
                pneVar.setPadding(0, nm.M(4.0f), 0, (nm.M(72 + ((this.P1 || this.O1 <= 0) ? 0 : 58)) - 12) + (e1() ? nm.n : 0));
            } else {
                str = "d";
                if (b2 == 1) {
                    pneVar.setPadding(0, nm.M(4.0f), 0, nm.M(16.0f));
                } else {
                    pneVar.setPadding(0, nm.M(4.0f), 0, nm.M(4.0f));
                }
            }
            this.z0.setClipToPadding(false);
            this.z0.setLayoutManager(new xb6(1, true));
            this.z0.setVerticalScrollbarPosition(!fj6.a0 ? 1 : 2);
            k7 k7Var = this.y0;
            pne pneVar2 = this.z0;
            if (b2 != 1) {
                k7Var.addView(pneVar2, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 273.0f));
                this.z0.setOnItemClickListener(new ine(this, b6));
                f = 16.0f;
                i3 = -1;
            } else {
                f = 16.0f;
                i3 = -1;
                k7Var.addView(pneVar2, euh.e(-1, -1, 51));
            }
            this.z0.setOnScrollListener(new aua(this, (byte) 10));
            this.y0.addView(this.x0, euh.c(-2.0f, i3));
            dxf dxfVar = new dxf(context);
            this.A1 = dxfVar;
            dxfVar.n = new ine(this, b8);
            wle wleVar = this.w;
            if (b2 != 1 || b2 == 2) {
                if (b2 != 2) {
                    rne rneVar = new rne(this, context, e1());
                    this.H0 = rneVar;
                    rneVar.setWillNotDraw(false);
                    i4 = 2;
                    this.H0.setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(12.0f) + (e1() ? nm.n : 0));
                    this.y0.addView(this.H0, euh.e(-1, 0, 81));
                    goe goeVar = new goe(this, context);
                    this.E1 = goeVar;
                    u0i.b(goeVar, 0.033f, 1.2f);
                    v1(false);
                    this.E1.setOnClickListener(new View.OnClickListener(this) { // from class: hne
                        public final /* synthetic */ ooe b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b10 = b;
                            ooe ooeVar = this.b;
                            switch (b10) {
                                case 0:
                                    ooeVar.X0(false);
                                    break;
                                case 1:
                                    ooeVar.h1();
                                    break;
                                case 2:
                                    ooeVar.e.V(null, null);
                                    break;
                                case 3:
                                    ooeVar.W0(false);
                                    break;
                                default:
                                    ooeVar.W0(true);
                                    break;
                            }
                        }
                    });
                    if (this.O1 <= 0 || this.P1 || this.v0 != null) {
                        this.H0.addView(this.E1, euh.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    } else {
                        goe goeVar2 = new goe(this, context);
                        this.F1 = goeVar2;
                        u0i.b(goeVar2, 0.033f, 1.2f);
                        k2d b22 = getMessagesController().b2(Long.valueOf(this.O1));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
                        if (!getUserConfig().p()) {
                            spannableStringBuilder.append((CharSequence) "l ");
                            spannableStringBuilder.setSpan(new to2(R.drawable.msg_mini_lock3), 0, 1, 33);
                        }
                        spannableStringBuilder.append((CharSequence) fj6.Z(2131754164, faf.r(b22)));
                        this.F1.c(spannableStringBuilder);
                        try {
                            goe goeVar3 = this.F1;
                            goeVar3.c(oz3.l(goeVar3.a(), this.F1.a.g(), false));
                        } catch (Exception unused) {
                        }
                        this.F1.setOnClickListener(new View.OnClickListener(this) { // from class: hne
                            public final /* synthetic */ ooe b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b10 = b9;
                                ooe ooeVar = this.b;
                                switch (b10) {
                                    case 0:
                                        ooeVar.X0(false);
                                        break;
                                    case 1:
                                        ooeVar.h1();
                                        break;
                                    case 2:
                                        ooeVar.e.V(null, null);
                                        break;
                                    case 3:
                                        ooeVar.W0(false);
                                        break;
                                    default:
                                        ooeVar.W0(true);
                                        break;
                                }
                            }
                        });
                        this.H0.addView(this.E1, euh.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 58.0f));
                        this.H0.addView(this.F1, euh.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    }
                    if (this.R1) {
                        lj8 lj8Var = new lj8(this, (Activity) getContext());
                        this.V1 = lj8Var;
                        lj8Var.setPadding(nm.M(f), nm.M(f), nm.M(f), nm.M(f));
                        this.y0.addView(this.V1, euh.e(ex7.y3, 76, 49));
                        sne sneVar = new sne(getContext(), 3);
                        this.W1 = sneVar;
                        sneVar.c(this.s1);
                        this.W1.b();
                        sne sneVar2 = this.W1;
                        sneVar2.h = new jne(this, b7);
                        this.V1.addView(sneVar2);
                        hoe hoeVar3 = this.u1;
                        if (hoeVar3 != null) {
                            this.W1.setVisibility(hoeVar3.a() ? 0 : 8);
                            this.W1.setAlpha(this.u1.a() ? 1.0f : 0.0f);
                            this.W1.c(this.u1.a() ? this.s1 : 0.0f);
                        }
                    }
                } else {
                    i4 = 2;
                }
                Rect rect2 = new Rect();
                Drawable e2 = h50.e(context, R.drawable.sheet_shadow_round);
                this.r = e2;
                e2.getPadding(rect2);
                Drawable drawable = this.r;
                int themedColor = getThemedColor(yle.X5);
                this.s = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                y69.o(new TextPaint(1), nm.M(14.0f));
                obj = this.G1;
                if (b2 != 1 || (obj instanceof mxf)) {
                    if ((obj instanceof mxf) || !str.equals(((mxf) obj).a)) {
                        i5 = 3;
                        String[] strArr = new String[i5];
                        int[] iArr = new int[i5];
                        this.O0 = new pwf[i5];
                        if (i5 != 0) {
                            this.D0 = new FrameLayout(context);
                            if (b2 == 1 || (this.G1 instanceof mxf)) {
                                strArr[0] = fj6.L0(2131753699);
                                strArr[1] = fj6.L0(2131753696);
                                strArr[i4] = fj6.L0(2131753697);
                            } else {
                                strArr[0] = fj6.L0(2131753704);
                                strArr[1] = fj6.L0(2131753697);
                            }
                            int i11 = 0;
                            i6 = 0;
                            while (i11 < i5) {
                                byte b10 = b6;
                                int i12 = i11;
                                int ceil = (int) Math.ceil(r9.measureText(strArr[i11]));
                                iArr[i12] = ceil;
                                i6 = Math.max(i6, ceil);
                                i11 = i12 + 1;
                                b6 = b10;
                            }
                            b3 = b6;
                            tne tneVar = new tne(this, context, (byte) 0);
                            this.I0 = tneVar;
                            tneVar.setWillNotDraw(false);
                            this.I0.setVisibility(this.g1 != 0 ? 0 : 4);
                            this.I0.setScaleX(this.g1 != 0 ? 1.0f : 0.1f);
                            this.I0.setScaleY(this.g1 != 0 ? 1.0f : 0.1f);
                            this.I0.setAlpha(this.g1 != 0 ? 1.0f : 0.0f);
                            this.I0.setTag(this.g1 != 0 ? Integer.valueOf(b3) : null);
                            this.D0.addView(this.I0, euh.e(48, 48, 17));
                            this.I0.setOnClickListener(new une(this, (byte) 0));
                            ImageView imageView = new ImageView(context);
                            this.K0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.K0.setImageResource(R.drawable.bg_rotate_large);
                            this.I0.addView(this.K0, euh.e(-2, -2, 17));
                        } else {
                            b3 = 1;
                            i6 = 0;
                        }
                        i7 = 0;
                        while (true) {
                            vneVar = this.a;
                            if (i7 >= i5) {
                                break;
                            }
                            this.O0[i7] = new pwf(context, ((b2 == b3 || (this.G1 instanceof mxf)) && i7 == 0) ? false : true, this.C0, vneVar);
                            this.O0[i7].setBackgroundColor(this.e1);
                            pwf pwfVar = this.O0[i7];
                            String str2 = strArr[i7];
                            int i13 = iArr[i7];
                            pwfVar.h = str2;
                            pwfVar.n = i13;
                            pwfVar.r = i6;
                            int i14 = 1;
                            if (b2 != 1) {
                                if (this.G1 instanceof mxf) {
                                    i14 = 1;
                                } else {
                                    pwfVar.a(i7 == 0 ? this.K1 : this.J1, false);
                                    int M = nm.M(56.0f) + i6;
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, -2);
                                    layoutParams.gravity = 17;
                                    if (i5 != 3) {
                                        if (i7 == 0 || i7 == 2) {
                                            layoutParams.leftMargin = nm.M(10.0f) + (M / 2);
                                        } else {
                                            layoutParams.rightMargin = nm.M(10.0f) + (M / 2);
                                        }
                                    } else if (i7 == 1) {
                                        layoutParams.leftMargin = nm.M(10.0f) + (M / 2);
                                    } else {
                                        layoutParams.rightMargin = nm.M(10.0f) + (M / 2);
                                    }
                                    this.D0.addView(this.O0[i7], layoutParams);
                                    final pwf pwfVar2 = this.O0[i7];
                                    final byte b11 = 0;
                                    pwfVar2.setOnClickListener(new View.OnClickListener(this) { // from class: kne
                                        public final /* synthetic */ ooe b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b12 = b11;
                                            pwf pwfVar3 = pwfVar2;
                                            int i15 = i7;
                                            ooe ooeVar = this.b;
                                            switch (b12) {
                                                case 0:
                                                    byte b13 = ooeVar.b;
                                                    FrameLayout[] frameLayoutArr = ooeVar.Q0;
                                                    if (ooeVar.D0.getAlpha() == 1.0f && ooeVar.w1 == null) {
                                                        if ((b13 != 1 && !(ooeVar.G1 instanceof mxf)) || i15 != 2) {
                                                            if (i15 != 1 || (b13 != 1 && !(ooeVar.G1 instanceof mxf))) {
                                                                if (!(ooeVar.G1 instanceof mxf)) {
                                                                    if (b13 != 1) {
                                                                        pwfVar3.a(!pwfVar3.w, true);
                                                                        boolean z5 = pwfVar3.w;
                                                                        if (i15 != 0) {
                                                                            ooeVar.J1 = z5;
                                                                            ooeVar.A1.b(z5);
                                                                            ooeVar.V0();
                                                                            break;
                                                                        } else {
                                                                            ooeVar.K1 = z5;
                                                                            if (z5) {
                                                                                ooeVar.C0.getImageReceiver().Y0 = true;
                                                                            }
                                                                            ooeVar.w1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    ooeVar.t1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (ooeVar.O0[1].w) {
                                                                    ooeVar.d1 = ooeVar.b1;
                                                                    ooeVar.C0.setImageDrawable(null);
                                                                    ooeVar.b1 = null;
                                                                    ooeVar.J1 = false;
                                                                    ooeVar.x1();
                                                                    ooeVar.V0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b13 == 1) {
                                                                            ooeVar.t1(0, true, true);
                                                                        } else {
                                                                            ooeVar.t1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    ooeVar.m1(ooeVar.d1 != null ? -1 : 0);
                                                                    if (b13 == 1) {
                                                                        ooeVar.t1(1, true, true);
                                                                    } else {
                                                                        ooeVar.t1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                ooeVar.O0[1].a(ooeVar.b1 != null, true);
                                                                ooeVar.B1();
                                                                ooeVar.U0.n1();
                                                                ooeVar.z1();
                                                                break;
                                                            }
                                                        } else {
                                                            pwfVar3.a(!pwfVar3.w, true);
                                                            boolean z6 = pwfVar3.w;
                                                            ooeVar.J1 = z6;
                                                            ooeVar.A1.b(z6);
                                                            ooeVar.V0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (ooeVar.E0.getAlpha() == 1.0f && i15 == 0) {
                                                        pwfVar3.a(!pwfVar3.w, true);
                                                        ooeVar.w.i = pwfVar3.w;
                                                        yle.s1(true, true);
                                                        ooeVar.z0.n1();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    if (i7 != 2) {
                                        this.O0[i7].setAlpha(0.0f);
                                        this.O0[i7].setVisibility(4);
                                    }
                                    i7++;
                                    i4 = 2;
                                    b3 = 1;
                                }
                            }
                            if (i7 == i14) {
                                pwfVar.a((this.b1 == null && (wleVar == null || TextUtils.isEmpty(wleVar.o))) ? false : true, false);
                            } else if (i7 == i4) {
                                pwfVar.a(this.J1, false);
                            }
                            int M2 = nm.M(56.0f) + i6;
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(M2, -2);
                            layoutParams2.gravity = 17;
                            if (i5 != 3) {
                            }
                            this.D0.addView(this.O0[i7], layoutParams2);
                            final pwf pwfVar22 = this.O0[i7];
                            final byte b112 = 0;
                            pwfVar22.setOnClickListener(new View.OnClickListener(this) { // from class: kne
                                public final /* synthetic */ ooe b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b12 = b112;
                                    pwf pwfVar3 = pwfVar22;
                                    int i15 = i7;
                                    ooe ooeVar = this.b;
                                    switch (b12) {
                                        case 0:
                                            byte b13 = ooeVar.b;
                                            FrameLayout[] frameLayoutArr = ooeVar.Q0;
                                            if (ooeVar.D0.getAlpha() == 1.0f && ooeVar.w1 == null) {
                                                if ((b13 != 1 && !(ooeVar.G1 instanceof mxf)) || i15 != 2) {
                                                    if (i15 != 1 || (b13 != 1 && !(ooeVar.G1 instanceof mxf))) {
                                                        if (!(ooeVar.G1 instanceof mxf)) {
                                                            if (b13 != 1) {
                                                                pwfVar3.a(!pwfVar3.w, true);
                                                                boolean z5 = pwfVar3.w;
                                                                if (i15 != 0) {
                                                                    ooeVar.J1 = z5;
                                                                    ooeVar.A1.b(z5);
                                                                    ooeVar.V0();
                                                                    break;
                                                                } else {
                                                                    ooeVar.K1 = z5;
                                                                    if (z5) {
                                                                        ooeVar.C0.getImageReceiver().Y0 = true;
                                                                    }
                                                                    ooeVar.w1();
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            ooeVar.t1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                            break;
                                                        }
                                                    } else {
                                                        if (ooeVar.O0[1].w) {
                                                            ooeVar.d1 = ooeVar.b1;
                                                            ooeVar.C0.setImageDrawable(null);
                                                            ooeVar.b1 = null;
                                                            ooeVar.J1 = false;
                                                            ooeVar.x1();
                                                            ooeVar.V0();
                                                            if (frameLayoutArr[1].getVisibility() == 0) {
                                                                if (b13 == 1) {
                                                                    ooeVar.t1(0, true, true);
                                                                } else {
                                                                    ooeVar.t1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                                }
                                                            }
                                                        } else {
                                                            ooeVar.m1(ooeVar.d1 != null ? -1 : 0);
                                                            if (b13 == 1) {
                                                                ooeVar.t1(1, true, true);
                                                            } else {
                                                                ooeVar.t1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                            }
                                                        }
                                                        ooeVar.O0[1].a(ooeVar.b1 != null, true);
                                                        ooeVar.B1();
                                                        ooeVar.U0.n1();
                                                        ooeVar.z1();
                                                        break;
                                                    }
                                                } else {
                                                    pwfVar3.a(!pwfVar3.w, true);
                                                    boolean z6 = pwfVar3.w;
                                                    ooeVar.J1 = z6;
                                                    ooeVar.A1.b(z6);
                                                    ooeVar.V0();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (ooeVar.E0.getAlpha() == 1.0f && i15 == 0) {
                                                pwfVar3.a(!pwfVar3.w, true);
                                                ooeVar.w.i = pwfVar3.w;
                                                yle.s1(true, true);
                                                ooeVar.z0.n1();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            if (i7 != 2) {
                            }
                            i7++;
                            i4 = 2;
                            b3 = 1;
                        }
                        b4 = b3;
                        if (b2 == b4) {
                            int[] iArr2 = new int[2];
                            this.P0 = new pwf[2];
                            this.E0 = new FrameLayout(context);
                            String[] strArr2 = {fj6.L0(2131753706), fj6.L0(2131753699)};
                            int i15 = 0;
                            int i16 = 0;
                            for (int i17 = 2; i15 < i17; i17 = 2) {
                                int ceil2 = (int) Math.ceil(r9.measureText(strArr2[i15]));
                                iArr2[i15] = ceil2;
                                i16 = Math.max(i16, ceil2);
                                i15++;
                                rect2 = rect2;
                            }
                            rect = rect2;
                            if (wleVar != null) {
                                tne tneVar2 = new tne(this, context, (byte) 1);
                                this.J0 = tneVar2;
                                tneVar2.setWillNotDraw(false);
                                this.J0.setVisibility(wleVar.f != 0 ? 0 : 4);
                                this.J0.setScaleX(wleVar.f != 0 ? 1.0f : 0.1f);
                                this.J0.setScaleY(wleVar.f != 0 ? 1.0f : 0.1f);
                                this.J0.setAlpha(wleVar.f != 0 ? 1.0f : 0.0f);
                                this.E0.addView(this.J0, euh.e(48, 48, 17));
                                this.J0.setOnClickListener(new une(this, (byte) 1));
                                ImageView imageView2 = new ImageView(context);
                                this.L0 = imageView2;
                                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                                this.L0.setImageResource(R.drawable.bg_rotate_large);
                                this.J0.addView(this.L0, euh.e(-2, -2, 17));
                                final int i18 = 0;
                                while (i18 < 2) {
                                    this.P0[i18] = new pwf(context, i18 == 0, this.C0, vneVar);
                                    pwf pwfVar3 = this.P0[i18];
                                    String str3 = strArr2[i18];
                                    int i19 = iArr2[i18];
                                    pwfVar3.h = str3;
                                    pwfVar3.n = i19;
                                    pwfVar3.r = i16;
                                    if (i18 == 0) {
                                        pwfVar3.a(wleVar.i, false);
                                    }
                                    int M3 = nm.M(56.0f) + i16;
                                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(M3, -2);
                                    layoutParams3.gravity = 17;
                                    if (i18 == 1) {
                                        layoutParams3.leftMargin = nm.M(10.0f) + (M3 / 2);
                                    } else {
                                        layoutParams3.rightMargin = nm.M(10.0f) + (M3 / 2);
                                    }
                                    this.E0.addView(this.P0[i18], layoutParams3);
                                    final pwf pwfVar4 = this.P0[i18];
                                    final byte b12 = 1;
                                    pwfVar4.setOnClickListener(new View.OnClickListener(this) { // from class: kne
                                        public final /* synthetic */ ooe b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b122 = b12;
                                            pwf pwfVar32 = pwfVar4;
                                            int i152 = i18;
                                            ooe ooeVar = this.b;
                                            switch (b122) {
                                                case 0:
                                                    byte b13 = ooeVar.b;
                                                    FrameLayout[] frameLayoutArr = ooeVar.Q0;
                                                    if (ooeVar.D0.getAlpha() == 1.0f && ooeVar.w1 == null) {
                                                        if ((b13 != 1 && !(ooeVar.G1 instanceof mxf)) || i152 != 2) {
                                                            if (i152 != 1 || (b13 != 1 && !(ooeVar.G1 instanceof mxf))) {
                                                                if (!(ooeVar.G1 instanceof mxf)) {
                                                                    if (b13 != 1) {
                                                                        pwfVar32.a(!pwfVar32.w, true);
                                                                        boolean z5 = pwfVar32.w;
                                                                        if (i152 != 0) {
                                                                            ooeVar.J1 = z5;
                                                                            ooeVar.A1.b(z5);
                                                                            ooeVar.V0();
                                                                            break;
                                                                        } else {
                                                                            ooeVar.K1 = z5;
                                                                            if (z5) {
                                                                                ooeVar.C0.getImageReceiver().Y0 = true;
                                                                            }
                                                                            ooeVar.w1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    ooeVar.t1(i152, frameLayoutArr[i152].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (ooeVar.O0[1].w) {
                                                                    ooeVar.d1 = ooeVar.b1;
                                                                    ooeVar.C0.setImageDrawable(null);
                                                                    ooeVar.b1 = null;
                                                                    ooeVar.J1 = false;
                                                                    ooeVar.x1();
                                                                    ooeVar.V0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b13 == 1) {
                                                                            ooeVar.t1(0, true, true);
                                                                        } else {
                                                                            ooeVar.t1(i152, frameLayoutArr[i152].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    ooeVar.m1(ooeVar.d1 != null ? -1 : 0);
                                                                    if (b13 == 1) {
                                                                        ooeVar.t1(1, true, true);
                                                                    } else {
                                                                        ooeVar.t1(i152, frameLayoutArr[i152].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                ooeVar.O0[1].a(ooeVar.b1 != null, true);
                                                                ooeVar.B1();
                                                                ooeVar.U0.n1();
                                                                ooeVar.z1();
                                                                break;
                                                            }
                                                        } else {
                                                            pwfVar32.a(!pwfVar32.w, true);
                                                            boolean z6 = pwfVar32.w;
                                                            ooeVar.J1 = z6;
                                                            ooeVar.A1.b(z6);
                                                            ooeVar.V0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (ooeVar.E0.getAlpha() == 1.0f && i152 == 0) {
                                                        pwfVar32.a(!pwfVar32.w, true);
                                                        ooeVar.w.i = pwfVar32.w;
                                                        yle.s1(true, true);
                                                        ooeVar.z0.n1();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    i18++;
                                }
                            }
                            b4 = 1;
                        } else {
                            rect = rect2;
                        }
                        if (b2 != b4 || (this.G1 instanceof mxf)) {
                            this.K1 = false;
                            i8 = 0;
                            while (i8 < 2) {
                                wne wneVar = new wne(this, context, i8, rect);
                                ViewGroup[] viewGroupArr2 = this.Q0;
                                viewGroupArr2[i8] = wneVar;
                                if (i8 == 1 || b2 == 2) {
                                    wneVar.setVisibility(4);
                                }
                                viewGroupArr2[i8].setWillNotDraw(false);
                                int i20 = ex7.v4;
                                int i21 = ex7.m5;
                                if (b2 == 2) {
                                    if (i8 == 0) {
                                        i21 = 321;
                                    }
                                    e = euh.e(-1, i21, 83);
                                } else {
                                    if (i8 == 0) {
                                        i21 = 273;
                                    }
                                    e = euh.e(-1, i21, 83);
                                }
                                if (i8 == 0) {
                                    if (b2 == 2) {
                                        i20 = 321;
                                    }
                                    f2 = i20;
                                } else {
                                    f2 = 316.0f;
                                }
                                e.height = nm.M(f2);
                                if (e1()) {
                                    e.height += nm.n;
                                }
                                if (i8 == 0) {
                                    Drawable drawable2 = this.r;
                                    Rect rect3 = nm.Q;
                                    drawable2.getPadding(rect3);
                                    e.height = nm.M(12.0f) + rect3.top + e.height;
                                }
                                viewGroupArr2[i8].setPadding(0, i8 == 0 ? nm.M(12.0f) + rect.top : 0, 0, e1() ? nm.n : 0);
                                this.y0.addView(viewGroupArr2[i8], e);
                                if (i8 == 1 || b2 == 2) {
                                    daa daaVar = new daa(this, context, (byte) 2);
                                    ViewGroup[] viewGroupArr3 = this.T0;
                                    viewGroupArr3[i8] = daaVar;
                                    daaVar.setWillNotDraw(false);
                                    viewGroupArr3[i8].setPadding(0, nm.M(3.0f), 0, 0);
                                    viewGroupArr3[i8].setClickable(true);
                                    viewGroupArr2[i8].addView(viewGroupArr3[i8], euh.e(-1, 51, 80));
                                    TextView textView3 = new TextView(context);
                                    TextView[] textViewArr = this.R0;
                                    textViewArr[i8] = textView3;
                                    textView3.setTextSize(1, 15.0f);
                                    textViewArr[i8].setTypeface(nm.o());
                                    TextView textView4 = textViewArr[i8];
                                    int i22 = yle.mf;
                                    ane.X(textView4, i22, getResourceProvider());
                                    textViewArr[i8].setText(fj6.L0(2131752532));
                                    textViewArr[i8].setGravity(17);
                                    f3 = 21.0f;
                                    textViewArr[i8].setPadding(nm.M(21.0f), 0, nm.M(21.0f), 0);
                                    TextView textView5 = textViewArr[i8];
                                    int i23 = yle.c6;
                                    ane.R(textView5, yle.c0(getThemedColor(i23), 0), null, ane.M(i23), getResourceProvider());
                                    viewGroupArr = viewGroupArr2;
                                    viewGroupArr3[i8].addView(textViewArr[i8], euh.e(-2, -1, 51));
                                    final byte b13 = 0;
                                    textViewArr[i8].setOnClickListener(new View.OnClickListener(this) { // from class: one
                                        public final /* synthetic */ ooe b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b14 = b13;
                                            int i24 = i8;
                                            ooe ooeVar = this.b;
                                            switch (b14) {
                                                case 0:
                                                    if (ooeVar.w1 == null) {
                                                        if (i24 == 0) {
                                                            ooeVar.m1 = ooeVar.n1;
                                                            ooeVar.n1(ooeVar.l1, 3, true);
                                                            ooeVar.n1(ooeVar.k1, 2, true);
                                                            ooeVar.n1(ooeVar.j1, 1, true);
                                                            ooeVar.n1(ooeVar.f1, 0, true);
                                                        } else {
                                                            q4d q4dVar2 = ooeVar.c1;
                                                            ooeVar.b1 = q4dVar2;
                                                            foe foeVar2 = ooeVar.C0;
                                                            if (q4dVar2 == null) {
                                                                foeVar2.setImageDrawable(null);
                                                            } else {
                                                                au5 b15 = au5.b(q4dVar2.document);
                                                                String str4 = ooeVar.L1;
                                                                q4d q4dVar3 = ooeVar.b1;
                                                                foeVar2.h(1, q4dVar3.document.size, b15, null, q4dVar3, str4, null, "jpg");
                                                            }
                                                            ooeVar.O0[1].a(ooeVar.b1 != null, false);
                                                            float f4 = ooeVar.r1;
                                                            ooeVar.q1 = f4;
                                                            ooeVar.Y0.setProgress(f4);
                                                            ooeVar.C0.getImageReceiver().setAlpha(ooeVar.q1);
                                                            ooeVar.x1();
                                                            ooeVar.B1();
                                                        }
                                                        if (ooeVar.b != 2) {
                                                            if (ooeVar.b1 == null) {
                                                                if (ooeVar.J1) {
                                                                    ooeVar.J1 = false;
                                                                    ooeVar.O0[0].a(false, true);
                                                                    ooeVar.V0();
                                                                }
                                                                ooeVar.z1();
                                                            }
                                                            ooeVar.t1(0, true, true);
                                                            break;
                                                        } else {
                                                            ooeVar.t1(i24, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (ooeVar.w1 == null) {
                                                        if (ooeVar.b != 2) {
                                                            ooeVar.t1(0, true, true);
                                                            break;
                                                        } else {
                                                            ooeVar.t1(i24, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    TextView textView6 = new TextView(context);
                                    TextView[] textViewArr2 = this.S0;
                                    textViewArr2[i8] = textView6;
                                    textView6.setTextSize(1, 15.0f);
                                    textViewArr2[i8].setTypeface(nm.o());
                                    ane.X(textViewArr2[i8], i22, getResourceProvider());
                                    textViewArr2[i8].setText(fj6.L0(2131754169));
                                    textViewArr2[i8].setGravity(17);
                                    textViewArr2[i8].setPadding(nm.M(21.0f), 0, nm.M(21.0f), 0);
                                    ane.R(textViewArr2[i8], yle.c0(getThemedColor(i23), 0), null, ane.M(i23), getResourceProvider());
                                    viewGroupArr3[i8].addView(textViewArr2[i8], euh.e(-2, -1, 53));
                                    TextView textView7 = textViewArr2[i8];
                                    r15 = 1;
                                    final char c = 1 == true ? 1 : 0;
                                    textView7.setOnClickListener(new View.OnClickListener(this) { // from class: one
                                        public final /* synthetic */ ooe b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b14 = c;
                                            int i24 = i8;
                                            ooe ooeVar = this.b;
                                            switch (b14) {
                                                case 0:
                                                    if (ooeVar.w1 == null) {
                                                        if (i24 == 0) {
                                                            ooeVar.m1 = ooeVar.n1;
                                                            ooeVar.n1(ooeVar.l1, 3, true);
                                                            ooeVar.n1(ooeVar.k1, 2, true);
                                                            ooeVar.n1(ooeVar.j1, 1, true);
                                                            ooeVar.n1(ooeVar.f1, 0, true);
                                                        } else {
                                                            q4d q4dVar2 = ooeVar.c1;
                                                            ooeVar.b1 = q4dVar2;
                                                            foe foeVar2 = ooeVar.C0;
                                                            if (q4dVar2 == null) {
                                                                foeVar2.setImageDrawable(null);
                                                            } else {
                                                                au5 b15 = au5.b(q4dVar2.document);
                                                                String str4 = ooeVar.L1;
                                                                q4d q4dVar3 = ooeVar.b1;
                                                                foeVar2.h(1, q4dVar3.document.size, b15, null, q4dVar3, str4, null, "jpg");
                                                            }
                                                            ooeVar.O0[1].a(ooeVar.b1 != null, false);
                                                            float f4 = ooeVar.r1;
                                                            ooeVar.q1 = f4;
                                                            ooeVar.Y0.setProgress(f4);
                                                            ooeVar.C0.getImageReceiver().setAlpha(ooeVar.q1);
                                                            ooeVar.x1();
                                                            ooeVar.B1();
                                                        }
                                                        if (ooeVar.b != 2) {
                                                            if (ooeVar.b1 == null) {
                                                                if (ooeVar.J1) {
                                                                    ooeVar.J1 = false;
                                                                    ooeVar.O0[0].a(false, true);
                                                                    ooeVar.V0();
                                                                }
                                                                ooeVar.z1();
                                                            }
                                                            ooeVar.t1(0, true, true);
                                                            break;
                                                        } else {
                                                            ooeVar.t1(i24, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (ooeVar.w1 == null) {
                                                        if (ooeVar.b != 2) {
                                                            ooeVar.t1(0, true, true);
                                                            break;
                                                        } else {
                                                            ooeVar.t1(i24, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                } else {
                                    f3 = 21.0f;
                                    viewGroupArr = viewGroupArr2;
                                    r15 = 1;
                                }
                                if (i8 == r15) {
                                    TextView textView8 = new TextView(context);
                                    this.j2 = textView8;
                                    textView8.setLines(r15);
                                    this.j2.setSingleLine(r15);
                                    this.j2.setText(fj6.L0(2131753703));
                                    ane.X(this.j2, yle.A6, getResourceProvider());
                                    this.j2.setTextSize(r15, 20.0f);
                                    this.j2.setTypeface(nm.o());
                                    this.j2.setPadding(nm.M(f3), nm.M(6.0f), nm.M(f3), nm.M(8.0f));
                                    this.j2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                                    this.j2.setGravity(16);
                                    viewGroupArr[i8].addView(this.j2, euh.d(-1, 48.0f, 51, 0.0f, 21.0f, 0.0f, 0.0f));
                                    ome omeVar = new ome(context);
                                    this.U0 = omeVar;
                                    xb6 xb6Var = new xb6(0, false);
                                    this.W0 = xb6Var;
                                    omeVar.setLayoutManager(xb6Var);
                                    ome omeVar2 = this.U0;
                                    moe moeVar = new moe(this, context);
                                    this.V0 = moeVar;
                                    omeVar2.setAdapter(moeVar);
                                    this.U0.i(new uj3((byte) 16));
                                    viewGroupArr[i8].addView(this.U0, euh.d(-1, 100.0f, 51, 0.0f, 76.0f, 0.0f, 0.0f));
                                    this.U0.setOnItemClickListener(new c99(this, (byte) 24));
                                    bm5 bm5Var = new bm5(context);
                                    this.X0 = bm5Var;
                                    bm5Var.setText(fj6.L0(2131753698));
                                    viewGroupArr[i8].addView(this.X0, euh.d(-1, -2.0f, 51, 0.0f, 175.0f, 0.0f, 0.0f));
                                    t01 t01Var = new t01(context, (vne) getResourceProvider());
                                    this.Y0 = t01Var;
                                    t01Var.setProgress(this.q1);
                                    this.Y0.setReportChanges(true);
                                    this.Y0.setDelegate(new q8b((Object) this, (byte) 4));
                                    viewGroupArr[i8].addView(this.Y0, euh.d(-1, 38.0f, 51, 5.0f, 211.0f, 5.0f, 0.0f));
                                } else {
                                    q qVar = new q(context, this.l0, new xne(this));
                                    this.a0 = qVar;
                                    qVar.setResourcesProvider(getResourceProvider());
                                    if (b2 == 1) {
                                        viewGroupArr[i8].addView(this.a0, euh.e(-1, -1, 1));
                                        boolean o = xleVar.o();
                                        q qVar2 = this.a0;
                                        if (o) {
                                            qVar2.setMinBrightness(0.2f);
                                        } else {
                                            qVar2.setMinBrightness(0.05f);
                                            this.a0.setMaxBrightness(0.8f);
                                        }
                                        if (wleVar != null) {
                                            int i24 = wleVar.d != 0 ? 2 : 1;
                                            q qVar3 = this.a0;
                                            d1(1);
                                            qVar3.f(1, 2, i24, false);
                                            this.a0.e(wleVar.c, 0);
                                            int i25 = wleVar.d;
                                            if (i25 != 0) {
                                                this.a0.e(i25, 1);
                                            }
                                        }
                                    } else {
                                        viewGroupArr[i8].addView(this.a0, euh.d(-1, -1.0f, 1, 0.0f, 0.0f, 0.0f, 48.0f));
                                    }
                                }
                                i8++;
                            }
                        }
                        x1();
                        if (!this.C0.getImageReceiver().A()) {
                            this.y0.setBackgroundColor(-16777216);
                        }
                        if (b2 != 1 && !(this.G1 instanceof mxf)) {
                            this.C0.getImageReceiver().E0 = true;
                        }
                    }
                    i5 = 0;
                    String[] strArr3 = new String[i5];
                    int[] iArr3 = new int[i5];
                    this.O0 = new pwf[i5];
                    if (i5 != 0) {
                    }
                    i7 = 0;
                    while (true) {
                        vneVar = this.a;
                        if (i7 >= i5) {
                        }
                        i7++;
                        i4 = 2;
                        b3 = 1;
                    }
                    b4 = b3;
                    if (b2 == b4) {
                    }
                    if (b2 != b4) {
                    }
                    this.K1 = false;
                    i8 = 0;
                    while (i8 < 2) {
                    }
                    x1();
                    if (!this.C0.getImageReceiver().A()) {
                    }
                    if (b2 != 1) {
                        this.C0.getImageReceiver().E0 = true;
                    }
                } else {
                    if (!(obj instanceof nxf) || !"t".equals(((nxf) obj).a)) {
                        i5 = i4;
                        String[] strArr32 = new String[i5];
                        int[] iArr32 = new int[i5];
                        this.O0 = new pwf[i5];
                        if (i5 != 0) {
                        }
                        i7 = 0;
                        while (true) {
                            vneVar = this.a;
                            if (i7 >= i5) {
                            }
                            i7++;
                            i4 = 2;
                            b3 = 1;
                        }
                        b4 = b3;
                        if (b2 == b4) {
                        }
                        if (b2 != b4) {
                        }
                        this.K1 = false;
                        i8 = 0;
                        while (i8 < 2) {
                        }
                        x1();
                        if (!this.C0.getImageReceiver().A()) {
                        }
                        if (b2 != 1) {
                        }
                    }
                    i5 = 0;
                    String[] strArr322 = new String[i5];
                    int[] iArr322 = new int[i5];
                    this.O0 = new pwf[i5];
                    if (i5 != 0) {
                    }
                    i7 = 0;
                    while (true) {
                        vneVar = this.a;
                        if (i7 >= i5) {
                        }
                        i7++;
                        i4 = 2;
                        b3 = 1;
                    }
                    b4 = b3;
                    if (b2 == b4) {
                    }
                    if (b2 != b4) {
                    }
                    this.K1 = false;
                    i8 = 0;
                    while (i8 < 2) {
                    }
                    x1();
                    if (!this.C0.getImageReceiver().A()) {
                    }
                    if (b2 != 1) {
                    }
                }
            }
            this.z0.setAdapter(this.A0);
            daa daaVar2 = new daa(this, context, (byte) 3);
            this.p0 = daaVar2;
            daaVar2.setWillNotDraw(false);
            daa daaVar3 = this.p0;
            this.fragmentView = daaVar3;
            ViewTreeObserver viewTreeObserver = daaVar3.getViewTreeObserver();
            fc5 fc5Var = new fc5(this, (byte) 3);
            this.V = fc5Var;
            viewTreeObserver.addOnGlobalLayoutListener(fc5Var);
            ajf ajfVar = new ajf(context);
            this.o0 = ajfVar;
            ajfVar.b(new uw(this, (byte) 7));
            this.o0.setAdapter(new ci5(this, (byte) 4));
            nm.B3(this.o0, getThemedColor(yle.m8));
            this.p0.addView(this.o0, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b2 != 0 ? 48.0f : 0.0f));
            UndoView undoView = new UndoView(this, context);
            this.q0 = undoView;
            undoView.setAdditionalTranslationY(nm.M(51.0f));
            this.p0.addView(this.q0, euh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            if (b2 != 0) {
                View view = new View(context);
                ane.h(yle.P5, getResourceProvider(), view);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, 1, 83);
                layoutParams4.bottomMargin = nm.M(48.0f);
                this.p0.addView(view, layoutParams4);
                FrameLayout frameLayout = new FrameLayout(context);
                this.g0 = frameLayout;
                boolean z5 = this.d;
                if (z5) {
                    int i26 = yle.X5;
                    frameLayout.setBackgroundColor(z5 ? yle.D0(i26) : getThemedColor(i26));
                } else {
                    ane.h(yle.X5, getResourceProvider(), frameLayout);
                }
                this.p0.addView(this.g0, euh.e(-1, 48, 83));
                u91 u91Var = new u91(this, context);
                this.f0 = u91Var;
                this.g0.addView(u91Var, euh.e(22, 8, 17));
                TextView textView9 = new TextView(context);
                this.i0 = textView9;
                textView9.setTextSize(1, 14.0f);
                TextView textView10 = this.i0;
                if (z5) {
                    i9 = yle.mf;
                    textView10.setTextColor(z5 ? yle.D0(i9) : getThemedColor(i9));
                } else {
                    i9 = yle.mf;
                    ane.X(textView10, i9, getResourceProvider());
                }
                this.i0.setGravity(17);
                this.i0.setBackgroundDrawable(yle.c0(251658240, 0));
                this.i0.setPadding(nm.M(29.0f), 0, nm.M(29.0f), 0);
                this.i0.setText(fj6.L0(2131752532));
                this.i0.setTypeface(nm.o());
                this.g0.addView(this.i0, euh.e(-2, -1, 51));
                final byte b14 = 0;
                this.i0.setOnClickListener(new View.OnClickListener(this) { // from class: hne
                    public final /* synthetic */ ooe b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b102 = b14;
                        ooe ooeVar = this.b;
                        switch (b102) {
                            case 0:
                                ooeVar.X0(false);
                                break;
                            case 1:
                                ooeVar.h1();
                                break;
                            case 2:
                                ooeVar.e.V(null, null);
                                break;
                            case 3:
                                ooeVar.W0(false);
                                break;
                            default:
                                ooeVar.W0(true);
                                break;
                        }
                    }
                });
                TextView textView11 = new TextView(context);
                this.h0 = textView11;
                textView11.setTextSize(1, 14.0f);
                TextView textView12 = this.h0;
                if (z5) {
                    textView12.setTextColor(z5 ? yle.D0(i9) : getThemedColor(i9));
                } else {
                    ane.X(textView12, i9, getResourceProvider());
                }
                this.h0.setGravity(17);
                this.h0.setBackgroundDrawable(yle.c0(251658240, 0));
                this.h0.setPadding(nm.M(29.0f), 0, nm.M(29.0f), 0);
                this.h0.setText(fj6.L0(2131754169));
                this.h0.setTypeface(nm.o());
                this.g0.addView(this.h0, euh.e(-2, -1, 53));
                b5 = 1;
                this.h0.setOnClickListener(new View.OnClickListener(this) { // from class: hne
                    public final /* synthetic */ ooe b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b102 = b5;
                        ooe ooeVar = this.b;
                        switch (b102) {
                            case 0:
                                ooeVar.X0(false);
                                break;
                            case 1:
                                ooeVar.h1();
                                break;
                            case 2:
                                ooeVar.e.V(null, null);
                                break;
                            case 3:
                                ooeVar.W0(false);
                                break;
                            default:
                                ooeVar.W0(true);
                                break;
                        }
                    }
                });
            } else {
                b5 = 1;
            }
            if (b2 == b5 && !yle.c1() && wleVar != null && wleVar.j != 4294967296L) {
                k1();
            }
            this.n0 = c1();
            o1(true);
            A1(false);
            this.c = new Scroller(getContext());
            lr5Var2 = this.parentLayout;
            if (lr5Var2 != null && lr5Var2.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().E(getThemedColor(yle.b5));
                if (b2 == 2 && this.O1 != 0) {
                    this.parentLayout.getBottomSheet().u0(-16777216);
                }
            }
            return this.fragmentView;
        }
        z = false;
        this.R1 = z;
        if (z) {
        }
        lr5Var = this.parentLayout;
        if (lr5Var != null) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.r0 = new FrameLayout(context);
        b = 3;
        if (this.R1) {
            nm.i3(new gne(this, b), 2000L);
        }
        this.actionBar.y().a(0, R.drawable.outline_header_search).N().L(new coe()).setSearchFieldHint(fj6.L0(2131745365));
        this.actionBar.setBackButtonDrawable(new r97());
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle(fj6.L0(2131743587));
        c3b c3bVar2 = new c3b((byte) 7, context, this);
        this.r0 = c3bVar2;
        ane.h(yle.X5, getResourceProvider(), c3bVar2);
        this.r0.addView(this.actionBar, euh.c(-2.0f, -1));
        ch9 ch9Var3 = new ch9(context);
        this.s0 = ch9Var3;
        ch9Var3.setVerticalScrollBarEnabled(true);
        this.s0.setItemAnimator(null);
        this.s0.setLayoutAnimation(null);
        this.s0.setLayoutManager(new xb6(1, false));
        final byte b82 = 2;
        this.s0.setVerticalScrollbarPosition(!fj6.a0 ? 1 : 2);
        ch9 ch9Var22 = this.s0;
        b2 = this.b;
        ch9Var22.setPadding(0, 0, 0, nm.M(b2 == 0 ? 12.0f : 0.0f));
        this.s0.setOnItemClickListener(new l5(b7));
        this.r0.addView(this.s0, euh.e(-1, -1, 51));
        ru4 ru4Var2 = new ru4(context, this.resourceProvider);
        this.u0 = ru4Var2;
        ru4Var2.setImageResource(R.drawable.floating_pencil);
        this.r0.addView(this.u0, ru4.b());
        n82 n82Var2 = new n82(context);
        this.t0 = n82Var2;
        this.s0.setAdapter(n82Var2);
        final byte b92 = 4;
        this.y0 = new k7(b92, context, this);
        this.A0 = new loe(this, context);
        this.x0 = createActionBar(context);
        if (nm.S1()) {
        }
        this.x0.setBackButtonDrawable(new ff0(false));
        this.x0.setActionBarMenuOnItemClick(new sv8(this, (byte) 23));
        i = 0;
        while (true) {
            foeVarArr = this.B0;
            if (i < 2) {
            }
            foeVarArr[i] = new foe(this, (Activity) getContext());
            this.y0.addView(foeVarArr[i], euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
            i++;
        }
        foe foeVar2 = foeVarArr[0];
        this.C0 = foeVar2;
        foeVar2.setVisibility(0);
        foeVarArr[1].setVisibility(8);
        if (b2 == 2) {
        }
        z2 = this.A0.e;
        xle xleVar2 = this.j0;
        if (!z2) {
        }
        this.z0 = new pne(this, context);
        qne qneVar2 = new qne(this);
        qneVar2.C = false;
        this.z0.setItemAnimator(qneVar2);
        this.z0.setVerticalScrollBarEnabled(true);
        this.z0.setOverScrollMode(2);
        pne pneVar3 = this.z0;
        if (b2 != 2) {
        }
        this.z0.setClipToPadding(false);
        this.z0.setLayoutManager(new xb6(1, true));
        this.z0.setVerticalScrollbarPosition(!fj6.a0 ? 1 : 2);
        k7 k7Var2 = this.y0;
        pne pneVar22 = this.z0;
        if (b2 != 1) {
        }
        this.z0.setOnScrollListener(new aua(this, (byte) 10));
        this.y0.addView(this.x0, euh.c(-2.0f, i3));
        dxf dxfVar2 = new dxf(context);
        this.A1 = dxfVar2;
        dxfVar2.n = new ine(this, b82);
        wle wleVar2 = this.w;
        if (b2 != 1) {
        }
        if (b2 != 2) {
        }
        Rect rect22 = new Rect();
        Drawable e22 = h50.e(context, R.drawable.sheet_shadow_round);
        this.r = e22;
        e22.getPadding(rect22);
        Drawable drawable3 = this.r;
        int themedColor2 = getThemedColor(yle.X5);
        this.s = themedColor2;
        drawable3.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
        y69.o(new TextPaint(1), nm.M(14.0f));
        obj = this.G1;
        if (b2 != 1) {
        }
        if (obj instanceof mxf) {
        }
        i5 = 3;
        String[] strArr3222 = new String[i5];
        int[] iArr3222 = new int[i5];
        this.O0 = new pwf[i5];
        if (i5 != 0) {
        }
        i7 = 0;
        while (true) {
            vneVar = this.a;
            if (i7 >= i5) {
            }
            i7++;
            i4 = 2;
            b3 = 1;
        }
        b4 = b3;
        if (b2 == b4) {
        }
        if (b2 != b4) {
        }
        this.K1 = false;
        i8 = 0;
        while (i8 < 2) {
        }
        x1();
        if (!this.C0.getImageReceiver().A()) {
        }
        if (b2 != 1) {
        }
        this.z0.setAdapter(this.A0);
        daa daaVar22 = new daa(this, context, (byte) 3);
        this.p0 = daaVar22;
        daaVar22.setWillNotDraw(false);
        daa daaVar32 = this.p0;
        this.fragmentView = daaVar32;
        ViewTreeObserver viewTreeObserver2 = daaVar32.getViewTreeObserver();
        fc5 fc5Var2 = new fc5(this, (byte) 3);
        this.V = fc5Var2;
        viewTreeObserver2.addOnGlobalLayoutListener(fc5Var2);
        ajf ajfVar2 = new ajf(context);
        this.o0 = ajfVar2;
        ajfVar2.b(new uw(this, (byte) 7));
        this.o0.setAdapter(new ci5(this, (byte) 4));
        nm.B3(this.o0, getThemedColor(yle.m8));
        this.p0.addView(this.o0, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b2 != 0 ? 48.0f : 0.0f));
        UndoView undoView2 = new UndoView(this, context);
        this.q0 = undoView2;
        undoView2.setAdditionalTranslationY(nm.M(51.0f));
        this.p0.addView(this.q0, euh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        if (b2 != 0) {
        }
        if (b2 == b5) {
            k1();
        }
        this.n0 = c1();
        o1(true);
        A1(false);
        this.c = new Scroller(getContext());
        lr5Var2 = this.parentLayout;
        if (lr5Var2 != null) {
            this.parentLayout.getBottomSheet().E(getThemedColor(yle.b5));
            if (b2 == 2) {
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
    
        r5 = yle.C0(yle.ze);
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
    
        r5 = yle.C0(yle.Ae);
        r8 = r2.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0057, code lost:
    
        r5 = yle.C0(yle.Be);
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
            wle wleVar = this.w;
            if (i == 1 || i == 2) {
                long j = this.N;
                if (j == 0) {
                    int C0 = yle.C0(yle.ye);
                    int i2 = (int) wleVar.j;
                    if (i2 == 0) {
                        i2 = C0;
                    }
                }
            }
            if (i == 1 || i == 3) {
                if (this.y == wleVar.d) {
                    int i3 = wleVar.e;
                    int i4 = this.I;
                    if (i4 == 0 ? i3 == 0 || i3 == wleVar.c : i4 == i3) {
                        int i5 = wleVar.f;
                        int i6 = this.J;
                        if (i6 == 0 ? i5 == 0 : i6 == i5) {
                            int i7 = wleVar.g;
                            int i8 = this.K;
                            if (i8 == 0 ? i7 == 0 : i8 == i7) {
                                int i9 = wleVar.h;
                                int i10 = this.L;
                                if (i10 == 0 ? i9 == 0 : i10 == i9) {
                                    if (this.M == wleVar.i) {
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

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        q4d q4dVar;
        String str;
        byte b = 1;
        if (i == ex7.v3) {
            if (this.O1 == ((Long) objArr[2]).longValue()) {
                this.a2 = (ujd) objArr[0];
                v1(true);
                return;
            }
            return;
        }
        if (i == ex7.r4) {
            ch9 ch9Var = this.s0;
            if (ch9Var != null) {
                int childCount = ch9Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.s0.getChildAt(i3);
                    if (childAt instanceof yi3) {
                        ((yi3) childAt).j0(0, true);
                    }
                }
                return;
            }
            return;
        }
        if (i == ex7.s4) {
            pne pneVar = this.z0;
            if (pneVar != null) {
                pneVar.n1();
                return;
            }
            return;
        }
        if (i == ex7.I4) {
            if (this.y0 != null) {
                o1(true);
                return;
            }
            return;
        }
        if (i == ex7.o4) {
            Object obj = this.G1;
            if (obj instanceof nxf) {
                nxf nxfVar = (nxf) obj;
                if (nxfVar.a == null) {
                    nxfVar.a = (String) objArr[0];
                    return;
                }
                return;
            }
            return;
        }
        long j = 0;
        if (i != ex7.n4) {
            if (i != ex7.D5 || this.O1 == 0) {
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
            m4d m4dVar = (m4d) arrayList.get(i4);
            if ((m4dVar instanceof q4d) && m4dVar.pattern) {
                TLRPC.Document document = m4dVar.document;
                if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                    this.Z0.add(m4dVar);
                    hashMap.put(Long.valueOf(m4dVar.document.id), m4dVar);
                }
                wle wleVar = this.w;
                if (wleVar != null && (str = wleVar.o) != null && str.equals(m4dVar.slug)) {
                    this.b1 = (q4d) m4dVar;
                    o1(false);
                    x1();
                } else if (wleVar == null) {
                    q4d q4dVar2 = this.b1;
                    if (q4dVar2 != null) {
                        String str2 = q4dVar2.slug;
                        if (str2 != null) {
                            if (!str2.equals(m4dVar.slug)) {
                            }
                        }
                    }
                }
                z = true;
            }
        }
        if (!z && (q4dVar = this.b1) != null) {
            this.Z0.add(0, q4dVar);
        }
        moe moeVar = this.V0;
        if (moeVar != null) {
            moeVar.f();
        }
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            m4d m4dVar2 = (m4d) arrayList.get(i5);
            if (m4dVar2 instanceof q4d) {
                j = zz6.s(j, m4dVar2.id);
            }
        }
        cod codVar = new cod();
        codVar.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(codVar, new nne(this, b)), this.classGuid);
    }

    public boolean e1() {
        lr5 lr5Var = this.parentLayout;
        return (lr5Var == null || lr5Var.getBottomSheet() == null) ? false : true;
    }

    public final void f1() {
        lj8 lj8Var = this.V1;
        if (lj8Var != null) {
            lj8Var.invalidate();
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
                pwf[] pwfVarArr = this.O0;
                if (i3 >= pwfVarArr.length) {
                    break;
                }
                pwf pwfVar = pwfVarArr[i3];
                if (pwfVar != null) {
                    pwfVar.setDimAmount(this.R1 ? this.s1 * this.t1 : 0.0f);
                    this.O0[i3].invalidate();
                }
                i3++;
            }
        }
        if (this.s0 != null) {
            for (int i4 = 0; i4 < this.s0.getChildCount(); i4++) {
                View childAt = this.s0.getChildAt(i4);
                if (childAt instanceof pm1) {
                    r1((pm1) childAt);
                    childAt.invalidate();
                }
            }
        }
        if (this.z0 != null) {
            for (int i5 = 0; i5 < this.z0.getChildCount(); i5++) {
                View childAt2 = this.z0.getChildAt(i5);
                if (childAt2 instanceof pm1) {
                    r1((pm1) childAt2);
                    childAt2.invalidate();
                }
            }
        }
        goe goeVar = this.E1;
        if (goeVar != null) {
            goeVar.invalidate();
        }
        goe goeVar2 = this.F1;
        if (goeVar2 != null) {
            goeVar2.invalidate();
        }
        rne rneVar = this.H0;
        if (rneVar != null) {
            rneVar.invalidate();
        }
    }

    public final void g1(ki1 ki1Var) {
        if (getParentActivity() == null) {
            return;
        }
        kb6 kb6Var = new kb6(23, this.currentAccount, this.a, getParentActivity(), this);
        kb6Var.n1(ki1Var);
        kb6Var.m1(this.a2, true);
        kb6Var.o1(this.O1);
        if (!e1()) {
            kb6Var.K2 = new gne(this, (byte) 1);
        }
        showDialog(kb6Var);
    }

    @Override // zt3
    public final int getObserverTag() {
        return this.y1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ule getResourceProvider() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return this.Q1 ? c1() : super.getThemeDescriptions();
    }

    public final void h1() {
        xle xleVar = yle.M;
        if (xleVar == null) {
            return;
        }
        int i = xleVar.d0;
        wle i2 = i >= 0 ? (wle) xleVar.e0.get(i) : xleVar.i(false);
        if (this.w != null) {
            j1();
            yle.y1(this.j0, true, false, false, false, false);
            if (yle.M != null) {
                yle.O = false;
                yle.P = false;
                yle.M = null;
            }
            yle.q(this.j0, true, this.k0);
            ((ActionBarLayout) this.parentLayout).W(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).W(false, false);
            File file = new File(this.j0.b);
            xle xleVar2 = this.j0;
            yle.r(file, xleVar2.a, xleVar2.J, false);
            mk7.w1(this.j0.I).N4(this.j0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.j0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            ex7.e().k(ex7.y4, xleVar, i2, Boolean.valueOf(this.m0));
        }
        yle.M1(eVar);
    }

    public final void i1(TLObject tLObject) {
        q4d q4dVar;
        String str;
        boolean z = tLObject instanceof l7d;
        wle wleVar = this.w;
        byte b = 0;
        if (z) {
            l7d l7dVar = (l7d) tLObject;
            this.Z0.clear();
            HashMap hashMap = this.a1;
            hashMap.clear();
            int size = l7dVar.wallpapers.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                if (l7dVar.wallpapers.get(i) instanceof q4d) {
                    q4d q4dVar2 = (q4d) l7dVar.wallpapers.get(i);
                    if (q4dVar2.pattern) {
                        TLRPC.Document document = q4dVar2.document;
                        if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                            this.Z0.add(q4dVar2);
                            hashMap.put(Long.valueOf(q4dVar2.document.id), q4dVar2);
                        }
                        if (wleVar != null && (str = wleVar.o) != null && str.equals(q4dVar2.slug)) {
                            this.b1 = q4dVar2;
                            o1(false);
                            x1();
                        } else if (wleVar == null) {
                            q4d q4dVar3 = this.b1;
                            if (q4dVar3 != null) {
                                String str2 = q4dVar3.slug;
                                if (str2 != null) {
                                    if (!str2.equals(q4dVar2.slug)) {
                                    }
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (!z2 && (q4dVar = this.b1) != null) {
                this.Z0.add(0, q4dVar);
            }
            moe moeVar = this.V0;
            if (moeVar != null) {
                moeVar.f();
            }
            cn7.c0(this.currentAccount).v1(1, l7dVar.wallpapers);
        }
        if (this.b1 != null || wleVar == null || TextUtils.isEmpty(wleVar.o)) {
            return;
        }
        bod bodVar = new bod();
        ccc cccVar = new ccc();
        cccVar.slug = wleVar.o;
        bodVar.wallpaper = cccVar;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(bodVar, new nne(this, b)), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.b != 2) {
            return false;
        }
        if (!this.f2 || motionEvent == null) {
            return true;
        }
        return motionEvent.getY() <= ((float) (a.getCurrentActionBarHeight() + nm.m));
    }

    public final void j1() {
        q4d q4dVar;
        wle wleVar = this.w;
        if (wleVar == null || TextUtils.isEmpty(wleVar.o) || (q4dVar = this.b1) == null || q4dVar.document == null) {
            return;
        }
        try {
            pg4.I(this.currentAccount);
            zwf.e(ep5.c(wleVar.o), new cib(pg4.M(this.b1.document, null, true, true), (byte) 3));
        } catch (Throwable th) {
            ug4.g(th, true);
        }
    }

    public final void k1() {
        l1(2, true);
    }

    public final void l1(int i, boolean z) {
        wle wleVar;
        int i2;
        if (getParentActivity() == null || this.n == i || this.w1 != null || (wleVar = this.w) == null) {
            return;
        }
        if (z && i == 2 && (yle.c1() || wleVar.j == 4294967296L)) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fj6.M0(2131752493, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            if (!yle.c1() || (yle.c1() && yle.I.m0.d != 0)) {
                zeVar.X = fj6.M0(2131752492, null);
                alertDialog$Builder.j(fj6.M0(2131745646, null), new ine(this, (byte) 5));
                alertDialog$Builder.g(fj6.M0(2131751694, null), new ine(this, (byte) 6));
            } else {
                zeVar.X = fj6.M0(2131752472, null);
                alertDialog$Builder.j(fj6.M0(2131752495, null), new ine(this, (byte) 7));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            }
            showDialog(zeVar);
            return;
        }
        int i3 = this.n;
        this.n = i;
        if (i == 1) {
            i2 = i3;
            this.h.setText(fj6.M0(2131751938, null));
            int i4 = wleVar.d != 0 ? 2 : 1;
            q qVar = this.a0;
            d1(1);
            qVar.f(1, 2, i4, false);
            this.a0.e(wleVar.c, 0);
            int i5 = wleVar.d;
            if (i5 != 0) {
                this.a0.e(i5, 1);
            }
            if (i2 == 2 || (i2 == 3 && wleVar.g != 0)) {
                this.A0.s(0);
            }
        } else if (i != 2) {
            if (i == 3) {
                this.h.setText(fj6.M0(2131751937, null));
                int i6 = wleVar.f != 0 ? wleVar.h != 0 ? 4 : wleVar.g != 0 ? 3 : 2 : 1;
                q qVar2 = this.a0;
                d1(3);
                qVar2.f(2, 4, i6, true);
                this.a0.e(wleVar.h, 3);
                this.a0.e(wleVar.g, 2);
                this.a0.e(wleVar.f, 1);
                q qVar3 = this.a0;
                int i7 = wleVar.e;
                if (i7 == 0) {
                    i7 = wleVar.c;
                }
                qVar3.e(i7, 0);
                this.P0[1].b(0, wleVar.e);
                this.P0[1].b(1, wleVar.f);
                this.P0[1].b(2, wleVar.g);
                this.P0[1].b(3, wleVar.h);
                if (wleVar.g != 0) {
                    loe loeVar = this.A0;
                    if (i3 == 1) {
                        loeVar.i(0);
                    } else {
                        loeVar.g(0);
                    }
                } else if (i3 == 2) {
                    this.A0.s(0);
                }
                this.z0.C0(0, nm.M(60.0f), null);
                s1();
            }
            i2 = i3;
        } else {
            this.h.setText(fj6.M0(2131751939, null));
            int themedColor = getThemedColor(yle.ye);
            int i8 = yle.ze;
            int themedColor2 = yle.e1(i8) ? getThemedColor(i8) : 0;
            int i9 = yle.Ae;
            int themedColor3 = yle.e1(i9) ? getThemedColor(i9) : 0;
            int i10 = yle.Be;
            int themedColor4 = yle.e1(i10) ? getThemedColor(i10) : 0;
            long j = wleVar.k;
            int i11 = (int) j;
            if (i11 == 0 && j != 0) {
                themedColor2 = 0;
            }
            long j2 = wleVar.l;
            int i12 = (int) j2;
            if (i12 == 0 && j2 != 0) {
                themedColor3 = 0;
            }
            long j3 = wleVar.m;
            int i13 = (int) j3;
            if (i13 == 0 && j3 != 0) {
                themedColor4 = 0;
            }
            int i14 = (int) wleVar.j;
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
            if (i2 == 1 || wleVar.g == 0) {
                this.A0.i(0);
            } else {
                this.A0.g(0);
            }
            this.z0.C0(0, nm.M(60.0f), null);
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
        q4d q4dVar = (i < 0 || i >= this.Z0.size()) ? this.d1 : (q4d) this.Z0.get(i);
        if (q4dVar == null) {
            return;
        }
        ValueAnimator valueAnimator = this.h2;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.h2.cancel();
        }
        foe[] foeVarArr = this.B0;
        foe foeVar = foeVarArr[0];
        foe foeVar2 = foeVarArr[1];
        foeVarArr[0] = foeVar2;
        foeVarArr[1] = foeVar;
        this.y0.removeView(foeVar2);
        this.y0.addView(foeVarArr[0], this.y0.indexOfChild(foeVarArr[1]) + 1);
        foe foeVar3 = foeVarArr[0];
        this.C0 = foeVar3;
        foeVar3.setBackground(foeVarArr[1].getBackground());
        this.C0.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
        A1(false);
        y1();
        foeVarArr[1].setVisibility(0);
        foeVarArr[1].setAlpha(1.0f);
        this.C0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h2 = ofFloat;
        ofFloat.addUpdateListener(new bg0(this, (byte) 14));
        this.h2.addListener(new yne(this, (byte) 0));
        this.h2.setInterpolator(i63.f);
        this.h2.setDuration(300L);
        this.h2.start();
        this.C0.getImageReceiver().v1 = (short) 300;
        this.C0.getImageReceiver().X(au5.b(q4dVar.document), this.L1, null, null, null, q4dVar.document.size, "jpg", q4dVar, 1);
        this.C0.f();
        this.b1 = q4dVar;
        this.J1 = this.O0[2].w;
        x1();
    }

    public final void n1(int i, int i2, boolean z) {
        bp7 bp7Var;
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
                pwf[] pwfVarArr = this.O0;
                if (i3 >= pwfVarArr.length) {
                    break;
                }
                pwf pwfVar = pwfVarArr[i3];
                if (pwfVar != null) {
                    pwfVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.h1 != 0) {
            if (this.Y0 != null && yle.I.o()) {
                this.Y0.setTwoSided(true);
            }
            Drawable background = this.C0.getBackground();
            if (background instanceof bp7) {
                bp7Var = (bp7) background;
            } else {
                bp7Var = new bp7();
                bp7Var.t(this.C0);
                if (this.I1) {
                    bp7Var.p(false);
                }
            }
            bp7 bp7Var2 = bp7Var;
            bp7Var2.q(true, this.e1, this.g1, this.h1, this.i1);
            this.C0.setBackground(bp7Var2);
            this.o1 = bp7.g(this.e1, this.g1, this.h1, this.i1);
            this.p1 = 754974720;
        } else if (this.g1 != 0) {
            this.C0.setBackground(new GradientDrawable(wf0.c(this.m1), new int[]{this.e1, this.g1}));
            int X0 = nm.X0(nm.y0(this.e1, this.g1), false);
            this.p1 = X0;
            this.o1 = X0;
        } else {
            this.C0.setBackgroundColor(this.e1);
            int X02 = nm.X0(this.e1, false);
            this.p1 = X02;
            this.o1 = X02;
        }
        int i4 = yle.Wc;
        boolean e1 = yle.e1(i4);
        vne vneVar = this.a;
        if (!e1 || (this.C0.getBackground() instanceof bp7)) {
            vneVar.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        } else if (yle.r0() instanceof bp7) {
            getThemedColor(i4);
            vneVar.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        }
        ImageView imageView = this.K0;
        if (imageView != null) {
            ane.s(imageView, yle.Tc, vneVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.L0;
        if (imageView2 != null) {
            ane.s(imageView2, yle.Tc, vneVar, PorterDuff.Mode.MULTIPLY);
        }
        foe foeVar = this.C0;
        if (foeVar != null) {
            foeVar.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
            this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
            this.C0.invalidate();
            if (yle.I.o() && (this.C0.getBackground() instanceof bp7)) {
                t01 t01Var = this.Y0;
                if (t01Var != null) {
                    t01Var.setTwoSided(true);
                }
                if (this.q1 < 0.0f) {
                    this.C0.getImageReceiver().U(((bp7) this.C0.getBackground()).h);
                }
            } else {
                this.C0.getImageReceiver().U(null);
                t01 t01Var2 = this.Y0;
                if (t01Var2 != null) {
                    t01Var2.setTwoSided(false);
                }
            }
            t01 t01Var3 = this.Y0;
            if (t01Var3 != null) {
                t01Var3.setProgress(this.q1);
            }
        }
        pne pneVar = this.z0;
        if (pneVar != null) {
            pneVar.n1();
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
        foe foeVar;
        ImageView imageView;
        ImageView imageView2;
        ColorDrawable colorDrawable;
        bp7 bp7Var;
        wle wleVar = this.w;
        byte b = 0;
        byte b2 = this.b;
        if (b2 == 0 && wleVar == null) {
            this.C0.setBackground(yle.q0());
        } else {
            if (b2 == 2) {
                Object obj = this.G1;
                if (obj instanceof q4d) {
                    q4d q4dVar = (q4d) obj;
                    TLRPC.PhotoSize y = z ? pg4.y(q4dVar.document.thumbs, 100, false, null, false) : null;
                    BitmapDrawable bitmapDrawable = y instanceof TLRPC.TL_photoStrippedSize ? new BitmapDrawable(zt5.B("b", y.bytes)) : null;
                    foe foeVar2 = this.C0;
                    foeVar2.a.X(au5.b(q4dVar.document), this.L1, au5.c(y, q4dVar.document), "100_100_b", bitmapDrawable, q4dVar.document.size, "jpg", q4dVar, 1);
                    foeVar2.f();
                } else if (obj instanceof mxf) {
                    mxf mxfVar = (mxf) obj;
                    int i4 = mxfVar.f;
                    int i5 = mxfVar.e;
                    int i6 = mxfVar.d;
                    int i7 = mxfVar.c;
                    int i8 = mxfVar.b;
                    this.m1 = i4;
                    n1(i8, 0, false);
                    if (i7 != 0) {
                        n1(i7, 1, false);
                    }
                    n1(i6, 2, false);
                    n1(i5, 3, false);
                    q4d q4dVar2 = this.b1;
                    if (q4dVar2 != null) {
                        foe foeVar3 = this.C0;
                        au5 b3 = au5.b(q4dVar2.document);
                        String str = this.L1;
                        q4d q4dVar3 = this.b1;
                        foeVar3.h(1, q4dVar3.document.size, b3, null, q4dVar3, str, null, "jpg");
                    } else if ("d".equals(mxfVar.a)) {
                        Point point = nm.q;
                        this.C0.setImageBitmap(uqb.d(R.raw.default_pattern, Math.min(point.x, point.y), Math.max(point.x, point.y), Build.VERSION.SDK_INT >= 29 ? 1459617792 : bp7.g(i8, i7, i6, i5)));
                    }
                } else if (obj instanceof nxf) {
                    Bitmap bitmap = this.H1;
                    if (bitmap != null) {
                        this.C0.setImageBitmap(bitmap);
                    } else {
                        nxf nxfVar = (nxf) obj;
                        File file = nxfVar.e;
                        if (file != null) {
                            this.C0.p(file.getAbsolutePath(), this.L1, null);
                        } else {
                            File file2 = nxfVar.d;
                            if (file2 != null) {
                                this.C0.p(file2.getAbsolutePath(), this.L1, null);
                            } else if ("t".equals(nxfVar.a)) {
                                this.C0.setImageDrawable(yle.Z0(false));
                            } else {
                                int i9 = nxfVar.b;
                                if (i9 != 0) {
                                    this.C0.setImageResource(i9);
                                }
                            }
                        }
                    }
                } else if (obj instanceof fw6) {
                    fw6 fw6Var = (fw6) obj;
                    TLRPC.Photo photo = fw6Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize y2 = pg4.y(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize y3 = pg4.y(fw6Var.K.sizes, this.M1, true, null, false);
                        TLRPC.PhotoSize photoSize = y3 != y2 ? y3 : null;
                        this.C0.h(1, photoSize != null ? photoSize.size : 0, au5.i(photoSize, fw6Var.K), au5.i(y2, fw6Var.K), fw6Var, this.L1, "100_100_b", "jpg");
                    } else {
                        foe foeVar4 = this.C0;
                        String str2 = fw6Var.C;
                        String str3 = this.L1;
                        String str4 = fw6Var.D;
                        foeVar4.getClass();
                        foeVar4.l(au5.g(str2), str3, au5.g(str4), "100_100_b", null, null, 0, null);
                    }
                }
            } else if (wleVar == null) {
                this.C0.setBackground(yle.q0());
            } else {
                sf0 sf0Var = this.z1;
                if (sf0Var != null) {
                    sf0Var.dispose();
                    this.z1 = null;
                }
                int C0 = yle.C0(yle.ye);
                int i10 = (int) wleVar.j;
                int i11 = i10 != 0 ? i10 : C0;
                int C02 = yle.C0(yle.ze);
                long j = wleVar.k;
                int i12 = (int) j;
                if (i12 != 0) {
                    C02 = i12;
                } else if (j != 0) {
                    C02 = 0;
                }
                int C03 = yle.C0(yle.Ae);
                long j2 = wleVar.l;
                int i13 = (int) j2;
                if (i13 != 0) {
                    C03 = i13;
                } else if (j2 != 0) {
                    C03 = 0;
                }
                int C04 = yle.C0(yle.Be);
                long j3 = wleVar.m;
                int i14 = (int) j3;
                if (i14 != 0) {
                    C04 = i14;
                } else if (j3 != 0) {
                    i = 0;
                    if (!TextUtils.isEmpty(wleVar.o) || yle.c1()) {
                        i2 = C02;
                        i3 = C03;
                        r0 = yle.r0();
                        if (r0 != null) {
                            if (r0 instanceof bp7) {
                                ((bp7) r0).t(this.C0);
                            }
                            this.C0.setBackground(r0);
                        }
                    } else {
                        if (C03 != 0) {
                            Drawable background = this.C0.getBackground();
                            if (background instanceof bp7) {
                                bp7Var = (bp7) background;
                            } else {
                                bp7Var = new bp7();
                                bp7Var.t(this.C0);
                                if (this.I1) {
                                    bp7Var.p(false);
                                }
                            }
                            bp7 bp7Var2 = bp7Var;
                            i2 = C02;
                            i3 = C03;
                            bp7Var2.q(true, i11, i2, i3, i);
                            colorDrawable = bp7Var2;
                        } else {
                            i2 = C02;
                            i3 = C03;
                            if (i2 != 0) {
                                wf0 wf0Var = new wf0(wf0.c(wleVar.n), new int[]{i11, i2});
                                this.z1 = wf0Var.f(sw9.M0(3), new aoe(this, b), 100L);
                                colorDrawable = wf0Var;
                            } else {
                                colorDrawable = new ColorDrawable(i11);
                            }
                        }
                        this.C0.setBackground(colorDrawable);
                        q4d q4dVar4 = this.b1;
                        if (q4dVar4 != null) {
                            foe foeVar5 = this.C0;
                            au5 b4 = au5.b(q4dVar4.document);
                            String str5 = this.L1;
                            q4d q4dVar5 = this.b1;
                            foeVar5.h(1, q4dVar5.document.size, b4, null, q4dVar5, str5, null, "jpg");
                        }
                    }
                    if (i2 != 0) {
                        int X0 = nm.X0(i11, false);
                        this.p1 = X0;
                        this.o1 = X0;
                    } else if (i3 != 0) {
                        this.o1 = bp7.g(i11, i2, i3, i);
                        this.p1 = 754974720;
                    } else {
                        int X02 = nm.X0(nm.y0(i11, i2), false);
                        this.p1 = X02;
                        this.o1 = X02;
                    }
                    foeVar = this.C0;
                    if (foeVar != null) {
                        foeVar.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
                        this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
                        this.C0.invalidate();
                        if (yle.I.o() && (this.C0.getBackground() instanceof bp7)) {
                            t01 t01Var = this.Y0;
                            if (t01Var != null) {
                                t01Var.setTwoSided(true);
                            }
                            if (this.q1 < 0.0f) {
                                this.C0.getImageReceiver().U(((bp7) this.C0.getBackground()).h);
                            }
                        } else {
                            this.C0.getImageReceiver().U(null);
                            t01 t01Var2 = this.Y0;
                            if (t01Var2 != null) {
                                t01Var2.setTwoSided(false);
                            }
                        }
                        t01 t01Var3 = this.Y0;
                        if (t01Var3 != null) {
                            t01Var3.setProgress(this.q1);
                        }
                    }
                    if (this.O0 != null) {
                        int i15 = 0;
                        while (true) {
                            pwf[] pwfVarArr = this.O0;
                            if (i15 >= pwfVarArr.length) {
                                break;
                            }
                            pwfVarArr[i15].b(0, i11);
                            this.O0[i15].b(1, i2);
                            this.O0[i15].b(2, i3);
                            this.O0[i15].b(3, i);
                            i15++;
                        }
                    }
                    imageView = this.K0;
                    vne vneVar = this.a;
                    if (imageView != null) {
                        ane.s(imageView, yle.Tc, vneVar, PorterDuff.Mode.MULTIPLY);
                    }
                    imageView2 = this.L0;
                    if (imageView2 != null) {
                        ane.s(imageView2, yle.Tc, vneVar, PorterDuff.Mode.MULTIPLY);
                    }
                    f1();
                }
                i = C04;
                if (TextUtils.isEmpty(wleVar.o)) {
                }
                i2 = C02;
                i3 = C03;
                r0 = yle.r0();
                if (r0 != null) {
                }
                if (i2 != 0) {
                }
                foeVar = this.C0;
                if (foeVar != null) {
                }
                if (this.O0 != null) {
                }
                imageView = this.K0;
                vne vneVar2 = this.a;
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
        lr5 lr5Var = this.parentLayout;
        if (lr5Var == null || lr5Var.getBottomSheet() == null) {
            return;
        }
        this.parentLayout.getBottomSheet().E(getThemedColor(yle.b5));
        if (this.b != 2 || this.O1 == 0) {
            return;
        }
        this.parentLayout.getBottomSheet().u0(-16777216);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ex7.f(this.currentAccount).b(this, ex7.v3);
        ex7.e().b(this, ex7.r4);
        ex7.e().b(this, ex7.s4);
        getNotificationCenter().b(this, ex7.D5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            ex7.e().b(this, ex7.I4);
        }
        if (b == 2 || b == 1) {
            yle.N = true;
        }
        if (b == 0 && this.w == null) {
            this.J1 = yle.f0;
        } else {
            Point point = nm.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / nm.p));
            sb.append("_");
            this.L1 = mob.k(sb, (int) (max / nm.p), "_f");
            this.M1 = Math.max(point.x, point.y);
            ex7.e().b(this, ex7.o4);
            ex7.e().b(this, ex7.n4);
            this.y1 = bu3.q(this.currentAccount).k();
            if (this.Z0 == null) {
                this.Z0 = new ArrayList();
                cn7.c0(this.currentAccount).q0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ex7.f(this.currentAccount).n(this, ex7.v3);
        ex7.e().n(this, ex7.r4);
        ex7.e().n(this, ex7.s4);
        getNotificationCenter().n(this, ex7.D5);
        daa daaVar = this.p0;
        if (daaVar != null && this.V != null) {
            daaVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.V);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.u1 == null) {
            nm.h3(new uua((byte) 12));
        }
        int i = ex7.I4;
        if (b == 2) {
            Bitmap bitmap = this.B1;
            if (bitmap != null) {
                bitmap.recycle();
                this.B1 = null;
            }
            this.a.k(null, null, null);
            ex7.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            ex7.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            ex7.e().n(this, ex7.o4);
            ex7.e().n(this, ex7.n4);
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
        yle.b = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        n82 n82Var = this.t0;
        if (n82Var != null) {
            n82Var.f();
        }
        loe loeVar = this.A0;
        if (loeVar != null) {
            loeVar.f();
        }
        if (this.J1) {
            this.A1.b(true);
        }
        yle.b = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a1();
            try {
                ajf ajfVar = this.o0;
                if (ajfVar != null) {
                    nm.B3(ajfVar, getThemedColor(yle.m8));
                }
                t01 t01Var = this.Y0;
                if (t01Var != null) {
                    t01Var.setOuterColor(getThemedColor(yle.Ej));
                    this.Y0.invalidate();
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (z || this.b != 2) {
            return;
        }
        this.a.k(null, null, null);
        ex7.e().k(ex7.I4, new Object[0]);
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

    public final void r1(pm1 pm1Var) {
        float f;
        if (this.C0 == null) {
            return;
        }
        uia uiaVar = this.a.c.a[0];
        Bitmap bitmap = uiaVar.g;
        if (bitmap == null || uiaVar.h != null) {
            f = this.c2 + 0.0f;
        } else {
            float width = bitmap.getWidth();
            f = ((this.C0.getMeasuredWidth() - (Math.max(this.C0.getMeasuredWidth() / width, this.C0.getMeasuredHeight() / bitmap.getHeight()) * width)) / 2.0f) + this.c2 + 0.0f;
        }
        pm1Var.g0(pm1Var.getY() - ((-this.C0.N) + 0.0f), f, this.R1 ? this.s1 * this.t1 : 0.0f, this.C0.getMeasuredHeight());
    }

    public final void s1() {
        if (this.y0 == null || this.P0 == null || this.w.g == 0) {
            return;
        }
        SharedPreferences g1 = mk7.g1();
        byte b = 0;
        if (g1.getBoolean("bganimationhint", false)) {
            return;
        }
        if (this.F0 == null) {
            bn5 bn5Var = new bn5(getParentActivity(), 8);
            this.F0 = bn5Var;
            bn5Var.setShowingDuration(5000L);
            this.F0.setAlpha(0.0f);
            this.F0.setVisibility(4);
            this.F0.setText(fj6.M0(2131753705, null));
            this.F0.setExtraTranslationY(nm.M(6.0f));
            this.p0.addView(this.F0, euh.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        nm.i3(new lne(this, g1, b), 500L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(ule uleVar) {
        this.a.a = uleVar;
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
                    q4d q4dVar = this.b1;
                    if (q4dVar == null) {
                        indexOf = 0;
                    } else {
                        indexOf = arrayList.indexOf(q4dVar) + (b == 2 ? 1 : 0);
                    }
                    this.W0.g1(indexOf, (this.U0.getMeasuredWidth() - nm.M(124.0f)) / 2);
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
            t01 t01Var = this.Y0;
            if (!t01Var.Q) {
                float f = this.q1;
                if (f < 0.0f) {
                    float f2 = -f;
                    this.q1 = f2;
                    t01Var.setProgress(f2);
                }
            }
        }
        FrameLayout[] frameLayoutArr = this.Q0;
        if (!z2) {
            char c = i == 0 ? (char) 1 : (char) 0;
            if (z) {
                frameLayoutArr[i].setVisibility(0);
                if (b == 1) {
                    this.z0.setTranslationY(i == 1 ? -nm.M(21.0f) : 0.0f);
                    this.O0[2].setAlpha(z3 ? 1.0f : 0.0f);
                    this.O0[0].setAlpha(z3 ? 0.0f : 1.0f);
                    if (i == 1) {
                        frameLayoutArr[i].setAlpha(1.0f);
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        frameLayoutArr[c].setAlpha(0.0f);
                    }
                    nm.x1(this.a0.I[1]);
                } else if (b == 2) {
                    this.z0.setTranslationY(nm.M((this.F1 == null ? 0 : 58) + 72) + (-nm.M(i == 0 ? 343.0f : 316.0f)) + (e1() ? nm.n : 0));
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
                    nm.x1(this.a0.I[1]);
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
                arrayList2.add(ObjectAnimator.ofFloat(this.z0, (Property<pne, Float>) View.TRANSLATION_Y, i == 1 ? -nm.M(21.0f) : 0.0f));
                pwf pwfVar = this.O0[2];
                Property property = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(pwfVar, (Property<pwf, Float>) property, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.O0[0], (Property<pwf, Float>) property, z3 ? 0.0f : 1.0f));
                if (i == 1) {
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property, 0.0f, 1.0f));
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i5], (Property<FrameLayout, Float>) property, 0.0f));
                }
                nm.x1(this.a0.I[1]);
            } else if (b == 2) {
                pne pneVar = this.z0;
                Property property2 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(pneVar, (Property<pne, Float>) property2, nm.M((this.F1 == null ? 0 : 58) + 72) + (-frameLayoutArr[i].getMeasuredHeight()) + (e1() ? nm.n : 0)));
                pwf pwfVar2 = this.O0[2];
                Property property3 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(pwfVar2, (Property<pwf, Float>) property3, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.O0[0], (Property<pwf, Float>) property3, z3 ? 0.0f : 1.0f));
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
                nm.x1(this.a0.I[1]);
            }
        } else {
            pne pneVar2 = this.z0;
            Property property4 = View.TRANSLATION_Y;
            arrayList2.add(ObjectAnimator.ofFloat(pneVar2, (Property<pne, Float>) property4, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property4, r6.getMeasuredHeight()));
            pwf pwfVar3 = this.O0[0];
            Property property5 = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(pwfVar3, (Property<pwf, Float>) property5, 1.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.O0[2], (Property<pwf, Float>) property5, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.C0, (Property<foe, Float>) property5, 1.0f));
        }
        this.w1.playTogether(arrayList2);
        this.w1.addListener(new zne(this, z, i5, i, z3));
        this.w1.setInterpolator(i63.g);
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
        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + nm.n;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        ui1 ui1Var = new ui1(this, getParentActivity(), canvas, (this.T1.getMeasuredWidth() / 2.0f) + f, (this.T1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 2);
        this.m2 = ui1Var;
        ui1Var.setOnTouchListener(new r52((byte) 24));
        this.n2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o2 = ofFloat;
        ofFloat.addUpdateListener(new vi1(this, (byte) 3));
        this.o2.addListener(new yne(this, (byte) 6));
        this.o2.setDuration(400L);
        this.o2.setInterpolator(tw3.e);
        this.o2.start();
        frameLayout.addView(this.m2, new ViewGroup.LayoutParams(-1, -1));
        nm.h3(new gne(this, (byte) 2));
    }

    public final void v1(boolean z) {
        long j = this.O1;
        if (j > 0) {
            this.E1.c(fj6.M0(2131754165, null));
            return;
        }
        if (j >= 0) {
            this.E1.c(fj6.M0(2131754167, null));
            return;
        }
        bxb O0 = getMessagesController().O0(Long.valueOf(-this.O1));
        goe goeVar = this.E1;
        byte b = 1;
        if (O0 == null) {
            goeVar.c(fj6.a0(null, null, 2131754166, fj6.M0(2131754900, null).toLowerCase()));
            return;
        }
        goeVar.c(fj6.a0(null, null, 2131754166, O0.title));
        ujd ujdVar = this.a2;
        if (ujdVar != null && ujdVar.level < b1()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
            to2 to2Var = this.v1;
            if (to2Var == null) {
                to2Var = new to2(R.drawable.mini_switch_lock, 0);
                this.v1 = to2Var;
                to2Var.n = 1;
            }
            spannableStringBuilder.setSpan(to2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fj6.G(b1(), "ReactionLevelRequiredBtn", new Object[0]));
            this.E1.b(spannableStringBuilder, z);
            return;
        }
        ujd ujdVar2 = this.a2;
        if (ujdVar2 != null) {
            this.E1.b(null, z);
            return;
        }
        if (this.O1 >= 0 || this.Y1 || this.Z1 || ujdVar2 != null) {
            return;
        }
        this.Y1 = true;
        getMessagesController().I0().a(this.O1, new jne(this, b));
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
        if (obj instanceof q4d) {
            q4d q4dVar = (q4d) obj;
            String t = pg4.t(null, q4dVar.document);
            if (TextUtils.isEmpty(t)) {
                return;
            }
            pg4.I(this.currentAccount);
            File M = pg4.M(q4dVar.document, null, true, true);
            j = q4dVar.document.size;
            str = t;
            file = M;
        } else {
            if (!(obj instanceof fw6)) {
                return;
            }
            fw6 fw6Var = (fw6) obj;
            TLRPC.Photo photo = fw6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize y = pg4.y(photo.sizes, this.M1, true, null, false);
                pg4.I(this.currentAccount);
                file = pg4.M(y, null, true, true);
                str = pg4.t(null, y);
                i = y.size;
            } else {
                file = zt5.w(fw6Var.C);
                str = file.getName();
                i = fw6Var.G;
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
            bu3.q(i2).v(this);
            this.C0.invalidate();
            if (b == 2) {
                if (j == 0 || this.O1 != 0) {
                    this.x0.setSubtitle(null);
                } else {
                    this.x0.setSubtitle(nm.j0(j, false, false));
                }
            }
        } else {
            bu3.q(i2).a(str, null, this);
            if (b == 2 && this.O1 == 0) {
                this.x0.setSubtitle(fj6.M0(2131748414, null));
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
        goe goeVar = this.E1;
        if (goeVar != null) {
            goeVar.setAlpha(exists ? 1.0f : 0.5f);
        }
        goe goeVar2 = this.F1;
        if (goeVar2 != null) {
            goeVar2.setAlpha(exists ? 1.0f : 0.5f);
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
            if (this.C0.getBackground() instanceof bp7) {
                this.C0.getImageReceiver().U(((bp7) this.C0.getBackground()).h);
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
            if (this.b1 == null && (this.G1 instanceof mxf)) {
                this.O0[2].a(false, true);
            }
            this.O0[this.b1 != null ? (char) 2 : (char) 0].setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            pwf pwfVar = this.O0[2];
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(pwfVar, (Property<pwf, Float>) property, this.b1 != null ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.O0[0], (Property<pwf, Float>) property, this.b1 != null ? 0.0f : 1.0f));
            animatorSet.addListener(new yne(this, b3));
            animatorSet.setInterpolator(i63.g);
            animatorSet.setDuration(200L);
            animatorSet.start();
            return;
        }
        boolean isEnabled = this.O0[0].isEnabled();
        q4d q4dVar = this.b1;
        if (isEnabled == (q4dVar != null)) {
            return;
        }
        if (q4dVar == null) {
            this.O0[0].a(false, true);
        }
        this.O0[0].setEnabled(this.b1 != null);
        if (this.b1 != null) {
            this.O0[0].setVisibility(0);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.O0[1].getLayoutParams();
        AnimatorSet animatorSet2 = new AnimatorSet();
        int M = (nm.M(9.0f) + layoutParams.width) / 2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.O0[0], (Property<pwf, Float>) View.ALPHA, this.b1 == null ? 0.0f : 1.0f));
        pwf pwfVar2 = this.O0[0];
        Property property2 = View.TRANSLATION_X;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(pwfVar2, (Property<pwf, Float>) property2, this.b1 != null ? 0.0f : M));
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.O0[1], (Property<pwf, Float>) property2, this.b1 == null ? -M : 0.0f));
        animatorSet2.setInterpolator(i63.g);
        animatorSet2.setDuration(200L);
        animatorSet2.addListener(new yne(this, b));
        animatorSet2.start();
    }

    @Override // zt3
    public final void j(long j, long j2) {
    }

    @Override // zt3
    public final void n(long j, long j2) {
    }

    public ooe(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new vne(this);
        this.d = true;
        this.n = 1;
        mle mleVar = new mle(this, 0, false);
        this.W = mleVar;
        mle mleVar2 = new mle(this, 0, true);
        this.X = mleVar2;
        mle mleVar3 = new mle(this, 1, false);
        this.Y = mleVar3;
        mle mleVar4 = new mle(this, 1, true);
        this.Z = mleVar4;
        this.c0 = -1;
        this.d0 = new gne(this, (byte) 0);
        this.B0 = new foe[2];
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
        this.X1 = new k05(getParentActivity(), new whe(this, (byte) 1));
        this.Y1 = false;
        this.Z1 = false;
        this.b = (byte) 2;
        this.G1 = obj;
        this.H1 = bitmap;
        this.I1 = z;
        if (obj instanceof mxf) {
            mxf mxfVar = (mxf) obj;
            this.J1 = mxfVar.i;
            q4d q4dVar = mxfVar.g;
            this.b1 = q4dVar;
            if (q4dVar != null) {
                float f = mxfVar.h;
                this.q1 = f;
                if (f < 0.0f && !yle.I.o()) {
                    this.q1 *= -1.0f;
                }
            }
        }
        mleVar.v = true;
        mleVar3.v = true;
        mleVar2.v = true;
        mleVar4.v = true;
    }

    public ooe(xle xleVar) {
        this(xleVar, false, 0, false, false);
    }
}
