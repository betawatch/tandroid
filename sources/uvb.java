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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public class uvb extends e implements qr3, kr7 {
    public FrameLayout A0;
    public float A1;
    public FrameLayout B0;
    public lvb B1;
    public lj5 C0;
    public lvb C1;
    public AnimatorSet D0;
    public Object D1;
    public final int E;
    public fc0 E0;
    public Bitmap E1;
    public final int F;
    public tub F0;
    public boolean F1;
    public final int G;
    public tub G0;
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
    public tvb K1;
    public final long L;
    public w0d[] L0;
    public long L1;
    public final long M;
    public w0d[] M0;
    public boolean M1;
    public final long N;
    public final FrameLayout[] N0;
    public boolean N1;
    public final float O;
    public final TextView[] O0;
    public boolean O1;
    public final String P;
    public final TextView[] P0;
    public t69 P1;
    public final int Q;
    public final FrameLayout[] Q0;
    public r7 Q1;
    public long R;
    public utb R0;
    public ValueAnimator R1;
    public i75 S;
    public svb S0;
    public uo0 S1;
    public final ssb T;
    public a86 T0;
    public sub T1;
    public final ssb U;
    public li5 U0;
    public final fx4 U1;
    public final ssb V;
    public nz0 V0;
    public boolean V1;
    public final ssb W;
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
    public final vub a;
    public final Runnable a0;
    public TLRPC.TL_wallPaper a1;
    public float a2;
    public final byte b;
    public boolean b0;
    public int b1;
    public float b2;
    public Scroller c;
    public m81 c0;
    public int c1;
    public boolean c2;
    public final boolean d;
    public FrameLayout d0;
    public int d1;
    public int d2;
    public k62 e;
    public TextView e0;
    public int e1;
    public ValueAnimator e2;
    public r7 f;
    public TextView f0;
    public int f1;
    public boolean f2;
    public final dtb g0;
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
    public uh1 j2;
    public ArrayList k0;
    public int k1;
    public float k2;
    public lnc l0;
    public int l1;
    public ValueAnimator l2;
    public xub m0;
    public int m1;
    public int n;
    public UndoView n0;
    public float n1;
    public FrameLayout o0;
    public float o1;
    public ub9 p0;
    public float p1;
    public c30 q0;
    public float q1;
    public Drawable r;
    public xr4 r0;
    public mvb r1;
    public int s;
    public z77 s0;
    public zn2 s1;
    public boolean t0;
    public AnimatorSet t1;
    public a u0;
    public final PorterDuff.Mode u1;
    public k7 v0;
    public int v1;
    public final ctb w;
    public qub w0;
    public ee0 w1;
    public boolean x;
    public qvb x0;
    public g1d x1;
    public final int y;
    public final kvb[] y0;
    public Bitmap y1;
    public kvb z0;
    public Bitmap z1;

    /* JADX WARN: Multi-variable type inference failed */
    public uvb(dtb dtbVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        ctb i2;
        this.a = new vub(this);
        this.d = true;
        this.n = 1;
        ssb ssbVar = new ssb(this, 0, false);
        this.T = ssbVar;
        ssb ssbVar2 = new ssb(this, 0, true);
        this.U = ssbVar2;
        ssb ssbVar3 = new ssb(this, 1, false);
        this.V = ssbVar3;
        ssb ssbVar4 = new ssb(this, 1, true);
        this.W = ssbVar4;
        this.Z = -1;
        this.a0 = new iub(this, (byte) 0);
        this.y0 = new kvb[2];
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
        this.U1 = new fx4(getParentActivity(), new bc9((Object) this, (byte) 17));
        this.V1 = false;
        this.W1 = false;
        this.b = i;
        this.h0 = z3;
        this.g0 = dtbVar;
        this.j0 = z;
        this.i0 = z2;
        if (i == 1) {
            i2 = dtbVar.i(!z2);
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
            i2 = dtbVar.i(false);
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
            etb.M = etb.B0();
            etb.O = true;
            etb.P = true;
            etb.t(dtbVar, false, false);
        }
        or7.e().k(or7.x4, new Object[0]);
        ssbVar.v = true;
        ssbVar3.v = true;
        ssbVar2.v = true;
        ssbVar4.v = true;
    }

    @Override // qr3
    public final void B(boolean z) {
        o1();
    }

    public final void N0() {
        AnimatorSet animatorSet = this.D0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.D0 = animatorSet2;
        boolean z = this.G1;
        kvb kvbVar = this.z0;
        byte b = 1;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(kvbVar, (Property<kvb, Float>) View.SCALE_X, this.A1), ObjectAnimator.ofFloat(this.z0, (Property<kvb, Float>) View.SCALE_Y, this.A1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(kvbVar, (Property<kvb, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.z0, (Property<kvb, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.z0, (Property<kvb, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.z0, (Property<kvb, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.D0.setInterpolator(q53.g);
        this.D0.addListener(new zub(this, b));
        this.D0.start();
    }

    @Override // qr3
    public final void O(String str) {
        o1();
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
    public final void O0(boolean z) {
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
            if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < T0()) {
                getMessagesController().G0().b(this.L1, this.X1, new lub(this, b));
                return;
            } else if (this.X1 == null) {
                return;
            }
        }
        if (!getUserConfig().p() && z) {
            showDialog(new op8((e) this, 22, true));
            return;
        }
        dtb dtbVar = etb.I;
        String h = dtbVar.h(null, this.H1);
        int i8 = 0;
        String h2 = this.H1 ? dtbVar.h(null, false) : h;
        File e = x0d.e(h);
        Object obj3 = this.D1;
        if (obj3 instanceof TLRPC.TL_wallPaper) {
            Bitmap bitmap = this.z1;
            if (bitmap != null) {
                try {
                    x0d.c(bitmap, Bitmap.CompressFormat.JPEG, e);
                } catch (Exception e2) {
                    zd4.g(e2, true);
                }
            } else {
                ImageReceiver imageReceiver = this.z0.getImageReceiver();
                if (imageReceiver.E() || imageReceiver.n0 != null) {
                    try {
                        x0d.c(imageReceiver.n(), Bitmap.CompressFormat.JPEG, e);
                    } catch (Exception e3) {
                        zd4.g(e3, true);
                    }
                }
                z2 = false;
                if (!z2) {
                    TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) this.D1;
                    ud4.H(this.currentAccount);
                    try {
                        z2 = x0d.a(ud4.L(tL_wallPaper3.document, null, true, true), e);
                    } catch (Exception e4) {
                        zd4.g(e4, true);
                        z2 = false;
                    }
                }
                j = 0;
            }
            z2 = true;
            if (!z2) {
            }
            j = 0;
        } else if (obj3 instanceof p1d) {
            TLRPC.TL_wallPaper tL_wallPaper4 = this.Y0;
            if (tL_wallPaper4 == null || tL_wallPaper4.document == null) {
                j = 0;
            } else {
                try {
                    ud4.H(this.currentAccount);
                    j = 0;
                    try {
                        e1d.e(pl5.c(c1d.b(this.Y0)), new adb(ud4.L(this.Y0.document, null, true, true), (byte) 4));
                    } catch (Throwable th) {
                        th = th;
                        zd4.g(th, true);
                        z2 = true;
                        z3 = false;
                        i = 4;
                        if (this.H1) {
                        }
                        obj = this.D1;
                        int i9 = 45;
                        if (obj instanceof TLRPC.TL_wallPaper) {
                        }
                        zsb zsbVar = new zsb();
                        zsbVar.a = h2;
                        zsbVar.b = h;
                        zsbVar.c = str;
                        zsbVar.i = this.H1;
                        zsbVar.j = this.G1;
                        zsbVar.d = i8;
                        zsbVar.e = i4;
                        zsbVar.f = i3;
                        zsbVar.g = i5;
                        zsbVar.h = i2;
                        if (this.O1) {
                        }
                        zsbVar.k = this.n1;
                        obj2 = this.D1;
                        if (obj2 instanceof p1d) {
                        }
                        j2 = this.L1;
                        zsbVar.n = j2;
                        if (j2 != j) {
                        }
                        zsbVar.o = z;
                        fg7.s1(this.currentAccount).L4(file2, zsbVar, str == null && this.L1 == j, 0L);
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
            if (obj3 instanceof q1d) {
                q1d q1dVar = (q1d) obj3;
                if (q1dVar.b != 0 || "t".equals(q1dVar.a)) {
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
                            File file3 = q1dVar.e;
                            file = file3 != null ? file3 : q1dVar.d;
                        } else {
                            Bitmap createBitmap = Bitmap.createBitmap((int) this.b2, this.E1.getHeight(), Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(createBitmap);
                            i = 4;
                            canvas.translate(-((this.Z1 / this.Y1) * (this.E1.getWidth() - createBitmap.getWidth())), 0.0f);
                            canvas.drawBitmap(this.E1, 0.0f, 0.0f, (Paint) null);
                            File file4 = new File(ud4.A(4), Utilities.b.nextInt() + ".jpg");
                            q1dVar.d = file4;
                            x0d.c(createBitmap, Bitmap.CompressFormat.JPEG, file4);
                            createBitmap.recycle();
                            file = q1dVar.d;
                        }
                        z3 = file.equals(e);
                        if (z3) {
                            z2 = true;
                        } else {
                            try {
                                z2 = x0d.a(file, e);
                            } catch (Exception e6) {
                                e = e6;
                                zd4.g(e, true);
                                z2 = false;
                                if (this.H1) {
                                }
                                obj = this.D1;
                                int i92 = 45;
                                if (obj instanceof TLRPC.TL_wallPaper) {
                                }
                                zsb zsbVar2 = new zsb();
                                zsbVar2.a = h2;
                                zsbVar2.b = h;
                                zsbVar2.c = str;
                                zsbVar2.i = this.H1;
                                zsbVar2.j = this.G1;
                                zsbVar2.d = i8;
                                zsbVar2.e = i4;
                                zsbVar2.f = i3;
                                zsbVar2.g = i5;
                                zsbVar2.h = i2;
                                if (this.O1) {
                                }
                                zsbVar2.k = this.n1;
                                obj2 = this.D1;
                                if (obj2 instanceof p1d) {
                                }
                                j2 = this.L1;
                                zsbVar2.n = j2;
                                if (j2 != j) {
                                }
                                zsbVar2.o = z;
                                fg7.s1(this.currentAccount).L4(file2, zsbVar2, str == null && this.L1 == j, 0L);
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
                        zd4.g(e, true);
                        z2 = false;
                        if (this.H1) {
                        }
                        obj = this.D1;
                        int i922 = 45;
                        if (obj instanceof TLRPC.TL_wallPaper) {
                        }
                        zsb zsbVar22 = new zsb();
                        zsbVar22.a = h2;
                        zsbVar22.b = h;
                        zsbVar22.c = str;
                        zsbVar22.i = this.H1;
                        zsbVar22.j = this.G1;
                        zsbVar22.d = i8;
                        zsbVar22.e = i4;
                        zsbVar22.f = i3;
                        zsbVar22.g = i5;
                        zsbVar22.h = i2;
                        if (this.O1) {
                        }
                        zsbVar22.k = this.n1;
                        obj2 = this.D1;
                        if (obj2 instanceof p1d) {
                        }
                        j2 = this.L1;
                        zsbVar22.n = j2;
                        if (j2 != j) {
                        }
                        zsbVar22.o = z;
                        fg7.s1(this.currentAccount).L4(file2, zsbVar22, str == null && this.L1 == j, 0L);
                        if (z5) {
                        }
                        z7 = z6;
                        if (z7) {
                        }
                    }
                }
            } else {
                i = 4;
                if (obj3 instanceof vr6) {
                    vr6 vr6Var = (vr6) obj3;
                    TLRPC.Photo photo = vr6Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize x = ud4.x(photo.sizes, this.J1, true, null, false);
                        ud4.H(this.currentAccount);
                        w = ud4.L(x, null, true, true);
                    } else {
                        w = hq5.w(vr6Var.C);
                    }
                    try {
                        z2 = x0d.a(w, e);
                    } catch (Exception e8) {
                        zd4.g(e8, true);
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
                    x0d.c(this.y1, Bitmap.CompressFormat.JPEG, x0d.e(h2));
                    z2 = true;
                } catch (Throwable th3) {
                    zd4.g(th3, true);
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
            } else if (obj instanceof p1d) {
                if ("d".equals(((p1d) obj).a)) {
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
                if (obj instanceof q1d) {
                    q1d q1dVar2 = (q1d) obj;
                    String str5 = q1dVar2.a;
                    z4 = z3;
                    file2 = q1dVar2.d;
                    str = str5;
                    i2 = 45;
                    tL_wallPaper = null;
                } else {
                    if (obj instanceof vr6) {
                        vr6 vr6Var2 = (vr6) obj;
                        TLRPC.Photo photo2 = vr6Var2.K;
                        if (photo2 != null) {
                            tL_wallPaper2 = null;
                            TLRPC.PhotoSize x2 = ud4.x(photo2.sizes, this.J1, true, null, false);
                            ud4.H(this.currentAccount);
                            w2 = ud4.L(x2, null, true, true);
                        } else {
                            tL_wallPaper2 = null;
                            w2 = hq5.w(vr6Var2.C);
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
            zsb zsbVar222 = new zsb();
            zsbVar222.a = h2;
            zsbVar222.b = h;
            zsbVar222.c = str;
            zsbVar222.i = this.H1;
            zsbVar222.j = this.G1;
            zsbVar222.d = i8;
            zsbVar222.e = i4;
            zsbVar222.f = i3;
            zsbVar222.g = i5;
            zsbVar222.h = i2;
            if (this.O1) {
                float f3 = this.p1;
                if (f3 >= f) {
                    zsbVar222.k = f3;
                    obj2 = this.D1;
                    if (obj2 instanceof p1d) {
                        p1d p1dVar = (p1d) obj2;
                        String str6 = ("c".equals(str) || "t".equals(str) || "d".equals(str)) ? null : str;
                        float f4 = p1dVar.h;
                        if (f4 < f && !etb.I.o()) {
                            f4 *= -1.0f;
                        }
                        if (p1dVar.k != null && p1dVar.b == i8 && p1dVar.c == i4 && p1dVar.d == i3 && p1dVar.e == i5 && TextUtils.equals(p1dVar.a, str6) && p1dVar.f == i2 && (this.Y0 == null || Math.abs(f4 - this.n1) < 0.001f)) {
                            TLRPC.WallPaper wallPaper = p1dVar.k;
                            zsbVar222.l = wallPaper.id;
                            zsbVar222.m = wallPaper.access_hash;
                        }
                    }
                    j2 = this.L1;
                    zsbVar222.n = j2;
                    if (j2 != j && (Y1 = getMessagesController().Y1(this.L1)) != null) {
                        zsbVar222.t = Y1.wallpaper;
                    }
                    zsbVar222.o = z;
                    fg7.s1(this.currentAccount).L4(file2, zsbVar222, str == null && this.L1 == j, 0L);
                    if (z5) {
                        z6 = true;
                    } else {
                        if (this.L1 != j) {
                            if (file2 == null || getMessagesController().K2 != zsbVar222) {
                                z8 = false;
                                dg2.e(this.currentAccount).s(this.L1, null, zsbVar222, this.s0, new jc((byte) 10));
                            } else {
                                tL_wallPaper = new TLRPC.TL_wallPaper();
                                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                                tL_wallPaper.settings = tL_wallPaperSettings;
                                tL_wallPaperSettings.intensity = (int) (zsbVar222.k * 100.0f);
                                tL_wallPaperSettings.blur = zsbVar222.i;
                                tL_wallPaperSettings.motion = zsbVar222.j;
                                tL_wallPaper.uploadingImage = file2.getAbsolutePath();
                                Bitmap createBitmap2 = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                                Canvas canvas2 = new Canvas(createBitmap2);
                                float max = Math.max(50.0f / this.z0.getMeasuredWidth(), 50.0f / this.z0.getMeasuredHeight());
                                canvas2.scale(max, max);
                                int measuredHeight = this.z0.getMeasuredHeight();
                                int measuredWidth = this.z0.getMeasuredWidth();
                                kvb kvbVar = this.z0;
                                if (measuredHeight > measuredWidth) {
                                    f2 = f;
                                    canvas2.translate(f2, (-(kvbVar.getMeasuredHeight() - this.z0.getMeasuredWidth())) / 2.0f);
                                } else {
                                    f2 = f;
                                    canvas2.translate((-(kvbVar.getMeasuredWidth() - this.z0.getMeasuredHeight())) / 2.0f, f2);
                                }
                                float f5 = this.p1;
                                this.p1 = f2;
                                this.z0.draw(canvas2);
                                this.p1 = f5;
                                Utilities.blurBitmap(createBitmap2, 3);
                                tL_wallPaper.stripedThumb = createBitmap2;
                                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                                oca.B(this.currentAccount);
                                tL_messageService.random_id = oca.D();
                                tL_messageService.dialog_id = this.L1;
                                tL_messageService.unread = true;
                                tL_messageService.out = true;
                                int i12 = getUserConfig().i();
                                tL_messageService.id = i12;
                                tL_messageService.local_id = i12;
                                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.L1));
                                if (ae2.T(M0)) {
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
                                arrayList.add(new z77(this.currentAccount, tL_messageService, false, false));
                                new ArrayList().add(tL_messageService);
                                fg7.s1(this.currentAccount).z5(0, this.L1, arrayList);
                                if (this.L1 >= j) {
                                    TLRPC.UserFull Y12 = getMessagesController().Y1(this.L1);
                                    if (Y12 != null) {
                                        Y12.wallpaper = tL_wallPaper;
                                        or7.f(this.currentAccount).k(or7.E0, Long.valueOf(this.L1), Y12);
                                    }
                                } else {
                                    TLRPC.ChatFull N0 = getMessagesController().N0(-this.L1);
                                    if (N0 != null) {
                                        N0.wallpaper = tL_wallPaper;
                                        or7 f6 = or7.f(this.currentAccount);
                                        z8 = false;
                                        Object[] objArr = new Object[i];
                                        objArr[0] = N0;
                                        objArr[1] = 0;
                                        Boolean bool = Boolean.FALSE;
                                        objArr[2] = bool;
                                        objArr[3] = bool;
                                        f6.k(or7.T, objArr);
                                    }
                                }
                                z8 = false;
                            }
                            this.f2 = true;
                            tvb tvbVar = this.K1;
                            if (tvbVar != null) {
                                tvbVar.a(tL_wallPaper);
                            }
                            finishFragment();
                            z7 = z8;
                            if (z7) {
                                tvb tvbVar2 = this.K1;
                                if (tvbVar2 != null) {
                                    tvbVar2.a(tL_wallPaper);
                                }
                                finishFragment();
                                return;
                            }
                            return;
                        }
                        etb.b0 = getThemedColor(etb.cd);
                        etb.I.v("t".equals(zsbVar222.c) ? null : zsbVar222);
                        z6 = true;
                        etb.s1(true);
                        if (!z4) {
                            hq5.z().M(Utilities.a(e.getAbsolutePath()) + "@100_100");
                        }
                    }
                    z7 = z6;
                    if (z7) {
                    }
                }
            }
            zsbVar222.k = this.n1;
            obj2 = this.D1;
            if (obj2 instanceof p1d) {
            }
            j2 = this.L1;
            zsbVar222.n = j2;
            if (j2 != j) {
                zsbVar222.t = Y1.wallpaper;
            }
            zsbVar222.o = z;
            fg7.s1(this.currentAccount).L4(file2, zsbVar222, str == null && this.L1 == j, 0L);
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
        zsb zsbVar2222 = new zsb();
        zsbVar2222.a = h2;
        zsbVar2222.b = h;
        zsbVar2222.c = str;
        zsbVar2222.i = this.H1;
        zsbVar2222.j = this.G1;
        zsbVar2222.d = i8;
        zsbVar2222.e = i4;
        zsbVar2222.f = i3;
        zsbVar2222.g = i5;
        zsbVar2222.h = i2;
        if (this.O1) {
        }
        zsbVar2222.k = this.n1;
        obj2 = this.D1;
        if (obj2 instanceof p1d) {
        }
        j2 = this.L1;
        zsbVar2222.n = j2;
        if (j2 != j) {
        }
        zsbVar2222.o = z;
        fg7.s1(this.currentAccount).L4(file2, zsbVar2222, str == null && this.L1 == j, 0L);
        if (z5) {
        }
        z7 = z6;
        if (z7) {
        }
    }

    public final void P0(boolean z) {
        byte b = this.b;
        if (b == 2) {
            if (z) {
                return;
            }
            finishFragment();
            return;
        }
        etb.o();
        or7.e().n(this, or7.C4);
        ctb ctbVar = this.w;
        if (b == 1) {
            if (this.i0) {
                ctbVar.c = this.y;
                ctbVar.d = this.E;
                ctbVar.e = this.F;
                ctbVar.f = this.G;
                ctbVar.g = this.H;
                ctbVar.h = this.I;
                ctbVar.i = this.J;
                ctbVar.j = this.K;
                ctbVar.k = this.L;
                ctbVar.l = this.M;
                ctbVar.m = this.N;
                ctbVar.n = this.Q;
                ctbVar.o = this.P;
                ctbVar.p = this.O;
            }
            etb.x1(this.g0, false, true, false, false, false);
        } else {
            if (ctbVar != null) {
                etb.x1(this.g0, false, this.j0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).W(false, false);
            if (this.j0) {
                dtb dtbVar = this.g0;
                if (dtbVar.b != null && etb.H.get(dtbVar.k()) == null) {
                    new File(dtbVar.b).delete();
                }
            }
        }
        if (z) {
            return;
        }
        finishFragment();
    }

    public final BitmapDrawable Q0(Drawable drawable) {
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
        gl.m2(colorMatrix, 0.94f);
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
    public final boolean R0(boolean z) {
        if (this.b == 1) {
            ctb ctbVar = this.w;
            if (ctbVar.c == this.y && ctbVar.d == this.E && ctbVar.e == this.F && ctbVar.f == this.G && ctbVar.g == this.H && ctbVar.h == this.I && ctbVar.i == this.J && ctbVar.j == this.K && ctbVar.k == this.L && ctbVar.l == this.M && ctbVar.m == this.N && Math.abs(ctbVar.p - this.O) <= 0.001f && ctbVar.n == this.Q) {
                String str = ctbVar.o;
                TLRPC.TL_wallPaper tL_wallPaper = this.Y0;
                if (str.equals(tL_wallPaper != null ? tL_wallPaper.slug : "")) {
                    if (this.Y0 != null) {
                        if (ctbVar.q == this.G1) {
                        }
                    }
                }
            }
            if (!z) {
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ue6.M0(2131745662, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.M0(2131745663, null);
            alertDialog$Builder.j(ue6.M0(2131745664, null), new kub(this, (byte) 3));
            alertDialog$Builder.g(ue6.M0(2131747297, null), new kub(this, (byte) 4));
            showDialog(hdVar);
            return false;
        }
        return true;
    }

    public final void S0() {
        int themedColor;
        k62 k62Var = this.e;
        int i = 0;
        if (k62Var != null) {
            k62Var.I(getThemedColor(etb.G8));
            this.e.O(getThemedColor(etb.E8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(etb.d6)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        fc0 fc0Var = this.E0;
        if (fc0Var != null) {
            fc0Var.invalidate();
        }
        if (this.r1 != null) {
            wn5 wn5Var = this.parentLayout;
            if (wn5Var == null || wn5Var.getBottomSheet() == null) {
                setNavigationBarColor(getThemedColor(etb.h5));
            } else {
                this.parentLayout.getBottomSheet().H(getThemedColor(etb.h5));
                if (this.b == 2 && this.L1 != 0) {
                    this.parentLayout.getBottomSheet().t0(-16777216);
                }
            }
        }
        if (this.L0 != null) {
            int i2 = 0;
            while (true) {
                w0d[] w0dVarArr = this.L0;
                if (i2 >= w0dVarArr.length) {
                    break;
                }
                w0d w0dVar = w0dVarArr[i2];
                if (w0dVar != null) {
                    w0dVar.invalidate();
                }
                i2++;
            }
        }
        if (this.M0 != null) {
            while (true) {
                w0d[] w0dVarArr2 = this.M0;
                if (i >= w0dVarArr2.length) {
                    break;
                }
                w0d w0dVar2 = w0dVarArr2[i];
                if (w0dVar2 != null) {
                    w0dVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.g2;
        if (textView != null) {
            cub.X(textView, etb.G6, this.a);
        }
        p pVar = this.X;
        if (pVar != null) {
            pVar.invalidate();
        }
        xr4 xr4Var = this.r0;
        if (xr4Var != null) {
            xr4Var.updateColors();
        }
    }

    public final int T0() {
        return ae2.U(this.currentAccount, -this.L1) ? getMessagesController().l4.p2.f() : getMessagesController().l4.h2.f();
    }

    public final ArrayList U0() {
        e10 e10Var = new e10(this, (byte) 22);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.l0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.s8));
        arrayList.add(new eub(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.C8));
        arrayList.add(new eub(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.D8));
        arrayList.add(new eub(this.u0, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, etb.G8));
        arrayList.add(new eub(this.u0, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, etb.E8));
        p pVar = this.X;
        if (pVar != null) {
            r7 r7Var = pVar.J;
            EditTextBoldCursor[] editTextBoldCursorArr = pVar.F;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new eub(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.L6));
                arrayList.add(new eub(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.k6));
                arrayList.add(new eub(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.l6));
            }
            arrayList.add(new eub(pVar.G, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.I5));
            if (r7Var != null) {
                e10 e10Var2 = new e10(pVar, (byte) 5);
                arrayList.add(new eub(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var2, etb.G6));
                arrayList.add(new eub(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var2, etb.E8));
                arrayList.add(new eub(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var2, etb.F8));
                arrayList.add(new eub(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var2, etb.G8));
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
            ssb ssbVar = this.T;
            ssb ssbVar2 = this.V;
            arrayList.add(new eub(this.w0, 0, new Class[]{yc2.class}, (Paint) null, new Drawable[]{ssbVar, ssbVar2}, (dub) null, etb.ub));
            arrayList.add(new eub(this.w0, 0, new Class[]{yc2.class}, (Paint) null, new Drawable[]{ssbVar, ssbVar2}, (dub) null, etb.vb));
            arrayList.add(new eub(this.w0, 0, new Class[]{yc2.class}, (Paint) null, new Drawable[]{ssbVar, ssbVar2}, (dub) null, etb.wb));
            arrayList.add(new eub(this.w0, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Nd));
            arrayList.add(new eub(this.w0, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Tb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((eub) arrayList.get(i6)).n = this.a;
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
    
        r5 = etb.C0(etb.Fe);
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
    
        r5 = etb.C0(etb.Ge);
        r8 = r2.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0057, code lost:
    
        r5 = etb.C0(etb.He);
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
    public final boolean V0(int i) {
        if (!this.i0) {
            ctb ctbVar = this.w;
            if (i == 1 || i == 2) {
                long j = this.K;
                if (j == 0) {
                    int C0 = etb.C0(etb.Ee);
                    int i2 = (int) ctbVar.j;
                    if (i2 == 0) {
                        i2 = C0;
                    }
                }
            }
            if (i == 1 || i == 3) {
                if (this.y == ctbVar.d) {
                    int i3 = ctbVar.e;
                    int i4 = this.F;
                    if (i4 == 0 ? i3 == 0 || i3 == ctbVar.c : i4 == i3) {
                        int i5 = ctbVar.f;
                        int i6 = this.G;
                        if (i6 == 0 ? i5 == 0 : i6 == i5) {
                            int i7 = ctbVar.g;
                            int i8 = this.H;
                            if (i8 == 0 ? i7 == 0 : i8 == i7) {
                                int i9 = ctbVar.h;
                                int i10 = this.I;
                                if (i10 == 0 ? i9 == 0 : i10 == i9) {
                                    if (this.J == ctbVar.i) {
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

    public boolean W0() {
        wn5 wn5Var = this.parentLayout;
        return (wn5Var == null || wn5Var.getBottomSheet() == null) ? false : true;
    }

    public final void X0() {
        uo0 uo0Var = this.S1;
        if (uo0Var != null) {
            uo0Var.invalidate();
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
                w0d[] w0dVarArr = this.L0;
                if (i3 >= w0dVarArr.length) {
                    break;
                }
                w0d w0dVar = w0dVarArr[i3];
                if (w0dVar != null) {
                    w0dVar.setDimAmount(this.O1 ? this.p1 * this.q1 : 0.0f);
                    this.L0[i3].invalidate();
                }
                i3++;
            }
        }
        if (this.p0 != null) {
            for (int i4 = 0; i4 < this.p0.getChildCount(); i4++) {
                View childAt = this.p0.getChildAt(i4);
                if (childAt instanceof rl1) {
                    i1((rl1) childAt);
                    childAt.invalidate();
                }
            }
        }
        if (this.w0 != null) {
            for (int i5 = 0; i5 < this.w0.getChildCount(); i5++) {
                View childAt2 = this.w0.getChildAt(i5);
                if (childAt2 instanceof rl1) {
                    i1((rl1) childAt2);
                    childAt2.invalidate();
                }
            }
        }
        lvb lvbVar = this.B1;
        if (lvbVar != null) {
            lvbVar.invalidate();
        }
        lvb lvbVar2 = this.C1;
        if (lvbVar2 != null) {
            lvbVar2.invalidate();
        }
        fc0 fc0Var = this.E0;
        if (fc0Var != null) {
            fc0Var.invalidate();
        }
    }

    public final void Y0(kh1 kh1Var) {
        if (getParentActivity() == null) {
            return;
        }
        o76 o76Var = new o76(23, this.currentAccount, this.a, getParentActivity(), this);
        o76Var.m1(kh1Var);
        o76Var.l1(this.X1, true);
        o76Var.n1(this.L1);
        if (!W0()) {
            o76Var.H2 = new iub(this, (byte) 1);
        }
        showDialog(o76Var);
    }

    public final void Z0() {
        dtb dtbVar = etb.M;
        if (dtbVar == null) {
            return;
        }
        int i = dtbVar.a0;
        ctb i2 = i >= 0 ? (ctb) dtbVar.b0.get(i) : dtbVar.i(false);
        if (this.w != null) {
            b1();
            etb.x1(this.g0, true, false, false, false, false);
            if (etb.M != null) {
                etb.O = false;
                etb.P = false;
                etb.M = null;
            }
            etb.t(this.g0, true, this.h0);
            ((ActionBarLayout) this.parentLayout).W(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).W(false, false);
            File file = new File(this.g0.b);
            dtb dtbVar2 = this.g0;
            etb.u(file, dtbVar2.a, dtbVar2.G, false);
            fg7.s1(this.g0.F).I4(this.g0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.g0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            or7.e().k(or7.s4, dtbVar, i2, Boolean.valueOf(this.j0));
        }
        etb.K1(eVar);
    }

    public final /* synthetic */ void a1(TLObject tLObject) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        boolean z = tLObject instanceof TL_account.TL_wallPapers;
        ctb ctbVar = this.w;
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
                        if (ctbVar != null && (str = ctbVar.o) != null && str.equals(tL_wallPaper2.slug)) {
                            this.Y0 = tL_wallPaper2;
                            g1(false);
                            o1();
                        } else if (ctbVar == null) {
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
            svb svbVar = this.S0;
            if (svbVar != null) {
                svbVar.f();
            }
            vi7.a0(this.currentAccount).q1(1, tL_wallPapers.wallpapers);
        }
        if (this.Y0 != null || ctbVar == null || TextUtils.isEmpty(ctbVar.o)) {
            return;
        }
        TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
        TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
        tL_inputWallPaperSlug.slug = ctbVar.o;
        getwallpaper.wallpaper = tL_inputWallPaperSlug;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(getwallpaper, new oub(this, b)), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.i5));
        hashSet.add(Integer.valueOf(etb.h5));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.ec));
        hashSet.add(Integer.valueOf(etb.fe));
        hashSet.add(Integer.valueOf(etb.jc));
        hashSet.add(Integer.valueOf(etb.ee));
        hashSet.add(Integer.valueOf(etb.Wb));
        hashSet.add(Integer.valueOf(etb.Rd));
        hashSet.add(Integer.valueOf(etb.Ub));
        hashSet.add(Integer.valueOf(etb.Pd));
        hashSet.add(Integer.valueOf(etb.Rb));
        hashSet.add(Integer.valueOf(etb.Ld));
        hashSet.add(Integer.valueOf(etb.jd));
        hashSet.add(Integer.valueOf(etb.Db));
        hashSet.add(Integer.valueOf(etb.Cb));
        hashSet.add(Integer.valueOf(etb.Bb));
        hashSet.add(Integer.valueOf(etb.Ab));
        hashSet.add(Integer.valueOf(etb.Wc));
        hashSet.add(Integer.valueOf(etb.Vc));
        hashSet.add(Integer.valueOf(etb.tb));
        hashSet.add(Integer.valueOf(etb.sb));
        hashSet.add(Integer.valueOf(etb.rb));
        hashSet.add(Integer.valueOf(etb.ta));
        hashSet.add(Integer.valueOf(etb.Uc));
        hashSet.add(Integer.valueOf(etb.ra));
        hashSet.add(Integer.valueOf(etb.L6));
        hashSet.add(Integer.valueOf(etb.Mj));
        hashSet.add(Integer.valueOf(etb.Kj));
        hashSet.add(Integer.valueOf(etb.Je));
        hashSet.add(Integer.valueOf(etb.Ke));
        hashSet.add(Integer.valueOf(etb.s8));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.B8));
    }

    public final void b1() {
        TLRPC.TL_wallPaper tL_wallPaper;
        ctb ctbVar = this.w;
        if (ctbVar == null || TextUtils.isEmpty(ctbVar.o) || (tL_wallPaper = this.Y0) == null || tL_wallPaper.document == null) {
            return;
        }
        try {
            ud4.H(this.currentAccount);
            e1d.e(pl5.c(ctbVar.o), new adb(ud4.L(this.Y0.document, null, true, true), (byte) 3));
        } catch (Throwable th) {
            zd4.g(th, true);
        }
    }

    public final void c1() {
        d1(2, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (r7.pattern == false) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0f95  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0e04  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0743  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x082e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x08af  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x08f7  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0907 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x08c8  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x090f A[EDGE_INSN: B:247:0x090f->B:248:0x090f BREAK  A[LOOP:2: B:197:0x082a->B:224:0x0907], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0914  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0a35  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0d97  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0da1  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0a42  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0826  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01a0 A[LOOP:0: B:45:0x019c->B:47:0x01a0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01cb A[EDGE_INSN: B:48:0x01cb->B:49:0x01cb BREAK  A[LOOP:0: B:45:0x019c->B:47:0x01a0], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0e02  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0e3d  */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v21 */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        boolean z;
        wn5 wn5Var;
        final byte b;
        byte b2;
        int i;
        kvb[] kvbVarArr;
        boolean z2;
        int i2;
        float f;
        int i3;
        int i4;
        Object obj;
        int i5;
        byte b3;
        int i6;
        final int i7;
        vub vubVar;
        byte b4;
        final int i8;
        FrameLayout.LayoutParams e;
        float f2;
        float f3;
        dtb dtbVar;
        ?? r14;
        byte b5;
        final byte b6;
        wn5 wn5Var2;
        int i9;
        this.T.p = getResourceProvider();
        this.U.p = getResourceProvider();
        this.V.p = getResourceProvider();
        this.W.p = getResourceProvider();
        byte b7 = 1;
        this.hasOwnBackground = true;
        mvb mvbVar = this.r1;
        byte b8 = 0;
        boolean z3 = (mvbVar == null || this.L1 == 0) ? false : true;
        this.N1 = z3;
        if (z3) {
            Object obj2 = this.D1;
            if (!(obj2 instanceof q1d)) {
                if (obj2 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                    if (tL_wallPaper.document != null) {
                    }
                }
            }
            z = true;
            this.O1 = z;
            if (z) {
                this.q1 = mvbVar.b() ? 1.0f : 0.0f;
            }
            wn5Var = this.parentLayout;
            if (wn5Var != null && ((ActionBarLayout) wn5Var).y()) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.o0 = new FrameLayout(context);
            b = 3;
            if (this.O1 && wja.R < 3) {
                gl.e3(new iub(this, b), 2000L);
            }
            this.actionBar.x().a(0, R.drawable.outline_header_search).M().K(new gvb()).setSearchFieldHint(ue6.L0(2131745554));
            this.actionBar.setBackButtonDrawable(new l57());
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitle(ue6.L0(2131743815));
            idb idbVar = new idb(b, context, this);
            this.o0 = idbVar;
            cub.h(etb.d6, getResourceProvider(), idbVar);
            this.o0.addView(this.actionBar, vxe.c(-2.0f, -1));
            ub9 ub9Var = new ub9(context);
            this.p0 = ub9Var;
            ub9Var.setVerticalScrollBarEnabled(true);
            this.p0.setItemAnimator(null);
            this.p0.setLayoutAnimation(null);
            this.p0.setLayoutManager(new a86(1, false));
            final byte b9 = 2;
            this.p0.setVerticalScrollbarPosition(!ue6.a0 ? 1 : 2);
            ub9 ub9Var2 = this.p0;
            b2 = this.b;
            ub9Var2.setPadding(0, 0, 0, gl.M(b2 == 0 ? 12.0f : 0.0f));
            this.p0.setOnItemClickListener(new m5(b8));
            this.o0.addView(this.p0, vxe.e(-1, -1, 51));
            xr4 xr4Var = new xr4(context, this.resourceProvider);
            this.r0 = xr4Var;
            xr4Var.setImageResource(R.drawable.floating_pencil);
            this.o0.addView(this.r0, xr4.b());
            c30 c30Var = new c30(context);
            this.q0 = c30Var;
            this.p0.setAdapter(c30Var);
            this.v0 = new k7(b, context, this);
            this.x0 = new qvb(this, context);
            this.u0 = createActionBar(context);
            if (gl.P1()) {
                this.u0.setOccupyStatusBar(false);
            }
            this.u0.setBackButtonDrawable(new qd0(false));
            this.u0.setActionBarMenuOnItemClick(new jvb(this));
            i = 0;
            while (true) {
                kvbVarArr = this.y0;
                if (i < 2) {
                    break;
                }
                kvbVarArr[i] = new kvb(this, (Activity) getContext());
                this.v0.addView(kvbVarArr[i], vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                i++;
            }
            kvb kvbVar = kvbVarArr[0];
            this.z0 = kvbVar;
            kvbVar.setVisibility(0);
            kvbVarArr[1].setVisibility(8);
            if (b2 == 2) {
                this.z0.getImageReceiver().h1 = new kub(this, b8);
            }
            z2 = this.x0.e;
            dtb dtbVar2 = this.g0;
            final byte b10 = 4;
            if (!z2) {
                this.u0.setTitle("Telegram Beta Chat");
                this.u0.setSubtitle(ue6.G(505, "Members", new Object[0]));
            } else if (b2 == 2) {
                long j = this.L1;
                a aVar = this.u0;
                if (j != 0) {
                    aVar.setTitle(ue6.L0(2131742500));
                } else {
                    aVar.setTitle(ue6.L0(2131753726));
                }
                r6 x = this.u0.x();
                Object obj3 = this.D1;
                if ((obj3 instanceof q1d) && ((q1d) obj3).e != null) {
                    x.a(7, R.drawable.msg_header_draw);
                }
                if (this.L1 == 0) {
                    boolean z4 = r11.a;
                    Object obj4 = this.D1;
                    if (((obj4 instanceof p1d) && !"d".equals(((p1d) obj4).a)) || (this.D1 instanceof TLRPC.TL_wallPaper)) {
                        x.a(5, R.drawable.msg_header_share);
                    }
                }
                if (this.L1 != 0 && this.N1) {
                    t69 t69Var = new t69(R.raw.sun, gl.M(28.0f), gl.M(28.0f), true, null);
                    this.P1 = t69Var;
                    this.Q1 = x.d(6, t69Var);
                    this.P1.h = true;
                    mvb mvbVar2 = this.r1;
                    if (mvbVar2 == null || mvbVar2.b()) {
                        this.P1.H(35);
                        this.P1.K(36);
                    } else {
                        this.P1.K(0);
                        this.P1.H(0);
                    }
                    this.P1.a0 = true;
                    int u0 = etb.u0(etb.J9);
                    this.P1.L(u0, "Sunny");
                    this.P1.L(u0, "Path 6");
                    this.P1.L(u0, "Path");
                    this.P1.L(u0, "Path 5");
                    this.P1.j();
                }
            } else if (b2 == 1) {
                r6 x2 = this.u0.x();
                this.f = x2.e(4, ue6.L0(2131745664));
                k62 k62Var = new k62(this, context, x2);
                this.e = k62Var;
                k62Var.setSubMenuOpenSide(1);
                this.e.g(2, ue6.L0(2131751973));
                this.e.g(1, ue6.L0(2131751972));
                this.e.g(3, ue6.L0(2131751971));
                k62 k62Var2 = this.e;
                k62Var2.S = false;
                k62Var2.setForceSmoothKeyboard(true);
                this.u0.addView(this.e, vxe.d(-2, -1.0f, 51, gl.P1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
                this.e.setOnClickListener(new View.OnClickListener(this) { // from class: jub
                    public final /* synthetic */ uvb b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = b9;
                        uvb uvbVar = this.b;
                        switch (b11) {
                            case 0:
                                uvbVar.P0(false);
                                break;
                            case 1:
                                uvbVar.Z0();
                                break;
                            case 2:
                                uvbVar.e.U(null, null);
                                break;
                            case 3:
                                uvbVar.O0(false);
                                break;
                            default:
                                uvbVar.O0(true);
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
                int i10 = etb.A8;
                cub.X(textView2, i10, getResourceProvider());
                this.h.setTypeface(gl.o());
                this.h.setText(ue6.L0(2131751972));
                Drawable mutate = context.getResources().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                cub.x(this.h, mutate, i10, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                this.h.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
                this.h.setCompoundDrawablePadding(gl.M(4.0f));
                this.h.setPadding(0, 0, gl.M(10.0f), 0);
                this.e.addView(this.h, vxe.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 1.0f));
            } else {
                TLRPC.TL_theme tL_theme = dtbVar2.G;
                String l = tL_theme != null ? tL_theme.title : dtbVar2.l();
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf >= 0) {
                    l = l.substring(0, lastIndexOf);
                }
                this.u0.setTitle(l);
                TLRPC.TL_theme tL_theme2 = dtbVar2.G;
                if (tL_theme2 == null || (i2 = tL_theme2.installs_count) <= 0) {
                    this.u0.setSubtitle(ue6.w((System.currentTimeMillis() / 1000) - 3600, null));
                } else {
                    this.u0.setSubtitle(ue6.G(i2, "ThemeInstallCount", new Object[0]));
                }
            }
            this.w0 = new qub(this, context);
            rub rubVar = new rub(this);
            rubVar.C = false;
            this.w0.setItemAnimator(rubVar);
            this.w0.setVerticalScrollBarEnabled(true);
            this.w0.setOverScrollMode(2);
            qub qubVar = this.w0;
            if (b2 != 2) {
                qubVar.setPadding(0, gl.M(4.0f), 0, (gl.M(72 + ((this.M1 || this.L1 <= 0) ? 0 : 58)) - 12) + (W0() ? gl.n : 0));
            } else if (b2 == 1) {
                qubVar.setPadding(0, gl.M(4.0f), 0, gl.M(16.0f));
            } else {
                qubVar.setPadding(0, gl.M(4.0f), 0, gl.M(4.0f));
            }
            this.w0.setClipToPadding(false);
            this.w0.setLayoutManager(new a86(1, true));
            this.w0.setVerticalScrollbarPosition(!ue6.a0 ? 1 : 2);
            k7 k7Var = this.v0;
            qub qubVar2 = this.w0;
            if (b2 != 1) {
                k7Var.addView(qubVar2, vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 273.0f));
                this.w0.setOnItemClickListener(new kub(this, b7));
                f = 16.0f;
                i3 = -1;
            } else {
                f = 16.0f;
                i3 = -1;
                k7Var.addView(qubVar2, vxe.e(-1, -1, 51));
            }
            this.w0.setOnScrollListener(new x5b(this, b));
            this.v0.addView(this.u0, vxe.c(-2.0f, i3));
            g1d g1dVar = new g1d(context);
            this.x1 = g1dVar;
            g1dVar.n = new kub(this, b9);
            ctb ctbVar = this.w;
            if (b2 != 1 || b2 == 2) {
                if (b2 != 2) {
                    fc0 fc0Var = new fc0(this, context, W0());
                    this.E0 = fc0Var;
                    fc0Var.setWillNotDraw(false);
                    i4 = 2;
                    this.E0.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f) + (W0() ? gl.n : 0));
                    this.v0.addView(this.E0, vxe.e(-1, 0, 81));
                    lvb lvbVar = new lvb(this, context);
                    this.B1 = lvbVar;
                    g4f.b(lvbVar, 0.033f, 1.2f);
                    m1(false);
                    this.B1.setOnClickListener(new View.OnClickListener(this) { // from class: jub
                        public final /* synthetic */ uvb b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b11 = b;
                            uvb uvbVar = this.b;
                            switch (b11) {
                                case 0:
                                    uvbVar.P0(false);
                                    break;
                                case 1:
                                    uvbVar.Z0();
                                    break;
                                case 2:
                                    uvbVar.e.U(null, null);
                                    break;
                                case 3:
                                    uvbVar.O0(false);
                                    break;
                                default:
                                    uvbVar.O0(true);
                                    break;
                            }
                        }
                    });
                    if (this.L1 <= 0 || this.M1 || this.s0 != null) {
                        this.E0.addView(this.B1, vxe.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    } else {
                        lvb lvbVar2 = new lvb(this, context);
                        this.C1 = lvbVar2;
                        g4f.b(lvbVar2, 0.033f, 1.2f);
                        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.L1));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
                        if (!getUserConfig().p()) {
                            spannableStringBuilder.append((CharSequence) "l ");
                            spannableStringBuilder.setSpan(new zn2(R.drawable.msg_mini_lock3), 0, 1, 33);
                        }
                        spannableStringBuilder.append((CharSequence) ue6.Z(2131754196, rgc.r(X1)));
                        this.C1.c(spannableStringBuilder);
                        try {
                            lvb lvbVar3 = this.C1;
                            lvbVar3.c(yw3.l(lvbVar3.a(), this.C1.a.g(), false));
                        } catch (Exception unused) {
                        }
                        this.C1.setOnClickListener(new View.OnClickListener(this) { // from class: jub
                            public final /* synthetic */ uvb b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b11 = b10;
                                uvb uvbVar = this.b;
                                switch (b11) {
                                    case 0:
                                        uvbVar.P0(false);
                                        break;
                                    case 1:
                                        uvbVar.Z0();
                                        break;
                                    case 2:
                                        uvbVar.e.U(null, null);
                                        break;
                                    case 3:
                                        uvbVar.O0(false);
                                        break;
                                    default:
                                        uvbVar.O0(true);
                                        break;
                                }
                            }
                        });
                        this.E0.addView(this.B1, vxe.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 58.0f));
                        this.E0.addView(this.C1, vxe.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    }
                    if (this.O1) {
                        uo0 uo0Var = new uo0(this, (Activity) getContext());
                        this.S1 = uo0Var;
                        uo0Var.setPadding(gl.M(f), gl.M(f), gl.M(f), gl.M(f));
                        this.v0.addView(this.S1, vxe.e(or7.y3, 76, 49));
                        sub subVar = new sub(getContext(), 3);
                        this.T1 = subVar;
                        subVar.c(this.p1);
                        this.T1.b();
                        sub subVar2 = this.T1;
                        subVar2.h = new lub(this, b8);
                        this.S1.addView(subVar2);
                        mvb mvbVar3 = this.r1;
                        if (mvbVar3 != null) {
                            this.T1.setVisibility(mvbVar3.b() ? 0 : 8);
                            this.T1.setAlpha(this.r1.b() ? 1.0f : 0.0f);
                            this.T1.c(this.r1.b() ? this.p1 : 0.0f);
                        }
                    }
                } else {
                    i4 = 2;
                }
                Rect rect = new Rect();
                Drawable e2 = m00.e(context, R.drawable.sheet_shadow_round);
                this.r = e2;
                e2.getPadding(rect);
                Drawable drawable = this.r;
                int themedColor = getThemedColor(etb.d6);
                this.s = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                nm9.o(new TextPaint(1), gl.M(14.0f));
                obj = this.D1;
                if (b2 != 1 || (obj instanceof p1d)) {
                    if ((obj instanceof p1d) || !"d".equals(((p1d) obj).a)) {
                        i5 = 3;
                        String[] strArr = new String[i5];
                        int[] iArr = new int[i5];
                        this.L0 = new w0d[i5];
                        if (i5 != 0) {
                            this.A0 = new FrameLayout(context);
                            if (b2 == 1 || (this.D1 instanceof p1d)) {
                                strArr[0] = ue6.L0(2131753730);
                                strArr[1] = ue6.L0(2131753727);
                                strArr[i4] = ue6.L0(2131753728);
                            } else {
                                strArr[0] = ue6.L0(2131753735);
                                strArr[1] = ue6.L0(2131753728);
                            }
                            int i11 = 0;
                            i6 = 0;
                            while (i11 < i5) {
                                byte b11 = b7;
                                int i12 = i11;
                                int ceil = (int) Math.ceil(r10.measureText(strArr[i11]));
                                iArr[i12] = ceil;
                                i6 = Math.max(i6, ceil);
                                i11 = i12 + 1;
                                b7 = b11;
                            }
                            b3 = b7;
                            tub tubVar = new tub(this, context, (byte) 0);
                            this.F0 = tubVar;
                            tubVar.setWillNotDraw(false);
                            this.F0.setVisibility(this.d1 != 0 ? 0 : 4);
                            this.F0.setScaleX(this.d1 != 0 ? 1.0f : 0.1f);
                            this.F0.setScaleY(this.d1 != 0 ? 1.0f : 0.1f);
                            this.F0.setAlpha(this.d1 != 0 ? 1.0f : 0.0f);
                            this.F0.setTag(this.d1 != 0 ? Integer.valueOf(b3) : null);
                            this.A0.addView(this.F0, vxe.e(48, 48, 17));
                            this.F0.setOnClickListener(new uub(this, (byte) 0));
                            ImageView imageView = new ImageView(context);
                            this.H0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.H0.setImageResource(R.drawable.bg_rotate_large);
                            this.F0.addView(this.H0, vxe.e(-2, -2, 17));
                        } else {
                            b3 = 1;
                            i6 = 0;
                        }
                        i7 = 0;
                        while (true) {
                            vubVar = this.a;
                            if (i7 >= i5) {
                                break;
                            }
                            this.L0[i7] = new w0d(context, ((b2 == b3 || (this.D1 instanceof p1d)) && i7 == 0) ? false : true, this.z0, vubVar);
                            this.L0[i7].setBackgroundColor(this.b1);
                            w0d w0dVar = this.L0[i7];
                            String str = strArr[i7];
                            int i13 = iArr[i7];
                            w0dVar.f = str;
                            w0dVar.h = i13;
                            w0dVar.n = i6;
                            int i14 = 1;
                            if (b2 != 1) {
                                if (this.D1 instanceof p1d) {
                                    i14 = 1;
                                } else {
                                    w0dVar.a(i7 == 0 ? this.H1 : this.G1, false);
                                    int M = gl.M(56.0f) + i6;
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, -2);
                                    layoutParams.gravity = 17;
                                    if (i5 != 3) {
                                        if (i7 == 0 || i7 == 2) {
                                            layoutParams.leftMargin = gl.M(10.0f) + (M / 2);
                                        } else {
                                            layoutParams.rightMargin = gl.M(10.0f) + (M / 2);
                                        }
                                    } else if (i7 == 1) {
                                        layoutParams.leftMargin = gl.M(10.0f) + (M / 2);
                                    } else {
                                        layoutParams.rightMargin = gl.M(10.0f) + (M / 2);
                                    }
                                    this.A0.addView(this.L0[i7], layoutParams);
                                    final w0d w0dVar2 = this.L0[i7];
                                    final byte b12 = 0;
                                    w0dVar2.setOnClickListener(new View.OnClickListener(this) { // from class: mub
                                        public final /* synthetic */ uvb b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b13 = b12;
                                            w0d w0dVar3 = w0dVar2;
                                            int i15 = i7;
                                            uvb uvbVar = this.b;
                                            switch (b13) {
                                                case 0:
                                                    byte b14 = uvbVar.b;
                                                    FrameLayout[] frameLayoutArr = uvbVar.N0;
                                                    if (uvbVar.A0.getAlpha() == 1.0f && uvbVar.t1 == null) {
                                                        if ((b14 != 1 && !(uvbVar.D1 instanceof p1d)) || i15 != 2) {
                                                            if (i15 != 1 || (b14 != 1 && !(uvbVar.D1 instanceof p1d))) {
                                                                if (!(uvbVar.D1 instanceof p1d)) {
                                                                    if (b14 != 1) {
                                                                        w0dVar3.a(!w0dVar3.s, true);
                                                                        boolean z5 = w0dVar3.s;
                                                                        if (i15 != 0) {
                                                                            uvbVar.G1 = z5;
                                                                            uvbVar.x1.b(z5);
                                                                            uvbVar.N0();
                                                                            break;
                                                                        } else {
                                                                            uvbVar.H1 = z5;
                                                                            if (z5) {
                                                                                uvbVar.z0.getImageReceiver().V0 = true;
                                                                            }
                                                                            uvbVar.n1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    uvbVar.k1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (uvbVar.L0[1].s) {
                                                                    uvbVar.a1 = uvbVar.Y0;
                                                                    uvbVar.z0.setImageDrawable(null);
                                                                    uvbVar.Y0 = null;
                                                                    uvbVar.G1 = false;
                                                                    uvbVar.o1();
                                                                    uvbVar.N0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b14 == 1) {
                                                                            uvbVar.k1(0, true, true);
                                                                        } else {
                                                                            uvbVar.k1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    uvbVar.e1(uvbVar.a1 != null ? -1 : 0);
                                                                    if (b14 == 1) {
                                                                        uvbVar.k1(1, true, true);
                                                                    } else {
                                                                        uvbVar.k1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                uvbVar.L0[1].a(uvbVar.Y0 != null, true);
                                                                uvbVar.s1();
                                                                uvbVar.R0.l1();
                                                                uvbVar.q1();
                                                                break;
                                                            }
                                                        } else {
                                                            w0dVar3.a(!w0dVar3.s, true);
                                                            boolean z6 = w0dVar3.s;
                                                            uvbVar.G1 = z6;
                                                            uvbVar.x1.b(z6);
                                                            uvbVar.N0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (uvbVar.B0.getAlpha() == 1.0f && i15 == 0) {
                                                        w0dVar3.a(!w0dVar3.s, true);
                                                        uvbVar.w.i = w0dVar3.s;
                                                        etb.r1(true, true);
                                                        uvbVar.w0.l1();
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
                                    i4 = 2;
                                    b3 = 1;
                                }
                            }
                            if (i7 == i14) {
                                w0dVar.a((this.Y0 == null && (ctbVar == null || TextUtils.isEmpty(ctbVar.o))) ? false : true, false);
                            } else if (i7 == i4) {
                                w0dVar.a(this.G1, false);
                            }
                            int M2 = gl.M(56.0f) + i6;
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(M2, -2);
                            layoutParams2.gravity = 17;
                            if (i5 != 3) {
                            }
                            this.A0.addView(this.L0[i7], layoutParams2);
                            final w0d w0dVar22 = this.L0[i7];
                            final byte b122 = 0;
                            w0dVar22.setOnClickListener(new View.OnClickListener(this) { // from class: mub
                                public final /* synthetic */ uvb b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b13 = b122;
                                    w0d w0dVar3 = w0dVar22;
                                    int i15 = i7;
                                    uvb uvbVar = this.b;
                                    switch (b13) {
                                        case 0:
                                            byte b14 = uvbVar.b;
                                            FrameLayout[] frameLayoutArr = uvbVar.N0;
                                            if (uvbVar.A0.getAlpha() == 1.0f && uvbVar.t1 == null) {
                                                if ((b14 != 1 && !(uvbVar.D1 instanceof p1d)) || i15 != 2) {
                                                    if (i15 != 1 || (b14 != 1 && !(uvbVar.D1 instanceof p1d))) {
                                                        if (!(uvbVar.D1 instanceof p1d)) {
                                                            if (b14 != 1) {
                                                                w0dVar3.a(!w0dVar3.s, true);
                                                                boolean z5 = w0dVar3.s;
                                                                if (i15 != 0) {
                                                                    uvbVar.G1 = z5;
                                                                    uvbVar.x1.b(z5);
                                                                    uvbVar.N0();
                                                                    break;
                                                                } else {
                                                                    uvbVar.H1 = z5;
                                                                    if (z5) {
                                                                        uvbVar.z0.getImageReceiver().V0 = true;
                                                                    }
                                                                    uvbVar.n1();
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            uvbVar.k1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                            break;
                                                        }
                                                    } else {
                                                        if (uvbVar.L0[1].s) {
                                                            uvbVar.a1 = uvbVar.Y0;
                                                            uvbVar.z0.setImageDrawable(null);
                                                            uvbVar.Y0 = null;
                                                            uvbVar.G1 = false;
                                                            uvbVar.o1();
                                                            uvbVar.N0();
                                                            if (frameLayoutArr[1].getVisibility() == 0) {
                                                                if (b14 == 1) {
                                                                    uvbVar.k1(0, true, true);
                                                                } else {
                                                                    uvbVar.k1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                                }
                                                            }
                                                        } else {
                                                            uvbVar.e1(uvbVar.a1 != null ? -1 : 0);
                                                            if (b14 == 1) {
                                                                uvbVar.k1(1, true, true);
                                                            } else {
                                                                uvbVar.k1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                            }
                                                        }
                                                        uvbVar.L0[1].a(uvbVar.Y0 != null, true);
                                                        uvbVar.s1();
                                                        uvbVar.R0.l1();
                                                        uvbVar.q1();
                                                        break;
                                                    }
                                                } else {
                                                    w0dVar3.a(!w0dVar3.s, true);
                                                    boolean z6 = w0dVar3.s;
                                                    uvbVar.G1 = z6;
                                                    uvbVar.x1.b(z6);
                                                    uvbVar.N0();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (uvbVar.B0.getAlpha() == 1.0f && i15 == 0) {
                                                w0dVar3.a(!w0dVar3.s, true);
                                                uvbVar.w.i = w0dVar3.s;
                                                etb.r1(true, true);
                                                uvbVar.w0.l1();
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
                            this.M0 = new w0d[2];
                            this.B0 = new FrameLayout(context);
                            String[] strArr2 = {ue6.L0(2131753737), ue6.L0(2131753730)};
                            int i15 = 0;
                            int i16 = 0;
                            for (int i17 = 2; i15 < i17; i17 = 2) {
                                int ceil2 = (int) Math.ceil(r10.measureText(strArr2[i15]));
                                iArr2[i15] = ceil2;
                                i16 = Math.max(i16, ceil2);
                                i15++;
                            }
                            if (ctbVar != null) {
                                tub tubVar2 = new tub(this, context, (byte) 1);
                                this.G0 = tubVar2;
                                tubVar2.setWillNotDraw(false);
                                this.G0.setVisibility(ctbVar.f != 0 ? 0 : 4);
                                this.G0.setScaleX(ctbVar.f != 0 ? 1.0f : 0.1f);
                                this.G0.setScaleY(ctbVar.f != 0 ? 1.0f : 0.1f);
                                this.G0.setAlpha(ctbVar.f != 0 ? 1.0f : 0.0f);
                                this.B0.addView(this.G0, vxe.e(48, 48, 17));
                                this.G0.setOnClickListener(new uub(this, (byte) 1));
                                ImageView imageView2 = new ImageView(context);
                                this.I0 = imageView2;
                                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                                this.I0.setImageResource(R.drawable.bg_rotate_large);
                                this.G0.addView(this.I0, vxe.e(-2, -2, 17));
                                final int i18 = 0;
                                while (i18 < 2) {
                                    this.M0[i18] = new w0d(context, i18 == 0, this.z0, vubVar);
                                    w0d w0dVar3 = this.M0[i18];
                                    String str2 = strArr2[i18];
                                    int i19 = iArr2[i18];
                                    w0dVar3.f = str2;
                                    w0dVar3.h = i19;
                                    w0dVar3.n = i16;
                                    if (i18 == 0) {
                                        w0dVar3.a(ctbVar.i, false);
                                    }
                                    int M3 = gl.M(56.0f) + i16;
                                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(M3, -2);
                                    layoutParams3.gravity = 17;
                                    if (i18 == 1) {
                                        layoutParams3.leftMargin = gl.M(10.0f) + (M3 / 2);
                                    } else {
                                        layoutParams3.rightMargin = gl.M(10.0f) + (M3 / 2);
                                    }
                                    this.B0.addView(this.M0[i18], layoutParams3);
                                    final w0d w0dVar4 = this.M0[i18];
                                    final byte b13 = 1;
                                    w0dVar4.setOnClickListener(new View.OnClickListener(this) { // from class: mub
                                        public final /* synthetic */ uvb b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b132 = b13;
                                            w0d w0dVar32 = w0dVar4;
                                            int i152 = i18;
                                            uvb uvbVar = this.b;
                                            switch (b132) {
                                                case 0:
                                                    byte b14 = uvbVar.b;
                                                    FrameLayout[] frameLayoutArr = uvbVar.N0;
                                                    if (uvbVar.A0.getAlpha() == 1.0f && uvbVar.t1 == null) {
                                                        if ((b14 != 1 && !(uvbVar.D1 instanceof p1d)) || i152 != 2) {
                                                            if (i152 != 1 || (b14 != 1 && !(uvbVar.D1 instanceof p1d))) {
                                                                if (!(uvbVar.D1 instanceof p1d)) {
                                                                    if (b14 != 1) {
                                                                        w0dVar32.a(!w0dVar32.s, true);
                                                                        boolean z5 = w0dVar32.s;
                                                                        if (i152 != 0) {
                                                                            uvbVar.G1 = z5;
                                                                            uvbVar.x1.b(z5);
                                                                            uvbVar.N0();
                                                                            break;
                                                                        } else {
                                                                            uvbVar.H1 = z5;
                                                                            if (z5) {
                                                                                uvbVar.z0.getImageReceiver().V0 = true;
                                                                            }
                                                                            uvbVar.n1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    uvbVar.k1(i152, frameLayoutArr[i152].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (uvbVar.L0[1].s) {
                                                                    uvbVar.a1 = uvbVar.Y0;
                                                                    uvbVar.z0.setImageDrawable(null);
                                                                    uvbVar.Y0 = null;
                                                                    uvbVar.G1 = false;
                                                                    uvbVar.o1();
                                                                    uvbVar.N0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b14 == 1) {
                                                                            uvbVar.k1(0, true, true);
                                                                        } else {
                                                                            uvbVar.k1(i152, frameLayoutArr[i152].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    uvbVar.e1(uvbVar.a1 != null ? -1 : 0);
                                                                    if (b14 == 1) {
                                                                        uvbVar.k1(1, true, true);
                                                                    } else {
                                                                        uvbVar.k1(i152, frameLayoutArr[i152].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                uvbVar.L0[1].a(uvbVar.Y0 != null, true);
                                                                uvbVar.s1();
                                                                uvbVar.R0.l1();
                                                                uvbVar.q1();
                                                                break;
                                                            }
                                                        } else {
                                                            w0dVar32.a(!w0dVar32.s, true);
                                                            boolean z6 = w0dVar32.s;
                                                            uvbVar.G1 = z6;
                                                            uvbVar.x1.b(z6);
                                                            uvbVar.N0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (uvbVar.B0.getAlpha() == 1.0f && i152 == 0) {
                                                        w0dVar32.a(!w0dVar32.s, true);
                                                        uvbVar.w.i = w0dVar32.s;
                                                        etb.r1(true, true);
                                                        uvbVar.w0.l1();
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
                        }
                        if (b2 != b4 || (this.D1 instanceof p1d)) {
                            this.H1 = false;
                            i8 = 0;
                            while (i8 < 2) {
                                wub wubVar = new wub(this, context, i8, rect);
                                ViewGroup[] viewGroupArr = this.N0;
                                viewGroupArr[i8] = wubVar;
                                if (i8 == 1 || b2 == 2) {
                                    wubVar.setVisibility(4);
                                }
                                viewGroupArr[i8].setWillNotDraw(false);
                                int i20 = or7.v4;
                                int i21 = or7.m5;
                                if (b2 == 2) {
                                    if (i8 == 0) {
                                        i21 = 321;
                                    }
                                    e = vxe.e(-1, i21, 83);
                                } else {
                                    if (i8 == 0) {
                                        i21 = 273;
                                    }
                                    e = vxe.e(-1, i21, 83);
                                }
                                if (i8 == 0) {
                                    if (b2 == 2) {
                                        i20 = 321;
                                    }
                                    f2 = i20;
                                } else {
                                    f2 = 316.0f;
                                }
                                e.height = gl.M(f2);
                                if (W0()) {
                                    e.height += gl.n;
                                }
                                if (i8 == 0) {
                                    Drawable drawable2 = this.r;
                                    Rect rect2 = gl.Q;
                                    drawable2.getPadding(rect2);
                                    e.height = gl.M(12.0f) + rect2.top + e.height;
                                }
                                viewGroupArr[i8].setPadding(0, i8 == 0 ? gl.M(12.0f) + rect.top : 0, 0, W0() ? gl.n : 0);
                                this.v0.addView(viewGroupArr[i8], e);
                                if (i8 == 1 || b2 == 2) {
                                    xub xubVar = new xub(this, context, (byte) 0);
                                    ViewGroup[] viewGroupArr2 = this.Q0;
                                    viewGroupArr2[i8] = xubVar;
                                    xubVar.setWillNotDraw(false);
                                    viewGroupArr2[i8].setPadding(0, gl.M(3.0f), 0, 0);
                                    viewGroupArr2[i8].setClickable(true);
                                    f3 = 21.0f;
                                    viewGroupArr[i8].addView(viewGroupArr2[i8], vxe.e(-1, 51, 80));
                                    TextView textView3 = new TextView(context);
                                    TextView[] textViewArr = this.O0;
                                    textViewArr[i8] = textView3;
                                    textView3.setTextSize(1, 15.0f);
                                    textViewArr[i8].setTypeface(gl.o());
                                    TextView textView4 = textViewArr[i8];
                                    int i22 = etb.sf;
                                    cub.X(textView4, i22, getResourceProvider());
                                    textViewArr[i8].setText(ue6.L0(2131752562));
                                    textViewArr[i8].setGravity(17);
                                    textViewArr[i8].setPadding(gl.M(21.0f), 0, gl.M(21.0f), 0);
                                    TextView textView5 = textViewArr[i8];
                                    int i23 = etb.i6;
                                    dtbVar = dtbVar2;
                                    cub.R(textView5, etb.e0(getThemedColor(i23), 0), null, cub.M(i23), getResourceProvider());
                                    viewGroupArr2[i8].addView(textViewArr[i8], vxe.e(-2, -1, 51));
                                    final byte b14 = 0;
                                    textViewArr[i8].setOnClickListener(new View.OnClickListener(this) { // from class: pub
                                        public final /* synthetic */ uvb b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b15 = b14;
                                            int i24 = i8;
                                            uvb uvbVar = this.b;
                                            switch (b15) {
                                                case 0:
                                                    if (uvbVar.t1 == null) {
                                                        if (i24 == 0) {
                                                            uvbVar.j1 = uvbVar.k1;
                                                            uvbVar.f1(uvbVar.i1, 3, true);
                                                            uvbVar.f1(uvbVar.h1, 2, true);
                                                            uvbVar.f1(uvbVar.g1, 1, true);
                                                            uvbVar.f1(uvbVar.c1, 0, true);
                                                        } else {
                                                            TLRPC.TL_wallPaper tL_wallPaper2 = uvbVar.Z0;
                                                            uvbVar.Y0 = tL_wallPaper2;
                                                            kvb kvbVar2 = uvbVar.z0;
                                                            if (tL_wallPaper2 == null) {
                                                                kvbVar2.setImageDrawable(null);
                                                            } else {
                                                                iq5 b16 = iq5.b(tL_wallPaper2.document);
                                                                String str3 = uvbVar.I1;
                                                                TLRPC.TL_wallPaper tL_wallPaper3 = uvbVar.Y0;
                                                                kvbVar2.i(1, tL_wallPaper3.document.size, b16, null, tL_wallPaper3, str3, null, "jpg");
                                                            }
                                                            uvbVar.L0[1].a(uvbVar.Y0 != null, false);
                                                            float f4 = uvbVar.o1;
                                                            uvbVar.n1 = f4;
                                                            uvbVar.V0.setProgress(f4);
                                                            uvbVar.z0.getImageReceiver().setAlpha(uvbVar.n1);
                                                            uvbVar.o1();
                                                            uvbVar.s1();
                                                        }
                                                        if (uvbVar.b != 2) {
                                                            if (uvbVar.Y0 == null) {
                                                                if (uvbVar.G1) {
                                                                    uvbVar.G1 = false;
                                                                    uvbVar.L0[0].a(false, true);
                                                                    uvbVar.N0();
                                                                }
                                                                uvbVar.q1();
                                                            }
                                                            uvbVar.k1(0, true, true);
                                                            break;
                                                        } else {
                                                            uvbVar.k1(i24, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (uvbVar.t1 == null) {
                                                        if (uvbVar.b != 2) {
                                                            uvbVar.k1(0, true, true);
                                                            break;
                                                        } else {
                                                            uvbVar.k1(i24, false, true);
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
                                    textViewArr2[i8].setTypeface(gl.o());
                                    cub.X(textViewArr2[i8], i22, getResourceProvider());
                                    textViewArr2[i8].setText(ue6.L0(2131754201));
                                    textViewArr2[i8].setGravity(17);
                                    textViewArr2[i8].setPadding(gl.M(21.0f), 0, gl.M(21.0f), 0);
                                    cub.R(textViewArr2[i8], etb.e0(getThemedColor(i23), 0), null, cub.M(i23), getResourceProvider());
                                    viewGroupArr2[i8].addView(textViewArr2[i8], vxe.e(-2, -1, 53));
                                    TextView textView7 = textViewArr2[i8];
                                    r14 = 1;
                                    final char c = 1 == true ? 1 : 0;
                                    textView7.setOnClickListener(new View.OnClickListener(this) { // from class: pub
                                        public final /* synthetic */ uvb b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b15 = c;
                                            int i24 = i8;
                                            uvb uvbVar = this.b;
                                            switch (b15) {
                                                case 0:
                                                    if (uvbVar.t1 == null) {
                                                        if (i24 == 0) {
                                                            uvbVar.j1 = uvbVar.k1;
                                                            uvbVar.f1(uvbVar.i1, 3, true);
                                                            uvbVar.f1(uvbVar.h1, 2, true);
                                                            uvbVar.f1(uvbVar.g1, 1, true);
                                                            uvbVar.f1(uvbVar.c1, 0, true);
                                                        } else {
                                                            TLRPC.TL_wallPaper tL_wallPaper2 = uvbVar.Z0;
                                                            uvbVar.Y0 = tL_wallPaper2;
                                                            kvb kvbVar2 = uvbVar.z0;
                                                            if (tL_wallPaper2 == null) {
                                                                kvbVar2.setImageDrawable(null);
                                                            } else {
                                                                iq5 b16 = iq5.b(tL_wallPaper2.document);
                                                                String str3 = uvbVar.I1;
                                                                TLRPC.TL_wallPaper tL_wallPaper3 = uvbVar.Y0;
                                                                kvbVar2.i(1, tL_wallPaper3.document.size, b16, null, tL_wallPaper3, str3, null, "jpg");
                                                            }
                                                            uvbVar.L0[1].a(uvbVar.Y0 != null, false);
                                                            float f4 = uvbVar.o1;
                                                            uvbVar.n1 = f4;
                                                            uvbVar.V0.setProgress(f4);
                                                            uvbVar.z0.getImageReceiver().setAlpha(uvbVar.n1);
                                                            uvbVar.o1();
                                                            uvbVar.s1();
                                                        }
                                                        if (uvbVar.b != 2) {
                                                            if (uvbVar.Y0 == null) {
                                                                if (uvbVar.G1) {
                                                                    uvbVar.G1 = false;
                                                                    uvbVar.L0[0].a(false, true);
                                                                    uvbVar.N0();
                                                                }
                                                                uvbVar.q1();
                                                            }
                                                            uvbVar.k1(0, true, true);
                                                            break;
                                                        } else {
                                                            uvbVar.k1(i24, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (uvbVar.t1 == null) {
                                                        if (uvbVar.b != 2) {
                                                            uvbVar.k1(0, true, true);
                                                            break;
                                                        } else {
                                                            uvbVar.k1(i24, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                } else {
                                    dtbVar = dtbVar2;
                                    r14 = 1;
                                    f3 = 21.0f;
                                }
                                if (i8 == r14) {
                                    TextView textView8 = new TextView(context);
                                    this.g2 = textView8;
                                    textView8.setLines(r14);
                                    this.g2.setSingleLine(r14);
                                    this.g2.setText(ue6.L0(2131753734));
                                    cub.X(this.g2, etb.G6, getResourceProvider());
                                    this.g2.setTextSize(r14, 20.0f);
                                    this.g2.setTypeface(gl.o());
                                    this.g2.setPadding(gl.M(f3), gl.M(6.0f), gl.M(f3), gl.M(8.0f));
                                    this.g2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                                    this.g2.setGravity(16);
                                    viewGroupArr[i8].addView(this.g2, vxe.d(-1, 48.0f, 51, 0.0f, 21.0f, 0.0f, 0.0f));
                                    utb utbVar = new utb(context);
                                    this.R0 = utbVar;
                                    a86 a86Var = new a86(0, false);
                                    this.T0 = a86Var;
                                    utbVar.setLayoutManager(a86Var);
                                    utb utbVar2 = this.R0;
                                    svb svbVar = new svb(this, context);
                                    this.S0 = svbVar;
                                    utbVar2.setAdapter(svbVar);
                                    this.R0.i(new or1((byte) 15));
                                    viewGroupArr[i8].addView(this.R0, vxe.d(-1, 100.0f, 51, 0.0f, 76.0f, 0.0f, 0.0f));
                                    this.R0.setOnItemClickListener(new l89(this, (byte) 22));
                                    li5 li5Var = new li5(context);
                                    this.U0 = li5Var;
                                    li5Var.setText(ue6.L0(2131753729));
                                    viewGroupArr[i8].addView(this.U0, vxe.d(-1, -2.0f, 51, 0.0f, 175.0f, 0.0f, 0.0f));
                                    nz0 nz0Var = new nz0(context, (vub) getResourceProvider());
                                    this.V0 = nz0Var;
                                    nz0Var.setProgress(this.n1);
                                    this.V0.setReportChanges(true);
                                    this.V0.setDelegate(new jc9(this, (byte) 18));
                                    viewGroupArr[i8].addView(this.V0, vxe.d(-1, 38.0f, 51, 5.0f, 211.0f, 5.0f, 0.0f));
                                } else {
                                    p pVar = new p(context, this.i0, new yub(this));
                                    this.X = pVar;
                                    pVar.setResourcesProvider(getResourceProvider());
                                    if (b2 == 1) {
                                        viewGroupArr[i8].addView(this.X, vxe.e(-1, -1, 1));
                                        boolean o = dtbVar.o();
                                        p pVar2 = this.X;
                                        if (o) {
                                            pVar2.setMinBrightness(0.2f);
                                        } else {
                                            pVar2.setMinBrightness(0.05f);
                                            this.X.setMaxBrightness(0.8f);
                                        }
                                        if (ctbVar != null) {
                                            int i24 = ctbVar.d != 0 ? 2 : 1;
                                            p pVar3 = this.X;
                                            V0(1);
                                            pVar3.f(1, 2, i24, false);
                                            this.X.e(ctbVar.c, 0);
                                            int i25 = ctbVar.d;
                                            if (i25 != 0) {
                                                this.X.e(i25, 1);
                                            }
                                        }
                                    } else {
                                        viewGroupArr[i8].addView(this.X, vxe.d(-1, -1.0f, 1, 0.0f, 0.0f, 0.0f, 48.0f));
                                    }
                                }
                                i8++;
                                dtbVar2 = dtbVar;
                            }
                        }
                        o1();
                        if (!this.z0.getImageReceiver().B()) {
                            this.v0.setBackgroundColor(-16777216);
                        }
                        b5 = 1;
                        if (b2 != 1 && !(this.D1 instanceof p1d)) {
                            this.z0.getImageReceiver().B0 = true;
                        }
                    }
                    i5 = 0;
                    String[] strArr3 = new String[i5];
                    int[] iArr3 = new int[i5];
                    this.L0 = new w0d[i5];
                    if (i5 != 0) {
                    }
                    i7 = 0;
                    while (true) {
                        vubVar = this.a;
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
                    this.H1 = false;
                    i8 = 0;
                    while (i8 < 2) {
                    }
                    o1();
                    if (!this.z0.getImageReceiver().B()) {
                    }
                    b5 = 1;
                    if (b2 != 1) {
                        this.z0.getImageReceiver().B0 = true;
                    }
                } else {
                    if (!(obj instanceof q1d) || !"t".equals(((q1d) obj).a)) {
                        i5 = i4;
                        String[] strArr32 = new String[i5];
                        int[] iArr32 = new int[i5];
                        this.L0 = new w0d[i5];
                        if (i5 != 0) {
                        }
                        i7 = 0;
                        while (true) {
                            vubVar = this.a;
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
                        this.H1 = false;
                        i8 = 0;
                        while (i8 < 2) {
                        }
                        o1();
                        if (!this.z0.getImageReceiver().B()) {
                        }
                        b5 = 1;
                        if (b2 != 1) {
                        }
                    }
                    i5 = 0;
                    String[] strArr322 = new String[i5];
                    int[] iArr322 = new int[i5];
                    this.L0 = new w0d[i5];
                    if (i5 != 0) {
                    }
                    i7 = 0;
                    while (true) {
                        vubVar = this.a;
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
                    this.H1 = false;
                    i8 = 0;
                    while (i8 < 2) {
                    }
                    o1();
                    if (!this.z0.getImageReceiver().B()) {
                    }
                    b5 = 1;
                    if (b2 != 1) {
                    }
                }
            } else {
                b5 = 1;
            }
            this.w0.setAdapter(this.x0);
            xub xubVar2 = new xub(this, context, b5);
            this.m0 = xubVar2;
            xubVar2.setWillNotDraw(false);
            xub xubVar3 = this.m0;
            this.fragmentView = xubVar3;
            ViewTreeObserver viewTreeObserver = xubVar3.getViewTreeObserver();
            i75 i75Var = new i75(this, (byte) 3);
            this.S = i75Var;
            viewTreeObserver.addOnGlobalLayoutListener(i75Var);
            lnc lncVar = new lnc(context);
            this.l0 = lncVar;
            lncVar.b(new kv(this, (byte) 5));
            this.l0.setAdapter(new ge5(this, (byte) 4));
            gl.x3(this.l0, getThemedColor(etb.s8));
            this.m0.addView(this.l0, vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b2 != 0 ? 48.0f : 0.0f));
            UndoView undoView = new UndoView(this, context);
            this.n0 = undoView;
            undoView.setAdditionalTranslationY(gl.M(51.0f));
            this.m0.addView(this.n0, vxe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            if (b2 != 0) {
                View view = new View(context);
                cub.h(etb.V5, getResourceProvider(), view);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, 1, 83);
                layoutParams4.bottomMargin = gl.M(48.0f);
                this.m0.addView(view, layoutParams4);
                FrameLayout frameLayout = new FrameLayout(context);
                this.d0 = frameLayout;
                boolean z5 = this.d;
                if (z5) {
                    int i26 = etb.d6;
                    frameLayout.setBackgroundColor(z5 ? etb.D0(i26) : getThemedColor(i26));
                } else {
                    cub.h(etb.d6, getResourceProvider(), frameLayout);
                }
                this.m0.addView(this.d0, vxe.e(-1, 48, 83));
                m81 m81Var = new m81(this, context);
                this.c0 = m81Var;
                this.d0.addView(m81Var, vxe.e(22, 8, 17));
                TextView textView9 = new TextView(context);
                this.f0 = textView9;
                textView9.setTextSize(1, 14.0f);
                TextView textView10 = this.f0;
                if (z5) {
                    i9 = etb.sf;
                    textView10.setTextColor(z5 ? etb.D0(i9) : getThemedColor(i9));
                } else {
                    i9 = etb.sf;
                    cub.X(textView10, i9, getResourceProvider());
                }
                this.f0.setGravity(17);
                this.f0.setBackgroundDrawable(etb.e0(251658240, 0));
                this.f0.setPadding(gl.M(29.0f), 0, gl.M(29.0f), 0);
                this.f0.setText(ue6.L0(2131752562));
                this.f0.setTypeface(gl.o());
                this.d0.addView(this.f0, vxe.e(-2, -1, 51));
                final byte b15 = 0;
                this.f0.setOnClickListener(new View.OnClickListener(this) { // from class: jub
                    public final /* synthetic */ uvb b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b112 = b15;
                        uvb uvbVar = this.b;
                        switch (b112) {
                            case 0:
                                uvbVar.P0(false);
                                break;
                            case 1:
                                uvbVar.Z0();
                                break;
                            case 2:
                                uvbVar.e.U(null, null);
                                break;
                            case 3:
                                uvbVar.O0(false);
                                break;
                            default:
                                uvbVar.O0(true);
                                break;
                        }
                    }
                });
                TextView textView11 = new TextView(context);
                this.e0 = textView11;
                textView11.setTextSize(1, 14.0f);
                TextView textView12 = this.e0;
                if (z5) {
                    textView12.setTextColor(z5 ? etb.D0(i9) : getThemedColor(i9));
                } else {
                    cub.X(textView12, i9, getResourceProvider());
                }
                this.e0.setGravity(17);
                this.e0.setBackgroundDrawable(etb.e0(251658240, 0));
                this.e0.setPadding(gl.M(29.0f), 0, gl.M(29.0f), 0);
                this.e0.setText(ue6.L0(2131754201));
                this.e0.setTypeface(gl.o());
                this.d0.addView(this.e0, vxe.e(-2, -1, 53));
                b6 = 1;
                this.e0.setOnClickListener(new View.OnClickListener(this) { // from class: jub
                    public final /* synthetic */ uvb b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b112 = b6;
                        uvb uvbVar = this.b;
                        switch (b112) {
                            case 0:
                                uvbVar.P0(false);
                                break;
                            case 1:
                                uvbVar.Z0();
                                break;
                            case 2:
                                uvbVar.e.U(null, null);
                                break;
                            case 3:
                                uvbVar.O0(false);
                                break;
                            default:
                                uvbVar.O0(true);
                                break;
                        }
                    }
                });
            } else {
                b6 = 1;
            }
            if (b2 == b6 && !etb.a1() && ctbVar != null && ctbVar.j != 4294967296L) {
                c1();
            }
            this.k0 = U0();
            g1(true);
            r1(false);
            this.c = new Scroller(getContext());
            wn5Var2 = this.parentLayout;
            if (wn5Var2 != null && wn5Var2.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().H(getThemedColor(etb.h5));
                if (b2 == 2 && this.L1 != 0) {
                    this.parentLayout.getBottomSheet().t0(-16777216);
                }
            }
            return this.fragmentView;
        }
        z = false;
        this.O1 = z;
        if (z) {
        }
        wn5Var = this.parentLayout;
        if (wn5Var != null) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.o0 = new FrameLayout(context);
        b = 3;
        if (this.O1) {
            gl.e3(new iub(this, b), 2000L);
        }
        this.actionBar.x().a(0, R.drawable.outline_header_search).M().K(new gvb()).setSearchFieldHint(ue6.L0(2131745554));
        this.actionBar.setBackButtonDrawable(new l57());
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle(ue6.L0(2131743815));
        idb idbVar2 = new idb(b, context, this);
        this.o0 = idbVar2;
        cub.h(etb.d6, getResourceProvider(), idbVar2);
        this.o0.addView(this.actionBar, vxe.c(-2.0f, -1));
        ub9 ub9Var3 = new ub9(context);
        this.p0 = ub9Var3;
        ub9Var3.setVerticalScrollBarEnabled(true);
        this.p0.setItemAnimator(null);
        this.p0.setLayoutAnimation(null);
        this.p0.setLayoutManager(new a86(1, false));
        final byte b92 = 2;
        this.p0.setVerticalScrollbarPosition(!ue6.a0 ? 1 : 2);
        ub9 ub9Var22 = this.p0;
        b2 = this.b;
        ub9Var22.setPadding(0, 0, 0, gl.M(b2 == 0 ? 12.0f : 0.0f));
        this.p0.setOnItemClickListener(new m5(b8));
        this.o0.addView(this.p0, vxe.e(-1, -1, 51));
        xr4 xr4Var2 = new xr4(context, this.resourceProvider);
        this.r0 = xr4Var2;
        xr4Var2.setImageResource(R.drawable.floating_pencil);
        this.o0.addView(this.r0, xr4.b());
        c30 c30Var2 = new c30(context);
        this.q0 = c30Var2;
        this.p0.setAdapter(c30Var2);
        this.v0 = new k7(b, context, this);
        this.x0 = new qvb(this, context);
        this.u0 = createActionBar(context);
        if (gl.P1()) {
        }
        this.u0.setBackButtonDrawable(new qd0(false));
        this.u0.setActionBarMenuOnItemClick(new jvb(this));
        i = 0;
        while (true) {
            kvbVarArr = this.y0;
            if (i < 2) {
            }
            kvbVarArr[i] = new kvb(this, (Activity) getContext());
            this.v0.addView(kvbVarArr[i], vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
            i++;
        }
        kvb kvbVar2 = kvbVarArr[0];
        this.z0 = kvbVar2;
        kvbVar2.setVisibility(0);
        kvbVarArr[1].setVisibility(8);
        if (b2 == 2) {
        }
        z2 = this.x0.e;
        dtb dtbVar22 = this.g0;
        final byte b102 = 4;
        if (!z2) {
        }
        this.w0 = new qub(this, context);
        rub rubVar2 = new rub(this);
        rubVar2.C = false;
        this.w0.setItemAnimator(rubVar2);
        this.w0.setVerticalScrollBarEnabled(true);
        this.w0.setOverScrollMode(2);
        qub qubVar3 = this.w0;
        if (b2 != 2) {
        }
        this.w0.setClipToPadding(false);
        this.w0.setLayoutManager(new a86(1, true));
        this.w0.setVerticalScrollbarPosition(!ue6.a0 ? 1 : 2);
        k7 k7Var2 = this.v0;
        qub qubVar22 = this.w0;
        if (b2 != 1) {
        }
        this.w0.setOnScrollListener(new x5b(this, b));
        this.v0.addView(this.u0, vxe.c(-2.0f, i3));
        g1d g1dVar2 = new g1d(context);
        this.x1 = g1dVar2;
        g1dVar2.n = new kub(this, b92);
        ctb ctbVar2 = this.w;
        if (b2 != 1) {
        }
        if (b2 != 2) {
        }
        Rect rect3 = new Rect();
        Drawable e22 = m00.e(context, R.drawable.sheet_shadow_round);
        this.r = e22;
        e22.getPadding(rect3);
        Drawable drawable3 = this.r;
        int themedColor2 = getThemedColor(etb.d6);
        this.s = themedColor2;
        drawable3.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
        nm9.o(new TextPaint(1), gl.M(14.0f));
        obj = this.D1;
        if (b2 != 1) {
        }
        if (obj instanceof p1d) {
        }
        i5 = 3;
        String[] strArr3222 = new String[i5];
        int[] iArr3222 = new int[i5];
        this.L0 = new w0d[i5];
        if (i5 != 0) {
        }
        i7 = 0;
        while (true) {
            vubVar = this.a;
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
        this.H1 = false;
        i8 = 0;
        while (i8 < 2) {
        }
        o1();
        if (!this.z0.getImageReceiver().B()) {
        }
        b5 = 1;
        if (b2 != 1) {
        }
        this.w0.setAdapter(this.x0);
        xub xubVar22 = new xub(this, context, b5);
        this.m0 = xubVar22;
        xubVar22.setWillNotDraw(false);
        xub xubVar32 = this.m0;
        this.fragmentView = xubVar32;
        ViewTreeObserver viewTreeObserver2 = xubVar32.getViewTreeObserver();
        i75 i75Var2 = new i75(this, (byte) 3);
        this.S = i75Var2;
        viewTreeObserver2.addOnGlobalLayoutListener(i75Var2);
        lnc lncVar2 = new lnc(context);
        this.l0 = lncVar2;
        lncVar2.b(new kv(this, (byte) 5));
        this.l0.setAdapter(new ge5(this, (byte) 4));
        gl.x3(this.l0, getThemedColor(etb.s8));
        this.m0.addView(this.l0, vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b2 != 0 ? 48.0f : 0.0f));
        UndoView undoView2 = new UndoView(this, context);
        this.n0 = undoView2;
        undoView2.setAdditionalTranslationY(gl.M(51.0f));
        this.m0.addView(this.n0, vxe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        if (b2 != 0) {
        }
        if (b2 == b6) {
            c1();
        }
        this.k0 = U0();
        g1(true);
        r1(false);
        this.c = new Scroller(getContext());
        wn5Var2 = this.parentLayout;
        if (wn5Var2 != null) {
            this.parentLayout.getBottomSheet().H(getThemedColor(etb.h5));
            if (b2 == 2) {
                this.parentLayout.getBottomSheet().t0(-16777216);
            }
        }
        return this.fragmentView;
    }

    public final void d1(int i, boolean z) {
        ctb ctbVar;
        int i2;
        if (getParentActivity() == null || this.n == i || this.t1 != null || (ctbVar = this.w) == null) {
            return;
        }
        if (z && i == 2 && (etb.a1() || ctbVar.j == 4294967296L)) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ue6.M0(2131752523, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            if (!etb.a1() || (etb.a1() && etb.I.j0.d != 0)) {
                hdVar.U = ue6.M0(2131752522, null);
                alertDialog$Builder.j(ue6.M0(2131745835, null), new kub(this, (byte) 5));
                alertDialog$Builder.g(ue6.M0(2131751728, null), new kub(this, (byte) 6));
            } else {
                hdVar.U = ue6.M0(2131752502, null);
                alertDialog$Builder.j(ue6.M0(2131752525, null), new kub(this, (byte) 7));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            }
            showDialog(hdVar);
            return;
        }
        int i3 = this.n;
        this.n = i;
        if (i == 1) {
            i2 = i3;
            this.h.setText(ue6.M0(2131751972, null));
            int i4 = ctbVar.d != 0 ? 2 : 1;
            p pVar = this.X;
            V0(1);
            pVar.f(1, 2, i4, false);
            this.X.e(ctbVar.c, 0);
            int i5 = ctbVar.d;
            if (i5 != 0) {
                this.X.e(i5, 1);
            }
            if (i2 == 2 || (i2 == 3 && ctbVar.g != 0)) {
                this.x0.s(0);
            }
        } else if (i != 2) {
            if (i == 3) {
                this.h.setText(ue6.M0(2131751971, null));
                int i6 = ctbVar.f != 0 ? ctbVar.h != 0 ? 4 : ctbVar.g != 0 ? 3 : 2 : 1;
                p pVar2 = this.X;
                V0(3);
                pVar2.f(2, 4, i6, true);
                this.X.e(ctbVar.h, 3);
                this.X.e(ctbVar.g, 2);
                this.X.e(ctbVar.f, 1);
                p pVar3 = this.X;
                int i7 = ctbVar.e;
                if (i7 == 0) {
                    i7 = ctbVar.c;
                }
                pVar3.e(i7, 0);
                this.M0[1].b(0, ctbVar.e);
                this.M0[1].b(1, ctbVar.f);
                this.M0[1].b(2, ctbVar.g);
                this.M0[1].b(3, ctbVar.h);
                if (ctbVar.g != 0) {
                    qvb qvbVar = this.x0;
                    if (i3 == 1) {
                        qvbVar.i(0);
                    } else {
                        qvbVar.g(0);
                    }
                } else if (i3 == 2) {
                    this.x0.s(0);
                }
                this.w0.A0(0, gl.M(60.0f), null);
                j1();
            }
            i2 = i3;
        } else {
            this.h.setText(ue6.M0(2131751973, null));
            int themedColor = getThemedColor(etb.Ee);
            int i8 = etb.Fe;
            int themedColor2 = etb.d1(i8) ? getThemedColor(i8) : 0;
            int i9 = etb.Ge;
            int themedColor3 = etb.d1(i9) ? getThemedColor(i9) : 0;
            int i10 = etb.He;
            int themedColor4 = etb.d1(i10) ? getThemedColor(i10) : 0;
            long j = ctbVar.k;
            int i11 = (int) j;
            if (i11 == 0 && j != 0) {
                themedColor2 = 0;
            }
            long j2 = ctbVar.l;
            int i12 = (int) j2;
            if (i12 == 0 && j2 != 0) {
                themedColor3 = 0;
            }
            long j3 = ctbVar.m;
            int i13 = (int) j3;
            if (i13 == 0 && j3 != 0) {
                themedColor4 = 0;
            }
            int i14 = (int) ctbVar.j;
            int i15 = (i11 == 0 && themedColor2 == 0) ? 1 : (i13 == 0 && themedColor4 == 0) ? (i12 == 0 && themedColor3 == 0) ? 2 : 3 : 4;
            p pVar4 = this.X;
            V0(2);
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
            if (i2 == 1 || ctbVar.g == 0) {
                this.x0.i(0);
            } else {
                this.x0.g(0);
            }
            this.w0.A0(0, gl.M(60.0f), null);
        }
        if (i != 1 && i != 3) {
            this.X.setMinBrightness(0.0f);
            this.X.setMaxBrightness(1.0f);
            return;
        }
        if (i2 == 2 && this.N0[1].getVisibility() == 0) {
            k1(0, true, true);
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

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        byte b = 1;
        if (i == or7.q3) {
            if (this.L1 == ((Long) objArr[2]).longValue()) {
                this.X1 = (TL_stories.TL_premium_boostsStatus) objArr[0];
                m1(true);
                return;
            }
            return;
        }
        if (i == or7.l4) {
            ub9 ub9Var = this.p0;
            if (ub9Var != null) {
                int childCount = ub9Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.p0.getChildAt(i3);
                    if (childAt instanceof tg3) {
                        ((tg3) childAt).j0(0, true);
                    }
                }
                return;
            }
            return;
        }
        if (i == or7.m4) {
            qub qubVar = this.w0;
            if (qubVar != null) {
                qubVar.l1();
                return;
            }
            return;
        }
        if (i == or7.C4) {
            if (this.v0 != null) {
                g1(true);
                return;
            }
            return;
        }
        if (i == or7.i4) {
            Object obj = this.D1;
            if (obj instanceof q1d) {
                q1d q1dVar = (q1d) obj;
                if (q1dVar.a == null) {
                    q1dVar.a = (String) objArr[0];
                    return;
                }
                return;
            }
            return;
        }
        long j = 0;
        if (i != or7.h4) {
            if (i != or7.x5 || this.L1 == 0) {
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
                ctb ctbVar = this.w;
                if (ctbVar != null && (str = ctbVar.o) != null && str.equals(wallPaper.slug)) {
                    this.Y0 = (TLRPC.TL_wallPaper) wallPaper;
                    g1(false);
                    o1();
                } else if (ctbVar == null) {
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
        svb svbVar = this.S0;
        if (svbVar != null) {
            svbVar.f();
        }
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) arrayList.get(i5);
            if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                j = nv6.r(j, wallPaper2.id);
            }
        }
        TL_account.getWallPapers getwallpapers = new TL_account.getWallPapers();
        getwallpapers.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(getwallpapers, new oub(this, b)), this.classGuid);
    }

    public final void e1(int i) {
        TLRPC.TL_wallPaper tL_wallPaper = (i < 0 || i >= this.W0.size()) ? this.a1 : (TLRPC.TL_wallPaper) this.W0.get(i);
        if (tL_wallPaper == null) {
            return;
        }
        ValueAnimator valueAnimator = this.e2;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.e2.cancel();
        }
        kvb[] kvbVarArr = this.y0;
        kvb kvbVar = kvbVarArr[0];
        kvb kvbVar2 = kvbVarArr[1];
        kvbVarArr[0] = kvbVar2;
        kvbVarArr[1] = kvbVar;
        this.v0.removeView(kvbVar2);
        this.v0.addView(kvbVarArr[0], this.v0.indexOfChild(kvbVarArr[1]) + 1);
        kvb kvbVar3 = kvbVarArr[0];
        this.z0 = kvbVar3;
        kvbVar3.setBackground(kvbVarArr[1].getBackground());
        this.z0.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
        r1(false);
        p1();
        kvbVarArr[1].setVisibility(0);
        kvbVarArr[1].setAlpha(1.0f);
        this.z0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.e2 = ofFloat;
        ofFloat.addUpdateListener(new me0(this, (byte) 15));
        this.e2.addListener(new zub(this, (byte) 0));
        this.e2.setInterpolator(q53.f);
        this.e2.setDuration(300L);
        this.e2.start();
        this.z0.getImageReceiver().t1 = (short) 300;
        this.z0.getImageReceiver().Z(iq5.b(tL_wallPaper.document), this.I1, null, null, null, tL_wallPaper.document.size, "jpg", tL_wallPaper, 1);
        this.z0.f();
        this.Y0 = tL_wallPaper;
        this.G1 = this.L0[2].s;
        o1();
    }

    public final void f1(int i, int i2, boolean z) {
        tk7 tk7Var;
        if (i2 == 0) {
            this.b1 = i;
        } else if (i2 == 1) {
            this.d1 = i;
        } else if (i2 == 2) {
            this.e1 = i;
        } else if (i2 == 3) {
            this.f1 = i;
        }
        r1(z);
        if (this.L0 != null) {
            int i3 = 0;
            while (true) {
                w0d[] w0dVarArr = this.L0;
                if (i3 >= w0dVarArr.length) {
                    break;
                }
                w0d w0dVar = w0dVarArr[i3];
                if (w0dVar != null) {
                    w0dVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.e1 != 0) {
            if (this.V0 != null && etb.I.o()) {
                this.V0.setTwoSided(true);
            }
            Drawable background = this.z0.getBackground();
            if (background instanceof tk7) {
                tk7Var = (tk7) background;
            } else {
                tk7Var = new tk7();
                tk7Var.p(this.z0);
                if (this.F1) {
                    tk7Var.m(false);
                }
            }
            tk7 tk7Var2 = tk7Var;
            tk7Var2.n(true, this.b1, this.d1, this.e1, this.f1);
            this.z0.setBackground(tk7Var2);
            this.l1 = tk7Var2.f();
            this.m1 = 754974720;
        } else if (this.d1 != 0) {
            this.z0.setBackground(new GradientDrawable(ie0.c(this.j1), new int[]{this.b1, this.d1}));
            int V0 = gl.V0(gl.x0(this.b1, this.d1), false);
            this.m1 = V0;
            this.l1 = V0;
        } else {
            this.z0.setBackgroundColor(this.b1);
            int V02 = gl.V0(this.b1, false);
            this.m1 = V02;
            this.l1 = V02;
        }
        int i4 = etb.cd;
        boolean d1 = etb.d1(i4);
        vub vubVar = this.a;
        if (!d1 || (this.z0.getBackground() instanceof tk7)) {
            vubVar.a(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        } else if (etb.s0() instanceof tk7) {
            getThemedColor(i4);
            vubVar.a(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        }
        ImageView imageView = this.H0;
        if (imageView != null) {
            cub.s(imageView, etb.Zc, vubVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.I0;
        if (imageView2 != null) {
            cub.s(imageView2, etb.Zc, vubVar, PorterDuff.Mode.MULTIPLY);
        }
        kvb kvbVar = this.z0;
        if (kvbVar != null) {
            kvbVar.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
            this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
            this.z0.invalidate();
            if (etb.I.o() && (this.z0.getBackground() instanceof tk7)) {
                nz0 nz0Var = this.V0;
                if (nz0Var != null) {
                    nz0Var.setTwoSided(true);
                }
                if (this.n1 < 0.0f) {
                    this.z0.getImageReceiver().W(((tk7) this.z0.getBackground()).k);
                }
            } else {
                this.z0.getImageReceiver().W(null);
                nz0 nz0Var2 = this.V0;
                if (nz0Var2 != null) {
                    nz0Var2.setTwoSided(false);
                }
            }
            nz0 nz0Var3 = this.V0;
            if (nz0Var3 != null) {
                nz0Var3.setProgress(this.n1);
            }
        }
        qub qubVar = this.w0;
        if (qubVar != null) {
            qubVar.l1();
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
    public final void g1(boolean z) {
        int i;
        int i2;
        int i3;
        Drawable s0;
        kvb kvbVar;
        ImageView imageView;
        ImageView imageView2;
        ColorDrawable colorDrawable;
        tk7 tk7Var;
        ctb ctbVar = this.w;
        byte b = 0;
        byte b2 = this.b;
        if (b2 == 0 && ctbVar == null) {
            this.z0.setBackground(etb.r0());
        } else {
            if (b2 == 2) {
                Object obj = this.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
                    TLRPC.PhotoSize x = z ? ud4.x(tL_wallPaper.document.thumbs, 100, false, null, false) : null;
                    BitmapDrawable bitmapDrawable = x instanceof TLRPC.TL_photoStrippedSize ? new BitmapDrawable(hq5.B("b", x.bytes)) : null;
                    kvb kvbVar2 = this.z0;
                    kvbVar2.a.Z(iq5.b(tL_wallPaper.document), this.I1, iq5.c(x, tL_wallPaper.document), "100_100_b", bitmapDrawable, tL_wallPaper.document.size, "jpg", tL_wallPaper, 1);
                    kvbVar2.f();
                } else if (obj instanceof p1d) {
                    p1d p1dVar = (p1d) obj;
                    int i4 = p1dVar.f;
                    int i5 = p1dVar.e;
                    int i6 = p1dVar.d;
                    int i7 = p1dVar.c;
                    int i8 = p1dVar.b;
                    this.j1 = i4;
                    f1(i8, 0, false);
                    if (i7 != 0) {
                        f1(i7, 1, false);
                    }
                    f1(i6, 2, false);
                    f1(i5, 3, false);
                    TLRPC.TL_wallPaper tL_wallPaper2 = this.Y0;
                    if (tL_wallPaper2 != null) {
                        kvb kvbVar3 = this.z0;
                        iq5 b3 = iq5.b(tL_wallPaper2.document);
                        String str = this.I1;
                        TLRPC.TL_wallPaper tL_wallPaper3 = this.Y0;
                        kvbVar3.i(1, tL_wallPaper3.document.size, b3, null, tL_wallPaper3, str, null, "jpg");
                    } else if ("d".equals(p1dVar.a)) {
                        Point point = gl.q;
                        this.z0.setImageBitmap(klb.d(R.raw.default_pattern, Math.min(point.x, point.y), Math.max(point.x, point.y), Build.VERSION.SDK_INT >= 29 ? 1459617792 : tk7.g(i8, i7, i6, i5)));
                    }
                } else if (obj instanceof q1d) {
                    Bitmap bitmap = this.E1;
                    if (bitmap != null) {
                        this.z0.setImageBitmap(bitmap);
                    } else {
                        q1d q1dVar = (q1d) obj;
                        File file = q1dVar.e;
                        if (file != null) {
                            this.z0.p(file.getAbsolutePath(), this.I1, null);
                        } else {
                            File file2 = q1dVar.d;
                            if (file2 != null) {
                                this.z0.p(file2.getAbsolutePath(), this.I1, null);
                            } else if ("t".equals(q1dVar.a)) {
                                this.z0.setImageDrawable(etb.X0(false));
                            } else {
                                int i9 = q1dVar.b;
                                if (i9 != 0) {
                                    this.z0.setImageResource(i9);
                                }
                            }
                        }
                    }
                } else if (obj instanceof vr6) {
                    vr6 vr6Var = (vr6) obj;
                    TLRPC.Photo photo = vr6Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize x2 = ud4.x(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize x3 = ud4.x(vr6Var.K.sizes, this.J1, true, null, false);
                        TLRPC.PhotoSize photoSize = x3 != x2 ? x3 : null;
                        this.z0.i(1, photoSize != null ? photoSize.size : 0, iq5.i(photoSize, vr6Var.K), iq5.i(x2, vr6Var.K), vr6Var, this.I1, "100_100_b", "jpg");
                    } else {
                        kvb kvbVar4 = this.z0;
                        String str2 = vr6Var.C;
                        String str3 = this.I1;
                        String str4 = vr6Var.D;
                        kvbVar4.getClass();
                        kvbVar4.m(iq5.g(str2), str3, iq5.g(str4), "100_100_b", null, null, 0, null);
                    }
                }
            } else if (ctbVar == null) {
                this.z0.setBackground(etb.r0());
            } else {
                ee0 ee0Var = this.w1;
                if (ee0Var != null) {
                    ee0Var.dispose();
                    this.w1 = null;
                }
                int C0 = etb.C0(etb.Ee);
                int i10 = (int) ctbVar.j;
                int i11 = i10 != 0 ? i10 : C0;
                int C02 = etb.C0(etb.Fe);
                long j = ctbVar.k;
                int i12 = (int) j;
                if (i12 != 0) {
                    C02 = i12;
                } else if (j != 0) {
                    C02 = 0;
                }
                int C03 = etb.C0(etb.Ge);
                long j2 = ctbVar.l;
                int i13 = (int) j2;
                if (i13 != 0) {
                    C03 = i13;
                } else if (j2 != 0) {
                    C03 = 0;
                }
                int C04 = etb.C0(etb.He);
                long j3 = ctbVar.m;
                int i14 = (int) j3;
                if (i14 != 0) {
                    C04 = i14;
                } else if (j3 != 0) {
                    i = 0;
                    if (!TextUtils.isEmpty(ctbVar.o) || etb.a1()) {
                        i2 = C02;
                        i3 = C03;
                        s0 = etb.s0();
                        if (s0 != null) {
                            if (s0 instanceof tk7) {
                                ((tk7) s0).p(this.z0);
                            }
                            this.z0.setBackground(s0);
                        }
                    } else {
                        if (C03 != 0) {
                            Drawable background = this.z0.getBackground();
                            if (background instanceof tk7) {
                                tk7Var = (tk7) background;
                            } else {
                                tk7Var = new tk7();
                                tk7Var.p(this.z0);
                                if (this.F1) {
                                    tk7Var.m(false);
                                }
                            }
                            tk7 tk7Var2 = tk7Var;
                            i2 = C02;
                            i3 = C03;
                            tk7Var2.n(true, i11, i2, i3, i);
                            colorDrawable = tk7Var2;
                        } else {
                            i2 = C02;
                            i3 = C03;
                            if (i2 != 0) {
                                ie0 ie0Var = new ie0(ie0.c(ctbVar.n), new int[]{i11, i2});
                                this.w1 = ie0Var.f(xl6.J0(3), new dvb(this, b), 100L);
                                colorDrawable = ie0Var;
                            } else {
                                colorDrawable = new ColorDrawable(i11);
                            }
                        }
                        this.z0.setBackground(colorDrawable);
                        TLRPC.TL_wallPaper tL_wallPaper4 = this.Y0;
                        if (tL_wallPaper4 != null) {
                            kvb kvbVar5 = this.z0;
                            iq5 b4 = iq5.b(tL_wallPaper4.document);
                            String str5 = this.I1;
                            TLRPC.TL_wallPaper tL_wallPaper5 = this.Y0;
                            kvbVar5.i(1, tL_wallPaper5.document.size, b4, null, tL_wallPaper5, str5, null, "jpg");
                        }
                    }
                    if (i2 != 0) {
                        int V0 = gl.V0(i11, false);
                        this.m1 = V0;
                        this.l1 = V0;
                    } else if (i3 != 0) {
                        this.l1 = tk7.g(i11, i2, i3, i);
                        this.m1 = 754974720;
                    } else {
                        int V02 = gl.V0(gl.x0(i11, i2), false);
                        this.m1 = V02;
                        this.l1 = V02;
                    }
                    kvbVar = this.z0;
                    if (kvbVar != null) {
                        kvbVar.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
                        this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
                        this.z0.invalidate();
                        if (etb.I.o() && (this.z0.getBackground() instanceof tk7)) {
                            nz0 nz0Var = this.V0;
                            if (nz0Var != null) {
                                nz0Var.setTwoSided(true);
                            }
                            if (this.n1 < 0.0f) {
                                this.z0.getImageReceiver().W(((tk7) this.z0.getBackground()).k);
                            }
                        } else {
                            this.z0.getImageReceiver().W(null);
                            nz0 nz0Var2 = this.V0;
                            if (nz0Var2 != null) {
                                nz0Var2.setTwoSided(false);
                            }
                        }
                        nz0 nz0Var3 = this.V0;
                        if (nz0Var3 != null) {
                            nz0Var3.setProgress(this.n1);
                        }
                    }
                    if (this.L0 != null) {
                        int i15 = 0;
                        while (true) {
                            w0d[] w0dVarArr = this.L0;
                            if (i15 >= w0dVarArr.length) {
                                break;
                            }
                            w0dVarArr[i15].b(0, i11);
                            this.L0[i15].b(1, i2);
                            this.L0[i15].b(2, i3);
                            this.L0[i15].b(3, i);
                            i15++;
                        }
                    }
                    imageView = this.H0;
                    vub vubVar = this.a;
                    if (imageView != null) {
                        cub.s(imageView, etb.Zc, vubVar, PorterDuff.Mode.MULTIPLY);
                    }
                    imageView2 = this.I0;
                    if (imageView2 != null) {
                        cub.s(imageView2, etb.Zc, vubVar, PorterDuff.Mode.MULTIPLY);
                    }
                    X0();
                }
                i = C04;
                if (TextUtils.isEmpty(ctbVar.o)) {
                }
                i2 = C02;
                i3 = C03;
                s0 = etb.s0();
                if (s0 != null) {
                }
                if (i2 != 0) {
                }
                kvbVar = this.z0;
                if (kvbVar != null) {
                }
                if (this.L0 != null) {
                }
                imageView = this.H0;
                vub vubVar2 = this.a;
                if (imageView != null) {
                }
                imageView2 = this.I0;
                if (imageView2 != null) {
                }
                X0();
            }
        }
        this.F1 = false;
    }

    @Override // qr3
    public final int getObserverTag() {
        return this.v1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final atb getResourceProvider() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return this.N1 ? U0() : super.getThemeDescriptions();
    }

    public final void h1(long j) {
        this.L1 = j;
        this.M1 = j == 0 || j == getUserConfig().e();
    }

    public final void i1(rl1 rl1Var) {
        float f;
        if (this.z0 == null) {
            return;
        }
        Bitmap bitmap = this.a.i;
        if (bitmap != null) {
            float width = bitmap.getWidth();
            f = ((this.z0.getMeasuredWidth() - (Math.max(this.z0.getMeasuredWidth() / width, this.z0.getMeasuredHeight() / r0.i.getHeight()) * width)) / 2.0f) + this.Z1 + 0.0f;
        } else {
            f = this.Z1 + 0.0f;
        }
        float y = rl1Var.getY() - ((-this.z0.K) + 0.0f);
        int measuredHeight = this.z0.getMeasuredHeight();
        float f2 = this.O1 ? this.p1 * this.q1 : 0.0f;
        rl1Var.x0 = true;
        rl1Var.w0 = measuredHeight;
        rl1Var.u0 = y;
        rl1Var.v0 = f;
        rl1Var.h2 = f2;
        rl1Var.i2.setColor(yn2.o(-16777216, (int) (f2 * 255.0f)));
        rl1Var.invalidate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.b != 2) {
            return false;
        }
        if (!this.c2 || motionEvent == null) {
            return true;
        }
        return motionEvent.getY() <= ((float) (a.getCurrentActionBarHeight() + gl.m));
    }

    public final void j1() {
        if (this.v0 == null || this.M0 == null || this.w.g == 0) {
            return;
        }
        SharedPreferences e1 = fg7.e1();
        if (e1.getBoolean("bganimationhint", false)) {
            return;
        }
        if (this.C0 == null) {
            lj5 lj5Var = new lj5(getParentActivity(), 8);
            this.C0 = lj5Var;
            lj5Var.setShowingDuration(5000L);
            this.C0.setAlpha(0.0f);
            this.C0.setVisibility(4);
            this.C0.setText(ue6.M0(2131753736, null));
            this.C0.setExtraTranslationY(gl.M(6.0f));
            this.m0.addView(this.C0, vxe.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        gl.e3(new pdb((Object) this, (Object) e1, (byte) 13), 500L);
    }

    public final void k1(int i, boolean z, boolean z2) {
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
                    this.T0.g1(indexOf, (this.R0.getMeasuredWidth() - gl.M(124.0f)) / 2);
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
            nz0 nz0Var = this.V0;
            if (!nz0Var.N) {
                float f = this.n1;
                if (f < 0.0f) {
                    float f2 = -f;
                    this.n1 = f2;
                    nz0Var.setProgress(f2);
                }
            }
        }
        FrameLayout[] frameLayoutArr = this.N0;
        if (!z2) {
            char c = i == 0 ? (char) 1 : (char) 0;
            if (z) {
                frameLayoutArr[i].setVisibility(0);
                if (b == 1) {
                    this.w0.setTranslationY(i == 1 ? -gl.M(21.0f) : 0.0f);
                    this.L0[2].setAlpha(z3 ? 1.0f : 0.0f);
                    this.L0[0].setAlpha(z3 ? 0.0f : 1.0f);
                    if (i == 1) {
                        frameLayoutArr[i].setAlpha(1.0f);
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        frameLayoutArr[c].setAlpha(0.0f);
                    }
                    gl.u1(this.X.F[1]);
                } else if (b == 2) {
                    this.w0.setTranslationY(gl.M((this.C1 == null ? 0 : 58) + 72) + (-gl.M(i == 0 ? 343.0f : 316.0f)) + (W0() ? gl.n : 0));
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
                    gl.u1(this.X.F[1]);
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
                arrayList2.add(ObjectAnimator.ofFloat(this.w0, (Property<qub, Float>) View.TRANSLATION_Y, i == 1 ? -gl.M(21.0f) : 0.0f));
                w0d w0dVar = this.L0[2];
                Property property = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(w0dVar, (Property<w0d, Float>) property, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.L0[0], (Property<w0d, Float>) property, z3 ? 0.0f : 1.0f));
                if (i == 1) {
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property, 0.0f, 1.0f));
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i5], (Property<FrameLayout, Float>) property, 0.0f));
                }
                gl.u1(this.X.F[1]);
            } else if (b == 2) {
                qub qubVar = this.w0;
                Property property2 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(qubVar, (Property<qub, Float>) property2, gl.M((this.C1 == null ? 0 : 58) + 72) + (-frameLayoutArr[i].getMeasuredHeight()) + (W0() ? gl.n : 0)));
                w0d w0dVar2 = this.L0[2];
                Property property3 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(w0dVar2, (Property<w0d, Float>) property3, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.L0[0], (Property<w0d, Float>) property3, z3 ? 0.0f : 1.0f));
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
                gl.u1(this.X.F[1]);
            }
        } else {
            qub qubVar2 = this.w0;
            Property property4 = View.TRANSLATION_Y;
            arrayList2.add(ObjectAnimator.ofFloat(qubVar2, (Property<qub, Float>) property4, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property4, r6.getMeasuredHeight()));
            w0d w0dVar3 = this.L0[0];
            Property property5 = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(w0dVar3, (Property<w0d, Float>) property5, 1.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.L0[2], (Property<w0d, Float>) property5, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.z0, (Property<kvb, Float>) property5, 1.0f));
        }
        this.t1.playTogether(arrayList2);
        this.t1.addListener(new cvb(this, z, i5, i, z3));
        this.t1.setInterpolator(q53.g);
        this.t1.setDuration(200L);
        this.t1.start();
    }

    public final void l1() {
        if (this.j2 != null) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) (W0() ? this.parentLayout.getBottomSheet().getWindow() : getParentActivity().getWindow()).getDecorView();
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
        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + gl.n;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        uh1 uh1Var = new uh1(this, getParentActivity(), canvas, (this.Q1.getMeasuredWidth() / 2.0f) + f, (this.Q1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 2);
        this.j2 = uh1Var;
        uh1Var.setOnTouchListener(new q02((byte) 28));
        this.k2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.l2 = ofFloat;
        ofFloat.addUpdateListener(new vh1(this, (byte) 3));
        this.l2.addListener(new zub(this, (byte) 4));
        this.l2.setDuration(400L);
        this.l2.setInterpolator(lu3.e);
        this.l2.start();
        frameLayout.addView(this.j2, new ViewGroup.LayoutParams(-1, -1));
        gl.d3(new iub(this, (byte) 2));
    }

    public final void m1(boolean z) {
        long j = this.L1;
        if (j > 0) {
            this.B1.c(ue6.M0(2131754197, null));
            return;
        }
        if (j >= 0) {
            this.B1.c(ue6.M0(2131754199, null));
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.L1));
        lvb lvbVar = this.B1;
        byte b = 1;
        if (M0 == null) {
            lvbVar.c(ue6.a0(null, null, 2131754198, ue6.M0(2131754900, null).toLowerCase()));
            return;
        }
        lvbVar.c(ue6.a0(null, null, 2131754198, M0.title));
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X1;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < T0()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
            zn2 zn2Var = this.s1;
            if (zn2Var == null) {
                zn2Var = new zn2(R.drawable.mini_switch_lock, 0);
                this.s1 = zn2Var;
                zn2Var.n = 1;
            }
            spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ue6.G(T0(), "ReactionLevelRequiredBtn", new Object[0]));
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
        getMessagesController().G0().a(this.L1, new lub(this, b));
    }

    public final void n1() {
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
            g1(false);
            return;
        }
        Bitmap bitmap2 = this.y1;
        if (bitmap2 != null) {
            this.z0.setImageBitmap(bitmap2);
        }
    }

    public final void o1() {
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
            String s = ud4.s(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(s)) {
                return;
            }
            ud4.H(this.currentAccount);
            File L = ud4.L(tL_wallPaper.document, null, true, true);
            j = tL_wallPaper.document.size;
            str = s;
            file = L;
        } else {
            if (!(obj instanceof vr6)) {
                return;
            }
            vr6 vr6Var = (vr6) obj;
            TLRPC.Photo photo = vr6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize x = ud4.x(photo.sizes, this.J1, true, null, false);
                ud4.H(this.currentAccount);
                file = ud4.L(x, null, true, true);
                str = ud4.s(null, x);
                i = x.size;
            } else {
                file = hq5.w(vr6Var.C);
                str = file.getName();
                i = vr6Var.G;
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
            sr3.q(i2).v(this);
            this.z0.invalidate();
            if (b == 2) {
                if (j == 0 || this.L1 != 0) {
                    this.u0.setSubtitle(null);
                } else {
                    this.u0.setSubtitle(gl.j0(j, false, false));
                }
            }
        } else {
            sr3.q(i2).a(str, null, this);
            if (b == 2 && this.L1 == 0) {
                this.u0.setSubtitle(ue6.M0(2131748524, null));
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
        lvb lvbVar = this.B1;
        if (lvbVar != null) {
            lvbVar.setAlpha(exists ? 1.0f : 0.5f);
        }
        lvb lvbVar2 = this.C1;
        if (lvbVar2 != null) {
            lvbVar2.setAlpha(exists ? 1.0f : 0.5f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!R0(z)) {
            return false;
        }
        P0(true);
        return super.onBackPressed(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBottomSheetCreated() {
        super.onBottomSheetCreated();
        wn5 wn5Var = this.parentLayout;
        if (wn5Var == null || wn5Var.getBottomSheet() == null) {
            return;
        }
        this.parentLayout.getBottomSheet().H(getThemedColor(etb.h5));
        if (this.b != 2 || this.L1 == 0) {
            return;
        }
        this.parentLayout.getBottomSheet().t0(-16777216);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        or7.f(this.currentAccount).b(this, or7.q3);
        or7.e().b(this, or7.l4);
        or7.e().b(this, or7.m4);
        getNotificationCenter().b(this, or7.x5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            or7.e().b(this, or7.C4);
        }
        if (b == 2 || b == 1) {
            etb.N = true;
        }
        if (b == 0 && this.w == null) {
            this.G1 = etb.h0;
        } else {
            Point point = gl.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / gl.p));
            sb.append("_");
            this.I1 = nm9.k(sb, (int) (max / gl.p), "_f");
            this.J1 = Math.max(point.x, point.y);
            or7.e().b(this, or7.i4);
            or7.e().b(this, or7.h4);
            this.v1 = sr3.q(this.currentAccount).k();
            if (this.W0 == null) {
                this.W0 = new ArrayList();
                vi7.a0(this.currentAccount).o0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        or7.f(this.currentAccount).n(this, or7.q3);
        or7.e().n(this, or7.l4);
        or7.e().n(this, or7.m4);
        getNotificationCenter().n(this, or7.x5);
        xub xubVar = this.m0;
        if (xubVar != null && this.S != null) {
            xubVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.S);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.r1 == null) {
            gl.d3(new oxa((byte) 8));
        }
        int i = or7.C4;
        if (b == 2) {
            Bitmap bitmap = this.y1;
            if (bitmap != null) {
                bitmap.recycle();
                this.y1 = null;
            }
            this.a.a(null, null, null);
            or7.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            or7.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            or7.e().n(this, or7.i4);
            or7.e().n(this, or7.h4);
        }
        super.onFragmentDestroy();
        Q0(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.G1) {
            this.x1.b(false);
        }
        etb.b = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        c30 c30Var = this.q0;
        if (c30Var != null) {
            c30Var.f();
        }
        qvb qvbVar = this.x0;
        if (qvbVar != null) {
            qvbVar.f();
        }
        if (this.G1) {
            this.x1.b(true);
        }
        etb.b = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            S0();
            try {
                lnc lncVar = this.l0;
                if (lncVar != null) {
                    gl.x3(lncVar, getThemedColor(etb.s8));
                }
                nz0 nz0Var = this.V0;
                if (nz0Var != null) {
                    nz0Var.setOuterColor(getThemedColor(etb.Mj));
                    this.V0.invalidate();
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (z || this.b != 2) {
            return;
        }
        this.a.a(null, null, null);
        or7.e().k(or7.C4, new Object[0]);
    }

    public final void p1() {
        this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
        this.z0.invalidate();
        this.R0.l1();
        if (this.n1 >= 0.0f) {
            this.z0.getImageReceiver().W(null);
        } else {
            if (Build.VERSION.SDK_INT >= 29) {
                this.z0.getImageReceiver().P(null);
            }
            if (this.z0.getBackground() instanceof tk7) {
                this.z0.getImageReceiver().W(((tk7) this.z0.getBackground()).k);
            }
        }
        this.a.a(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        X0();
    }

    public final void q1() {
        byte b = this.b;
        if (b == 1 || b == 2) {
            if (this.Y0 == null && (this.D1 instanceof p1d)) {
                this.L0[2].a(false, true);
            }
            this.L0[this.Y0 != null ? (char) 2 : (char) 0].setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            w0d w0dVar = this.L0[2];
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(w0dVar, (Property<w0d, Float>) property, this.Y0 != null ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.L0[0], (Property<w0d, Float>) property, this.Y0 != null ? 0.0f : 1.0f));
            animatorSet.addListener(new avb(this));
            animatorSet.setInterpolator(q53.g);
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
        int M = (gl.M(9.0f) + layoutParams.width) / 2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.L0[0], (Property<w0d, Float>) View.ALPHA, this.Y0 == null ? 0.0f : 1.0f));
        w0d w0dVar2 = this.L0[0];
        Property property2 = View.TRANSLATION_X;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(w0dVar2, (Property<w0d, Float>) property2, this.Y0 != null ? 0.0f : M));
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.L0[1], (Property<w0d, Float>) property2, this.Y0 == null ? -M : 0.0f));
        animatorSet2.setInterpolator(q53.g);
        animatorSet2.setDuration(200L);
        animatorSet2.addListener(new bvb(this));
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
    public final void r1(boolean z) {
        int i;
        byte b;
        char c;
        float f;
        int i2;
        tub tubVar;
        boolean z2;
        int i3;
        BlendMode blendMode;
        int i4 = Build.VERSION.SDK_INT;
        byte b2 = this.b;
        ctb ctbVar = this.w;
        if (i4 >= 29) {
            if (b2 == 0) {
                i3 = ctbVar != null ? (int) ctbVar.l : getThemedColor(etb.Ge);
            } else if (b2 == 1) {
                i3 = etb.C0(etb.Ge);
                long j = ctbVar.l;
                int i5 = (int) j;
                if (i5 != 0) {
                    i3 = i5;
                }
            } else {
                if (this.D1 instanceof p1d) {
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
                    int C0 = etb.C0(etb.Fe);
                    long j2 = ctbVar.k;
                    int i6 = (int) j2;
                    if (i6 != 0) {
                        C0 = i6;
                    } else if (j2 != 0) {
                        C0 = 0;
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
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.F0, (Property<tub, Float>) View.ALPHA, z2 ? 1.0f : 0.0f);
                    c = 4;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.F0, (Property<tub, Float>) View.SCALE_X, z2 ? 1.0f : 0.0f);
                    f = 1.0f;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.F0, (Property<tub, Float>) View.SCALE_Y, z2 ? 1.0f : 0.0f);
                    w0d w0dVar = this.L0[0];
                    Property property = View.TRANSLATION_X;
                    b = 3;
                    i2 = 5;
                    i = 0;
                    animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(w0dVar, (Property<w0d, Float>) property, z2 ? gl.M(34.0f) : 0.0f), ObjectAnimator.ofFloat(this.L0[1], (Property<w0d, Float>) property, z2 ? -gl.M(34.0f) : 0.0f), ObjectAnimator.ofFloat(this.L0[2], (Property<w0d, Float>) property, z2 ? gl.M(34.0f) : 0.0f));
                    this.J0.setDuration(180L);
                    this.J0.addListener(new zub(this, b3));
                    this.J0.setInterpolator(q53.g);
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
                    this.L0[0].setTranslationX(z2 ? gl.M(34.0f) : 0.0f);
                    this.L0[1].setTranslationX(z2 ? -gl.M(34.0f) : 0.0f);
                    this.L0[2].setTranslationX(z2 ? gl.M(34.0f) : 0.0f);
                }
                tubVar = this.G0;
                if (tubVar == null) {
                    int i7 = tubVar.getTag() != null ? 1 : i;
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
                            this.M0[0].setTranslationX(-gl.M(34.0f));
                            this.M0[1].setTranslationX(gl.M(34.0f));
                            return;
                        }
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.K0 = animatorSet4;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.G0, (Property<tub, Float>) View.ALPHA, f);
                        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.G0, (Property<tub, Float>) View.SCALE_X, f);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.G0, (Property<tub, Float>) View.SCALE_Y, f);
                        w0d w0dVar2 = this.M0[0];
                        Property property2 = View.TRANSLATION_X;
                        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(w0dVar2, (Property<w0d, Float>) property2, -gl.M(34.0f));
                        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.M0[1], (Property<w0d, Float>) property2, gl.M(34.0f));
                        Animator[] animatorArr = new Animator[i2];
                        animatorArr[0] = ofFloat4;
                        animatorArr[1] = ofFloat5;
                        animatorArr[2] = ofFloat6;
                        animatorArr[b] = ofFloat7;
                        animatorArr[c] = ofFloat8;
                        animatorSet4.playTogether(animatorArr);
                        this.K0.setDuration(180L);
                        this.K0.addListener(new zub(this, b));
                        this.K0.setInterpolator(q53.g);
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
        tubVar = this.G0;
        if (tubVar == null) {
        }
    }

    public final void s1() {
        int childCount = this.R0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.R0.getChildAt(i);
            if (childAt instanceof b68) {
                ((b68) childAt).w(true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(atb atbVar) {
        this.a.a = atbVar;
    }

    @Override // qr3
    public final void h(long j, long j2) {
    }

    @Override // qr3
    public final void l(long j, long j2) {
    }

    public uvb(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new vub(this);
        this.d = true;
        this.n = 1;
        ssb ssbVar = new ssb(this, 0, false);
        this.T = ssbVar;
        ssb ssbVar2 = new ssb(this, 0, true);
        this.U = ssbVar2;
        ssb ssbVar3 = new ssb(this, 1, false);
        this.V = ssbVar3;
        ssb ssbVar4 = new ssb(this, 1, true);
        this.W = ssbVar4;
        this.Z = -1;
        this.a0 = new iub(this, (byte) 0);
        this.y0 = new kvb[2];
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
        this.U1 = new fx4(getParentActivity(), new bc9((Object) this, (byte) 17));
        this.V1 = false;
        this.W1 = false;
        this.b = (byte) 2;
        this.D1 = obj;
        this.E1 = bitmap;
        this.F1 = z;
        if (obj instanceof p1d) {
            p1d p1dVar = (p1d) obj;
            this.G1 = p1dVar.i;
            TLRPC.TL_wallPaper tL_wallPaper = p1dVar.g;
            this.Y0 = tL_wallPaper;
            if (tL_wallPaper != null) {
                float f = p1dVar.h;
                this.n1 = f;
                if (f < 0.0f && !etb.I.o()) {
                    this.n1 *= -1.0f;
                }
            }
        }
        ssbVar.v = true;
        ssbVar3.v = true;
        ssbVar2.v = true;
        ssbVar4.v = true;
    }

    public uvb(dtb dtbVar) {
        this(dtbVar, false, 0, false, false);
    }
}
