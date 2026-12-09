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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class dzb extends e implements us3, zu7 {
    public FrameLayout A0;
    public float A1;
    public FrameLayout B0;
    public uyb B1;
    public zl5 C0;
    public uyb C1;
    public AnimatorSet D0;
    public Object D1;
    public final int E;
    public dd0 E0;
    public Bitmap E1;
    public final int F;
    public cyb F0;
    public boolean F1;
    public final int G;
    public cyb G0;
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
    public czb K1;
    public final long L;
    public j4d[] L0;
    public long L1;
    public final long M;
    public j4d[] M0;
    public boolean M1;
    public final long N;
    public final FrameLayout[] N0;
    public boolean N1;
    public final float O;
    public final TextView[] O0;
    public boolean O1;
    public final String P;
    public final TextView[] P0;
    public ia9 P1;
    public final int Q;
    public final FrameLayout[] Q0;
    public t7 Q1;
    public long R;
    public dxb R0;
    public ValueAnimator R1;
    public x95 S;
    public bzb S0;
    public rp0 S1;
    public final awb T;
    public ra6 T0;
    public byb T1;
    public final awb U;
    public zk5 U0;
    public final ty4 U1;
    public final awb V;
    public k01 V0;
    public boolean V1;
    public final awb W;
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
    public final eyb a;
    public final Runnable a0;
    public TLRPC.TL_wallPaper a1;
    public float a2;
    public final byte b;
    public boolean b0;
    public int b1;
    public float b2;
    public Scroller c;
    public k91 c0;
    public int c1;
    public boolean c2;
    public final boolean d;
    public FrameLayout d0;
    public int d1;
    public int d2;
    public g72 e;
    public TextView e0;
    public int e1;
    public ValueAnimator e2;
    public t7 f;
    public TextView f0;
    public int f1;
    public boolean f2;
    public final mwb g0;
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
    public ri1 j2;
    public ArrayList k0;
    public int k1;
    public float k2;
    public wqc l0;
    public int l1;
    public ValueAnimator l2;
    public gyb m0;
    public int m1;
    public int n;
    public UndoView n0;
    public float n1;
    public FrameLayout o0;
    public float o1;
    public hf9 p0;
    public float p1;
    public a40 q0;
    public float q1;
    public Drawable r;
    public it4 r0;
    public vyb r1;
    public int s;
    public pa7 s0;
    public wo2 s1;
    public boolean t0;
    public AnimatorSet t1;
    public a u0;
    public final PorterDuff.Mode u1;
    public m7 v0;
    public int v1;
    public final lwb w;
    public zxb w0;
    public cf0 w1;
    public boolean x;
    public zyb x0;
    public w4d x1;
    public final int y;
    public final tyb[] y0;
    public Bitmap y1;
    public tyb z0;
    public Bitmap z1;

    /* JADX WARN: Multi-variable type inference failed */
    public dzb(mwb mwbVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        lwb i2;
        this.a = new eyb(this);
        this.d = true;
        this.n = 1;
        awb awbVar = new awb(this, 0, false);
        this.T = awbVar;
        awb awbVar2 = new awb(this, 0, true);
        this.U = awbVar2;
        awb awbVar3 = new awb(this, 1, false);
        this.V = awbVar3;
        awb awbVar4 = new awb(this, 1, true);
        this.W = awbVar4;
        this.Z = -1;
        this.a0 = new rxb(this, (byte) 0);
        this.y0 = new tyb[2];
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
        this.U1 = new ty4(getParentActivity(), new wl8((Object) this, (byte) 23));
        this.V1 = false;
        this.W1 = false;
        this.b = i;
        this.h0 = z3;
        this.g0 = mwbVar;
        this.j0 = z;
        this.i0 = z2;
        if (i == 1) {
            i2 = mwbVar.i(!z2);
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
            i2 = mwbVar.i(false);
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
            nwb.M = nwb.C0();
            nwb.O = true;
            nwb.P = true;
            nwb.t(mwbVar, false, false);
        }
        dv7.e().k(dv7.z4, new Object[0]);
        awbVar.v = true;
        awbVar3.v = true;
        awbVar2.v = true;
        awbVar4.v = true;
    }

    @Override // us3
    public final void C(boolean z) {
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
        tyb tybVar = this.z0;
        byte b = 1;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(tybVar, (Property<tyb, Float>) View.SCALE_X, this.A1), ObjectAnimator.ofFloat(this.z0, (Property<tyb, Float>) View.SCALE_Y, this.A1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(tybVar, (Property<tyb, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.z0, (Property<tyb, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.z0, (Property<tyb, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.z0, (Property<tyb, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.D0.setInterpolator(t63.g);
        this.D0.addListener(new iyb(this, b));
        this.D0.start();
    }

    @Override // us3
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
                getMessagesController().G0().b(this.L1, this.X1, new uxb(this, b));
                return;
            } else if (this.X1 == null) {
                return;
            }
        }
        if (!getUserConfig().p() && z) {
            showDialog(new ys8((e) this, 22, true));
            return;
        }
        mwb mwbVar = nwb.I;
        String h = mwbVar.h(null, this.H1);
        int i8 = 0;
        String h2 = this.H1 ? mwbVar.h(null, false) : h;
        File e = k4d.e(h);
        Object obj3 = this.D1;
        if (obj3 instanceof TLRPC.TL_wallPaper) {
            Bitmap bitmap = this.z1;
            if (bitmap != null) {
                try {
                    k4d.c(bitmap, Bitmap.CompressFormat.JPEG, e);
                } catch (Exception e2) {
                    mf4.g(e2, true);
                }
            } else {
                ImageReceiver imageReceiver = this.z0.getImageReceiver();
                if (imageReceiver.E() || imageReceiver.n0 != null) {
                    try {
                        k4d.c(imageReceiver.n(), Bitmap.CompressFormat.JPEG, e);
                    } catch (Exception e3) {
                        mf4.g(e3, true);
                    }
                }
                z2 = false;
                if (!z2) {
                    TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) this.D1;
                    hf4.H(this.currentAccount);
                    try {
                        z2 = k4d.a(hf4.L(tL_wallPaper3.document, null, true, true), e);
                    } catch (Exception e4) {
                        mf4.g(e4, true);
                        z2 = false;
                    }
                }
                j = 0;
            }
            z2 = true;
            if (!z2) {
            }
            j = 0;
        } else if (obj3 instanceof g5d) {
            TLRPC.TL_wallPaper tL_wallPaper4 = this.Y0;
            if (tL_wallPaper4 == null || tL_wallPaper4.document == null) {
                j = 0;
            } else {
                try {
                    hf4.H(this.currentAccount);
                    j = 0;
                    try {
                        s4d.e(co5.c(q4d.b(this.Y0)), new mgb(hf4.L(this.Y0.document, null, true, true), (byte) 4));
                    } catch (Throwable th) {
                        th = th;
                        mf4.g(th, true);
                        z2 = true;
                        z3 = false;
                        i = 4;
                        if (this.H1) {
                        }
                        obj = this.D1;
                        int i9 = 45;
                        if (obj instanceof TLRPC.TL_wallPaper) {
                        }
                        hwb hwbVar = new hwb();
                        hwbVar.a = h2;
                        hwbVar.b = h;
                        hwbVar.c = str;
                        hwbVar.i = this.H1;
                        hwbVar.j = this.G1;
                        hwbVar.d = i8;
                        hwbVar.e = i4;
                        hwbVar.f = i3;
                        hwbVar.g = i5;
                        hwbVar.h = i2;
                        if (this.O1) {
                        }
                        hwbVar.k = this.n1;
                        obj2 = this.D1;
                        if (obj2 instanceof g5d) {
                        }
                        j2 = this.L1;
                        hwbVar.n = j2;
                        if (j2 != j) {
                        }
                        hwbVar.o = z;
                        xi7.s1(this.currentAccount).M4(file2, hwbVar, str == null && this.L1 == j, 0L);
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
            if (obj3 instanceof h5d) {
                h5d h5dVar = (h5d) obj3;
                if (h5dVar.b != 0 || "t".equals(h5dVar.a)) {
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
                            File file3 = h5dVar.e;
                            file = file3 != null ? file3 : h5dVar.d;
                        } else {
                            Bitmap createBitmap = Bitmap.createBitmap((int) this.b2, this.E1.getHeight(), Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(createBitmap);
                            i = 4;
                            canvas.translate(-((this.Z1 / this.Y1) * (this.E1.getWidth() - createBitmap.getWidth())), 0.0f);
                            canvas.drawBitmap(this.E1, 0.0f, 0.0f, (Paint) null);
                            File file4 = new File(hf4.A(4), Utilities.b.nextInt() + ".jpg");
                            h5dVar.d = file4;
                            k4d.c(createBitmap, Bitmap.CompressFormat.JPEG, file4);
                            createBitmap.recycle();
                            file = h5dVar.d;
                        }
                        z3 = file.equals(e);
                        if (z3) {
                            z2 = true;
                        } else {
                            try {
                                z2 = k4d.a(file, e);
                            } catch (Exception e6) {
                                e = e6;
                                mf4.g(e, true);
                                z2 = false;
                                if (this.H1) {
                                }
                                obj = this.D1;
                                int i92 = 45;
                                if (obj instanceof TLRPC.TL_wallPaper) {
                                }
                                hwb hwbVar2 = new hwb();
                                hwbVar2.a = h2;
                                hwbVar2.b = h;
                                hwbVar2.c = str;
                                hwbVar2.i = this.H1;
                                hwbVar2.j = this.G1;
                                hwbVar2.d = i8;
                                hwbVar2.e = i4;
                                hwbVar2.f = i3;
                                hwbVar2.g = i5;
                                hwbVar2.h = i2;
                                if (this.O1) {
                                }
                                hwbVar2.k = this.n1;
                                obj2 = this.D1;
                                if (obj2 instanceof g5d) {
                                }
                                j2 = this.L1;
                                hwbVar2.n = j2;
                                if (j2 != j) {
                                }
                                hwbVar2.o = z;
                                xi7.s1(this.currentAccount).M4(file2, hwbVar2, str == null && this.L1 == j, 0L);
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
                        mf4.g(e, true);
                        z2 = false;
                        if (this.H1) {
                        }
                        obj = this.D1;
                        int i922 = 45;
                        if (obj instanceof TLRPC.TL_wallPaper) {
                        }
                        hwb hwbVar22 = new hwb();
                        hwbVar22.a = h2;
                        hwbVar22.b = h;
                        hwbVar22.c = str;
                        hwbVar22.i = this.H1;
                        hwbVar22.j = this.G1;
                        hwbVar22.d = i8;
                        hwbVar22.e = i4;
                        hwbVar22.f = i3;
                        hwbVar22.g = i5;
                        hwbVar22.h = i2;
                        if (this.O1) {
                        }
                        hwbVar22.k = this.n1;
                        obj2 = this.D1;
                        if (obj2 instanceof g5d) {
                        }
                        j2 = this.L1;
                        hwbVar22.n = j2;
                        if (j2 != j) {
                        }
                        hwbVar22.o = z;
                        xi7.s1(this.currentAccount).M4(file2, hwbVar22, str == null && this.L1 == j, 0L);
                        if (z5) {
                        }
                        z7 = z6;
                        if (z7) {
                        }
                    }
                }
            } else {
                i = 4;
                if (obj3 instanceof lu6) {
                    lu6 lu6Var = (lu6) obj3;
                    TLRPC.Photo photo = lu6Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize x = hf4.x(photo.sizes, this.J1, true, null, false);
                        hf4.H(this.currentAccount);
                        w = hf4.L(x, null, true, true);
                    } else {
                        w = vs5.w(lu6Var.C);
                    }
                    try {
                        z2 = k4d.a(w, e);
                    } catch (Exception e8) {
                        mf4.g(e8, true);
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
                    k4d.c(this.y1, Bitmap.CompressFormat.JPEG, k4d.e(h2));
                    z2 = true;
                } catch (Throwable th3) {
                    mf4.g(th3, true);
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
            } else if (obj instanceof g5d) {
                if ("d".equals(((g5d) obj).a)) {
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
                if (obj instanceof h5d) {
                    h5d h5dVar2 = (h5d) obj;
                    String str5 = h5dVar2.a;
                    z4 = z3;
                    file2 = h5dVar2.d;
                    str = str5;
                    i2 = 45;
                    tL_wallPaper = null;
                } else {
                    if (obj instanceof lu6) {
                        lu6 lu6Var2 = (lu6) obj;
                        TLRPC.Photo photo2 = lu6Var2.K;
                        if (photo2 != null) {
                            tL_wallPaper2 = null;
                            TLRPC.PhotoSize x2 = hf4.x(photo2.sizes, this.J1, true, null, false);
                            hf4.H(this.currentAccount);
                            w2 = hf4.L(x2, null, true, true);
                        } else {
                            tL_wallPaper2 = null;
                            w2 = vs5.w(lu6Var2.C);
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
            hwb hwbVar222 = new hwb();
            hwbVar222.a = h2;
            hwbVar222.b = h;
            hwbVar222.c = str;
            hwbVar222.i = this.H1;
            hwbVar222.j = this.G1;
            hwbVar222.d = i8;
            hwbVar222.e = i4;
            hwbVar222.f = i3;
            hwbVar222.g = i5;
            hwbVar222.h = i2;
            if (this.O1) {
                float f3 = this.p1;
                if (f3 >= f) {
                    hwbVar222.k = f3;
                    obj2 = this.D1;
                    if (obj2 instanceof g5d) {
                        g5d g5dVar = (g5d) obj2;
                        String str6 = ("c".equals(str) || "t".equals(str) || "d".equals(str)) ? null : str;
                        float f4 = g5dVar.h;
                        if (f4 < f && !nwb.I.o()) {
                            f4 *= -1.0f;
                        }
                        if (g5dVar.k != null && g5dVar.b == i8 && g5dVar.c == i4 && g5dVar.d == i3 && g5dVar.e == i5 && TextUtils.equals(g5dVar.a, str6) && g5dVar.f == i2 && (this.Y0 == null || Math.abs(f4 - this.n1) < 0.001f)) {
                            TLRPC.WallPaper wallPaper = g5dVar.k;
                            hwbVar222.l = wallPaper.id;
                            hwbVar222.m = wallPaper.access_hash;
                        }
                    }
                    j2 = this.L1;
                    hwbVar222.n = j2;
                    if (j2 != j && (Y1 = getMessagesController().Y1(this.L1)) != null) {
                        hwbVar222.t = Y1.wallpaper;
                    }
                    hwbVar222.o = z;
                    xi7.s1(this.currentAccount).M4(file2, hwbVar222, str == null && this.L1 == j, 0L);
                    if (z5) {
                        z6 = true;
                    } else {
                        if (this.L1 != j) {
                            if (file2 == null || getMessagesController().M2 != hwbVar222) {
                                z8 = false;
                                zg2.e(this.currentAccount).s(this.L1, null, hwbVar222, this.s0, new vc((byte) 10));
                            } else {
                                tL_wallPaper = new TLRPC.TL_wallPaper();
                                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                                tL_wallPaper.settings = tL_wallPaperSettings;
                                tL_wallPaperSettings.intensity = (int) (hwbVar222.k * 100.0f);
                                tL_wallPaperSettings.blur = hwbVar222.i;
                                tL_wallPaperSettings.motion = hwbVar222.j;
                                tL_wallPaper.uploadingImage = file2.getAbsolutePath();
                                Bitmap createBitmap2 = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                                Canvas canvas2 = new Canvas(createBitmap2);
                                float max = Math.max(50.0f / this.z0.getMeasuredWidth(), 50.0f / this.z0.getMeasuredHeight());
                                canvas2.scale(max, max);
                                int measuredHeight = this.z0.getMeasuredHeight();
                                int measuredWidth = this.z0.getMeasuredWidth();
                                tyb tybVar = this.z0;
                                if (measuredHeight > measuredWidth) {
                                    f2 = f;
                                    canvas2.translate(f2, (-(tybVar.getMeasuredHeight() - this.z0.getMeasuredWidth())) / 2.0f);
                                } else {
                                    f2 = f;
                                    canvas2.translate((-(tybVar.getMeasuredWidth() - this.z0.getMeasuredHeight())) / 2.0f, f2);
                                }
                                float f5 = this.p1;
                                this.p1 = f2;
                                this.z0.draw(canvas2);
                                this.p1 = f5;
                                Utilities.blurBitmap(createBitmap2, 3);
                                tL_wallPaper.stripedThumb = createBitmap2;
                                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                                qfa.B(this.currentAccount);
                                tL_messageService.random_id = qfa.D();
                                tL_messageService.dialog_id = this.L1;
                                tL_messageService.unread = true;
                                tL_messageService.out = true;
                                int i12 = getUserConfig().i();
                                tL_messageService.id = i12;
                                tL_messageService.local_id = i12;
                                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.L1));
                                if (we2.T(M0)) {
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
                                arrayList.add(new pa7(this.currentAccount, tL_messageService, false, false));
                                new ArrayList().add(tL_messageService);
                                xi7.s1(this.currentAccount).A5(0, this.L1, arrayList);
                                if (this.L1 >= j) {
                                    TLRPC.UserFull Y12 = getMessagesController().Y1(this.L1);
                                    if (Y12 != null) {
                                        Y12.wallpaper = tL_wallPaper;
                                        dv7.f(this.currentAccount).k(dv7.G0, Long.valueOf(this.L1), Y12);
                                    }
                                } else {
                                    TLRPC.ChatFull N0 = getMessagesController().N0(-this.L1);
                                    if (N0 != null) {
                                        N0.wallpaper = tL_wallPaper;
                                        dv7 f6 = dv7.f(this.currentAccount);
                                        z8 = false;
                                        Object[] objArr = new Object[i];
                                        objArr[0] = N0;
                                        objArr[1] = 0;
                                        Boolean bool = Boolean.FALSE;
                                        objArr[2] = bool;
                                        objArr[3] = bool;
                                        f6.k(dv7.V, objArr);
                                    }
                                }
                                z8 = false;
                            }
                            this.f2 = true;
                            czb czbVar = this.K1;
                            if (czbVar != null) {
                                czbVar.a(tL_wallPaper);
                            }
                            finishFragment();
                            z7 = z8;
                            if (z7) {
                                czb czbVar2 = this.K1;
                                if (czbVar2 != null) {
                                    czbVar2.a(tL_wallPaper);
                                }
                                finishFragment();
                                return;
                            }
                            return;
                        }
                        nwb.b0 = getThemedColor(nwb.cd);
                        nwb.I.v("t".equals(hwbVar222.c) ? null : hwbVar222);
                        z6 = true;
                        nwb.u1(true);
                        if (!z4) {
                            vs5.z().N(Utilities.a(e.getAbsolutePath()) + "@100_100");
                        }
                    }
                    z7 = z6;
                    if (z7) {
                    }
                }
            }
            hwbVar222.k = this.n1;
            obj2 = this.D1;
            if (obj2 instanceof g5d) {
            }
            j2 = this.L1;
            hwbVar222.n = j2;
            if (j2 != j) {
                hwbVar222.t = Y1.wallpaper;
            }
            hwbVar222.o = z;
            xi7.s1(this.currentAccount).M4(file2, hwbVar222, str == null && this.L1 == j, 0L);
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
        hwb hwbVar2222 = new hwb();
        hwbVar2222.a = h2;
        hwbVar2222.b = h;
        hwbVar2222.c = str;
        hwbVar2222.i = this.H1;
        hwbVar2222.j = this.G1;
        hwbVar2222.d = i8;
        hwbVar2222.e = i4;
        hwbVar2222.f = i3;
        hwbVar2222.g = i5;
        hwbVar2222.h = i2;
        if (this.O1) {
        }
        hwbVar2222.k = this.n1;
        obj2 = this.D1;
        if (obj2 instanceof g5d) {
        }
        j2 = this.L1;
        hwbVar2222.n = j2;
        if (j2 != j) {
        }
        hwbVar2222.o = z;
        xi7.s1(this.currentAccount).M4(file2, hwbVar2222, str == null && this.L1 == j, 0L);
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
        nwb.o();
        dv7.e().n(this, dv7.E4);
        lwb lwbVar = this.w;
        if (b == 1) {
            if (this.i0) {
                lwbVar.c = this.y;
                lwbVar.d = this.E;
                lwbVar.e = this.F;
                lwbVar.f = this.G;
                lwbVar.g = this.H;
                lwbVar.h = this.I;
                lwbVar.i = this.J;
                lwbVar.j = this.K;
                lwbVar.k = this.L;
                lwbVar.l = this.M;
                lwbVar.m = this.N;
                lwbVar.n = this.Q;
                lwbVar.o = this.P;
                lwbVar.p = this.O;
            }
            nwb.z1(this.g0, false, true, false, false, false);
        } else {
            if (lwbVar != null) {
                nwb.z1(this.g0, false, this.j0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).W(false, false);
            if (this.j0) {
                mwb mwbVar = this.g0;
                if (mwbVar.b != null && nwb.H.get(mwbVar.k()) == null) {
                    new File(mwbVar.b).delete();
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
    public final boolean R0(boolean z) {
        if (this.b == 1) {
            lwb lwbVar = this.w;
            if (lwbVar.c == this.y && lwbVar.d == this.E && lwbVar.e == this.F && lwbVar.f == this.G && lwbVar.g == this.H && lwbVar.h == this.I && lwbVar.i == this.J && lwbVar.j == this.K && lwbVar.k == this.L && lwbVar.l == this.M && lwbVar.m == this.N && Math.abs(lwbVar.p - this.O) <= 0.001f && lwbVar.n == this.Q) {
                String str = lwbVar.o;
                TLRPC.TL_wallPaper tL_wallPaper = this.Y0;
                if (str.equals(tL_wallPaper != null ? tL_wallPaper.slug : "")) {
                    if (this.Y0 != null) {
                        if (lwbVar.q == this.G1) {
                        }
                    }
                }
            }
            if (!z) {
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = kh6.M0(2131745608, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.M0(2131745609, null);
            alertDialog$Builder.j(kh6.M0(2131745610, null), new txb(this, (byte) 3));
            alertDialog$Builder.g(kh6.M0(2131747246, null), new txb(this, (byte) 4));
            showDialog(deVar);
            return false;
        }
        return true;
    }

    public final void S0() {
        int themedColor;
        g72 g72Var = this.e;
        int i = 0;
        if (g72Var != null) {
            g72Var.I(getThemedColor(nwb.G8));
            this.e.O(getThemedColor(nwb.E8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(nwb.d6)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        dd0 dd0Var = this.E0;
        if (dd0Var != null) {
            dd0Var.invalidate();
        }
        if (this.r1 != null) {
            jq5 jq5Var = this.parentLayout;
            if (jq5Var == null || jq5Var.getBottomSheet() == null) {
                setNavigationBarColor(getThemedColor(nwb.h5));
            } else {
                this.parentLayout.getBottomSheet().H(getThemedColor(nwb.h5));
                if (this.b == 2 && this.L1 != 0) {
                    this.parentLayout.getBottomSheet().t0(-16777216);
                }
            }
        }
        if (this.L0 != null) {
            int i2 = 0;
            while (true) {
                j4d[] j4dVarArr = this.L0;
                if (i2 >= j4dVarArr.length) {
                    break;
                }
                j4d j4dVar = j4dVarArr[i2];
                if (j4dVar != null) {
                    j4dVar.invalidate();
                }
                i2++;
            }
        }
        if (this.M0 != null) {
            while (true) {
                j4d[] j4dVarArr2 = this.M0;
                if (i >= j4dVarArr2.length) {
                    break;
                }
                j4d j4dVar2 = j4dVarArr2[i];
                if (j4dVar2 != null) {
                    j4dVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.g2;
        if (textView != null) {
            lxb.X(textView, nwb.G6, this.a);
        }
        p pVar = this.X;
        if (pVar != null) {
            pVar.invalidate();
        }
        it4 it4Var = this.r0;
        if (it4Var != null) {
            it4Var.updateColors();
        }
    }

    public final int T0() {
        return we2.U(this.currentAccount, -this.L1) ? getMessagesController().n4.r2.f() : getMessagesController().n4.j2.f();
    }

    public final ArrayList U0() {
        c20 c20Var = new c20(this, (byte) 22);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.l0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.s8));
        arrayList.add(new nxb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.C8));
        arrayList.add(new nxb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.D8));
        arrayList.add(new nxb(this.u0, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var, nwb.G8));
        arrayList.add(new nxb(this.u0, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var, nwb.E8));
        p pVar = this.X;
        if (pVar != null) {
            t7 t7Var = pVar.J;
            EditTextBoldCursor[] editTextBoldCursorArr = pVar.F;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new nxb(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.L6));
                arrayList.add(new nxb(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.k6));
                arrayList.add(new nxb(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.l6));
            }
            arrayList.add(new nxb(pVar.G, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.I5));
            if (t7Var != null) {
                c20 c20Var2 = new c20(pVar, (byte) 5);
                arrayList.add(new nxb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var2, nwb.G6));
                arrayList.add(new nxb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var2, nwb.E8));
                arrayList.add(new nxb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var2, nwb.F8));
                arrayList.add(new nxb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var2, nwb.G8));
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
            awb awbVar = this.T;
            awb awbVar2 = this.V;
            arrayList.add(new nxb(this.w0, 0, new Class[]{vd2.class}, (Paint) null, new Drawable[]{awbVar, awbVar2}, (mxb) null, nwb.ub));
            arrayList.add(new nxb(this.w0, 0, new Class[]{vd2.class}, (Paint) null, new Drawable[]{awbVar, awbVar2}, (mxb) null, nwb.vb));
            arrayList.add(new nxb(this.w0, 0, new Class[]{vd2.class}, (Paint) null, new Drawable[]{awbVar, awbVar2}, (mxb) null, nwb.wb));
            arrayList.add(new nxb(this.w0, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Nd));
            arrayList.add(new nxb(this.w0, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Tb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((nxb) arrayList.get(i6)).n = this.a;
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
    
        r5 = nwb.D0(nwb.Fe);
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
    
        r5 = nwb.D0(nwb.Ge);
        r8 = r2.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0057, code lost:
    
        r5 = nwb.D0(nwb.He);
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
            lwb lwbVar = this.w;
            if (i == 1 || i == 2) {
                long j = this.K;
                if (j == 0) {
                    int D0 = nwb.D0(nwb.Ee);
                    int i2 = (int) lwbVar.j;
                    if (i2 == 0) {
                        i2 = D0;
                    }
                }
            }
            if (i == 1 || i == 3) {
                if (this.y == lwbVar.d) {
                    int i3 = lwbVar.e;
                    int i4 = this.F;
                    if (i4 == 0 ? i3 == 0 || i3 == lwbVar.c : i4 == i3) {
                        int i5 = lwbVar.f;
                        int i6 = this.G;
                        if (i6 == 0 ? i5 == 0 : i6 == i5) {
                            int i7 = lwbVar.g;
                            int i8 = this.H;
                            if (i8 == 0 ? i7 == 0 : i8 == i7) {
                                int i9 = lwbVar.h;
                                int i10 = this.I;
                                if (i10 == 0 ? i9 == 0 : i10 == i9) {
                                    if (this.J == lwbVar.i) {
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
        jq5 jq5Var = this.parentLayout;
        return (jq5Var == null || jq5Var.getBottomSheet() == null) ? false : true;
    }

    public final void X0() {
        rp0 rp0Var = this.S1;
        if (rp0Var != null) {
            rp0Var.invalidate();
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
                j4d[] j4dVarArr = this.L0;
                if (i3 >= j4dVarArr.length) {
                    break;
                }
                j4d j4dVar = j4dVarArr[i3];
                if (j4dVar != null) {
                    j4dVar.setDimAmount(this.O1 ? this.p1 * this.q1 : 0.0f);
                    this.L0[i3].invalidate();
                }
                i3++;
            }
        }
        if (this.p0 != null) {
            for (int i4 = 0; i4 < this.p0.getChildCount(); i4++) {
                View childAt = this.p0.getChildAt(i4);
                if (childAt instanceof pm1) {
                    i1((pm1) childAt);
                    childAt.invalidate();
                }
            }
        }
        if (this.w0 != null) {
            for (int i5 = 0; i5 < this.w0.getChildCount(); i5++) {
                View childAt2 = this.w0.getChildAt(i5);
                if (childAt2 instanceof pm1) {
                    i1((pm1) childAt2);
                    childAt2.invalidate();
                }
            }
        }
        uyb uybVar = this.B1;
        if (uybVar != null) {
            uybVar.invalidate();
        }
        uyb uybVar2 = this.C1;
        if (uybVar2 != null) {
            uybVar2.invalidate();
        }
        dd0 dd0Var = this.E0;
        if (dd0Var != null) {
            dd0Var.invalidate();
        }
    }

    public final void Y0(hi1 hi1Var) {
        if (getParentActivity() == null) {
            return;
        }
        fa6 fa6Var = new fa6(23, this.currentAccount, this.a, getParentActivity(), this);
        fa6Var.m1(hi1Var);
        fa6Var.l1(this.X1, true);
        fa6Var.n1(this.L1);
        if (!W0()) {
            fa6Var.H2 = new rxb(this, (byte) 1);
        }
        showDialog(fa6Var);
    }

    public final void Z0() {
        mwb mwbVar = nwb.M;
        if (mwbVar == null) {
            return;
        }
        int i = mwbVar.a0;
        lwb i2 = i >= 0 ? (lwb) mwbVar.b0.get(i) : mwbVar.i(false);
        if (this.w != null) {
            b1();
            nwb.z1(this.g0, true, false, false, false, false);
            if (nwb.M != null) {
                nwb.O = false;
                nwb.P = false;
                nwb.M = null;
            }
            nwb.t(this.g0, true, this.h0);
            ((ActionBarLayout) this.parentLayout).W(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).W(false, false);
            File file = new File(this.g0.b);
            mwb mwbVar2 = this.g0;
            nwb.u(file, mwbVar2.a, mwbVar2.G, false);
            xi7.s1(this.g0.F).J4(this.g0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.g0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            dv7.e().k(dv7.u4, mwbVar, i2, Boolean.valueOf(this.j0));
        }
        nwb.M1(eVar);
    }

    public final /* synthetic */ void a1(TLObject tLObject) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        boolean z = tLObject instanceof TL_account.TL_wallPapers;
        lwb lwbVar = this.w;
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
                        if (lwbVar != null && (str = lwbVar.o) != null && str.equals(tL_wallPaper2.slug)) {
                            this.Y0 = tL_wallPaper2;
                            g1(false);
                            o1();
                        } else if (lwbVar == null) {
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
            bzb bzbVar = this.S0;
            if (bzbVar != null) {
                bzbVar.f();
            }
            ml7.a0(this.currentAccount).r1(1, tL_wallPapers.wallpapers);
        }
        if (this.Y0 != null || lwbVar == null || TextUtils.isEmpty(lwbVar.o)) {
            return;
        }
        TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
        TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
        tL_inputWallPaperSlug.slug = lwbVar.o;
        getwallpaper.wallpaper = tL_inputWallPaperSlug;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(getwallpaper, new xxb(this, b)), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.i5));
        hashSet.add(Integer.valueOf(nwb.h5));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.ec));
        hashSet.add(Integer.valueOf(nwb.fe));
        hashSet.add(Integer.valueOf(nwb.jc));
        hashSet.add(Integer.valueOf(nwb.ee));
        hashSet.add(Integer.valueOf(nwb.Wb));
        hashSet.add(Integer.valueOf(nwb.Rd));
        hashSet.add(Integer.valueOf(nwb.Ub));
        hashSet.add(Integer.valueOf(nwb.Pd));
        hashSet.add(Integer.valueOf(nwb.Rb));
        hashSet.add(Integer.valueOf(nwb.Ld));
        hashSet.add(Integer.valueOf(nwb.jd));
        hashSet.add(Integer.valueOf(nwb.Db));
        hashSet.add(Integer.valueOf(nwb.Cb));
        hashSet.add(Integer.valueOf(nwb.Bb));
        hashSet.add(Integer.valueOf(nwb.Ab));
        hashSet.add(Integer.valueOf(nwb.Wc));
        hashSet.add(Integer.valueOf(nwb.Vc));
        hashSet.add(Integer.valueOf(nwb.tb));
        hashSet.add(Integer.valueOf(nwb.sb));
        hashSet.add(Integer.valueOf(nwb.rb));
        hashSet.add(Integer.valueOf(nwb.ta));
        hashSet.add(Integer.valueOf(nwb.Uc));
        hashSet.add(Integer.valueOf(nwb.ra));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.Kj));
        hashSet.add(Integer.valueOf(nwb.Ij));
        hashSet.add(Integer.valueOf(nwb.Je));
        hashSet.add(Integer.valueOf(nwb.Ke));
        hashSet.add(Integer.valueOf(nwb.s8));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.B8));
    }

    public final void b1() {
        TLRPC.TL_wallPaper tL_wallPaper;
        lwb lwbVar = this.w;
        if (lwbVar == null || TextUtils.isEmpty(lwbVar.o) || (tL_wallPaper = this.Y0) == null || tL_wallPaper.document == null) {
            return;
        }
        try {
            hf4.H(this.currentAccount);
            s4d.e(co5.c(lwbVar.o), new mgb(hf4.L(this.Y0.document, null, true, true), (byte) 3));
        } catch (Throwable th) {
            mf4.g(th, true);
        }
    }

    public final void c1() {
        d1(2, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (r7.pattern == false) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0fa3  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0e0e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0743  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0831  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x08b4  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x08fc  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x090c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x08cd  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0916 A[EDGE_INSN: B:247:0x0916->B:248:0x0916 BREAK  A[LOOP:2: B:197:0x082d->B:224:0x090c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x091d  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0a40  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0da0  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0daa  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0a4d  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0a3d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0827  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01a1 A[LOOP:0: B:44:0x019d->B:46:0x01a1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01cc A[EDGE_INSN: B:47:0x01cc->B:48:0x01cc BREAK  A[LOOP:0: B:44:0x019d->B:46:0x01a1], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0e0b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0e4b  */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v31 */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        boolean z;
        jq5 jq5Var;
        final byte b;
        byte b2;
        int i;
        tyb[] tybVarArr;
        boolean z2;
        int i2;
        float f;
        int i3;
        int i4;
        Object obj;
        int i5;
        byte b3;
        byte b4;
        int i6;
        final int i7;
        eyb eybVar;
        byte b5;
        byte b6;
        byte b7;
        final int i8;
        FrameLayout.LayoutParams e;
        float f2;
        float f3;
        ViewGroup[] viewGroupArr;
        mwb mwbVar;
        ?? r6;
        byte b8;
        final byte b9;
        jq5 jq5Var2;
        int i9;
        this.T.p = getResourceProvider();
        this.U.p = getResourceProvider();
        this.V.p = getResourceProvider();
        this.W.p = getResourceProvider();
        byte b10 = 1;
        this.hasOwnBackground = true;
        vyb vybVar = this.r1;
        byte b11 = 0;
        boolean z3 = (vybVar == null || this.L1 == 0) ? false : true;
        this.N1 = z3;
        if (z3) {
            Object obj2 = this.D1;
            if (!(obj2 instanceof h5d)) {
                if (obj2 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                    if (tL_wallPaper.document != null) {
                    }
                }
            }
            z = true;
            this.O1 = z;
            if (z) {
                this.q1 = vybVar.b() ? 1.0f : 0.0f;
            }
            jq5Var = this.parentLayout;
            if (jq5Var != null && ((ActionBarLayout) jq5Var).y()) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.o0 = new FrameLayout(context);
            b = 3;
            if (this.O1 && bna.R < 3) {
                bm.g3(new rxb(this, b), 2000L);
            }
            this.actionBar.x().a(0, R.drawable.outline_header_search).M().K(new pyb()).setSearchFieldHint(kh6.L0(2131745500));
            this.actionBar.setBackButtonDrawable(new a87());
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitle(kh6.L0(2131743758));
            rcb rcbVar = new rcb((byte) 4, context, this);
            this.o0 = rcbVar;
            lxb.h(nwb.d6, getResourceProvider(), rcbVar);
            this.o0.addView(this.actionBar, k1f.c(-2.0f, -1));
            hf9 hf9Var = new hf9(context);
            this.p0 = hf9Var;
            hf9Var.setVerticalScrollBarEnabled(true);
            this.p0.setItemAnimator(null);
            this.p0.setLayoutAnimation(null);
            this.p0.setLayoutManager(new ra6(1, false));
            final byte b12 = 2;
            this.p0.setVerticalScrollbarPosition(!kh6.a0 ? 1 : 2);
            hf9 hf9Var2 = this.p0;
            b2 = this.b;
            hf9Var2.setPadding(0, 0, 0, bm.M(b2 == 0 ? 12.0f : 0.0f));
            this.p0.setOnItemClickListener(new m5(b11));
            this.o0.addView(this.p0, k1f.e(-1, -1, 51));
            it4 it4Var = new it4(context, this.resourceProvider);
            this.r0 = it4Var;
            it4Var.setImageResource(R.drawable.floating_pencil);
            this.o0.addView(this.r0, it4.b());
            a40 a40Var = new a40(context);
            this.q0 = a40Var;
            this.p0.setAdapter(a40Var);
            this.v0 = new m7(b, context, this);
            this.x0 = new zyb(this, context);
            this.u0 = createActionBar(context);
            if (bm.R1()) {
                this.u0.setOccupyStatusBar(false);
            }
            this.u0.setBackButtonDrawable(new oe0(false));
            this.u0.setActionBarMenuOnItemClick(new syb(this));
            i = 0;
            while (true) {
                tybVarArr = this.y0;
                if (i < 2) {
                    break;
                }
                tybVarArr[i] = new tyb(this, (Activity) getContext());
                this.v0.addView(tybVarArr[i], k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                i++;
            }
            tyb tybVar = tybVarArr[0];
            this.z0 = tybVar;
            tybVar.setVisibility(0);
            tybVarArr[1].setVisibility(8);
            if (b2 == 2) {
                this.z0.getImageReceiver().h1 = new txb(this, b11);
            }
            z2 = this.x0.e;
            byte b13 = 5;
            mwb mwbVar2 = this.g0;
            if (!z2) {
                this.u0.setTitle("Telegram Beta Chat");
                this.u0.setSubtitle(kh6.G(505, "Members", new Object[0]));
            } else if (b2 == 2) {
                long j = this.L1;
                a aVar = this.u0;
                if (j != 0) {
                    aVar.setTitle(kh6.L0(2131742443));
                } else {
                    aVar.setTitle(kh6.L0(2131753726));
                }
                s6 x = this.u0.x();
                Object obj3 = this.D1;
                if ((obj3 instanceof h5d) && ((h5d) obj3).e != null) {
                    x.a(7, R.drawable.msg_header_draw);
                }
                if (this.L1 == 0) {
                    boolean z4 = o21.a;
                    Object obj4 = this.D1;
                    if (((obj4 instanceof g5d) && !"d".equals(((g5d) obj4).a)) || (this.D1 instanceof TLRPC.TL_wallPaper)) {
                        x.a(5, R.drawable.msg_header_share);
                    }
                }
                if (this.L1 != 0 && this.N1) {
                    ia9 ia9Var = new ia9(R.raw.sun, bm.M(28.0f), bm.M(28.0f), true, null);
                    this.P1 = ia9Var;
                    this.Q1 = x.d(6, ia9Var);
                    this.P1.h = true;
                    vyb vybVar2 = this.r1;
                    if (vybVar2 == null || vybVar2.b()) {
                        this.P1.I(35);
                        this.P1.L(36);
                    } else {
                        this.P1.L(0);
                        this.P1.I(0);
                    }
                    this.P1.a0 = true;
                    int v0 = nwb.v0(nwb.J9);
                    this.P1.M(v0, "Sunny");
                    this.P1.M(v0, "Path 6");
                    this.P1.M(v0, "Path");
                    this.P1.M(v0, "Path 5");
                    this.P1.j();
                }
            } else if (b2 == 1) {
                s6 x2 = this.u0.x();
                this.f = x2.e(4, kh6.L0(2131745610));
                g72 g72Var = new g72(this, context, x2);
                this.e = g72Var;
                g72Var.setSubMenuOpenSide(1);
                this.e.g(2, kh6.L0(2131751974));
                this.e.g(1, kh6.L0(2131751973));
                this.e.g(3, kh6.L0(2131751972));
                g72 g72Var2 = this.e;
                g72Var2.S = false;
                g72Var2.setForceSmoothKeyboard(true);
                this.u0.addView(this.e, k1f.d(-2, -1.0f, 51, bm.R1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
                this.e.setOnClickListener(new View.OnClickListener(this) { // from class: sxb
                    public final /* synthetic */ dzb b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b14 = b12;
                        dzb dzbVar = this.b;
                        switch (b14) {
                            case 0:
                                dzbVar.P0(false);
                                break;
                            case 1:
                                dzbVar.Z0();
                                break;
                            case 2:
                                dzbVar.e.U(null, null);
                                break;
                            case 3:
                                dzbVar.O0(false);
                                break;
                            default:
                                dzbVar.O0(true);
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
                int i10 = nwb.A8;
                lxb.X(textView2, i10, getResourceProvider());
                this.h.setTypeface(bm.o());
                this.h.setText(kh6.L0(2131751973));
                Drawable mutate = context.getResources().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                lxb.x(this.h, mutate, i10, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                this.h.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
                this.h.setCompoundDrawablePadding(bm.M(4.0f));
                this.h.setPadding(0, 0, bm.M(10.0f), 0);
                this.e.addView(this.h, k1f.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 1.0f));
            } else {
                TLRPC.TL_theme tL_theme = mwbVar2.G;
                String l = tL_theme != null ? tL_theme.title : mwbVar2.l();
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf >= 0) {
                    l = l.substring(0, lastIndexOf);
                }
                this.u0.setTitle(l);
                TLRPC.TL_theme tL_theme2 = mwbVar2.G;
                if (tL_theme2 == null || (i2 = tL_theme2.installs_count) <= 0) {
                    this.u0.setSubtitle(kh6.w((System.currentTimeMillis() / 1000) - 3600, null));
                } else {
                    this.u0.setSubtitle(kh6.G(i2, "ThemeInstallCount", new Object[0]));
                }
            }
            this.w0 = new zxb(this, context);
            ayb aybVar = new ayb(this);
            aybVar.C = false;
            this.w0.setItemAnimator(aybVar);
            this.w0.setVerticalScrollBarEnabled(true);
            this.w0.setOverScrollMode(2);
            zxb zxbVar = this.w0;
            if (b2 != 2) {
                zxbVar.setPadding(0, bm.M(4.0f), 0, (bm.M(72 + ((this.M1 || this.L1 <= 0) ? 0 : 58)) - 12) + (W0() ? bm.n : 0));
            } else if (b2 == 1) {
                zxbVar.setPadding(0, bm.M(4.0f), 0, bm.M(16.0f));
            } else {
                zxbVar.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
            }
            this.w0.setClipToPadding(false);
            this.w0.setLayoutManager(new ra6(1, true));
            this.w0.setVerticalScrollbarPosition(!kh6.a0 ? 1 : 2);
            m7 m7Var = this.v0;
            zxb zxbVar2 = this.w0;
            if (b2 != 1) {
                m7Var.addView(zxbVar2, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 273.0f));
                this.w0.setOnItemClickListener(new txb(this, b10));
                f = 16.0f;
                i3 = -1;
            } else {
                f = 16.0f;
                i3 = -1;
                m7Var.addView(zxbVar2, k1f.e(-1, -1, 51));
            }
            this.w0.setOnScrollListener(new c7b(this, b13));
            this.v0.addView(this.u0, k1f.c(-2.0f, i3));
            w4d w4dVar = new w4d(context);
            this.x1 = w4dVar;
            w4dVar.n = new txb(this, b12);
            lwb lwbVar = this.w;
            if (b2 != 1 || b2 == 2) {
                if (b2 != 2) {
                    dd0 dd0Var = new dd0(this, context, W0());
                    this.E0 = dd0Var;
                    dd0Var.setWillNotDraw(false);
                    i4 = 2;
                    this.E0.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f) + (W0() ? bm.n : 0));
                    this.v0.addView(this.E0, k1f.e(-1, 0, 81));
                    uyb uybVar = new uyb(this, context);
                    this.B1 = uybVar;
                    w7f.b(uybVar, 0.033f, 1.2f);
                    m1(false);
                    this.B1.setOnClickListener(new View.OnClickListener(this) { // from class: sxb
                        public final /* synthetic */ dzb b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b14 = b;
                            dzb dzbVar = this.b;
                            switch (b14) {
                                case 0:
                                    dzbVar.P0(false);
                                    break;
                                case 1:
                                    dzbVar.Z0();
                                    break;
                                case 2:
                                    dzbVar.e.U(null, null);
                                    break;
                                case 3:
                                    dzbVar.O0(false);
                                    break;
                                default:
                                    dzbVar.O0(true);
                                    break;
                            }
                        }
                    });
                    if (this.L1 <= 0 || this.M1 || this.s0 != null) {
                        this.E0.addView(this.B1, k1f.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    } else {
                        uyb uybVar2 = new uyb(this, context);
                        this.C1 = uybVar2;
                        w7f.b(uybVar2, 0.033f, 1.2f);
                        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.L1));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
                        if (!getUserConfig().p()) {
                            spannableStringBuilder.append((CharSequence) "l ");
                            spannableStringBuilder.setSpan(new wo2(R.drawable.msg_mini_lock3), 0, 1, 33);
                        }
                        spannableStringBuilder.append((CharSequence) kh6.Z(2131754196, bkc.r(X1)));
                        this.C1.c(spannableStringBuilder);
                        try {
                            uyb uybVar3 = this.C1;
                            uybVar3.c(dy3.l(uybVar3.a(), this.C1.a.g(), false));
                        } catch (Exception unused) {
                        }
                        final byte b14 = 4;
                        this.C1.setOnClickListener(new View.OnClickListener(this) { // from class: sxb
                            public final /* synthetic */ dzb b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b142 = b14;
                                dzb dzbVar = this.b;
                                switch (b142) {
                                    case 0:
                                        dzbVar.P0(false);
                                        break;
                                    case 1:
                                        dzbVar.Z0();
                                        break;
                                    case 2:
                                        dzbVar.e.U(null, null);
                                        break;
                                    case 3:
                                        dzbVar.O0(false);
                                        break;
                                    default:
                                        dzbVar.O0(true);
                                        break;
                                }
                            }
                        });
                        this.E0.addView(this.B1, k1f.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 58.0f));
                        this.E0.addView(this.C1, k1f.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    }
                    if (this.O1) {
                        rp0 rp0Var = new rp0(this, (Activity) getContext());
                        this.S1 = rp0Var;
                        rp0Var.setPadding(bm.M(f), bm.M(f), bm.M(f), bm.M(f));
                        this.v0.addView(this.S1, k1f.e(dv7.y3, 76, 49));
                        byb bybVar = new byb(getContext(), 3);
                        this.T1 = bybVar;
                        bybVar.c(this.p1);
                        this.T1.b();
                        byb bybVar2 = this.T1;
                        bybVar2.h = new uxb(this, b11);
                        this.S1.addView(bybVar2);
                        vyb vybVar3 = this.r1;
                        if (vybVar3 != null) {
                            this.T1.setVisibility(vybVar3.b() ? 0 : 8);
                            this.T1.setAlpha(this.r1.b() ? 1.0f : 0.0f);
                            this.T1.c(this.r1.b() ? this.p1 : 0.0f);
                        }
                    }
                } else {
                    i4 = 2;
                }
                Rect rect = new Rect();
                Drawable e2 = k10.e(context, R.drawable.sheet_shadow_round);
                this.r = e2;
                e2.getPadding(rect);
                Drawable drawable = this.r;
                int themedColor = getThemedColor(nwb.d6);
                this.s = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                op9.p(new TextPaint(1), bm.M(14.0f));
                obj = this.D1;
                if (b2 != 1 || (obj instanceof g5d)) {
                    if ((obj instanceof g5d) || !"d".equals(((g5d) obj).a)) {
                        i5 = 3;
                        String[] strArr = new String[i5];
                        int[] iArr = new int[i5];
                        this.L0 = new j4d[i5];
                        if (i5 != 0) {
                            this.A0 = new FrameLayout(context);
                            if (b2 == 1 || (this.D1 instanceof g5d)) {
                                strArr[0] = kh6.L0(2131753730);
                                strArr[1] = kh6.L0(2131753727);
                                strArr[i4] = kh6.L0(2131753728);
                            } else {
                                strArr[0] = kh6.L0(2131753735);
                                strArr[1] = kh6.L0(2131753728);
                            }
                            i6 = 0;
                            int i11 = 0;
                            while (true) {
                                b3 = b10;
                                if (i11 >= i5) {
                                    break;
                                }
                                int ceil = (int) Math.ceil(r11.measureText(strArr[i11]));
                                iArr[i11] = ceil;
                                i6 = Math.max(i6, ceil);
                                i11++;
                                b10 = b3;
                                b2 = b2;
                            }
                            b4 = b2;
                            cyb cybVar = new cyb(this, context, (byte) 0);
                            this.F0 = cybVar;
                            cybVar.setWillNotDraw(false);
                            this.F0.setVisibility(this.d1 != 0 ? 0 : 4);
                            this.F0.setScaleX(this.d1 != 0 ? 1.0f : 0.1f);
                            this.F0.setScaleY(this.d1 != 0 ? 1.0f : 0.1f);
                            this.F0.setAlpha(this.d1 != 0 ? 1.0f : 0.0f);
                            this.F0.setTag(this.d1 != 0 ? Integer.valueOf(b3) : null);
                            this.A0.addView(this.F0, k1f.e(48, 48, 17));
                            this.F0.setOnClickListener(new dyb(this, b11));
                            ImageView imageView = new ImageView(context);
                            this.H0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.H0.setImageResource(R.drawable.bg_rotate_large);
                            this.F0.addView(this.H0, k1f.e(-2, -2, 17));
                        } else {
                            b3 = 1;
                            b4 = b2;
                            i6 = 0;
                        }
                        i7 = 0;
                        while (true) {
                            eybVar = this.a;
                            if (i7 >= i5) {
                                break;
                            }
                            byte b15 = b4;
                            this.L0[i7] = new j4d(context, ((b15 == b3 || (this.D1 instanceof g5d)) && i7 == 0) ? false : true, this.z0, eybVar);
                            this.L0[i7].setBackgroundColor(this.b1);
                            j4d j4dVar = this.L0[i7];
                            String str = strArr[i7];
                            int i12 = iArr[i7];
                            j4dVar.f = str;
                            j4dVar.h = i12;
                            j4dVar.n = i6;
                            int i13 = 1;
                            if (b15 != 1) {
                                if (this.D1 instanceof g5d) {
                                    i13 = 1;
                                } else {
                                    j4dVar.a(i7 == 0 ? this.H1 : this.G1, false);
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
                                    final j4d j4dVar2 = this.L0[i7];
                                    final byte b16 = 0;
                                    j4dVar2.setOnClickListener(new View.OnClickListener(this) { // from class: vxb
                                        public final /* synthetic */ dzb b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b17 = b16;
                                            j4d j4dVar3 = j4dVar2;
                                            int i14 = i7;
                                            dzb dzbVar = this.b;
                                            switch (b17) {
                                                case 0:
                                                    byte b18 = dzbVar.b;
                                                    FrameLayout[] frameLayoutArr = dzbVar.N0;
                                                    if (dzbVar.A0.getAlpha() == 1.0f && dzbVar.t1 == null) {
                                                        if ((b18 != 1 && !(dzbVar.D1 instanceof g5d)) || i14 != 2) {
                                                            if (i14 != 1 || (b18 != 1 && !(dzbVar.D1 instanceof g5d))) {
                                                                if (!(dzbVar.D1 instanceof g5d)) {
                                                                    if (b18 != 1) {
                                                                        j4dVar3.a(!j4dVar3.s, true);
                                                                        boolean z5 = j4dVar3.s;
                                                                        if (i14 != 0) {
                                                                            dzbVar.G1 = z5;
                                                                            dzbVar.x1.b(z5);
                                                                            dzbVar.N0();
                                                                            break;
                                                                        } else {
                                                                            dzbVar.H1 = z5;
                                                                            if (z5) {
                                                                                dzbVar.z0.getImageReceiver().V0 = true;
                                                                            }
                                                                            dzbVar.n1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    dzbVar.k1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (dzbVar.L0[1].s) {
                                                                    dzbVar.a1 = dzbVar.Y0;
                                                                    dzbVar.z0.setImageDrawable(null);
                                                                    dzbVar.Y0 = null;
                                                                    dzbVar.G1 = false;
                                                                    dzbVar.o1();
                                                                    dzbVar.N0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b18 == 1) {
                                                                            dzbVar.k1(0, true, true);
                                                                        } else {
                                                                            dzbVar.k1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    dzbVar.e1(dzbVar.a1 != null ? -1 : 0);
                                                                    if (b18 == 1) {
                                                                        dzbVar.k1(1, true, true);
                                                                    } else {
                                                                        dzbVar.k1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                dzbVar.L0[1].a(dzbVar.Y0 != null, true);
                                                                dzbVar.s1();
                                                                dzbVar.R0.m1();
                                                                dzbVar.q1();
                                                                break;
                                                            }
                                                        } else {
                                                            j4dVar3.a(!j4dVar3.s, true);
                                                            boolean z6 = j4dVar3.s;
                                                            dzbVar.G1 = z6;
                                                            dzbVar.x1.b(z6);
                                                            dzbVar.N0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (dzbVar.B0.getAlpha() == 1.0f && i14 == 0) {
                                                        j4dVar3.a(!j4dVar3.s, true);
                                                        dzbVar.w.i = j4dVar3.s;
                                                        nwb.t1(true, true);
                                                        dzbVar.w0.m1();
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
                                    b4 = b15;
                                    i4 = 2;
                                    b3 = 1;
                                }
                            }
                            if (i7 == i13) {
                                j4dVar.a((this.Y0 == null && (lwbVar == null || TextUtils.isEmpty(lwbVar.o))) ? false : true, false);
                            } else if (i7 == i4) {
                                j4dVar.a(this.G1, false);
                            }
                            int M2 = bm.M(56.0f) + i6;
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(M2, -2);
                            layoutParams2.gravity = 17;
                            if (i5 != 3) {
                            }
                            this.A0.addView(this.L0[i7], layoutParams2);
                            final j4d j4dVar22 = this.L0[i7];
                            final byte b162 = 0;
                            j4dVar22.setOnClickListener(new View.OnClickListener(this) { // from class: vxb
                                public final /* synthetic */ dzb b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b17 = b162;
                                    j4d j4dVar3 = j4dVar22;
                                    int i14 = i7;
                                    dzb dzbVar = this.b;
                                    switch (b17) {
                                        case 0:
                                            byte b18 = dzbVar.b;
                                            FrameLayout[] frameLayoutArr = dzbVar.N0;
                                            if (dzbVar.A0.getAlpha() == 1.0f && dzbVar.t1 == null) {
                                                if ((b18 != 1 && !(dzbVar.D1 instanceof g5d)) || i14 != 2) {
                                                    if (i14 != 1 || (b18 != 1 && !(dzbVar.D1 instanceof g5d))) {
                                                        if (!(dzbVar.D1 instanceof g5d)) {
                                                            if (b18 != 1) {
                                                                j4dVar3.a(!j4dVar3.s, true);
                                                                boolean z5 = j4dVar3.s;
                                                                if (i14 != 0) {
                                                                    dzbVar.G1 = z5;
                                                                    dzbVar.x1.b(z5);
                                                                    dzbVar.N0();
                                                                    break;
                                                                } else {
                                                                    dzbVar.H1 = z5;
                                                                    if (z5) {
                                                                        dzbVar.z0.getImageReceiver().V0 = true;
                                                                    }
                                                                    dzbVar.n1();
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            dzbVar.k1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                            break;
                                                        }
                                                    } else {
                                                        if (dzbVar.L0[1].s) {
                                                            dzbVar.a1 = dzbVar.Y0;
                                                            dzbVar.z0.setImageDrawable(null);
                                                            dzbVar.Y0 = null;
                                                            dzbVar.G1 = false;
                                                            dzbVar.o1();
                                                            dzbVar.N0();
                                                            if (frameLayoutArr[1].getVisibility() == 0) {
                                                                if (b18 == 1) {
                                                                    dzbVar.k1(0, true, true);
                                                                } else {
                                                                    dzbVar.k1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                                }
                                                            }
                                                        } else {
                                                            dzbVar.e1(dzbVar.a1 != null ? -1 : 0);
                                                            if (b18 == 1) {
                                                                dzbVar.k1(1, true, true);
                                                            } else {
                                                                dzbVar.k1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                            }
                                                        }
                                                        dzbVar.L0[1].a(dzbVar.Y0 != null, true);
                                                        dzbVar.s1();
                                                        dzbVar.R0.m1();
                                                        dzbVar.q1();
                                                        break;
                                                    }
                                                } else {
                                                    j4dVar3.a(!j4dVar3.s, true);
                                                    boolean z6 = j4dVar3.s;
                                                    dzbVar.G1 = z6;
                                                    dzbVar.x1.b(z6);
                                                    dzbVar.N0();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (dzbVar.B0.getAlpha() == 1.0f && i14 == 0) {
                                                j4dVar3.a(!j4dVar3.s, true);
                                                dzbVar.w.i = j4dVar3.s;
                                                nwb.t1(true, true);
                                                dzbVar.w0.m1();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            if (i7 != 2) {
                            }
                            i7++;
                            b4 = b15;
                            i4 = 2;
                            b3 = 1;
                        }
                        b5 = b3;
                        b6 = b4;
                        if (b6 == b5) {
                            int[] iArr2 = new int[2];
                            this.M0 = new j4d[2];
                            this.B0 = new FrameLayout(context);
                            String[] strArr2 = {kh6.L0(2131753737), kh6.L0(2131753730)};
                            int i14 = 0;
                            int i15 = 0;
                            for (int i16 = 2; i14 < i16; i16 = 2) {
                                int ceil2 = (int) Math.ceil(r11.measureText(strArr2[i14]));
                                iArr2[i14] = ceil2;
                                i15 = Math.max(i15, ceil2);
                                i14++;
                            }
                            if (lwbVar != null) {
                                cyb cybVar2 = new cyb(this, context, (byte) 1);
                                this.G0 = cybVar2;
                                cybVar2.setWillNotDraw(false);
                                this.G0.setVisibility(lwbVar.f != 0 ? 0 : 4);
                                this.G0.setScaleX(lwbVar.f != 0 ? 1.0f : 0.1f);
                                this.G0.setScaleY(lwbVar.f != 0 ? 1.0f : 0.1f);
                                this.G0.setAlpha(lwbVar.f != 0 ? 1.0f : 0.0f);
                                this.B0.addView(this.G0, k1f.e(48, 48, 17));
                                this.G0.setOnClickListener(new dyb(this, (byte) 1));
                                ImageView imageView2 = new ImageView(context);
                                this.I0 = imageView2;
                                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                                this.I0.setImageResource(R.drawable.bg_rotate_large);
                                this.G0.addView(this.I0, k1f.e(-2, -2, 17));
                                final int i17 = 0;
                                while (i17 < 2) {
                                    this.M0[i17] = new j4d(context, i17 == 0, this.z0, eybVar);
                                    j4d j4dVar3 = this.M0[i17];
                                    String str2 = strArr2[i17];
                                    int i18 = iArr2[i17];
                                    j4dVar3.f = str2;
                                    j4dVar3.h = i18;
                                    j4dVar3.n = i15;
                                    if (i17 == 0) {
                                        j4dVar3.a(lwbVar.i, false);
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
                                    final j4d j4dVar4 = this.M0[i17];
                                    final byte b17 = 1;
                                    j4dVar4.setOnClickListener(new View.OnClickListener(this) { // from class: vxb
                                        public final /* synthetic */ dzb b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b172 = b17;
                                            j4d j4dVar32 = j4dVar4;
                                            int i142 = i17;
                                            dzb dzbVar = this.b;
                                            switch (b172) {
                                                case 0:
                                                    byte b18 = dzbVar.b;
                                                    FrameLayout[] frameLayoutArr = dzbVar.N0;
                                                    if (dzbVar.A0.getAlpha() == 1.0f && dzbVar.t1 == null) {
                                                        if ((b18 != 1 && !(dzbVar.D1 instanceof g5d)) || i142 != 2) {
                                                            if (i142 != 1 || (b18 != 1 && !(dzbVar.D1 instanceof g5d))) {
                                                                if (!(dzbVar.D1 instanceof g5d)) {
                                                                    if (b18 != 1) {
                                                                        j4dVar32.a(!j4dVar32.s, true);
                                                                        boolean z5 = j4dVar32.s;
                                                                        if (i142 != 0) {
                                                                            dzbVar.G1 = z5;
                                                                            dzbVar.x1.b(z5);
                                                                            dzbVar.N0();
                                                                            break;
                                                                        } else {
                                                                            dzbVar.H1 = z5;
                                                                            if (z5) {
                                                                                dzbVar.z0.getImageReceiver().V0 = true;
                                                                            }
                                                                            dzbVar.n1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    dzbVar.k1(i142, frameLayoutArr[i142].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (dzbVar.L0[1].s) {
                                                                    dzbVar.a1 = dzbVar.Y0;
                                                                    dzbVar.z0.setImageDrawable(null);
                                                                    dzbVar.Y0 = null;
                                                                    dzbVar.G1 = false;
                                                                    dzbVar.o1();
                                                                    dzbVar.N0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b18 == 1) {
                                                                            dzbVar.k1(0, true, true);
                                                                        } else {
                                                                            dzbVar.k1(i142, frameLayoutArr[i142].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    dzbVar.e1(dzbVar.a1 != null ? -1 : 0);
                                                                    if (b18 == 1) {
                                                                        dzbVar.k1(1, true, true);
                                                                    } else {
                                                                        dzbVar.k1(i142, frameLayoutArr[i142].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                dzbVar.L0[1].a(dzbVar.Y0 != null, true);
                                                                dzbVar.s1();
                                                                dzbVar.R0.m1();
                                                                dzbVar.q1();
                                                                break;
                                                            }
                                                        } else {
                                                            j4dVar32.a(!j4dVar32.s, true);
                                                            boolean z6 = j4dVar32.s;
                                                            dzbVar.G1 = z6;
                                                            dzbVar.x1.b(z6);
                                                            dzbVar.N0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (dzbVar.B0.getAlpha() == 1.0f && i142 == 0) {
                                                        j4dVar32.a(!j4dVar32.s, true);
                                                        dzbVar.w.i = j4dVar32.s;
                                                        nwb.t1(true, true);
                                                        dzbVar.w0.m1();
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
                        if (b6 != b7 || (this.D1 instanceof g5d)) {
                            this.H1 = false;
                            i8 = 0;
                            while (i8 < 2) {
                                fyb fybVar = new fyb(this, context, i8, rect);
                                ViewGroup[] viewGroupArr2 = this.N0;
                                viewGroupArr2[i8] = fybVar;
                                if (i8 == 1 || b6 == 2) {
                                    fybVar.setVisibility(4);
                                }
                                viewGroupArr2[i8].setWillNotDraw(false);
                                int i19 = dv7.v4;
                                int i20 = dv7.m5;
                                if (b6 == 2) {
                                    if (i8 == 0) {
                                        i20 = 321;
                                    }
                                    e = k1f.e(-1, i20, 83);
                                } else {
                                    if (i8 == 0) {
                                        i20 = 273;
                                    }
                                    e = k1f.e(-1, i20, 83);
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
                                if (W0()) {
                                    e.height += bm.n;
                                }
                                if (i8 == 0) {
                                    Drawable drawable2 = this.r;
                                    Rect rect2 = bm.Q;
                                    drawable2.getPadding(rect2);
                                    e.height = bm.M(12.0f) + rect2.top + e.height;
                                }
                                viewGroupArr2[i8].setPadding(0, i8 == 0 ? bm.M(12.0f) + rect.top : 0, 0, W0() ? bm.n : 0);
                                this.v0.addView(viewGroupArr2[i8], e);
                                if (i8 == 1 || b6 == 2) {
                                    gyb gybVar = new gyb(this, context, (byte) 0);
                                    ViewGroup[] viewGroupArr3 = this.Q0;
                                    viewGroupArr3[i8] = gybVar;
                                    gybVar.setWillNotDraw(false);
                                    viewGroupArr3[i8].setPadding(0, bm.M(3.0f), 0, 0);
                                    viewGroupArr3[i8].setClickable(true);
                                    f3 = 21.0f;
                                    viewGroupArr2[i8].addView(viewGroupArr3[i8], k1f.e(-1, 51, 80));
                                    TextView textView3 = new TextView(context);
                                    TextView[] textViewArr = this.O0;
                                    textViewArr[i8] = textView3;
                                    textView3.setTextSize(1, 15.0f);
                                    textViewArr[i8].setTypeface(bm.o());
                                    TextView textView4 = textViewArr[i8];
                                    int i21 = nwb.sf;
                                    lxb.X(textView4, i21, getResourceProvider());
                                    textViewArr[i8].setText(kh6.L0(2131752563));
                                    textViewArr[i8].setGravity(17);
                                    textViewArr[i8].setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
                                    TextView textView5 = textViewArr[i8];
                                    int i22 = nwb.i6;
                                    viewGroupArr = viewGroupArr2;
                                    lxb.R(textView5, nwb.e0(getThemedColor(i22), 0), null, lxb.M(i22), getResourceProvider());
                                    mwbVar = mwbVar2;
                                    viewGroupArr3[i8].addView(textViewArr[i8], k1f.e(-2, -1, 51));
                                    TextView textView6 = textViewArr[i8];
                                    final byte b18 = 0;
                                    textView6.setOnClickListener(new View.OnClickListener(this) { // from class: yxb
                                        public final /* synthetic */ dzb b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b19 = b18;
                                            int i23 = i8;
                                            dzb dzbVar = this.b;
                                            switch (b19) {
                                                case 0:
                                                    if (dzbVar.t1 == null) {
                                                        if (i23 == 0) {
                                                            dzbVar.j1 = dzbVar.k1;
                                                            dzbVar.f1(dzbVar.i1, 3, true);
                                                            dzbVar.f1(dzbVar.h1, 2, true);
                                                            dzbVar.f1(dzbVar.g1, 1, true);
                                                            dzbVar.f1(dzbVar.c1, 0, true);
                                                        } else {
                                                            TLRPC.TL_wallPaper tL_wallPaper2 = dzbVar.Z0;
                                                            dzbVar.Y0 = tL_wallPaper2;
                                                            tyb tybVar2 = dzbVar.z0;
                                                            if (tL_wallPaper2 == null) {
                                                                tybVar2.setImageDrawable(null);
                                                            } else {
                                                                ws5 b20 = ws5.b(tL_wallPaper2.document);
                                                                String str3 = dzbVar.I1;
                                                                TLRPC.TL_wallPaper tL_wallPaper3 = dzbVar.Y0;
                                                                tybVar2.i(1, tL_wallPaper3.document.size, b20, null, tL_wallPaper3, str3, null, "jpg");
                                                            }
                                                            dzbVar.L0[1].a(dzbVar.Y0 != null, false);
                                                            float f4 = dzbVar.o1;
                                                            dzbVar.n1 = f4;
                                                            dzbVar.V0.setProgress(f4);
                                                            dzbVar.z0.getImageReceiver().setAlpha(dzbVar.n1);
                                                            dzbVar.o1();
                                                            dzbVar.s1();
                                                        }
                                                        if (dzbVar.b != 2) {
                                                            if (dzbVar.Y0 == null) {
                                                                if (dzbVar.G1) {
                                                                    dzbVar.G1 = false;
                                                                    dzbVar.L0[0].a(false, true);
                                                                    dzbVar.N0();
                                                                }
                                                                dzbVar.q1();
                                                            }
                                                            dzbVar.k1(0, true, true);
                                                            break;
                                                        } else {
                                                            dzbVar.k1(i23, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (dzbVar.t1 == null) {
                                                        if (dzbVar.b != 2) {
                                                            dzbVar.k1(0, true, true);
                                                            break;
                                                        } else {
                                                            dzbVar.k1(i23, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    TextView textView7 = new TextView(context);
                                    TextView[] textViewArr2 = this.P0;
                                    textViewArr2[i8] = textView7;
                                    textView7.setTextSize(1, 15.0f);
                                    textViewArr2[i8].setTypeface(bm.o());
                                    lxb.X(textViewArr2[i8], i21, getResourceProvider());
                                    textViewArr2[i8].setText(kh6.L0(2131754201));
                                    textViewArr2[i8].setGravity(17);
                                    textViewArr2[i8].setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
                                    lxb.R(textViewArr2[i8], nwb.e0(getThemedColor(i22), 0), null, lxb.M(i22), getResourceProvider());
                                    viewGroupArr3[i8].addView(textViewArr2[i8], k1f.e(-2, -1, 53));
                                    TextView textView8 = textViewArr2[i8];
                                    r6 = 1;
                                    final char c = 1 == true ? 1 : 0;
                                    textView8.setOnClickListener(new View.OnClickListener(this) { // from class: yxb
                                        public final /* synthetic */ dzb b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b19 = c;
                                            int i23 = i8;
                                            dzb dzbVar = this.b;
                                            switch (b19) {
                                                case 0:
                                                    if (dzbVar.t1 == null) {
                                                        if (i23 == 0) {
                                                            dzbVar.j1 = dzbVar.k1;
                                                            dzbVar.f1(dzbVar.i1, 3, true);
                                                            dzbVar.f1(dzbVar.h1, 2, true);
                                                            dzbVar.f1(dzbVar.g1, 1, true);
                                                            dzbVar.f1(dzbVar.c1, 0, true);
                                                        } else {
                                                            TLRPC.TL_wallPaper tL_wallPaper2 = dzbVar.Z0;
                                                            dzbVar.Y0 = tL_wallPaper2;
                                                            tyb tybVar2 = dzbVar.z0;
                                                            if (tL_wallPaper2 == null) {
                                                                tybVar2.setImageDrawable(null);
                                                            } else {
                                                                ws5 b20 = ws5.b(tL_wallPaper2.document);
                                                                String str3 = dzbVar.I1;
                                                                TLRPC.TL_wallPaper tL_wallPaper3 = dzbVar.Y0;
                                                                tybVar2.i(1, tL_wallPaper3.document.size, b20, null, tL_wallPaper3, str3, null, "jpg");
                                                            }
                                                            dzbVar.L0[1].a(dzbVar.Y0 != null, false);
                                                            float f4 = dzbVar.o1;
                                                            dzbVar.n1 = f4;
                                                            dzbVar.V0.setProgress(f4);
                                                            dzbVar.z0.getImageReceiver().setAlpha(dzbVar.n1);
                                                            dzbVar.o1();
                                                            dzbVar.s1();
                                                        }
                                                        if (dzbVar.b != 2) {
                                                            if (dzbVar.Y0 == null) {
                                                                if (dzbVar.G1) {
                                                                    dzbVar.G1 = false;
                                                                    dzbVar.L0[0].a(false, true);
                                                                    dzbVar.N0();
                                                                }
                                                                dzbVar.q1();
                                                            }
                                                            dzbVar.k1(0, true, true);
                                                            break;
                                                        } else {
                                                            dzbVar.k1(i23, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (dzbVar.t1 == null) {
                                                        if (dzbVar.b != 2) {
                                                            dzbVar.k1(0, true, true);
                                                            break;
                                                        } else {
                                                            dzbVar.k1(i23, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                } else {
                                    viewGroupArr = viewGroupArr2;
                                    mwbVar = mwbVar2;
                                    r6 = 1;
                                    f3 = 21.0f;
                                }
                                if (i8 == r6) {
                                    TextView textView9 = new TextView(context);
                                    this.g2 = textView9;
                                    textView9.setLines(r6);
                                    this.g2.setSingleLine(r6);
                                    this.g2.setText(kh6.L0(2131753734));
                                    lxb.X(this.g2, nwb.G6, getResourceProvider());
                                    this.g2.setTextSize(r6, 20.0f);
                                    this.g2.setTypeface(bm.o());
                                    this.g2.setPadding(bm.M(f3), bm.M(6.0f), bm.M(f3), bm.M(8.0f));
                                    this.g2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                                    byte b19 = 16;
                                    this.g2.setGravity(16);
                                    viewGroupArr[i8].addView(this.g2, k1f.d(-1, 48.0f, 51, 0.0f, 21.0f, 0.0f, 0.0f));
                                    dxb dxbVar = new dxb(context);
                                    this.R0 = dxbVar;
                                    ra6 ra6Var = new ra6(0, false);
                                    this.T0 = ra6Var;
                                    dxbVar.setLayoutManager(ra6Var);
                                    dxb dxbVar2 = this.R0;
                                    bzb bzbVar = new bzb(this, context);
                                    this.S0 = bzbVar;
                                    dxbVar2.setAdapter(bzbVar);
                                    this.R0.i(new ms1(b19));
                                    viewGroupArr[i8].addView(this.R0, k1f.d(-1, 100.0f, 51, 0.0f, 76.0f, 0.0f, 0.0f));
                                    this.R0.setOnItemClickListener(new lb9(this, (byte) 23));
                                    zk5 zk5Var = new zk5(context);
                                    this.U0 = zk5Var;
                                    zk5Var.setText(kh6.L0(2131753729));
                                    viewGroupArr[i8].addView(this.U0, k1f.d(-1, -2.0f, 51, 0.0f, 175.0f, 0.0f, 0.0f));
                                    k01 k01Var = new k01(context, (eyb) getResourceProvider());
                                    this.V0 = k01Var;
                                    k01Var.setProgress(this.n1);
                                    this.V0.setReportChanges(true);
                                    this.V0.setDelegate(new sm9(this, b19));
                                    viewGroupArr[i8].addView(this.V0, k1f.d(-1, 38.0f, 51, 5.0f, 211.0f, 5.0f, 0.0f));
                                } else {
                                    p pVar = new p(context, this.i0, new hyb(this));
                                    this.X = pVar;
                                    pVar.setResourcesProvider(getResourceProvider());
                                    if (b6 == 1) {
                                        viewGroupArr[i8].addView(this.X, k1f.e(-1, -1, 1));
                                        boolean o = mwbVar.o();
                                        p pVar2 = this.X;
                                        if (o) {
                                            pVar2.setMinBrightness(0.2f);
                                        } else {
                                            pVar2.setMinBrightness(0.05f);
                                            this.X.setMaxBrightness(0.8f);
                                        }
                                        if (lwbVar != null) {
                                            int i23 = lwbVar.d != 0 ? 2 : 1;
                                            p pVar3 = this.X;
                                            V0(1);
                                            pVar3.f(1, 2, i23, false);
                                            this.X.e(lwbVar.c, 0);
                                            int i24 = lwbVar.d;
                                            if (i24 != 0) {
                                                this.X.e(i24, 1);
                                            }
                                        }
                                    } else {
                                        viewGroupArr[i8].addView(this.X, k1f.d(-1, -1.0f, 1, 0.0f, 0.0f, 0.0f, 48.0f));
                                    }
                                }
                                i8++;
                                mwbVar2 = mwbVar;
                            }
                        }
                        o1();
                        if (!this.z0.getImageReceiver().B()) {
                            this.v0.setBackgroundColor(-16777216);
                        }
                        b8 = 1;
                        if (b6 != 1 && !(this.D1 instanceof g5d)) {
                            this.z0.getImageReceiver().B0 = true;
                        }
                    }
                    i5 = 0;
                    String[] strArr3 = new String[i5];
                    int[] iArr3 = new int[i5];
                    this.L0 = new j4d[i5];
                    if (i5 != 0) {
                    }
                    i7 = 0;
                    while (true) {
                        eybVar = this.a;
                        if (i7 >= i5) {
                        }
                        i7++;
                        b4 = b15;
                        i4 = 2;
                        b3 = 1;
                    }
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
                    o1();
                    if (!this.z0.getImageReceiver().B()) {
                    }
                    b8 = 1;
                    if (b6 != 1) {
                        this.z0.getImageReceiver().B0 = true;
                    }
                } else {
                    if (!(obj instanceof h5d) || !"t".equals(((h5d) obj).a)) {
                        i5 = i4;
                        String[] strArr32 = new String[i5];
                        int[] iArr32 = new int[i5];
                        this.L0 = new j4d[i5];
                        if (i5 != 0) {
                        }
                        i7 = 0;
                        while (true) {
                            eybVar = this.a;
                            if (i7 >= i5) {
                            }
                            i7++;
                            b4 = b15;
                            i4 = 2;
                            b3 = 1;
                        }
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
                        o1();
                        if (!this.z0.getImageReceiver().B()) {
                        }
                        b8 = 1;
                        if (b6 != 1) {
                        }
                    }
                    i5 = 0;
                    String[] strArr322 = new String[i5];
                    int[] iArr322 = new int[i5];
                    this.L0 = new j4d[i5];
                    if (i5 != 0) {
                    }
                    i7 = 0;
                    while (true) {
                        eybVar = this.a;
                        if (i7 >= i5) {
                        }
                        i7++;
                        b4 = b15;
                        i4 = 2;
                        b3 = 1;
                    }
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
                    o1();
                    if (!this.z0.getImageReceiver().B()) {
                    }
                    b8 = 1;
                    if (b6 != 1) {
                    }
                }
            } else {
                b8 = 1;
                b6 = b2;
            }
            this.w0.setAdapter(this.x0);
            gyb gybVar2 = new gyb(this, context, b8);
            this.m0 = gybVar2;
            gybVar2.setWillNotDraw(false);
            gyb gybVar3 = this.m0;
            this.fragmentView = gybVar3;
            ViewTreeObserver viewTreeObserver = gybVar3.getViewTreeObserver();
            x95 x95Var = new x95(this, (byte) 3);
            this.S = x95Var;
            viewTreeObserver.addOnGlobalLayoutListener(x95Var);
            wqc wqcVar = new wqc(context);
            this.l0 = wqcVar;
            wqcVar.b(new iw(this, (byte) 5));
            this.l0.setAdapter(new tg5(this, (byte) 4));
            bm.z3(this.l0, getThemedColor(nwb.s8));
            this.m0.addView(this.l0, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b6 != 0 ? 48.0f : 0.0f));
            UndoView undoView = new UndoView(this, context);
            this.n0 = undoView;
            undoView.setAdditionalTranslationY(bm.M(51.0f));
            this.m0.addView(this.n0, k1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            if (b6 != 0) {
                View view = new View(context);
                lxb.h(nwb.V5, getResourceProvider(), view);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, 1, 83);
                layoutParams4.bottomMargin = bm.M(48.0f);
                this.m0.addView(view, layoutParams4);
                FrameLayout frameLayout = new FrameLayout(context);
                this.d0 = frameLayout;
                boolean z5 = this.d;
                if (z5) {
                    int i25 = nwb.d6;
                    frameLayout.setBackgroundColor(z5 ? nwb.E0(i25) : getThemedColor(i25));
                } else {
                    lxb.h(nwb.d6, getResourceProvider(), frameLayout);
                }
                this.m0.addView(this.d0, k1f.e(-1, 48, 83));
                k91 k91Var = new k91(this, context);
                this.c0 = k91Var;
                this.d0.addView(k91Var, k1f.e(22, 8, 17));
                TextView textView10 = new TextView(context);
                this.f0 = textView10;
                textView10.setTextSize(1, 14.0f);
                TextView textView11 = this.f0;
                if (z5) {
                    i9 = nwb.sf;
                    textView11.setTextColor(z5 ? nwb.E0(i9) : getThemedColor(i9));
                } else {
                    i9 = nwb.sf;
                    lxb.X(textView11, i9, getResourceProvider());
                }
                this.f0.setGravity(17);
                this.f0.setBackgroundDrawable(nwb.e0(251658240, 0));
                this.f0.setPadding(bm.M(29.0f), 0, bm.M(29.0f), 0);
                this.f0.setText(kh6.L0(2131752563));
                this.f0.setTypeface(bm.o());
                this.d0.addView(this.f0, k1f.e(-2, -1, 51));
                final byte b20 = 0;
                this.f0.setOnClickListener(new View.OnClickListener(this) { // from class: sxb
                    public final /* synthetic */ dzb b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b142 = b20;
                        dzb dzbVar = this.b;
                        switch (b142) {
                            case 0:
                                dzbVar.P0(false);
                                break;
                            case 1:
                                dzbVar.Z0();
                                break;
                            case 2:
                                dzbVar.e.U(null, null);
                                break;
                            case 3:
                                dzbVar.O0(false);
                                break;
                            default:
                                dzbVar.O0(true);
                                break;
                        }
                    }
                });
                TextView textView12 = new TextView(context);
                this.e0 = textView12;
                textView12.setTextSize(1, 14.0f);
                TextView textView13 = this.e0;
                if (z5) {
                    textView13.setTextColor(z5 ? nwb.E0(i9) : getThemedColor(i9));
                } else {
                    lxb.X(textView13, i9, getResourceProvider());
                }
                this.e0.setGravity(17);
                this.e0.setBackgroundDrawable(nwb.e0(251658240, 0));
                this.e0.setPadding(bm.M(29.0f), 0, bm.M(29.0f), 0);
                this.e0.setText(kh6.L0(2131754201));
                this.e0.setTypeface(bm.o());
                this.d0.addView(this.e0, k1f.e(-2, -1, 53));
                b9 = 1;
                this.e0.setOnClickListener(new View.OnClickListener(this) { // from class: sxb
                    public final /* synthetic */ dzb b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b142 = b9;
                        dzb dzbVar = this.b;
                        switch (b142) {
                            case 0:
                                dzbVar.P0(false);
                                break;
                            case 1:
                                dzbVar.Z0();
                                break;
                            case 2:
                                dzbVar.e.U(null, null);
                                break;
                            case 3:
                                dzbVar.O0(false);
                                break;
                            default:
                                dzbVar.O0(true);
                                break;
                        }
                    }
                });
            } else {
                b9 = 1;
            }
            if (b6 == b9 && !nwb.c1() && lwbVar != null && lwbVar.j != 4294967296L) {
                c1();
            }
            this.k0 = U0();
            g1(true);
            r1(false);
            this.c = new Scroller(getContext());
            jq5Var2 = this.parentLayout;
            if (jq5Var2 != null && jq5Var2.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().H(getThemedColor(nwb.h5));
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
        jq5Var = this.parentLayout;
        if (jq5Var != null) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.o0 = new FrameLayout(context);
        b = 3;
        if (this.O1) {
            bm.g3(new rxb(this, b), 2000L);
        }
        this.actionBar.x().a(0, R.drawable.outline_header_search).M().K(new pyb()).setSearchFieldHint(kh6.L0(2131745500));
        this.actionBar.setBackButtonDrawable(new a87());
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle(kh6.L0(2131743758));
        rcb rcbVar2 = new rcb((byte) 4, context, this);
        this.o0 = rcbVar2;
        lxb.h(nwb.d6, getResourceProvider(), rcbVar2);
        this.o0.addView(this.actionBar, k1f.c(-2.0f, -1));
        hf9 hf9Var3 = new hf9(context);
        this.p0 = hf9Var3;
        hf9Var3.setVerticalScrollBarEnabled(true);
        this.p0.setItemAnimator(null);
        this.p0.setLayoutAnimation(null);
        this.p0.setLayoutManager(new ra6(1, false));
        final byte b122 = 2;
        this.p0.setVerticalScrollbarPosition(!kh6.a0 ? 1 : 2);
        hf9 hf9Var22 = this.p0;
        b2 = this.b;
        hf9Var22.setPadding(0, 0, 0, bm.M(b2 == 0 ? 12.0f : 0.0f));
        this.p0.setOnItemClickListener(new m5(b11));
        this.o0.addView(this.p0, k1f.e(-1, -1, 51));
        it4 it4Var2 = new it4(context, this.resourceProvider);
        this.r0 = it4Var2;
        it4Var2.setImageResource(R.drawable.floating_pencil);
        this.o0.addView(this.r0, it4.b());
        a40 a40Var2 = new a40(context);
        this.q0 = a40Var2;
        this.p0.setAdapter(a40Var2);
        this.v0 = new m7(b, context, this);
        this.x0 = new zyb(this, context);
        this.u0 = createActionBar(context);
        if (bm.R1()) {
        }
        this.u0.setBackButtonDrawable(new oe0(false));
        this.u0.setActionBarMenuOnItemClick(new syb(this));
        i = 0;
        while (true) {
            tybVarArr = this.y0;
            if (i < 2) {
            }
            tybVarArr[i] = new tyb(this, (Activity) getContext());
            this.v0.addView(tybVarArr[i], k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
            i++;
        }
        tyb tybVar2 = tybVarArr[0];
        this.z0 = tybVar2;
        tybVar2.setVisibility(0);
        tybVarArr[1].setVisibility(8);
        if (b2 == 2) {
        }
        z2 = this.x0.e;
        byte b132 = 5;
        mwb mwbVar22 = this.g0;
        if (!z2) {
        }
        this.w0 = new zxb(this, context);
        ayb aybVar2 = new ayb(this);
        aybVar2.C = false;
        this.w0.setItemAnimator(aybVar2);
        this.w0.setVerticalScrollBarEnabled(true);
        this.w0.setOverScrollMode(2);
        zxb zxbVar3 = this.w0;
        if (b2 != 2) {
        }
        this.w0.setClipToPadding(false);
        this.w0.setLayoutManager(new ra6(1, true));
        this.w0.setVerticalScrollbarPosition(!kh6.a0 ? 1 : 2);
        m7 m7Var2 = this.v0;
        zxb zxbVar22 = this.w0;
        if (b2 != 1) {
        }
        this.w0.setOnScrollListener(new c7b(this, b132));
        this.v0.addView(this.u0, k1f.c(-2.0f, i3));
        w4d w4dVar2 = new w4d(context);
        this.x1 = w4dVar2;
        w4dVar2.n = new txb(this, b122);
        lwb lwbVar2 = this.w;
        if (b2 != 1) {
        }
        if (b2 != 2) {
        }
        Rect rect3 = new Rect();
        Drawable e22 = k10.e(context, R.drawable.sheet_shadow_round);
        this.r = e22;
        e22.getPadding(rect3);
        Drawable drawable3 = this.r;
        int themedColor2 = getThemedColor(nwb.d6);
        this.s = themedColor2;
        drawable3.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
        op9.p(new TextPaint(1), bm.M(14.0f));
        obj = this.D1;
        if (b2 != 1) {
        }
        if (obj instanceof g5d) {
        }
        i5 = 3;
        String[] strArr3222 = new String[i5];
        int[] iArr3222 = new int[i5];
        this.L0 = new j4d[i5];
        if (i5 != 0) {
        }
        i7 = 0;
        while (true) {
            eybVar = this.a;
            if (i7 >= i5) {
            }
            i7++;
            b4 = b15;
            i4 = 2;
            b3 = 1;
        }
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
        o1();
        if (!this.z0.getImageReceiver().B()) {
        }
        b8 = 1;
        if (b6 != 1) {
        }
        this.w0.setAdapter(this.x0);
        gyb gybVar22 = new gyb(this, context, b8);
        this.m0 = gybVar22;
        gybVar22.setWillNotDraw(false);
        gyb gybVar32 = this.m0;
        this.fragmentView = gybVar32;
        ViewTreeObserver viewTreeObserver2 = gybVar32.getViewTreeObserver();
        x95 x95Var2 = new x95(this, (byte) 3);
        this.S = x95Var2;
        viewTreeObserver2.addOnGlobalLayoutListener(x95Var2);
        wqc wqcVar2 = new wqc(context);
        this.l0 = wqcVar2;
        wqcVar2.b(new iw(this, (byte) 5));
        this.l0.setAdapter(new tg5(this, (byte) 4));
        bm.z3(this.l0, getThemedColor(nwb.s8));
        this.m0.addView(this.l0, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b6 != 0 ? 48.0f : 0.0f));
        UndoView undoView2 = new UndoView(this, context);
        this.n0 = undoView2;
        undoView2.setAdditionalTranslationY(bm.M(51.0f));
        this.m0.addView(this.n0, k1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        if (b6 != 0) {
        }
        if (b6 == b9) {
            c1();
        }
        this.k0 = U0();
        g1(true);
        r1(false);
        this.c = new Scroller(getContext());
        jq5Var2 = this.parentLayout;
        if (jq5Var2 != null) {
            this.parentLayout.getBottomSheet().H(getThemedColor(nwb.h5));
            if (b6 == 2) {
                this.parentLayout.getBottomSheet().t0(-16777216);
            }
        }
        return this.fragmentView;
    }

    public final void d1(int i, boolean z) {
        lwb lwbVar;
        int i2;
        if (getParentActivity() == null || this.n == i || this.t1 != null || (lwbVar = this.w) == null) {
            return;
        }
        if (z && i == 2 && (nwb.c1() || lwbVar.j == 4294967296L)) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = kh6.M0(2131752524, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            if (!nwb.c1() || (nwb.c1() && nwb.I.j0.d != 0)) {
                deVar.U = kh6.M0(2131752523, null);
                alertDialog$Builder.j(kh6.M0(2131745781, null), new txb(this, (byte) 5));
                alertDialog$Builder.g(kh6.M0(2131751729, null), new txb(this, (byte) 6));
            } else {
                deVar.U = kh6.M0(2131752503, null);
                alertDialog$Builder.j(kh6.M0(2131752526, null), new txb(this, (byte) 7));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            }
            showDialog(deVar);
            return;
        }
        int i3 = this.n;
        this.n = i;
        if (i == 1) {
            i2 = i3;
            this.h.setText(kh6.M0(2131751973, null));
            int i4 = lwbVar.d != 0 ? 2 : 1;
            p pVar = this.X;
            V0(1);
            pVar.f(1, 2, i4, false);
            this.X.e(lwbVar.c, 0);
            int i5 = lwbVar.d;
            if (i5 != 0) {
                this.X.e(i5, 1);
            }
            if (i2 == 2 || (i2 == 3 && lwbVar.g != 0)) {
                this.x0.s(0);
            }
        } else if (i != 2) {
            if (i == 3) {
                this.h.setText(kh6.M0(2131751972, null));
                int i6 = lwbVar.f != 0 ? lwbVar.h != 0 ? 4 : lwbVar.g != 0 ? 3 : 2 : 1;
                p pVar2 = this.X;
                V0(3);
                pVar2.f(2, 4, i6, true);
                this.X.e(lwbVar.h, 3);
                this.X.e(lwbVar.g, 2);
                this.X.e(lwbVar.f, 1);
                p pVar3 = this.X;
                int i7 = lwbVar.e;
                if (i7 == 0) {
                    i7 = lwbVar.c;
                }
                pVar3.e(i7, 0);
                this.M0[1].b(0, lwbVar.e);
                this.M0[1].b(1, lwbVar.f);
                this.M0[1].b(2, lwbVar.g);
                this.M0[1].b(3, lwbVar.h);
                if (lwbVar.g != 0) {
                    zyb zybVar = this.x0;
                    if (i3 == 1) {
                        zybVar.i(0);
                    } else {
                        zybVar.g(0);
                    }
                } else if (i3 == 2) {
                    this.x0.s(0);
                }
                this.w0.A0(0, bm.M(60.0f), null);
                j1();
            }
            i2 = i3;
        } else {
            this.h.setText(kh6.M0(2131751974, null));
            int themedColor = getThemedColor(nwb.Ee);
            int i8 = nwb.Fe;
            int themedColor2 = nwb.f1(i8) ? getThemedColor(i8) : 0;
            int i9 = nwb.Ge;
            int themedColor3 = nwb.f1(i9) ? getThemedColor(i9) : 0;
            int i10 = nwb.He;
            int themedColor4 = nwb.f1(i10) ? getThemedColor(i10) : 0;
            long j = lwbVar.k;
            int i11 = (int) j;
            if (i11 == 0 && j != 0) {
                themedColor2 = 0;
            }
            long j2 = lwbVar.l;
            int i12 = (int) j2;
            if (i12 == 0 && j2 != 0) {
                themedColor3 = 0;
            }
            long j3 = lwbVar.m;
            int i13 = (int) j3;
            if (i13 == 0 && j3 != 0) {
                themedColor4 = 0;
            }
            int i14 = (int) lwbVar.j;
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
            if (i2 == 1 || lwbVar.g == 0) {
                this.x0.i(0);
            } else {
                this.x0.g(0);
            }
            this.w0.A0(0, bm.M(60.0f), null);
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

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        byte b = 1;
        if (i == dv7.s3) {
            if (this.L1 == ((Long) objArr[2]).longValue()) {
                this.X1 = (TL_stories.TL_premium_boostsStatus) objArr[0];
                m1(true);
                return;
            }
            return;
        }
        if (i == dv7.n4) {
            hf9 hf9Var = this.p0;
            if (hf9Var != null) {
                int childCount = hf9Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.p0.getChildAt(i3);
                    if (childAt instanceof yh3) {
                        ((yh3) childAt).i0(0, true);
                    }
                }
                return;
            }
            return;
        }
        if (i == dv7.o4) {
            zxb zxbVar = this.w0;
            if (zxbVar != null) {
                zxbVar.m1();
                return;
            }
            return;
        }
        if (i == dv7.E4) {
            if (this.v0 != null) {
                g1(true);
                return;
            }
            return;
        }
        if (i == dv7.k4) {
            Object obj = this.D1;
            if (obj instanceof h5d) {
                h5d h5dVar = (h5d) obj;
                if (h5dVar.a == null) {
                    h5dVar.a = (String) objArr[0];
                    return;
                }
                return;
            }
            return;
        }
        long j = 0;
        if (i != dv7.j4) {
            if (i != dv7.z5 || this.L1 == 0) {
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
                lwb lwbVar = this.w;
                if (lwbVar != null && (str = lwbVar.o) != null && str.equals(wallPaper.slug)) {
                    this.Y0 = (TLRPC.TL_wallPaper) wallPaper;
                    g1(false);
                    o1();
                } else if (lwbVar == null) {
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
        bzb bzbVar = this.S0;
        if (bzbVar != null) {
            bzbVar.f();
        }
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) arrayList.get(i5);
            if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                j = dy6.r(j, wallPaper2.id);
            }
        }
        TL_account.getWallPapers getwallpapers = new TL_account.getWallPapers();
        getwallpapers.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(getwallpapers, new xxb(this, b)), this.classGuid);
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
        tyb[] tybVarArr = this.y0;
        tyb tybVar = tybVarArr[0];
        tyb tybVar2 = tybVarArr[1];
        tybVarArr[0] = tybVar2;
        tybVarArr[1] = tybVar;
        this.v0.removeView(tybVar2);
        this.v0.addView(tybVarArr[0], this.v0.indexOfChild(tybVarArr[1]) + 1);
        tyb tybVar3 = tybVarArr[0];
        this.z0 = tybVar3;
        tybVar3.setBackground(tybVarArr[1].getBackground());
        this.z0.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
        r1(false);
        p1();
        tybVarArr[1].setVisibility(0);
        tybVarArr[1].setAlpha(1.0f);
        this.z0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.e2 = ofFloat;
        ofFloat.addUpdateListener(new kf0(this, (byte) 15));
        this.e2.addListener(new iyb(this, (byte) 0));
        this.e2.setInterpolator(t63.f);
        this.e2.setDuration(300L);
        this.e2.start();
        this.z0.getImageReceiver().t1 = (short) 300;
        this.z0.getImageReceiver().Z(ws5.b(tL_wallPaper.document), this.I1, null, null, null, tL_wallPaper.document.size, "jpg", tL_wallPaper, 1);
        this.z0.f();
        this.Y0 = tL_wallPaper;
        this.G1 = this.L0[2].s;
        o1();
    }

    public final void f1(int i, int i2, boolean z) {
        kn7 kn7Var;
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
                j4d[] j4dVarArr = this.L0;
                if (i3 >= j4dVarArr.length) {
                    break;
                }
                j4d j4dVar = j4dVarArr[i3];
                if (j4dVar != null) {
                    j4dVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.e1 != 0) {
            if (this.V0 != null && nwb.I.o()) {
                this.V0.setTwoSided(true);
            }
            Drawable background = this.z0.getBackground();
            if (background instanceof kn7) {
                kn7Var = (kn7) background;
            } else {
                kn7Var = new kn7();
                kn7Var.s(this.z0);
                if (this.F1) {
                    kn7Var.o(false);
                }
            }
            kn7 kn7Var2 = kn7Var;
            kn7Var2.p(true, this.b1, this.d1, this.e1, this.f1);
            this.z0.setBackground(kn7Var2);
            this.l1 = kn7.f(this.b1, this.d1, this.e1, this.f1);
            this.m1 = 754974720;
        } else if (this.d1 != 0) {
            this.z0.setBackground(new GradientDrawable(gf0.c(this.j1), new int[]{this.b1, this.d1}));
            int W0 = bm.W0(bm.x0(this.b1, this.d1), false);
            this.m1 = W0;
            this.l1 = W0;
        } else {
            this.z0.setBackgroundColor(this.b1);
            int W02 = bm.W0(this.b1, false);
            this.m1 = W02;
            this.l1 = W02;
        }
        int i4 = nwb.cd;
        boolean f1 = nwb.f1(i4);
        eyb eybVar = this.a;
        if (!f1 || (this.z0.getBackground() instanceof kn7)) {
            eybVar.a(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        } else if (nwb.s0() instanceof kn7) {
            getThemedColor(i4);
            eybVar.a(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        }
        ImageView imageView = this.H0;
        if (imageView != null) {
            lxb.s(imageView, nwb.Zc, eybVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.I0;
        if (imageView2 != null) {
            lxb.s(imageView2, nwb.Zc, eybVar, PorterDuff.Mode.MULTIPLY);
        }
        tyb tybVar = this.z0;
        if (tybVar != null) {
            tybVar.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
            this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
            this.z0.invalidate();
            if (nwb.I.o() && (this.z0.getBackground() instanceof kn7)) {
                k01 k01Var = this.V0;
                if (k01Var != null) {
                    k01Var.setTwoSided(true);
                }
                if (this.n1 < 0.0f) {
                    this.z0.getImageReceiver().W(((kn7) this.z0.getBackground()).h);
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
        zxb zxbVar = this.w0;
        if (zxbVar != null) {
            zxbVar.m1();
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
        tyb tybVar;
        ImageView imageView;
        ImageView imageView2;
        ColorDrawable colorDrawable;
        kn7 kn7Var;
        lwb lwbVar = this.w;
        byte b = 0;
        byte b2 = this.b;
        if (b2 == 0 && lwbVar == null) {
            this.z0.setBackground(nwb.r0());
        } else {
            if (b2 == 2) {
                Object obj = this.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
                    TLRPC.PhotoSize x = z ? hf4.x(tL_wallPaper.document.thumbs, 100, false, null, false) : null;
                    BitmapDrawable bitmapDrawable = x instanceof TLRPC.TL_photoStrippedSize ? new BitmapDrawable(vs5.B("b", x.bytes)) : null;
                    tyb tybVar2 = this.z0;
                    tybVar2.a.Z(ws5.b(tL_wallPaper.document), this.I1, ws5.c(x, tL_wallPaper.document), "100_100_b", bitmapDrawable, tL_wallPaper.document.size, "jpg", tL_wallPaper, 1);
                    tybVar2.f();
                } else if (obj instanceof g5d) {
                    g5d g5dVar = (g5d) obj;
                    int i4 = g5dVar.f;
                    int i5 = g5dVar.e;
                    int i6 = g5dVar.d;
                    int i7 = g5dVar.c;
                    int i8 = g5dVar.b;
                    this.j1 = i4;
                    f1(i8, 0, false);
                    if (i7 != 0) {
                        f1(i7, 1, false);
                    }
                    f1(i6, 2, false);
                    f1(i5, 3, false);
                    TLRPC.TL_wallPaper tL_wallPaper2 = this.Y0;
                    if (tL_wallPaper2 != null) {
                        tyb tybVar3 = this.z0;
                        ws5 b3 = ws5.b(tL_wallPaper2.document);
                        String str = this.I1;
                        TLRPC.TL_wallPaper tL_wallPaper3 = this.Y0;
                        tybVar3.i(1, tL_wallPaper3.document.size, b3, null, tL_wallPaper3, str, null, "jpg");
                    } else if ("d".equals(g5dVar.a)) {
                        Point point = bm.q;
                        this.z0.setImageBitmap(uob.d(R.raw.default_pattern, Math.min(point.x, point.y), Math.max(point.x, point.y), Build.VERSION.SDK_INT >= 29 ? 1459617792 : kn7.f(i8, i7, i6, i5)));
                    }
                } else if (obj instanceof h5d) {
                    Bitmap bitmap = this.E1;
                    if (bitmap != null) {
                        this.z0.setImageBitmap(bitmap);
                    } else {
                        h5d h5dVar = (h5d) obj;
                        File file = h5dVar.e;
                        if (file != null) {
                            this.z0.p(file.getAbsolutePath(), this.I1, null);
                        } else {
                            File file2 = h5dVar.d;
                            if (file2 != null) {
                                this.z0.p(file2.getAbsolutePath(), this.I1, null);
                            } else if ("t".equals(h5dVar.a)) {
                                this.z0.setImageDrawable(nwb.Y0(false));
                            } else {
                                int i9 = h5dVar.b;
                                if (i9 != 0) {
                                    this.z0.setImageResource(i9);
                                }
                            }
                        }
                    }
                } else if (obj instanceof lu6) {
                    lu6 lu6Var = (lu6) obj;
                    TLRPC.Photo photo = lu6Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize x2 = hf4.x(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize x3 = hf4.x(lu6Var.K.sizes, this.J1, true, null, false);
                        TLRPC.PhotoSize photoSize = x3 != x2 ? x3 : null;
                        this.z0.i(1, photoSize != null ? photoSize.size : 0, ws5.i(photoSize, lu6Var.K), ws5.i(x2, lu6Var.K), lu6Var, this.I1, "100_100_b", "jpg");
                    } else {
                        tyb tybVar4 = this.z0;
                        String str2 = lu6Var.C;
                        String str3 = this.I1;
                        String str4 = lu6Var.D;
                        tybVar4.getClass();
                        tybVar4.l(ws5.g(str2), str3, ws5.g(str4), "100_100_b", null, null, 0, null);
                    }
                }
            } else if (lwbVar == null) {
                this.z0.setBackground(nwb.r0());
            } else {
                cf0 cf0Var = this.w1;
                if (cf0Var != null) {
                    cf0Var.dispose();
                    this.w1 = null;
                }
                int D0 = nwb.D0(nwb.Ee);
                int i10 = (int) lwbVar.j;
                int i11 = i10 != 0 ? i10 : D0;
                int D02 = nwb.D0(nwb.Fe);
                long j = lwbVar.k;
                int i12 = (int) j;
                if (i12 != 0) {
                    D02 = i12;
                } else if (j != 0) {
                    D02 = 0;
                }
                int D03 = nwb.D0(nwb.Ge);
                long j2 = lwbVar.l;
                int i13 = (int) j2;
                if (i13 != 0) {
                    D03 = i13;
                } else if (j2 != 0) {
                    D03 = 0;
                }
                int D04 = nwb.D0(nwb.He);
                long j3 = lwbVar.m;
                int i14 = (int) j3;
                if (i14 != 0) {
                    D04 = i14;
                } else if (j3 != 0) {
                    i = 0;
                    if (!TextUtils.isEmpty(lwbVar.o) || nwb.c1()) {
                        i2 = D02;
                        i3 = D03;
                        s0 = nwb.s0();
                        if (s0 != null) {
                            if (s0 instanceof kn7) {
                                ((kn7) s0).s(this.z0);
                            }
                            this.z0.setBackground(s0);
                        }
                    } else {
                        if (D03 != 0) {
                            Drawable background = this.z0.getBackground();
                            if (background instanceof kn7) {
                                kn7Var = (kn7) background;
                            } else {
                                kn7Var = new kn7();
                                kn7Var.s(this.z0);
                                if (this.F1) {
                                    kn7Var.o(false);
                                }
                            }
                            kn7 kn7Var2 = kn7Var;
                            i2 = D02;
                            i3 = D03;
                            kn7Var2.p(true, i11, i2, i3, i);
                            colorDrawable = kn7Var2;
                        } else {
                            i2 = D02;
                            i3 = D03;
                            if (i2 != 0) {
                                gf0 gf0Var = new gf0(gf0.c(lwbVar.n), new int[]{i11, i2});
                                this.w1 = gf0Var.f(oo6.E0(3), new myb(this, b), 100L);
                                colorDrawable = gf0Var;
                            } else {
                                colorDrawable = new ColorDrawable(i11);
                            }
                        }
                        this.z0.setBackground(colorDrawable);
                        TLRPC.TL_wallPaper tL_wallPaper4 = this.Y0;
                        if (tL_wallPaper4 != null) {
                            tyb tybVar5 = this.z0;
                            ws5 b4 = ws5.b(tL_wallPaper4.document);
                            String str5 = this.I1;
                            TLRPC.TL_wallPaper tL_wallPaper5 = this.Y0;
                            tybVar5.i(1, tL_wallPaper5.document.size, b4, null, tL_wallPaper5, str5, null, "jpg");
                        }
                    }
                    if (i2 != 0) {
                        int W0 = bm.W0(i11, false);
                        this.m1 = W0;
                        this.l1 = W0;
                    } else if (i3 != 0) {
                        this.l1 = kn7.f(i11, i2, i3, i);
                        this.m1 = 754974720;
                    } else {
                        int W02 = bm.W0(bm.x0(i11, i2), false);
                        this.m1 = W02;
                        this.l1 = W02;
                    }
                    tybVar = this.z0;
                    if (tybVar != null) {
                        tybVar.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
                        this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
                        this.z0.invalidate();
                        if (nwb.I.o() && (this.z0.getBackground() instanceof kn7)) {
                            k01 k01Var = this.V0;
                            if (k01Var != null) {
                                k01Var.setTwoSided(true);
                            }
                            if (this.n1 < 0.0f) {
                                this.z0.getImageReceiver().W(((kn7) this.z0.getBackground()).h);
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
                            j4d[] j4dVarArr = this.L0;
                            if (i15 >= j4dVarArr.length) {
                                break;
                            }
                            j4dVarArr[i15].b(0, i11);
                            this.L0[i15].b(1, i2);
                            this.L0[i15].b(2, i3);
                            this.L0[i15].b(3, i);
                            i15++;
                        }
                    }
                    imageView = this.H0;
                    eyb eybVar = this.a;
                    if (imageView != null) {
                        lxb.s(imageView, nwb.Zc, eybVar, PorterDuff.Mode.MULTIPLY);
                    }
                    imageView2 = this.I0;
                    if (imageView2 != null) {
                        lxb.s(imageView2, nwb.Zc, eybVar, PorterDuff.Mode.MULTIPLY);
                    }
                    X0();
                }
                i = D04;
                if (TextUtils.isEmpty(lwbVar.o)) {
                }
                i2 = D02;
                i3 = D03;
                s0 = nwb.s0();
                if (s0 != null) {
                }
                if (i2 != 0) {
                }
                tybVar = this.z0;
                if (tybVar != null) {
                }
                if (this.L0 != null) {
                }
                imageView = this.H0;
                eyb eybVar2 = this.a;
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

    @Override // us3
    public final int getObserverTag() {
        return this.v1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final iwb getResourceProvider() {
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

    public final void i1(pm1 pm1Var) {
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
        float y = pm1Var.getY() - ((-this.z0.K) + 0.0f);
        int measuredHeight = this.z0.getMeasuredHeight();
        float f2 = this.O1 ? this.p1 * this.q1 : 0.0f;
        pm1Var.w0 = true;
        pm1Var.v0 = measuredHeight;
        pm1Var.t0 = y;
        pm1Var.u0 = f;
        pm1Var.g2 = f2;
        pm1Var.h2.setColor(vo2.o(-16777216, (int) (f2 * 255.0f)));
        pm1Var.invalidate();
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

    public final void j1() {
        if (this.v0 == null || this.M0 == null || this.w.g == 0) {
            return;
        }
        SharedPreferences e1 = xi7.e1();
        if (e1.getBoolean("bganimationhint", false)) {
            return;
        }
        byte b = 4;
        if (this.C0 == null) {
            zl5 zl5Var = new zl5(getParentActivity(), 8);
            this.C0 = zl5Var;
            zl5Var.setShowingDuration(5000L);
            this.C0.setAlpha(0.0f);
            this.C0.setVisibility(4);
            this.C0.setText(kh6.M0(2131753736, null));
            this.C0.setExtraTranslationY(bm.M(6.0f));
            this.m0.addView(this.C0, k1f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        bm.g3(new rqb(this, e1, b), 500L);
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
                    this.w0.setTranslationY(bm.M((this.C1 == null ? 0 : 58) + 72) + (-bm.M(i == 0 ? 343.0f : 316.0f)) + (W0() ? bm.n : 0));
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
                arrayList2.add(ObjectAnimator.ofFloat(this.w0, (Property<zxb, Float>) View.TRANSLATION_Y, i == 1 ? -bm.M(21.0f) : 0.0f));
                j4d j4dVar = this.L0[2];
                Property property = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(j4dVar, (Property<j4d, Float>) property, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.L0[0], (Property<j4d, Float>) property, z3 ? 0.0f : 1.0f));
                if (i == 1) {
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property, 0.0f, 1.0f));
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i5], (Property<FrameLayout, Float>) property, 0.0f));
                }
                bm.w1(this.X.F[1]);
            } else if (b == 2) {
                zxb zxbVar = this.w0;
                Property property2 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(zxbVar, (Property<zxb, Float>) property2, bm.M((this.C1 == null ? 0 : 58) + 72) + (-frameLayoutArr[i].getMeasuredHeight()) + (W0() ? bm.n : 0)));
                j4d j4dVar2 = this.L0[2];
                Property property3 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(j4dVar2, (Property<j4d, Float>) property3, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.L0[0], (Property<j4d, Float>) property3, z3 ? 0.0f : 1.0f));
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
            zxb zxbVar2 = this.w0;
            Property property4 = View.TRANSLATION_Y;
            arrayList2.add(ObjectAnimator.ofFloat(zxbVar2, (Property<zxb, Float>) property4, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property4, r6.getMeasuredHeight()));
            j4d j4dVar3 = this.L0[0];
            Property property5 = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(j4dVar3, (Property<j4d, Float>) property5, 1.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.L0[2], (Property<j4d, Float>) property5, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.z0, (Property<tyb, Float>) property5, 1.0f));
        }
        this.t1.playTogether(arrayList2);
        this.t1.addListener(new lyb(this, z, i5, i, z3));
        this.t1.setInterpolator(t63.g);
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
        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        ri1 ri1Var = new ri1(this, getParentActivity(), canvas, (this.Q1.getMeasuredWidth() / 2.0f) + f, (this.Q1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 2);
        this.j2 = ri1Var;
        ri1Var.setOnTouchListener(new m12((byte) 28));
        this.k2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.l2 = ofFloat;
        ofFloat.addUpdateListener(new si1(this, (byte) 3));
        this.l2.addListener(new iyb(this, (byte) 4));
        this.l2.setDuration(400L);
        this.l2.setInterpolator(pv3.e);
        this.l2.start();
        frameLayout.addView(this.j2, new ViewGroup.LayoutParams(-1, -1));
        bm.f3(new rxb(this, (byte) 2));
    }

    public final void m1(boolean z) {
        long j = this.L1;
        if (j > 0) {
            this.B1.c(kh6.M0(2131754197, null));
            return;
        }
        if (j >= 0) {
            this.B1.c(kh6.M0(2131754199, null));
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.L1));
        uyb uybVar = this.B1;
        byte b = 1;
        if (M0 == null) {
            uybVar.c(kh6.a0(null, null, 2131754198, kh6.M0(2131754900, null).toLowerCase()));
            return;
        }
        uybVar.c(kh6.a0(null, null, 2131754198, M0.title));
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X1;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < T0()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
            wo2 wo2Var = this.s1;
            if (wo2Var == null) {
                wo2Var = new wo2(R.drawable.mini_switch_lock, 0);
                this.s1 = wo2Var;
                wo2Var.n = 1;
            }
            spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) kh6.G(T0(), "ReactionLevelRequiredBtn", new Object[0]));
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
        getMessagesController().G0().a(this.L1, new uxb(this, b));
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
            String s = hf4.s(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(s)) {
                return;
            }
            hf4.H(this.currentAccount);
            File L = hf4.L(tL_wallPaper.document, null, true, true);
            j = tL_wallPaper.document.size;
            str = s;
            file = L;
        } else {
            if (!(obj instanceof lu6)) {
                return;
            }
            lu6 lu6Var = (lu6) obj;
            TLRPC.Photo photo = lu6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize x = hf4.x(photo.sizes, this.J1, true, null, false);
                hf4.H(this.currentAccount);
                file = hf4.L(x, null, true, true);
                str = hf4.s(null, x);
                i = x.size;
            } else {
                file = vs5.w(lu6Var.C);
                str = file.getName();
                i = lu6Var.G;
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
            ws3.q(i2).v(this);
            this.z0.invalidate();
            if (b == 2) {
                if (j == 0 || this.L1 != 0) {
                    this.u0.setSubtitle(null);
                } else {
                    this.u0.setSubtitle(bm.j0(j, false, false));
                }
            }
        } else {
            ws3.q(i2).a(str, null, this);
            if (b == 2 && this.L1 == 0) {
                this.u0.setSubtitle(kh6.M0(2131748513, null));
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
        uyb uybVar = this.B1;
        if (uybVar != null) {
            uybVar.setAlpha(exists ? 1.0f : 0.5f);
        }
        uyb uybVar2 = this.C1;
        if (uybVar2 != null) {
            uybVar2.setAlpha(exists ? 1.0f : 0.5f);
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
        jq5 jq5Var = this.parentLayout;
        if (jq5Var == null || jq5Var.getBottomSheet() == null) {
            return;
        }
        this.parentLayout.getBottomSheet().H(getThemedColor(nwb.h5));
        if (this.b != 2 || this.L1 == 0) {
            return;
        }
        this.parentLayout.getBottomSheet().t0(-16777216);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        dv7.f(this.currentAccount).b(this, dv7.s3);
        dv7.e().b(this, dv7.n4);
        dv7.e().b(this, dv7.o4);
        getNotificationCenter().b(this, dv7.z5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            dv7.e().b(this, dv7.E4);
        }
        if (b == 2 || b == 1) {
            nwb.N = true;
        }
        if (b == 0 && this.w == null) {
            this.G1 = nwb.h0;
        } else {
            Point point = bm.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / bm.p));
            sb.append("_");
            this.I1 = op9.l(sb, (int) (max / bm.p), "_f");
            this.J1 = Math.max(point.x, point.y);
            dv7.e().b(this, dv7.k4);
            dv7.e().b(this, dv7.j4);
            this.v1 = ws3.q(this.currentAccount).k();
            if (this.W0 == null) {
                this.W0 = new ArrayList();
                ml7.a0(this.currentAccount).o0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        dv7.f(this.currentAccount).n(this, dv7.s3);
        dv7.e().n(this, dv7.n4);
        dv7.e().n(this, dv7.o4);
        getNotificationCenter().n(this, dv7.z5);
        gyb gybVar = this.m0;
        if (gybVar != null && this.S != null) {
            gybVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.S);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.r1 == null) {
            bm.f3(new mta((byte) 11));
        }
        int i = dv7.E4;
        if (b == 2) {
            Bitmap bitmap = this.y1;
            if (bitmap != null) {
                bitmap.recycle();
                this.y1 = null;
            }
            this.a.a(null, null, null);
            dv7.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            dv7.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            dv7.e().n(this, dv7.k4);
            dv7.e().n(this, dv7.j4);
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
        nwb.b = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        a40 a40Var = this.q0;
        if (a40Var != null) {
            a40Var.f();
        }
        zyb zybVar = this.x0;
        if (zybVar != null) {
            zybVar.f();
        }
        if (this.G1) {
            this.x1.b(true);
        }
        nwb.b = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            S0();
            try {
                wqc wqcVar = this.l0;
                if (wqcVar != null) {
                    bm.z3(wqcVar, getThemedColor(nwb.s8));
                }
                k01 k01Var = this.V0;
                if (k01Var != null) {
                    k01Var.setOuterColor(getThemedColor(nwb.Kj));
                    this.V0.invalidate();
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (z || this.b != 2) {
            return;
        }
        this.a.a(null, null, null);
        dv7.e().k(dv7.E4, new Object[0]);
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
            if (this.z0.getBackground() instanceof kn7) {
                this.z0.getImageReceiver().W(((kn7) this.z0.getBackground()).h);
            }
        }
        this.a.a(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        X0();
    }

    public final void q1() {
        byte b = this.b;
        if (b == 1 || b == 2) {
            if (this.Y0 == null && (this.D1 instanceof g5d)) {
                this.L0[2].a(false, true);
            }
            this.L0[this.Y0 != null ? (char) 2 : (char) 0].setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            j4d j4dVar = this.L0[2];
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(j4dVar, (Property<j4d, Float>) property, this.Y0 != null ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.L0[0], (Property<j4d, Float>) property, this.Y0 != null ? 0.0f : 1.0f));
            animatorSet.addListener(new jyb(this));
            animatorSet.setInterpolator(t63.g);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.L0[0], (Property<j4d, Float>) View.ALPHA, this.Y0 == null ? 0.0f : 1.0f));
        j4d j4dVar2 = this.L0[0];
        Property property2 = View.TRANSLATION_X;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(j4dVar2, (Property<j4d, Float>) property2, this.Y0 != null ? 0.0f : M));
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.L0[1], (Property<j4d, Float>) property2, this.Y0 == null ? -M : 0.0f));
        animatorSet2.setInterpolator(t63.g);
        animatorSet2.setDuration(200L);
        animatorSet2.addListener(new kyb(this));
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
        cyb cybVar;
        boolean z2;
        int i3;
        BlendMode blendMode;
        int i4 = Build.VERSION.SDK_INT;
        byte b2 = this.b;
        lwb lwbVar = this.w;
        if (i4 >= 29) {
            if (b2 == 0) {
                i3 = lwbVar != null ? (int) lwbVar.l : getThemedColor(nwb.Ge);
            } else if (b2 == 1) {
                i3 = nwb.D0(nwb.Ge);
                long j = lwbVar.l;
                int i5 = (int) j;
                if (i5 != 0) {
                    i3 = i5;
                }
            } else {
                if (this.D1 instanceof g5d) {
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
                    int D0 = nwb.D0(nwb.Fe);
                    long j2 = lwbVar.k;
                    int i6 = (int) j2;
                    if (i6 != 0) {
                        D0 = i6;
                    } else if (j2 != 0) {
                        D0 = 0;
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
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.F0, (Property<cyb, Float>) View.ALPHA, z2 ? 1.0f : 0.0f);
                    c = 4;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.F0, (Property<cyb, Float>) View.SCALE_X, z2 ? 1.0f : 0.0f);
                    f = 1.0f;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.F0, (Property<cyb, Float>) View.SCALE_Y, z2 ? 1.0f : 0.0f);
                    j4d j4dVar = this.L0[0];
                    Property property = View.TRANSLATION_X;
                    b = 3;
                    i2 = 5;
                    i = 0;
                    animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(j4dVar, (Property<j4d, Float>) property, z2 ? bm.M(34.0f) : 0.0f), ObjectAnimator.ofFloat(this.L0[1], (Property<j4d, Float>) property, z2 ? -bm.M(34.0f) : 0.0f), ObjectAnimator.ofFloat(this.L0[2], (Property<j4d, Float>) property, z2 ? bm.M(34.0f) : 0.0f));
                    this.J0.setDuration(180L);
                    this.J0.addListener(new iyb(this, b3));
                    this.J0.setInterpolator(t63.g);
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
                cybVar = this.G0;
                if (cybVar == null) {
                    int i7 = cybVar.getTag() != null ? 1 : i;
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
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.G0, (Property<cyb, Float>) View.ALPHA, f);
                        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.G0, (Property<cyb, Float>) View.SCALE_X, f);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.G0, (Property<cyb, Float>) View.SCALE_Y, f);
                        j4d j4dVar2 = this.M0[0];
                        Property property2 = View.TRANSLATION_X;
                        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(j4dVar2, (Property<j4d, Float>) property2, -bm.M(34.0f));
                        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.M0[1], (Property<j4d, Float>) property2, bm.M(34.0f));
                        Animator[] animatorArr = new Animator[i2];
                        animatorArr[0] = ofFloat4;
                        animatorArr[1] = ofFloat5;
                        animatorArr[2] = ofFloat6;
                        animatorArr[b] = ofFloat7;
                        animatorArr[c] = ofFloat8;
                        animatorSet4.playTogether(animatorArr);
                        this.K0.setDuration(180L);
                        this.K0.addListener(new iyb(this, b));
                        this.K0.setInterpolator(t63.g);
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
        cybVar = this.G0;
        if (cybVar == null) {
        }
    }

    public final void s1() {
        int childCount = this.R0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.R0.getChildAt(i);
            if (childAt instanceof m98) {
                ((m98) childAt).w(true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(iwb iwbVar) {
        this.a.a = iwbVar;
    }

    @Override // us3
    public final void h(long j, long j2) {
    }

    @Override // us3
    public final void m(long j, long j2) {
    }

    public dzb(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new eyb(this);
        this.d = true;
        this.n = 1;
        awb awbVar = new awb(this, 0, false);
        this.T = awbVar;
        awb awbVar2 = new awb(this, 0, true);
        this.U = awbVar2;
        awb awbVar3 = new awb(this, 1, false);
        this.V = awbVar3;
        awb awbVar4 = new awb(this, 1, true);
        this.W = awbVar4;
        this.Z = -1;
        this.a0 = new rxb(this, (byte) 0);
        this.y0 = new tyb[2];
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
        this.U1 = new ty4(getParentActivity(), new wl8((Object) this, (byte) 23));
        this.V1 = false;
        this.W1 = false;
        this.b = (byte) 2;
        this.D1 = obj;
        this.E1 = bitmap;
        this.F1 = z;
        if (obj instanceof g5d) {
            g5d g5dVar = (g5d) obj;
            this.G1 = g5dVar.i;
            TLRPC.TL_wallPaper tL_wallPaper = g5dVar.g;
            this.Y0 = tL_wallPaper;
            if (tL_wallPaper != null) {
                float f = g5dVar.h;
                this.n1 = f;
                if (f < 0.0f && !nwb.I.o()) {
                    this.n1 *= -1.0f;
                }
            }
        }
        awbVar.v = true;
        awbVar3.v = true;
        awbVar2.v = true;
        awbVar4.v = true;
    }

    public dzb(mwb mwbVar) {
        this(mwbVar, false, 0, false, false);
    }
}
