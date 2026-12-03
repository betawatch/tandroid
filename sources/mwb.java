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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class mwb extends e implements ks3, zr7 {
    public FrameLayout A0;
    public float A1;
    public FrameLayout B0;
    public dwb B1;
    public fk5 C0;
    public dwb C1;
    public AnimatorSet D0;
    public Object D1;
    public final int E;
    public sc0 E0;
    public Bitmap E1;
    public final int F;
    public lvb F0;
    public boolean F1;
    public final int G;
    public lvb G0;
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
    public lwb K1;
    public final long L;
    public q1d[] L0;
    public long L1;
    public final long M;
    public q1d[] M0;
    public boolean M1;
    public final long N;
    public final FrameLayout[] N0;
    public boolean N1;
    public final float O;
    public final TextView[] O0;
    public boolean O1;
    public final String P;
    public final TextView[] P0;
    public k79 P1;
    public final int Q;
    public final FrameLayout[] Q0;
    public r7 Q1;
    public long R;
    public mub R0;
    public ValueAnimator R1;
    public c85 S;
    public kwb S0;
    public gp0 S1;
    public final jtb T;
    public u86 T0;
    public kvb T1;
    public final jtb U;
    public fj5 U0;
    public final zx4 U1;
    public final jtb V;
    public zz0 V0;
    public boolean V1;
    public final jtb W;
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
    public final nvb a;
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
    public final vtb g0;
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
    public foc l0;
    public int l1;
    public ValueAnimator l2;
    public pvb m0;
    public int m1;
    public int n;
    public UndoView n0;
    public float n1;
    public FrameLayout o0;
    public float o1;
    public lc9 p0;
    public float p1;
    public p30 q0;
    public float q1;
    public Drawable r;
    public qs4 r0;
    public ewb r1;
    public int s;
    public s87 s0;
    public mo2 s1;
    public boolean t0;
    public AnimatorSet t1;
    public a u0;
    public final PorterDuff.Mode u1;
    public k7 v0;
    public int v1;
    public final utb w;
    public ivb w0;
    public re0 w1;
    public boolean x;
    public iwb x0;
    public d2d x1;
    public final int y;
    public final cwb[] y0;
    public Bitmap y1;
    public cwb z0;
    public Bitmap z1;

    /* JADX WARN: Multi-variable type inference failed */
    public mwb(vtb vtbVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        utb i2;
        this.a = new nvb(this);
        this.d = true;
        this.n = 1;
        jtb jtbVar = new jtb(this, 0, false);
        this.T = jtbVar;
        jtb jtbVar2 = new jtb(this, 0, true);
        this.U = jtbVar2;
        jtb jtbVar3 = new jtb(this, 1, false);
        this.V = jtbVar3;
        jtb jtbVar4 = new jtb(this, 1, true);
        this.W = jtbVar4;
        this.Z = -1;
        this.a0 = new avb(this, (byte) 0);
        this.y0 = new cwb[2];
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
        this.U1 = new zx4(getParentActivity(), new fw8((Object) this, (byte) 19));
        this.V1 = false;
        this.W1 = false;
        this.b = i;
        this.h0 = z3;
        this.g0 = vtbVar;
        this.j0 = z;
        this.i0 = z2;
        if (i == 1) {
            i2 = vtbVar.i(!z2);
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
            i2 = vtbVar.i(false);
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
            wtb.M = wtb.B0();
            wtb.O = true;
            wtb.P = true;
            wtb.t(vtbVar, false, false);
        }
        ds7.e().k(ds7.x4, new Object[0]);
        jtbVar.v = true;
        jtbVar3.v = true;
        jtbVar2.v = true;
        jtbVar4.v = true;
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
        cwb cwbVar = this.z0;
        byte b = 1;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(cwbVar, (Property<cwb, Float>) View.SCALE_X, this.A1), ObjectAnimator.ofFloat(this.z0, (Property<cwb, Float>) View.SCALE_Y, this.A1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(cwbVar, (Property<cwb, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.z0, (Property<cwb, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.z0, (Property<cwb, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.z0, (Property<cwb, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.D0.setInterpolator(j63.g);
        this.D0.addListener(new rvb(this, b));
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
                getMessagesController().G0().b(this.L1, this.X1, new dvb(this, b));
                return;
            } else if (this.X1 == null) {
                return;
            }
        }
        if (!getUserConfig().p() && z) {
            showDialog(new cq8((e) this, 22, true));
            return;
        }
        vtb vtbVar = wtb.I;
        String h = vtbVar.h(null, this.H1);
        int i8 = 0;
        String h2 = this.H1 ? vtbVar.h(null, false) : h;
        File e = r1d.e(h);
        Object obj3 = this.D1;
        if (obj3 instanceof TLRPC.TL_wallPaper) {
            Bitmap bitmap = this.z1;
            if (bitmap != null) {
                try {
                    r1d.c(bitmap, Bitmap.CompressFormat.JPEG, e);
                } catch (Exception e2) {
                    ue4.g(e2, true);
                }
            } else {
                ImageReceiver imageReceiver = this.z0.getImageReceiver();
                if (imageReceiver.E() || imageReceiver.n0 != null) {
                    try {
                        r1d.c(imageReceiver.n(), Bitmap.CompressFormat.JPEG, e);
                    } catch (Exception e3) {
                        ue4.g(e3, true);
                    }
                }
                z2 = false;
                if (!z2) {
                    TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) this.D1;
                    pe4.H(this.currentAccount);
                    try {
                        z2 = r1d.a(pe4.L(tL_wallPaper3.document, null, true, true), e);
                    } catch (Exception e4) {
                        ue4.g(e4, true);
                        z2 = false;
                    }
                }
                j = 0;
            }
            z2 = true;
            if (!z2) {
            }
            j = 0;
        } else if (obj3 instanceof n2d) {
            TLRPC.TL_wallPaper tL_wallPaper4 = this.Y0;
            if (tL_wallPaper4 == null || tL_wallPaper4.document == null) {
                j = 0;
            } else {
                try {
                    pe4.H(this.currentAccount);
                    j = 0;
                    try {
                        z1d.e(jm5.c(x1d.b(this.Y0)), new sdb(pe4.L(this.Y0.document, null, true, true), (byte) 4));
                    } catch (Throwable th) {
                        th = th;
                        ue4.g(th, true);
                        z2 = true;
                        z3 = false;
                        i = 4;
                        if (this.H1) {
                        }
                        obj = this.D1;
                        int i9 = 45;
                        if (obj instanceof TLRPC.TL_wallPaper) {
                        }
                        qtb qtbVar = new qtb();
                        qtbVar.a = h2;
                        qtbVar.b = h;
                        qtbVar.c = str;
                        qtbVar.i = this.H1;
                        qtbVar.j = this.G1;
                        qtbVar.d = i8;
                        qtbVar.e = i4;
                        qtbVar.f = i3;
                        qtbVar.g = i5;
                        qtbVar.h = i2;
                        if (this.O1) {
                        }
                        qtbVar.k = this.n1;
                        obj2 = this.D1;
                        if (obj2 instanceof n2d) {
                        }
                        j2 = this.L1;
                        qtbVar.n = j2;
                        if (j2 != j) {
                        }
                        qtbVar.o = z;
                        yg7.s1(this.currentAccount).K4(file2, qtbVar, str == null && this.L1 == j, 0L);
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
            if (obj3 instanceof o2d) {
                o2d o2dVar = (o2d) obj3;
                if (o2dVar.b != 0 || "t".equals(o2dVar.a)) {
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
                            File file3 = o2dVar.e;
                            file = file3 != null ? file3 : o2dVar.d;
                        } else {
                            Bitmap createBitmap = Bitmap.createBitmap((int) this.b2, this.E1.getHeight(), Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(createBitmap);
                            i = 4;
                            canvas.translate(-((this.Z1 / this.Y1) * (this.E1.getWidth() - createBitmap.getWidth())), 0.0f);
                            canvas.drawBitmap(this.E1, 0.0f, 0.0f, (Paint) null);
                            File file4 = new File(pe4.A(4), Utilities.b.nextInt() + ".jpg");
                            o2dVar.d = file4;
                            r1d.c(createBitmap, Bitmap.CompressFormat.JPEG, file4);
                            createBitmap.recycle();
                            file = o2dVar.d;
                        }
                        z3 = file.equals(e);
                        if (z3) {
                            z2 = true;
                        } else {
                            try {
                                z2 = r1d.a(file, e);
                            } catch (Exception e6) {
                                e = e6;
                                ue4.g(e, true);
                                z2 = false;
                                if (this.H1) {
                                }
                                obj = this.D1;
                                int i92 = 45;
                                if (obj instanceof TLRPC.TL_wallPaper) {
                                }
                                qtb qtbVar2 = new qtb();
                                qtbVar2.a = h2;
                                qtbVar2.b = h;
                                qtbVar2.c = str;
                                qtbVar2.i = this.H1;
                                qtbVar2.j = this.G1;
                                qtbVar2.d = i8;
                                qtbVar2.e = i4;
                                qtbVar2.f = i3;
                                qtbVar2.g = i5;
                                qtbVar2.h = i2;
                                if (this.O1) {
                                }
                                qtbVar2.k = this.n1;
                                obj2 = this.D1;
                                if (obj2 instanceof n2d) {
                                }
                                j2 = this.L1;
                                qtbVar2.n = j2;
                                if (j2 != j) {
                                }
                                qtbVar2.o = z;
                                yg7.s1(this.currentAccount).K4(file2, qtbVar2, str == null && this.L1 == j, 0L);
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
                        ue4.g(e, true);
                        z2 = false;
                        if (this.H1) {
                        }
                        obj = this.D1;
                        int i922 = 45;
                        if (obj instanceof TLRPC.TL_wallPaper) {
                        }
                        qtb qtbVar22 = new qtb();
                        qtbVar22.a = h2;
                        qtbVar22.b = h;
                        qtbVar22.c = str;
                        qtbVar22.i = this.H1;
                        qtbVar22.j = this.G1;
                        qtbVar22.d = i8;
                        qtbVar22.e = i4;
                        qtbVar22.f = i3;
                        qtbVar22.g = i5;
                        qtbVar22.h = i2;
                        if (this.O1) {
                        }
                        qtbVar22.k = this.n1;
                        obj2 = this.D1;
                        if (obj2 instanceof n2d) {
                        }
                        j2 = this.L1;
                        qtbVar22.n = j2;
                        if (j2 != j) {
                        }
                        qtbVar22.o = z;
                        yg7.s1(this.currentAccount).K4(file2, qtbVar22, str == null && this.L1 == j, 0L);
                        if (z5) {
                        }
                        z7 = z6;
                        if (z7) {
                        }
                    }
                }
            } else {
                i = 4;
                if (obj3 instanceof os6) {
                    os6 os6Var = (os6) obj3;
                    TLRPC.Photo photo = os6Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize x = pe4.x(photo.sizes, this.J1, true, null, false);
                        pe4.H(this.currentAccount);
                        w = pe4.L(x, null, true, true);
                    } else {
                        w = br5.w(os6Var.C);
                    }
                    try {
                        z2 = r1d.a(w, e);
                    } catch (Exception e8) {
                        ue4.g(e8, true);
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
                    r1d.c(this.y1, Bitmap.CompressFormat.JPEG, r1d.e(h2));
                    z2 = true;
                } catch (Throwable th3) {
                    ue4.g(th3, true);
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
            } else if (obj instanceof n2d) {
                if ("d".equals(((n2d) obj).a)) {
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
                if (obj instanceof o2d) {
                    o2d o2dVar2 = (o2d) obj;
                    String str5 = o2dVar2.a;
                    z4 = z3;
                    file2 = o2dVar2.d;
                    str = str5;
                    i2 = 45;
                    tL_wallPaper = null;
                } else {
                    if (obj instanceof os6) {
                        os6 os6Var2 = (os6) obj;
                        TLRPC.Photo photo2 = os6Var2.K;
                        if (photo2 != null) {
                            tL_wallPaper2 = null;
                            TLRPC.PhotoSize x2 = pe4.x(photo2.sizes, this.J1, true, null, false);
                            pe4.H(this.currentAccount);
                            w2 = pe4.L(x2, null, true, true);
                        } else {
                            tL_wallPaper2 = null;
                            w2 = br5.w(os6Var2.C);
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
            qtb qtbVar222 = new qtb();
            qtbVar222.a = h2;
            qtbVar222.b = h;
            qtbVar222.c = str;
            qtbVar222.i = this.H1;
            qtbVar222.j = this.G1;
            qtbVar222.d = i8;
            qtbVar222.e = i4;
            qtbVar222.f = i3;
            qtbVar222.g = i5;
            qtbVar222.h = i2;
            if (this.O1) {
                float f3 = this.p1;
                if (f3 >= f) {
                    qtbVar222.k = f3;
                    obj2 = this.D1;
                    if (obj2 instanceof n2d) {
                        n2d n2dVar = (n2d) obj2;
                        String str6 = ("c".equals(str) || "t".equals(str) || "d".equals(str)) ? null : str;
                        float f4 = n2dVar.h;
                        if (f4 < f && !wtb.I.o()) {
                            f4 *= -1.0f;
                        }
                        if (n2dVar.k != null && n2dVar.b == i8 && n2dVar.c == i4 && n2dVar.d == i3 && n2dVar.e == i5 && TextUtils.equals(n2dVar.a, str6) && n2dVar.f == i2 && (this.Y0 == null || Math.abs(f4 - this.n1) < 0.001f)) {
                            TLRPC.WallPaper wallPaper = n2dVar.k;
                            qtbVar222.l = wallPaper.id;
                            qtbVar222.m = wallPaper.access_hash;
                        }
                    }
                    j2 = this.L1;
                    qtbVar222.n = j2;
                    if (j2 != j && (Y1 = getMessagesController().Y1(this.L1)) != null) {
                        qtbVar222.t = Y1.wallpaper;
                    }
                    qtbVar222.o = z;
                    yg7.s1(this.currentAccount).K4(file2, qtbVar222, str == null && this.L1 == j, 0L);
                    if (z5) {
                        z6 = true;
                    } else {
                        if (this.L1 != j) {
                            if (file2 == null || getMessagesController().K2 != qtbVar222) {
                                z8 = false;
                                qg2.e(this.currentAccount).s(this.L1, null, qtbVar222, this.s0, new rc((byte) 10));
                            } else {
                                tL_wallPaper = new TLRPC.TL_wallPaper();
                                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                                tL_wallPaper.settings = tL_wallPaperSettings;
                                tL_wallPaperSettings.intensity = (int) (qtbVar222.k * 100.0f);
                                tL_wallPaperSettings.blur = qtbVar222.i;
                                tL_wallPaperSettings.motion = qtbVar222.j;
                                tL_wallPaper.uploadingImage = file2.getAbsolutePath();
                                Bitmap createBitmap2 = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                                Canvas canvas2 = new Canvas(createBitmap2);
                                float max = Math.max(50.0f / this.z0.getMeasuredWidth(), 50.0f / this.z0.getMeasuredHeight());
                                canvas2.scale(max, max);
                                int measuredHeight = this.z0.getMeasuredHeight();
                                int measuredWidth = this.z0.getMeasuredWidth();
                                cwb cwbVar = this.z0;
                                if (measuredHeight > measuredWidth) {
                                    f2 = f;
                                    canvas2.translate(f2, (-(cwbVar.getMeasuredHeight() - this.z0.getMeasuredWidth())) / 2.0f);
                                } else {
                                    f2 = f;
                                    canvas2.translate((-(cwbVar.getMeasuredWidth() - this.z0.getMeasuredHeight())) / 2.0f, f2);
                                }
                                float f5 = this.p1;
                                this.p1 = f2;
                                this.z0.draw(canvas2);
                                this.p1 = f5;
                                Utilities.blurBitmap(createBitmap2, 3);
                                tL_wallPaper.stripedThumb = createBitmap2;
                                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                                cda.B(this.currentAccount);
                                tL_messageService.random_id = cda.D();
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
                                arrayList.add(new s87(this.currentAccount, tL_messageService, false, false));
                                new ArrayList().add(tL_messageService);
                                yg7.s1(this.currentAccount).y5(0, this.L1, arrayList);
                                if (this.L1 >= j) {
                                    TLRPC.UserFull Y12 = getMessagesController().Y1(this.L1);
                                    if (Y12 != null) {
                                        Y12.wallpaper = tL_wallPaper;
                                        ds7.f(this.currentAccount).k(ds7.E0, Long.valueOf(this.L1), Y12);
                                    }
                                } else {
                                    TLRPC.ChatFull N0 = getMessagesController().N0(-this.L1);
                                    if (N0 != null) {
                                        N0.wallpaper = tL_wallPaper;
                                        ds7 f6 = ds7.f(this.currentAccount);
                                        z8 = false;
                                        Object[] objArr = new Object[i];
                                        objArr[0] = N0;
                                        objArr[1] = 0;
                                        Boolean bool = Boolean.FALSE;
                                        objArr[2] = bool;
                                        objArr[3] = bool;
                                        f6.k(ds7.T, objArr);
                                    }
                                }
                                z8 = false;
                            }
                            this.f2 = true;
                            lwb lwbVar = this.K1;
                            if (lwbVar != null) {
                                lwbVar.a(tL_wallPaper);
                            }
                            finishFragment();
                            z7 = z8;
                            if (z7) {
                                lwb lwbVar2 = this.K1;
                                if (lwbVar2 != null) {
                                    lwbVar2.a(tL_wallPaper);
                                }
                                finishFragment();
                                return;
                            }
                            return;
                        }
                        wtb.b0 = getThemedColor(wtb.cd);
                        wtb.I.v("t".equals(qtbVar222.c) ? null : qtbVar222);
                        z6 = true;
                        wtb.s1(true);
                        if (!z4) {
                            br5.z().N(Utilities.a(e.getAbsolutePath()) + "@100_100");
                        }
                    }
                    z7 = z6;
                    if (z7) {
                    }
                }
            }
            qtbVar222.k = this.n1;
            obj2 = this.D1;
            if (obj2 instanceof n2d) {
            }
            j2 = this.L1;
            qtbVar222.n = j2;
            if (j2 != j) {
                qtbVar222.t = Y1.wallpaper;
            }
            qtbVar222.o = z;
            yg7.s1(this.currentAccount).K4(file2, qtbVar222, str == null && this.L1 == j, 0L);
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
        qtb qtbVar2222 = new qtb();
        qtbVar2222.a = h2;
        qtbVar2222.b = h;
        qtbVar2222.c = str;
        qtbVar2222.i = this.H1;
        qtbVar2222.j = this.G1;
        qtbVar2222.d = i8;
        qtbVar2222.e = i4;
        qtbVar2222.f = i3;
        qtbVar2222.g = i5;
        qtbVar2222.h = i2;
        if (this.O1) {
        }
        qtbVar2222.k = this.n1;
        obj2 = this.D1;
        if (obj2 instanceof n2d) {
        }
        j2 = this.L1;
        qtbVar2222.n = j2;
        if (j2 != j) {
        }
        qtbVar2222.o = z;
        yg7.s1(this.currentAccount).K4(file2, qtbVar2222, str == null && this.L1 == j, 0L);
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
        wtb.o();
        ds7.e().n(this, ds7.C4);
        utb utbVar = this.w;
        if (b == 1) {
            if (this.i0) {
                utbVar.c = this.y;
                utbVar.d = this.E;
                utbVar.e = this.F;
                utbVar.f = this.G;
                utbVar.g = this.H;
                utbVar.h = this.I;
                utbVar.i = this.J;
                utbVar.j = this.K;
                utbVar.k = this.L;
                utbVar.l = this.M;
                utbVar.m = this.N;
                utbVar.n = this.Q;
                utbVar.o = this.P;
                utbVar.p = this.O;
            }
            wtb.x1(this.g0, false, true, false, false, false);
        } else {
            if (utbVar != null) {
                wtb.x1(this.g0, false, this.j0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).W(false, false);
            if (this.j0) {
                vtb vtbVar = this.g0;
                if (vtbVar.b != null && wtb.H.get(vtbVar.k()) == null) {
                    new File(vtbVar.b).delete();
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
            utb utbVar = this.w;
            if (utbVar.c == this.y && utbVar.d == this.E && utbVar.e == this.F && utbVar.f == this.G && utbVar.g == this.H && utbVar.h == this.I && utbVar.i == this.J && utbVar.j == this.K && utbVar.k == this.L && utbVar.l == this.M && utbVar.m == this.N && Math.abs(utbVar.p - this.O) <= 0.001f && utbVar.n == this.Q) {
                String str = utbVar.o;
                TLRPC.TL_wallPaper tL_wallPaper = this.Y0;
                if (str.equals(tL_wallPaper != null ? tL_wallPaper.slug : "")) {
                    if (this.Y0 != null) {
                        if (utbVar.q == this.G1) {
                        }
                    }
                }
            }
            if (!z) {
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = of6.M0(2131745659, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = of6.M0(2131745660, null);
            alertDialog$Builder.j(of6.M0(2131745661, null), new cvb(this, (byte) 3));
            alertDialog$Builder.g(of6.M0(2131747294, null), new cvb(this, (byte) 4));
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
            x62Var.I(getThemedColor(wtb.G8));
            this.e.O(getThemedColor(wtb.E8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(wtb.d6)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        sc0 sc0Var = this.E0;
        if (sc0Var != null) {
            sc0Var.invalidate();
        }
        if (this.r1 != null) {
            qo5 qo5Var = this.parentLayout;
            if (qo5Var == null || qo5Var.getBottomSheet() == null) {
                setNavigationBarColor(getThemedColor(wtb.h5));
            } else {
                this.parentLayout.getBottomSheet().H(getThemedColor(wtb.h5));
                if (this.b == 2 && this.L1 != 0) {
                    this.parentLayout.getBottomSheet().t0(-16777216);
                }
            }
        }
        if (this.L0 != null) {
            int i2 = 0;
            while (true) {
                q1d[] q1dVarArr = this.L0;
                if (i2 >= q1dVarArr.length) {
                    break;
                }
                q1d q1dVar = q1dVarArr[i2];
                if (q1dVar != null) {
                    q1dVar.invalidate();
                }
                i2++;
            }
        }
        if (this.M0 != null) {
            while (true) {
                q1d[] q1dVarArr2 = this.M0;
                if (i >= q1dVarArr2.length) {
                    break;
                }
                q1d q1dVar2 = q1dVarArr2[i];
                if (q1dVar2 != null) {
                    q1dVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.g2;
        if (textView != null) {
            uub.X(textView, wtb.G6, this.a);
        }
        p pVar = this.X;
        if (pVar != null) {
            pVar.invalidate();
        }
        qs4 qs4Var = this.r0;
        if (qs4Var != null) {
            qs4Var.updateColors();
        }
    }

    public final int T0() {
        return ne2.U(this.currentAccount, -this.L1) ? getMessagesController().l4.q2.f() : getMessagesController().l4.i2.f();
    }

    public final ArrayList U0() {
        r10 r10Var = new r10(this, (byte) 22);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.l0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.s8));
        arrayList.add(new wub(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.C8));
        arrayList.add(new wub(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.D8));
        arrayList.add(new wub(this.u0, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, wtb.G8));
        arrayList.add(new wub(this.u0, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, wtb.E8));
        p pVar = this.X;
        if (pVar != null) {
            r7 r7Var = pVar.J;
            EditTextBoldCursor[] editTextBoldCursorArr = pVar.F;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new wub(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.L6));
                arrayList.add(new wub(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.k6));
                arrayList.add(new wub(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.l6));
            }
            arrayList.add(new wub(pVar.G, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.I5));
            if (r7Var != null) {
                r10 r10Var2 = new r10(pVar, (byte) 5);
                arrayList.add(new wub(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var2, wtb.G6));
                arrayList.add(new wub(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var2, wtb.E8));
                arrayList.add(new wub(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var2, wtb.F8));
                arrayList.add(new wub(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var2, wtb.G8));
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
            jtb jtbVar = this.T;
            jtb jtbVar2 = this.V;
            arrayList.add(new wub(this.w0, 0, new Class[]{ld2.class}, (Paint) null, new Drawable[]{jtbVar, jtbVar2}, (vub) null, wtb.ub));
            arrayList.add(new wub(this.w0, 0, new Class[]{ld2.class}, (Paint) null, new Drawable[]{jtbVar, jtbVar2}, (vub) null, wtb.vb));
            arrayList.add(new wub(this.w0, 0, new Class[]{ld2.class}, (Paint) null, new Drawable[]{jtbVar, jtbVar2}, (vub) null, wtb.wb));
            arrayList.add(new wub(this.w0, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Nd));
            arrayList.add(new wub(this.w0, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Tb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((wub) arrayList.get(i6)).n = this.a;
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
    
        r5 = wtb.C0(wtb.Fe);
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
    
        r5 = wtb.C0(wtb.Ge);
        r8 = r2.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0057, code lost:
    
        r5 = wtb.C0(wtb.He);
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
            utb utbVar = this.w;
            if (i == 1 || i == 2) {
                long j = this.K;
                if (j == 0) {
                    int C0 = wtb.C0(wtb.Ee);
                    int i2 = (int) utbVar.j;
                    if (i2 == 0) {
                        i2 = C0;
                    }
                }
            }
            if (i == 1 || i == 3) {
                if (this.y == utbVar.d) {
                    int i3 = utbVar.e;
                    int i4 = this.F;
                    if (i4 == 0 ? i3 == 0 || i3 == utbVar.c : i4 == i3) {
                        int i5 = utbVar.f;
                        int i6 = this.G;
                        if (i6 == 0 ? i5 == 0 : i6 == i5) {
                            int i7 = utbVar.g;
                            int i8 = this.H;
                            if (i8 == 0 ? i7 == 0 : i8 == i7) {
                                int i9 = utbVar.h;
                                int i10 = this.I;
                                if (i10 == 0 ? i9 == 0 : i10 == i9) {
                                    if (this.J == utbVar.i) {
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
        qo5 qo5Var = this.parentLayout;
        return (qo5Var == null || qo5Var.getBottomSheet() == null) ? false : true;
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
                q1d[] q1dVarArr = this.L0;
                if (i3 >= q1dVarArr.length) {
                    break;
                }
                q1d q1dVar = q1dVarArr[i3];
                if (q1dVar != null) {
                    q1dVar.setDimAmount(this.O1 ? this.p1 * this.q1 : 0.0f);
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
        dwb dwbVar = this.B1;
        if (dwbVar != null) {
            dwbVar.invalidate();
        }
        dwb dwbVar2 = this.C1;
        if (dwbVar2 != null) {
            dwbVar2.invalidate();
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
        i86 i86Var = new i86(23, this.currentAccount, this.a, getParentActivity(), this);
        i86Var.m1(xh1Var);
        i86Var.l1(this.X1, true);
        i86Var.n1(this.L1);
        if (!W0()) {
            i86Var.H2 = new avb(this, (byte) 1);
        }
        showDialog(i86Var);
    }

    public final void Z0() {
        vtb vtbVar = wtb.M;
        if (vtbVar == null) {
            return;
        }
        int i = vtbVar.a0;
        utb i2 = i >= 0 ? (utb) vtbVar.b0.get(i) : vtbVar.i(false);
        if (this.w != null) {
            b1();
            wtb.x1(this.g0, true, false, false, false, false);
            if (wtb.M != null) {
                wtb.O = false;
                wtb.P = false;
                wtb.M = null;
            }
            wtb.t(this.g0, true, this.h0);
            ((ActionBarLayout) this.parentLayout).W(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).W(false, false);
            File file = new File(this.g0.b);
            vtb vtbVar2 = this.g0;
            wtb.u(file, vtbVar2.a, vtbVar2.G, false);
            yg7.s1(this.g0.F).H4(this.g0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.g0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            ds7.e().k(ds7.s4, vtbVar, i2, Boolean.valueOf(this.j0));
        }
        wtb.K1(eVar);
    }

    public final /* synthetic */ void a1(TLObject tLObject) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        boolean z = tLObject instanceof TL_account.TL_wallPapers;
        utb utbVar = this.w;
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
                        if (utbVar != null && (str = utbVar.o) != null && str.equals(tL_wallPaper2.slug)) {
                            this.Y0 = tL_wallPaper2;
                            g1(false);
                            o1();
                        } else if (utbVar == null) {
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
            kwb kwbVar = this.S0;
            if (kwbVar != null) {
                kwbVar.f();
            }
            oj7.a0(this.currentAccount).q1(1, tL_wallPapers.wallpapers);
        }
        if (this.Y0 != null || utbVar == null || TextUtils.isEmpty(utbVar.o)) {
            return;
        }
        TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
        TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
        tL_inputWallPaperSlug.slug = utbVar.o;
        getwallpaper.wallpaper = tL_inputWallPaperSlug;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(getwallpaper, new gvb(this, b)), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.i5));
        hashSet.add(Integer.valueOf(wtb.h5));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.ec));
        hashSet.add(Integer.valueOf(wtb.fe));
        hashSet.add(Integer.valueOf(wtb.jc));
        hashSet.add(Integer.valueOf(wtb.ee));
        hashSet.add(Integer.valueOf(wtb.Wb));
        hashSet.add(Integer.valueOf(wtb.Rd));
        hashSet.add(Integer.valueOf(wtb.Ub));
        hashSet.add(Integer.valueOf(wtb.Pd));
        hashSet.add(Integer.valueOf(wtb.Rb));
        hashSet.add(Integer.valueOf(wtb.Ld));
        hashSet.add(Integer.valueOf(wtb.jd));
        hashSet.add(Integer.valueOf(wtb.Db));
        hashSet.add(Integer.valueOf(wtb.Cb));
        hashSet.add(Integer.valueOf(wtb.Bb));
        hashSet.add(Integer.valueOf(wtb.Ab));
        hashSet.add(Integer.valueOf(wtb.Wc));
        hashSet.add(Integer.valueOf(wtb.Vc));
        hashSet.add(Integer.valueOf(wtb.tb));
        hashSet.add(Integer.valueOf(wtb.sb));
        hashSet.add(Integer.valueOf(wtb.rb));
        hashSet.add(Integer.valueOf(wtb.ta));
        hashSet.add(Integer.valueOf(wtb.Uc));
        hashSet.add(Integer.valueOf(wtb.ra));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.Mj));
        hashSet.add(Integer.valueOf(wtb.Kj));
        hashSet.add(Integer.valueOf(wtb.Je));
        hashSet.add(Integer.valueOf(wtb.Ke));
        hashSet.add(Integer.valueOf(wtb.s8));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.B8));
    }

    public final void b1() {
        TLRPC.TL_wallPaper tL_wallPaper;
        utb utbVar = this.w;
        if (utbVar == null || TextUtils.isEmpty(utbVar.o) || (tL_wallPaper = this.Y0) == null || tL_wallPaper.document == null) {
            return;
        }
        try {
            pe4.H(this.currentAccount);
            z1d.e(jm5.c(utbVar.o), new sdb(pe4.L(this.Y0.document, null, true, true), (byte) 3));
        } catch (Throwable th) {
            ue4.g(th, true);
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
        qo5 qo5Var;
        final byte b;
        byte b2;
        int i;
        cwb[] cwbVarArr;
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
        nvb nvbVar;
        byte b4;
        final int i8;
        FrameLayout.LayoutParams e;
        float f2;
        float f3;
        vtb vtbVar;
        ?? r14;
        byte b5;
        final byte b6;
        qo5 qo5Var2;
        int i9;
        this.T.p = getResourceProvider();
        this.U.p = getResourceProvider();
        this.V.p = getResourceProvider();
        this.W.p = getResourceProvider();
        byte b7 = 1;
        this.hasOwnBackground = true;
        ewb ewbVar = this.r1;
        byte b8 = 0;
        boolean z3 = (ewbVar == null || this.L1 == 0) ? false : true;
        this.N1 = z3;
        if (z3) {
            Object obj2 = this.D1;
            if (!(obj2 instanceof o2d)) {
                if (obj2 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                    if (tL_wallPaper.document != null) {
                    }
                }
            }
            z = true;
            this.O1 = z;
            if (z) {
                this.q1 = ewbVar.b() ? 1.0f : 0.0f;
            }
            qo5Var = this.parentLayout;
            if (qo5Var != null && ((ActionBarLayout) qo5Var).y()) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.o0 = new FrameLayout(context);
            b = 3;
            if (this.O1 && lka.Q < 3) {
                ol.e3(new avb(this, b), 2000L);
            }
            this.actionBar.w().a(0, R.drawable.outline_header_search).M().K(new yvb()).setSearchFieldHint(of6.L0(2131745551));
            this.actionBar.setBackButtonDrawable(new e67());
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitle(of6.L0(2131743811));
            aeb aebVar = new aeb(b, context, this);
            this.o0 = aebVar;
            uub.h(wtb.d6, getResourceProvider(), aebVar);
            this.o0.addView(this.actionBar, sye.c(-2.0f, -1));
            lc9 lc9Var = new lc9(context);
            this.p0 = lc9Var;
            lc9Var.setVerticalScrollBarEnabled(true);
            this.p0.setItemAnimator(null);
            this.p0.setLayoutAnimation(null);
            this.p0.setLayoutManager(new u86(1, false));
            final byte b9 = 2;
            this.p0.setVerticalScrollbarPosition(!of6.a0 ? 1 : 2);
            lc9 lc9Var2 = this.p0;
            b2 = this.b;
            lc9Var2.setPadding(0, 0, 0, ol.M(b2 == 0 ? 12.0f : 0.0f));
            this.p0.setOnItemClickListener(new m5(b8));
            this.o0.addView(this.p0, sye.e(-1, -1, 51));
            qs4 qs4Var = new qs4(context, this.resourceProvider);
            this.r0 = qs4Var;
            qs4Var.setImageResource(R.drawable.floating_pencil);
            this.o0.addView(this.r0, qs4.b());
            p30 p30Var = new p30(context);
            this.q0 = p30Var;
            this.p0.setAdapter(p30Var);
            this.v0 = new k7(b, context, this);
            this.x0 = new iwb(this, context);
            this.u0 = createActionBar(context);
            if (ol.P1()) {
                this.u0.setOccupyStatusBar(false);
            }
            this.u0.setBackButtonDrawable(new de0(false));
            this.u0.setActionBarMenuOnItemClick(new bwb(this));
            i = 0;
            while (true) {
                cwbVarArr = this.y0;
                if (i < 2) {
                    break;
                }
                cwbVarArr[i] = new cwb(this, (Activity) getContext());
                this.v0.addView(cwbVarArr[i], sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                i++;
            }
            cwb cwbVar = cwbVarArr[0];
            this.z0 = cwbVar;
            cwbVar.setVisibility(0);
            cwbVarArr[1].setVisibility(8);
            if (b2 == 2) {
                this.z0.getImageReceiver().h1 = new cvb(this, b8);
            }
            z2 = this.x0.e;
            vtb vtbVar2 = this.g0;
            final byte b10 = 4;
            if (!z2) {
                this.u0.setTitle("Telegram Beta Chat");
                this.u0.setSubtitle(of6.G(505, "Members", new Object[0]));
            } else if (b2 == 2) {
                long j = this.L1;
                a aVar = this.u0;
                if (j != 0) {
                    aVar.setTitle(of6.L0(2131742496));
                } else {
                    aVar.setTitle(of6.L0(2131753726));
                }
                r6 w = this.u0.w();
                Object obj3 = this.D1;
                if ((obj3 instanceof o2d) && ((o2d) obj3).e != null) {
                    w.a(7, R.drawable.msg_header_draw);
                }
                if (this.L1 == 0) {
                    boolean z4 = d21.a;
                    Object obj4 = this.D1;
                    if (((obj4 instanceof n2d) && !"d".equals(((n2d) obj4).a)) || (this.D1 instanceof TLRPC.TL_wallPaper)) {
                        w.a(5, R.drawable.msg_header_share);
                    }
                }
                if (this.L1 != 0 && this.N1) {
                    k79 k79Var = new k79(R.raw.sun, ol.M(28.0f), ol.M(28.0f), true, null);
                    this.P1 = k79Var;
                    this.Q1 = w.d(6, k79Var);
                    this.P1.h = true;
                    ewb ewbVar2 = this.r1;
                    if (ewbVar2 == null || ewbVar2.b()) {
                        this.P1.I(35);
                        this.P1.L(36);
                    } else {
                        this.P1.L(0);
                        this.P1.I(0);
                    }
                    this.P1.a0 = true;
                    int u0 = wtb.u0(wtb.J9);
                    this.P1.M(u0, "Sunny");
                    this.P1.M(u0, "Path 6");
                    this.P1.M(u0, "Path");
                    this.P1.M(u0, "Path 5");
                    this.P1.j();
                }
            } else if (b2 == 1) {
                r6 w2 = this.u0.w();
                this.f = w2.e(4, of6.L0(2131745661));
                x62 x62Var = new x62(this, context, w2);
                this.e = x62Var;
                x62Var.setSubMenuOpenSide(1);
                this.e.g(2, of6.L0(2131751973));
                this.e.g(1, of6.L0(2131751972));
                this.e.g(3, of6.L0(2131751971));
                x62 x62Var2 = this.e;
                x62Var2.S = false;
                x62Var2.setForceSmoothKeyboard(true);
                this.u0.addView(this.e, sye.d(-2, -1.0f, 51, ol.P1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
                this.e.setOnClickListener(new View.OnClickListener(this) { // from class: bvb
                    public final /* synthetic */ mwb b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = b9;
                        mwb mwbVar = this.b;
                        switch (b11) {
                            case 0:
                                mwbVar.P0(false);
                                break;
                            case 1:
                                mwbVar.Z0();
                                break;
                            case 2:
                                mwbVar.e.U(null, null);
                                break;
                            case 3:
                                mwbVar.O0(false);
                                break;
                            default:
                                mwbVar.O0(true);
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
                int i10 = wtb.A8;
                uub.X(textView2, i10, getResourceProvider());
                this.h.setTypeface(ol.o());
                this.h.setText(of6.L0(2131751972));
                Drawable mutate = context.getResources().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                uub.x(this.h, mutate, i10, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                this.h.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
                this.h.setCompoundDrawablePadding(ol.M(4.0f));
                this.h.setPadding(0, 0, ol.M(10.0f), 0);
                this.e.addView(this.h, sye.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 1.0f));
            } else {
                TLRPC.TL_theme tL_theme = vtbVar2.G;
                String l = tL_theme != null ? tL_theme.title : vtbVar2.l();
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf >= 0) {
                    l = l.substring(0, lastIndexOf);
                }
                this.u0.setTitle(l);
                TLRPC.TL_theme tL_theme2 = vtbVar2.G;
                if (tL_theme2 == null || (i2 = tL_theme2.installs_count) <= 0) {
                    this.u0.setSubtitle(of6.w((System.currentTimeMillis() / 1000) - 3600, null));
                } else {
                    this.u0.setSubtitle(of6.G(i2, "ThemeInstallCount", new Object[0]));
                }
            }
            this.w0 = new ivb(this, context);
            jvb jvbVar = new jvb(this);
            jvbVar.C = false;
            this.w0.setItemAnimator(jvbVar);
            this.w0.setVerticalScrollBarEnabled(true);
            this.w0.setOverScrollMode(2);
            ivb ivbVar = this.w0;
            if (b2 != 2) {
                ivbVar.setPadding(0, ol.M(4.0f), 0, (ol.M(72 + ((this.M1 || this.L1 <= 0) ? 0 : 58)) - 12) + (W0() ? ol.n : 0));
            } else if (b2 == 1) {
                ivbVar.setPadding(0, ol.M(4.0f), 0, ol.M(16.0f));
            } else {
                ivbVar.setPadding(0, ol.M(4.0f), 0, ol.M(4.0f));
            }
            this.w0.setClipToPadding(false);
            this.w0.setLayoutManager(new u86(1, true));
            this.w0.setVerticalScrollbarPosition(!of6.a0 ? 1 : 2);
            k7 k7Var = this.v0;
            ivb ivbVar2 = this.w0;
            if (b2 != 1) {
                k7Var.addView(ivbVar2, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 273.0f));
                this.w0.setOnItemClickListener(new cvb(this, b7));
                f = 16.0f;
                i3 = -1;
            } else {
                f = 16.0f;
                i3 = -1;
                k7Var.addView(ivbVar2, sye.e(-1, -1, 51));
            }
            this.w0.setOnScrollListener(new p6b(this, b));
            this.v0.addView(this.u0, sye.c(-2.0f, i3));
            d2d d2dVar = new d2d(context);
            this.x1 = d2dVar;
            d2dVar.n = new cvb(this, b9);
            utb utbVar = this.w;
            if (b2 != 1 || b2 == 2) {
                if (b2 != 2) {
                    sc0 sc0Var = new sc0(this, context, W0());
                    this.E0 = sc0Var;
                    sc0Var.setWillNotDraw(false);
                    i4 = 2;
                    this.E0.setPadding(ol.M(12.0f), ol.M(12.0f), ol.M(12.0f), ol.M(12.0f) + (W0() ? ol.n : 0));
                    this.v0.addView(this.E0, sye.e(-1, 0, 81));
                    dwb dwbVar = new dwb(this, context);
                    this.B1 = dwbVar;
                    d5f.b(dwbVar, 0.033f, 1.2f);
                    m1(false);
                    this.B1.setOnClickListener(new View.OnClickListener(this) { // from class: bvb
                        public final /* synthetic */ mwb b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b11 = b;
                            mwb mwbVar = this.b;
                            switch (b11) {
                                case 0:
                                    mwbVar.P0(false);
                                    break;
                                case 1:
                                    mwbVar.Z0();
                                    break;
                                case 2:
                                    mwbVar.e.U(null, null);
                                    break;
                                case 3:
                                    mwbVar.O0(false);
                                    break;
                                default:
                                    mwbVar.O0(true);
                                    break;
                            }
                        }
                    });
                    if (this.L1 <= 0 || this.M1 || this.s0 != null) {
                        this.E0.addView(this.B1, sye.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    } else {
                        dwb dwbVar2 = new dwb(this, context);
                        this.C1 = dwbVar2;
                        d5f.b(dwbVar2, 0.033f, 1.2f);
                        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.L1));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
                        if (!getUserConfig().p()) {
                            spannableStringBuilder.append((CharSequence) "l ");
                            spannableStringBuilder.setSpan(new mo2(R.drawable.msg_mini_lock3), 0, 1, 33);
                        }
                        spannableStringBuilder.append((CharSequence) of6.Z(2131754196, lhc.r(X1)));
                        this.C1.c(spannableStringBuilder);
                        try {
                            dwb dwbVar3 = this.C1;
                            dwbVar3.c(sx3.l(dwbVar3.a(), this.C1.a.g(), false));
                        } catch (Exception unused) {
                        }
                        this.C1.setOnClickListener(new View.OnClickListener(this) { // from class: bvb
                            public final /* synthetic */ mwb b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b11 = b10;
                                mwb mwbVar = this.b;
                                switch (b11) {
                                    case 0:
                                        mwbVar.P0(false);
                                        break;
                                    case 1:
                                        mwbVar.Z0();
                                        break;
                                    case 2:
                                        mwbVar.e.U(null, null);
                                        break;
                                    case 3:
                                        mwbVar.O0(false);
                                        break;
                                    default:
                                        mwbVar.O0(true);
                                        break;
                                }
                            }
                        });
                        this.E0.addView(this.B1, sye.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 58.0f));
                        this.E0.addView(this.C1, sye.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    }
                    if (this.O1) {
                        gp0 gp0Var = new gp0(this, (Activity) getContext());
                        this.S1 = gp0Var;
                        gp0Var.setPadding(ol.M(f), ol.M(f), ol.M(f), ol.M(f));
                        this.v0.addView(this.S1, sye.e(ds7.y3, 76, 49));
                        kvb kvbVar = new kvb(getContext(), 3);
                        this.T1 = kvbVar;
                        kvbVar.c(this.p1);
                        this.T1.b();
                        kvb kvbVar2 = this.T1;
                        kvbVar2.h = new dvb(this, b8);
                        this.S1.addView(kvbVar2);
                        ewb ewbVar3 = this.r1;
                        if (ewbVar3 != null) {
                            this.T1.setVisibility(ewbVar3.b() ? 0 : 8);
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
                int themedColor = getThemedColor(wtb.d6);
                this.s = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                cn9.p(new TextPaint(1), ol.M(14.0f));
                obj = this.D1;
                if (b2 != 1 || (obj instanceof n2d)) {
                    if ((obj instanceof n2d) || !"d".equals(((n2d) obj).a)) {
                        i5 = 3;
                        String[] strArr = new String[i5];
                        int[] iArr = new int[i5];
                        this.L0 = new q1d[i5];
                        if (i5 != 0) {
                            this.A0 = new FrameLayout(context);
                            if (b2 == 1 || (this.D1 instanceof n2d)) {
                                strArr[0] = of6.L0(2131753730);
                                strArr[1] = of6.L0(2131753727);
                                strArr[i4] = of6.L0(2131753728);
                            } else {
                                strArr[0] = of6.L0(2131753735);
                                strArr[1] = of6.L0(2131753728);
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
                            lvb lvbVar = new lvb(this, context, (byte) 0);
                            this.F0 = lvbVar;
                            lvbVar.setWillNotDraw(false);
                            this.F0.setVisibility(this.d1 != 0 ? 0 : 4);
                            this.F0.setScaleX(this.d1 != 0 ? 1.0f : 0.1f);
                            this.F0.setScaleY(this.d1 != 0 ? 1.0f : 0.1f);
                            this.F0.setAlpha(this.d1 != 0 ? 1.0f : 0.0f);
                            this.F0.setTag(this.d1 != 0 ? Integer.valueOf(b3) : null);
                            this.A0.addView(this.F0, sye.e(48, 48, 17));
                            this.F0.setOnClickListener(new mvb(this, (byte) 0));
                            ImageView imageView = new ImageView(context);
                            this.H0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.H0.setImageResource(R.drawable.bg_rotate_large);
                            this.F0.addView(this.H0, sye.e(-2, -2, 17));
                        } else {
                            b3 = 1;
                            i6 = 0;
                        }
                        i7 = 0;
                        while (true) {
                            nvbVar = this.a;
                            if (i7 >= i5) {
                                break;
                            }
                            this.L0[i7] = new q1d(context, ((b2 == b3 || (this.D1 instanceof n2d)) && i7 == 0) ? false : true, this.z0, nvbVar);
                            this.L0[i7].setBackgroundColor(this.b1);
                            q1d q1dVar = this.L0[i7];
                            String str = strArr[i7];
                            int i13 = iArr[i7];
                            q1dVar.f = str;
                            q1dVar.h = i13;
                            q1dVar.n = i6;
                            int i14 = 1;
                            if (b2 != 1) {
                                if (this.D1 instanceof n2d) {
                                    i14 = 1;
                                } else {
                                    q1dVar.a(i7 == 0 ? this.H1 : this.G1, false);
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
                                    final q1d q1dVar2 = this.L0[i7];
                                    final byte b12 = 0;
                                    q1dVar2.setOnClickListener(new View.OnClickListener(this) { // from class: evb
                                        public final /* synthetic */ mwb b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b13 = b12;
                                            q1d q1dVar3 = q1dVar2;
                                            int i15 = i7;
                                            mwb mwbVar = this.b;
                                            switch (b13) {
                                                case 0:
                                                    byte b14 = mwbVar.b;
                                                    FrameLayout[] frameLayoutArr = mwbVar.N0;
                                                    if (mwbVar.A0.getAlpha() == 1.0f && mwbVar.t1 == null) {
                                                        if ((b14 != 1 && !(mwbVar.D1 instanceof n2d)) || i15 != 2) {
                                                            if (i15 != 1 || (b14 != 1 && !(mwbVar.D1 instanceof n2d))) {
                                                                if (!(mwbVar.D1 instanceof n2d)) {
                                                                    if (b14 != 1) {
                                                                        q1dVar3.a(!q1dVar3.s, true);
                                                                        boolean z5 = q1dVar3.s;
                                                                        if (i15 != 0) {
                                                                            mwbVar.G1 = z5;
                                                                            mwbVar.x1.b(z5);
                                                                            mwbVar.N0();
                                                                            break;
                                                                        } else {
                                                                            mwbVar.H1 = z5;
                                                                            if (z5) {
                                                                                mwbVar.z0.getImageReceiver().V0 = true;
                                                                            }
                                                                            mwbVar.n1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    mwbVar.k1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (mwbVar.L0[1].s) {
                                                                    mwbVar.a1 = mwbVar.Y0;
                                                                    mwbVar.z0.setImageDrawable(null);
                                                                    mwbVar.Y0 = null;
                                                                    mwbVar.G1 = false;
                                                                    mwbVar.o1();
                                                                    mwbVar.N0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b14 == 1) {
                                                                            mwbVar.k1(0, true, true);
                                                                        } else {
                                                                            mwbVar.k1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    mwbVar.e1(mwbVar.a1 != null ? -1 : 0);
                                                                    if (b14 == 1) {
                                                                        mwbVar.k1(1, true, true);
                                                                    } else {
                                                                        mwbVar.k1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                mwbVar.L0[1].a(mwbVar.Y0 != null, true);
                                                                mwbVar.s1();
                                                                mwbVar.R0.m1();
                                                                mwbVar.q1();
                                                                break;
                                                            }
                                                        } else {
                                                            q1dVar3.a(!q1dVar3.s, true);
                                                            boolean z6 = q1dVar3.s;
                                                            mwbVar.G1 = z6;
                                                            mwbVar.x1.b(z6);
                                                            mwbVar.N0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (mwbVar.B0.getAlpha() == 1.0f && i15 == 0) {
                                                        q1dVar3.a(!q1dVar3.s, true);
                                                        mwbVar.w.i = q1dVar3.s;
                                                        wtb.r1(true, true);
                                                        mwbVar.w0.m1();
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
                                q1dVar.a((this.Y0 == null && (utbVar == null || TextUtils.isEmpty(utbVar.o))) ? false : true, false);
                            } else if (i7 == i4) {
                                q1dVar.a(this.G1, false);
                            }
                            int M2 = ol.M(56.0f) + i6;
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(M2, -2);
                            layoutParams2.gravity = 17;
                            if (i5 != 3) {
                            }
                            this.A0.addView(this.L0[i7], layoutParams2);
                            final q1d q1dVar22 = this.L0[i7];
                            final byte b122 = 0;
                            q1dVar22.setOnClickListener(new View.OnClickListener(this) { // from class: evb
                                public final /* synthetic */ mwb b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b13 = b122;
                                    q1d q1dVar3 = q1dVar22;
                                    int i15 = i7;
                                    mwb mwbVar = this.b;
                                    switch (b13) {
                                        case 0:
                                            byte b14 = mwbVar.b;
                                            FrameLayout[] frameLayoutArr = mwbVar.N0;
                                            if (mwbVar.A0.getAlpha() == 1.0f && mwbVar.t1 == null) {
                                                if ((b14 != 1 && !(mwbVar.D1 instanceof n2d)) || i15 != 2) {
                                                    if (i15 != 1 || (b14 != 1 && !(mwbVar.D1 instanceof n2d))) {
                                                        if (!(mwbVar.D1 instanceof n2d)) {
                                                            if (b14 != 1) {
                                                                q1dVar3.a(!q1dVar3.s, true);
                                                                boolean z5 = q1dVar3.s;
                                                                if (i15 != 0) {
                                                                    mwbVar.G1 = z5;
                                                                    mwbVar.x1.b(z5);
                                                                    mwbVar.N0();
                                                                    break;
                                                                } else {
                                                                    mwbVar.H1 = z5;
                                                                    if (z5) {
                                                                        mwbVar.z0.getImageReceiver().V0 = true;
                                                                    }
                                                                    mwbVar.n1();
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            mwbVar.k1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                            break;
                                                        }
                                                    } else {
                                                        if (mwbVar.L0[1].s) {
                                                            mwbVar.a1 = mwbVar.Y0;
                                                            mwbVar.z0.setImageDrawable(null);
                                                            mwbVar.Y0 = null;
                                                            mwbVar.G1 = false;
                                                            mwbVar.o1();
                                                            mwbVar.N0();
                                                            if (frameLayoutArr[1].getVisibility() == 0) {
                                                                if (b14 == 1) {
                                                                    mwbVar.k1(0, true, true);
                                                                } else {
                                                                    mwbVar.k1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                                }
                                                            }
                                                        } else {
                                                            mwbVar.e1(mwbVar.a1 != null ? -1 : 0);
                                                            if (b14 == 1) {
                                                                mwbVar.k1(1, true, true);
                                                            } else {
                                                                mwbVar.k1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                            }
                                                        }
                                                        mwbVar.L0[1].a(mwbVar.Y0 != null, true);
                                                        mwbVar.s1();
                                                        mwbVar.R0.m1();
                                                        mwbVar.q1();
                                                        break;
                                                    }
                                                } else {
                                                    q1dVar3.a(!q1dVar3.s, true);
                                                    boolean z6 = q1dVar3.s;
                                                    mwbVar.G1 = z6;
                                                    mwbVar.x1.b(z6);
                                                    mwbVar.N0();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (mwbVar.B0.getAlpha() == 1.0f && i15 == 0) {
                                                q1dVar3.a(!q1dVar3.s, true);
                                                mwbVar.w.i = q1dVar3.s;
                                                wtb.r1(true, true);
                                                mwbVar.w0.m1();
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
                            this.M0 = new q1d[2];
                            this.B0 = new FrameLayout(context);
                            String[] strArr2 = {of6.L0(2131753737), of6.L0(2131753730)};
                            int i15 = 0;
                            int i16 = 0;
                            for (int i17 = 2; i15 < i17; i17 = 2) {
                                int ceil2 = (int) Math.ceil(r10.measureText(strArr2[i15]));
                                iArr2[i15] = ceil2;
                                i16 = Math.max(i16, ceil2);
                                i15++;
                            }
                            if (utbVar != null) {
                                lvb lvbVar2 = new lvb(this, context, (byte) 1);
                                this.G0 = lvbVar2;
                                lvbVar2.setWillNotDraw(false);
                                this.G0.setVisibility(utbVar.f != 0 ? 0 : 4);
                                this.G0.setScaleX(utbVar.f != 0 ? 1.0f : 0.1f);
                                this.G0.setScaleY(utbVar.f != 0 ? 1.0f : 0.1f);
                                this.G0.setAlpha(utbVar.f != 0 ? 1.0f : 0.0f);
                                this.B0.addView(this.G0, sye.e(48, 48, 17));
                                this.G0.setOnClickListener(new mvb(this, (byte) 1));
                                ImageView imageView2 = new ImageView(context);
                                this.I0 = imageView2;
                                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                                this.I0.setImageResource(R.drawable.bg_rotate_large);
                                this.G0.addView(this.I0, sye.e(-2, -2, 17));
                                final int i18 = 0;
                                while (i18 < 2) {
                                    this.M0[i18] = new q1d(context, i18 == 0, this.z0, nvbVar);
                                    q1d q1dVar3 = this.M0[i18];
                                    String str2 = strArr2[i18];
                                    int i19 = iArr2[i18];
                                    q1dVar3.f = str2;
                                    q1dVar3.h = i19;
                                    q1dVar3.n = i16;
                                    if (i18 == 0) {
                                        q1dVar3.a(utbVar.i, false);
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
                                    final q1d q1dVar4 = this.M0[i18];
                                    final byte b13 = 1;
                                    q1dVar4.setOnClickListener(new View.OnClickListener(this) { // from class: evb
                                        public final /* synthetic */ mwb b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b132 = b13;
                                            q1d q1dVar32 = q1dVar4;
                                            int i152 = i18;
                                            mwb mwbVar = this.b;
                                            switch (b132) {
                                                case 0:
                                                    byte b14 = mwbVar.b;
                                                    FrameLayout[] frameLayoutArr = mwbVar.N0;
                                                    if (mwbVar.A0.getAlpha() == 1.0f && mwbVar.t1 == null) {
                                                        if ((b14 != 1 && !(mwbVar.D1 instanceof n2d)) || i152 != 2) {
                                                            if (i152 != 1 || (b14 != 1 && !(mwbVar.D1 instanceof n2d))) {
                                                                if (!(mwbVar.D1 instanceof n2d)) {
                                                                    if (b14 != 1) {
                                                                        q1dVar32.a(!q1dVar32.s, true);
                                                                        boolean z5 = q1dVar32.s;
                                                                        if (i152 != 0) {
                                                                            mwbVar.G1 = z5;
                                                                            mwbVar.x1.b(z5);
                                                                            mwbVar.N0();
                                                                            break;
                                                                        } else {
                                                                            mwbVar.H1 = z5;
                                                                            if (z5) {
                                                                                mwbVar.z0.getImageReceiver().V0 = true;
                                                                            }
                                                                            mwbVar.n1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    mwbVar.k1(i152, frameLayoutArr[i152].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (mwbVar.L0[1].s) {
                                                                    mwbVar.a1 = mwbVar.Y0;
                                                                    mwbVar.z0.setImageDrawable(null);
                                                                    mwbVar.Y0 = null;
                                                                    mwbVar.G1 = false;
                                                                    mwbVar.o1();
                                                                    mwbVar.N0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b14 == 1) {
                                                                            mwbVar.k1(0, true, true);
                                                                        } else {
                                                                            mwbVar.k1(i152, frameLayoutArr[i152].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    mwbVar.e1(mwbVar.a1 != null ? -1 : 0);
                                                                    if (b14 == 1) {
                                                                        mwbVar.k1(1, true, true);
                                                                    } else {
                                                                        mwbVar.k1(i152, frameLayoutArr[i152].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                mwbVar.L0[1].a(mwbVar.Y0 != null, true);
                                                                mwbVar.s1();
                                                                mwbVar.R0.m1();
                                                                mwbVar.q1();
                                                                break;
                                                            }
                                                        } else {
                                                            q1dVar32.a(!q1dVar32.s, true);
                                                            boolean z6 = q1dVar32.s;
                                                            mwbVar.G1 = z6;
                                                            mwbVar.x1.b(z6);
                                                            mwbVar.N0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (mwbVar.B0.getAlpha() == 1.0f && i152 == 0) {
                                                        q1dVar32.a(!q1dVar32.s, true);
                                                        mwbVar.w.i = q1dVar32.s;
                                                        wtb.r1(true, true);
                                                        mwbVar.w0.m1();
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
                        if (b2 != b4 || (this.D1 instanceof n2d)) {
                            this.H1 = false;
                            i8 = 0;
                            while (i8 < 2) {
                                ovb ovbVar = new ovb(this, context, i8, rect);
                                ViewGroup[] viewGroupArr = this.N0;
                                viewGroupArr[i8] = ovbVar;
                                if (i8 == 1 || b2 == 2) {
                                    ovbVar.setVisibility(4);
                                }
                                viewGroupArr[i8].setWillNotDraw(false);
                                int i20 = ds7.v4;
                                int i21 = ds7.m5;
                                if (b2 == 2) {
                                    if (i8 == 0) {
                                        i21 = 321;
                                    }
                                    e = sye.e(-1, i21, 83);
                                } else {
                                    if (i8 == 0) {
                                        i21 = 273;
                                    }
                                    e = sye.e(-1, i21, 83);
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
                                    pvb pvbVar = new pvb(this, context, (byte) 0);
                                    ViewGroup[] viewGroupArr2 = this.Q0;
                                    viewGroupArr2[i8] = pvbVar;
                                    pvbVar.setWillNotDraw(false);
                                    viewGroupArr2[i8].setPadding(0, ol.M(3.0f), 0, 0);
                                    viewGroupArr2[i8].setClickable(true);
                                    f3 = 21.0f;
                                    viewGroupArr[i8].addView(viewGroupArr2[i8], sye.e(-1, 51, 80));
                                    TextView textView3 = new TextView(context);
                                    TextView[] textViewArr = this.O0;
                                    textViewArr[i8] = textView3;
                                    textView3.setTextSize(1, 15.0f);
                                    textViewArr[i8].setTypeface(ol.o());
                                    TextView textView4 = textViewArr[i8];
                                    int i22 = wtb.sf;
                                    uub.X(textView4, i22, getResourceProvider());
                                    textViewArr[i8].setText(of6.L0(2131752562));
                                    textViewArr[i8].setGravity(17);
                                    textViewArr[i8].setPadding(ol.M(21.0f), 0, ol.M(21.0f), 0);
                                    TextView textView5 = textViewArr[i8];
                                    int i23 = wtb.i6;
                                    vtbVar = vtbVar2;
                                    uub.R(textView5, wtb.e0(getThemedColor(i23), 0), null, uub.M(i23), getResourceProvider());
                                    viewGroupArr2[i8].addView(textViewArr[i8], sye.e(-2, -1, 51));
                                    final byte b14 = 0;
                                    textViewArr[i8].setOnClickListener(new View.OnClickListener(this) { // from class: hvb
                                        public final /* synthetic */ mwb b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b15 = b14;
                                            int i24 = i8;
                                            mwb mwbVar = this.b;
                                            switch (b15) {
                                                case 0:
                                                    if (mwbVar.t1 == null) {
                                                        if (i24 == 0) {
                                                            mwbVar.j1 = mwbVar.k1;
                                                            mwbVar.f1(mwbVar.i1, 3, true);
                                                            mwbVar.f1(mwbVar.h1, 2, true);
                                                            mwbVar.f1(mwbVar.g1, 1, true);
                                                            mwbVar.f1(mwbVar.c1, 0, true);
                                                        } else {
                                                            TLRPC.TL_wallPaper tL_wallPaper2 = mwbVar.Z0;
                                                            mwbVar.Y0 = tL_wallPaper2;
                                                            cwb cwbVar2 = mwbVar.z0;
                                                            if (tL_wallPaper2 == null) {
                                                                cwbVar2.setImageDrawable(null);
                                                            } else {
                                                                cr5 b16 = cr5.b(tL_wallPaper2.document);
                                                                String str3 = mwbVar.I1;
                                                                TLRPC.TL_wallPaper tL_wallPaper3 = mwbVar.Y0;
                                                                cwbVar2.i(1, tL_wallPaper3.document.size, b16, null, tL_wallPaper3, str3, null, "jpg");
                                                            }
                                                            mwbVar.L0[1].a(mwbVar.Y0 != null, false);
                                                            float f4 = mwbVar.o1;
                                                            mwbVar.n1 = f4;
                                                            mwbVar.V0.setProgress(f4);
                                                            mwbVar.z0.getImageReceiver().setAlpha(mwbVar.n1);
                                                            mwbVar.o1();
                                                            mwbVar.s1();
                                                        }
                                                        if (mwbVar.b != 2) {
                                                            if (mwbVar.Y0 == null) {
                                                                if (mwbVar.G1) {
                                                                    mwbVar.G1 = false;
                                                                    mwbVar.L0[0].a(false, true);
                                                                    mwbVar.N0();
                                                                }
                                                                mwbVar.q1();
                                                            }
                                                            mwbVar.k1(0, true, true);
                                                            break;
                                                        } else {
                                                            mwbVar.k1(i24, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (mwbVar.t1 == null) {
                                                        if (mwbVar.b != 2) {
                                                            mwbVar.k1(0, true, true);
                                                            break;
                                                        } else {
                                                            mwbVar.k1(i24, false, true);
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
                                    uub.X(textViewArr2[i8], i22, getResourceProvider());
                                    textViewArr2[i8].setText(of6.L0(2131754201));
                                    textViewArr2[i8].setGravity(17);
                                    textViewArr2[i8].setPadding(ol.M(21.0f), 0, ol.M(21.0f), 0);
                                    uub.R(textViewArr2[i8], wtb.e0(getThemedColor(i23), 0), null, uub.M(i23), getResourceProvider());
                                    viewGroupArr2[i8].addView(textViewArr2[i8], sye.e(-2, -1, 53));
                                    TextView textView7 = textViewArr2[i8];
                                    r14 = 1;
                                    final char c = 1 == true ? 1 : 0;
                                    textView7.setOnClickListener(new View.OnClickListener(this) { // from class: hvb
                                        public final /* synthetic */ mwb b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b15 = c;
                                            int i24 = i8;
                                            mwb mwbVar = this.b;
                                            switch (b15) {
                                                case 0:
                                                    if (mwbVar.t1 == null) {
                                                        if (i24 == 0) {
                                                            mwbVar.j1 = mwbVar.k1;
                                                            mwbVar.f1(mwbVar.i1, 3, true);
                                                            mwbVar.f1(mwbVar.h1, 2, true);
                                                            mwbVar.f1(mwbVar.g1, 1, true);
                                                            mwbVar.f1(mwbVar.c1, 0, true);
                                                        } else {
                                                            TLRPC.TL_wallPaper tL_wallPaper2 = mwbVar.Z0;
                                                            mwbVar.Y0 = tL_wallPaper2;
                                                            cwb cwbVar2 = mwbVar.z0;
                                                            if (tL_wallPaper2 == null) {
                                                                cwbVar2.setImageDrawable(null);
                                                            } else {
                                                                cr5 b16 = cr5.b(tL_wallPaper2.document);
                                                                String str3 = mwbVar.I1;
                                                                TLRPC.TL_wallPaper tL_wallPaper3 = mwbVar.Y0;
                                                                cwbVar2.i(1, tL_wallPaper3.document.size, b16, null, tL_wallPaper3, str3, null, "jpg");
                                                            }
                                                            mwbVar.L0[1].a(mwbVar.Y0 != null, false);
                                                            float f4 = mwbVar.o1;
                                                            mwbVar.n1 = f4;
                                                            mwbVar.V0.setProgress(f4);
                                                            mwbVar.z0.getImageReceiver().setAlpha(mwbVar.n1);
                                                            mwbVar.o1();
                                                            mwbVar.s1();
                                                        }
                                                        if (mwbVar.b != 2) {
                                                            if (mwbVar.Y0 == null) {
                                                                if (mwbVar.G1) {
                                                                    mwbVar.G1 = false;
                                                                    mwbVar.L0[0].a(false, true);
                                                                    mwbVar.N0();
                                                                }
                                                                mwbVar.q1();
                                                            }
                                                            mwbVar.k1(0, true, true);
                                                            break;
                                                        } else {
                                                            mwbVar.k1(i24, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (mwbVar.t1 == null) {
                                                        if (mwbVar.b != 2) {
                                                            mwbVar.k1(0, true, true);
                                                            break;
                                                        } else {
                                                            mwbVar.k1(i24, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                } else {
                                    vtbVar = vtbVar2;
                                    r14 = 1;
                                    f3 = 21.0f;
                                }
                                if (i8 == r14) {
                                    TextView textView8 = new TextView(context);
                                    this.g2 = textView8;
                                    textView8.setLines(r14);
                                    this.g2.setSingleLine(r14);
                                    this.g2.setText(of6.L0(2131753734));
                                    uub.X(this.g2, wtb.G6, getResourceProvider());
                                    this.g2.setTextSize(r14, 20.0f);
                                    this.g2.setTypeface(ol.o());
                                    this.g2.setPadding(ol.M(f3), ol.M(6.0f), ol.M(f3), ol.M(8.0f));
                                    this.g2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                                    this.g2.setGravity(16);
                                    viewGroupArr[i8].addView(this.g2, sye.d(-1, 48.0f, 51, 0.0f, 21.0f, 0.0f, 0.0f));
                                    mub mubVar = new mub(context);
                                    this.R0 = mubVar;
                                    u86 u86Var = new u86(0, false);
                                    this.T0 = u86Var;
                                    mubVar.setLayoutManager(u86Var);
                                    mub mubVar2 = this.R0;
                                    kwb kwbVar = new kwb(this, context);
                                    this.S0 = kwbVar;
                                    mubVar2.setAdapter(kwbVar);
                                    this.R0.i(new bs1((byte) 15));
                                    viewGroupArr[i8].addView(this.R0, sye.d(-1, 100.0f, 51, 0.0f, 76.0f, 0.0f, 0.0f));
                                    this.R0.setOnItemClickListener(new c99(this, (byte) 22));
                                    fj5 fj5Var = new fj5(context);
                                    this.U0 = fj5Var;
                                    fj5Var.setText(of6.L0(2131753729));
                                    viewGroupArr[i8].addView(this.U0, sye.d(-1, -2.0f, 51, 0.0f, 175.0f, 0.0f, 0.0f));
                                    zz0 zz0Var = new zz0(context, (nvb) getResourceProvider());
                                    this.V0 = zz0Var;
                                    zz0Var.setProgress(this.n1);
                                    this.V0.setReportChanges(true);
                                    this.V0.setDelegate(new xt8(this, (byte) 23));
                                    viewGroupArr[i8].addView(this.V0, sye.d(-1, 38.0f, 51, 5.0f, 211.0f, 5.0f, 0.0f));
                                } else {
                                    p pVar = new p(context, this.i0, new qvb(this));
                                    this.X = pVar;
                                    pVar.setResourcesProvider(getResourceProvider());
                                    if (b2 == 1) {
                                        viewGroupArr[i8].addView(this.X, sye.e(-1, -1, 1));
                                        boolean o = vtbVar.o();
                                        p pVar2 = this.X;
                                        if (o) {
                                            pVar2.setMinBrightness(0.2f);
                                        } else {
                                            pVar2.setMinBrightness(0.05f);
                                            this.X.setMaxBrightness(0.8f);
                                        }
                                        if (utbVar != null) {
                                            int i24 = utbVar.d != 0 ? 2 : 1;
                                            p pVar3 = this.X;
                                            V0(1);
                                            pVar3.f(1, 2, i24, false);
                                            this.X.e(utbVar.c, 0);
                                            int i25 = utbVar.d;
                                            if (i25 != 0) {
                                                this.X.e(i25, 1);
                                            }
                                        }
                                    } else {
                                        viewGroupArr[i8].addView(this.X, sye.d(-1, -1.0f, 1, 0.0f, 0.0f, 0.0f, 48.0f));
                                    }
                                }
                                i8++;
                                vtbVar2 = vtbVar;
                            }
                        }
                        o1();
                        if (!this.z0.getImageReceiver().B()) {
                            this.v0.setBackgroundColor(-16777216);
                        }
                        b5 = 1;
                        if (b2 != 1 && !(this.D1 instanceof n2d)) {
                            this.z0.getImageReceiver().B0 = true;
                        }
                    }
                    i5 = 0;
                    String[] strArr3 = new String[i5];
                    int[] iArr3 = new int[i5];
                    this.L0 = new q1d[i5];
                    if (i5 != 0) {
                    }
                    i7 = 0;
                    while (true) {
                        nvbVar = this.a;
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
                    if (!(obj instanceof o2d) || !"t".equals(((o2d) obj).a)) {
                        i5 = i4;
                        String[] strArr32 = new String[i5];
                        int[] iArr32 = new int[i5];
                        this.L0 = new q1d[i5];
                        if (i5 != 0) {
                        }
                        i7 = 0;
                        while (true) {
                            nvbVar = this.a;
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
                    this.L0 = new q1d[i5];
                    if (i5 != 0) {
                    }
                    i7 = 0;
                    while (true) {
                        nvbVar = this.a;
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
            pvb pvbVar2 = new pvb(this, context, b5);
            this.m0 = pvbVar2;
            pvbVar2.setWillNotDraw(false);
            pvb pvbVar3 = this.m0;
            this.fragmentView = pvbVar3;
            ViewTreeObserver viewTreeObserver = pvbVar3.getViewTreeObserver();
            c85 c85Var = new c85(this, (byte) 3);
            this.S = c85Var;
            viewTreeObserver.addOnGlobalLayoutListener(c85Var);
            foc focVar = new foc(context);
            this.l0 = focVar;
            focVar.b(new xv(this, (byte) 5));
            this.l0.setAdapter(new af5(this, (byte) 4));
            ol.x3(this.l0, getThemedColor(wtb.s8));
            this.m0.addView(this.l0, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b2 != 0 ? 48.0f : 0.0f));
            UndoView undoView = new UndoView(this, context);
            this.n0 = undoView;
            undoView.setAdditionalTranslationY(ol.M(51.0f));
            this.m0.addView(this.n0, sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            if (b2 != 0) {
                View view = new View(context);
                uub.h(wtb.V5, getResourceProvider(), view);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, 1, 83);
                layoutParams4.bottomMargin = ol.M(48.0f);
                this.m0.addView(view, layoutParams4);
                FrameLayout frameLayout = new FrameLayout(context);
                this.d0 = frameLayout;
                boolean z5 = this.d;
                if (z5) {
                    int i26 = wtb.d6;
                    frameLayout.setBackgroundColor(z5 ? wtb.D0(i26) : getThemedColor(i26));
                } else {
                    uub.h(wtb.d6, getResourceProvider(), frameLayout);
                }
                this.m0.addView(this.d0, sye.e(-1, 48, 83));
                y81 y81Var = new y81(this, context);
                this.c0 = y81Var;
                this.d0.addView(y81Var, sye.e(22, 8, 17));
                TextView textView9 = new TextView(context);
                this.f0 = textView9;
                textView9.setTextSize(1, 14.0f);
                TextView textView10 = this.f0;
                if (z5) {
                    i9 = wtb.sf;
                    textView10.setTextColor(z5 ? wtb.D0(i9) : getThemedColor(i9));
                } else {
                    i9 = wtb.sf;
                    uub.X(textView10, i9, getResourceProvider());
                }
                this.f0.setGravity(17);
                this.f0.setBackgroundDrawable(wtb.e0(251658240, 0));
                this.f0.setPadding(ol.M(29.0f), 0, ol.M(29.0f), 0);
                this.f0.setText(of6.L0(2131752562));
                this.f0.setTypeface(ol.o());
                this.d0.addView(this.f0, sye.e(-2, -1, 51));
                final byte b15 = 0;
                this.f0.setOnClickListener(new View.OnClickListener(this) { // from class: bvb
                    public final /* synthetic */ mwb b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b112 = b15;
                        mwb mwbVar = this.b;
                        switch (b112) {
                            case 0:
                                mwbVar.P0(false);
                                break;
                            case 1:
                                mwbVar.Z0();
                                break;
                            case 2:
                                mwbVar.e.U(null, null);
                                break;
                            case 3:
                                mwbVar.O0(false);
                                break;
                            default:
                                mwbVar.O0(true);
                                break;
                        }
                    }
                });
                TextView textView11 = new TextView(context);
                this.e0 = textView11;
                textView11.setTextSize(1, 14.0f);
                TextView textView12 = this.e0;
                if (z5) {
                    textView12.setTextColor(z5 ? wtb.D0(i9) : getThemedColor(i9));
                } else {
                    uub.X(textView12, i9, getResourceProvider());
                }
                this.e0.setGravity(17);
                this.e0.setBackgroundDrawable(wtb.e0(251658240, 0));
                this.e0.setPadding(ol.M(29.0f), 0, ol.M(29.0f), 0);
                this.e0.setText(of6.L0(2131754201));
                this.e0.setTypeface(ol.o());
                this.d0.addView(this.e0, sye.e(-2, -1, 53));
                b6 = 1;
                this.e0.setOnClickListener(new View.OnClickListener(this) { // from class: bvb
                    public final /* synthetic */ mwb b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b112 = b6;
                        mwb mwbVar = this.b;
                        switch (b112) {
                            case 0:
                                mwbVar.P0(false);
                                break;
                            case 1:
                                mwbVar.Z0();
                                break;
                            case 2:
                                mwbVar.e.U(null, null);
                                break;
                            case 3:
                                mwbVar.O0(false);
                                break;
                            default:
                                mwbVar.O0(true);
                                break;
                        }
                    }
                });
            } else {
                b6 = 1;
            }
            if (b2 == b6 && !wtb.a1() && utbVar != null && utbVar.j != 4294967296L) {
                c1();
            }
            this.k0 = U0();
            g1(true);
            r1(false);
            this.c = new Scroller(getContext());
            qo5Var2 = this.parentLayout;
            if (qo5Var2 != null && qo5Var2.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().H(getThemedColor(wtb.h5));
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
        qo5Var = this.parentLayout;
        if (qo5Var != null) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.o0 = new FrameLayout(context);
        b = 3;
        if (this.O1) {
            ol.e3(new avb(this, b), 2000L);
        }
        this.actionBar.w().a(0, R.drawable.outline_header_search).M().K(new yvb()).setSearchFieldHint(of6.L0(2131745551));
        this.actionBar.setBackButtonDrawable(new e67());
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle(of6.L0(2131743811));
        aeb aebVar2 = new aeb(b, context, this);
        this.o0 = aebVar2;
        uub.h(wtb.d6, getResourceProvider(), aebVar2);
        this.o0.addView(this.actionBar, sye.c(-2.0f, -1));
        lc9 lc9Var3 = new lc9(context);
        this.p0 = lc9Var3;
        lc9Var3.setVerticalScrollBarEnabled(true);
        this.p0.setItemAnimator(null);
        this.p0.setLayoutAnimation(null);
        this.p0.setLayoutManager(new u86(1, false));
        final byte b92 = 2;
        this.p0.setVerticalScrollbarPosition(!of6.a0 ? 1 : 2);
        lc9 lc9Var22 = this.p0;
        b2 = this.b;
        lc9Var22.setPadding(0, 0, 0, ol.M(b2 == 0 ? 12.0f : 0.0f));
        this.p0.setOnItemClickListener(new m5(b8));
        this.o0.addView(this.p0, sye.e(-1, -1, 51));
        qs4 qs4Var2 = new qs4(context, this.resourceProvider);
        this.r0 = qs4Var2;
        qs4Var2.setImageResource(R.drawable.floating_pencil);
        this.o0.addView(this.r0, qs4.b());
        p30 p30Var2 = new p30(context);
        this.q0 = p30Var2;
        this.p0.setAdapter(p30Var2);
        this.v0 = new k7(b, context, this);
        this.x0 = new iwb(this, context);
        this.u0 = createActionBar(context);
        if (ol.P1()) {
        }
        this.u0.setBackButtonDrawable(new de0(false));
        this.u0.setActionBarMenuOnItemClick(new bwb(this));
        i = 0;
        while (true) {
            cwbVarArr = this.y0;
            if (i < 2) {
            }
            cwbVarArr[i] = new cwb(this, (Activity) getContext());
            this.v0.addView(cwbVarArr[i], sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
            i++;
        }
        cwb cwbVar2 = cwbVarArr[0];
        this.z0 = cwbVar2;
        cwbVar2.setVisibility(0);
        cwbVarArr[1].setVisibility(8);
        if (b2 == 2) {
        }
        z2 = this.x0.e;
        vtb vtbVar22 = this.g0;
        final byte b102 = 4;
        if (!z2) {
        }
        this.w0 = new ivb(this, context);
        jvb jvbVar2 = new jvb(this);
        jvbVar2.C = false;
        this.w0.setItemAnimator(jvbVar2);
        this.w0.setVerticalScrollBarEnabled(true);
        this.w0.setOverScrollMode(2);
        ivb ivbVar3 = this.w0;
        if (b2 != 2) {
        }
        this.w0.setClipToPadding(false);
        this.w0.setLayoutManager(new u86(1, true));
        this.w0.setVerticalScrollbarPosition(!of6.a0 ? 1 : 2);
        k7 k7Var2 = this.v0;
        ivb ivbVar22 = this.w0;
        if (b2 != 1) {
        }
        this.w0.setOnScrollListener(new p6b(this, b));
        this.v0.addView(this.u0, sye.c(-2.0f, i3));
        d2d d2dVar2 = new d2d(context);
        this.x1 = d2dVar2;
        d2dVar2.n = new cvb(this, b92);
        utb utbVar2 = this.w;
        if (b2 != 1) {
        }
        if (b2 != 2) {
        }
        Rect rect3 = new Rect();
        Drawable e22 = z00.e(context, R.drawable.sheet_shadow_round);
        this.r = e22;
        e22.getPadding(rect3);
        Drawable drawable3 = this.r;
        int themedColor2 = getThemedColor(wtb.d6);
        this.s = themedColor2;
        drawable3.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
        cn9.p(new TextPaint(1), ol.M(14.0f));
        obj = this.D1;
        if (b2 != 1) {
        }
        if (obj instanceof n2d) {
        }
        i5 = 3;
        String[] strArr3222 = new String[i5];
        int[] iArr3222 = new int[i5];
        this.L0 = new q1d[i5];
        if (i5 != 0) {
        }
        i7 = 0;
        while (true) {
            nvbVar = this.a;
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
        pvb pvbVar22 = new pvb(this, context, b5);
        this.m0 = pvbVar22;
        pvbVar22.setWillNotDraw(false);
        pvb pvbVar32 = this.m0;
        this.fragmentView = pvbVar32;
        ViewTreeObserver viewTreeObserver2 = pvbVar32.getViewTreeObserver();
        c85 c85Var2 = new c85(this, (byte) 3);
        this.S = c85Var2;
        viewTreeObserver2.addOnGlobalLayoutListener(c85Var2);
        foc focVar2 = new foc(context);
        this.l0 = focVar2;
        focVar2.b(new xv(this, (byte) 5));
        this.l0.setAdapter(new af5(this, (byte) 4));
        ol.x3(this.l0, getThemedColor(wtb.s8));
        this.m0.addView(this.l0, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b2 != 0 ? 48.0f : 0.0f));
        UndoView undoView2 = new UndoView(this, context);
        this.n0 = undoView2;
        undoView2.setAdditionalTranslationY(ol.M(51.0f));
        this.m0.addView(this.n0, sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        if (b2 != 0) {
        }
        if (b2 == b6) {
            c1();
        }
        this.k0 = U0();
        g1(true);
        r1(false);
        this.c = new Scroller(getContext());
        qo5Var2 = this.parentLayout;
        if (qo5Var2 != null) {
            this.parentLayout.getBottomSheet().H(getThemedColor(wtb.h5));
            if (b2 == 2) {
                this.parentLayout.getBottomSheet().t0(-16777216);
            }
        }
        return this.fragmentView;
    }

    public final void d1(int i, boolean z) {
        utb utbVar;
        int i2;
        if (getParentActivity() == null || this.n == i || this.t1 != null || (utbVar = this.w) == null) {
            return;
        }
        if (z && i == 2 && (wtb.a1() || utbVar.j == 4294967296L)) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = of6.M0(2131752523, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            if (!wtb.a1() || (wtb.a1() && wtb.I.j0.d != 0)) {
                pdVar.U = of6.M0(2131752522, null);
                alertDialog$Builder.j(of6.M0(2131745832, null), new cvb(this, (byte) 5));
                alertDialog$Builder.g(of6.M0(2131751728, null), new cvb(this, (byte) 6));
            } else {
                pdVar.U = of6.M0(2131752502, null);
                alertDialog$Builder.j(of6.M0(2131752525, null), new cvb(this, (byte) 7));
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
            }
            showDialog(pdVar);
            return;
        }
        int i3 = this.n;
        this.n = i;
        if (i == 1) {
            i2 = i3;
            this.h.setText(of6.M0(2131751972, null));
            int i4 = utbVar.d != 0 ? 2 : 1;
            p pVar = this.X;
            V0(1);
            pVar.f(1, 2, i4, false);
            this.X.e(utbVar.c, 0);
            int i5 = utbVar.d;
            if (i5 != 0) {
                this.X.e(i5, 1);
            }
            if (i2 == 2 || (i2 == 3 && utbVar.g != 0)) {
                this.x0.s(0);
            }
        } else if (i != 2) {
            if (i == 3) {
                this.h.setText(of6.M0(2131751971, null));
                int i6 = utbVar.f != 0 ? utbVar.h != 0 ? 4 : utbVar.g != 0 ? 3 : 2 : 1;
                p pVar2 = this.X;
                V0(3);
                pVar2.f(2, 4, i6, true);
                this.X.e(utbVar.h, 3);
                this.X.e(utbVar.g, 2);
                this.X.e(utbVar.f, 1);
                p pVar3 = this.X;
                int i7 = utbVar.e;
                if (i7 == 0) {
                    i7 = utbVar.c;
                }
                pVar3.e(i7, 0);
                this.M0[1].b(0, utbVar.e);
                this.M0[1].b(1, utbVar.f);
                this.M0[1].b(2, utbVar.g);
                this.M0[1].b(3, utbVar.h);
                if (utbVar.g != 0) {
                    iwb iwbVar = this.x0;
                    if (i3 == 1) {
                        iwbVar.i(0);
                    } else {
                        iwbVar.g(0);
                    }
                } else if (i3 == 2) {
                    this.x0.s(0);
                }
                this.w0.A0(0, ol.M(60.0f), null);
                j1();
            }
            i2 = i3;
        } else {
            this.h.setText(of6.M0(2131751973, null));
            int themedColor = getThemedColor(wtb.Ee);
            int i8 = wtb.Fe;
            int themedColor2 = wtb.d1(i8) ? getThemedColor(i8) : 0;
            int i9 = wtb.Ge;
            int themedColor3 = wtb.d1(i9) ? getThemedColor(i9) : 0;
            int i10 = wtb.He;
            int themedColor4 = wtb.d1(i10) ? getThemedColor(i10) : 0;
            long j = utbVar.k;
            int i11 = (int) j;
            if (i11 == 0 && j != 0) {
                themedColor2 = 0;
            }
            long j2 = utbVar.l;
            int i12 = (int) j2;
            if (i12 == 0 && j2 != 0) {
                themedColor3 = 0;
            }
            long j3 = utbVar.m;
            int i13 = (int) j3;
            if (i13 == 0 && j3 != 0) {
                themedColor4 = 0;
            }
            int i14 = (int) utbVar.j;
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
            if (i2 == 1 || utbVar.g == 0) {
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

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        byte b = 1;
        if (i == ds7.q3) {
            if (this.L1 == ((Long) objArr[2]).longValue()) {
                this.X1 = (TL_stories.TL_premium_boostsStatus) objArr[0];
                m1(true);
                return;
            }
            return;
        }
        if (i == ds7.l4) {
            lc9 lc9Var = this.p0;
            if (lc9Var != null) {
                int childCount = lc9Var.getChildCount();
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
        if (i == ds7.m4) {
            ivb ivbVar = this.w0;
            if (ivbVar != null) {
                ivbVar.m1();
                return;
            }
            return;
        }
        if (i == ds7.C4) {
            if (this.v0 != null) {
                g1(true);
                return;
            }
            return;
        }
        if (i == ds7.i4) {
            Object obj = this.D1;
            if (obj instanceof o2d) {
                o2d o2dVar = (o2d) obj;
                if (o2dVar.a == null) {
                    o2dVar.a = (String) objArr[0];
                    return;
                }
                return;
            }
            return;
        }
        long j = 0;
        if (i != ds7.h4) {
            if (i != ds7.x5 || this.L1 == 0) {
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
                utb utbVar = this.w;
                if (utbVar != null && (str = utbVar.o) != null && str.equals(wallPaper.slug)) {
                    this.Y0 = (TLRPC.TL_wallPaper) wallPaper;
                    g1(false);
                    o1();
                } else if (utbVar == null) {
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
        kwb kwbVar = this.S0;
        if (kwbVar != null) {
            kwbVar.f();
        }
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) arrayList.get(i5);
            if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                j = gw6.r(j, wallPaper2.id);
            }
        }
        TL_account.getWallPapers getwallpapers = new TL_account.getWallPapers();
        getwallpapers.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(getwallpapers, new gvb(this, b)), this.classGuid);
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
        cwb[] cwbVarArr = this.y0;
        cwb cwbVar = cwbVarArr[0];
        cwb cwbVar2 = cwbVarArr[1];
        cwbVarArr[0] = cwbVar2;
        cwbVarArr[1] = cwbVar;
        this.v0.removeView(cwbVar2);
        this.v0.addView(cwbVarArr[0], this.v0.indexOfChild(cwbVarArr[1]) + 1);
        cwb cwbVar3 = cwbVarArr[0];
        this.z0 = cwbVar3;
        cwbVar3.setBackground(cwbVarArr[1].getBackground());
        this.z0.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
        r1(false);
        p1();
        cwbVarArr[1].setVisibility(0);
        cwbVarArr[1].setAlpha(1.0f);
        this.z0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.e2 = ofFloat;
        ofFloat.addUpdateListener(new ze0(this, (byte) 15));
        this.e2.addListener(new rvb(this, (byte) 0));
        this.e2.setInterpolator(j63.f);
        this.e2.setDuration(300L);
        this.e2.start();
        this.z0.getImageReceiver().t1 = (short) 300;
        this.z0.getImageReceiver().Z(cr5.b(tL_wallPaper.document), this.I1, null, null, null, tL_wallPaper.document.size, "jpg", tL_wallPaper, 1);
        this.z0.f();
        this.Y0 = tL_wallPaper;
        this.G1 = this.L0[2].s;
        o1();
    }

    public final void f1(int i, int i2, boolean z) {
        ml7 ml7Var;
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
                q1d[] q1dVarArr = this.L0;
                if (i3 >= q1dVarArr.length) {
                    break;
                }
                q1d q1dVar = q1dVarArr[i3];
                if (q1dVar != null) {
                    q1dVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.e1 != 0) {
            if (this.V0 != null && wtb.I.o()) {
                this.V0.setTwoSided(true);
            }
            Drawable background = this.z0.getBackground();
            if (background instanceof ml7) {
                ml7Var = (ml7) background;
            } else {
                ml7Var = new ml7();
                ml7Var.s(this.z0);
                if (this.F1) {
                    ml7Var.o(false);
                }
            }
            ml7 ml7Var2 = ml7Var;
            ml7Var2.p(true, this.b1, this.d1, this.e1, this.f1);
            this.z0.setBackground(ml7Var2);
            this.l1 = ml7.f(this.b1, this.d1, this.e1, this.f1);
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
        int i4 = wtb.cd;
        boolean d1 = wtb.d1(i4);
        nvb nvbVar = this.a;
        if (!d1 || (this.z0.getBackground() instanceof ml7)) {
            nvbVar.a(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        } else if (wtb.s0() instanceof ml7) {
            getThemedColor(i4);
            nvbVar.a(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        }
        ImageView imageView = this.H0;
        if (imageView != null) {
            uub.s(imageView, wtb.Zc, nvbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.I0;
        if (imageView2 != null) {
            uub.s(imageView2, wtb.Zc, nvbVar, PorterDuff.Mode.MULTIPLY);
        }
        cwb cwbVar = this.z0;
        if (cwbVar != null) {
            cwbVar.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
            this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
            this.z0.invalidate();
            if (wtb.I.o() && (this.z0.getBackground() instanceof ml7)) {
                zz0 zz0Var = this.V0;
                if (zz0Var != null) {
                    zz0Var.setTwoSided(true);
                }
                if (this.n1 < 0.0f) {
                    this.z0.getImageReceiver().W(((ml7) this.z0.getBackground()).h);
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
        ivb ivbVar = this.w0;
        if (ivbVar != null) {
            ivbVar.m1();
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
        cwb cwbVar;
        ImageView imageView;
        ImageView imageView2;
        ColorDrawable colorDrawable;
        ml7 ml7Var;
        utb utbVar = this.w;
        byte b = 0;
        byte b2 = this.b;
        if (b2 == 0 && utbVar == null) {
            this.z0.setBackground(wtb.r0());
        } else {
            if (b2 == 2) {
                Object obj = this.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
                    TLRPC.PhotoSize x = z ? pe4.x(tL_wallPaper.document.thumbs, 100, false, null, false) : null;
                    BitmapDrawable bitmapDrawable = x instanceof TLRPC.TL_photoStrippedSize ? new BitmapDrawable(br5.B("b", x.bytes)) : null;
                    cwb cwbVar2 = this.z0;
                    cwbVar2.a.Z(cr5.b(tL_wallPaper.document), this.I1, cr5.c(x, tL_wallPaper.document), "100_100_b", bitmapDrawable, tL_wallPaper.document.size, "jpg", tL_wallPaper, 1);
                    cwbVar2.f();
                } else if (obj instanceof n2d) {
                    n2d n2dVar = (n2d) obj;
                    int i4 = n2dVar.f;
                    int i5 = n2dVar.e;
                    int i6 = n2dVar.d;
                    int i7 = n2dVar.c;
                    int i8 = n2dVar.b;
                    this.j1 = i4;
                    f1(i8, 0, false);
                    if (i7 != 0) {
                        f1(i7, 1, false);
                    }
                    f1(i6, 2, false);
                    f1(i5, 3, false);
                    TLRPC.TL_wallPaper tL_wallPaper2 = this.Y0;
                    if (tL_wallPaper2 != null) {
                        cwb cwbVar3 = this.z0;
                        cr5 b3 = cr5.b(tL_wallPaper2.document);
                        String str = this.I1;
                        TLRPC.TL_wallPaper tL_wallPaper3 = this.Y0;
                        cwbVar3.i(1, tL_wallPaper3.document.size, b3, null, tL_wallPaper3, str, null, "jpg");
                    } else if ("d".equals(n2dVar.a)) {
                        Point point = ol.q;
                        this.z0.setImageBitmap(cmb.d(R.raw.default_pattern, Math.min(point.x, point.y), Math.max(point.x, point.y), Build.VERSION.SDK_INT >= 29 ? 1459617792 : ml7.f(i8, i7, i6, i5)));
                    }
                } else if (obj instanceof o2d) {
                    Bitmap bitmap = this.E1;
                    if (bitmap != null) {
                        this.z0.setImageBitmap(bitmap);
                    } else {
                        o2d o2dVar = (o2d) obj;
                        File file = o2dVar.e;
                        if (file != null) {
                            this.z0.p(file.getAbsolutePath(), this.I1, null);
                        } else {
                            File file2 = o2dVar.d;
                            if (file2 != null) {
                                this.z0.p(file2.getAbsolutePath(), this.I1, null);
                            } else if ("t".equals(o2dVar.a)) {
                                this.z0.setImageDrawable(wtb.X0(false));
                            } else {
                                int i9 = o2dVar.b;
                                if (i9 != 0) {
                                    this.z0.setImageResource(i9);
                                }
                            }
                        }
                    }
                } else if (obj instanceof os6) {
                    os6 os6Var = (os6) obj;
                    TLRPC.Photo photo = os6Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize x2 = pe4.x(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize x3 = pe4.x(os6Var.K.sizes, this.J1, true, null, false);
                        TLRPC.PhotoSize photoSize = x3 != x2 ? x3 : null;
                        this.z0.i(1, photoSize != null ? photoSize.size : 0, cr5.i(photoSize, os6Var.K), cr5.i(x2, os6Var.K), os6Var, this.I1, "100_100_b", "jpg");
                    } else {
                        cwb cwbVar4 = this.z0;
                        String str2 = os6Var.C;
                        String str3 = this.I1;
                        String str4 = os6Var.D;
                        cwbVar4.getClass();
                        cwbVar4.l(cr5.g(str2), str3, cr5.g(str4), "100_100_b", null, null, 0, null);
                    }
                }
            } else if (utbVar == null) {
                this.z0.setBackground(wtb.r0());
            } else {
                re0 re0Var = this.w1;
                if (re0Var != null) {
                    re0Var.dispose();
                    this.w1 = null;
                }
                int C0 = wtb.C0(wtb.Ee);
                int i10 = (int) utbVar.j;
                int i11 = i10 != 0 ? i10 : C0;
                int C02 = wtb.C0(wtb.Fe);
                long j = utbVar.k;
                int i12 = (int) j;
                if (i12 != 0) {
                    C02 = i12;
                } else if (j != 0) {
                    C02 = 0;
                }
                int C03 = wtb.C0(wtb.Ge);
                long j2 = utbVar.l;
                int i13 = (int) j2;
                if (i13 != 0) {
                    C03 = i13;
                } else if (j2 != 0) {
                    C03 = 0;
                }
                int C04 = wtb.C0(wtb.He);
                long j3 = utbVar.m;
                int i14 = (int) j3;
                if (i14 != 0) {
                    C04 = i14;
                } else if (j3 != 0) {
                    i = 0;
                    if (!TextUtils.isEmpty(utbVar.o) || wtb.a1()) {
                        i2 = C02;
                        i3 = C03;
                        s0 = wtb.s0();
                        if (s0 != null) {
                            if (s0 instanceof ml7) {
                                ((ml7) s0).s(this.z0);
                            }
                            this.z0.setBackground(s0);
                        }
                    } else {
                        if (C03 != 0) {
                            Drawable background = this.z0.getBackground();
                            if (background instanceof ml7) {
                                ml7Var = (ml7) background;
                            } else {
                                ml7Var = new ml7();
                                ml7Var.s(this.z0);
                                if (this.F1) {
                                    ml7Var.o(false);
                                }
                            }
                            ml7 ml7Var2 = ml7Var;
                            i2 = C02;
                            i3 = C03;
                            ml7Var2.p(true, i11, i2, i3, i);
                            colorDrawable = ml7Var2;
                        } else {
                            i2 = C02;
                            i3 = C03;
                            if (i2 != 0) {
                                ve0 ve0Var = new ve0(ve0.c(utbVar.n), new int[]{i11, i2});
                                this.w1 = ve0Var.f(hf9.J0(3), new vvb(this, b), 100L);
                                colorDrawable = ve0Var;
                            } else {
                                colorDrawable = new ColorDrawable(i11);
                            }
                        }
                        this.z0.setBackground(colorDrawable);
                        TLRPC.TL_wallPaper tL_wallPaper4 = this.Y0;
                        if (tL_wallPaper4 != null) {
                            cwb cwbVar5 = this.z0;
                            cr5 b4 = cr5.b(tL_wallPaper4.document);
                            String str5 = this.I1;
                            TLRPC.TL_wallPaper tL_wallPaper5 = this.Y0;
                            cwbVar5.i(1, tL_wallPaper5.document.size, b4, null, tL_wallPaper5, str5, null, "jpg");
                        }
                    }
                    if (i2 != 0) {
                        int V0 = ol.V0(i11, false);
                        this.m1 = V0;
                        this.l1 = V0;
                    } else if (i3 != 0) {
                        this.l1 = ml7.f(i11, i2, i3, i);
                        this.m1 = 754974720;
                    } else {
                        int V02 = ol.V0(ol.x0(i11, i2), false);
                        this.m1 = V02;
                        this.l1 = V02;
                    }
                    cwbVar = this.z0;
                    if (cwbVar != null) {
                        cwbVar.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
                        this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
                        this.z0.invalidate();
                        if (wtb.I.o() && (this.z0.getBackground() instanceof ml7)) {
                            zz0 zz0Var = this.V0;
                            if (zz0Var != null) {
                                zz0Var.setTwoSided(true);
                            }
                            if (this.n1 < 0.0f) {
                                this.z0.getImageReceiver().W(((ml7) this.z0.getBackground()).h);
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
                            q1d[] q1dVarArr = this.L0;
                            if (i15 >= q1dVarArr.length) {
                                break;
                            }
                            q1dVarArr[i15].b(0, i11);
                            this.L0[i15].b(1, i2);
                            this.L0[i15].b(2, i3);
                            this.L0[i15].b(3, i);
                            i15++;
                        }
                    }
                    imageView = this.H0;
                    nvb nvbVar = this.a;
                    if (imageView != null) {
                        uub.s(imageView, wtb.Zc, nvbVar, PorterDuff.Mode.MULTIPLY);
                    }
                    imageView2 = this.I0;
                    if (imageView2 != null) {
                        uub.s(imageView2, wtb.Zc, nvbVar, PorterDuff.Mode.MULTIPLY);
                    }
                    X0();
                }
                i = C04;
                if (TextUtils.isEmpty(utbVar.o)) {
                }
                i2 = C02;
                i3 = C03;
                s0 = wtb.s0();
                if (s0 != null) {
                }
                if (i2 != 0) {
                }
                cwbVar = this.z0;
                if (cwbVar != null) {
                }
                if (this.L0 != null) {
                }
                imageView = this.H0;
                nvb nvbVar2 = this.a;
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
    public final rtb getResourceProvider() {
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
        SharedPreferences e1 = yg7.e1();
        if (e1.getBoolean("bganimationhint", false)) {
            return;
        }
        if (this.C0 == null) {
            fk5 fk5Var = new fk5(getParentActivity(), 8);
            this.C0 = fk5Var;
            fk5Var.setShowingDuration(5000L);
            this.C0.setAlpha(0.0f);
            this.C0.setVisibility(4);
            this.C0.setText(of6.M0(2131753736, null));
            this.C0.setExtraTranslationY(ol.M(6.0f));
            this.m0.addView(this.C0, sye.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        ol.e3(new heb((Object) this, (Object) e1, (byte) 13), 500L);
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
                arrayList2.add(ObjectAnimator.ofFloat(this.w0, (Property<ivb, Float>) View.TRANSLATION_Y, i == 1 ? -ol.M(21.0f) : 0.0f));
                q1d q1dVar = this.L0[2];
                Property property = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(q1dVar, (Property<q1d, Float>) property, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.L0[0], (Property<q1d, Float>) property, z3 ? 0.0f : 1.0f));
                if (i == 1) {
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property, 0.0f, 1.0f));
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i5], (Property<FrameLayout, Float>) property, 0.0f));
                }
                ol.u1(this.X.F[1]);
            } else if (b == 2) {
                ivb ivbVar = this.w0;
                Property property2 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(ivbVar, (Property<ivb, Float>) property2, ol.M((this.C1 == null ? 0 : 58) + 72) + (-frameLayoutArr[i].getMeasuredHeight()) + (W0() ? ol.n : 0)));
                q1d q1dVar2 = this.L0[2];
                Property property3 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(q1dVar2, (Property<q1d, Float>) property3, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.L0[0], (Property<q1d, Float>) property3, z3 ? 0.0f : 1.0f));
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
            ivb ivbVar2 = this.w0;
            Property property4 = View.TRANSLATION_Y;
            arrayList2.add(ObjectAnimator.ofFloat(ivbVar2, (Property<ivb, Float>) property4, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property4, r6.getMeasuredHeight()));
            q1d q1dVar3 = this.L0[0];
            Property property5 = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(q1dVar3, (Property<q1d, Float>) property5, 1.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.L0[2], (Property<q1d, Float>) property5, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.z0, (Property<cwb, Float>) property5, 1.0f));
        }
        this.t1.playTogether(arrayList2);
        this.t1.addListener(new uvb(this, z, i5, i, z3));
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
        this.l2.addListener(new rvb(this, (byte) 4));
        this.l2.setDuration(400L);
        this.l2.setInterpolator(fv3.e);
        this.l2.start();
        frameLayout.addView(this.j2, new ViewGroup.LayoutParams(-1, -1));
        ol.d3(new avb(this, (byte) 2));
    }

    public final void m1(boolean z) {
        long j = this.L1;
        if (j > 0) {
            this.B1.c(of6.M0(2131754197, null));
            return;
        }
        if (j >= 0) {
            this.B1.c(of6.M0(2131754199, null));
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.L1));
        dwb dwbVar = this.B1;
        byte b = 1;
        if (M0 == null) {
            dwbVar.c(of6.a0(null, null, 2131754198, of6.M0(2131754900, null).toLowerCase()));
            return;
        }
        dwbVar.c(of6.a0(null, null, 2131754198, M0.title));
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
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) of6.G(T0(), "ReactionLevelRequiredBtn", new Object[0]));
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
        getMessagesController().G0().a(this.L1, new dvb(this, b));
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
            String s = pe4.s(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(s)) {
                return;
            }
            pe4.H(this.currentAccount);
            File L = pe4.L(tL_wallPaper.document, null, true, true);
            j = tL_wallPaper.document.size;
            str = s;
            file = L;
        } else {
            if (!(obj instanceof os6)) {
                return;
            }
            os6 os6Var = (os6) obj;
            TLRPC.Photo photo = os6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize x = pe4.x(photo.sizes, this.J1, true, null, false);
                pe4.H(this.currentAccount);
                file = pe4.L(x, null, true, true);
                str = pe4.s(null, x);
                i = x.size;
            } else {
                file = br5.w(os6Var.C);
                str = file.getName();
                i = os6Var.G;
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
                this.u0.setSubtitle(of6.M0(2131748521, null));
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
        dwb dwbVar = this.B1;
        if (dwbVar != null) {
            dwbVar.setAlpha(exists ? 1.0f : 0.5f);
        }
        dwb dwbVar2 = this.C1;
        if (dwbVar2 != null) {
            dwbVar2.setAlpha(exists ? 1.0f : 0.5f);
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
        qo5 qo5Var = this.parentLayout;
        if (qo5Var == null || qo5Var.getBottomSheet() == null) {
            return;
        }
        this.parentLayout.getBottomSheet().H(getThemedColor(wtb.h5));
        if (this.b != 2 || this.L1 == 0) {
            return;
        }
        this.parentLayout.getBottomSheet().t0(-16777216);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ds7.f(this.currentAccount).b(this, ds7.q3);
        ds7.e().b(this, ds7.l4);
        ds7.e().b(this, ds7.m4);
        getNotificationCenter().b(this, ds7.x5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            ds7.e().b(this, ds7.C4);
        }
        if (b == 2 || b == 1) {
            wtb.N = true;
        }
        if (b == 0 && this.w == null) {
            this.G1 = wtb.h0;
        } else {
            Point point = ol.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / ol.p));
            sb.append("_");
            this.I1 = cn9.l(sb, (int) (max / ol.p), "_f");
            this.J1 = Math.max(point.x, point.y);
            ds7.e().b(this, ds7.i4);
            ds7.e().b(this, ds7.h4);
            this.v1 = ms3.q(this.currentAccount).k();
            if (this.W0 == null) {
                this.W0 = new ArrayList();
                oj7.a0(this.currentAccount).o0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ds7.f(this.currentAccount).n(this, ds7.q3);
        ds7.e().n(this, ds7.l4);
        ds7.e().n(this, ds7.m4);
        getNotificationCenter().n(this, ds7.x5);
        pvb pvbVar = this.m0;
        if (pvbVar != null && this.S != null) {
            pvbVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.S);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.r1 == null) {
            ol.d3(new gya((byte) 8));
        }
        int i = ds7.C4;
        if (b == 2) {
            Bitmap bitmap = this.y1;
            if (bitmap != null) {
                bitmap.recycle();
                this.y1 = null;
            }
            this.a.a(null, null, null);
            ds7.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            ds7.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            ds7.e().n(this, ds7.i4);
            ds7.e().n(this, ds7.h4);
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
        wtb.b = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        p30 p30Var = this.q0;
        if (p30Var != null) {
            p30Var.f();
        }
        iwb iwbVar = this.x0;
        if (iwbVar != null) {
            iwbVar.f();
        }
        if (this.G1) {
            this.x1.b(true);
        }
        wtb.b = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            S0();
            try {
                foc focVar = this.l0;
                if (focVar != null) {
                    ol.x3(focVar, getThemedColor(wtb.s8));
                }
                zz0 zz0Var = this.V0;
                if (zz0Var != null) {
                    zz0Var.setOuterColor(getThemedColor(wtb.Mj));
                    this.V0.invalidate();
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        } catch (Exception e2) {
            ue4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (z || this.b != 2) {
            return;
        }
        this.a.a(null, null, null);
        ds7.e().k(ds7.C4, new Object[0]);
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
            if (this.z0.getBackground() instanceof ml7) {
                this.z0.getImageReceiver().W(((ml7) this.z0.getBackground()).h);
            }
        }
        this.a.a(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        X0();
    }

    public final void q1() {
        byte b = this.b;
        if (b == 1 || b == 2) {
            if (this.Y0 == null && (this.D1 instanceof n2d)) {
                this.L0[2].a(false, true);
            }
            this.L0[this.Y0 != null ? (char) 2 : (char) 0].setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            q1d q1dVar = this.L0[2];
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(q1dVar, (Property<q1d, Float>) property, this.Y0 != null ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.L0[0], (Property<q1d, Float>) property, this.Y0 != null ? 0.0f : 1.0f));
            animatorSet.addListener(new svb(this));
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.L0[0], (Property<q1d, Float>) View.ALPHA, this.Y0 == null ? 0.0f : 1.0f));
        q1d q1dVar2 = this.L0[0];
        Property property2 = View.TRANSLATION_X;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(q1dVar2, (Property<q1d, Float>) property2, this.Y0 != null ? 0.0f : M));
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.L0[1], (Property<q1d, Float>) property2, this.Y0 == null ? -M : 0.0f));
        animatorSet2.setInterpolator(j63.g);
        animatorSet2.setDuration(200L);
        animatorSet2.addListener(new tvb(this));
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
        lvb lvbVar;
        boolean z2;
        int i3;
        BlendMode blendMode;
        int i4 = Build.VERSION.SDK_INT;
        byte b2 = this.b;
        utb utbVar = this.w;
        if (i4 >= 29) {
            if (b2 == 0) {
                i3 = utbVar != null ? (int) utbVar.l : getThemedColor(wtb.Ge);
            } else if (b2 == 1) {
                i3 = wtb.C0(wtb.Ge);
                long j = utbVar.l;
                int i5 = (int) j;
                if (i5 != 0) {
                    i3 = i5;
                }
            } else {
                if (this.D1 instanceof n2d) {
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
                    int C0 = wtb.C0(wtb.Fe);
                    long j2 = utbVar.k;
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
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.F0, (Property<lvb, Float>) View.ALPHA, z2 ? 1.0f : 0.0f);
                    c = 4;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.F0, (Property<lvb, Float>) View.SCALE_X, z2 ? 1.0f : 0.0f);
                    f = 1.0f;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.F0, (Property<lvb, Float>) View.SCALE_Y, z2 ? 1.0f : 0.0f);
                    q1d q1dVar = this.L0[0];
                    Property property = View.TRANSLATION_X;
                    b = 3;
                    i2 = 5;
                    i = 0;
                    animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(q1dVar, (Property<q1d, Float>) property, z2 ? ol.M(34.0f) : 0.0f), ObjectAnimator.ofFloat(this.L0[1], (Property<q1d, Float>) property, z2 ? -ol.M(34.0f) : 0.0f), ObjectAnimator.ofFloat(this.L0[2], (Property<q1d, Float>) property, z2 ? ol.M(34.0f) : 0.0f));
                    this.J0.setDuration(180L);
                    this.J0.addListener(new rvb(this, b3));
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
                lvbVar = this.G0;
                if (lvbVar == null) {
                    int i7 = lvbVar.getTag() != null ? 1 : i;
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
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.G0, (Property<lvb, Float>) View.ALPHA, f);
                        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.G0, (Property<lvb, Float>) View.SCALE_X, f);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.G0, (Property<lvb, Float>) View.SCALE_Y, f);
                        q1d q1dVar2 = this.M0[0];
                        Property property2 = View.TRANSLATION_X;
                        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(q1dVar2, (Property<q1d, Float>) property2, -ol.M(34.0f));
                        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.M0[1], (Property<q1d, Float>) property2, ol.M(34.0f));
                        Animator[] animatorArr = new Animator[i2];
                        animatorArr[0] = ofFloat4;
                        animatorArr[1] = ofFloat5;
                        animatorArr[2] = ofFloat6;
                        animatorArr[b] = ofFloat7;
                        animatorArr[c] = ofFloat8;
                        animatorSet4.playTogether(animatorArr);
                        this.K0.setDuration(180L);
                        this.K0.addListener(new rvb(this, b));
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
        lvbVar = this.G0;
        if (lvbVar == null) {
        }
    }

    public final void s1() {
        int childCount = this.R0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.R0.getChildAt(i);
            if (childAt instanceof q68) {
                ((q68) childAt).w(true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(rtb rtbVar) {
        this.a.a = rtbVar;
    }

    @Override // ks3
    public final void h(long j, long j2) {
    }

    @Override // ks3
    public final void m(long j, long j2) {
    }

    public mwb(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new nvb(this);
        this.d = true;
        this.n = 1;
        jtb jtbVar = new jtb(this, 0, false);
        this.T = jtbVar;
        jtb jtbVar2 = new jtb(this, 0, true);
        this.U = jtbVar2;
        jtb jtbVar3 = new jtb(this, 1, false);
        this.V = jtbVar3;
        jtb jtbVar4 = new jtb(this, 1, true);
        this.W = jtbVar4;
        this.Z = -1;
        this.a0 = new avb(this, (byte) 0);
        this.y0 = new cwb[2];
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
        this.U1 = new zx4(getParentActivity(), new fw8((Object) this, (byte) 19));
        this.V1 = false;
        this.W1 = false;
        this.b = (byte) 2;
        this.D1 = obj;
        this.E1 = bitmap;
        this.F1 = z;
        if (obj instanceof n2d) {
            n2d n2dVar = (n2d) obj;
            this.G1 = n2dVar.i;
            TLRPC.TL_wallPaper tL_wallPaper = n2dVar.g;
            this.Y0 = tL_wallPaper;
            if (tL_wallPaper != null) {
                float f = n2dVar.h;
                this.n1 = f;
                if (f < 0.0f && !wtb.I.o()) {
                    this.n1 *= -1.0f;
                }
            }
        }
        jtbVar.v = true;
        jtbVar3.v = true;
        jtbVar2.v = true;
        jtbVar4.v = true;
    }

    public mwb(vtb vtbVar) {
        this(vtbVar, false, 0, false, false);
    }
}
