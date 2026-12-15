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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.p;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class a1c extends e implements jt3, qv7 {
    public FrameLayout A0;
    public float A1;
    public FrameLayout B0;
    public r0c B1;
    public ym5 C0;
    public r0c C1;
    public AnimatorSet D0;
    public Object D1;
    public final int E;
    public yzb E0;
    public Bitmap E1;
    public final int F;
    public a0c F0;
    public boolean F1;
    public final int G;
    public a0c G0;
    public boolean G1;
    public final int H;
    public ImageView H0;
    public boolean H1;
    public final int I;
    public ImageView I0;
    public String I1;
    public final boolean J;
    public AnimatorSet J0;
    public int J1;
    public final long K;
    public AnimatorSet K0;
    public z0c K1;
    public final long L;
    public g6d[] L0;
    public long L1;
    public final long M;
    public g6d[] M0;
    public boolean M1;
    public final long N;
    public final FrameLayout[] N0;
    public boolean N1;
    public final float O;
    public final TextView[] O0;
    public boolean O1;
    public final String P;
    public final TextView[] P0;
    public gb9 P1;
    public final int Q;
    public final FrameLayout[] Q0;
    public t7 Q1;
    public long R;
    public wyb R0;
    public ValueAnimator R1;
    public ta5 S;
    public y0c S0;
    public di8 S1;
    public final uxb T;
    public qb6 T0;
    public zzb T1;
    public final uxb U;
    public yl5 U0;
    public final kz4 U1;
    public final uxb V;
    public k01 V0;
    public boolean V1;
    public final uxb W;
    public ArrayList W0;
    public boolean W1;
    public p X;
    public final HashMap X0;
    public TL_stories.TL_premium_boostsStatus X1;
    public int Y;
    public TLRPC.TL_wallPaper Y0;
    public float Y1;
    public int Z;
    public TLRPC.TL_wallPaper Z0;
    public float Z1;
    public final c0c a;
    public final Runnable a0;
    public TLRPC.TL_wallPaper a1;
    public float a2;
    public final byte b;
    public boolean b0;
    public int b1;
    public float b2;
    public Scroller c;
    public n91 c0;
    public int c1;
    public boolean c2;
    public final boolean d;
    public FrameLayout d0;
    public int d1;
    public int d2;
    public c72 e;
    public TextView e0;
    public int e1;
    public ValueAnimator e2;
    public t7 f;
    public TextView f0;
    public int f1;
    public boolean f2;
    public final fyb g0;
    public int g1;
    public TextView g2;
    public TextView h;
    public final boolean h0;
    public int h1;
    public WeakReference h2;
    public final boolean i0;
    public int i1;
    public BitmapDrawable i2;
    public final boolean j0;
    public int j1;
    public si1 j2;
    public ArrayList k0;
    public int k1;
    public float k2;
    public rsc l0;
    public int l1;
    public ValueAnimator l2;
    public q4b m0;
    public int m1;
    public int n;
    public UndoView n0;
    public float n1;
    public FrameLayout o0;
    public float o1;
    public gg9 p0;
    public float p1;
    public t82 q0;
    public float q1;
    public Drawable r;
    public wt4 r0;
    public s0c r1;
    public int s;
    public db7 s0;
    public ip2 s1;
    public boolean t0;
    public AnimatorSet t1;
    public a u0;
    public final PorterDuff.Mode u1;
    public m7 v0;
    public int v1;
    public final eyb w;
    public wzb w0;
    public df0 w1;
    public boolean x;
    public w0c x0;
    public t6d x1;
    public final int y;
    public final q0c[] y0;
    public Bitmap y1;
    public q0c z0;
    public Bitmap z1;

    /* JADX WARN: Multi-variable type inference failed */
    public a1c(fyb fybVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        eyb i2;
        this.a = new c0c(this);
        this.d = true;
        this.n = 1;
        uxb uxbVar = new uxb(this, 0, false);
        this.T = uxbVar;
        uxb uxbVar2 = new uxb(this, 0, true);
        this.U = uxbVar2;
        uxb uxbVar3 = new uxb(this, 1, false);
        this.V = uxbVar3;
        uxb uxbVar4 = new uxb(this, 1, true);
        this.W = uxbVar4;
        this.Z = -1;
        this.a0 = new ozb(this, (byte) 0);
        this.y0 = new q0c[2];
        this.N0 = new FrameLayout[2];
        this.O0 = new TextView[2];
        this.P0 = new TextView[2];
        this.Q0 = new FrameLayout[2];
        this.X0 = new HashMap();
        this.n1 = 0.5f;
        this.p1 = 0.0f;
        this.u1 = PorterDuff.Mode.SRC_IN;
        this.A1 = 1.0f;
        this.I1 = "640_360";
        this.J1 = 1920;
        this.M1 = true;
        this.U1 = new kz4(getParentActivity(), new c09(this, (byte) 19));
        this.V1 = false;
        this.W1 = false;
        this.b = i;
        this.h0 = z3;
        this.g0 = fybVar;
        this.j0 = z;
        this.i0 = z2;
        if (i == 1) {
            i2 = fybVar.i(!z2);
            this.w = i2;
            if (i2 != null) {
                this.d = false;
                this.y = i2.c;
                this.E = i2.d;
                this.F = i2.e;
                this.G = i2.f;
                this.H = i2.g;
                this.I = i2.h;
                this.J = i2.i;
                this.K = i2.j;
                this.L = i2.k;
                this.M = i2.l;
                this.N = i2.m;
                this.O = i2.p;
                this.P = i2.o;
                this.Q = i2.n;
            }
        } else {
            if (i == 0) {
                this.d = false;
            }
            i2 = fybVar.i(false);
            this.w = i2;
            if (i2 != null) {
                this.Y0 = i2.s;
            }
        }
        if (i2 != null) {
            this.G1 = i2.q;
            if (!TextUtils.isEmpty(i2.o)) {
                this.n1 = i2.p;
            }
            gyb.M = gyb.A0();
            gyb.O = true;
            gyb.P = true;
            gyb.q(fybVar, false, false);
        }
        uv7.e().k(uv7.z4, new Object[0]);
        uxbVar.v = true;
        uxbVar3.v = true;
        uxbVar2.v = true;
        uxbVar4.v = true;
    }

    @Override // jt3
    public final void C(boolean z) {
        p1();
    }

    @Override // jt3
    public final void O(String str) {
        p1();
    }

    public final void O0() {
        AnimatorSet animatorSet = this.D0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.D0 = animatorSet2;
        boolean z = this.G1;
        q0c q0cVar = this.z0;
        byte b = 1;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(q0cVar, (Property<q0c, Float>) View.SCALE_X, this.A1), ObjectAnimator.ofFloat(this.z0, (Property<q0c, Float>) View.SCALE_Y, this.A1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(q0cVar, (Property<q0c, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.z0, (Property<q0c, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.z0, (Property<q0c, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.z0, (Property<q0c, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.D0.setInterpolator(f73.g);
        this.D0.addListener(new f0c(this, b));
        this.D0.start();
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
    public final void P0(boolean z) {
        long j;
        int i;
        boolean z2;
        boolean z3;
        File w;
        File file;
        Object obj;
        float f;
        boolean z4;
        TLRPC.TL_wallPaper tL_wallPaper;
        File file2;
        String str;
        int i2;
        TLRPC.TL_wallPaper tL_wallPaper2;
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
        TLRPC.UserFull Y1;
        byte b = 2;
        if (this.L1 < 0) {
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X1;
            if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < U0()) {
                getMessagesController().G0().b(this.L1, this.X1, new rzb(this, b));
                return;
            } else if (this.X1 == null) {
                return;
            }
        }
        if (!getUserConfig().p() && z) {
            showDialog(new ut8((e) this, 22, true));
            return;
        }
        fyb fybVar = gyb.I;
        String h = fybVar.h(null, this.H1);
        int i8 = 0;
        String h2 = this.H1 ? fybVar.h(null, false) : h;
        File e = h6d.e(h);
        Object obj3 = this.D1;
        if (obj3 instanceof TLRPC.TL_wallPaper) {
            Bitmap bitmap = this.z1;
            if (bitmap != null) {
                try {
                    h6d.c(bitmap, Bitmap.CompressFormat.JPEG, e);
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
            } else {
                ImageReceiver imageReceiver = this.z0.getImageReceiver();
                if (imageReceiver.E() || imageReceiver.n0 != null) {
                    try {
                        h6d.c(imageReceiver.n(), Bitmap.CompressFormat.JPEG, e);
                    } catch (Exception e3) {
                        cg4.g(e3, true);
                    }
                }
                z2 = false;
                if (!z2) {
                    TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) this.D1;
                    xf4.H(this.currentAccount);
                    try {
                        z2 = h6d.a(xf4.L(tL_wallPaper3.document, null, true, true), e);
                    } catch (Exception e4) {
                        cg4.g(e4, true);
                        z2 = false;
                    }
                }
                j = 0;
            }
            z2 = true;
            if (!z2) {
            }
            j = 0;
        } else if (obj3 instanceof d7d) {
            TLRPC.TL_wallPaper tL_wallPaper4 = this.Y0;
            if (tL_wallPaper4 == null || tL_wallPaper4.document == null) {
                j = 0;
            } else {
                try {
                    xf4.H(this.currentAccount);
                    j = 0;
                    try {
                        p6d.e(bp5.c(n6d.b(this.Y0)), new fib(xf4.L(this.Y0.document, null, true, true), (byte) 4));
                    } catch (Throwable th) {
                        th = th;
                        cg4.g(th, true);
                        z2 = true;
                        z3 = false;
                        i = 4;
                        if (this.H1) {
                        }
                        obj = this.D1;
                        int i9 = 45;
                        if (obj instanceof TLRPC.TL_wallPaper) {
                        }
                        byb bybVar = new byb();
                        bybVar.a = h2;
                        bybVar.b = h;
                        bybVar.c = str;
                        bybVar.i = this.H1;
                        bybVar.j = this.G1;
                        bybVar.d = i8;
                        bybVar.e = i4;
                        bybVar.f = i3;
                        bybVar.g = i5;
                        bybVar.h = i2;
                        if (this.O1) {
                        }
                        bybVar.k = this.n1;
                        obj2 = this.D1;
                        if (obj2 instanceof d7d) {
                        }
                        j2 = this.L1;
                        bybVar.n = j2;
                        if (j2 != j) {
                        }
                        bybVar.o = z;
                        oj7.s1(this.currentAccount).M4(file2, bybVar, str == null && this.L1 == j, 0L);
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
            if (obj3 instanceof e7d) {
                e7d e7dVar = (e7d) obj3;
                if (e7dVar.b != 0 || "t".equals(e7dVar.a)) {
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
                        if (!this.c2 || this.Z1 == this.a2) {
                            i = 4;
                            File file3 = e7dVar.e;
                            file = file3 != null ? file3 : e7dVar.d;
                        } else {
                            Bitmap createBitmap = Bitmap.createBitmap((int) this.b2, this.E1.getHeight(), Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(createBitmap);
                            i = 4;
                            canvas.translate(-((this.Z1 / this.Y1) * (this.E1.getWidth() - createBitmap.getWidth())), 0.0f);
                            canvas.drawBitmap(this.E1, 0.0f, 0.0f, (Paint) null);
                            File file4 = new File(xf4.A(4), Utilities.b.nextInt() + ".jpg");
                            e7dVar.d = file4;
                            h6d.c(createBitmap, Bitmap.CompressFormat.JPEG, file4);
                            createBitmap.recycle();
                            file = e7dVar.d;
                        }
                        z3 = file.equals(e);
                        if (z3) {
                            z2 = true;
                        } else {
                            try {
                                z2 = h6d.a(file, e);
                            } catch (Exception e6) {
                                e = e6;
                                cg4.g(e, true);
                                z2 = false;
                                if (this.H1) {
                                }
                                obj = this.D1;
                                int i92 = 45;
                                if (obj instanceof TLRPC.TL_wallPaper) {
                                }
                                byb bybVar2 = new byb();
                                bybVar2.a = h2;
                                bybVar2.b = h;
                                bybVar2.c = str;
                                bybVar2.i = this.H1;
                                bybVar2.j = this.G1;
                                bybVar2.d = i8;
                                bybVar2.e = i4;
                                bybVar2.f = i3;
                                bybVar2.g = i5;
                                bybVar2.h = i2;
                                if (this.O1) {
                                }
                                bybVar2.k = this.n1;
                                obj2 = this.D1;
                                if (obj2 instanceof d7d) {
                                }
                                j2 = this.L1;
                                bybVar2.n = j2;
                                if (j2 != j) {
                                }
                                bybVar2.o = z;
                                oj7.s1(this.currentAccount).M4(file2, bybVar2, str == null && this.L1 == j, 0L);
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
                        cg4.g(e, true);
                        z2 = false;
                        if (this.H1) {
                        }
                        obj = this.D1;
                        int i922 = 45;
                        if (obj instanceof TLRPC.TL_wallPaper) {
                        }
                        byb bybVar22 = new byb();
                        bybVar22.a = h2;
                        bybVar22.b = h;
                        bybVar22.c = str;
                        bybVar22.i = this.H1;
                        bybVar22.j = this.G1;
                        bybVar22.d = i8;
                        bybVar22.e = i4;
                        bybVar22.f = i3;
                        bybVar22.g = i5;
                        bybVar22.h = i2;
                        if (this.O1) {
                        }
                        bybVar22.k = this.n1;
                        obj2 = this.D1;
                        if (obj2 instanceof d7d) {
                        }
                        j2 = this.L1;
                        bybVar22.n = j2;
                        if (j2 != j) {
                        }
                        bybVar22.o = z;
                        oj7.s1(this.currentAccount).M4(file2, bybVar22, str == null && this.L1 == j, 0L);
                        if (z5) {
                        }
                        z7 = z6;
                        if (z7) {
                        }
                    }
                }
            } else {
                i = 4;
                if (obj3 instanceof av6) {
                    av6 av6Var = (av6) obj3;
                    TLRPC.Photo photo = av6Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize x = xf4.x(photo.sizes, this.J1, true, null, false);
                        xf4.H(this.currentAccount);
                        w = xf4.L(x, null, true, true);
                    } else {
                        w = ut5.w(av6Var.C);
                    }
                    try {
                        z2 = h6d.a(w, e);
                    } catch (Exception e8) {
                        cg4.g(e8, true);
                        z2 = false;
                    }
                    z3 = false;
                } else {
                    z2 = false;
                    z3 = false;
                }
            }
            if (this.H1) {
                try {
                    h6d.c(this.y1, Bitmap.CompressFormat.JPEG, h6d.e(h2));
                    z2 = true;
                } catch (Throwable th3) {
                    cg4.g(th3, true);
                    z2 = false;
                }
            }
            obj = this.D1;
            int i9222 = 45;
            if (obj instanceof TLRPC.TL_wallPaper) {
                tL_wallPaper = (TLRPC.TL_wallPaper) obj;
                z4 = z3;
                str = tL_wallPaper.slug;
                file2 = null;
                i3 = 0;
                f = 0.0f;
                i2 = 45;
                z5 = z2;
                i5 = 0;
                i4 = 0;
            } else if (obj instanceof d7d) {
                if ("d".equals(((d7d) obj).a)) {
                    i6 = 0;
                    i7 = 0;
                    str2 = "d";
                    f = 0.0f;
                    i4 = 0;
                } else {
                    TLRPC.TL_wallPaper tL_wallPaper5 = this.Y0;
                    String str3 = tL_wallPaper5 != null ? tL_wallPaper5.slug : "c";
                    int i10 = this.b1;
                    f = 0.0f;
                    i4 = this.d1;
                    i6 = this.e1;
                    i7 = this.f1;
                    i9222 = this.j1;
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
                tL_wallPaper = null;
                file2 = null;
            } else {
                f = 0.0f;
                if (obj instanceof e7d) {
                    e7d e7dVar2 = (e7d) obj;
                    String str5 = e7dVar2.a;
                    z4 = z3;
                    file2 = e7dVar2.d;
                    str = str5;
                    i2 = 45;
                    tL_wallPaper = null;
                } else {
                    if (obj instanceof av6) {
                        av6 av6Var2 = (av6) obj;
                        TLRPC.Photo photo2 = av6Var2.K;
                        if (photo2 != null) {
                            tL_wallPaper2 = null;
                            TLRPC.PhotoSize x2 = xf4.x(photo2.sizes, this.J1, true, null, false);
                            xf4.H(this.currentAccount);
                            w2 = xf4.L(x2, null, true, true);
                        } else {
                            tL_wallPaper2 = null;
                            w2 = ut5.w(av6Var2.C);
                        }
                        z4 = z3;
                        file2 = w2;
                        str = "";
                        tL_wallPaper = tL_wallPaper2;
                    } else {
                        z4 = z3;
                        tL_wallPaper = null;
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
            byb bybVar222 = new byb();
            bybVar222.a = h2;
            bybVar222.b = h;
            bybVar222.c = str;
            bybVar222.i = this.H1;
            bybVar222.j = this.G1;
            bybVar222.d = i8;
            bybVar222.e = i4;
            bybVar222.f = i3;
            bybVar222.g = i5;
            bybVar222.h = i2;
            if (this.O1) {
                float f3 = this.p1;
                if (f3 >= f) {
                    bybVar222.k = f3;
                    obj2 = this.D1;
                    if (obj2 instanceof d7d) {
                        d7d d7dVar = (d7d) obj2;
                        String str6 = ("c".equals(str) || "t".equals(str) || "d".equals(str)) ? null : str;
                        float f4 = d7dVar.h;
                        if (f4 < f && !gyb.I.o()) {
                            f4 *= -1.0f;
                        }
                        if (d7dVar.k != null && d7dVar.b == i8 && d7dVar.c == i4 && d7dVar.d == i3 && d7dVar.e == i5 && TextUtils.equals(d7dVar.a, str6) && d7dVar.f == i2 && (this.Y0 == null || Math.abs(f4 - this.n1) < 0.001f)) {
                            TLRPC.WallPaper wallPaper = d7dVar.k;
                            bybVar222.l = wallPaper.id;
                            bybVar222.m = wallPaper.access_hash;
                        }
                    }
                    j2 = this.L1;
                    bybVar222.n = j2;
                    if (j2 != j && (Y1 = getMessagesController().Y1(this.L1)) != null) {
                        bybVar222.t = Y1.wallpaper;
                    }
                    bybVar222.o = z;
                    oj7.s1(this.currentAccount).M4(file2, bybVar222, str == null && this.L1 == j, 0L);
                    if (z5) {
                        z6 = true;
                    } else {
                        if (this.L1 != j) {
                            if (file2 == null || getMessagesController().M2 != bybVar222) {
                                z8 = false;
                                hh2.e(this.currentAccount).s(this.L1, null, bybVar222, this.s0, new vc((byte) 10));
                            } else {
                                tL_wallPaper = new TLRPC.TL_wallPaper();
                                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                                tL_wallPaper.settings = tL_wallPaperSettings;
                                tL_wallPaperSettings.intensity = (int) (bybVar222.k * 100.0f);
                                tL_wallPaperSettings.blur = bybVar222.i;
                                tL_wallPaperSettings.motion = bybVar222.j;
                                tL_wallPaper.uploadingImage = file2.getAbsolutePath();
                                Bitmap createBitmap2 = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                                Canvas canvas2 = new Canvas(createBitmap2);
                                float max = Math.max(50.0f / this.z0.getMeasuredWidth(), 50.0f / this.z0.getMeasuredHeight());
                                canvas2.scale(max, max);
                                int measuredHeight = this.z0.getMeasuredHeight();
                                int measuredWidth = this.z0.getMeasuredWidth();
                                q0c q0cVar = this.z0;
                                if (measuredHeight > measuredWidth) {
                                    f2 = f;
                                    canvas2.translate(f2, (-(q0cVar.getMeasuredHeight() - this.z0.getMeasuredWidth())) / 2.0f);
                                } else {
                                    f2 = f;
                                    canvas2.translate((-(q0cVar.getMeasuredWidth() - this.z0.getMeasuredHeight())) / 2.0f, f2);
                                }
                                float f5 = this.p1;
                                this.p1 = f2;
                                this.z0.draw(canvas2);
                                this.p1 = f5;
                                Utilities.blurBitmap(createBitmap2, 3);
                                tL_wallPaper.stripedThumb = createBitmap2;
                                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                                tga.B(this.currentAccount);
                                tL_messageService.random_id = tga.D();
                                tL_messageService.dialog_id = this.L1;
                                tL_messageService.unread = true;
                                tL_messageService.out = true;
                                int i12 = getUserConfig().i();
                                tL_messageService.id = i12;
                                tL_messageService.local_id = i12;
                                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.L1));
                                if (bf2.T(M0)) {
                                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                    tL_messageService.from_id = tL_peerChannel;
                                    tL_peerChannel.channel_id = M0.id;
                                    TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                    tL_messageService.peer_id = tL_peerChannel2;
                                    tL_peerChannel2.channel_id = M0.id;
                                } else {
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_messageService.from_id = tL_peerUser;
                                    tL_peerUser.user_id = getUserConfig().e();
                                    TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                                    tL_messageService.peer_id = tL_peerUser2;
                                    tL_peerUser2.user_id = this.L1;
                                }
                                tL_messageService.flags |= 256;
                                tL_messageService.date = getConnectionsManager().getCurrentTime();
                                TLRPC.TL_messageActionSetChatWallPaper tL_messageActionSetChatWallPaper = new TLRPC.TL_messageActionSetChatWallPaper();
                                tL_messageService.action = tL_messageActionSetChatWallPaper;
                                tL_messageActionSetChatWallPaper.wallpaper = tL_wallPaper;
                                tL_messageActionSetChatWallPaper.for_both = z;
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(new db7(this.currentAccount, tL_messageService, false, false));
                                new ArrayList().add(tL_messageService);
                                oj7.s1(this.currentAccount).A5(0, this.L1, arrayList);
                                if (this.L1 >= j) {
                                    TLRPC.UserFull Y12 = getMessagesController().Y1(this.L1);
                                    if (Y12 != null) {
                                        Y12.wallpaper = tL_wallPaper;
                                        uv7.f(this.currentAccount).k(uv7.G0, Long.valueOf(this.L1), Y12);
                                    }
                                } else {
                                    TLRPC.ChatFull N0 = getMessagesController().N0(-this.L1);
                                    if (N0 != null) {
                                        N0.wallpaper = tL_wallPaper;
                                        uv7 f6 = uv7.f(this.currentAccount);
                                        z8 = false;
                                        Object[] objArr = new Object[i];
                                        objArr[0] = N0;
                                        objArr[1] = 0;
                                        Boolean bool = Boolean.FALSE;
                                        objArr[2] = bool;
                                        objArr[3] = bool;
                                        f6.k(uv7.V, objArr);
                                    }
                                }
                                z8 = false;
                            }
                            this.f2 = true;
                            z0c z0cVar = this.K1;
                            if (z0cVar != null) {
                                z0cVar.a(tL_wallPaper);
                            }
                            finishFragment();
                            z7 = z8;
                            if (z7) {
                                z0c z0cVar2 = this.K1;
                                if (z0cVar2 != null) {
                                    z0cVar2.a(tL_wallPaper);
                                }
                                finishFragment();
                                return;
                            }
                            return;
                        }
                        gyb.Z = getThemedColor(gyb.Wc);
                        gyb.I.v("t".equals(bybVar222.c) ? null : bybVar222);
                        z6 = true;
                        gyb.s1(true);
                        if (!z4) {
                            ut5.z().N(Utilities.a(e.getAbsolutePath()) + "@100_100");
                        }
                    }
                    z7 = z6;
                    if (z7) {
                    }
                }
            }
            bybVar222.k = this.n1;
            obj2 = this.D1;
            if (obj2 instanceof d7d) {
            }
            j2 = this.L1;
            bybVar222.n = j2;
            if (j2 != j) {
                bybVar222.t = Y1.wallpaper;
            }
            bybVar222.o = z;
            oj7.s1(this.currentAccount).M4(file2, bybVar222, str == null && this.L1 == j, 0L);
            if (z5) {
            }
            z7 = z6;
            if (z7) {
            }
        }
        z3 = false;
        i = 4;
        if (this.H1) {
        }
        obj = this.D1;
        int i92222 = 45;
        if (obj instanceof TLRPC.TL_wallPaper) {
        }
        byb bybVar2222 = new byb();
        bybVar2222.a = h2;
        bybVar2222.b = h;
        bybVar2222.c = str;
        bybVar2222.i = this.H1;
        bybVar2222.j = this.G1;
        bybVar2222.d = i8;
        bybVar2222.e = i4;
        bybVar2222.f = i3;
        bybVar2222.g = i5;
        bybVar2222.h = i2;
        if (this.O1) {
        }
        bybVar2222.k = this.n1;
        obj2 = this.D1;
        if (obj2 instanceof d7d) {
        }
        j2 = this.L1;
        bybVar2222.n = j2;
        if (j2 != j) {
        }
        bybVar2222.o = z;
        oj7.s1(this.currentAccount).M4(file2, bybVar2222, str == null && this.L1 == j, 0L);
        if (z5) {
        }
        z7 = z6;
        if (z7) {
        }
    }

    public final void Q0(boolean z) {
        byte b = this.b;
        if (b == 2) {
            if (z) {
                return;
            }
            finishFragment();
            return;
        }
        gyb.o();
        uv7.e().n(this, uv7.E4);
        eyb eybVar = this.w;
        if (b == 1) {
            if (this.i0) {
                eybVar.c = this.y;
                eybVar.d = this.E;
                eybVar.e = this.F;
                eybVar.f = this.G;
                eybVar.g = this.H;
                eybVar.h = this.I;
                eybVar.i = this.J;
                eybVar.j = this.K;
                eybVar.k = this.L;
                eybVar.l = this.M;
                eybVar.m = this.N;
                eybVar.n = this.Q;
                eybVar.o = this.P;
                eybVar.p = this.O;
            }
            gyb.x1(this.g0, false, true, false, false, false);
        } else {
            if (eybVar != null) {
                gyb.x1(this.g0, false, this.j0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).V(false, false);
            if (this.j0) {
                fyb fybVar = this.g0;
                if (fybVar.b != null && gyb.H.get(fybVar.k()) == null) {
                    new File(fybVar.b).delete();
                }
            }
        }
        if (z) {
            return;
        }
        finishFragment();
    }

    public final BitmapDrawable R0(Drawable drawable) {
        WeakReference weakReference = this.h2;
        if (weakReference != null && weakReference.get() == drawable) {
            return this.i2;
        }
        WeakReference weakReference2 = this.h2;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.h2 = null;
        if (drawable == null || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0) {
            this.i2 = null;
            return null;
        }
        this.h2 = new WeakReference(drawable);
        int intrinsicWidth = (int) ((drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) * 24.0f);
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, 24, Bitmap.Config.ARGB_8888);
        drawable.setBounds(0, 0, intrinsicWidth, 24);
        ColorFilter colorFilter = drawable.getColorFilter();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(1.3f);
        bm.o2(colorMatrix, 0.94f);
        drawable.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        drawable.draw(new Canvas(createBitmap));
        drawable.setColorFilter(colorFilter);
        Utilities.blurBitmap(createBitmap, 3);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getParentActivity().getResources(), createBitmap);
        this.i2 = bitmapDrawable;
        bitmapDrawable.setFilterBitmap(true);
        return this.i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0088, code lost:
    
        if (r0.p == r6.n1) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean S0(boolean z) {
        if (this.b == 1) {
            eyb eybVar = this.w;
            if (eybVar.c == this.y && eybVar.d == this.E && eybVar.e == this.F && eybVar.f == this.G && eybVar.g == this.H && eybVar.h == this.I && eybVar.i == this.J && eybVar.j == this.K && eybVar.k == this.L && eybVar.l == this.M && eybVar.m == this.N && Math.abs(eybVar.p - this.O) <= 0.001f && eybVar.n == this.Q) {
                String str = eybVar.o;
                TLRPC.TL_wallPaper tL_wallPaper = this.Y0;
                if (str.equals(tL_wallPaper != null ? tL_wallPaper.slug : "")) {
                    if (this.Y0 != null) {
                        if (eybVar.q == this.G1) {
                        }
                    }
                }
            }
            if (!z) {
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ki6.M0(2131745584, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = ki6.M0(2131745585, null);
            alertDialog$Builder.j(ki6.M0(2131745586, null), new qzb(this, (byte) 3));
            alertDialog$Builder.g(ki6.M0(2131747222, null), new qzb(this, (byte) 4));
            showDialog(deVar);
            return false;
        }
        return true;
    }

    public final void T0() {
        int themedColor;
        c72 c72Var = this.e;
        int i = 0;
        if (c72Var != null) {
            c72Var.I(getThemedColor(gyb.A8));
            this.e.O(getThemedColor(gyb.y8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(gyb.X5)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        yzb yzbVar = this.E0;
        if (yzbVar != null) {
            yzbVar.invalidate();
        }
        if (this.r1 != null) {
            ir5 ir5Var = this.parentLayout;
            if (ir5Var == null || ir5Var.getBottomSheet() == null) {
                setNavigationBarColor(getThemedColor(gyb.b5));
            } else {
                this.parentLayout.getBottomSheet().H(getThemedColor(gyb.b5));
                if (this.b == 2 && this.L1 != 0) {
                    this.parentLayout.getBottomSheet().t0(-16777216);
                }
            }
        }
        if (this.L0 != null) {
            int i2 = 0;
            while (true) {
                g6d[] g6dVarArr = this.L0;
                if (i2 >= g6dVarArr.length) {
                    break;
                }
                g6d g6dVar = g6dVarArr[i2];
                if (g6dVar != null) {
                    g6dVar.invalidate();
                }
                i2++;
            }
        }
        if (this.M0 != null) {
            while (true) {
                g6d[] g6dVarArr2 = this.M0;
                if (i >= g6dVarArr2.length) {
                    break;
                }
                g6d g6dVar2 = g6dVarArr2[i];
                if (g6dVar2 != null) {
                    g6dVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.g2;
        if (textView != null) {
            izb.X(textView, gyb.A6, this.a);
        }
        p pVar = this.X;
        if (pVar != null) {
            pVar.invalidate();
        }
        wt4 wt4Var = this.r0;
        if (wt4Var != null) {
            wt4Var.updateColors();
        }
    }

    public final int U0() {
        return bf2.U(this.currentAccount, -this.L1) ? getMessagesController().n4.p2.f() : getMessagesController().n4.h2.f();
    }

    public final ArrayList V0() {
        b20 b20Var = new b20(this, (byte) 22);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.l0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.m8));
        arrayList.add(new kzb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.w8));
        arrayList.add(new kzb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.x8));
        arrayList.add(new kzb(this.u0, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, gyb.A8));
        arrayList.add(new kzb(this.u0, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, gyb.y8));
        p pVar = this.X;
        if (pVar != null) {
            t7 t7Var = pVar.J;
            EditTextBoldCursor[] editTextBoldCursorArr = pVar.F;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new kzb(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.F6));
                arrayList.add(new kzb(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.e6));
                arrayList.add(new kzb(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.f6));
            }
            arrayList.add(new kzb(pVar.G, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.C5));
            if (t7Var != null) {
                b20 b20Var2 = new b20(pVar, (byte) 5);
                arrayList.add(new kzb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var2, gyb.A6));
                arrayList.add(new kzb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var2, gyb.y8));
                arrayList.add(new kzb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var2, gyb.z8));
                arrayList.add(new kzb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var2, gyb.A8));
            }
        }
        FrameLayout[] frameLayoutArr = this.N0;
        if (frameLayoutArr != null) {
            for (int i2 = 0; i2 < frameLayoutArr.length; i2++) {
            }
            for (int i3 = 0; i3 < this.Q0.length; i3++) {
            }
            for (int i4 = 0; i4 < this.P0.length; i4++) {
            }
            for (int i5 = 0; i5 < this.O0.length; i5++) {
            }
            uxb uxbVar = this.T;
            uxb uxbVar2 = this.V;
            arrayList.add(new kzb(this.w0, 0, new Class[]{yd2.class}, (Paint) null, new Drawable[]{uxbVar, uxbVar2}, (jzb) null, gyb.ob));
            arrayList.add(new kzb(this.w0, 0, new Class[]{yd2.class}, (Paint) null, new Drawable[]{uxbVar, uxbVar2}, (jzb) null, gyb.pb));
            arrayList.add(new kzb(this.w0, 0, new Class[]{yd2.class}, (Paint) null, new Drawable[]{uxbVar, uxbVar2}, (jzb) null, gyb.qb));
            arrayList.add(new kzb(this.w0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Hd));
            arrayList.add(new kzb(this.w0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Nb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((kzb) arrayList.get(i6)).n = this.a;
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x001a, code lost:
    
        if (r4 != r2.j) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x002c, code lost:
    
        r4 = r13.L;
        r9 = r13.N;
        r11 = r13.M;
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
    
        r5 = gyb.B0(gyb.ze);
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
    
        r5 = gyb.B0(gyb.Ae);
        r8 = r2.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0057, code lost:
    
        r5 = gyb.B0(gyb.Be);
        r8 = r2.m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0084, code lost:
    
        if (r2.n != r13.Q) goto L75;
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
    public final boolean W0(int i) {
        if (!this.i0) {
            eyb eybVar = this.w;
            if (i == 1 || i == 2) {
                long j = this.K;
                if (j == 0) {
                    int B0 = gyb.B0(gyb.ye);
                    int i2 = (int) eybVar.j;
                    if (i2 == 0) {
                        i2 = B0;
                    }
                }
            }
            if (i == 1 || i == 3) {
                if (this.y == eybVar.d) {
                    int i3 = eybVar.e;
                    int i4 = this.F;
                    if (i4 == 0 ? i3 == 0 || i3 == eybVar.c : i4 == i3) {
                        int i5 = eybVar.f;
                        int i6 = this.G;
                        if (i6 == 0 ? i5 == 0 : i6 == i5) {
                            int i7 = eybVar.g;
                            int i8 = this.H;
                            if (i8 == 0 ? i7 == 0 : i8 == i7) {
                                int i9 = eybVar.h;
                                int i10 = this.I;
                                if (i10 == 0 ? i9 == 0 : i10 == i9) {
                                    if (this.J == eybVar.i) {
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

    public boolean X0() {
        ir5 ir5Var = this.parentLayout;
        return (ir5Var == null || ir5Var.getBottomSheet() == null) ? false : true;
    }

    public final void Y0() {
        di8 di8Var = this.S1;
        if (di8Var != null) {
            di8Var.invalidate();
        }
        FrameLayout frameLayout = this.A0;
        if (frameLayout != null) {
            int childCount = frameLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.A0.getChildAt(i).invalidate();
            }
        }
        FrameLayout frameLayout2 = this.B0;
        if (frameLayout2 != null) {
            int childCount2 = frameLayout2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                this.B0.getChildAt(i2).invalidate();
            }
        }
        if (this.L0 != null) {
            int i3 = 0;
            while (true) {
                g6d[] g6dVarArr = this.L0;
                if (i3 >= g6dVarArr.length) {
                    break;
                }
                g6d g6dVar = g6dVarArr[i3];
                if (g6dVar != null) {
                    g6dVar.setDimAmount(this.O1 ? this.p1 * this.q1 : 0.0f);
                    this.L0[i3].invalidate();
                }
                i3++;
            }
        }
        if (this.p0 != null) {
            for (int i4 = 0; i4 < this.p0.getChildCount(); i4++) {
                View childAt = this.p0.getChildAt(i4);
                if (childAt instanceof lm1) {
                    j1((lm1) childAt);
                    childAt.invalidate();
                }
            }
        }
        if (this.w0 != null) {
            for (int i5 = 0; i5 < this.w0.getChildCount(); i5++) {
                View childAt2 = this.w0.getChildAt(i5);
                if (childAt2 instanceof lm1) {
                    j1((lm1) childAt2);
                    childAt2.invalidate();
                }
            }
        }
        r0c r0cVar = this.B1;
        if (r0cVar != null) {
            r0cVar.invalidate();
        }
        r0c r0cVar2 = this.C1;
        if (r0cVar2 != null) {
            r0cVar2.invalidate();
        }
        yzb yzbVar = this.E0;
        if (yzbVar != null) {
            yzbVar.invalidate();
        }
    }

    public final void Z0(ii1 ii1Var) {
        if (getParentActivity() == null) {
            return;
        }
        eb6 eb6Var = new eb6(23, this.currentAccount, this.a, getParentActivity(), this);
        eb6Var.m1(ii1Var);
        eb6Var.l1(this.X1, true);
        eb6Var.n1(this.L1);
        if (!X0()) {
            eb6Var.H2 = new ozb(this, (byte) 1);
        }
        showDialog(eb6Var);
    }

    public final void a1() {
        fyb fybVar = gyb.M;
        if (fybVar == null) {
            return;
        }
        int i = fybVar.a0;
        eyb i2 = i >= 0 ? (eyb) fybVar.b0.get(i) : fybVar.i(false);
        if (this.w != null) {
            c1();
            gyb.x1(this.g0, true, false, false, false, false);
            if (gyb.M != null) {
                gyb.O = false;
                gyb.P = false;
                gyb.M = null;
            }
            gyb.q(this.g0, true, this.h0);
            ((ActionBarLayout) this.parentLayout).V(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).V(false, false);
            File file = new File(this.g0.b);
            fyb fybVar2 = this.g0;
            gyb.r(file, fybVar2.a, fybVar2.G, false);
            oj7.s1(this.g0.F).J4(this.g0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.g0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            uv7.e().k(uv7.u4, fybVar, i2, Boolean.valueOf(this.j0));
        }
        gyb.L1(eVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.c5));
        hashSet.add(Integer.valueOf(gyb.b5));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.Yb));
        hashSet.add(Integer.valueOf(gyb.Zd));
        hashSet.add(Integer.valueOf(gyb.dc));
        hashSet.add(Integer.valueOf(gyb.Yd));
        hashSet.add(Integer.valueOf(gyb.Qb));
        hashSet.add(Integer.valueOf(gyb.Ld));
        hashSet.add(Integer.valueOf(gyb.Ob));
        hashSet.add(Integer.valueOf(gyb.Jd));
        hashSet.add(Integer.valueOf(gyb.Lb));
        hashSet.add(Integer.valueOf(gyb.Fd));
        hashSet.add(Integer.valueOf(gyb.dd));
        hashSet.add(Integer.valueOf(gyb.xb));
        hashSet.add(Integer.valueOf(gyb.wb));
        hashSet.add(Integer.valueOf(gyb.vb));
        hashSet.add(Integer.valueOf(gyb.ub));
        hashSet.add(Integer.valueOf(gyb.Qc));
        hashSet.add(Integer.valueOf(gyb.Pc));
        hashSet.add(Integer.valueOf(gyb.nb));
        hashSet.add(Integer.valueOf(gyb.mb));
        hashSet.add(Integer.valueOf(gyb.lb));
        hashSet.add(Integer.valueOf(gyb.na));
        hashSet.add(Integer.valueOf(gyb.Oc));
        hashSet.add(Integer.valueOf(gyb.la));
        hashSet.add(Integer.valueOf(gyb.F6));
        hashSet.add(Integer.valueOf(gyb.Ej));
        hashSet.add(Integer.valueOf(gyb.Cj));
        hashSet.add(Integer.valueOf(gyb.De));
        hashSet.add(Integer.valueOf(gyb.Ee));
        hashSet.add(Integer.valueOf(gyb.m8));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.v8));
    }

    public final /* synthetic */ void b1(TLObject tLObject) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        boolean z = tLObject instanceof TL_account.TL_wallPapers;
        eyb eybVar = this.w;
        byte b = 0;
        if (z) {
            TL_account.TL_wallPapers tL_wallPapers = (TL_account.TL_wallPapers) tLObject;
            this.W0.clear();
            HashMap hashMap = this.X0;
            hashMap.clear();
            int size = tL_wallPapers.wallpapers.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                if (tL_wallPapers.wallpapers.get(i) instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) tL_wallPapers.wallpapers.get(i);
                    if (tL_wallPaper2.pattern) {
                        TLRPC.Document document = tL_wallPaper2.document;
                        if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                            this.W0.add(tL_wallPaper2);
                            hashMap.put(Long.valueOf(tL_wallPaper2.document.id), tL_wallPaper2);
                        }
                        if (eybVar != null && (str = eybVar.o) != null && str.equals(tL_wallPaper2.slug)) {
                            this.Y0 = tL_wallPaper2;
                            h1(false);
                            p1();
                        } else if (eybVar == null) {
                            TLRPC.TL_wallPaper tL_wallPaper3 = this.Y0;
                            if (tL_wallPaper3 != null) {
                                String str2 = tL_wallPaper3.slug;
                                if (str2 != null) {
                                    if (!str2.equals(tL_wallPaper2.slug)) {
                                    }
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (!z2 && (tL_wallPaper = this.Y0) != null) {
                this.W0.add(0, tL_wallPaper);
            }
            y0c y0cVar = this.S0;
            if (y0cVar != null) {
                y0cVar.f();
            }
            cm7.a0(this.currentAccount).t1(1, tL_wallPapers.wallpapers);
        }
        if (this.Y0 != null || eybVar == null || TextUtils.isEmpty(eybVar.o)) {
            return;
        }
        TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
        TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
        tL_inputWallPaperSlug.slug = eybVar.o;
        getwallpaper.wallpaper = tL_inputWallPaperSlug;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(getwallpaper, new uzb(this, b)), this.classGuid);
    }

    public final void c1() {
        TLRPC.TL_wallPaper tL_wallPaper;
        eyb eybVar = this.w;
        if (eybVar == null || TextUtils.isEmpty(eybVar.o) || (tL_wallPaper = this.Y0) == null || tL_wallPaper.document == null) {
            return;
        }
        try {
            xf4.H(this.currentAccount);
            p6d.e(bp5.c(eybVar.o), new fib(xf4.L(this.Y0.document, null, true, true), (byte) 3));
        } catch (Throwable th) {
            cg4.g(th, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (r7.pattern == false) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0fa7  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0e12  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0834  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x08b7  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x090f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x08d0  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x091b A[EDGE_INSN: B:248:0x091b->B:249:0x091b BREAK  A[LOOP:2: B:198:0x0830->B:225:0x090f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0924  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0a47  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0da3  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0dad  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0a54  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0a44  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x082a  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01a0 A[LOOP:0: B:45:0x019c->B:47:0x01a0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01cb A[EDGE_INSN: B:48:0x01cb->B:49:0x01cb BREAK  A[LOOP:0: B:45:0x019c->B:47:0x01a0], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0e0f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0e4f  */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v19 */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        boolean z;
        ir5 ir5Var;
        final byte b;
        byte b2;
        int i;
        q0c[] q0cVarArr;
        boolean z2;
        int i2;
        float f;
        int i3;
        fyb fybVar;
        int i4;
        Object obj;
        int i5;
        byte b3;
        byte b4;
        int i6;
        final int i7;
        c0c c0cVar;
        byte b5;
        byte b6;
        byte b7;
        final int i8;
        FrameLayout.LayoutParams e;
        float f2;
        float f3;
        Rect rect;
        ?? r6;
        final byte b8;
        ir5 ir5Var2;
        int i9;
        this.T.p = getResourceProvider();
        this.U.p = getResourceProvider();
        this.V.p = getResourceProvider();
        this.W.p = getResourceProvider();
        byte b9 = 1;
        this.hasOwnBackground = true;
        s0c s0cVar = this.r1;
        byte b10 = 0;
        boolean z3 = (s0cVar == null || this.L1 == 0) ? false : true;
        this.N1 = z3;
        if (z3) {
            Object obj2 = this.D1;
            if (!(obj2 instanceof e7d)) {
                if (obj2 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                    if (tL_wallPaper.document != null) {
                    }
                }
            }
            z = true;
            this.O1 = z;
            if (z) {
                this.q1 = s0cVar.a() ? 1.0f : 0.0f;
            }
            ir5Var = this.parentLayout;
            if (ir5Var != null && ((ActionBarLayout) ir5Var).x()) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.o0 = new FrameLayout(context);
            b = 3;
            if (this.O1 && joa.R < 3) {
                bm.g3(new ozb(this, b), 2000L);
            }
            this.actionBar.x().a(0, R.drawable.outline_header_search).M().K(new m0c()).setSearchFieldHint(ki6.L0(2131745476));
            this.actionBar.setBackButtonDrawable(new p87());
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitle(ki6.L0(2131743728));
            nib nibVar = new nib(b, context, this);
            this.o0 = nibVar;
            izb.h(gyb.X5, getResourceProvider(), nibVar);
            this.o0.addView(this.actionBar, l3f.c(-2.0f, -1));
            gg9 gg9Var = new gg9(context);
            this.p0 = gg9Var;
            gg9Var.setVerticalScrollBarEnabled(true);
            this.p0.setItemAnimator(null);
            this.p0.setLayoutAnimation(null);
            this.p0.setLayoutManager(new qb6(1, false));
            final byte b11 = 2;
            this.p0.setVerticalScrollbarPosition(!ki6.a0 ? 1 : 2);
            gg9 gg9Var2 = this.p0;
            b2 = this.b;
            gg9Var2.setPadding(0, 0, 0, bm.M(b2 == 0 ? 12.0f : 0.0f));
            this.p0.setOnItemClickListener(new m5(b10));
            this.o0.addView(this.p0, l3f.e(-1, -1, 51));
            wt4 wt4Var = new wt4(context, this.resourceProvider);
            this.r0 = wt4Var;
            wt4Var.setImageResource(R.drawable.floating_pencil);
            this.o0.addView(this.r0, wt4.b());
            t82 t82Var = new t82(context);
            this.q0 = t82Var;
            this.p0.setAdapter(t82Var);
            this.v0 = new m7(b, context, this);
            this.x0 = new w0c(this, context);
            this.u0 = createActionBar(context);
            if (bm.R1()) {
                this.u0.setOccupyStatusBar(false);
            }
            this.u0.setBackButtonDrawable(new pe0(false));
            this.u0.setActionBarMenuOnItemClick(new p0c(this));
            i = 0;
            while (true) {
                q0cVarArr = this.y0;
                if (i < 2) {
                    break;
                }
                q0cVarArr[i] = new q0c(this, (Activity) getContext());
                this.v0.addView(q0cVarArr[i], l3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                i++;
            }
            q0c q0cVar = q0cVarArr[0];
            this.z0 = q0cVar;
            q0cVar.setVisibility(0);
            q0cVarArr[1].setVisibility(8);
            if (b2 == 2) {
                this.z0.getImageReceiver().h1 = new qzb(this, b10);
            }
            z2 = this.x0.e;
            byte b12 = 5;
            fyb fybVar2 = this.g0;
            if (!z2) {
                this.u0.setTitle("Telegram Beta Chat");
                this.u0.setSubtitle(ki6.G(505, "Members", new Object[0]));
            } else if (b2 == 2) {
                long j = this.L1;
                a aVar = this.u0;
                if (j != 0) {
                    aVar.setTitle(ki6.L0(2131742409));
                } else {
                    aVar.setTitle(ki6.L0(2131753727));
                }
                s6 x = this.u0.x();
                Object obj3 = this.D1;
                if ((obj3 instanceof e7d) && ((e7d) obj3).e != null) {
                    x.a(7, R.drawable.msg_header_draw);
                }
                if (this.L1 == 0) {
                    boolean z4 = o21.a;
                    Object obj4 = this.D1;
                    if (((obj4 instanceof d7d) && !"d".equals(((d7d) obj4).a)) || (this.D1 instanceof TLRPC.TL_wallPaper)) {
                        x.a(5, R.drawable.msg_header_share);
                    }
                }
                if (this.L1 != 0 && this.N1) {
                    gb9 gb9Var = new gb9(R.raw.sun, bm.M(28.0f), bm.M(28.0f), true, null);
                    this.P1 = gb9Var;
                    this.Q1 = x.c(6, gb9Var);
                    this.P1.h = true;
                    s0c s0cVar2 = this.r1;
                    if (s0cVar2 == null || s0cVar2.a()) {
                        this.P1.I(35);
                        this.P1.L(36);
                    } else {
                        this.P1.L(0);
                        this.P1.I(0);
                    }
                    this.P1.a0 = true;
                    int t0 = gyb.t0(gyb.D9);
                    this.P1.M(t0, "Sunny");
                    this.P1.M(t0, "Path 6");
                    this.P1.M(t0, "Path");
                    this.P1.M(t0, "Path 5");
                    this.P1.j();
                }
            } else if (b2 == 1) {
                s6 x2 = this.u0.x();
                this.f = x2.d(4, ki6.L0(2131745586));
                c72 c72Var = new c72(this, context, x2);
                this.e = c72Var;
                c72Var.setSubMenuOpenSide(1);
                this.e.g(2, ki6.L0(2131751975));
                this.e.g(1, ki6.L0(2131751974));
                this.e.g(3, ki6.L0(2131751973));
                c72 c72Var2 = this.e;
                c72Var2.S = false;
                c72Var2.setForceSmoothKeyboard(true);
                this.u0.addView(this.e, l3f.d(-2, -1.0f, 51, bm.R1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
                this.e.setOnClickListener(new View.OnClickListener(this) { // from class: pzb
                    public final /* synthetic */ a1c b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b13 = b11;
                        a1c a1cVar = this.b;
                        switch (b13) {
                            case 0:
                                a1cVar.Q0(false);
                                break;
                            case 1:
                                a1cVar.a1();
                                break;
                            case 2:
                                a1cVar.e.U(null, null);
                                break;
                            case 3:
                                a1cVar.P0(false);
                                break;
                            default:
                                a1cVar.P0(true);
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
                int i10 = gyb.u8;
                izb.X(textView2, i10, getResourceProvider());
                this.h.setTypeface(bm.o());
                this.h.setText(ki6.L0(2131751974));
                Drawable mutate = context.getResources().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                izb.x(this.h, mutate, i10, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                this.h.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
                this.h.setCompoundDrawablePadding(bm.M(4.0f));
                this.h.setPadding(0, 0, bm.M(10.0f), 0);
                this.e.addView(this.h, l3f.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 1.0f));
            } else {
                TLRPC.TL_theme tL_theme = fybVar2.G;
                String l = tL_theme != null ? tL_theme.title : fybVar2.l();
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf >= 0) {
                    l = l.substring(0, lastIndexOf);
                }
                this.u0.setTitle(l);
                TLRPC.TL_theme tL_theme2 = fybVar2.G;
                if (tL_theme2 == null || (i2 = tL_theme2.installs_count) <= 0) {
                    this.u0.setSubtitle(ki6.w((System.currentTimeMillis() / 1000) - 3600, null));
                } else {
                    this.u0.setSubtitle(ki6.G(i2, "ThemeInstallCount", new Object[0]));
                }
            }
            this.w0 = new wzb(this, context);
            xzb xzbVar = new xzb(this);
            xzbVar.C = false;
            this.w0.setItemAnimator(xzbVar);
            this.w0.setVerticalScrollBarEnabled(true);
            this.w0.setOverScrollMode(2);
            wzb wzbVar = this.w0;
            if (b2 != 2) {
                wzbVar.setPadding(0, bm.M(4.0f), 0, (bm.M(72 + ((this.M1 || this.L1 <= 0) ? 0 : 58)) - 12) + (X0() ? bm.n : 0));
            } else if (b2 == 1) {
                wzbVar.setPadding(0, bm.M(4.0f), 0, bm.M(16.0f));
            } else {
                wzbVar.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
            }
            this.w0.setClipToPadding(false);
            this.w0.setLayoutManager(new qb6(1, true));
            this.w0.setVerticalScrollbarPosition(!ki6.a0 ? 1 : 2);
            m7 m7Var = this.v0;
            wzb wzbVar2 = this.w0;
            if (b2 != 1) {
                m7Var.addView(wzbVar2, l3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 273.0f));
                this.w0.setOnItemClickListener(new qzb(this, b9));
                f = 16.0f;
                i3 = -1;
            } else {
                f = 16.0f;
                i3 = -1;
                m7Var.addView(wzbVar2, l3f.e(-1, -1, 51));
            }
            this.w0.setOnScrollListener(new r8b(this, b12));
            this.v0.addView(this.u0, l3f.c(-2.0f, i3));
            t6d t6dVar = new t6d(context);
            this.x1 = t6dVar;
            t6dVar.n = new qzb(this, b11);
            eyb eybVar = this.w;
            if (b2 != 1 || b2 == 2) {
                if (b2 != 2) {
                    yzb yzbVar = new yzb(this, context, X0());
                    this.E0 = yzbVar;
                    yzbVar.setWillNotDraw(false);
                    i4 = 2;
                    this.E0.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f) + (X0() ? bm.n : 0));
                    this.v0.addView(this.E0, l3f.e(-1, 0, 81));
                    r0c r0cVar = new r0c(this, context);
                    this.B1 = r0cVar;
                    v9f.b(r0cVar, 0.033f, 1.2f);
                    n1(false);
                    this.B1.setOnClickListener(new View.OnClickListener(this) { // from class: pzb
                        public final /* synthetic */ a1c b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b13 = b;
                            a1c a1cVar = this.b;
                            switch (b13) {
                                case 0:
                                    a1cVar.Q0(false);
                                    break;
                                case 1:
                                    a1cVar.a1();
                                    break;
                                case 2:
                                    a1cVar.e.U(null, null);
                                    break;
                                case 3:
                                    a1cVar.P0(false);
                                    break;
                                default:
                                    a1cVar.P0(true);
                                    break;
                            }
                        }
                    });
                    fybVar = fybVar2;
                    if (this.L1 <= 0 || this.M1 || this.s0 != null) {
                        this.E0.addView(this.B1, l3f.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    } else {
                        r0c r0cVar2 = new r0c(this, context);
                        this.C1 = r0cVar2;
                        v9f.b(r0cVar2, 0.033f, 1.2f);
                        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.L1));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
                        if (!getUserConfig().p()) {
                            spannableStringBuilder.append((CharSequence) "l ");
                            spannableStringBuilder.setSpan(new ip2(R.drawable.msg_mini_lock3), 0, 1, 33);
                        }
                        spannableStringBuilder.append((CharSequence) ki6.Z(2131754196, wlc.r(X1)));
                        this.C1.c(spannableStringBuilder);
                        try {
                            r0c r0cVar3 = this.C1;
                            r0cVar3.c(ry3.l(r0cVar3.a(), this.C1.a.g(), false));
                        } catch (Exception unused) {
                        }
                        final byte b13 = 4;
                        this.C1.setOnClickListener(new View.OnClickListener(this) { // from class: pzb
                            public final /* synthetic */ a1c b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b132 = b13;
                                a1c a1cVar = this.b;
                                switch (b132) {
                                    case 0:
                                        a1cVar.Q0(false);
                                        break;
                                    case 1:
                                        a1cVar.a1();
                                        break;
                                    case 2:
                                        a1cVar.e.U(null, null);
                                        break;
                                    case 3:
                                        a1cVar.P0(false);
                                        break;
                                    default:
                                        a1cVar.P0(true);
                                        break;
                                }
                            }
                        });
                        this.E0.addView(this.B1, l3f.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 58.0f));
                        this.E0.addView(this.C1, l3f.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    }
                    if (this.O1) {
                        di8 di8Var = new di8(this, (Activity) getContext());
                        this.S1 = di8Var;
                        di8Var.setPadding(bm.M(f), bm.M(f), bm.M(f), bm.M(f));
                        this.v0.addView(this.S1, l3f.e(uv7.y3, 76, 49));
                        zzb zzbVar = new zzb(getContext(), 3);
                        this.T1 = zzbVar;
                        zzbVar.c(this.p1);
                        this.T1.b();
                        zzb zzbVar2 = this.T1;
                        zzbVar2.h = new rzb(this, b10);
                        this.S1.addView(zzbVar2);
                        s0c s0cVar3 = this.r1;
                        if (s0cVar3 != null) {
                            this.T1.setVisibility(s0cVar3.a() ? 0 : 8);
                            this.T1.setAlpha(this.r1.a() ? 1.0f : 0.0f);
                            this.T1.c(this.r1.a() ? this.p1 : 0.0f);
                        }
                    }
                } else {
                    fybVar = fybVar2;
                    i4 = 2;
                }
                Rect rect2 = new Rect();
                Drawable e2 = o40.e(context, R.drawable.sheet_shadow_round);
                this.r = e2;
                e2.getPadding(rect2);
                Drawable drawable = this.r;
                int themedColor = getThemedColor(gyb.X5);
                this.s = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                ss9.o(new TextPaint(1), bm.M(14.0f));
                obj = this.D1;
                if (b2 != 1 || (obj instanceof d7d)) {
                    if ((obj instanceof d7d) || !"d".equals(((d7d) obj).a)) {
                        i5 = 3;
                        String[] strArr = new String[i5];
                        int[] iArr = new int[i5];
                        this.L0 = new g6d[i5];
                        if (i5 != 0) {
                            this.A0 = new FrameLayout(context);
                            if (b2 == 1 || (this.D1 instanceof d7d)) {
                                strArr[0] = ki6.L0(2131753731);
                                strArr[1] = ki6.L0(2131753728);
                                strArr[i4] = ki6.L0(2131753729);
                            } else {
                                strArr[0] = ki6.L0(2131753736);
                                strArr[1] = ki6.L0(2131753729);
                            }
                            i6 = 0;
                            int i11 = 0;
                            while (true) {
                                b3 = b9;
                                if (i11 >= i5) {
                                    break;
                                }
                                int ceil = (int) Math.ceil(r4.measureText(strArr[i11]));
                                iArr[i11] = ceil;
                                i6 = Math.max(i6, ceil);
                                i11++;
                                b9 = b3;
                                b2 = b2;
                            }
                            b4 = b2;
                            a0c a0cVar = new a0c(this, context, (byte) 0);
                            this.F0 = a0cVar;
                            a0cVar.setWillNotDraw(false);
                            this.F0.setVisibility(this.d1 != 0 ? 0 : 4);
                            this.F0.setScaleX(this.d1 != 0 ? 1.0f : 0.1f);
                            this.F0.setScaleY(this.d1 != 0 ? 1.0f : 0.1f);
                            this.F0.setAlpha(this.d1 != 0 ? 1.0f : 0.0f);
                            this.F0.setTag(this.d1 != 0 ? Integer.valueOf(b3) : null);
                            this.A0.addView(this.F0, l3f.e(48, 48, 17));
                            this.F0.setOnClickListener(new b0c(this, b10));
                            ImageView imageView = new ImageView(context);
                            this.H0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.H0.setImageResource(R.drawable.bg_rotate_large);
                            this.F0.addView(this.H0, l3f.e(-2, -2, 17));
                        } else {
                            b3 = 1;
                            b4 = b2;
                            i6 = 0;
                        }
                        i7 = 0;
                        while (true) {
                            c0cVar = this.a;
                            if (i7 >= i5) {
                                break;
                            }
                            byte b14 = b4;
                            fyb fybVar3 = fybVar;
                            this.L0[i7] = new g6d(context, ((b14 == b3 || (this.D1 instanceof d7d)) && i7 == 0) ? false : true, this.z0, c0cVar);
                            this.L0[i7].setBackgroundColor(this.b1);
                            g6d g6dVar = this.L0[i7];
                            String str = strArr[i7];
                            int i12 = iArr[i7];
                            g6dVar.h = str;
                            g6dVar.n = i12;
                            g6dVar.r = i6;
                            int i13 = 1;
                            if (b14 != 1) {
                                if (this.D1 instanceof d7d) {
                                    i13 = 1;
                                } else {
                                    g6dVar.a(i7 == 0 ? this.H1 : this.G1, false);
                                    int M = bm.M(56.0f) + i6;
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, -2);
                                    layoutParams.gravity = 17;
                                    if (i5 != 3) {
                                        if (i7 == 0 || i7 == 2) {
                                            layoutParams.leftMargin = bm.M(10.0f) + (M / 2);
                                        } else {
                                            layoutParams.rightMargin = bm.M(10.0f) + (M / 2);
                                        }
                                    } else if (i7 == 1) {
                                        layoutParams.leftMargin = bm.M(10.0f) + (M / 2);
                                    } else {
                                        layoutParams.rightMargin = bm.M(10.0f) + (M / 2);
                                    }
                                    this.A0.addView(this.L0[i7], layoutParams);
                                    final g6d g6dVar2 = this.L0[i7];
                                    final byte b15 = 0;
                                    g6dVar2.setOnClickListener(new View.OnClickListener(this) { // from class: szb
                                        public final /* synthetic */ a1c b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b16 = b15;
                                            g6d g6dVar3 = g6dVar2;
                                            int i14 = i7;
                                            a1c a1cVar = this.b;
                                            switch (b16) {
                                                case 0:
                                                    byte b17 = a1cVar.b;
                                                    FrameLayout[] frameLayoutArr = a1cVar.N0;
                                                    if (a1cVar.A0.getAlpha() == 1.0f && a1cVar.t1 == null) {
                                                        if ((b17 != 1 && !(a1cVar.D1 instanceof d7d)) || i14 != 2) {
                                                            if (i14 != 1 || (b17 != 1 && !(a1cVar.D1 instanceof d7d))) {
                                                                if (!(a1cVar.D1 instanceof d7d)) {
                                                                    if (b17 != 1) {
                                                                        g6dVar3.a(!g6dVar3.w, true);
                                                                        boolean z5 = g6dVar3.w;
                                                                        if (i14 != 0) {
                                                                            a1cVar.G1 = z5;
                                                                            a1cVar.x1.b(z5);
                                                                            a1cVar.O0();
                                                                            break;
                                                                        } else {
                                                                            a1cVar.H1 = z5;
                                                                            if (z5) {
                                                                                a1cVar.z0.getImageReceiver().V0 = true;
                                                                            }
                                                                            a1cVar.o1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    a1cVar.l1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (a1cVar.L0[1].w) {
                                                                    a1cVar.a1 = a1cVar.Y0;
                                                                    a1cVar.z0.setImageDrawable(null);
                                                                    a1cVar.Y0 = null;
                                                                    a1cVar.G1 = false;
                                                                    a1cVar.p1();
                                                                    a1cVar.O0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b17 == 1) {
                                                                            a1cVar.l1(0, true, true);
                                                                        } else {
                                                                            a1cVar.l1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    a1cVar.f1(a1cVar.a1 != null ? -1 : 0);
                                                                    if (b17 == 1) {
                                                                        a1cVar.l1(1, true, true);
                                                                    } else {
                                                                        a1cVar.l1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                a1cVar.L0[1].a(a1cVar.Y0 != null, true);
                                                                a1cVar.t1();
                                                                a1cVar.R0.m1();
                                                                a1cVar.r1();
                                                                break;
                                                            }
                                                        } else {
                                                            g6dVar3.a(!g6dVar3.w, true);
                                                            boolean z6 = g6dVar3.w;
                                                            a1cVar.G1 = z6;
                                                            a1cVar.x1.b(z6);
                                                            a1cVar.O0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (a1cVar.B0.getAlpha() == 1.0f && i14 == 0) {
                                                        g6dVar3.a(!g6dVar3.w, true);
                                                        a1cVar.w.i = g6dVar3.w;
                                                        gyb.r1(true, true);
                                                        a1cVar.w0.m1();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    if (i7 != 2) {
                                        this.L0[i7].setAlpha(0.0f);
                                        this.L0[i7].setVisibility(4);
                                    }
                                    i7++;
                                    b4 = b14;
                                    fybVar = fybVar3;
                                    i4 = 2;
                                    b3 = 1;
                                }
                            }
                            if (i7 == i13) {
                                g6dVar.a((this.Y0 == null && (eybVar == null || TextUtils.isEmpty(eybVar.o))) ? false : true, false);
                            } else if (i7 == i4) {
                                g6dVar.a(this.G1, false);
                            }
                            int M2 = bm.M(56.0f) + i6;
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(M2, -2);
                            layoutParams2.gravity = 17;
                            if (i5 != 3) {
                            }
                            this.A0.addView(this.L0[i7], layoutParams2);
                            final g6d g6dVar22 = this.L0[i7];
                            final byte b152 = 0;
                            g6dVar22.setOnClickListener(new View.OnClickListener(this) { // from class: szb
                                public final /* synthetic */ a1c b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b16 = b152;
                                    g6d g6dVar3 = g6dVar22;
                                    int i14 = i7;
                                    a1c a1cVar = this.b;
                                    switch (b16) {
                                        case 0:
                                            byte b17 = a1cVar.b;
                                            FrameLayout[] frameLayoutArr = a1cVar.N0;
                                            if (a1cVar.A0.getAlpha() == 1.0f && a1cVar.t1 == null) {
                                                if ((b17 != 1 && !(a1cVar.D1 instanceof d7d)) || i14 != 2) {
                                                    if (i14 != 1 || (b17 != 1 && !(a1cVar.D1 instanceof d7d))) {
                                                        if (!(a1cVar.D1 instanceof d7d)) {
                                                            if (b17 != 1) {
                                                                g6dVar3.a(!g6dVar3.w, true);
                                                                boolean z5 = g6dVar3.w;
                                                                if (i14 != 0) {
                                                                    a1cVar.G1 = z5;
                                                                    a1cVar.x1.b(z5);
                                                                    a1cVar.O0();
                                                                    break;
                                                                } else {
                                                                    a1cVar.H1 = z5;
                                                                    if (z5) {
                                                                        a1cVar.z0.getImageReceiver().V0 = true;
                                                                    }
                                                                    a1cVar.o1();
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            a1cVar.l1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                            break;
                                                        }
                                                    } else {
                                                        if (a1cVar.L0[1].w) {
                                                            a1cVar.a1 = a1cVar.Y0;
                                                            a1cVar.z0.setImageDrawable(null);
                                                            a1cVar.Y0 = null;
                                                            a1cVar.G1 = false;
                                                            a1cVar.p1();
                                                            a1cVar.O0();
                                                            if (frameLayoutArr[1].getVisibility() == 0) {
                                                                if (b17 == 1) {
                                                                    a1cVar.l1(0, true, true);
                                                                } else {
                                                                    a1cVar.l1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                                }
                                                            }
                                                        } else {
                                                            a1cVar.f1(a1cVar.a1 != null ? -1 : 0);
                                                            if (b17 == 1) {
                                                                a1cVar.l1(1, true, true);
                                                            } else {
                                                                a1cVar.l1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                            }
                                                        }
                                                        a1cVar.L0[1].a(a1cVar.Y0 != null, true);
                                                        a1cVar.t1();
                                                        a1cVar.R0.m1();
                                                        a1cVar.r1();
                                                        break;
                                                    }
                                                } else {
                                                    g6dVar3.a(!g6dVar3.w, true);
                                                    boolean z6 = g6dVar3.w;
                                                    a1cVar.G1 = z6;
                                                    a1cVar.x1.b(z6);
                                                    a1cVar.O0();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (a1cVar.B0.getAlpha() == 1.0f && i14 == 0) {
                                                g6dVar3.a(!g6dVar3.w, true);
                                                a1cVar.w.i = g6dVar3.w;
                                                gyb.r1(true, true);
                                                a1cVar.w0.m1();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            if (i7 != 2) {
                            }
                            i7++;
                            b4 = b14;
                            fybVar = fybVar3;
                            i4 = 2;
                            b3 = 1;
                        }
                        fyb fybVar4 = fybVar;
                        b5 = b3;
                        b6 = b4;
                        if (b6 == b5) {
                            int[] iArr2 = new int[2];
                            this.M0 = new g6d[2];
                            this.B0 = new FrameLayout(context);
                            String[] strArr2 = {ki6.L0(2131753738), ki6.L0(2131753731)};
                            int i14 = 0;
                            int i15 = 0;
                            for (int i16 = 2; i14 < i16; i16 = 2) {
                                int ceil2 = (int) Math.ceil(r4.measureText(strArr2[i14]));
                                iArr2[i14] = ceil2;
                                i15 = Math.max(i15, ceil2);
                                i14++;
                            }
                            if (eybVar != null) {
                                a0c a0cVar2 = new a0c(this, context, (byte) 1);
                                this.G0 = a0cVar2;
                                a0cVar2.setWillNotDraw(false);
                                this.G0.setVisibility(eybVar.f != 0 ? 0 : 4);
                                this.G0.setScaleX(eybVar.f != 0 ? 1.0f : 0.1f);
                                this.G0.setScaleY(eybVar.f != 0 ? 1.0f : 0.1f);
                                this.G0.setAlpha(eybVar.f != 0 ? 1.0f : 0.0f);
                                this.B0.addView(this.G0, l3f.e(48, 48, 17));
                                this.G0.setOnClickListener(new b0c(this, (byte) 1));
                                ImageView imageView2 = new ImageView(context);
                                this.I0 = imageView2;
                                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                                this.I0.setImageResource(R.drawable.bg_rotate_large);
                                this.G0.addView(this.I0, l3f.e(-2, -2, 17));
                                final int i17 = 0;
                                while (i17 < 2) {
                                    this.M0[i17] = new g6d(context, i17 == 0, this.z0, c0cVar);
                                    g6d g6dVar3 = this.M0[i17];
                                    String str2 = strArr2[i17];
                                    int i18 = iArr2[i17];
                                    g6dVar3.h = str2;
                                    g6dVar3.n = i18;
                                    g6dVar3.r = i15;
                                    if (i17 == 0) {
                                        g6dVar3.a(eybVar.i, false);
                                    }
                                    int M3 = bm.M(56.0f) + i15;
                                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(M3, -2);
                                    layoutParams3.gravity = 17;
                                    if (i17 == 1) {
                                        layoutParams3.leftMargin = bm.M(10.0f) + (M3 / 2);
                                    } else {
                                        layoutParams3.rightMargin = bm.M(10.0f) + (M3 / 2);
                                    }
                                    this.B0.addView(this.M0[i17], layoutParams3);
                                    final g6d g6dVar4 = this.M0[i17];
                                    final byte b16 = 1;
                                    g6dVar4.setOnClickListener(new View.OnClickListener(this) { // from class: szb
                                        public final /* synthetic */ a1c b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b162 = b16;
                                            g6d g6dVar32 = g6dVar4;
                                            int i142 = i17;
                                            a1c a1cVar = this.b;
                                            switch (b162) {
                                                case 0:
                                                    byte b17 = a1cVar.b;
                                                    FrameLayout[] frameLayoutArr = a1cVar.N0;
                                                    if (a1cVar.A0.getAlpha() == 1.0f && a1cVar.t1 == null) {
                                                        if ((b17 != 1 && !(a1cVar.D1 instanceof d7d)) || i142 != 2) {
                                                            if (i142 != 1 || (b17 != 1 && !(a1cVar.D1 instanceof d7d))) {
                                                                if (!(a1cVar.D1 instanceof d7d)) {
                                                                    if (b17 != 1) {
                                                                        g6dVar32.a(!g6dVar32.w, true);
                                                                        boolean z5 = g6dVar32.w;
                                                                        if (i142 != 0) {
                                                                            a1cVar.G1 = z5;
                                                                            a1cVar.x1.b(z5);
                                                                            a1cVar.O0();
                                                                            break;
                                                                        } else {
                                                                            a1cVar.H1 = z5;
                                                                            if (z5) {
                                                                                a1cVar.z0.getImageReceiver().V0 = true;
                                                                            }
                                                                            a1cVar.o1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    a1cVar.l1(i142, frameLayoutArr[i142].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (a1cVar.L0[1].w) {
                                                                    a1cVar.a1 = a1cVar.Y0;
                                                                    a1cVar.z0.setImageDrawable(null);
                                                                    a1cVar.Y0 = null;
                                                                    a1cVar.G1 = false;
                                                                    a1cVar.p1();
                                                                    a1cVar.O0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b17 == 1) {
                                                                            a1cVar.l1(0, true, true);
                                                                        } else {
                                                                            a1cVar.l1(i142, frameLayoutArr[i142].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    a1cVar.f1(a1cVar.a1 != null ? -1 : 0);
                                                                    if (b17 == 1) {
                                                                        a1cVar.l1(1, true, true);
                                                                    } else {
                                                                        a1cVar.l1(i142, frameLayoutArr[i142].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                a1cVar.L0[1].a(a1cVar.Y0 != null, true);
                                                                a1cVar.t1();
                                                                a1cVar.R0.m1();
                                                                a1cVar.r1();
                                                                break;
                                                            }
                                                        } else {
                                                            g6dVar32.a(!g6dVar32.w, true);
                                                            boolean z6 = g6dVar32.w;
                                                            a1cVar.G1 = z6;
                                                            a1cVar.x1.b(z6);
                                                            a1cVar.O0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (a1cVar.B0.getAlpha() == 1.0f && i142 == 0) {
                                                        g6dVar32.a(!g6dVar32.w, true);
                                                        a1cVar.w.i = g6dVar32.w;
                                                        gyb.r1(true, true);
                                                        a1cVar.w0.m1();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    i17++;
                                }
                            }
                            b7 = 1;
                        } else {
                            b7 = b5;
                        }
                        if (b6 != b7 || (this.D1 instanceof d7d)) {
                            this.H1 = false;
                            i8 = 0;
                            while (i8 < 2) {
                                d0c d0cVar = new d0c(this, context, i8, rect2);
                                ViewGroup[] viewGroupArr = this.N0;
                                viewGroupArr[i8] = d0cVar;
                                if (i8 == 1 || b6 == 2) {
                                    d0cVar.setVisibility(4);
                                }
                                viewGroupArr[i8].setWillNotDraw(false);
                                int i19 = uv7.v4;
                                int i20 = uv7.m5;
                                if (b6 == 2) {
                                    if (i8 == 0) {
                                        i20 = 321;
                                    }
                                    e = l3f.e(-1, i20, 83);
                                } else {
                                    if (i8 == 0) {
                                        i20 = 273;
                                    }
                                    e = l3f.e(-1, i20, 83);
                                }
                                if (i8 == 0) {
                                    if (b6 == 2) {
                                        i19 = 321;
                                    }
                                    f2 = i19;
                                } else {
                                    f2 = 316.0f;
                                }
                                e.height = bm.M(f2);
                                if (X0()) {
                                    e.height += bm.n;
                                }
                                if (i8 == 0) {
                                    Drawable drawable2 = this.r;
                                    Rect rect3 = bm.Q;
                                    drawable2.getPadding(rect3);
                                    e.height = bm.M(12.0f) + rect3.top + e.height;
                                }
                                viewGroupArr[i8].setPadding(0, i8 == 0 ? bm.M(12.0f) + rect2.top : 0, 0, X0() ? bm.n : 0);
                                this.v0.addView(viewGroupArr[i8], e);
                                if (i8 == 1 || b6 == 2) {
                                    q4b q4bVar = new q4b(this, context, (byte) 1);
                                    ViewGroup[] viewGroupArr2 = this.Q0;
                                    viewGroupArr2[i8] = q4bVar;
                                    q4bVar.setWillNotDraw(false);
                                    viewGroupArr2[i8].setPadding(0, bm.M(3.0f), 0, 0);
                                    viewGroupArr2[i8].setClickable(true);
                                    f3 = 21.0f;
                                    viewGroupArr[i8].addView(viewGroupArr2[i8], l3f.e(-1, 51, 80));
                                    TextView textView3 = new TextView(context);
                                    TextView[] textViewArr = this.O0;
                                    textViewArr[i8] = textView3;
                                    textView3.setTextSize(1, 15.0f);
                                    textViewArr[i8].setTypeface(bm.o());
                                    TextView textView4 = textViewArr[i8];
                                    int i21 = gyb.mf;
                                    izb.X(textView4, i21, getResourceProvider());
                                    textViewArr[i8].setText(ki6.L0(2131752564));
                                    textViewArr[i8].setGravity(17);
                                    textViewArr[i8].setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
                                    TextView textView5 = textViewArr[i8];
                                    int i22 = gyb.c6;
                                    izb.R(textView5, gyb.b0(getThemedColor(i22), 0), null, izb.M(i22), getResourceProvider());
                                    rect = rect2;
                                    viewGroupArr2[i8].addView(textViewArr[i8], l3f.e(-2, -1, 51));
                                    final byte b17 = 0;
                                    textViewArr[i8].setOnClickListener(new View.OnClickListener(this) { // from class: vzb
                                        public final /* synthetic */ a1c b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b18 = b17;
                                            int i23 = i8;
                                            a1c a1cVar = this.b;
                                            switch (b18) {
                                                case 0:
                                                    if (a1cVar.t1 == null) {
                                                        if (i23 == 0) {
                                                            a1cVar.j1 = a1cVar.k1;
                                                            a1cVar.g1(a1cVar.i1, 3, true);
                                                            a1cVar.g1(a1cVar.h1, 2, true);
                                                            a1cVar.g1(a1cVar.g1, 1, true);
                                                            a1cVar.g1(a1cVar.c1, 0, true);
                                                        } else {
                                                            TLRPC.TL_wallPaper tL_wallPaper2 = a1cVar.Z0;
                                                            a1cVar.Y0 = tL_wallPaper2;
                                                            q0c q0cVar2 = a1cVar.z0;
                                                            if (tL_wallPaper2 == null) {
                                                                q0cVar2.setImageDrawable(null);
                                                            } else {
                                                                vt5 b19 = vt5.b(tL_wallPaper2.document);
                                                                String str3 = a1cVar.I1;
                                                                TLRPC.TL_wallPaper tL_wallPaper3 = a1cVar.Y0;
                                                                q0cVar2.h(1, tL_wallPaper3.document.size, b19, null, tL_wallPaper3, str3, null, "jpg");
                                                            }
                                                            a1cVar.L0[1].a(a1cVar.Y0 != null, false);
                                                            float f4 = a1cVar.o1;
                                                            a1cVar.n1 = f4;
                                                            a1cVar.V0.setProgress(f4);
                                                            a1cVar.z0.getImageReceiver().setAlpha(a1cVar.n1);
                                                            a1cVar.p1();
                                                            a1cVar.t1();
                                                        }
                                                        if (a1cVar.b != 2) {
                                                            if (a1cVar.Y0 == null) {
                                                                if (a1cVar.G1) {
                                                                    a1cVar.G1 = false;
                                                                    a1cVar.L0[0].a(false, true);
                                                                    a1cVar.O0();
                                                                }
                                                                a1cVar.r1();
                                                            }
                                                            a1cVar.l1(0, true, true);
                                                            break;
                                                        } else {
                                                            a1cVar.l1(i23, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (a1cVar.t1 == null) {
                                                        if (a1cVar.b != 2) {
                                                            a1cVar.l1(0, true, true);
                                                            break;
                                                        } else {
                                                            a1cVar.l1(i23, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    TextView textView6 = new TextView(context);
                                    TextView[] textViewArr2 = this.P0;
                                    textViewArr2[i8] = textView6;
                                    textView6.setTextSize(1, 15.0f);
                                    textViewArr2[i8].setTypeface(bm.o());
                                    izb.X(textViewArr2[i8], i21, getResourceProvider());
                                    textViewArr2[i8].setText(ki6.L0(2131754201));
                                    textViewArr2[i8].setGravity(17);
                                    textViewArr2[i8].setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
                                    izb.R(textViewArr2[i8], gyb.b0(getThemedColor(i22), 0), null, izb.M(i22), getResourceProvider());
                                    viewGroupArr2[i8].addView(textViewArr2[i8], l3f.e(-2, -1, 53));
                                    TextView textView7 = textViewArr2[i8];
                                    r6 = 1;
                                    final char c = 1 == true ? 1 : 0;
                                    textView7.setOnClickListener(new View.OnClickListener(this) { // from class: vzb
                                        public final /* synthetic */ a1c b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b18 = c;
                                            int i23 = i8;
                                            a1c a1cVar = this.b;
                                            switch (b18) {
                                                case 0:
                                                    if (a1cVar.t1 == null) {
                                                        if (i23 == 0) {
                                                            a1cVar.j1 = a1cVar.k1;
                                                            a1cVar.g1(a1cVar.i1, 3, true);
                                                            a1cVar.g1(a1cVar.h1, 2, true);
                                                            a1cVar.g1(a1cVar.g1, 1, true);
                                                            a1cVar.g1(a1cVar.c1, 0, true);
                                                        } else {
                                                            TLRPC.TL_wallPaper tL_wallPaper2 = a1cVar.Z0;
                                                            a1cVar.Y0 = tL_wallPaper2;
                                                            q0c q0cVar2 = a1cVar.z0;
                                                            if (tL_wallPaper2 == null) {
                                                                q0cVar2.setImageDrawable(null);
                                                            } else {
                                                                vt5 b19 = vt5.b(tL_wallPaper2.document);
                                                                String str3 = a1cVar.I1;
                                                                TLRPC.TL_wallPaper tL_wallPaper3 = a1cVar.Y0;
                                                                q0cVar2.h(1, tL_wallPaper3.document.size, b19, null, tL_wallPaper3, str3, null, "jpg");
                                                            }
                                                            a1cVar.L0[1].a(a1cVar.Y0 != null, false);
                                                            float f4 = a1cVar.o1;
                                                            a1cVar.n1 = f4;
                                                            a1cVar.V0.setProgress(f4);
                                                            a1cVar.z0.getImageReceiver().setAlpha(a1cVar.n1);
                                                            a1cVar.p1();
                                                            a1cVar.t1();
                                                        }
                                                        if (a1cVar.b != 2) {
                                                            if (a1cVar.Y0 == null) {
                                                                if (a1cVar.G1) {
                                                                    a1cVar.G1 = false;
                                                                    a1cVar.L0[0].a(false, true);
                                                                    a1cVar.O0();
                                                                }
                                                                a1cVar.r1();
                                                            }
                                                            a1cVar.l1(0, true, true);
                                                            break;
                                                        } else {
                                                            a1cVar.l1(i23, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (a1cVar.t1 == null) {
                                                        if (a1cVar.b != 2) {
                                                            a1cVar.l1(0, true, true);
                                                            break;
                                                        } else {
                                                            a1cVar.l1(i23, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                } else {
                                    rect = rect2;
                                    r6 = 1;
                                    f3 = 21.0f;
                                }
                                if (i8 == r6) {
                                    TextView textView8 = new TextView(context);
                                    this.g2 = textView8;
                                    textView8.setLines(r6);
                                    this.g2.setSingleLine(r6);
                                    this.g2.setText(ki6.L0(2131753735));
                                    izb.X(this.g2, gyb.A6, getResourceProvider());
                                    this.g2.setTextSize(r6, 20.0f);
                                    this.g2.setTypeface(bm.o());
                                    this.g2.setPadding(bm.M(f3), bm.M(6.0f), bm.M(f3), bm.M(8.0f));
                                    this.g2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                                    this.g2.setGravity(16);
                                    viewGroupArr[i8].addView(this.g2, l3f.d(-1, 48.0f, 51, 0.0f, 21.0f, 0.0f, 0.0f));
                                    wyb wybVar = new wyb(context);
                                    this.R0 = wybVar;
                                    qb6 qb6Var = new qb6(0, false);
                                    this.T0 = qb6Var;
                                    wybVar.setLayoutManager(qb6Var);
                                    wyb wybVar2 = this.R0;
                                    y0c y0cVar = new y0c(this, context);
                                    this.S0 = y0cVar;
                                    wybVar2.setAdapter(y0cVar);
                                    this.R0.i(new js1((byte) 16));
                                    viewGroupArr[i8].addView(this.R0, l3f.d(-1, 100.0f, 51, 0.0f, 76.0f, 0.0f, 0.0f));
                                    byte b18 = 23;
                                    this.R0.setOnItemClickListener(new jc9(this, b18));
                                    yl5 yl5Var = new yl5(context);
                                    this.U0 = yl5Var;
                                    yl5Var.setText(ki6.L0(2131753730));
                                    viewGroupArr[i8].addView(this.U0, l3f.d(-1, -2.0f, 51, 0.0f, 175.0f, 0.0f, 0.0f));
                                    k01 k01Var = new k01(context, (c0c) getResourceProvider());
                                    this.V0 = k01Var;
                                    k01Var.setProgress(this.n1);
                                    this.V0.setReportChanges(true);
                                    this.V0.setDelegate(new nx8(this, b18));
                                    viewGroupArr[i8].addView(this.V0, l3f.d(-1, 38.0f, 51, 5.0f, 211.0f, 5.0f, 0.0f));
                                } else {
                                    p pVar = new p(context, this.i0, new e0c(this));
                                    this.X = pVar;
                                    pVar.setResourcesProvider(getResourceProvider());
                                    if (b6 == 1) {
                                        viewGroupArr[i8].addView(this.X, l3f.e(-1, -1, 1));
                                        boolean o = fybVar4.o();
                                        p pVar2 = this.X;
                                        if (o) {
                                            pVar2.setMinBrightness(0.2f);
                                        } else {
                                            pVar2.setMinBrightness(0.05f);
                                            this.X.setMaxBrightness(0.8f);
                                        }
                                        if (eybVar != null) {
                                            int i23 = eybVar.d != 0 ? 2 : 1;
                                            p pVar3 = this.X;
                                            W0(1);
                                            pVar3.f(1, 2, i23, false);
                                            this.X.e(eybVar.c, 0);
                                            int i24 = eybVar.d;
                                            if (i24 != 0) {
                                                this.X.e(i24, 1);
                                            }
                                        }
                                    } else {
                                        viewGroupArr[i8].addView(this.X, l3f.d(-1, -1.0f, 1, 0.0f, 0.0f, 0.0f, 48.0f));
                                    }
                                }
                                i8++;
                                rect2 = rect;
                            }
                        }
                        p1();
                        if (!this.z0.getImageReceiver().B()) {
                            this.v0.setBackgroundColor(-16777216);
                        }
                        if (b6 != 1 && !(this.D1 instanceof d7d)) {
                            this.z0.getImageReceiver().B0 = true;
                        }
                    }
                    i5 = 0;
                    String[] strArr3 = new String[i5];
                    int[] iArr3 = new int[i5];
                    this.L0 = new g6d[i5];
                    if (i5 != 0) {
                    }
                    i7 = 0;
                    while (true) {
                        c0cVar = this.a;
                        if (i7 >= i5) {
                        }
                        i7++;
                        b4 = b14;
                        fybVar = fybVar3;
                        i4 = 2;
                        b3 = 1;
                    }
                    fyb fybVar42 = fybVar;
                    b5 = b3;
                    b6 = b4;
                    if (b6 == b5) {
                    }
                    if (b6 != b7) {
                    }
                    this.H1 = false;
                    i8 = 0;
                    while (i8 < 2) {
                    }
                    p1();
                    if (!this.z0.getImageReceiver().B()) {
                    }
                    if (b6 != 1) {
                        this.z0.getImageReceiver().B0 = true;
                    }
                } else {
                    if (!(obj instanceof e7d) || !"t".equals(((e7d) obj).a)) {
                        i5 = i4;
                        String[] strArr32 = new String[i5];
                        int[] iArr32 = new int[i5];
                        this.L0 = new g6d[i5];
                        if (i5 != 0) {
                        }
                        i7 = 0;
                        while (true) {
                            c0cVar = this.a;
                            if (i7 >= i5) {
                            }
                            i7++;
                            b4 = b14;
                            fybVar = fybVar3;
                            i4 = 2;
                            b3 = 1;
                        }
                        fyb fybVar422 = fybVar;
                        b5 = b3;
                        b6 = b4;
                        if (b6 == b5) {
                        }
                        if (b6 != b7) {
                        }
                        this.H1 = false;
                        i8 = 0;
                        while (i8 < 2) {
                        }
                        p1();
                        if (!this.z0.getImageReceiver().B()) {
                        }
                        if (b6 != 1) {
                        }
                    }
                    i5 = 0;
                    String[] strArr322 = new String[i5];
                    int[] iArr322 = new int[i5];
                    this.L0 = new g6d[i5];
                    if (i5 != 0) {
                    }
                    i7 = 0;
                    while (true) {
                        c0cVar = this.a;
                        if (i7 >= i5) {
                        }
                        i7++;
                        b4 = b14;
                        fybVar = fybVar3;
                        i4 = 2;
                        b3 = 1;
                    }
                    fyb fybVar4222 = fybVar;
                    b5 = b3;
                    b6 = b4;
                    if (b6 == b5) {
                    }
                    if (b6 != b7) {
                    }
                    this.H1 = false;
                    i8 = 0;
                    while (i8 < 2) {
                    }
                    p1();
                    if (!this.z0.getImageReceiver().B()) {
                    }
                    if (b6 != 1) {
                    }
                }
            } else {
                b6 = b2;
            }
            this.w0.setAdapter(this.x0);
            q4b q4bVar2 = new q4b(this, context, (byte) 2);
            this.m0 = q4bVar2;
            q4bVar2.setWillNotDraw(false);
            q4b q4bVar3 = this.m0;
            this.fragmentView = q4bVar3;
            ViewTreeObserver viewTreeObserver = q4bVar3.getViewTreeObserver();
            ta5 ta5Var = new ta5(this, (byte) 3);
            this.S = ta5Var;
            viewTreeObserver.addOnGlobalLayoutListener(ta5Var);
            rsc rscVar = new rsc(context);
            this.l0 = rscVar;
            rscVar.b(new iw(this, (byte) 5));
            this.l0.setAdapter(new th5(this, (byte) 4));
            bm.z3(this.l0, getThemedColor(gyb.m8));
            this.m0.addView(this.l0, l3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b6 != 0 ? 48.0f : 0.0f));
            UndoView undoView = new UndoView(this, context);
            this.n0 = undoView;
            undoView.setAdditionalTranslationY(bm.M(51.0f));
            this.m0.addView(this.n0, l3f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            if (b6 != 0) {
                View view = new View(context);
                izb.h(gyb.P5, getResourceProvider(), view);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, 1, 83);
                layoutParams4.bottomMargin = bm.M(48.0f);
                this.m0.addView(view, layoutParams4);
                FrameLayout frameLayout = new FrameLayout(context);
                this.d0 = frameLayout;
                boolean z5 = this.d;
                if (z5) {
                    int i25 = gyb.X5;
                    frameLayout.setBackgroundColor(z5 ? gyb.C0(i25) : getThemedColor(i25));
                } else {
                    izb.h(gyb.X5, getResourceProvider(), frameLayout);
                }
                this.m0.addView(this.d0, l3f.e(-1, 48, 83));
                n91 n91Var = new n91(this, context);
                this.c0 = n91Var;
                this.d0.addView(n91Var, l3f.e(22, 8, 17));
                TextView textView9 = new TextView(context);
                this.f0 = textView9;
                textView9.setTextSize(1, 14.0f);
                TextView textView10 = this.f0;
                if (z5) {
                    i9 = gyb.mf;
                    textView10.setTextColor(z5 ? gyb.C0(i9) : getThemedColor(i9));
                } else {
                    i9 = gyb.mf;
                    izb.X(textView10, i9, getResourceProvider());
                }
                this.f0.setGravity(17);
                this.f0.setBackgroundDrawable(gyb.b0(251658240, 0));
                this.f0.setPadding(bm.M(29.0f), 0, bm.M(29.0f), 0);
                this.f0.setText(ki6.L0(2131752564));
                this.f0.setTypeface(bm.o());
                this.d0.addView(this.f0, l3f.e(-2, -1, 51));
                final byte b19 = 0;
                this.f0.setOnClickListener(new View.OnClickListener(this) { // from class: pzb
                    public final /* synthetic */ a1c b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b132 = b19;
                        a1c a1cVar = this.b;
                        switch (b132) {
                            case 0:
                                a1cVar.Q0(false);
                                break;
                            case 1:
                                a1cVar.a1();
                                break;
                            case 2:
                                a1cVar.e.U(null, null);
                                break;
                            case 3:
                                a1cVar.P0(false);
                                break;
                            default:
                                a1cVar.P0(true);
                                break;
                        }
                    }
                });
                TextView textView11 = new TextView(context);
                this.e0 = textView11;
                textView11.setTextSize(1, 14.0f);
                TextView textView12 = this.e0;
                if (z5) {
                    textView12.setTextColor(z5 ? gyb.C0(i9) : getThemedColor(i9));
                } else {
                    izb.X(textView12, i9, getResourceProvider());
                }
                this.e0.setGravity(17);
                this.e0.setBackgroundDrawable(gyb.b0(251658240, 0));
                this.e0.setPadding(bm.M(29.0f), 0, bm.M(29.0f), 0);
                this.e0.setText(ki6.L0(2131754201));
                this.e0.setTypeface(bm.o());
                this.d0.addView(this.e0, l3f.e(-2, -1, 53));
                b8 = 1;
                this.e0.setOnClickListener(new View.OnClickListener(this) { // from class: pzb
                    public final /* synthetic */ a1c b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b132 = b8;
                        a1c a1cVar = this.b;
                        switch (b132) {
                            case 0:
                                a1cVar.Q0(false);
                                break;
                            case 1:
                                a1cVar.a1();
                                break;
                            case 2:
                                a1cVar.e.U(null, null);
                                break;
                            case 3:
                                a1cVar.P0(false);
                                break;
                            default:
                                a1cVar.P0(true);
                                break;
                        }
                    }
                });
            } else {
                b8 = 1;
            }
            if (b6 == b8 && !gyb.b1() && eybVar != null && eybVar.j != 4294967296L) {
                d1();
            }
            this.k0 = V0();
            h1(true);
            s1(false);
            this.c = new Scroller(getContext());
            ir5Var2 = this.parentLayout;
            if (ir5Var2 != null && ir5Var2.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().H(getThemedColor(gyb.b5));
                if (b6 == 2 && this.L1 != 0) {
                    this.parentLayout.getBottomSheet().t0(-16777216);
                }
            }
            return this.fragmentView;
        }
        z = false;
        this.O1 = z;
        if (z) {
        }
        ir5Var = this.parentLayout;
        if (ir5Var != null) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.o0 = new FrameLayout(context);
        b = 3;
        if (this.O1) {
            bm.g3(new ozb(this, b), 2000L);
        }
        this.actionBar.x().a(0, R.drawable.outline_header_search).M().K(new m0c()).setSearchFieldHint(ki6.L0(2131745476));
        this.actionBar.setBackButtonDrawable(new p87());
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle(ki6.L0(2131743728));
        nib nibVar2 = new nib(b, context, this);
        this.o0 = nibVar2;
        izb.h(gyb.X5, getResourceProvider(), nibVar2);
        this.o0.addView(this.actionBar, l3f.c(-2.0f, -1));
        gg9 gg9Var3 = new gg9(context);
        this.p0 = gg9Var3;
        gg9Var3.setVerticalScrollBarEnabled(true);
        this.p0.setItemAnimator(null);
        this.p0.setLayoutAnimation(null);
        this.p0.setLayoutManager(new qb6(1, false));
        final byte b112 = 2;
        this.p0.setVerticalScrollbarPosition(!ki6.a0 ? 1 : 2);
        gg9 gg9Var22 = this.p0;
        b2 = this.b;
        gg9Var22.setPadding(0, 0, 0, bm.M(b2 == 0 ? 12.0f : 0.0f));
        this.p0.setOnItemClickListener(new m5(b10));
        this.o0.addView(this.p0, l3f.e(-1, -1, 51));
        wt4 wt4Var2 = new wt4(context, this.resourceProvider);
        this.r0 = wt4Var2;
        wt4Var2.setImageResource(R.drawable.floating_pencil);
        this.o0.addView(this.r0, wt4.b());
        t82 t82Var2 = new t82(context);
        this.q0 = t82Var2;
        this.p0.setAdapter(t82Var2);
        this.v0 = new m7(b, context, this);
        this.x0 = new w0c(this, context);
        this.u0 = createActionBar(context);
        if (bm.R1()) {
        }
        this.u0.setBackButtonDrawable(new pe0(false));
        this.u0.setActionBarMenuOnItemClick(new p0c(this));
        i = 0;
        while (true) {
            q0cVarArr = this.y0;
            if (i < 2) {
            }
            q0cVarArr[i] = new q0c(this, (Activity) getContext());
            this.v0.addView(q0cVarArr[i], l3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
            i++;
        }
        q0c q0cVar2 = q0cVarArr[0];
        this.z0 = q0cVar2;
        q0cVar2.setVisibility(0);
        q0cVarArr[1].setVisibility(8);
        if (b2 == 2) {
        }
        z2 = this.x0.e;
        byte b122 = 5;
        fyb fybVar22 = this.g0;
        if (!z2) {
        }
        this.w0 = new wzb(this, context);
        xzb xzbVar2 = new xzb(this);
        xzbVar2.C = false;
        this.w0.setItemAnimator(xzbVar2);
        this.w0.setVerticalScrollBarEnabled(true);
        this.w0.setOverScrollMode(2);
        wzb wzbVar3 = this.w0;
        if (b2 != 2) {
        }
        this.w0.setClipToPadding(false);
        this.w0.setLayoutManager(new qb6(1, true));
        this.w0.setVerticalScrollbarPosition(!ki6.a0 ? 1 : 2);
        m7 m7Var2 = this.v0;
        wzb wzbVar22 = this.w0;
        if (b2 != 1) {
        }
        this.w0.setOnScrollListener(new r8b(this, b122));
        this.v0.addView(this.u0, l3f.c(-2.0f, i3));
        t6d t6dVar2 = new t6d(context);
        this.x1 = t6dVar2;
        t6dVar2.n = new qzb(this, b112);
        eyb eybVar2 = this.w;
        if (b2 != 1) {
        }
        if (b2 != 2) {
        }
        Rect rect22 = new Rect();
        Drawable e22 = o40.e(context, R.drawable.sheet_shadow_round);
        this.r = e22;
        e22.getPadding(rect22);
        Drawable drawable3 = this.r;
        int themedColor2 = getThemedColor(gyb.X5);
        this.s = themedColor2;
        drawable3.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
        ss9.o(new TextPaint(1), bm.M(14.0f));
        obj = this.D1;
        if (b2 != 1) {
        }
        if (obj instanceof d7d) {
        }
        i5 = 3;
        String[] strArr3222 = new String[i5];
        int[] iArr3222 = new int[i5];
        this.L0 = new g6d[i5];
        if (i5 != 0) {
        }
        i7 = 0;
        while (true) {
            c0cVar = this.a;
            if (i7 >= i5) {
            }
            i7++;
            b4 = b14;
            fybVar = fybVar3;
            i4 = 2;
            b3 = 1;
        }
        fyb fybVar42222 = fybVar;
        b5 = b3;
        b6 = b4;
        if (b6 == b5) {
        }
        if (b6 != b7) {
        }
        this.H1 = false;
        i8 = 0;
        while (i8 < 2) {
        }
        p1();
        if (!this.z0.getImageReceiver().B()) {
        }
        if (b6 != 1) {
        }
        this.w0.setAdapter(this.x0);
        q4b q4bVar22 = new q4b(this, context, (byte) 2);
        this.m0 = q4bVar22;
        q4bVar22.setWillNotDraw(false);
        q4b q4bVar32 = this.m0;
        this.fragmentView = q4bVar32;
        ViewTreeObserver viewTreeObserver2 = q4bVar32.getViewTreeObserver();
        ta5 ta5Var2 = new ta5(this, (byte) 3);
        this.S = ta5Var2;
        viewTreeObserver2.addOnGlobalLayoutListener(ta5Var2);
        rsc rscVar2 = new rsc(context);
        this.l0 = rscVar2;
        rscVar2.b(new iw(this, (byte) 5));
        this.l0.setAdapter(new th5(this, (byte) 4));
        bm.z3(this.l0, getThemedColor(gyb.m8));
        this.m0.addView(this.l0, l3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b6 != 0 ? 48.0f : 0.0f));
        UndoView undoView2 = new UndoView(this, context);
        this.n0 = undoView2;
        undoView2.setAdditionalTranslationY(bm.M(51.0f));
        this.m0.addView(this.n0, l3f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        if (b6 != 0) {
        }
        if (b6 == b8) {
            d1();
        }
        this.k0 = V0();
        h1(true);
        s1(false);
        this.c = new Scroller(getContext());
        ir5Var2 = this.parentLayout;
        if (ir5Var2 != null) {
            this.parentLayout.getBottomSheet().H(getThemedColor(gyb.b5));
            if (b6 == 2) {
                this.parentLayout.getBottomSheet().t0(-16777216);
            }
        }
        return this.fragmentView;
    }

    public final void d1() {
        e1(2, true);
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        byte b = 1;
        if (i == uv7.s3) {
            if (this.L1 == ((Long) objArr[2]).longValue()) {
                this.X1 = (TL_stories.TL_premium_boostsStatus) objArr[0];
                n1(true);
                return;
            }
            return;
        }
        if (i == uv7.n4) {
            gg9 gg9Var = this.p0;
            if (gg9Var != null) {
                int childCount = gg9Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.p0.getChildAt(i3);
                    if (childAt instanceof ki3) {
                        ((ki3) childAt).i0(0, true);
                    }
                }
                return;
            }
            return;
        }
        if (i == uv7.o4) {
            wzb wzbVar = this.w0;
            if (wzbVar != null) {
                wzbVar.m1();
                return;
            }
            return;
        }
        if (i == uv7.E4) {
            if (this.v0 != null) {
                h1(true);
                return;
            }
            return;
        }
        if (i == uv7.k4) {
            Object obj = this.D1;
            if (obj instanceof e7d) {
                e7d e7dVar = (e7d) obj;
                if (e7dVar.a == null) {
                    e7dVar.a = (String) objArr[0];
                    return;
                }
                return;
            }
            return;
        }
        long j = 0;
        if (i != uv7.j4) {
            if (i != uv7.z5 || this.L1 == 0) {
                return;
            }
            finishFragment();
            return;
        }
        ArrayList arrayList = (ArrayList) objArr[0];
        this.W0.clear();
        HashMap hashMap = this.X0;
        hashMap.clear();
        int size = arrayList.size();
        boolean z = false;
        for (int i4 = 0; i4 < size; i4++) {
            TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) arrayList.get(i4);
            if ((wallPaper instanceof TLRPC.TL_wallPaper) && wallPaper.pattern) {
                TLRPC.Document document = wallPaper.document;
                if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                    this.W0.add(wallPaper);
                    hashMap.put(Long.valueOf(wallPaper.document.id), wallPaper);
                }
                eyb eybVar = this.w;
                if (eybVar != null && (str = eybVar.o) != null && str.equals(wallPaper.slug)) {
                    this.Y0 = (TLRPC.TL_wallPaper) wallPaper;
                    h1(false);
                    p1();
                } else if (eybVar == null) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = this.Y0;
                    if (tL_wallPaper2 != null) {
                        String str2 = tL_wallPaper2.slug;
                        if (str2 != null) {
                            if (!str2.equals(wallPaper.slug)) {
                            }
                        }
                    }
                }
                z = true;
            }
        }
        if (!z && (tL_wallPaper = this.Y0) != null) {
            this.W0.add(0, tL_wallPaper);
        }
        y0c y0cVar = this.S0;
        if (y0cVar != null) {
            y0cVar.f();
        }
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) arrayList.get(i5);
            if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                j = sy6.r(j, wallPaper2.id);
            }
        }
        TL_account.getWallPapers getwallpapers = new TL_account.getWallPapers();
        getwallpapers.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(getwallpapers, new uzb(this, b)), this.classGuid);
    }

    public final void e1(int i, boolean z) {
        eyb eybVar;
        int i2;
        if (getParentActivity() == null || this.n == i || this.t1 != null || (eybVar = this.w) == null) {
            return;
        }
        if (z && i == 2 && (gyb.b1() || eybVar.j == 4294967296L)) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ki6.M0(2131752525, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            if (!gyb.b1() || (gyb.b1() && gyb.I.j0.d != 0)) {
                deVar.U = ki6.M0(2131752524, null);
                alertDialog$Builder.j(ki6.M0(2131745757, null), new qzb(this, (byte) 5));
                alertDialog$Builder.g(ki6.M0(2131751730, null), new qzb(this, (byte) 6));
            } else {
                deVar.U = ki6.M0(2131752504, null);
                alertDialog$Builder.j(ki6.M0(2131752527, null), new qzb(this, (byte) 7));
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
            }
            showDialog(deVar);
            return;
        }
        int i3 = this.n;
        this.n = i;
        if (i == 1) {
            i2 = i3;
            this.h.setText(ki6.M0(2131751974, null));
            int i4 = eybVar.d != 0 ? 2 : 1;
            p pVar = this.X;
            W0(1);
            pVar.f(1, 2, i4, false);
            this.X.e(eybVar.c, 0);
            int i5 = eybVar.d;
            if (i5 != 0) {
                this.X.e(i5, 1);
            }
            if (i2 == 2 || (i2 == 3 && eybVar.g != 0)) {
                this.x0.s(0);
            }
        } else if (i != 2) {
            if (i == 3) {
                this.h.setText(ki6.M0(2131751973, null));
                int i6 = eybVar.f != 0 ? eybVar.h != 0 ? 4 : eybVar.g != 0 ? 3 : 2 : 1;
                p pVar2 = this.X;
                W0(3);
                pVar2.f(2, 4, i6, true);
                this.X.e(eybVar.h, 3);
                this.X.e(eybVar.g, 2);
                this.X.e(eybVar.f, 1);
                p pVar3 = this.X;
                int i7 = eybVar.e;
                if (i7 == 0) {
                    i7 = eybVar.c;
                }
                pVar3.e(i7, 0);
                this.M0[1].b(0, eybVar.e);
                this.M0[1].b(1, eybVar.f);
                this.M0[1].b(2, eybVar.g);
                this.M0[1].b(3, eybVar.h);
                if (eybVar.g != 0) {
                    w0c w0cVar = this.x0;
                    if (i3 == 1) {
                        w0cVar.i(0);
                    } else {
                        w0cVar.g(0);
                    }
                } else if (i3 == 2) {
                    this.x0.s(0);
                }
                this.w0.B0(0, bm.M(60.0f), null);
                k1();
            }
            i2 = i3;
        } else {
            this.h.setText(ki6.M0(2131751975, null));
            int themedColor = getThemedColor(gyb.ye);
            int i8 = gyb.ze;
            int themedColor2 = gyb.d1(i8) ? getThemedColor(i8) : 0;
            int i9 = gyb.Ae;
            int themedColor3 = gyb.d1(i9) ? getThemedColor(i9) : 0;
            int i10 = gyb.Be;
            int themedColor4 = gyb.d1(i10) ? getThemedColor(i10) : 0;
            long j = eybVar.k;
            int i11 = (int) j;
            if (i11 == 0 && j != 0) {
                themedColor2 = 0;
            }
            long j2 = eybVar.l;
            int i12 = (int) j2;
            if (i12 == 0 && j2 != 0) {
                themedColor3 = 0;
            }
            long j3 = eybVar.m;
            int i13 = (int) j3;
            if (i13 == 0 && j3 != 0) {
                themedColor4 = 0;
            }
            int i14 = (int) eybVar.j;
            int i15 = (i11 == 0 && themedColor2 == 0) ? 1 : (i13 == 0 && themedColor4 == 0) ? (i12 == 0 && themedColor3 == 0) ? 2 : 3 : 4;
            p pVar4 = this.X;
            W0(2);
            pVar4.f(2, 4, i15, false);
            p pVar5 = this.X;
            if (i13 == 0) {
                i13 = themedColor4;
            }
            pVar5.e(i13, 3);
            p pVar6 = this.X;
            if (i12 == 0) {
                i12 = themedColor3;
            }
            pVar6.e(i12, 2);
            p pVar7 = this.X;
            if (i11 == 0) {
                i11 = themedColor2;
            }
            pVar7.e(i11, 1);
            p pVar8 = this.X;
            if (i14 != 0) {
                themedColor = i14;
            }
            pVar8.e(themedColor, 0);
            i2 = i3;
            if (i2 == 1 || eybVar.g == 0) {
                this.x0.i(0);
            } else {
                this.x0.g(0);
            }
            this.w0.B0(0, bm.M(60.0f), null);
        }
        if (i != 1 && i != 3) {
            this.X.setMinBrightness(0.0f);
            this.X.setMaxBrightness(1.0f);
            return;
        }
        if (i2 == 2 && this.N0[1].getVisibility() == 0) {
            l1(0, true, true);
        }
        if (i != 1) {
            this.X.setMinBrightness(0.0f);
            this.X.setMaxBrightness(1.0f);
            return;
        }
        boolean o = this.g0.o();
        p pVar9 = this.X;
        if (o) {
            pVar9.setMinBrightness(0.2f);
        } else {
            pVar9.setMinBrightness(0.05f);
            this.X.setMaxBrightness(0.8f);
        }
    }

    public final void f1(int i) {
        TLRPC.TL_wallPaper tL_wallPaper = (i < 0 || i >= this.W0.size()) ? this.a1 : (TLRPC.TL_wallPaper) this.W0.get(i);
        if (tL_wallPaper == null) {
            return;
        }
        ValueAnimator valueAnimator = this.e2;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.e2.cancel();
        }
        q0c[] q0cVarArr = this.y0;
        q0c q0cVar = q0cVarArr[0];
        q0c q0cVar2 = q0cVarArr[1];
        q0cVarArr[0] = q0cVar2;
        q0cVarArr[1] = q0cVar;
        this.v0.removeView(q0cVar2);
        this.v0.addView(q0cVarArr[0], this.v0.indexOfChild(q0cVarArr[1]) + 1);
        q0c q0cVar3 = q0cVarArr[0];
        this.z0 = q0cVar3;
        q0cVar3.setBackground(q0cVarArr[1].getBackground());
        this.z0.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
        s1(false);
        q1();
        q0cVarArr[1].setVisibility(0);
        q0cVarArr[1].setAlpha(1.0f);
        this.z0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.e2 = ofFloat;
        ofFloat.addUpdateListener(new lf0(this, (byte) 15));
        this.e2.addListener(new f0c(this, (byte) 0));
        this.e2.setInterpolator(f73.f);
        this.e2.setDuration(300L);
        this.e2.start();
        this.z0.getImageReceiver().t1 = (short) 300;
        this.z0.getImageReceiver().Z(vt5.b(tL_wallPaper.document), this.I1, null, null, null, tL_wallPaper.document.size, "jpg", tL_wallPaper, 1);
        this.z0.f();
        this.Y0 = tL_wallPaper;
        this.G1 = this.L0[2].w;
        p1();
    }

    public final void g1(int i, int i2, boolean z) {
        ao7 ao7Var;
        if (i2 == 0) {
            this.b1 = i;
        } else if (i2 == 1) {
            this.d1 = i;
        } else if (i2 == 2) {
            this.e1 = i;
        } else if (i2 == 3) {
            this.f1 = i;
        }
        s1(z);
        if (this.L0 != null) {
            int i3 = 0;
            while (true) {
                g6d[] g6dVarArr = this.L0;
                if (i3 >= g6dVarArr.length) {
                    break;
                }
                g6d g6dVar = g6dVarArr[i3];
                if (g6dVar != null) {
                    g6dVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.e1 != 0) {
            if (this.V0 != null && gyb.I.o()) {
                this.V0.setTwoSided(true);
            }
            Drawable background = this.z0.getBackground();
            if (background instanceof ao7) {
                ao7Var = (ao7) background;
            } else {
                ao7Var = new ao7();
                ao7Var.t(this.z0);
                if (this.F1) {
                    ao7Var.p(false);
                }
            }
            ao7 ao7Var2 = ao7Var;
            ao7Var2.q(true, this.b1, this.d1, this.e1, this.f1);
            this.z0.setBackground(ao7Var2);
            this.l1 = ao7.g(this.b1, this.d1, this.e1, this.f1);
            this.m1 = 754974720;
        } else if (this.d1 != 0) {
            this.z0.setBackground(new GradientDrawable(hf0.c(this.j1), new int[]{this.b1, this.d1}));
            int W0 = bm.W0(bm.x0(this.b1, this.d1), false);
            this.m1 = W0;
            this.l1 = W0;
        } else {
            this.z0.setBackgroundColor(this.b1);
            int W02 = bm.W0(this.b1, false);
            this.m1 = W02;
            this.l1 = W02;
        }
        int i4 = gyb.Wc;
        boolean d1 = gyb.d1(i4);
        c0c c0cVar = this.a;
        if (!d1 || (this.z0.getBackground() instanceof ao7)) {
            c0cVar.l(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        } else if (gyb.q0() instanceof ao7) {
            getThemedColor(i4);
            c0cVar.l(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        }
        ImageView imageView = this.H0;
        if (imageView != null) {
            izb.s(imageView, gyb.Tc, c0cVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.I0;
        if (imageView2 != null) {
            izb.s(imageView2, gyb.Tc, c0cVar, PorterDuff.Mode.MULTIPLY);
        }
        q0c q0cVar = this.z0;
        if (q0cVar != null) {
            q0cVar.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
            this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
            this.z0.invalidate();
            if (gyb.I.o() && (this.z0.getBackground() instanceof ao7)) {
                k01 k01Var = this.V0;
                if (k01Var != null) {
                    k01Var.setTwoSided(true);
                }
                if (this.n1 < 0.0f) {
                    this.z0.getImageReceiver().W(((ao7) this.z0.getBackground()).h);
                }
            } else {
                this.z0.getImageReceiver().W(null);
                k01 k01Var2 = this.V0;
                if (k01Var2 != null) {
                    k01Var2.setTwoSided(false);
                }
            }
            k01 k01Var3 = this.V0;
            if (k01Var3 != null) {
                k01Var3.setProgress(this.n1);
            }
        }
        wzb wzbVar = this.w0;
        if (wzbVar != null) {
            wzbVar.m1();
        }
        FrameLayout frameLayout = this.A0;
        if (frameLayout != null) {
            int childCount = frameLayout.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                this.A0.getChildAt(i5).invalidate();
            }
        }
        FrameLayout frameLayout2 = this.B0;
        if (frameLayout2 != null) {
            int childCount2 = frameLayout2.getChildCount();
            for (int i6 = 0; i6 < childCount2; i6++) {
                this.B0.getChildAt(i6).invalidate();
            }
        }
    }

    @Override // jt3
    public final int getObserverTag() {
        return this.v1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final cyb getResourceProvider() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return this.N1 ? V0() : super.getThemeDescriptions();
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
    public final void h1(boolean z) {
        int i;
        int i2;
        int i3;
        Drawable q0;
        q0c q0cVar;
        ImageView imageView;
        ImageView imageView2;
        ColorDrawable colorDrawable;
        ao7 ao7Var;
        eyb eybVar = this.w;
        byte b = 0;
        byte b2 = this.b;
        if (b2 == 0 && eybVar == null) {
            this.z0.setBackground(gyb.p0());
        } else {
            if (b2 == 2) {
                Object obj = this.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
                    TLRPC.PhotoSize x = z ? xf4.x(tL_wallPaper.document.thumbs, 100, false, null, false) : null;
                    BitmapDrawable bitmapDrawable = x instanceof TLRPC.TL_photoStrippedSize ? new BitmapDrawable(ut5.B("b", x.bytes)) : null;
                    q0c q0cVar2 = this.z0;
                    q0cVar2.a.Z(vt5.b(tL_wallPaper.document), this.I1, vt5.c(x, tL_wallPaper.document), "100_100_b", bitmapDrawable, tL_wallPaper.document.size, "jpg", tL_wallPaper, 1);
                    q0cVar2.f();
                } else if (obj instanceof d7d) {
                    d7d d7dVar = (d7d) obj;
                    int i4 = d7dVar.f;
                    int i5 = d7dVar.e;
                    int i6 = d7dVar.d;
                    int i7 = d7dVar.c;
                    int i8 = d7dVar.b;
                    this.j1 = i4;
                    g1(i8, 0, false);
                    if (i7 != 0) {
                        g1(i7, 1, false);
                    }
                    g1(i6, 2, false);
                    g1(i5, 3, false);
                    TLRPC.TL_wallPaper tL_wallPaper2 = this.Y0;
                    if (tL_wallPaper2 != null) {
                        q0c q0cVar3 = this.z0;
                        vt5 b3 = vt5.b(tL_wallPaper2.document);
                        String str = this.I1;
                        TLRPC.TL_wallPaper tL_wallPaper3 = this.Y0;
                        q0cVar3.h(1, tL_wallPaper3.document.size, b3, null, tL_wallPaper3, str, null, "jpg");
                    } else if ("d".equals(d7dVar.a)) {
                        Point point = bm.q;
                        this.z0.setImageBitmap(oqb.d(R.raw.default_pattern, Math.min(point.x, point.y), Math.max(point.x, point.y), Build.VERSION.SDK_INT >= 29 ? 1459617792 : ao7.g(i8, i7, i6, i5)));
                    }
                } else if (obj instanceof e7d) {
                    Bitmap bitmap = this.E1;
                    if (bitmap != null) {
                        this.z0.setImageBitmap(bitmap);
                    } else {
                        e7d e7dVar = (e7d) obj;
                        File file = e7dVar.e;
                        if (file != null) {
                            this.z0.p(file.getAbsolutePath(), this.I1, null);
                        } else {
                            File file2 = e7dVar.d;
                            if (file2 != null) {
                                this.z0.p(file2.getAbsolutePath(), this.I1, null);
                            } else if ("t".equals(e7dVar.a)) {
                                this.z0.setImageDrawable(gyb.X0(false));
                            } else {
                                int i9 = e7dVar.b;
                                if (i9 != 0) {
                                    this.z0.setImageResource(i9);
                                }
                            }
                        }
                    }
                } else if (obj instanceof av6) {
                    av6 av6Var = (av6) obj;
                    TLRPC.Photo photo = av6Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize x2 = xf4.x(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize x3 = xf4.x(av6Var.K.sizes, this.J1, true, null, false);
                        TLRPC.PhotoSize photoSize = x3 != x2 ? x3 : null;
                        this.z0.h(1, photoSize != null ? photoSize.size : 0, vt5.i(photoSize, av6Var.K), vt5.i(x2, av6Var.K), av6Var, this.I1, "100_100_b", "jpg");
                    } else {
                        q0c q0cVar4 = this.z0;
                        String str2 = av6Var.C;
                        String str3 = this.I1;
                        String str4 = av6Var.D;
                        q0cVar4.getClass();
                        q0cVar4.l(vt5.g(str2), str3, vt5.g(str4), "100_100_b", null, null, 0, null);
                    }
                }
            } else if (eybVar == null) {
                this.z0.setBackground(gyb.p0());
            } else {
                df0 df0Var = this.w1;
                if (df0Var != null) {
                    df0Var.dispose();
                    this.w1 = null;
                }
                int B0 = gyb.B0(gyb.ye);
                int i10 = (int) eybVar.j;
                int i11 = i10 != 0 ? i10 : B0;
                int B02 = gyb.B0(gyb.ze);
                long j = eybVar.k;
                int i12 = (int) j;
                if (i12 != 0) {
                    B02 = i12;
                } else if (j != 0) {
                    B02 = 0;
                }
                int B03 = gyb.B0(gyb.Ae);
                long j2 = eybVar.l;
                int i13 = (int) j2;
                if (i13 != 0) {
                    B03 = i13;
                } else if (j2 != 0) {
                    B03 = 0;
                }
                int B04 = gyb.B0(gyb.Be);
                long j3 = eybVar.m;
                int i14 = (int) j3;
                if (i14 != 0) {
                    B04 = i14;
                } else if (j3 != 0) {
                    i = 0;
                    if (!TextUtils.isEmpty(eybVar.o) || gyb.b1()) {
                        i2 = B02;
                        i3 = B03;
                        q0 = gyb.q0();
                        if (q0 != null) {
                            if (q0 instanceof ao7) {
                                ((ao7) q0).t(this.z0);
                            }
                            this.z0.setBackground(q0);
                        }
                    } else {
                        if (B03 != 0) {
                            Drawable background = this.z0.getBackground();
                            if (background instanceof ao7) {
                                ao7Var = (ao7) background;
                            } else {
                                ao7Var = new ao7();
                                ao7Var.t(this.z0);
                                if (this.F1) {
                                    ao7Var.p(false);
                                }
                            }
                            ao7 ao7Var2 = ao7Var;
                            i2 = B02;
                            i3 = B03;
                            ao7Var2.q(true, i11, i2, i3, i);
                            colorDrawable = ao7Var2;
                        } else {
                            i2 = B02;
                            i3 = B03;
                            if (i2 != 0) {
                                hf0 hf0Var = new hf0(hf0.c(eybVar.n), new int[]{i11, i2});
                                this.w1 = hf0Var.f(ekd.J2(3), new j0c(this, b), 100L);
                                colorDrawable = hf0Var;
                            } else {
                                colorDrawable = new ColorDrawable(i11);
                            }
                        }
                        this.z0.setBackground(colorDrawable);
                        TLRPC.TL_wallPaper tL_wallPaper4 = this.Y0;
                        if (tL_wallPaper4 != null) {
                            q0c q0cVar5 = this.z0;
                            vt5 b4 = vt5.b(tL_wallPaper4.document);
                            String str5 = this.I1;
                            TLRPC.TL_wallPaper tL_wallPaper5 = this.Y0;
                            q0cVar5.h(1, tL_wallPaper5.document.size, b4, null, tL_wallPaper5, str5, null, "jpg");
                        }
                    }
                    if (i2 != 0) {
                        int W0 = bm.W0(i11, false);
                        this.m1 = W0;
                        this.l1 = W0;
                    } else if (i3 != 0) {
                        this.l1 = ao7.g(i11, i2, i3, i);
                        this.m1 = 754974720;
                    } else {
                        int W02 = bm.W0(bm.x0(i11, i2), false);
                        this.m1 = W02;
                        this.l1 = W02;
                    }
                    q0cVar = this.z0;
                    if (q0cVar != null) {
                        q0cVar.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
                        this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
                        this.z0.invalidate();
                        if (gyb.I.o() && (this.z0.getBackground() instanceof ao7)) {
                            k01 k01Var = this.V0;
                            if (k01Var != null) {
                                k01Var.setTwoSided(true);
                            }
                            if (this.n1 < 0.0f) {
                                this.z0.getImageReceiver().W(((ao7) this.z0.getBackground()).h);
                            }
                        } else {
                            this.z0.getImageReceiver().W(null);
                            k01 k01Var2 = this.V0;
                            if (k01Var2 != null) {
                                k01Var2.setTwoSided(false);
                            }
                        }
                        k01 k01Var3 = this.V0;
                        if (k01Var3 != null) {
                            k01Var3.setProgress(this.n1);
                        }
                    }
                    if (this.L0 != null) {
                        int i15 = 0;
                        while (true) {
                            g6d[] g6dVarArr = this.L0;
                            if (i15 >= g6dVarArr.length) {
                                break;
                            }
                            g6dVarArr[i15].b(0, i11);
                            this.L0[i15].b(1, i2);
                            this.L0[i15].b(2, i3);
                            this.L0[i15].b(3, i);
                            i15++;
                        }
                    }
                    imageView = this.H0;
                    c0c c0cVar = this.a;
                    if (imageView != null) {
                        izb.s(imageView, gyb.Tc, c0cVar, PorterDuff.Mode.MULTIPLY);
                    }
                    imageView2 = this.I0;
                    if (imageView2 != null) {
                        izb.s(imageView2, gyb.Tc, c0cVar, PorterDuff.Mode.MULTIPLY);
                    }
                    Y0();
                }
                i = B04;
                if (TextUtils.isEmpty(eybVar.o)) {
                }
                i2 = B02;
                i3 = B03;
                q0 = gyb.q0();
                if (q0 != null) {
                }
                if (i2 != 0) {
                }
                q0cVar = this.z0;
                if (q0cVar != null) {
                }
                if (this.L0 != null) {
                }
                imageView = this.H0;
                c0c c0cVar2 = this.a;
                if (imageView != null) {
                }
                imageView2 = this.I0;
                if (imageView2 != null) {
                }
                Y0();
            }
        }
        this.F1 = false;
    }

    public final void i1(long j) {
        this.L1 = j;
        this.M1 = j == 0 || j == getUserConfig().e();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.b != 2) {
            return false;
        }
        if (!this.c2 || motionEvent == null) {
            return true;
        }
        return motionEvent.getY() <= ((float) (a.getCurrentActionBarHeight() + bm.m));
    }

    public final void j1(lm1 lm1Var) {
        float f;
        if (this.z0 == null) {
            return;
        }
        xha xhaVar = this.a.c.a[0];
        Bitmap bitmap = xhaVar.g;
        if (bitmap == null || xhaVar.h != null) {
            f = this.Z1 + 0.0f;
        } else {
            float width = bitmap.getWidth();
            f = ((this.z0.getMeasuredWidth() - (Math.max(this.z0.getMeasuredWidth() / width, this.z0.getMeasuredHeight() / bitmap.getHeight()) * width)) / 2.0f) + this.Z1 + 0.0f;
        }
        float y = lm1Var.getY() - ((-this.z0.K) + 0.0f);
        int measuredHeight = this.z0.getMeasuredHeight();
        float f2 = this.O1 ? this.p1 * this.q1 : 0.0f;
        lm1Var.R = true;
        lm1Var.Q = measuredHeight;
        lm1Var.O = y;
        lm1Var.P = f;
        lm1Var.n0 = f2;
        lm1Var.o0.setColor(hp2.o(-16777216, (int) (f2 * 255.0f)));
        lm1Var.invalidate();
    }

    public final void k1() {
        if (this.v0 == null || this.M0 == null || this.w.g == 0) {
            return;
        }
        SharedPreferences e1 = oj7.e1();
        if (e1.getBoolean("bganimationhint", false)) {
            return;
        }
        if (this.C0 == null) {
            ym5 ym5Var = new ym5(getParentActivity(), 8);
            this.C0 = ym5Var;
            ym5Var.setShowingDuration(5000L);
            this.C0.setAlpha(0.0f);
            this.C0.setVisibility(4);
            this.C0.setText(ki6.M0(2131753737, null));
            this.C0.setExtraTranslationY(bm.M(6.0f));
            this.m0.addView(this.C0, l3f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        bm.g3(new cpb((Object) this, (Object) e1, (byte) 5), 500L);
    }

    public final void l1(int i, boolean z, boolean z2) {
        int indexOf;
        boolean z3 = z && i == 1 && this.Y0 != null;
        byte b = this.b;
        if (z) {
            if (i != 0) {
                this.Z0 = this.Y0;
                this.o1 = this.n1;
                this.S0.f();
                ArrayList arrayList = this.W0;
                if (arrayList != null) {
                    TLRPC.TL_wallPaper tL_wallPaper = this.Y0;
                    if (tL_wallPaper == null) {
                        indexOf = 0;
                    } else {
                        indexOf = arrayList.indexOf(tL_wallPaper) + (b == 2 ? 1 : 0);
                    }
                    this.T0.g1(indexOf, (this.R0.getMeasuredWidth() - bm.M(124.0f)) / 2);
                }
            } else if (b == 2) {
                this.c1 = this.b1;
                int i2 = this.d1;
                this.g1 = i2;
                int i3 = this.e1;
                this.h1 = i3;
                int i4 = this.f1;
                this.i1 = i4;
                this.k1 = this.Q;
                this.X.f(0, 4, i4 != 0 ? 4 : i3 != 0 ? 3 : i2 != 0 ? 2 : 1, false);
                this.X.e(this.f1, 3);
                this.X.e(this.e1, 2);
                this.X.e(this.d1, 1);
                this.X.e(this.b1, 0);
            }
        }
        if (b == 1 || b == 2) {
            this.L0[z3 ? (char) 2 : (char) 0].setVisibility(0);
        }
        if (i == 1) {
            k01 k01Var = this.V0;
            if (!k01Var.N) {
                float f = this.n1;
                if (f < 0.0f) {
                    float f2 = -f;
                    this.n1 = f2;
                    k01Var.setProgress(f2);
                }
            }
        }
        FrameLayout[] frameLayoutArr = this.N0;
        if (!z2) {
            char c = i == 0 ? (char) 1 : (char) 0;
            if (z) {
                frameLayoutArr[i].setVisibility(0);
                if (b == 1) {
                    this.w0.setTranslationY(i == 1 ? -bm.M(21.0f) : 0.0f);
                    this.L0[2].setAlpha(z3 ? 1.0f : 0.0f);
                    this.L0[0].setAlpha(z3 ? 0.0f : 1.0f);
                    if (i == 1) {
                        frameLayoutArr[i].setAlpha(1.0f);
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        frameLayoutArr[c].setAlpha(0.0f);
                    }
                    bm.w1(this.X.F[1]);
                } else if (b == 2) {
                    this.w0.setTranslationY(bm.M((this.C1 == null ? 0 : 58) + 72) + (-bm.M(i == 0 ? 343.0f : 316.0f)) + (X0() ? bm.n : 0));
                    this.L0[2].setAlpha(z3 ? 1.0f : 0.0f);
                    this.L0[0].setAlpha(z3 ? 0.0f : 1.0f);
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
                    bm.w1(this.X.F[1]);
                }
            } else {
                this.w0.setTranslationY(0.0f);
                frameLayoutArr[i].setTranslationY(r9.getMeasuredHeight());
                this.L0[0].setAlpha(1.0f);
                this.L0[2].setAlpha(1.0f);
                this.z0.setAlpha(1.0f);
            }
            if (!z) {
                frameLayoutArr[i].setVisibility(4);
            } else if (frameLayoutArr[c].getVisibility() == 0) {
                frameLayoutArr[c].setAlpha(1.0f);
                frameLayoutArr[c].setVisibility(4);
            }
            if (b == 1 || b == 2) {
                this.L0[z3 ? (char) 0 : (char) 2].setVisibility(4);
                return;
            } else {
                if (i == 1) {
                    frameLayoutArr[c].setAlpha(0.0f);
                    return;
                }
                return;
            }
        }
        this.t1 = new AnimatorSet();
        ArrayList arrayList2 = new ArrayList();
        int i5 = i == 0 ? 1 : 0;
        if (z) {
            frameLayoutArr[i].setVisibility(0);
            if (b == 1) {
                arrayList2.add(ObjectAnimator.ofFloat(this.w0, (Property<wzb, Float>) View.TRANSLATION_Y, i == 1 ? -bm.M(21.0f) : 0.0f));
                g6d g6dVar = this.L0[2];
                Property property = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(g6dVar, (Property<g6d, Float>) property, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.L0[0], (Property<g6d, Float>) property, z3 ? 0.0f : 1.0f));
                if (i == 1) {
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property, 0.0f, 1.0f));
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i5], (Property<FrameLayout, Float>) property, 0.0f));
                }
                bm.w1(this.X.F[1]);
            } else if (b == 2) {
                wzb wzbVar = this.w0;
                Property property2 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(wzbVar, (Property<wzb, Float>) property2, bm.M((this.C1 == null ? 0 : 58) + 72) + (-frameLayoutArr[i].getMeasuredHeight()) + (X0() ? bm.n : 0)));
                g6d g6dVar2 = this.L0[2];
                Property property3 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(g6dVar2, (Property<g6d, Float>) property3, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.L0[0], (Property<g6d, Float>) property3, z3 ? 0.0f : 1.0f));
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
                bm.w1(this.X.F[1]);
            }
        } else {
            wzb wzbVar2 = this.w0;
            Property property4 = View.TRANSLATION_Y;
            arrayList2.add(ObjectAnimator.ofFloat(wzbVar2, (Property<wzb, Float>) property4, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property4, r6.getMeasuredHeight()));
            g6d g6dVar3 = this.L0[0];
            Property property5 = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(g6dVar3, (Property<g6d, Float>) property5, 1.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.L0[2], (Property<g6d, Float>) property5, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.z0, (Property<q0c, Float>) property5, 1.0f));
        }
        this.t1.playTogether(arrayList2);
        this.t1.addListener(new i0c(this, z, i5, i, z3));
        this.t1.setInterpolator(f73.g);
        this.t1.setDuration(200L);
        this.t1.start();
    }

    public final void m1() {
        if (this.j2 != null) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) (X0() ? this.parentLayout.getBottomSheet().getWindow() : getParentActivity().getWindow()).getDecorView();
        Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        this.Q1.setAlpha(0.0f);
        frameLayout.draw(canvas);
        this.Q1.setAlpha(1.0f);
        Paint paint = new Paint(1);
        paint.setColor(-16777216);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint2 = new Paint(1);
        paint2.setFilterBitmap(true);
        int[] iArr = new int[2];
        this.Q1.getLocationInWindow(iArr);
        float f = iArr[0];
        float f2 = iArr[1];
        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        si1 si1Var = new si1(this, getParentActivity(), canvas, (this.Q1.getMeasuredWidth() / 2.0f) + f, (this.Q1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 2);
        this.j2 = si1Var;
        si1Var.setOnTouchListener(new y52((byte) 24));
        this.k2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.l2 = ofFloat;
        ofFloat.addUpdateListener(new ti1(this, (byte) 3));
        this.l2.addListener(new f0c(this, (byte) 4));
        this.l2.setDuration(400L);
        this.l2.setInterpolator(ew3.e);
        this.l2.start();
        frameLayout.addView(this.j2, new ViewGroup.LayoutParams(-1, -1));
        bm.f3(new ozb(this, (byte) 2));
    }

    public final void n1(boolean z) {
        long j = this.L1;
        if (j > 0) {
            this.B1.c(ki6.M0(2131754197, null));
            return;
        }
        if (j >= 0) {
            this.B1.c(ki6.M0(2131754199, null));
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.L1));
        r0c r0cVar = this.B1;
        byte b = 1;
        if (M0 == null) {
            r0cVar.c(ki6.a0(null, null, 2131754198, ki6.M0(2131754900, null).toLowerCase()));
            return;
        }
        r0cVar.c(ki6.a0(null, null, 2131754198, M0.title));
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X1;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < U0()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
            ip2 ip2Var = this.s1;
            if (ip2Var == null) {
                ip2Var = new ip2(R.drawable.mini_switch_lock, 0);
                this.s1 = ip2Var;
                ip2Var.n = 1;
            }
            spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ki6.G(U0(), "ReactionLevelRequiredBtn", new Object[0]));
            this.B1.b(spannableStringBuilder, z);
            return;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.X1;
        if (tL_premium_boostsStatus2 != null) {
            this.B1.b(null, z);
            return;
        }
        if (this.L1 >= 0 || this.V1 || this.W1 || tL_premium_boostsStatus2 != null) {
            return;
        }
        this.V1 = true;
        getMessagesController().G0().a(this.L1, new rzb(this, b));
    }

    public final void o1() {
        if (this.H1 && this.y1 == null) {
            Bitmap bitmap = this.E1;
            if (bitmap != null) {
                this.z1 = bitmap;
                this.y1 = Utilities.e(bitmap);
            } else {
                ImageReceiver imageReceiver = this.z0.getImageReceiver();
                if (imageReceiver.E() || imageReceiver.n0 != null) {
                    this.z1 = imageReceiver.n();
                    this.y1 = Utilities.e(imageReceiver.n());
                }
            }
        }
        if (!this.H1) {
            h1(false);
            return;
        }
        Bitmap bitmap2 = this.y1;
        if (bitmap2 != null) {
            this.z0.setImageBitmap(bitmap2);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!S0(z)) {
            return false;
        }
        Q0(true);
        return super.onBackPressed(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBottomSheetCreated() {
        super.onBottomSheetCreated();
        ir5 ir5Var = this.parentLayout;
        if (ir5Var == null || ir5Var.getBottomSheet() == null) {
            return;
        }
        this.parentLayout.getBottomSheet().H(getThemedColor(gyb.b5));
        if (this.b != 2 || this.L1 == 0) {
            return;
        }
        this.parentLayout.getBottomSheet().t0(-16777216);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        uv7.f(this.currentAccount).b(this, uv7.s3);
        uv7.e().b(this, uv7.n4);
        uv7.e().b(this, uv7.o4);
        getNotificationCenter().b(this, uv7.z5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            uv7.e().b(this, uv7.E4);
        }
        if (b == 2 || b == 1) {
            gyb.N = true;
        }
        if (b == 0 && this.w == null) {
            this.G1 = gyb.f0;
        } else {
            Point point = bm.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / bm.p));
            sb.append("_");
            this.I1 = ss9.k(sb, (int) (max / bm.p), "_f");
            this.J1 = Math.max(point.x, point.y);
            uv7.e().b(this, uv7.k4);
            uv7.e().b(this, uv7.j4);
            this.v1 = lt3.q(this.currentAccount).k();
            if (this.W0 == null) {
                this.W0 = new ArrayList();
                cm7.a0(this.currentAccount).o0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        uv7.f(this.currentAccount).n(this, uv7.s3);
        uv7.e().n(this, uv7.n4);
        uv7.e().n(this, uv7.o4);
        getNotificationCenter().n(this, uv7.z5);
        q4b q4bVar = this.m0;
        if (q4bVar != null && this.S != null) {
            q4bVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.S);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.r1 == null) {
            bm.f3(new jxa((byte) 10));
        }
        int i = uv7.E4;
        if (b == 2) {
            Bitmap bitmap = this.y1;
            if (bitmap != null) {
                bitmap.recycle();
                this.y1 = null;
            }
            this.a.l(null, null, null);
            uv7.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            uv7.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            uv7.e().n(this, uv7.k4);
            uv7.e().n(this, uv7.j4);
        }
        super.onFragmentDestroy();
        R0(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.G1) {
            this.x1.b(false);
        }
        gyb.b = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        t82 t82Var = this.q0;
        if (t82Var != null) {
            t82Var.f();
        }
        w0c w0cVar = this.x0;
        if (w0cVar != null) {
            w0cVar.f();
        }
        if (this.G1) {
            this.x1.b(true);
        }
        gyb.b = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            T0();
            try {
                rsc rscVar = this.l0;
                if (rscVar != null) {
                    bm.z3(rscVar, getThemedColor(gyb.m8));
                }
                k01 k01Var = this.V0;
                if (k01Var != null) {
                    k01Var.setOuterColor(getThemedColor(gyb.Ej));
                    this.V0.invalidate();
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (z || this.b != 2) {
            return;
        }
        this.a.l(null, null, null);
        uv7.e().k(uv7.E4, new Object[0]);
    }

    public final void p1() {
        long j;
        String str;
        File file;
        FrameLayout frameLayout;
        int i;
        Object obj = this.Y0;
        if (obj == null) {
            obj = this.D1;
        }
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            String s = xf4.s(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(s)) {
                return;
            }
            xf4.H(this.currentAccount);
            File L = xf4.L(tL_wallPaper.document, null, true, true);
            j = tL_wallPaper.document.size;
            str = s;
            file = L;
        } else {
            if (!(obj instanceof av6)) {
                return;
            }
            av6 av6Var = (av6) obj;
            TLRPC.Photo photo = av6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize x = xf4.x(photo.sizes, this.J1, true, null, false);
                xf4.H(this.currentAccount);
                file = xf4.L(x, null, true, true);
                str = xf4.s(null, x);
                i = x.size;
            } else {
                file = ut5.w(av6Var.C);
                str = file.getName();
                i = av6Var.G;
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
            lt3.q(i2).v(this);
            this.z0.invalidate();
            if (b == 2) {
                if (j == 0 || this.L1 != 0) {
                    this.u0.setSubtitle(null);
                } else {
                    this.u0.setSubtitle(bm.j0(j, false, false));
                }
            }
        } else {
            lt3.q(i2).a(str, null, this);
            if (b == 2 && this.L1 == 0) {
                this.u0.setSubtitle(ki6.M0(2131748496, null));
            }
            this.z0.invalidate();
        }
        if (this.Y0 == null && (frameLayout = this.A0) != null) {
            frameLayout.setAlpha(exists ? 1.0f : 0.5f);
        }
        if (b == 0) {
            this.e0.setEnabled(exists);
            this.e0.setAlpha(exists ? 1.0f : 0.5f);
            return;
        }
        if (b != 2) {
            this.f.setEnabled(exists);
            this.f.setAlpha(exists ? 1.0f : 0.5f);
            return;
        }
        this.E0.setEnabled(exists);
        r0c r0cVar = this.B1;
        if (r0cVar != null) {
            r0cVar.setAlpha(exists ? 1.0f : 0.5f);
        }
        r0c r0cVar2 = this.C1;
        if (r0cVar2 != null) {
            r0cVar2.setAlpha(exists ? 1.0f : 0.5f);
        }
    }

    public final void q1() {
        this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
        this.z0.invalidate();
        this.R0.m1();
        if (this.n1 >= 0.0f) {
            this.z0.getImageReceiver().W(null);
        } else {
            if (Build.VERSION.SDK_INT >= 29) {
                this.z0.getImageReceiver().P(null);
            }
            if (this.z0.getBackground() instanceof ao7) {
                this.z0.getImageReceiver().W(((ao7) this.z0.getBackground()).h);
            }
        }
        this.a.l(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        Y0();
    }

    public final void r1() {
        byte b = this.b;
        if (b == 1 || b == 2) {
            if (this.Y0 == null && (this.D1 instanceof d7d)) {
                this.L0[2].a(false, true);
            }
            this.L0[this.Y0 != null ? (char) 2 : (char) 0].setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            g6d g6dVar = this.L0[2];
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(g6dVar, (Property<g6d, Float>) property, this.Y0 != null ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.L0[0], (Property<g6d, Float>) property, this.Y0 != null ? 0.0f : 1.0f));
            animatorSet.addListener(new g0c(this));
            animatorSet.setInterpolator(f73.g);
            animatorSet.setDuration(200L);
            animatorSet.start();
            return;
        }
        boolean isEnabled = this.L0[0].isEnabled();
        TLRPC.TL_wallPaper tL_wallPaper = this.Y0;
        if (isEnabled == (tL_wallPaper != null)) {
            return;
        }
        if (tL_wallPaper == null) {
            this.L0[0].a(false, true);
        }
        this.L0[0].setEnabled(this.Y0 != null);
        if (this.Y0 != null) {
            this.L0[0].setVisibility(0);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.L0[1].getLayoutParams();
        AnimatorSet animatorSet2 = new AnimatorSet();
        int M = (bm.M(9.0f) + layoutParams.width) / 2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.L0[0], (Property<g6d, Float>) View.ALPHA, this.Y0 == null ? 0.0f : 1.0f));
        g6d g6dVar2 = this.L0[0];
        Property property2 = View.TRANSLATION_X;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(g6dVar2, (Property<g6d, Float>) property2, this.Y0 != null ? 0.0f : M));
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.L0[1], (Property<g6d, Float>) property2, this.Y0 == null ? -M : 0.0f));
        animatorSet2.setInterpolator(f73.g);
        animatorSet2.setDuration(200L);
        animatorSet2.addListener(new h0c(this));
        animatorSet2.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x008a, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0088, code lost:
    
        if (r3 != 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r12 != 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0071, code lost:
    
        if (r23.d1 != 0) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s1(boolean z) {
        int i;
        byte b;
        char c;
        float f;
        int i2;
        a0c a0cVar;
        boolean z2;
        int i3;
        BlendMode blendMode;
        int i4 = Build.VERSION.SDK_INT;
        byte b2 = this.b;
        eyb eybVar = this.w;
        if (i4 >= 29) {
            if (b2 == 0) {
                i3 = eybVar != null ? (int) eybVar.l : getThemedColor(gyb.Ae);
            } else if (b2 == 1) {
                i3 = gyb.B0(gyb.Ae);
                long j = eybVar.l;
                int i5 = (int) j;
                if (i5 != 0) {
                    i3 = i5;
                }
            } else {
                if (this.D1 instanceof d7d) {
                    i3 = this.e1;
                }
                i3 = 0;
            }
            if (i3 == 0 || this.n1 < 0.0f) {
                this.z0.getImageReceiver().P(null);
            } else {
                ImageReceiver imageReceiver = this.z0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.P(blendMode);
            }
        }
        byte b3 = 2;
        if (this.F0 != null) {
            if (b2 != 2) {
                if (b2 == 1) {
                    int B0 = gyb.B0(gyb.ze);
                    long j2 = eybVar.k;
                    int i6 = (int) j2;
                    if (i6 != 0) {
                        B0 = i6;
                    } else if (j2 != 0) {
                        B0 = 0;
                    }
                }
                z2 = false;
            }
            boolean z3 = this.F0.getTag() != null;
            this.F0.setTag(z2 ? 1 : null);
            if (z3 != z2) {
                if (z2) {
                    this.F0.setVisibility(0);
                }
                AnimatorSet animatorSet = this.J0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                if (z) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.J0 = animatorSet2;
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.F0, (Property<a0c, Float>) View.ALPHA, z2 ? 1.0f : 0.0f);
                    c = 4;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.F0, (Property<a0c, Float>) View.SCALE_X, z2 ? 1.0f : 0.0f);
                    f = 1.0f;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.F0, (Property<a0c, Float>) View.SCALE_Y, z2 ? 1.0f : 0.0f);
                    g6d g6dVar = this.L0[0];
                    Property property = View.TRANSLATION_X;
                    b = 3;
                    i2 = 5;
                    i = 0;
                    animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(g6dVar, (Property<g6d, Float>) property, z2 ? bm.M(34.0f) : 0.0f), ObjectAnimator.ofFloat(this.L0[1], (Property<g6d, Float>) property, z2 ? -bm.M(34.0f) : 0.0f), ObjectAnimator.ofFloat(this.L0[2], (Property<g6d, Float>) property, z2 ? bm.M(34.0f) : 0.0f));
                    this.J0.setDuration(180L);
                    this.J0.addListener(new f0c(this, b3));
                    this.J0.setInterpolator(f73.g);
                    this.J0.start();
                } else {
                    i = 0;
                    b = 3;
                    c = 4;
                    f = 1.0f;
                    i2 = 5;
                    this.F0.setAlpha(z2 ? 1.0f : 0.0f);
                    this.F0.setScaleX(z2 ? 1.0f : 0.0f);
                    this.F0.setScaleY(z2 ? 1.0f : 0.0f);
                    this.L0[0].setTranslationX(z2 ? bm.M(34.0f) : 0.0f);
                    this.L0[1].setTranslationX(z2 ? -bm.M(34.0f) : 0.0f);
                    this.L0[2].setTranslationX(z2 ? bm.M(34.0f) : 0.0f);
                }
                a0cVar = this.G0;
                if (a0cVar == null) {
                    int i7 = a0cVar.getTag() != null ? 1 : i;
                    this.G0.setTag(1);
                    if (i7 != 1) {
                        this.G0.setVisibility(i);
                        AnimatorSet animatorSet3 = this.K0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        if (!z) {
                            float f2 = f;
                            this.G0.setAlpha(f2);
                            this.G0.setScaleX(f2);
                            this.G0.setScaleY(f2);
                            this.M0[0].setTranslationX(-bm.M(34.0f));
                            this.M0[1].setTranslationX(bm.M(34.0f));
                            return;
                        }
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.K0 = animatorSet4;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.G0, (Property<a0c, Float>) View.ALPHA, f);
                        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.G0, (Property<a0c, Float>) View.SCALE_X, f);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.G0, (Property<a0c, Float>) View.SCALE_Y, f);
                        g6d g6dVar2 = this.M0[0];
                        Property property2 = View.TRANSLATION_X;
                        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(g6dVar2, (Property<g6d, Float>) property2, -bm.M(34.0f));
                        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.M0[1], (Property<g6d, Float>) property2, bm.M(34.0f));
                        Animator[] animatorArr = new Animator[i2];
                        animatorArr[0] = ofFloat4;
                        animatorArr[1] = ofFloat5;
                        animatorArr[2] = ofFloat6;
                        animatorArr[b] = ofFloat7;
                        animatorArr[c] = ofFloat8;
                        animatorSet4.playTogether(animatorArr);
                        this.K0.setDuration(180L);
                        this.K0.addListener(new f0c(this, b));
                        this.K0.setInterpolator(f73.g);
                        this.K0.start();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        i = 0;
        b = 3;
        c = 4;
        f = 1.0f;
        i2 = 5;
        a0cVar = this.G0;
        if (a0cVar == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(cyb cybVar) {
        this.a.a = cybVar;
    }

    public final void t1() {
        int childCount = this.R0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.R0.getChildAt(i);
            if (childAt instanceof ka8) {
                ((ka8) childAt).w(true);
            }
        }
    }

    @Override // jt3
    public final void i(long j, long j2) {
    }

    @Override // jt3
    public final void m(long j, long j2) {
    }

    public a1c(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new c0c(this);
        this.d = true;
        this.n = 1;
        uxb uxbVar = new uxb(this, 0, false);
        this.T = uxbVar;
        uxb uxbVar2 = new uxb(this, 0, true);
        this.U = uxbVar2;
        uxb uxbVar3 = new uxb(this, 1, false);
        this.V = uxbVar3;
        uxb uxbVar4 = new uxb(this, 1, true);
        this.W = uxbVar4;
        this.Z = -1;
        this.a0 = new ozb(this, (byte) 0);
        this.y0 = new q0c[2];
        this.N0 = new FrameLayout[2];
        this.O0 = new TextView[2];
        this.P0 = new TextView[2];
        this.Q0 = new FrameLayout[2];
        this.X0 = new HashMap();
        this.n1 = 0.5f;
        this.p1 = 0.0f;
        this.u1 = PorterDuff.Mode.SRC_IN;
        this.A1 = 1.0f;
        this.I1 = "640_360";
        this.J1 = 1920;
        this.M1 = true;
        this.U1 = new kz4(getParentActivity(), new c09(this, (byte) 19));
        this.V1 = false;
        this.W1 = false;
        this.b = (byte) 2;
        this.D1 = obj;
        this.E1 = bitmap;
        this.F1 = z;
        if (obj instanceof d7d) {
            d7d d7dVar = (d7d) obj;
            this.G1 = d7dVar.i;
            TLRPC.TL_wallPaper tL_wallPaper = d7dVar.g;
            this.Y0 = tL_wallPaper;
            if (tL_wallPaper != null) {
                float f = d7dVar.h;
                this.n1 = f;
                if (f < 0.0f && !gyb.I.o()) {
                    this.n1 *= -1.0f;
                }
            }
        }
        uxbVar.v = true;
        uxbVar3.v = true;
        uxbVar2.v = true;
        uxbVar4.v = true;
    }

    public a1c(fyb fybVar) {
        this(fybVar, false, 0, false, false);
    }
}
