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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public class nwb extends e implements ks3, as7 {
    public FrameLayout A0;
    public float A1;
    public FrameLayout B0;
    public ewb B1;
    public gk5 C0;
    public ewb C1;
    public AnimatorSet D0;
    public Object D1;
    public final int E;
    public sc0 E0;
    public Bitmap E1;
    public final int F;
    public mvb F0;
    public boolean F1;
    public final int G;
    public mvb G0;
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
    public mwb K1;
    public final long L;
    public r1d[] L0;
    public long L1;
    public final long M;
    public r1d[] M0;
    public boolean M1;
    public final long N;
    public final FrameLayout[] N0;
    public boolean N1;
    public final float O;
    public final TextView[] O0;
    public boolean O1;
    public final String P;
    public final TextView[] P0;
    public l79 P1;
    public final int Q;
    public final FrameLayout[] Q0;
    public r7 Q1;
    public long R;
    public nub R0;
    public ValueAnimator R1;
    public d85 S;
    public lwb S0;
    public gp0 S1;
    public final ktb T;
    public v86 T0;
    public lvb T1;
    public final ktb U;
    public gj5 U0;
    public final ay4 U1;
    public final ktb V;
    public zz0 V0;
    public boolean V1;
    public final ktb W;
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
    public final ovb a;
    public final Runnable a0;
    public TLRPC.TL_wallPaper a1;
    public float a2;
    public final byte b;
    public boolean b0;
    public int b1;
    public float b2;
    public Scroller c;
    public y81 c0;
    public int c1;
    public boolean c2;
    public final boolean d;
    public FrameLayout d0;
    public int d1;
    public int d2;
    public x62 e;
    public TextView e0;
    public int e1;
    public ValueAnimator e2;
    public r7 f;
    public TextView f0;
    public int f1;
    public boolean f2;
    public final wtb g0;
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
    public hi1 j2;
    public ArrayList k0;
    public int k1;
    public float k2;
    public goc l0;
    public int l1;
    public ValueAnimator l2;
    public qvb m0;
    public int m1;
    public int n;
    public UndoView n0;
    public float n1;
    public FrameLayout o0;
    public float o1;
    public mc9 p0;
    public float p1;
    public p30 q0;
    public float q1;
    public Drawable r;
    public rs4 r0;
    public fwb r1;
    public int s;
    public t87 s0;
    public mo2 s1;
    public boolean t0;
    public AnimatorSet t1;
    public a u0;
    public final PorterDuff.Mode u1;
    public k7 v0;
    public int v1;
    public final vtb w;
    public jvb w0;
    public re0 w1;
    public boolean x;
    public jwb x0;
    public e2d x1;
    public final int y;
    public final dwb[] y0;
    public Bitmap y1;
    public dwb z0;
    public Bitmap z1;

    /* JADX WARN: Multi-variable type inference failed */
    public nwb(wtb wtbVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        vtb i2;
        this.a = new ovb(this);
        this.d = true;
        this.n = 1;
        ktb ktbVar = new ktb(this, 0, false);
        this.T = ktbVar;
        ktb ktbVar2 = new ktb(this, 0, true);
        this.U = ktbVar2;
        ktb ktbVar3 = new ktb(this, 1, false);
        this.V = ktbVar3;
        ktb ktbVar4 = new ktb(this, 1, true);
        this.W = ktbVar4;
        this.Z = -1;
        this.a0 = new bvb(this, (byte) 0);
        this.y0 = new dwb[2];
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
        this.U1 = new ay4(getParentActivity(), new gw8((Object) this, (byte) 19));
        this.V1 = false;
        this.W1 = false;
        this.b = i;
        this.h0 = z3;
        this.g0 = wtbVar;
        this.j0 = z;
        this.i0 = z2;
        if (i == 1) {
            i2 = wtbVar.i(!z2);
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
            i2 = wtbVar.i(false);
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
            xtb.M = xtb.B0();
            xtb.O = true;
            xtb.P = true;
            xtb.t(wtbVar, false, false);
        }
        es7.e().k(es7.x4, new Object[0]);
        ktbVar.v = true;
        ktbVar3.v = true;
        ktbVar2.v = true;
        ktbVar4.v = true;
    }

    @Override // ks3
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
        dwb dwbVar = this.z0;
        byte b = 1;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(dwbVar, (Property<dwb, Float>) View.SCALE_X, this.A1), ObjectAnimator.ofFloat(this.z0, (Property<dwb, Float>) View.SCALE_Y, this.A1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(dwbVar, (Property<dwb, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.z0, (Property<dwb, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.z0, (Property<dwb, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.z0, (Property<dwb, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.D0.setInterpolator(j63.g);
        this.D0.addListener(new svb(this, b));
        this.D0.start();
    }

    @Override // ks3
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
                getMessagesController().G0().b(this.L1, this.X1, new evb(this, b));
                return;
            } else if (this.X1 == null) {
                return;
            }
        }
        if (!getUserConfig().p() && z) {
            showDialog(new dq8((e) this, 22, true));
            return;
        }
        wtb wtbVar = xtb.I;
        String h = wtbVar.h(null, this.H1);
        int i8 = 0;
        String h2 = this.H1 ? wtbVar.h(null, false) : h;
        File e = s1d.e(h);
        Object obj3 = this.D1;
        if (obj3 instanceof TLRPC.TL_wallPaper) {
            Bitmap bitmap = this.z1;
            if (bitmap != null) {
                try {
                    s1d.c(bitmap, Bitmap.CompressFormat.JPEG, e);
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
            } else {
                ImageReceiver imageReceiver = this.z0.getImageReceiver();
                if (imageReceiver.E() || imageReceiver.n0 != null) {
                    try {
                        s1d.c(imageReceiver.n(), Bitmap.CompressFormat.JPEG, e);
                    } catch (Exception e3) {
                        ve4.g(e3, true);
                    }
                }
                z2 = false;
                if (!z2) {
                    TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) this.D1;
                    qe4.H(this.currentAccount);
                    try {
                        z2 = s1d.a(qe4.L(tL_wallPaper3.document, null, true, true), e);
                    } catch (Exception e4) {
                        ve4.g(e4, true);
                        z2 = false;
                    }
                }
                j = 0;
            }
            z2 = true;
            if (!z2) {
            }
            j = 0;
        } else if (obj3 instanceof o2d) {
            TLRPC.TL_wallPaper tL_wallPaper4 = this.Y0;
            if (tL_wallPaper4 == null || tL_wallPaper4.document == null) {
                j = 0;
            } else {
                try {
                    qe4.H(this.currentAccount);
                    j = 0;
                    try {
                        a2d.e(km5.c(y1d.b(this.Y0)), new tdb(qe4.L(this.Y0.document, null, true, true), (byte) 4));
                    } catch (Throwable th) {
                        th = th;
                        ve4.g(th, true);
                        z2 = true;
                        z3 = false;
                        i = 4;
                        if (this.H1) {
                        }
                        obj = this.D1;
                        int i9 = 45;
                        if (obj instanceof TLRPC.TL_wallPaper) {
                        }
                        rtb rtbVar = new rtb();
                        rtbVar.a = h2;
                        rtbVar.b = h;
                        rtbVar.c = str;
                        rtbVar.i = this.H1;
                        rtbVar.j = this.G1;
                        rtbVar.d = i8;
                        rtbVar.e = i4;
                        rtbVar.f = i3;
                        rtbVar.g = i5;
                        rtbVar.h = i2;
                        if (this.O1) {
                        }
                        rtbVar.k = this.n1;
                        obj2 = this.D1;
                        if (obj2 instanceof o2d) {
                        }
                        j2 = this.L1;
                        rtbVar.n = j2;
                        if (j2 != j) {
                        }
                        rtbVar.o = z;
                        zg7.s1(this.currentAccount).K4(file2, rtbVar, str == null && this.L1 == j, 0L);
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
            if (obj3 instanceof p2d) {
                p2d p2dVar = (p2d) obj3;
                if (p2dVar.b != 0 || "t".equals(p2dVar.a)) {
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
                            File file3 = p2dVar.e;
                            file = file3 != null ? file3 : p2dVar.d;
                        } else {
                            Bitmap createBitmap = Bitmap.createBitmap((int) this.b2, this.E1.getHeight(), Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(createBitmap);
                            i = 4;
                            canvas.translate(-((this.Z1 / this.Y1) * (this.E1.getWidth() - createBitmap.getWidth())), 0.0f);
                            canvas.drawBitmap(this.E1, 0.0f, 0.0f, (Paint) null);
                            File file4 = new File(qe4.A(4), Utilities.b.nextInt() + ".jpg");
                            p2dVar.d = file4;
                            s1d.c(createBitmap, Bitmap.CompressFormat.JPEG, file4);
                            createBitmap.recycle();
                            file = p2dVar.d;
                        }
                        z3 = file.equals(e);
                        if (z3) {
                            z2 = true;
                        } else {
                            try {
                                z2 = s1d.a(file, e);
                            } catch (Exception e6) {
                                e = e6;
                                ve4.g(e, true);
                                z2 = false;
                                if (this.H1) {
                                }
                                obj = this.D1;
                                int i92 = 45;
                                if (obj instanceof TLRPC.TL_wallPaper) {
                                }
                                rtb rtbVar2 = new rtb();
                                rtbVar2.a = h2;
                                rtbVar2.b = h;
                                rtbVar2.c = str;
                                rtbVar2.i = this.H1;
                                rtbVar2.j = this.G1;
                                rtbVar2.d = i8;
                                rtbVar2.e = i4;
                                rtbVar2.f = i3;
                                rtbVar2.g = i5;
                                rtbVar2.h = i2;
                                if (this.O1) {
                                }
                                rtbVar2.k = this.n1;
                                obj2 = this.D1;
                                if (obj2 instanceof o2d) {
                                }
                                j2 = this.L1;
                                rtbVar2.n = j2;
                                if (j2 != j) {
                                }
                                rtbVar2.o = z;
                                zg7.s1(this.currentAccount).K4(file2, rtbVar2, str == null && this.L1 == j, 0L);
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
                        ve4.g(e, true);
                        z2 = false;
                        if (this.H1) {
                        }
                        obj = this.D1;
                        int i922 = 45;
                        if (obj instanceof TLRPC.TL_wallPaper) {
                        }
                        rtb rtbVar22 = new rtb();
                        rtbVar22.a = h2;
                        rtbVar22.b = h;
                        rtbVar22.c = str;
                        rtbVar22.i = this.H1;
                        rtbVar22.j = this.G1;
                        rtbVar22.d = i8;
                        rtbVar22.e = i4;
                        rtbVar22.f = i3;
                        rtbVar22.g = i5;
                        rtbVar22.h = i2;
                        if (this.O1) {
                        }
                        rtbVar22.k = this.n1;
                        obj2 = this.D1;
                        if (obj2 instanceof o2d) {
                        }
                        j2 = this.L1;
                        rtbVar22.n = j2;
                        if (j2 != j) {
                        }
                        rtbVar22.o = z;
                        zg7.s1(this.currentAccount).K4(file2, rtbVar22, str == null && this.L1 == j, 0L);
                        if (z5) {
                        }
                        z7 = z6;
                        if (z7) {
                        }
                    }
                }
            } else {
                i = 4;
                if (obj3 instanceof ps6) {
                    ps6 ps6Var = (ps6) obj3;
                    TLRPC.Photo photo = ps6Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize x = qe4.x(photo.sizes, this.J1, true, null, false);
                        qe4.H(this.currentAccount);
                        w = qe4.L(x, null, true, true);
                    } else {
                        w = cr5.w(ps6Var.C);
                    }
                    try {
                        z2 = s1d.a(w, e);
                    } catch (Exception e8) {
                        ve4.g(e8, true);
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
                    s1d.c(this.y1, Bitmap.CompressFormat.JPEG, s1d.e(h2));
                    z2 = true;
                } catch (Throwable th3) {
                    ve4.g(th3, true);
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
            } else if (obj instanceof o2d) {
                if ("d".equals(((o2d) obj).a)) {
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
                if (obj instanceof p2d) {
                    p2d p2dVar2 = (p2d) obj;
                    String str5 = p2dVar2.a;
                    z4 = z3;
                    file2 = p2dVar2.d;
                    str = str5;
                    i2 = 45;
                    tL_wallPaper = null;
                } else {
                    if (obj instanceof ps6) {
                        ps6 ps6Var2 = (ps6) obj;
                        TLRPC.Photo photo2 = ps6Var2.K;
                        if (photo2 != null) {
                            tL_wallPaper2 = null;
                            TLRPC.PhotoSize x2 = qe4.x(photo2.sizes, this.J1, true, null, false);
                            qe4.H(this.currentAccount);
                            w2 = qe4.L(x2, null, true, true);
                        } else {
                            tL_wallPaper2 = null;
                            w2 = cr5.w(ps6Var2.C);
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
            rtb rtbVar222 = new rtb();
            rtbVar222.a = h2;
            rtbVar222.b = h;
            rtbVar222.c = str;
            rtbVar222.i = this.H1;
            rtbVar222.j = this.G1;
            rtbVar222.d = i8;
            rtbVar222.e = i4;
            rtbVar222.f = i3;
            rtbVar222.g = i5;
            rtbVar222.h = i2;
            if (this.O1) {
                float f3 = this.p1;
                if (f3 >= f) {
                    rtbVar222.k = f3;
                    obj2 = this.D1;
                    if (obj2 instanceof o2d) {
                        o2d o2dVar = (o2d) obj2;
                        String str6 = ("c".equals(str) || "t".equals(str) || "d".equals(str)) ? null : str;
                        float f4 = o2dVar.h;
                        if (f4 < f && !xtb.I.o()) {
                            f4 *= -1.0f;
                        }
                        if (o2dVar.k != null && o2dVar.b == i8 && o2dVar.c == i4 && o2dVar.d == i3 && o2dVar.e == i5 && TextUtils.equals(o2dVar.a, str6) && o2dVar.f == i2 && (this.Y0 == null || Math.abs(f4 - this.n1) < 0.001f)) {
                            TLRPC.WallPaper wallPaper = o2dVar.k;
                            rtbVar222.l = wallPaper.id;
                            rtbVar222.m = wallPaper.access_hash;
                        }
                    }
                    j2 = this.L1;
                    rtbVar222.n = j2;
                    if (j2 != j && (Y1 = getMessagesController().Y1(this.L1)) != null) {
                        rtbVar222.t = Y1.wallpaper;
                    }
                    rtbVar222.o = z;
                    zg7.s1(this.currentAccount).K4(file2, rtbVar222, str == null && this.L1 == j, 0L);
                    if (z5) {
                        z6 = true;
                    } else {
                        if (this.L1 != j) {
                            if (file2 == null || getMessagesController().K2 != rtbVar222) {
                                z8 = false;
                                qg2.e(this.currentAccount).s(this.L1, null, rtbVar222, this.s0, new rc((byte) 10));
                            } else {
                                tL_wallPaper = new TLRPC.TL_wallPaper();
                                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                                tL_wallPaper.settings = tL_wallPaperSettings;
                                tL_wallPaperSettings.intensity = (int) (rtbVar222.k * 100.0f);
                                tL_wallPaperSettings.blur = rtbVar222.i;
                                tL_wallPaperSettings.motion = rtbVar222.j;
                                tL_wallPaper.uploadingImage = file2.getAbsolutePath();
                                Bitmap createBitmap2 = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                                Canvas canvas2 = new Canvas(createBitmap2);
                                float max = Math.max(50.0f / this.z0.getMeasuredWidth(), 50.0f / this.z0.getMeasuredHeight());
                                canvas2.scale(max, max);
                                int measuredHeight = this.z0.getMeasuredHeight();
                                int measuredWidth = this.z0.getMeasuredWidth();
                                dwb dwbVar = this.z0;
                                if (measuredHeight > measuredWidth) {
                                    f2 = f;
                                    canvas2.translate(f2, (-(dwbVar.getMeasuredHeight() - this.z0.getMeasuredWidth())) / 2.0f);
                                } else {
                                    f2 = f;
                                    canvas2.translate((-(dwbVar.getMeasuredWidth() - this.z0.getMeasuredHeight())) / 2.0f, f2);
                                }
                                float f5 = this.p1;
                                this.p1 = f2;
                                this.z0.draw(canvas2);
                                this.p1 = f5;
                                Utilities.blurBitmap(createBitmap2, 3);
                                tL_wallPaper.stripedThumb = createBitmap2;
                                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                                dda.B(this.currentAccount);
                                tL_messageService.random_id = dda.D();
                                tL_messageService.dialog_id = this.L1;
                                tL_messageService.unread = true;
                                tL_messageService.out = true;
                                int i12 = getUserConfig().i();
                                tL_messageService.id = i12;
                                tL_messageService.local_id = i12;
                                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.L1));
                                if (ne2.T(M0)) {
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
                                arrayList.add(new t87(this.currentAccount, tL_messageService, false, false));
                                new ArrayList().add(tL_messageService);
                                zg7.s1(this.currentAccount).y5(0, this.L1, arrayList);
                                if (this.L1 >= j) {
                                    TLRPC.UserFull Y12 = getMessagesController().Y1(this.L1);
                                    if (Y12 != null) {
                                        Y12.wallpaper = tL_wallPaper;
                                        es7.f(this.currentAccount).k(es7.E0, Long.valueOf(this.L1), Y12);
                                    }
                                } else {
                                    TLRPC.ChatFull N0 = getMessagesController().N0(-this.L1);
                                    if (N0 != null) {
                                        N0.wallpaper = tL_wallPaper;
                                        es7 f6 = es7.f(this.currentAccount);
                                        z8 = false;
                                        Object[] objArr = new Object[i];
                                        objArr[0] = N0;
                                        objArr[1] = 0;
                                        Boolean bool = Boolean.FALSE;
                                        objArr[2] = bool;
                                        objArr[3] = bool;
                                        f6.k(es7.T, objArr);
                                    }
                                }
                                z8 = false;
                            }
                            this.f2 = true;
                            mwb mwbVar = this.K1;
                            if (mwbVar != null) {
                                mwbVar.a(tL_wallPaper);
                            }
                            finishFragment();
                            z7 = z8;
                            if (z7) {
                                mwb mwbVar2 = this.K1;
                                if (mwbVar2 != null) {
                                    mwbVar2.a(tL_wallPaper);
                                }
                                finishFragment();
                                return;
                            }
                            return;
                        }
                        xtb.b0 = getThemedColor(xtb.cd);
                        xtb.I.v("t".equals(rtbVar222.c) ? null : rtbVar222);
                        z6 = true;
                        xtb.s1(true);
                        if (!z4) {
                            cr5.z().N(Utilities.a(e.getAbsolutePath()) + "@100_100");
                        }
                    }
                    z7 = z6;
                    if (z7) {
                    }
                }
            }
            rtbVar222.k = this.n1;
            obj2 = this.D1;
            if (obj2 instanceof o2d) {
            }
            j2 = this.L1;
            rtbVar222.n = j2;
            if (j2 != j) {
                rtbVar222.t = Y1.wallpaper;
            }
            rtbVar222.o = z;
            zg7.s1(this.currentAccount).K4(file2, rtbVar222, str == null && this.L1 == j, 0L);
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
        rtb rtbVar2222 = new rtb();
        rtbVar2222.a = h2;
        rtbVar2222.b = h;
        rtbVar2222.c = str;
        rtbVar2222.i = this.H1;
        rtbVar2222.j = this.G1;
        rtbVar2222.d = i8;
        rtbVar2222.e = i4;
        rtbVar2222.f = i3;
        rtbVar2222.g = i5;
        rtbVar2222.h = i2;
        if (this.O1) {
        }
        rtbVar2222.k = this.n1;
        obj2 = this.D1;
        if (obj2 instanceof o2d) {
        }
        j2 = this.L1;
        rtbVar2222.n = j2;
        if (j2 != j) {
        }
        rtbVar2222.o = z;
        zg7.s1(this.currentAccount).K4(file2, rtbVar2222, str == null && this.L1 == j, 0L);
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
        xtb.o();
        es7.e().n(this, es7.C4);
        vtb vtbVar = this.w;
        if (b == 1) {
            if (this.i0) {
                vtbVar.c = this.y;
                vtbVar.d = this.E;
                vtbVar.e = this.F;
                vtbVar.f = this.G;
                vtbVar.g = this.H;
                vtbVar.h = this.I;
                vtbVar.i = this.J;
                vtbVar.j = this.K;
                vtbVar.k = this.L;
                vtbVar.l = this.M;
                vtbVar.m = this.N;
                vtbVar.n = this.Q;
                vtbVar.o = this.P;
                vtbVar.p = this.O;
            }
            xtb.x1(this.g0, false, true, false, false, false);
        } else {
            if (vtbVar != null) {
                xtb.x1(this.g0, false, this.j0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).W(false, false);
            if (this.j0) {
                wtb wtbVar = this.g0;
                if (wtbVar.b != null && xtb.H.get(wtbVar.k()) == null) {
                    new File(wtbVar.b).delete();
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
        ol.m2(colorMatrix, 0.94f);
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
            vtb vtbVar = this.w;
            if (vtbVar.c == this.y && vtbVar.d == this.E && vtbVar.e == this.F && vtbVar.f == this.G && vtbVar.g == this.H && vtbVar.h == this.I && vtbVar.i == this.J && vtbVar.j == this.K && vtbVar.k == this.L && vtbVar.l == this.M && vtbVar.m == this.N && Math.abs(vtbVar.p - this.O) <= 0.001f && vtbVar.n == this.Q) {
                String str = vtbVar.o;
                TLRPC.TL_wallPaper tL_wallPaper = this.Y0;
                if (str.equals(tL_wallPaper != null ? tL_wallPaper.slug : "")) {
                    if (this.Y0 != null) {
                        if (vtbVar.q == this.G1) {
                        }
                    }
                }
            }
            if (!z) {
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = pf6.M0(2131745659, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = pf6.M0(2131745660, null);
            alertDialog$Builder.j(pf6.M0(2131745661, null), new dvb(this, (byte) 3));
            alertDialog$Builder.g(pf6.M0(2131747294, null), new dvb(this, (byte) 4));
            showDialog(pdVar);
            return false;
        }
        return true;
    }

    public final void S0() {
        int themedColor;
        x62 x62Var = this.e;
        int i = 0;
        if (x62Var != null) {
            x62Var.I(getThemedColor(xtb.G8));
            this.e.O(getThemedColor(xtb.E8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(xtb.d6)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        sc0 sc0Var = this.E0;
        if (sc0Var != null) {
            sc0Var.invalidate();
        }
        if (this.r1 != null) {
            ro5 ro5Var = this.parentLayout;
            if (ro5Var == null || ro5Var.getBottomSheet() == null) {
                setNavigationBarColor(getThemedColor(xtb.h5));
            } else {
                this.parentLayout.getBottomSheet().H(getThemedColor(xtb.h5));
                if (this.b == 2 && this.L1 != 0) {
                    this.parentLayout.getBottomSheet().t0(-16777216);
                }
            }
        }
        if (this.L0 != null) {
            int i2 = 0;
            while (true) {
                r1d[] r1dVarArr = this.L0;
                if (i2 >= r1dVarArr.length) {
                    break;
                }
                r1d r1dVar = r1dVarArr[i2];
                if (r1dVar != null) {
                    r1dVar.invalidate();
                }
                i2++;
            }
        }
        if (this.M0 != null) {
            while (true) {
                r1d[] r1dVarArr2 = this.M0;
                if (i >= r1dVarArr2.length) {
                    break;
                }
                r1d r1dVar2 = r1dVarArr2[i];
                if (r1dVar2 != null) {
                    r1dVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.g2;
        if (textView != null) {
            vub.X(textView, xtb.G6, this.a);
        }
        p pVar = this.X;
        if (pVar != null) {
            pVar.invalidate();
        }
        rs4 rs4Var = this.r0;
        if (rs4Var != null) {
            rs4Var.updateColors();
        }
    }

    public final int T0() {
        return ne2.U(this.currentAccount, -this.L1) ? getMessagesController().l4.p2.f() : getMessagesController().l4.h2.f();
    }

    public final ArrayList U0() {
        r10 r10Var = new r10(this, (byte) 22);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xub(this.l0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.s8));
        arrayList.add(new xub(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.C8));
        arrayList.add(new xub(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.D8));
        arrayList.add(new xub(this.u0, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, xtb.G8));
        arrayList.add(new xub(this.u0, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, xtb.E8));
        p pVar = this.X;
        if (pVar != null) {
            r7 r7Var = pVar.J;
            EditTextBoldCursor[] editTextBoldCursorArr = pVar.F;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new xub(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.L6));
                arrayList.add(new xub(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.k6));
                arrayList.add(new xub(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.l6));
            }
            arrayList.add(new xub(pVar.G, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.I5));
            if (r7Var != null) {
                r10 r10Var2 = new r10(pVar, (byte) 5);
                arrayList.add(new xub(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var2, xtb.G6));
                arrayList.add(new xub(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var2, xtb.E8));
                arrayList.add(new xub(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var2, xtb.F8));
                arrayList.add(new xub(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var2, xtb.G8));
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
            ktb ktbVar = this.T;
            ktb ktbVar2 = this.V;
            arrayList.add(new xub(this.w0, 0, new Class[]{ld2.class}, (Paint) null, new Drawable[]{ktbVar, ktbVar2}, (wub) null, xtb.ub));
            arrayList.add(new xub(this.w0, 0, new Class[]{ld2.class}, (Paint) null, new Drawable[]{ktbVar, ktbVar2}, (wub) null, xtb.vb));
            arrayList.add(new xub(this.w0, 0, new Class[]{ld2.class}, (Paint) null, new Drawable[]{ktbVar, ktbVar2}, (wub) null, xtb.wb));
            arrayList.add(new xub(this.w0, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Nd));
            arrayList.add(new xub(this.w0, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Tb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((xub) arrayList.get(i6)).n = this.a;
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
    
        r5 = xtb.C0(xtb.Fe);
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
    
        r5 = xtb.C0(xtb.Ge);
        r8 = r2.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0057, code lost:
    
        r5 = xtb.C0(xtb.He);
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
            vtb vtbVar = this.w;
            if (i == 1 || i == 2) {
                long j = this.K;
                if (j == 0) {
                    int C0 = xtb.C0(xtb.Ee);
                    int i2 = (int) vtbVar.j;
                    if (i2 == 0) {
                        i2 = C0;
                    }
                }
            }
            if (i == 1 || i == 3) {
                if (this.y == vtbVar.d) {
                    int i3 = vtbVar.e;
                    int i4 = this.F;
                    if (i4 == 0 ? i3 == 0 || i3 == vtbVar.c : i4 == i3) {
                        int i5 = vtbVar.f;
                        int i6 = this.G;
                        if (i6 == 0 ? i5 == 0 : i6 == i5) {
                            int i7 = vtbVar.g;
                            int i8 = this.H;
                            if (i8 == 0 ? i7 == 0 : i8 == i7) {
                                int i9 = vtbVar.h;
                                int i10 = this.I;
                                if (i10 == 0 ? i9 == 0 : i10 == i9) {
                                    if (this.J == vtbVar.i) {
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
        ro5 ro5Var = this.parentLayout;
        return (ro5Var == null || ro5Var.getBottomSheet() == null) ? false : true;
    }

    public final void X0() {
        gp0 gp0Var = this.S1;
        if (gp0Var != null) {
            gp0Var.invalidate();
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
                r1d[] r1dVarArr = this.L0;
                if (i3 >= r1dVarArr.length) {
                    break;
                }
                r1d r1dVar = r1dVarArr[i3];
                if (r1dVar != null) {
                    r1dVar.setDimAmount(this.O1 ? this.p1 * this.q1 : 0.0f);
                    this.L0[i3].invalidate();
                }
                i3++;
            }
        }
        if (this.p0 != null) {
            for (int i4 = 0; i4 < this.p0.getChildCount(); i4++) {
                View childAt = this.p0.getChildAt(i4);
                if (childAt instanceof em1) {
                    i1((em1) childAt);
                    childAt.invalidate();
                }
            }
        }
        if (this.w0 != null) {
            for (int i5 = 0; i5 < this.w0.getChildCount(); i5++) {
                View childAt2 = this.w0.getChildAt(i5);
                if (childAt2 instanceof em1) {
                    i1((em1) childAt2);
                    childAt2.invalidate();
                }
            }
        }
        ewb ewbVar = this.B1;
        if (ewbVar != null) {
            ewbVar.invalidate();
        }
        ewb ewbVar2 = this.C1;
        if (ewbVar2 != null) {
            ewbVar2.invalidate();
        }
        sc0 sc0Var = this.E0;
        if (sc0Var != null) {
            sc0Var.invalidate();
        }
    }

    public final void Y0(xh1 xh1Var) {
        if (getParentActivity() == null) {
            return;
        }
        j86 j86Var = new j86(23, this.currentAccount, this.a, getParentActivity(), this);
        j86Var.m1(xh1Var);
        j86Var.l1(this.X1, true);
        j86Var.n1(this.L1);
        if (!W0()) {
            j86Var.H2 = new bvb(this, (byte) 1);
        }
        showDialog(j86Var);
    }

    public final void Z0() {
        wtb wtbVar = xtb.M;
        if (wtbVar == null) {
            return;
        }
        int i = wtbVar.a0;
        vtb i2 = i >= 0 ? (vtb) wtbVar.b0.get(i) : wtbVar.i(false);
        if (this.w != null) {
            b1();
            xtb.x1(this.g0, true, false, false, false, false);
            if (xtb.M != null) {
                xtb.O = false;
                xtb.P = false;
                xtb.M = null;
            }
            xtb.t(this.g0, true, this.h0);
            ((ActionBarLayout) this.parentLayout).W(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).W(false, false);
            File file = new File(this.g0.b);
            wtb wtbVar2 = this.g0;
            xtb.u(file, wtbVar2.a, wtbVar2.G, false);
            zg7.s1(this.g0.F).H4(this.g0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.g0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            es7.e().k(es7.s4, wtbVar, i2, Boolean.valueOf(this.j0));
        }
        xtb.K1(eVar);
    }

    public final /* synthetic */ void a1(TLObject tLObject) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        boolean z = tLObject instanceof TL_account.TL_wallPapers;
        vtb vtbVar = this.w;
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
                        if (vtbVar != null && (str = vtbVar.o) != null && str.equals(tL_wallPaper2.slug)) {
                            this.Y0 = tL_wallPaper2;
                            g1(false);
                            o1();
                        } else if (vtbVar == null) {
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
            lwb lwbVar = this.S0;
            if (lwbVar != null) {
                lwbVar.f();
            }
            pj7.a0(this.currentAccount).q1(1, tL_wallPapers.wallpapers);
        }
        if (this.Y0 != null || vtbVar == null || TextUtils.isEmpty(vtbVar.o)) {
            return;
        }
        TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
        TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
        tL_inputWallPaperSlug.slug = vtbVar.o;
        getwallpaper.wallpaper = tL_inputWallPaperSlug;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(getwallpaper, new hvb(this, b)), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.i5));
        hashSet.add(Integer.valueOf(xtb.h5));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.ec));
        hashSet.add(Integer.valueOf(xtb.fe));
        hashSet.add(Integer.valueOf(xtb.jc));
        hashSet.add(Integer.valueOf(xtb.ee));
        hashSet.add(Integer.valueOf(xtb.Wb));
        hashSet.add(Integer.valueOf(xtb.Rd));
        hashSet.add(Integer.valueOf(xtb.Ub));
        hashSet.add(Integer.valueOf(xtb.Pd));
        hashSet.add(Integer.valueOf(xtb.Rb));
        hashSet.add(Integer.valueOf(xtb.Ld));
        hashSet.add(Integer.valueOf(xtb.jd));
        hashSet.add(Integer.valueOf(xtb.Db));
        hashSet.add(Integer.valueOf(xtb.Cb));
        hashSet.add(Integer.valueOf(xtb.Bb));
        hashSet.add(Integer.valueOf(xtb.Ab));
        hashSet.add(Integer.valueOf(xtb.Wc));
        hashSet.add(Integer.valueOf(xtb.Vc));
        hashSet.add(Integer.valueOf(xtb.tb));
        hashSet.add(Integer.valueOf(xtb.sb));
        hashSet.add(Integer.valueOf(xtb.rb));
        hashSet.add(Integer.valueOf(xtb.ta));
        hashSet.add(Integer.valueOf(xtb.Uc));
        hashSet.add(Integer.valueOf(xtb.ra));
        hashSet.add(Integer.valueOf(xtb.L6));
        hashSet.add(Integer.valueOf(xtb.Mj));
        hashSet.add(Integer.valueOf(xtb.Kj));
        hashSet.add(Integer.valueOf(xtb.Je));
        hashSet.add(Integer.valueOf(xtb.Ke));
        hashSet.add(Integer.valueOf(xtb.s8));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.B8));
    }

    public final void b1() {
        TLRPC.TL_wallPaper tL_wallPaper;
        vtb vtbVar = this.w;
        if (vtbVar == null || TextUtils.isEmpty(vtbVar.o) || (tL_wallPaper = this.Y0) == null || tL_wallPaper.document == null) {
            return;
        }
        try {
            qe4.H(this.currentAccount);
            a2d.e(km5.c(vtbVar.o), new tdb(qe4.L(this.Y0.document, null, true, true), (byte) 3));
        } catch (Throwable th) {
            ve4.g(th, true);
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
        ro5 ro5Var;
        final byte b;
        byte b2;
        int i;
        dwb[] dwbVarArr;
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
        ovb ovbVar;
        byte b4;
        final int i8;
        FrameLayout.LayoutParams e;
        float f2;
        float f3;
        wtb wtbVar;
        ?? r14;
        byte b5;
        final byte b6;
        ro5 ro5Var2;
        int i9;
        this.T.p = getResourceProvider();
        this.U.p = getResourceProvider();
        this.V.p = getResourceProvider();
        this.W.p = getResourceProvider();
        byte b7 = 1;
        this.hasOwnBackground = true;
        fwb fwbVar = this.r1;
        byte b8 = 0;
        boolean z3 = (fwbVar == null || this.L1 == 0) ? false : true;
        this.N1 = z3;
        if (z3) {
            Object obj2 = this.D1;
            if (!(obj2 instanceof p2d)) {
                if (obj2 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                    if (tL_wallPaper.document != null) {
                    }
                }
            }
            z = true;
            this.O1 = z;
            if (z) {
                this.q1 = fwbVar.b() ? 1.0f : 0.0f;
            }
            ro5Var = this.parentLayout;
            if (ro5Var != null && ((ActionBarLayout) ro5Var).y()) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.o0 = new FrameLayout(context);
            b = 3;
            if (this.O1 && mka.Q < 3) {
                ol.e3(new bvb(this, b), 2000L);
            }
            this.actionBar.w().a(0, R.drawable.outline_header_search).M().K(new zvb()).setSearchFieldHint(pf6.L0(2131745551));
            this.actionBar.setBackButtonDrawable(new f67());
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitle(pf6.L0(2131743811));
            beb bebVar = new beb(b, context, this);
            this.o0 = bebVar;
            vub.h(xtb.d6, getResourceProvider(), bebVar);
            this.o0.addView(this.actionBar, tye.c(-2.0f, -1));
            mc9 mc9Var = new mc9(context);
            this.p0 = mc9Var;
            mc9Var.setVerticalScrollBarEnabled(true);
            this.p0.setItemAnimator(null);
            this.p0.setLayoutAnimation(null);
            this.p0.setLayoutManager(new v86(1, false));
            final byte b9 = 2;
            this.p0.setVerticalScrollbarPosition(!pf6.a0 ? 1 : 2);
            mc9 mc9Var2 = this.p0;
            b2 = this.b;
            mc9Var2.setPadding(0, 0, 0, ol.M(b2 == 0 ? 12.0f : 0.0f));
            this.p0.setOnItemClickListener(new m5(b8));
            this.o0.addView(this.p0, tye.e(-1, -1, 51));
            rs4 rs4Var = new rs4(context, this.resourceProvider);
            this.r0 = rs4Var;
            rs4Var.setImageResource(R.drawable.floating_pencil);
            this.o0.addView(this.r0, rs4.b());
            p30 p30Var = new p30(context);
            this.q0 = p30Var;
            this.p0.setAdapter(p30Var);
            this.v0 = new k7(b, context, this);
            this.x0 = new jwb(this, context);
            this.u0 = createActionBar(context);
            if (ol.P1()) {
                this.u0.setOccupyStatusBar(false);
            }
            this.u0.setBackButtonDrawable(new de0(false));
            this.u0.setActionBarMenuOnItemClick(new cwb(this));
            i = 0;
            while (true) {
                dwbVarArr = this.y0;
                if (i < 2) {
                    break;
                }
                dwbVarArr[i] = new dwb(this, (Activity) getContext());
                this.v0.addView(dwbVarArr[i], tye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                i++;
            }
            dwb dwbVar = dwbVarArr[0];
            this.z0 = dwbVar;
            dwbVar.setVisibility(0);
            dwbVarArr[1].setVisibility(8);
            if (b2 == 2) {
                this.z0.getImageReceiver().h1 = new dvb(this, b8);
            }
            z2 = this.x0.e;
            wtb wtbVar2 = this.g0;
            final byte b10 = 4;
            if (!z2) {
                this.u0.setTitle("Telegram Beta Chat");
                this.u0.setSubtitle(pf6.G(505, "Members", new Object[0]));
            } else if (b2 == 2) {
                long j = this.L1;
                a aVar = this.u0;
                if (j != 0) {
                    aVar.setTitle(pf6.L0(2131742496));
                } else {
                    aVar.setTitle(pf6.L0(2131753726));
                }
                r6 w = this.u0.w();
                Object obj3 = this.D1;
                if ((obj3 instanceof p2d) && ((p2d) obj3).e != null) {
                    w.a(7, R.drawable.msg_header_draw);
                }
                if (this.L1 == 0) {
                    boolean z4 = d21.a;
                    Object obj4 = this.D1;
                    if (((obj4 instanceof o2d) && !"d".equals(((o2d) obj4).a)) || (this.D1 instanceof TLRPC.TL_wallPaper)) {
                        w.a(5, R.drawable.msg_header_share);
                    }
                }
                if (this.L1 != 0 && this.N1) {
                    l79 l79Var = new l79(R.raw.sun, ol.M(28.0f), ol.M(28.0f), true, null);
                    this.P1 = l79Var;
                    this.Q1 = w.d(6, l79Var);
                    this.P1.h = true;
                    fwb fwbVar2 = this.r1;
                    if (fwbVar2 == null || fwbVar2.b()) {
                        this.P1.H(35);
                        this.P1.K(36);
                    } else {
                        this.P1.K(0);
                        this.P1.H(0);
                    }
                    this.P1.a0 = true;
                    int u0 = xtb.u0(xtb.J9);
                    this.P1.L(u0, "Sunny");
                    this.P1.L(u0, "Path 6");
                    this.P1.L(u0, "Path");
                    this.P1.L(u0, "Path 5");
                    this.P1.j();
                }
            } else if (b2 == 1) {
                r6 w2 = this.u0.w();
                this.f = w2.e(4, pf6.L0(2131745661));
                x62 x62Var = new x62(this, context, w2);
                this.e = x62Var;
                x62Var.setSubMenuOpenSide(1);
                this.e.g(2, pf6.L0(2131751973));
                this.e.g(1, pf6.L0(2131751972));
                this.e.g(3, pf6.L0(2131751971));
                x62 x62Var2 = this.e;
                x62Var2.S = false;
                x62Var2.setForceSmoothKeyboard(true);
                this.u0.addView(this.e, tye.d(-2, -1.0f, 51, ol.P1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
                this.e.setOnClickListener(new View.OnClickListener(this) { // from class: cvb
                    public final /* synthetic */ nwb b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = b9;
                        nwb nwbVar = this.b;
                        switch (b11) {
                            case 0:
                                nwbVar.P0(false);
                                break;
                            case 1:
                                nwbVar.Z0();
                                break;
                            case 2:
                                nwbVar.e.U(null, null);
                                break;
                            case 3:
                                nwbVar.O0(false);
                                break;
                            default:
                                nwbVar.O0(true);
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
                int i10 = xtb.A8;
                vub.X(textView2, i10, getResourceProvider());
                this.h.setTypeface(ol.o());
                this.h.setText(pf6.L0(2131751972));
                Drawable mutate = context.getResources().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                vub.x(this.h, mutate, i10, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                this.h.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
                this.h.setCompoundDrawablePadding(ol.M(4.0f));
                this.h.setPadding(0, 0, ol.M(10.0f), 0);
                this.e.addView(this.h, tye.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 1.0f));
            } else {
                TLRPC.TL_theme tL_theme = wtbVar2.G;
                String l = tL_theme != null ? tL_theme.title : wtbVar2.l();
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf >= 0) {
                    l = l.substring(0, lastIndexOf);
                }
                this.u0.setTitle(l);
                TLRPC.TL_theme tL_theme2 = wtbVar2.G;
                if (tL_theme2 == null || (i2 = tL_theme2.installs_count) <= 0) {
                    this.u0.setSubtitle(pf6.w((System.currentTimeMillis() / 1000) - 3600, null));
                } else {
                    this.u0.setSubtitle(pf6.G(i2, "ThemeInstallCount", new Object[0]));
                }
            }
            this.w0 = new jvb(this, context);
            kvb kvbVar = new kvb(this);
            kvbVar.C = false;
            this.w0.setItemAnimator(kvbVar);
            this.w0.setVerticalScrollBarEnabled(true);
            this.w0.setOverScrollMode(2);
            jvb jvbVar = this.w0;
            if (b2 != 2) {
                jvbVar.setPadding(0, ol.M(4.0f), 0, (ol.M(72 + ((this.M1 || this.L1 <= 0) ? 0 : 58)) - 12) + (W0() ? ol.n : 0));
            } else if (b2 == 1) {
                jvbVar.setPadding(0, ol.M(4.0f), 0, ol.M(16.0f));
            } else {
                jvbVar.setPadding(0, ol.M(4.0f), 0, ol.M(4.0f));
            }
            this.w0.setClipToPadding(false);
            this.w0.setLayoutManager(new v86(1, true));
            this.w0.setVerticalScrollbarPosition(!pf6.a0 ? 1 : 2);
            k7 k7Var = this.v0;
            jvb jvbVar2 = this.w0;
            if (b2 != 1) {
                k7Var.addView(jvbVar2, tye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 273.0f));
                this.w0.setOnItemClickListener(new dvb(this, b7));
                f = 16.0f;
                i3 = -1;
            } else {
                f = 16.0f;
                i3 = -1;
                k7Var.addView(jvbVar2, tye.e(-1, -1, 51));
            }
            this.w0.setOnScrollListener(new q6b(this, b));
            this.v0.addView(this.u0, tye.c(-2.0f, i3));
            e2d e2dVar = new e2d(context);
            this.x1 = e2dVar;
            e2dVar.n = new dvb(this, b9);
            vtb vtbVar = this.w;
            if (b2 != 1 || b2 == 2) {
                if (b2 != 2) {
                    sc0 sc0Var = new sc0(this, context, W0());
                    this.E0 = sc0Var;
                    sc0Var.setWillNotDraw(false);
                    i4 = 2;
                    this.E0.setPadding(ol.M(12.0f), ol.M(12.0f), ol.M(12.0f), ol.M(12.0f) + (W0() ? ol.n : 0));
                    this.v0.addView(this.E0, tye.e(-1, 0, 81));
                    ewb ewbVar = new ewb(this, context);
                    this.B1 = ewbVar;
                    e5f.b(ewbVar, 0.033f, 1.2f);
                    m1(false);
                    this.B1.setOnClickListener(new View.OnClickListener(this) { // from class: cvb
                        public final /* synthetic */ nwb b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b11 = b;
                            nwb nwbVar = this.b;
                            switch (b11) {
                                case 0:
                                    nwbVar.P0(false);
                                    break;
                                case 1:
                                    nwbVar.Z0();
                                    break;
                                case 2:
                                    nwbVar.e.U(null, null);
                                    break;
                                case 3:
                                    nwbVar.O0(false);
                                    break;
                                default:
                                    nwbVar.O0(true);
                                    break;
                            }
                        }
                    });
                    if (this.L1 <= 0 || this.M1 || this.s0 != null) {
                        this.E0.addView(this.B1, tye.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    } else {
                        ewb ewbVar2 = new ewb(this, context);
                        this.C1 = ewbVar2;
                        e5f.b(ewbVar2, 0.033f, 1.2f);
                        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.L1));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
                        if (!getUserConfig().p()) {
                            spannableStringBuilder.append((CharSequence) "l ");
                            spannableStringBuilder.setSpan(new mo2(R.drawable.msg_mini_lock3), 0, 1, 33);
                        }
                        spannableStringBuilder.append((CharSequence) pf6.Z(2131754196, mhc.r(X1)));
                        this.C1.c(spannableStringBuilder);
                        try {
                            ewb ewbVar3 = this.C1;
                            ewbVar3.c(sx3.l(ewbVar3.a(), this.C1.a.g(), false));
                        } catch (Exception unused) {
                        }
                        this.C1.setOnClickListener(new View.OnClickListener(this) { // from class: cvb
                            public final /* synthetic */ nwb b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b11 = b10;
                                nwb nwbVar = this.b;
                                switch (b11) {
                                    case 0:
                                        nwbVar.P0(false);
                                        break;
                                    case 1:
                                        nwbVar.Z0();
                                        break;
                                    case 2:
                                        nwbVar.e.U(null, null);
                                        break;
                                    case 3:
                                        nwbVar.O0(false);
                                        break;
                                    default:
                                        nwbVar.O0(true);
                                        break;
                                }
                            }
                        });
                        this.E0.addView(this.B1, tye.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 58.0f));
                        this.E0.addView(this.C1, tye.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    }
                    if (this.O1) {
                        gp0 gp0Var = new gp0(this, (Activity) getContext());
                        this.S1 = gp0Var;
                        gp0Var.setPadding(ol.M(f), ol.M(f), ol.M(f), ol.M(f));
                        this.v0.addView(this.S1, tye.e(es7.y3, 76, 49));
                        lvb lvbVar = new lvb(getContext(), 3);
                        this.T1 = lvbVar;
                        lvbVar.c(this.p1);
                        this.T1.b();
                        lvb lvbVar2 = this.T1;
                        lvbVar2.h = new evb(this, b8);
                        this.S1.addView(lvbVar2);
                        fwb fwbVar3 = this.r1;
                        if (fwbVar3 != null) {
                            this.T1.setVisibility(fwbVar3.b() ? 0 : 8);
                            this.T1.setAlpha(this.r1.b() ? 1.0f : 0.0f);
                            this.T1.c(this.r1.b() ? this.p1 : 0.0f);
                        }
                    }
                } else {
                    i4 = 2;
                }
                Rect rect = new Rect();
                Drawable e2 = z00.e(context, R.drawable.sheet_shadow_round);
                this.r = e2;
                e2.getPadding(rect);
                Drawable drawable = this.r;
                int themedColor = getThemedColor(xtb.d6);
                this.s = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                dn9.p(new TextPaint(1), ol.M(14.0f));
                obj = this.D1;
                if (b2 != 1 || (obj instanceof o2d)) {
                    if ((obj instanceof o2d) || !"d".equals(((o2d) obj).a)) {
                        i5 = 3;
                        String[] strArr = new String[i5];
                        int[] iArr = new int[i5];
                        this.L0 = new r1d[i5];
                        if (i5 != 0) {
                            this.A0 = new FrameLayout(context);
                            if (b2 == 1 || (this.D1 instanceof o2d)) {
                                strArr[0] = pf6.L0(2131753730);
                                strArr[1] = pf6.L0(2131753727);
                                strArr[i4] = pf6.L0(2131753728);
                            } else {
                                strArr[0] = pf6.L0(2131753735);
                                strArr[1] = pf6.L0(2131753728);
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
                            mvb mvbVar = new mvb(this, context, (byte) 0);
                            this.F0 = mvbVar;
                            mvbVar.setWillNotDraw(false);
                            this.F0.setVisibility(this.d1 != 0 ? 0 : 4);
                            this.F0.setScaleX(this.d1 != 0 ? 1.0f : 0.1f);
                            this.F0.setScaleY(this.d1 != 0 ? 1.0f : 0.1f);
                            this.F0.setAlpha(this.d1 != 0 ? 1.0f : 0.0f);
                            this.F0.setTag(this.d1 != 0 ? Integer.valueOf(b3) : null);
                            this.A0.addView(this.F0, tye.e(48, 48, 17));
                            this.F0.setOnClickListener(new nvb(this, (byte) 0));
                            ImageView imageView = new ImageView(context);
                            this.H0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.H0.setImageResource(R.drawable.bg_rotate_large);
                            this.F0.addView(this.H0, tye.e(-2, -2, 17));
                        } else {
                            b3 = 1;
                            i6 = 0;
                        }
                        i7 = 0;
                        while (true) {
                            ovbVar = this.a;
                            if (i7 >= i5) {
                                break;
                            }
                            this.L0[i7] = new r1d(context, ((b2 == b3 || (this.D1 instanceof o2d)) && i7 == 0) ? false : true, this.z0, ovbVar);
                            this.L0[i7].setBackgroundColor(this.b1);
                            r1d r1dVar = this.L0[i7];
                            String str = strArr[i7];
                            int i13 = iArr[i7];
                            r1dVar.f = str;
                            r1dVar.h = i13;
                            r1dVar.n = i6;
                            int i14 = 1;
                            if (b2 != 1) {
                                if (this.D1 instanceof o2d) {
                                    i14 = 1;
                                } else {
                                    r1dVar.a(i7 == 0 ? this.H1 : this.G1, false);
                                    int M = ol.M(56.0f) + i6;
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, -2);
                                    layoutParams.gravity = 17;
                                    if (i5 != 3) {
                                        if (i7 == 0 || i7 == 2) {
                                            layoutParams.leftMargin = ol.M(10.0f) + (M / 2);
                                        } else {
                                            layoutParams.rightMargin = ol.M(10.0f) + (M / 2);
                                        }
                                    } else if (i7 == 1) {
                                        layoutParams.leftMargin = ol.M(10.0f) + (M / 2);
                                    } else {
                                        layoutParams.rightMargin = ol.M(10.0f) + (M / 2);
                                    }
                                    this.A0.addView(this.L0[i7], layoutParams);
                                    final r1d r1dVar2 = this.L0[i7];
                                    final byte b12 = 0;
                                    r1dVar2.setOnClickListener(new View.OnClickListener(this) { // from class: fvb
                                        public final /* synthetic */ nwb b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b13 = b12;
                                            r1d r1dVar3 = r1dVar2;
                                            int i15 = i7;
                                            nwb nwbVar = this.b;
                                            switch (b13) {
                                                case 0:
                                                    byte b14 = nwbVar.b;
                                                    FrameLayout[] frameLayoutArr = nwbVar.N0;
                                                    if (nwbVar.A0.getAlpha() == 1.0f && nwbVar.t1 == null) {
                                                        if ((b14 != 1 && !(nwbVar.D1 instanceof o2d)) || i15 != 2) {
                                                            if (i15 != 1 || (b14 != 1 && !(nwbVar.D1 instanceof o2d))) {
                                                                if (!(nwbVar.D1 instanceof o2d)) {
                                                                    if (b14 != 1) {
                                                                        r1dVar3.a(!r1dVar3.s, true);
                                                                        boolean z5 = r1dVar3.s;
                                                                        if (i15 != 0) {
                                                                            nwbVar.G1 = z5;
                                                                            nwbVar.x1.b(z5);
                                                                            nwbVar.N0();
                                                                            break;
                                                                        } else {
                                                                            nwbVar.H1 = z5;
                                                                            if (z5) {
                                                                                nwbVar.z0.getImageReceiver().V0 = true;
                                                                            }
                                                                            nwbVar.n1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    nwbVar.k1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (nwbVar.L0[1].s) {
                                                                    nwbVar.a1 = nwbVar.Y0;
                                                                    nwbVar.z0.setImageDrawable(null);
                                                                    nwbVar.Y0 = null;
                                                                    nwbVar.G1 = false;
                                                                    nwbVar.o1();
                                                                    nwbVar.N0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b14 == 1) {
                                                                            nwbVar.k1(0, true, true);
                                                                        } else {
                                                                            nwbVar.k1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    nwbVar.e1(nwbVar.a1 != null ? -1 : 0);
                                                                    if (b14 == 1) {
                                                                        nwbVar.k1(1, true, true);
                                                                    } else {
                                                                        nwbVar.k1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                nwbVar.L0[1].a(nwbVar.Y0 != null, true);
                                                                nwbVar.s1();
                                                                nwbVar.R0.m1();
                                                                nwbVar.q1();
                                                                break;
                                                            }
                                                        } else {
                                                            r1dVar3.a(!r1dVar3.s, true);
                                                            boolean z6 = r1dVar3.s;
                                                            nwbVar.G1 = z6;
                                                            nwbVar.x1.b(z6);
                                                            nwbVar.N0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (nwbVar.B0.getAlpha() == 1.0f && i15 == 0) {
                                                        r1dVar3.a(!r1dVar3.s, true);
                                                        nwbVar.w.i = r1dVar3.s;
                                                        xtb.r1(true, true);
                                                        nwbVar.w0.m1();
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
                                r1dVar.a((this.Y0 == null && (vtbVar == null || TextUtils.isEmpty(vtbVar.o))) ? false : true, false);
                            } else if (i7 == i4) {
                                r1dVar.a(this.G1, false);
                            }
                            int M2 = ol.M(56.0f) + i6;
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(M2, -2);
                            layoutParams2.gravity = 17;
                            if (i5 != 3) {
                            }
                            this.A0.addView(this.L0[i7], layoutParams2);
                            final r1d r1dVar22 = this.L0[i7];
                            final byte b122 = 0;
                            r1dVar22.setOnClickListener(new View.OnClickListener(this) { // from class: fvb
                                public final /* synthetic */ nwb b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b13 = b122;
                                    r1d r1dVar3 = r1dVar22;
                                    int i15 = i7;
                                    nwb nwbVar = this.b;
                                    switch (b13) {
                                        case 0:
                                            byte b14 = nwbVar.b;
                                            FrameLayout[] frameLayoutArr = nwbVar.N0;
                                            if (nwbVar.A0.getAlpha() == 1.0f && nwbVar.t1 == null) {
                                                if ((b14 != 1 && !(nwbVar.D1 instanceof o2d)) || i15 != 2) {
                                                    if (i15 != 1 || (b14 != 1 && !(nwbVar.D1 instanceof o2d))) {
                                                        if (!(nwbVar.D1 instanceof o2d)) {
                                                            if (b14 != 1) {
                                                                r1dVar3.a(!r1dVar3.s, true);
                                                                boolean z5 = r1dVar3.s;
                                                                if (i15 != 0) {
                                                                    nwbVar.G1 = z5;
                                                                    nwbVar.x1.b(z5);
                                                                    nwbVar.N0();
                                                                    break;
                                                                } else {
                                                                    nwbVar.H1 = z5;
                                                                    if (z5) {
                                                                        nwbVar.z0.getImageReceiver().V0 = true;
                                                                    }
                                                                    nwbVar.n1();
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            nwbVar.k1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                            break;
                                                        }
                                                    } else {
                                                        if (nwbVar.L0[1].s) {
                                                            nwbVar.a1 = nwbVar.Y0;
                                                            nwbVar.z0.setImageDrawable(null);
                                                            nwbVar.Y0 = null;
                                                            nwbVar.G1 = false;
                                                            nwbVar.o1();
                                                            nwbVar.N0();
                                                            if (frameLayoutArr[1].getVisibility() == 0) {
                                                                if (b14 == 1) {
                                                                    nwbVar.k1(0, true, true);
                                                                } else {
                                                                    nwbVar.k1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                                }
                                                            }
                                                        } else {
                                                            nwbVar.e1(nwbVar.a1 != null ? -1 : 0);
                                                            if (b14 == 1) {
                                                                nwbVar.k1(1, true, true);
                                                            } else {
                                                                nwbVar.k1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                            }
                                                        }
                                                        nwbVar.L0[1].a(nwbVar.Y0 != null, true);
                                                        nwbVar.s1();
                                                        nwbVar.R0.m1();
                                                        nwbVar.q1();
                                                        break;
                                                    }
                                                } else {
                                                    r1dVar3.a(!r1dVar3.s, true);
                                                    boolean z6 = r1dVar3.s;
                                                    nwbVar.G1 = z6;
                                                    nwbVar.x1.b(z6);
                                                    nwbVar.N0();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (nwbVar.B0.getAlpha() == 1.0f && i15 == 0) {
                                                r1dVar3.a(!r1dVar3.s, true);
                                                nwbVar.w.i = r1dVar3.s;
                                                xtb.r1(true, true);
                                                nwbVar.w0.m1();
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
                            this.M0 = new r1d[2];
                            this.B0 = new FrameLayout(context);
                            String[] strArr2 = {pf6.L0(2131753737), pf6.L0(2131753730)};
                            int i15 = 0;
                            int i16 = 0;
                            for (int i17 = 2; i15 < i17; i17 = 2) {
                                int ceil2 = (int) Math.ceil(r10.measureText(strArr2[i15]));
                                iArr2[i15] = ceil2;
                                i16 = Math.max(i16, ceil2);
                                i15++;
                            }
                            if (vtbVar != null) {
                                mvb mvbVar2 = new mvb(this, context, (byte) 1);
                                this.G0 = mvbVar2;
                                mvbVar2.setWillNotDraw(false);
                                this.G0.setVisibility(vtbVar.f != 0 ? 0 : 4);
                                this.G0.setScaleX(vtbVar.f != 0 ? 1.0f : 0.1f);
                                this.G0.setScaleY(vtbVar.f != 0 ? 1.0f : 0.1f);
                                this.G0.setAlpha(vtbVar.f != 0 ? 1.0f : 0.0f);
                                this.B0.addView(this.G0, tye.e(48, 48, 17));
                                this.G0.setOnClickListener(new nvb(this, (byte) 1));
                                ImageView imageView2 = new ImageView(context);
                                this.I0 = imageView2;
                                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                                this.I0.setImageResource(R.drawable.bg_rotate_large);
                                this.G0.addView(this.I0, tye.e(-2, -2, 17));
                                final int i18 = 0;
                                while (i18 < 2) {
                                    this.M0[i18] = new r1d(context, i18 == 0, this.z0, ovbVar);
                                    r1d r1dVar3 = this.M0[i18];
                                    String str2 = strArr2[i18];
                                    int i19 = iArr2[i18];
                                    r1dVar3.f = str2;
                                    r1dVar3.h = i19;
                                    r1dVar3.n = i16;
                                    if (i18 == 0) {
                                        r1dVar3.a(vtbVar.i, false);
                                    }
                                    int M3 = ol.M(56.0f) + i16;
                                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(M3, -2);
                                    layoutParams3.gravity = 17;
                                    if (i18 == 1) {
                                        layoutParams3.leftMargin = ol.M(10.0f) + (M3 / 2);
                                    } else {
                                        layoutParams3.rightMargin = ol.M(10.0f) + (M3 / 2);
                                    }
                                    this.B0.addView(this.M0[i18], layoutParams3);
                                    final r1d r1dVar4 = this.M0[i18];
                                    final byte b13 = 1;
                                    r1dVar4.setOnClickListener(new View.OnClickListener(this) { // from class: fvb
                                        public final /* synthetic */ nwb b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b132 = b13;
                                            r1d r1dVar32 = r1dVar4;
                                            int i152 = i18;
                                            nwb nwbVar = this.b;
                                            switch (b132) {
                                                case 0:
                                                    byte b14 = nwbVar.b;
                                                    FrameLayout[] frameLayoutArr = nwbVar.N0;
                                                    if (nwbVar.A0.getAlpha() == 1.0f && nwbVar.t1 == null) {
                                                        if ((b14 != 1 && !(nwbVar.D1 instanceof o2d)) || i152 != 2) {
                                                            if (i152 != 1 || (b14 != 1 && !(nwbVar.D1 instanceof o2d))) {
                                                                if (!(nwbVar.D1 instanceof o2d)) {
                                                                    if (b14 != 1) {
                                                                        r1dVar32.a(!r1dVar32.s, true);
                                                                        boolean z5 = r1dVar32.s;
                                                                        if (i152 != 0) {
                                                                            nwbVar.G1 = z5;
                                                                            nwbVar.x1.b(z5);
                                                                            nwbVar.N0();
                                                                            break;
                                                                        } else {
                                                                            nwbVar.H1 = z5;
                                                                            if (z5) {
                                                                                nwbVar.z0.getImageReceiver().V0 = true;
                                                                            }
                                                                            nwbVar.n1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    nwbVar.k1(i152, frameLayoutArr[i152].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (nwbVar.L0[1].s) {
                                                                    nwbVar.a1 = nwbVar.Y0;
                                                                    nwbVar.z0.setImageDrawable(null);
                                                                    nwbVar.Y0 = null;
                                                                    nwbVar.G1 = false;
                                                                    nwbVar.o1();
                                                                    nwbVar.N0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b14 == 1) {
                                                                            nwbVar.k1(0, true, true);
                                                                        } else {
                                                                            nwbVar.k1(i152, frameLayoutArr[i152].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    nwbVar.e1(nwbVar.a1 != null ? -1 : 0);
                                                                    if (b14 == 1) {
                                                                        nwbVar.k1(1, true, true);
                                                                    } else {
                                                                        nwbVar.k1(i152, frameLayoutArr[i152].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                nwbVar.L0[1].a(nwbVar.Y0 != null, true);
                                                                nwbVar.s1();
                                                                nwbVar.R0.m1();
                                                                nwbVar.q1();
                                                                break;
                                                            }
                                                        } else {
                                                            r1dVar32.a(!r1dVar32.s, true);
                                                            boolean z6 = r1dVar32.s;
                                                            nwbVar.G1 = z6;
                                                            nwbVar.x1.b(z6);
                                                            nwbVar.N0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (nwbVar.B0.getAlpha() == 1.0f && i152 == 0) {
                                                        r1dVar32.a(!r1dVar32.s, true);
                                                        nwbVar.w.i = r1dVar32.s;
                                                        xtb.r1(true, true);
                                                        nwbVar.w0.m1();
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
                        if (b2 != b4 || (this.D1 instanceof o2d)) {
                            this.H1 = false;
                            i8 = 0;
                            while (i8 < 2) {
                                pvb pvbVar = new pvb(this, context, i8, rect);
                                ViewGroup[] viewGroupArr = this.N0;
                                viewGroupArr[i8] = pvbVar;
                                if (i8 == 1 || b2 == 2) {
                                    pvbVar.setVisibility(4);
                                }
                                viewGroupArr[i8].setWillNotDraw(false);
                                int i20 = es7.v4;
                                int i21 = es7.m5;
                                if (b2 == 2) {
                                    if (i8 == 0) {
                                        i21 = 321;
                                    }
                                    e = tye.e(-1, i21, 83);
                                } else {
                                    if (i8 == 0) {
                                        i21 = 273;
                                    }
                                    e = tye.e(-1, i21, 83);
                                }
                                if (i8 == 0) {
                                    if (b2 == 2) {
                                        i20 = 321;
                                    }
                                    f2 = i20;
                                } else {
                                    f2 = 316.0f;
                                }
                                e.height = ol.M(f2);
                                if (W0()) {
                                    e.height += ol.n;
                                }
                                if (i8 == 0) {
                                    Drawable drawable2 = this.r;
                                    Rect rect2 = ol.Q;
                                    drawable2.getPadding(rect2);
                                    e.height = ol.M(12.0f) + rect2.top + e.height;
                                }
                                viewGroupArr[i8].setPadding(0, i8 == 0 ? ol.M(12.0f) + rect.top : 0, 0, W0() ? ol.n : 0);
                                this.v0.addView(viewGroupArr[i8], e);
                                if (i8 == 1 || b2 == 2) {
                                    qvb qvbVar = new qvb(this, context, (byte) 0);
                                    ViewGroup[] viewGroupArr2 = this.Q0;
                                    viewGroupArr2[i8] = qvbVar;
                                    qvbVar.setWillNotDraw(false);
                                    viewGroupArr2[i8].setPadding(0, ol.M(3.0f), 0, 0);
                                    viewGroupArr2[i8].setClickable(true);
                                    f3 = 21.0f;
                                    viewGroupArr[i8].addView(viewGroupArr2[i8], tye.e(-1, 51, 80));
                                    TextView textView3 = new TextView(context);
                                    TextView[] textViewArr = this.O0;
                                    textViewArr[i8] = textView3;
                                    textView3.setTextSize(1, 15.0f);
                                    textViewArr[i8].setTypeface(ol.o());
                                    TextView textView4 = textViewArr[i8];
                                    int i22 = xtb.sf;
                                    vub.X(textView4, i22, getResourceProvider());
                                    textViewArr[i8].setText(pf6.L0(2131752562));
                                    textViewArr[i8].setGravity(17);
                                    textViewArr[i8].setPadding(ol.M(21.0f), 0, ol.M(21.0f), 0);
                                    TextView textView5 = textViewArr[i8];
                                    int i23 = xtb.i6;
                                    wtbVar = wtbVar2;
                                    vub.R(textView5, xtb.e0(getThemedColor(i23), 0), null, vub.M(i23), getResourceProvider());
                                    viewGroupArr2[i8].addView(textViewArr[i8], tye.e(-2, -1, 51));
                                    final byte b14 = 0;
                                    textViewArr[i8].setOnClickListener(new View.OnClickListener(this) { // from class: ivb
                                        public final /* synthetic */ nwb b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b15 = b14;
                                            int i24 = i8;
                                            nwb nwbVar = this.b;
                                            switch (b15) {
                                                case 0:
                                                    if (nwbVar.t1 == null) {
                                                        if (i24 == 0) {
                                                            nwbVar.j1 = nwbVar.k1;
                                                            nwbVar.f1(nwbVar.i1, 3, true);
                                                            nwbVar.f1(nwbVar.h1, 2, true);
                                                            nwbVar.f1(nwbVar.g1, 1, true);
                                                            nwbVar.f1(nwbVar.c1, 0, true);
                                                        } else {
                                                            TLRPC.TL_wallPaper tL_wallPaper2 = nwbVar.Z0;
                                                            nwbVar.Y0 = tL_wallPaper2;
                                                            dwb dwbVar2 = nwbVar.z0;
                                                            if (tL_wallPaper2 == null) {
                                                                dwbVar2.setImageDrawable(null);
                                                            } else {
                                                                dr5 b16 = dr5.b(tL_wallPaper2.document);
                                                                String str3 = nwbVar.I1;
                                                                TLRPC.TL_wallPaper tL_wallPaper3 = nwbVar.Y0;
                                                                dwbVar2.i(1, tL_wallPaper3.document.size, b16, null, tL_wallPaper3, str3, null, "jpg");
                                                            }
                                                            nwbVar.L0[1].a(nwbVar.Y0 != null, false);
                                                            float f4 = nwbVar.o1;
                                                            nwbVar.n1 = f4;
                                                            nwbVar.V0.setProgress(f4);
                                                            nwbVar.z0.getImageReceiver().setAlpha(nwbVar.n1);
                                                            nwbVar.o1();
                                                            nwbVar.s1();
                                                        }
                                                        if (nwbVar.b != 2) {
                                                            if (nwbVar.Y0 == null) {
                                                                if (nwbVar.G1) {
                                                                    nwbVar.G1 = false;
                                                                    nwbVar.L0[0].a(false, true);
                                                                    nwbVar.N0();
                                                                }
                                                                nwbVar.q1();
                                                            }
                                                            nwbVar.k1(0, true, true);
                                                            break;
                                                        } else {
                                                            nwbVar.k1(i24, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (nwbVar.t1 == null) {
                                                        if (nwbVar.b != 2) {
                                                            nwbVar.k1(0, true, true);
                                                            break;
                                                        } else {
                                                            nwbVar.k1(i24, false, true);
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
                                    textViewArr2[i8].setTypeface(ol.o());
                                    vub.X(textViewArr2[i8], i22, getResourceProvider());
                                    textViewArr2[i8].setText(pf6.L0(2131754201));
                                    textViewArr2[i8].setGravity(17);
                                    textViewArr2[i8].setPadding(ol.M(21.0f), 0, ol.M(21.0f), 0);
                                    vub.R(textViewArr2[i8], xtb.e0(getThemedColor(i23), 0), null, vub.M(i23), getResourceProvider());
                                    viewGroupArr2[i8].addView(textViewArr2[i8], tye.e(-2, -1, 53));
                                    TextView textView7 = textViewArr2[i8];
                                    r14 = 1;
                                    final char c = 1 == true ? 1 : 0;
                                    textView7.setOnClickListener(new View.OnClickListener(this) { // from class: ivb
                                        public final /* synthetic */ nwb b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b15 = c;
                                            int i24 = i8;
                                            nwb nwbVar = this.b;
                                            switch (b15) {
                                                case 0:
                                                    if (nwbVar.t1 == null) {
                                                        if (i24 == 0) {
                                                            nwbVar.j1 = nwbVar.k1;
                                                            nwbVar.f1(nwbVar.i1, 3, true);
                                                            nwbVar.f1(nwbVar.h1, 2, true);
                                                            nwbVar.f1(nwbVar.g1, 1, true);
                                                            nwbVar.f1(nwbVar.c1, 0, true);
                                                        } else {
                                                            TLRPC.TL_wallPaper tL_wallPaper2 = nwbVar.Z0;
                                                            nwbVar.Y0 = tL_wallPaper2;
                                                            dwb dwbVar2 = nwbVar.z0;
                                                            if (tL_wallPaper2 == null) {
                                                                dwbVar2.setImageDrawable(null);
                                                            } else {
                                                                dr5 b16 = dr5.b(tL_wallPaper2.document);
                                                                String str3 = nwbVar.I1;
                                                                TLRPC.TL_wallPaper tL_wallPaper3 = nwbVar.Y0;
                                                                dwbVar2.i(1, tL_wallPaper3.document.size, b16, null, tL_wallPaper3, str3, null, "jpg");
                                                            }
                                                            nwbVar.L0[1].a(nwbVar.Y0 != null, false);
                                                            float f4 = nwbVar.o1;
                                                            nwbVar.n1 = f4;
                                                            nwbVar.V0.setProgress(f4);
                                                            nwbVar.z0.getImageReceiver().setAlpha(nwbVar.n1);
                                                            nwbVar.o1();
                                                            nwbVar.s1();
                                                        }
                                                        if (nwbVar.b != 2) {
                                                            if (nwbVar.Y0 == null) {
                                                                if (nwbVar.G1) {
                                                                    nwbVar.G1 = false;
                                                                    nwbVar.L0[0].a(false, true);
                                                                    nwbVar.N0();
                                                                }
                                                                nwbVar.q1();
                                                            }
                                                            nwbVar.k1(0, true, true);
                                                            break;
                                                        } else {
                                                            nwbVar.k1(i24, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (nwbVar.t1 == null) {
                                                        if (nwbVar.b != 2) {
                                                            nwbVar.k1(0, true, true);
                                                            break;
                                                        } else {
                                                            nwbVar.k1(i24, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                } else {
                                    wtbVar = wtbVar2;
                                    r14 = 1;
                                    f3 = 21.0f;
                                }
                                if (i8 == r14) {
                                    TextView textView8 = new TextView(context);
                                    this.g2 = textView8;
                                    textView8.setLines(r14);
                                    this.g2.setSingleLine(r14);
                                    this.g2.setText(pf6.L0(2131753734));
                                    vub.X(this.g2, xtb.G6, getResourceProvider());
                                    this.g2.setTextSize(r14, 20.0f);
                                    this.g2.setTypeface(ol.o());
                                    this.g2.setPadding(ol.M(f3), ol.M(6.0f), ol.M(f3), ol.M(8.0f));
                                    this.g2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                                    this.g2.setGravity(16);
                                    viewGroupArr[i8].addView(this.g2, tye.d(-1, 48.0f, 51, 0.0f, 21.0f, 0.0f, 0.0f));
                                    nub nubVar = new nub(context);
                                    this.R0 = nubVar;
                                    v86 v86Var = new v86(0, false);
                                    this.T0 = v86Var;
                                    nubVar.setLayoutManager(v86Var);
                                    nub nubVar2 = this.R0;
                                    lwb lwbVar = new lwb(this, context);
                                    this.S0 = lwbVar;
                                    nubVar2.setAdapter(lwbVar);
                                    this.R0.i(new bs1((byte) 15));
                                    viewGroupArr[i8].addView(this.R0, tye.d(-1, 100.0f, 51, 0.0f, 76.0f, 0.0f, 0.0f));
                                    this.R0.setOnItemClickListener(new d99(this, (byte) 22));
                                    gj5 gj5Var = new gj5(context);
                                    this.U0 = gj5Var;
                                    gj5Var.setText(pf6.L0(2131753729));
                                    viewGroupArr[i8].addView(this.U0, tye.d(-1, -2.0f, 51, 0.0f, 175.0f, 0.0f, 0.0f));
                                    zz0 zz0Var = new zz0(context, (ovb) getResourceProvider());
                                    this.V0 = zz0Var;
                                    zz0Var.setProgress(this.n1);
                                    this.V0.setReportChanges(true);
                                    this.V0.setDelegate(new yt8(this, (byte) 23));
                                    viewGroupArr[i8].addView(this.V0, tye.d(-1, 38.0f, 51, 5.0f, 211.0f, 5.0f, 0.0f));
                                } else {
                                    p pVar = new p(context, this.i0, new rvb(this));
                                    this.X = pVar;
                                    pVar.setResourcesProvider(getResourceProvider());
                                    if (b2 == 1) {
                                        viewGroupArr[i8].addView(this.X, tye.e(-1, -1, 1));
                                        boolean o = wtbVar.o();
                                        p pVar2 = this.X;
                                        if (o) {
                                            pVar2.setMinBrightness(0.2f);
                                        } else {
                                            pVar2.setMinBrightness(0.05f);
                                            this.X.setMaxBrightness(0.8f);
                                        }
                                        if (vtbVar != null) {
                                            int i24 = vtbVar.d != 0 ? 2 : 1;
                                            p pVar3 = this.X;
                                            V0(1);
                                            pVar3.f(1, 2, i24, false);
                                            this.X.e(vtbVar.c, 0);
                                            int i25 = vtbVar.d;
                                            if (i25 != 0) {
                                                this.X.e(i25, 1);
                                            }
                                        }
                                    } else {
                                        viewGroupArr[i8].addView(this.X, tye.d(-1, -1.0f, 1, 0.0f, 0.0f, 0.0f, 48.0f));
                                    }
                                }
                                i8++;
                                wtbVar2 = wtbVar;
                            }
                        }
                        o1();
                        if (!this.z0.getImageReceiver().B()) {
                            this.v0.setBackgroundColor(-16777216);
                        }
                        b5 = 1;
                        if (b2 != 1 && !(this.D1 instanceof o2d)) {
                            this.z0.getImageReceiver().B0 = true;
                        }
                    }
                    i5 = 0;
                    String[] strArr3 = new String[i5];
                    int[] iArr3 = new int[i5];
                    this.L0 = new r1d[i5];
                    if (i5 != 0) {
                    }
                    i7 = 0;
                    while (true) {
                        ovbVar = this.a;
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
                    if (!(obj instanceof p2d) || !"t".equals(((p2d) obj).a)) {
                        i5 = i4;
                        String[] strArr32 = new String[i5];
                        int[] iArr32 = new int[i5];
                        this.L0 = new r1d[i5];
                        if (i5 != 0) {
                        }
                        i7 = 0;
                        while (true) {
                            ovbVar = this.a;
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
                    this.L0 = new r1d[i5];
                    if (i5 != 0) {
                    }
                    i7 = 0;
                    while (true) {
                        ovbVar = this.a;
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
            qvb qvbVar2 = new qvb(this, context, b5);
            this.m0 = qvbVar2;
            qvbVar2.setWillNotDraw(false);
            qvb qvbVar3 = this.m0;
            this.fragmentView = qvbVar3;
            ViewTreeObserver viewTreeObserver = qvbVar3.getViewTreeObserver();
            d85 d85Var = new d85(this, (byte) 3);
            this.S = d85Var;
            viewTreeObserver.addOnGlobalLayoutListener(d85Var);
            goc gocVar = new goc(context);
            this.l0 = gocVar;
            gocVar.b(new xv(this, (byte) 5));
            this.l0.setAdapter(new bf5(this, (byte) 4));
            ol.x3(this.l0, getThemedColor(xtb.s8));
            this.m0.addView(this.l0, tye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b2 != 0 ? 48.0f : 0.0f));
            UndoView undoView = new UndoView(this, context);
            this.n0 = undoView;
            undoView.setAdditionalTranslationY(ol.M(51.0f));
            this.m0.addView(this.n0, tye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            if (b2 != 0) {
                View view = new View(context);
                vub.h(xtb.V5, getResourceProvider(), view);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, 1, 83);
                layoutParams4.bottomMargin = ol.M(48.0f);
                this.m0.addView(view, layoutParams4);
                FrameLayout frameLayout = new FrameLayout(context);
                this.d0 = frameLayout;
                boolean z5 = this.d;
                if (z5) {
                    int i26 = xtb.d6;
                    frameLayout.setBackgroundColor(z5 ? xtb.D0(i26) : getThemedColor(i26));
                } else {
                    vub.h(xtb.d6, getResourceProvider(), frameLayout);
                }
                this.m0.addView(this.d0, tye.e(-1, 48, 83));
                y81 y81Var = new y81(this, context);
                this.c0 = y81Var;
                this.d0.addView(y81Var, tye.e(22, 8, 17));
                TextView textView9 = new TextView(context);
                this.f0 = textView9;
                textView9.setTextSize(1, 14.0f);
                TextView textView10 = this.f0;
                if (z5) {
                    i9 = xtb.sf;
                    textView10.setTextColor(z5 ? xtb.D0(i9) : getThemedColor(i9));
                } else {
                    i9 = xtb.sf;
                    vub.X(textView10, i9, getResourceProvider());
                }
                this.f0.setGravity(17);
                this.f0.setBackgroundDrawable(xtb.e0(251658240, 0));
                this.f0.setPadding(ol.M(29.0f), 0, ol.M(29.0f), 0);
                this.f0.setText(pf6.L0(2131752562));
                this.f0.setTypeface(ol.o());
                this.d0.addView(this.f0, tye.e(-2, -1, 51));
                final byte b15 = 0;
                this.f0.setOnClickListener(new View.OnClickListener(this) { // from class: cvb
                    public final /* synthetic */ nwb b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b112 = b15;
                        nwb nwbVar = this.b;
                        switch (b112) {
                            case 0:
                                nwbVar.P0(false);
                                break;
                            case 1:
                                nwbVar.Z0();
                                break;
                            case 2:
                                nwbVar.e.U(null, null);
                                break;
                            case 3:
                                nwbVar.O0(false);
                                break;
                            default:
                                nwbVar.O0(true);
                                break;
                        }
                    }
                });
                TextView textView11 = new TextView(context);
                this.e0 = textView11;
                textView11.setTextSize(1, 14.0f);
                TextView textView12 = this.e0;
                if (z5) {
                    textView12.setTextColor(z5 ? xtb.D0(i9) : getThemedColor(i9));
                } else {
                    vub.X(textView12, i9, getResourceProvider());
                }
                this.e0.setGravity(17);
                this.e0.setBackgroundDrawable(xtb.e0(251658240, 0));
                this.e0.setPadding(ol.M(29.0f), 0, ol.M(29.0f), 0);
                this.e0.setText(pf6.L0(2131754201));
                this.e0.setTypeface(ol.o());
                this.d0.addView(this.e0, tye.e(-2, -1, 53));
                b6 = 1;
                this.e0.setOnClickListener(new View.OnClickListener(this) { // from class: cvb
                    public final /* synthetic */ nwb b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b112 = b6;
                        nwb nwbVar = this.b;
                        switch (b112) {
                            case 0:
                                nwbVar.P0(false);
                                break;
                            case 1:
                                nwbVar.Z0();
                                break;
                            case 2:
                                nwbVar.e.U(null, null);
                                break;
                            case 3:
                                nwbVar.O0(false);
                                break;
                            default:
                                nwbVar.O0(true);
                                break;
                        }
                    }
                });
            } else {
                b6 = 1;
            }
            if (b2 == b6 && !xtb.a1() && vtbVar != null && vtbVar.j != 4294967296L) {
                c1();
            }
            this.k0 = U0();
            g1(true);
            r1(false);
            this.c = new Scroller(getContext());
            ro5Var2 = this.parentLayout;
            if (ro5Var2 != null && ro5Var2.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().H(getThemedColor(xtb.h5));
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
        ro5Var = this.parentLayout;
        if (ro5Var != null) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.o0 = new FrameLayout(context);
        b = 3;
        if (this.O1) {
            ol.e3(new bvb(this, b), 2000L);
        }
        this.actionBar.w().a(0, R.drawable.outline_header_search).M().K(new zvb()).setSearchFieldHint(pf6.L0(2131745551));
        this.actionBar.setBackButtonDrawable(new f67());
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle(pf6.L0(2131743811));
        beb bebVar2 = new beb(b, context, this);
        this.o0 = bebVar2;
        vub.h(xtb.d6, getResourceProvider(), bebVar2);
        this.o0.addView(this.actionBar, tye.c(-2.0f, -1));
        mc9 mc9Var3 = new mc9(context);
        this.p0 = mc9Var3;
        mc9Var3.setVerticalScrollBarEnabled(true);
        this.p0.setItemAnimator(null);
        this.p0.setLayoutAnimation(null);
        this.p0.setLayoutManager(new v86(1, false));
        final byte b92 = 2;
        this.p0.setVerticalScrollbarPosition(!pf6.a0 ? 1 : 2);
        mc9 mc9Var22 = this.p0;
        b2 = this.b;
        mc9Var22.setPadding(0, 0, 0, ol.M(b2 == 0 ? 12.0f : 0.0f));
        this.p0.setOnItemClickListener(new m5(b8));
        this.o0.addView(this.p0, tye.e(-1, -1, 51));
        rs4 rs4Var2 = new rs4(context, this.resourceProvider);
        this.r0 = rs4Var2;
        rs4Var2.setImageResource(R.drawable.floating_pencil);
        this.o0.addView(this.r0, rs4.b());
        p30 p30Var2 = new p30(context);
        this.q0 = p30Var2;
        this.p0.setAdapter(p30Var2);
        this.v0 = new k7(b, context, this);
        this.x0 = new jwb(this, context);
        this.u0 = createActionBar(context);
        if (ol.P1()) {
        }
        this.u0.setBackButtonDrawable(new de0(false));
        this.u0.setActionBarMenuOnItemClick(new cwb(this));
        i = 0;
        while (true) {
            dwbVarArr = this.y0;
            if (i < 2) {
            }
            dwbVarArr[i] = new dwb(this, (Activity) getContext());
            this.v0.addView(dwbVarArr[i], tye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
            i++;
        }
        dwb dwbVar2 = dwbVarArr[0];
        this.z0 = dwbVar2;
        dwbVar2.setVisibility(0);
        dwbVarArr[1].setVisibility(8);
        if (b2 == 2) {
        }
        z2 = this.x0.e;
        wtb wtbVar22 = this.g0;
        final byte b102 = 4;
        if (!z2) {
        }
        this.w0 = new jvb(this, context);
        kvb kvbVar2 = new kvb(this);
        kvbVar2.C = false;
        this.w0.setItemAnimator(kvbVar2);
        this.w0.setVerticalScrollBarEnabled(true);
        this.w0.setOverScrollMode(2);
        jvb jvbVar3 = this.w0;
        if (b2 != 2) {
        }
        this.w0.setClipToPadding(false);
        this.w0.setLayoutManager(new v86(1, true));
        this.w0.setVerticalScrollbarPosition(!pf6.a0 ? 1 : 2);
        k7 k7Var2 = this.v0;
        jvb jvbVar22 = this.w0;
        if (b2 != 1) {
        }
        this.w0.setOnScrollListener(new q6b(this, b));
        this.v0.addView(this.u0, tye.c(-2.0f, i3));
        e2d e2dVar2 = new e2d(context);
        this.x1 = e2dVar2;
        e2dVar2.n = new dvb(this, b92);
        vtb vtbVar2 = this.w;
        if (b2 != 1) {
        }
        if (b2 != 2) {
        }
        Rect rect3 = new Rect();
        Drawable e22 = z00.e(context, R.drawable.sheet_shadow_round);
        this.r = e22;
        e22.getPadding(rect3);
        Drawable drawable3 = this.r;
        int themedColor2 = getThemedColor(xtb.d6);
        this.s = themedColor2;
        drawable3.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
        dn9.p(new TextPaint(1), ol.M(14.0f));
        obj = this.D1;
        if (b2 != 1) {
        }
        if (obj instanceof o2d) {
        }
        i5 = 3;
        String[] strArr3222 = new String[i5];
        int[] iArr3222 = new int[i5];
        this.L0 = new r1d[i5];
        if (i5 != 0) {
        }
        i7 = 0;
        while (true) {
            ovbVar = this.a;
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
        qvb qvbVar22 = new qvb(this, context, b5);
        this.m0 = qvbVar22;
        qvbVar22.setWillNotDraw(false);
        qvb qvbVar32 = this.m0;
        this.fragmentView = qvbVar32;
        ViewTreeObserver viewTreeObserver2 = qvbVar32.getViewTreeObserver();
        d85 d85Var2 = new d85(this, (byte) 3);
        this.S = d85Var2;
        viewTreeObserver2.addOnGlobalLayoutListener(d85Var2);
        goc gocVar2 = new goc(context);
        this.l0 = gocVar2;
        gocVar2.b(new xv(this, (byte) 5));
        this.l0.setAdapter(new bf5(this, (byte) 4));
        ol.x3(this.l0, getThemedColor(xtb.s8));
        this.m0.addView(this.l0, tye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b2 != 0 ? 48.0f : 0.0f));
        UndoView undoView2 = new UndoView(this, context);
        this.n0 = undoView2;
        undoView2.setAdditionalTranslationY(ol.M(51.0f));
        this.m0.addView(this.n0, tye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        if (b2 != 0) {
        }
        if (b2 == b6) {
            c1();
        }
        this.k0 = U0();
        g1(true);
        r1(false);
        this.c = new Scroller(getContext());
        ro5Var2 = this.parentLayout;
        if (ro5Var2 != null) {
            this.parentLayout.getBottomSheet().H(getThemedColor(xtb.h5));
            if (b2 == 2) {
                this.parentLayout.getBottomSheet().t0(-16777216);
            }
        }
        return this.fragmentView;
    }

    public final void d1(int i, boolean z) {
        vtb vtbVar;
        int i2;
        if (getParentActivity() == null || this.n == i || this.t1 != null || (vtbVar = this.w) == null) {
            return;
        }
        if (z && i == 2 && (xtb.a1() || vtbVar.j == 4294967296L)) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = pf6.M0(2131752523, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            if (!xtb.a1() || (xtb.a1() && xtb.I.j0.d != 0)) {
                pdVar.U = pf6.M0(2131752522, null);
                alertDialog$Builder.j(pf6.M0(2131745832, null), new dvb(this, (byte) 5));
                alertDialog$Builder.g(pf6.M0(2131751728, null), new dvb(this, (byte) 6));
            } else {
                pdVar.U = pf6.M0(2131752502, null);
                alertDialog$Builder.j(pf6.M0(2131752525, null), new dvb(this, (byte) 7));
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
            }
            showDialog(pdVar);
            return;
        }
        int i3 = this.n;
        this.n = i;
        if (i == 1) {
            i2 = i3;
            this.h.setText(pf6.M0(2131751972, null));
            int i4 = vtbVar.d != 0 ? 2 : 1;
            p pVar = this.X;
            V0(1);
            pVar.f(1, 2, i4, false);
            this.X.e(vtbVar.c, 0);
            int i5 = vtbVar.d;
            if (i5 != 0) {
                this.X.e(i5, 1);
            }
            if (i2 == 2 || (i2 == 3 && vtbVar.g != 0)) {
                this.x0.s(0);
            }
        } else if (i != 2) {
            if (i == 3) {
                this.h.setText(pf6.M0(2131751971, null));
                int i6 = vtbVar.f != 0 ? vtbVar.h != 0 ? 4 : vtbVar.g != 0 ? 3 : 2 : 1;
                p pVar2 = this.X;
                V0(3);
                pVar2.f(2, 4, i6, true);
                this.X.e(vtbVar.h, 3);
                this.X.e(vtbVar.g, 2);
                this.X.e(vtbVar.f, 1);
                p pVar3 = this.X;
                int i7 = vtbVar.e;
                if (i7 == 0) {
                    i7 = vtbVar.c;
                }
                pVar3.e(i7, 0);
                this.M0[1].b(0, vtbVar.e);
                this.M0[1].b(1, vtbVar.f);
                this.M0[1].b(2, vtbVar.g);
                this.M0[1].b(3, vtbVar.h);
                if (vtbVar.g != 0) {
                    jwb jwbVar = this.x0;
                    if (i3 == 1) {
                        jwbVar.i(0);
                    } else {
                        jwbVar.g(0);
                    }
                } else if (i3 == 2) {
                    this.x0.s(0);
                }
                this.w0.A0(0, ol.M(60.0f), null);
                j1();
            }
            i2 = i3;
        } else {
            this.h.setText(pf6.M0(2131751973, null));
            int themedColor = getThemedColor(xtb.Ee);
            int i8 = xtb.Fe;
            int themedColor2 = xtb.d1(i8) ? getThemedColor(i8) : 0;
            int i9 = xtb.Ge;
            int themedColor3 = xtb.d1(i9) ? getThemedColor(i9) : 0;
            int i10 = xtb.He;
            int themedColor4 = xtb.d1(i10) ? getThemedColor(i10) : 0;
            long j = vtbVar.k;
            int i11 = (int) j;
            if (i11 == 0 && j != 0) {
                themedColor2 = 0;
            }
            long j2 = vtbVar.l;
            int i12 = (int) j2;
            if (i12 == 0 && j2 != 0) {
                themedColor3 = 0;
            }
            long j3 = vtbVar.m;
            int i13 = (int) j3;
            if (i13 == 0 && j3 != 0) {
                themedColor4 = 0;
            }
            int i14 = (int) vtbVar.j;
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
            if (i2 == 1 || vtbVar.g == 0) {
                this.x0.i(0);
            } else {
                this.x0.g(0);
            }
            this.w0.A0(0, ol.M(60.0f), null);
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

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        byte b = 1;
        if (i == es7.q3) {
            if (this.L1 == ((Long) objArr[2]).longValue()) {
                this.X1 = (TL_stories.TL_premium_boostsStatus) objArr[0];
                m1(true);
                return;
            }
            return;
        }
        if (i == es7.l4) {
            mc9 mc9Var = this.p0;
            if (mc9Var != null) {
                int childCount = mc9Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.p0.getChildAt(i3);
                    if (childAt instanceof mh3) {
                        ((mh3) childAt).k0(0, true);
                    }
                }
                return;
            }
            return;
        }
        if (i == es7.m4) {
            jvb jvbVar = this.w0;
            if (jvbVar != null) {
                jvbVar.m1();
                return;
            }
            return;
        }
        if (i == es7.C4) {
            if (this.v0 != null) {
                g1(true);
                return;
            }
            return;
        }
        if (i == es7.i4) {
            Object obj = this.D1;
            if (obj instanceof p2d) {
                p2d p2dVar = (p2d) obj;
                if (p2dVar.a == null) {
                    p2dVar.a = (String) objArr[0];
                    return;
                }
                return;
            }
            return;
        }
        long j = 0;
        if (i != es7.h4) {
            if (i != es7.x5 || this.L1 == 0) {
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
                vtb vtbVar = this.w;
                if (vtbVar != null && (str = vtbVar.o) != null && str.equals(wallPaper.slug)) {
                    this.Y0 = (TLRPC.TL_wallPaper) wallPaper;
                    g1(false);
                    o1();
                } else if (vtbVar == null) {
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
        lwb lwbVar = this.S0;
        if (lwbVar != null) {
            lwbVar.f();
        }
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) arrayList.get(i5);
            if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                j = hw6.r(j, wallPaper2.id);
            }
        }
        TL_account.getWallPapers getwallpapers = new TL_account.getWallPapers();
        getwallpapers.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(getwallpapers, new hvb(this, b)), this.classGuid);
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
        dwb[] dwbVarArr = this.y0;
        dwb dwbVar = dwbVarArr[0];
        dwb dwbVar2 = dwbVarArr[1];
        dwbVarArr[0] = dwbVar2;
        dwbVarArr[1] = dwbVar;
        this.v0.removeView(dwbVar2);
        this.v0.addView(dwbVarArr[0], this.v0.indexOfChild(dwbVarArr[1]) + 1);
        dwb dwbVar3 = dwbVarArr[0];
        this.z0 = dwbVar3;
        dwbVar3.setBackground(dwbVarArr[1].getBackground());
        this.z0.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
        r1(false);
        p1();
        dwbVarArr[1].setVisibility(0);
        dwbVarArr[1].setAlpha(1.0f);
        this.z0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.e2 = ofFloat;
        ofFloat.addUpdateListener(new ze0(this, (byte) 15));
        this.e2.addListener(new svb(this, (byte) 0));
        this.e2.setInterpolator(j63.f);
        this.e2.setDuration(300L);
        this.e2.start();
        this.z0.getImageReceiver().t1 = (short) 300;
        this.z0.getImageReceiver().Z(dr5.b(tL_wallPaper.document), this.I1, null, null, null, tL_wallPaper.document.size, "jpg", tL_wallPaper, 1);
        this.z0.f();
        this.Y0 = tL_wallPaper;
        this.G1 = this.L0[2].s;
        o1();
    }

    public final void f1(int i, int i2, boolean z) {
        nl7 nl7Var;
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
                r1d[] r1dVarArr = this.L0;
                if (i3 >= r1dVarArr.length) {
                    break;
                }
                r1d r1dVar = r1dVarArr[i3];
                if (r1dVar != null) {
                    r1dVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.e1 != 0) {
            if (this.V0 != null && xtb.I.o()) {
                this.V0.setTwoSided(true);
            }
            Drawable background = this.z0.getBackground();
            if (background instanceof nl7) {
                nl7Var = (nl7) background;
            } else {
                nl7Var = new nl7();
                nl7Var.s(this.z0);
                if (this.F1) {
                    nl7Var.o(false);
                }
            }
            nl7 nl7Var2 = nl7Var;
            nl7Var2.p(true, this.b1, this.d1, this.e1, this.f1);
            this.z0.setBackground(nl7Var2);
            this.l1 = nl7.f(this.b1, this.d1, this.e1, this.f1);
            this.m1 = 754974720;
        } else if (this.d1 != 0) {
            this.z0.setBackground(new GradientDrawable(ve0.c(this.j1), new int[]{this.b1, this.d1}));
            int V0 = ol.V0(ol.x0(this.b1, this.d1), false);
            this.m1 = V0;
            this.l1 = V0;
        } else {
            this.z0.setBackgroundColor(this.b1);
            int V02 = ol.V0(this.b1, false);
            this.m1 = V02;
            this.l1 = V02;
        }
        int i4 = xtb.cd;
        boolean d1 = xtb.d1(i4);
        ovb ovbVar = this.a;
        if (!d1 || (this.z0.getBackground() instanceof nl7)) {
            ovbVar.a(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        } else if (xtb.s0() instanceof nl7) {
            getThemedColor(i4);
            ovbVar.a(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        }
        ImageView imageView = this.H0;
        if (imageView != null) {
            vub.s(imageView, xtb.Zc, ovbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.I0;
        if (imageView2 != null) {
            vub.s(imageView2, xtb.Zc, ovbVar, PorterDuff.Mode.MULTIPLY);
        }
        dwb dwbVar = this.z0;
        if (dwbVar != null) {
            dwbVar.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
            this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
            this.z0.invalidate();
            if (xtb.I.o() && (this.z0.getBackground() instanceof nl7)) {
                zz0 zz0Var = this.V0;
                if (zz0Var != null) {
                    zz0Var.setTwoSided(true);
                }
                if (this.n1 < 0.0f) {
                    this.z0.getImageReceiver().W(((nl7) this.z0.getBackground()).h);
                }
            } else {
                this.z0.getImageReceiver().W(null);
                zz0 zz0Var2 = this.V0;
                if (zz0Var2 != null) {
                    zz0Var2.setTwoSided(false);
                }
            }
            zz0 zz0Var3 = this.V0;
            if (zz0Var3 != null) {
                zz0Var3.setProgress(this.n1);
            }
        }
        jvb jvbVar = this.w0;
        if (jvbVar != null) {
            jvbVar.m1();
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
        dwb dwbVar;
        ImageView imageView;
        ImageView imageView2;
        ColorDrawable colorDrawable;
        nl7 nl7Var;
        vtb vtbVar = this.w;
        byte b = 0;
        byte b2 = this.b;
        if (b2 == 0 && vtbVar == null) {
            this.z0.setBackground(xtb.r0());
        } else {
            if (b2 == 2) {
                Object obj = this.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
                    TLRPC.PhotoSize x = z ? qe4.x(tL_wallPaper.document.thumbs, 100, false, null, false) : null;
                    BitmapDrawable bitmapDrawable = x instanceof TLRPC.TL_photoStrippedSize ? new BitmapDrawable(cr5.B("b", x.bytes)) : null;
                    dwb dwbVar2 = this.z0;
                    dwbVar2.a.Z(dr5.b(tL_wallPaper.document), this.I1, dr5.c(x, tL_wallPaper.document), "100_100_b", bitmapDrawable, tL_wallPaper.document.size, "jpg", tL_wallPaper, 1);
                    dwbVar2.f();
                } else if (obj instanceof o2d) {
                    o2d o2dVar = (o2d) obj;
                    int i4 = o2dVar.f;
                    int i5 = o2dVar.e;
                    int i6 = o2dVar.d;
                    int i7 = o2dVar.c;
                    int i8 = o2dVar.b;
                    this.j1 = i4;
                    f1(i8, 0, false);
                    if (i7 != 0) {
                        f1(i7, 1, false);
                    }
                    f1(i6, 2, false);
                    f1(i5, 3, false);
                    TLRPC.TL_wallPaper tL_wallPaper2 = this.Y0;
                    if (tL_wallPaper2 != null) {
                        dwb dwbVar3 = this.z0;
                        dr5 b3 = dr5.b(tL_wallPaper2.document);
                        String str = this.I1;
                        TLRPC.TL_wallPaper tL_wallPaper3 = this.Y0;
                        dwbVar3.i(1, tL_wallPaper3.document.size, b3, null, tL_wallPaper3, str, null, "jpg");
                    } else if ("d".equals(o2dVar.a)) {
                        Point point = ol.q;
                        this.z0.setImageBitmap(dmb.d(R.raw.default_pattern, Math.min(point.x, point.y), Math.max(point.x, point.y), Build.VERSION.SDK_INT >= 29 ? 1459617792 : nl7.f(i8, i7, i6, i5)));
                    }
                } else if (obj instanceof p2d) {
                    Bitmap bitmap = this.E1;
                    if (bitmap != null) {
                        this.z0.setImageBitmap(bitmap);
                    } else {
                        p2d p2dVar = (p2d) obj;
                        File file = p2dVar.e;
                        if (file != null) {
                            this.z0.p(file.getAbsolutePath(), this.I1, null);
                        } else {
                            File file2 = p2dVar.d;
                            if (file2 != null) {
                                this.z0.p(file2.getAbsolutePath(), this.I1, null);
                            } else if ("t".equals(p2dVar.a)) {
                                this.z0.setImageDrawable(xtb.X0(false));
                            } else {
                                int i9 = p2dVar.b;
                                if (i9 != 0) {
                                    this.z0.setImageResource(i9);
                                }
                            }
                        }
                    }
                } else if (obj instanceof ps6) {
                    ps6 ps6Var = (ps6) obj;
                    TLRPC.Photo photo = ps6Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize x2 = qe4.x(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize x3 = qe4.x(ps6Var.K.sizes, this.J1, true, null, false);
                        TLRPC.PhotoSize photoSize = x3 != x2 ? x3 : null;
                        this.z0.i(1, photoSize != null ? photoSize.size : 0, dr5.i(photoSize, ps6Var.K), dr5.i(x2, ps6Var.K), ps6Var, this.I1, "100_100_b", "jpg");
                    } else {
                        dwb dwbVar4 = this.z0;
                        String str2 = ps6Var.C;
                        String str3 = this.I1;
                        String str4 = ps6Var.D;
                        dwbVar4.getClass();
                        dwbVar4.l(dr5.g(str2), str3, dr5.g(str4), "100_100_b", null, null, 0, null);
                    }
                }
            } else if (vtbVar == null) {
                this.z0.setBackground(xtb.r0());
            } else {
                re0 re0Var = this.w1;
                if (re0Var != null) {
                    re0Var.dispose();
                    this.w1 = null;
                }
                int C0 = xtb.C0(xtb.Ee);
                int i10 = (int) vtbVar.j;
                int i11 = i10 != 0 ? i10 : C0;
                int C02 = xtb.C0(xtb.Fe);
                long j = vtbVar.k;
                int i12 = (int) j;
                if (i12 != 0) {
                    C02 = i12;
                } else if (j != 0) {
                    C02 = 0;
                }
                int C03 = xtb.C0(xtb.Ge);
                long j2 = vtbVar.l;
                int i13 = (int) j2;
                if (i13 != 0) {
                    C03 = i13;
                } else if (j2 != 0) {
                    C03 = 0;
                }
                int C04 = xtb.C0(xtb.He);
                long j3 = vtbVar.m;
                int i14 = (int) j3;
                if (i14 != 0) {
                    C04 = i14;
                } else if (j3 != 0) {
                    i = 0;
                    if (!TextUtils.isEmpty(vtbVar.o) || xtb.a1()) {
                        i2 = C02;
                        i3 = C03;
                        s0 = xtb.s0();
                        if (s0 != null) {
                            if (s0 instanceof nl7) {
                                ((nl7) s0).s(this.z0);
                            }
                            this.z0.setBackground(s0);
                        }
                    } else {
                        if (C03 != 0) {
                            Drawable background = this.z0.getBackground();
                            if (background instanceof nl7) {
                                nl7Var = (nl7) background;
                            } else {
                                nl7Var = new nl7();
                                nl7Var.s(this.z0);
                                if (this.F1) {
                                    nl7Var.o(false);
                                }
                            }
                            nl7 nl7Var2 = nl7Var;
                            i2 = C02;
                            i3 = C03;
                            nl7Var2.p(true, i11, i2, i3, i);
                            colorDrawable = nl7Var2;
                        } else {
                            i2 = C02;
                            i3 = C03;
                            if (i2 != 0) {
                                ve0 ve0Var = new ve0(ve0.c(vtbVar.n), new int[]{i11, i2});
                                this.w1 = ve0Var.f(if9.J0(3), new wvb(this, b), 100L);
                                colorDrawable = ve0Var;
                            } else {
                                colorDrawable = new ColorDrawable(i11);
                            }
                        }
                        this.z0.setBackground(colorDrawable);
                        TLRPC.TL_wallPaper tL_wallPaper4 = this.Y0;
                        if (tL_wallPaper4 != null) {
                            dwb dwbVar5 = this.z0;
                            dr5 b4 = dr5.b(tL_wallPaper4.document);
                            String str5 = this.I1;
                            TLRPC.TL_wallPaper tL_wallPaper5 = this.Y0;
                            dwbVar5.i(1, tL_wallPaper5.document.size, b4, null, tL_wallPaper5, str5, null, "jpg");
                        }
                    }
                    if (i2 != 0) {
                        int V0 = ol.V0(i11, false);
                        this.m1 = V0;
                        this.l1 = V0;
                    } else if (i3 != 0) {
                        this.l1 = nl7.f(i11, i2, i3, i);
                        this.m1 = 754974720;
                    } else {
                        int V02 = ol.V0(ol.x0(i11, i2), false);
                        this.m1 = V02;
                        this.l1 = V02;
                    }
                    dwbVar = this.z0;
                    if (dwbVar != null) {
                        dwbVar.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
                        this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
                        this.z0.invalidate();
                        if (xtb.I.o() && (this.z0.getBackground() instanceof nl7)) {
                            zz0 zz0Var = this.V0;
                            if (zz0Var != null) {
                                zz0Var.setTwoSided(true);
                            }
                            if (this.n1 < 0.0f) {
                                this.z0.getImageReceiver().W(((nl7) this.z0.getBackground()).h);
                            }
                        } else {
                            this.z0.getImageReceiver().W(null);
                            zz0 zz0Var2 = this.V0;
                            if (zz0Var2 != null) {
                                zz0Var2.setTwoSided(false);
                            }
                        }
                        zz0 zz0Var3 = this.V0;
                        if (zz0Var3 != null) {
                            zz0Var3.setProgress(this.n1);
                        }
                    }
                    if (this.L0 != null) {
                        int i15 = 0;
                        while (true) {
                            r1d[] r1dVarArr = this.L0;
                            if (i15 >= r1dVarArr.length) {
                                break;
                            }
                            r1dVarArr[i15].b(0, i11);
                            this.L0[i15].b(1, i2);
                            this.L0[i15].b(2, i3);
                            this.L0[i15].b(3, i);
                            i15++;
                        }
                    }
                    imageView = this.H0;
                    ovb ovbVar = this.a;
                    if (imageView != null) {
                        vub.s(imageView, xtb.Zc, ovbVar, PorterDuff.Mode.MULTIPLY);
                    }
                    imageView2 = this.I0;
                    if (imageView2 != null) {
                        vub.s(imageView2, xtb.Zc, ovbVar, PorterDuff.Mode.MULTIPLY);
                    }
                    X0();
                }
                i = C04;
                if (TextUtils.isEmpty(vtbVar.o)) {
                }
                i2 = C02;
                i3 = C03;
                s0 = xtb.s0();
                if (s0 != null) {
                }
                if (i2 != 0) {
                }
                dwbVar = this.z0;
                if (dwbVar != null) {
                }
                if (this.L0 != null) {
                }
                imageView = this.H0;
                ovb ovbVar2 = this.a;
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

    @Override // ks3
    public final int getObserverTag() {
        return this.v1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final stb getResourceProvider() {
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

    public final void i1(em1 em1Var) {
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
        float y = em1Var.getY() - ((-this.z0.K) + 0.0f);
        int measuredHeight = this.z0.getMeasuredHeight();
        float f2 = this.O1 ? this.p1 * this.q1 : 0.0f;
        em1Var.x0 = true;
        em1Var.w0 = measuredHeight;
        em1Var.u0 = y;
        em1Var.v0 = f;
        em1Var.h2 = f2;
        em1Var.i2.setColor(lo2.o(-16777216, (int) (f2 * 255.0f)));
        em1Var.invalidate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.b != 2) {
            return false;
        }
        if (!this.c2 || motionEvent == null) {
            return true;
        }
        return motionEvent.getY() <= ((float) (a.getCurrentActionBarHeight() + ol.m));
    }

    public final void j1() {
        if (this.v0 == null || this.M0 == null || this.w.g == 0) {
            return;
        }
        SharedPreferences e1 = zg7.e1();
        if (e1.getBoolean("bganimationhint", false)) {
            return;
        }
        if (this.C0 == null) {
            gk5 gk5Var = new gk5(getParentActivity(), 8);
            this.C0 = gk5Var;
            gk5Var.setShowingDuration(5000L);
            this.C0.setAlpha(0.0f);
            this.C0.setVisibility(4);
            this.C0.setText(pf6.M0(2131753736, null));
            this.C0.setExtraTranslationY(ol.M(6.0f));
            this.m0.addView(this.C0, tye.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        ol.e3(new ieb((Object) this, (Object) e1, (byte) 13), 500L);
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
                    this.T0.g1(indexOf, (this.R0.getMeasuredWidth() - ol.M(124.0f)) / 2);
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
            zz0 zz0Var = this.V0;
            if (!zz0Var.N) {
                float f = this.n1;
                if (f < 0.0f) {
                    float f2 = -f;
                    this.n1 = f2;
                    zz0Var.setProgress(f2);
                }
            }
        }
        FrameLayout[] frameLayoutArr = this.N0;
        if (!z2) {
            char c = i == 0 ? (char) 1 : (char) 0;
            if (z) {
                frameLayoutArr[i].setVisibility(0);
                if (b == 1) {
                    this.w0.setTranslationY(i == 1 ? -ol.M(21.0f) : 0.0f);
                    this.L0[2].setAlpha(z3 ? 1.0f : 0.0f);
                    this.L0[0].setAlpha(z3 ? 0.0f : 1.0f);
                    if (i == 1) {
                        frameLayoutArr[i].setAlpha(1.0f);
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        frameLayoutArr[c].setAlpha(0.0f);
                    }
                    ol.u1(this.X.F[1]);
                } else if (b == 2) {
                    this.w0.setTranslationY(ol.M((this.C1 == null ? 0 : 58) + 72) + (-ol.M(i == 0 ? 343.0f : 316.0f)) + (W0() ? ol.n : 0));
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
                    ol.u1(this.X.F[1]);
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
                arrayList2.add(ObjectAnimator.ofFloat(this.w0, (Property<jvb, Float>) View.TRANSLATION_Y, i == 1 ? -ol.M(21.0f) : 0.0f));
                r1d r1dVar = this.L0[2];
                Property property = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(r1dVar, (Property<r1d, Float>) property, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.L0[0], (Property<r1d, Float>) property, z3 ? 0.0f : 1.0f));
                if (i == 1) {
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property, 0.0f, 1.0f));
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i5], (Property<FrameLayout, Float>) property, 0.0f));
                }
                ol.u1(this.X.F[1]);
            } else if (b == 2) {
                jvb jvbVar = this.w0;
                Property property2 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(jvbVar, (Property<jvb, Float>) property2, ol.M((this.C1 == null ? 0 : 58) + 72) + (-frameLayoutArr[i].getMeasuredHeight()) + (W0() ? ol.n : 0)));
                r1d r1dVar2 = this.L0[2];
                Property property3 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(r1dVar2, (Property<r1d, Float>) property3, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.L0[0], (Property<r1d, Float>) property3, z3 ? 0.0f : 1.0f));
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
                ol.u1(this.X.F[1]);
            }
        } else {
            jvb jvbVar2 = this.w0;
            Property property4 = View.TRANSLATION_Y;
            arrayList2.add(ObjectAnimator.ofFloat(jvbVar2, (Property<jvb, Float>) property4, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property4, r6.getMeasuredHeight()));
            r1d r1dVar3 = this.L0[0];
            Property property5 = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(r1dVar3, (Property<r1d, Float>) property5, 1.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.L0[2], (Property<r1d, Float>) property5, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.z0, (Property<dwb, Float>) property5, 1.0f));
        }
        this.t1.playTogether(arrayList2);
        this.t1.addListener(new vvb(this, z, i5, i, z3));
        this.t1.setInterpolator(j63.g);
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
        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + ol.n;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        hi1 hi1Var = new hi1(this, getParentActivity(), canvas, (this.Q1.getMeasuredWidth() / 2.0f) + f, (this.Q1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 2);
        this.j2 = hi1Var;
        hi1Var.setOnTouchListener(new d12((byte) 28));
        this.k2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.l2 = ofFloat;
        ofFloat.addUpdateListener(new ii1(this, (byte) 3));
        this.l2.addListener(new svb(this, (byte) 4));
        this.l2.setDuration(400L);
        this.l2.setInterpolator(fv3.e);
        this.l2.start();
        frameLayout.addView(this.j2, new ViewGroup.LayoutParams(-1, -1));
        ol.d3(new bvb(this, (byte) 2));
    }

    public final void m1(boolean z) {
        long j = this.L1;
        if (j > 0) {
            this.B1.c(pf6.M0(2131754197, null));
            return;
        }
        if (j >= 0) {
            this.B1.c(pf6.M0(2131754199, null));
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.L1));
        ewb ewbVar = this.B1;
        byte b = 1;
        if (M0 == null) {
            ewbVar.c(pf6.a0(null, null, 2131754198, pf6.M0(2131754900, null).toLowerCase()));
            return;
        }
        ewbVar.c(pf6.a0(null, null, 2131754198, M0.title));
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X1;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < T0()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
            mo2 mo2Var = this.s1;
            if (mo2Var == null) {
                mo2Var = new mo2(R.drawable.mini_switch_lock, 0);
                this.s1 = mo2Var;
                mo2Var.n = 1;
            }
            spannableStringBuilder.setSpan(mo2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) pf6.G(T0(), "ReactionLevelRequiredBtn", new Object[0]));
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
        getMessagesController().G0().a(this.L1, new evb(this, b));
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
            String s = qe4.s(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(s)) {
                return;
            }
            qe4.H(this.currentAccount);
            File L = qe4.L(tL_wallPaper.document, null, true, true);
            j = tL_wallPaper.document.size;
            str = s;
            file = L;
        } else {
            if (!(obj instanceof ps6)) {
                return;
            }
            ps6 ps6Var = (ps6) obj;
            TLRPC.Photo photo = ps6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize x = qe4.x(photo.sizes, this.J1, true, null, false);
                qe4.H(this.currentAccount);
                file = qe4.L(x, null, true, true);
                str = qe4.s(null, x);
                i = x.size;
            } else {
                file = cr5.w(ps6Var.C);
                str = file.getName();
                i = ps6Var.G;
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
            ms3.q(i2).v(this);
            this.z0.invalidate();
            if (b == 2) {
                if (j == 0 || this.L1 != 0) {
                    this.u0.setSubtitle(null);
                } else {
                    this.u0.setSubtitle(ol.j0(j, false, false));
                }
            }
        } else {
            ms3.q(i2).a(str, null, this);
            if (b == 2 && this.L1 == 0) {
                this.u0.setSubtitle(pf6.M0(2131748521, null));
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
        ewb ewbVar = this.B1;
        if (ewbVar != null) {
            ewbVar.setAlpha(exists ? 1.0f : 0.5f);
        }
        ewb ewbVar2 = this.C1;
        if (ewbVar2 != null) {
            ewbVar2.setAlpha(exists ? 1.0f : 0.5f);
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
        ro5 ro5Var = this.parentLayout;
        if (ro5Var == null || ro5Var.getBottomSheet() == null) {
            return;
        }
        this.parentLayout.getBottomSheet().H(getThemedColor(xtb.h5));
        if (this.b != 2 || this.L1 == 0) {
            return;
        }
        this.parentLayout.getBottomSheet().t0(-16777216);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        es7.f(this.currentAccount).b(this, es7.q3);
        es7.e().b(this, es7.l4);
        es7.e().b(this, es7.m4);
        getNotificationCenter().b(this, es7.x5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            es7.e().b(this, es7.C4);
        }
        if (b == 2 || b == 1) {
            xtb.N = true;
        }
        if (b == 0 && this.w == null) {
            this.G1 = xtb.h0;
        } else {
            Point point = ol.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / ol.p));
            sb.append("_");
            this.I1 = dn9.l(sb, (int) (max / ol.p), "_f");
            this.J1 = Math.max(point.x, point.y);
            es7.e().b(this, es7.i4);
            es7.e().b(this, es7.h4);
            this.v1 = ms3.q(this.currentAccount).k();
            if (this.W0 == null) {
                this.W0 = new ArrayList();
                pj7.a0(this.currentAccount).o0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        es7.f(this.currentAccount).n(this, es7.q3);
        es7.e().n(this, es7.l4);
        es7.e().n(this, es7.m4);
        getNotificationCenter().n(this, es7.x5);
        qvb qvbVar = this.m0;
        if (qvbVar != null && this.S != null) {
            qvbVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.S);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.r1 == null) {
            ol.d3(new hya((byte) 8));
        }
        int i = es7.C4;
        if (b == 2) {
            Bitmap bitmap = this.y1;
            if (bitmap != null) {
                bitmap.recycle();
                this.y1 = null;
            }
            this.a.a(null, null, null);
            es7.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            es7.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            es7.e().n(this, es7.i4);
            es7.e().n(this, es7.h4);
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
        xtb.b = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        p30 p30Var = this.q0;
        if (p30Var != null) {
            p30Var.f();
        }
        jwb jwbVar = this.x0;
        if (jwbVar != null) {
            jwbVar.f();
        }
        if (this.G1) {
            this.x1.b(true);
        }
        xtb.b = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            S0();
            try {
                goc gocVar = this.l0;
                if (gocVar != null) {
                    ol.x3(gocVar, getThemedColor(xtb.s8));
                }
                zz0 zz0Var = this.V0;
                if (zz0Var != null) {
                    zz0Var.setOuterColor(getThemedColor(xtb.Mj));
                    this.V0.invalidate();
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (z || this.b != 2) {
            return;
        }
        this.a.a(null, null, null);
        es7.e().k(es7.C4, new Object[0]);
    }

    public final void p1() {
        this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
        this.z0.invalidate();
        this.R0.m1();
        if (this.n1 >= 0.0f) {
            this.z0.getImageReceiver().W(null);
        } else {
            if (Build.VERSION.SDK_INT >= 29) {
                this.z0.getImageReceiver().P(null);
            }
            if (this.z0.getBackground() instanceof nl7) {
                this.z0.getImageReceiver().W(((nl7) this.z0.getBackground()).h);
            }
        }
        this.a.a(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        X0();
    }

    public final void q1() {
        byte b = this.b;
        if (b == 1 || b == 2) {
            if (this.Y0 == null && (this.D1 instanceof o2d)) {
                this.L0[2].a(false, true);
            }
            this.L0[this.Y0 != null ? (char) 2 : (char) 0].setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            r1d r1dVar = this.L0[2];
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(r1dVar, (Property<r1d, Float>) property, this.Y0 != null ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.L0[0], (Property<r1d, Float>) property, this.Y0 != null ? 0.0f : 1.0f));
            animatorSet.addListener(new tvb(this));
            animatorSet.setInterpolator(j63.g);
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
        int M = (ol.M(9.0f) + layoutParams.width) / 2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.L0[0], (Property<r1d, Float>) View.ALPHA, this.Y0 == null ? 0.0f : 1.0f));
        r1d r1dVar2 = this.L0[0];
        Property property2 = View.TRANSLATION_X;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(r1dVar2, (Property<r1d, Float>) property2, this.Y0 != null ? 0.0f : M));
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.L0[1], (Property<r1d, Float>) property2, this.Y0 == null ? -M : 0.0f));
        animatorSet2.setInterpolator(j63.g);
        animatorSet2.setDuration(200L);
        animatorSet2.addListener(new uvb(this));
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
        mvb mvbVar;
        boolean z2;
        int i3;
        BlendMode blendMode;
        int i4 = Build.VERSION.SDK_INT;
        byte b2 = this.b;
        vtb vtbVar = this.w;
        if (i4 >= 29) {
            if (b2 == 0) {
                i3 = vtbVar != null ? (int) vtbVar.l : getThemedColor(xtb.Ge);
            } else if (b2 == 1) {
                i3 = xtb.C0(xtb.Ge);
                long j = vtbVar.l;
                int i5 = (int) j;
                if (i5 != 0) {
                    i3 = i5;
                }
            } else {
                if (this.D1 instanceof o2d) {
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
                    int C0 = xtb.C0(xtb.Fe);
                    long j2 = vtbVar.k;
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
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.F0, (Property<mvb, Float>) View.ALPHA, z2 ? 1.0f : 0.0f);
                    c = 4;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.F0, (Property<mvb, Float>) View.SCALE_X, z2 ? 1.0f : 0.0f);
                    f = 1.0f;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.F0, (Property<mvb, Float>) View.SCALE_Y, z2 ? 1.0f : 0.0f);
                    r1d r1dVar = this.L0[0];
                    Property property = View.TRANSLATION_X;
                    b = 3;
                    i2 = 5;
                    i = 0;
                    animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(r1dVar, (Property<r1d, Float>) property, z2 ? ol.M(34.0f) : 0.0f), ObjectAnimator.ofFloat(this.L0[1], (Property<r1d, Float>) property, z2 ? -ol.M(34.0f) : 0.0f), ObjectAnimator.ofFloat(this.L0[2], (Property<r1d, Float>) property, z2 ? ol.M(34.0f) : 0.0f));
                    this.J0.setDuration(180L);
                    this.J0.addListener(new svb(this, b3));
                    this.J0.setInterpolator(j63.g);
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
                    this.L0[0].setTranslationX(z2 ? ol.M(34.0f) : 0.0f);
                    this.L0[1].setTranslationX(z2 ? -ol.M(34.0f) : 0.0f);
                    this.L0[2].setTranslationX(z2 ? ol.M(34.0f) : 0.0f);
                }
                mvbVar = this.G0;
                if (mvbVar == null) {
                    int i7 = mvbVar.getTag() != null ? 1 : i;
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
                            this.M0[0].setTranslationX(-ol.M(34.0f));
                            this.M0[1].setTranslationX(ol.M(34.0f));
                            return;
                        }
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.K0 = animatorSet4;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.G0, (Property<mvb, Float>) View.ALPHA, f);
                        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.G0, (Property<mvb, Float>) View.SCALE_X, f);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.G0, (Property<mvb, Float>) View.SCALE_Y, f);
                        r1d r1dVar2 = this.M0[0];
                        Property property2 = View.TRANSLATION_X;
                        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(r1dVar2, (Property<r1d, Float>) property2, -ol.M(34.0f));
                        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.M0[1], (Property<r1d, Float>) property2, ol.M(34.0f));
                        Animator[] animatorArr = new Animator[i2];
                        animatorArr[0] = ofFloat4;
                        animatorArr[1] = ofFloat5;
                        animatorArr[2] = ofFloat6;
                        animatorArr[b] = ofFloat7;
                        animatorArr[c] = ofFloat8;
                        animatorSet4.playTogether(animatorArr);
                        this.K0.setDuration(180L);
                        this.K0.addListener(new svb(this, b));
                        this.K0.setInterpolator(j63.g);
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
        mvbVar = this.G0;
        if (mvbVar == null) {
        }
    }

    public final void s1() {
        int childCount = this.R0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.R0.getChildAt(i);
            if (childAt instanceof r68) {
                ((r68) childAt).w(true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(stb stbVar) {
        this.a.a = stbVar;
    }

    @Override // ks3
    public final void h(long j, long j2) {
    }

    @Override // ks3
    public final void m(long j, long j2) {
    }

    public nwb(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new ovb(this);
        this.d = true;
        this.n = 1;
        ktb ktbVar = new ktb(this, 0, false);
        this.T = ktbVar;
        ktb ktbVar2 = new ktb(this, 0, true);
        this.U = ktbVar2;
        ktb ktbVar3 = new ktb(this, 1, false);
        this.V = ktbVar3;
        ktb ktbVar4 = new ktb(this, 1, true);
        this.W = ktbVar4;
        this.Z = -1;
        this.a0 = new bvb(this, (byte) 0);
        this.y0 = new dwb[2];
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
        this.U1 = new ay4(getParentActivity(), new gw8((Object) this, (byte) 19));
        this.V1 = false;
        this.W1 = false;
        this.b = (byte) 2;
        this.D1 = obj;
        this.E1 = bitmap;
        this.F1 = z;
        if (obj instanceof o2d) {
            o2d o2dVar = (o2d) obj;
            this.G1 = o2dVar.i;
            TLRPC.TL_wallPaper tL_wallPaper = o2dVar.g;
            this.Y0 = tL_wallPaper;
            if (tL_wallPaper != null) {
                float f = o2dVar.h;
                this.n1 = f;
                if (f < 0.0f && !xtb.I.o()) {
                    this.n1 *= -1.0f;
                }
            }
        }
        ktbVar.v = true;
        ktbVar3.v = true;
        ktbVar2.v = true;
        ktbVar4.v = true;
    }

    public nwb(wtb wtbVar) {
        this(wtbVar, false, 0, false, false);
    }
}
