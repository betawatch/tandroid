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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class stb extends e implements qr3, kp7 {
    public FrameLayout A0;
    public float A1;
    public FrameLayout B0;
    public jtb B1;
    public fi5 C0;
    public jtb C1;
    public AnimatorSet D0;
    public Object D1;
    public final int E;
    public vc0 E0;
    public Bitmap E1;
    public final int F;
    public rsb F0;
    public boolean F1;
    public final int G;
    public rsb G0;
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
    public rtb K1;
    public final long L;
    public kyc[] L0;
    public long L1;
    public final long M;
    public kyc[] M0;
    public boolean M1;
    public final long N;
    public final FrameLayout[] N0;
    public boolean N1;
    public final float O;
    public final TextView[] O0;
    public boolean O1;
    public final String P;
    public final TextView[] P0;
    public q49 P1;
    public final int Q;
    public final FrameLayout[] Q0;
    public r7 Q1;
    public long R;
    public srb R0;
    public ValueAnimator R1;
    public d65 S;
    public qtb S0;
    public jp0 S1;
    public final nqb T;
    public v66 T0;
    public qsb T1;
    public final nqb U;
    public fh5 U0;
    public final jw4 U1;
    public final nqb V;
    public b01 V0;
    public boolean V1;
    public final nqb W;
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
    public final tsb a;
    public final Runnable a0;
    public TLRPC.TL_wallPaper a1;
    public float a2;
    public final byte b;
    public boolean b0;
    public int b1;
    public float b2;
    public Scroller c;
    public b91 c0;
    public int c1;
    public boolean c2;
    public final boolean d;
    public FrameLayout d0;
    public int d1;
    public int d2;
    public o62 e;
    public TextView e0;
    public int e1;
    public ValueAnimator e2;
    public r7 f;
    public TextView f0;
    public int f1;
    public boolean f2;
    public final arb g0;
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
    public gi1 j2;
    public ArrayList k0;
    public int k1;
    public float k2;
    public hlc l0;
    public int l1;
    public ValueAnimator l2;
    public vsb m0;
    public int m1;
    public int n;
    public UndoView n0;
    public float n1;
    public FrameLayout o0;
    public float o1;
    public u99 p0;
    public float p1;
    public s30 q0;
    public float q1;
    public Drawable r;
    public br4 r0;
    public ktb r1;
    public int s;
    public s67 s0;
    public do2 s1;
    public boolean t0;
    public AnimatorSet t1;
    public a u0;
    public final PorterDuff.Mode u1;
    public k7 v0;
    public int v1;
    public final zqb w;
    public osb w0;
    public ue0 w1;
    public boolean x;
    public otb x0;
    public uyc x1;
    public final int y;
    public final itb[] y0;
    public Bitmap y1;
    public itb z0;
    public Bitmap z1;

    /* JADX WARN: Multi-variable type inference failed */
    public stb(arb arbVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        zqb i2;
        this.a = new tsb(this);
        this.d = true;
        this.n = 1;
        nqb nqbVar = new nqb(this, 0, false);
        this.T = nqbVar;
        nqb nqbVar2 = new nqb(this, 0, true);
        this.U = nqbVar2;
        nqb nqbVar3 = new nqb(this, 1, false);
        this.V = nqbVar3;
        nqb nqbVar4 = new nqb(this, 1, true);
        this.W = nqbVar4;
        this.Z = -1;
        this.a0 = new gsb(this, (byte) 0);
        this.y0 = new itb[2];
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
        this.U1 = new jw4(getParentActivity(), new ha9((Object) this, (byte) 16));
        this.V1 = false;
        this.W1 = false;
        this.b = i;
        this.h0 = z3;
        this.g0 = arbVar;
        this.j0 = z;
        this.i0 = z2;
        if (i == 1) {
            i2 = arbVar.i(!z2);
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
            i2 = arbVar.i(false);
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
            brb.M = brb.B0();
            brb.O = true;
            brb.P = true;
            brb.t(arbVar, false, false);
        }
        op7.e().k(op7.x4, new Object[0]);
        nqbVar.v = true;
        nqbVar3.v = true;
        nqbVar2.v = true;
        nqbVar4.v = true;
    }

    @Override // qr3
    public final void A(boolean z) {
        o1();
    }

    @Override // qr3
    public final void N(String str) {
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
        itb itbVar = this.z0;
        byte b = 1;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(itbVar, (Property<itb, Float>) View.SCALE_X, this.A1), ObjectAnimator.ofFloat(this.z0, (Property<itb, Float>) View.SCALE_Y, this.A1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(itbVar, (Property<itb, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.z0, (Property<itb, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.z0, (Property<itb, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.z0, (Property<itb, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.D0.setInterpolator(r53.g);
        this.D0.addListener(new xsb(this, b));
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
        TLRPC.UserFull Z1;
        byte b = 2;
        if (this.L1 < 0) {
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X1;
            if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < T0()) {
                getMessagesController().H0().b(this.L1, this.X1, new jsb(this, b));
                return;
            } else if (this.X1 == null) {
                return;
            }
        }
        if (!getUserConfig().p() && z) {
            showDialog(new jn8((e) this, 22, true));
            return;
        }
        arb arbVar = brb.I;
        String h = arbVar.h(null, this.H1);
        int i8 = 0;
        String h2 = this.H1 ? arbVar.h(null, false) : h;
        File e = lyc.e(h);
        Object obj3 = this.D1;
        if (obj3 instanceof TLRPC.TL_wallPaper) {
            Bitmap bitmap = this.z1;
            if (bitmap != null) {
                try {
                    lyc.c(bitmap, Bitmap.CompressFormat.JPEG, e);
                } catch (Exception e2) {
                    fd4.g(e2, true);
                }
            } else {
                ImageReceiver imageReceiver = this.z0.getImageReceiver();
                if (imageReceiver.E() || imageReceiver.n0 != null) {
                    try {
                        lyc.c(imageReceiver.n(), Bitmap.CompressFormat.JPEG, e);
                    } catch (Exception e3) {
                        fd4.g(e3, true);
                    }
                }
                z2 = false;
                if (!z2) {
                    TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) this.D1;
                    ad4.G(this.currentAccount);
                    try {
                        z2 = lyc.a(ad4.J(tL_wallPaper3.document, null, true, true), e);
                    } catch (Exception e4) {
                        fd4.g(e4, true);
                        z2 = false;
                    }
                }
                j = 0;
            }
            z2 = true;
            if (!z2) {
            }
            j = 0;
        } else if (obj3 instanceof ezc) {
            TLRPC.TL_wallPaper tL_wallPaper4 = this.Y0;
            if (tL_wallPaper4 == null || tL_wallPaper4.document == null) {
                j = 0;
            } else {
                try {
                    ad4.G(this.currentAccount);
                    j = 0;
                    try {
                        syc.e(jk5.c(qyc.b(this.Y0)), new wab(ad4.J(this.Y0.document, null, true, true), (byte) 4));
                    } catch (Throwable th) {
                        th = th;
                        fd4.g(th, true);
                        z2 = true;
                        z3 = false;
                        i = 4;
                        if (this.H1) {
                        }
                        obj = this.D1;
                        int i9 = 45;
                        if (obj instanceof TLRPC.TL_wallPaper) {
                        }
                        vqb vqbVar = new vqb();
                        vqbVar.a = h2;
                        vqbVar.b = h;
                        vqbVar.c = str;
                        vqbVar.i = this.H1;
                        vqbVar.j = this.G1;
                        vqbVar.d = i8;
                        vqbVar.e = i4;
                        vqbVar.f = i3;
                        vqbVar.g = i5;
                        vqbVar.h = i2;
                        if (this.O1) {
                        }
                        vqbVar.k = this.n1;
                        obj2 = this.D1;
                        if (obj2 instanceof ezc) {
                        }
                        j2 = this.L1;
                        vqbVar.n = j2;
                        if (j2 != j) {
                        }
                        vqbVar.o = z;
                        ye7.t1(this.currentAccount).M4(file2, vqbVar, str == null && this.L1 == j, 0L);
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
            if (obj3 instanceof fzc) {
                fzc fzcVar = (fzc) obj3;
                if (fzcVar.b != 0 || "t".equals(fzcVar.a)) {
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
                            File file3 = fzcVar.e;
                            file = file3 != null ? file3 : fzcVar.d;
                        } else {
                            Bitmap createBitmap = Bitmap.createBitmap((int) this.b2, this.E1.getHeight(), Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(createBitmap);
                            i = 4;
                            canvas.translate(-((this.Z1 / this.Y1) * (this.E1.getWidth() - createBitmap.getWidth())), 0.0f);
                            canvas.drawBitmap(this.E1, 0.0f, 0.0f, (Paint) null);
                            File file4 = new File(ad4.z(4), Utilities.b.nextInt() + ".jpg");
                            fzcVar.d = file4;
                            lyc.c(createBitmap, Bitmap.CompressFormat.JPEG, file4);
                            createBitmap.recycle();
                            file = fzcVar.d;
                        }
                        z3 = file.equals(e);
                        if (z3) {
                            z2 = true;
                        } else {
                            try {
                                z2 = lyc.a(file, e);
                            } catch (Exception e6) {
                                e = e6;
                                fd4.g(e, true);
                                z2 = false;
                                if (this.H1) {
                                }
                                obj = this.D1;
                                int i92 = 45;
                                if (obj instanceof TLRPC.TL_wallPaper) {
                                }
                                vqb vqbVar2 = new vqb();
                                vqbVar2.a = h2;
                                vqbVar2.b = h;
                                vqbVar2.c = str;
                                vqbVar2.i = this.H1;
                                vqbVar2.j = this.G1;
                                vqbVar2.d = i8;
                                vqbVar2.e = i4;
                                vqbVar2.f = i3;
                                vqbVar2.g = i5;
                                vqbVar2.h = i2;
                                if (this.O1) {
                                }
                                vqbVar2.k = this.n1;
                                obj2 = this.D1;
                                if (obj2 instanceof ezc) {
                                }
                                j2 = this.L1;
                                vqbVar2.n = j2;
                                if (j2 != j) {
                                }
                                vqbVar2.o = z;
                                ye7.t1(this.currentAccount).M4(file2, vqbVar2, str == null && this.L1 == j, 0L);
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
                        fd4.g(e, true);
                        z2 = false;
                        if (this.H1) {
                        }
                        obj = this.D1;
                        int i922 = 45;
                        if (obj instanceof TLRPC.TL_wallPaper) {
                        }
                        vqb vqbVar22 = new vqb();
                        vqbVar22.a = h2;
                        vqbVar22.b = h;
                        vqbVar22.c = str;
                        vqbVar22.i = this.H1;
                        vqbVar22.j = this.G1;
                        vqbVar22.d = i8;
                        vqbVar22.e = i4;
                        vqbVar22.f = i3;
                        vqbVar22.g = i5;
                        vqbVar22.h = i2;
                        if (this.O1) {
                        }
                        vqbVar22.k = this.n1;
                        obj2 = this.D1;
                        if (obj2 instanceof ezc) {
                        }
                        j2 = this.L1;
                        vqbVar22.n = j2;
                        if (j2 != j) {
                        }
                        vqbVar22.o = z;
                        ye7.t1(this.currentAccount).M4(file2, vqbVar22, str == null && this.L1 == j, 0L);
                        if (z5) {
                        }
                        z7 = z6;
                        if (z7) {
                        }
                    }
                }
            } else {
                i = 4;
                if (obj3 instanceof pq6) {
                    pq6 pq6Var = (pq6) obj3;
                    TLRPC.Photo photo = pq6Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize w3 = ad4.w(photo.sizes, this.J1, true, null, false);
                        ad4.G(this.currentAccount);
                        w = ad4.J(w3, null, true, true);
                    } else {
                        w = dp5.w(pq6Var.C);
                    }
                    try {
                        z2 = lyc.a(w, e);
                    } catch (Exception e8) {
                        fd4.g(e8, true);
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
                    lyc.c(this.y1, Bitmap.CompressFormat.JPEG, lyc.e(h2));
                    z2 = true;
                } catch (Throwable th3) {
                    fd4.g(th3, true);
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
            } else if (obj instanceof ezc) {
                if ("d".equals(((ezc) obj).a)) {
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
                if (obj instanceof fzc) {
                    fzc fzcVar2 = (fzc) obj;
                    String str5 = fzcVar2.a;
                    z4 = z3;
                    file2 = fzcVar2.d;
                    str = str5;
                    i2 = 45;
                    tL_wallPaper = null;
                } else {
                    if (obj instanceof pq6) {
                        pq6 pq6Var2 = (pq6) obj;
                        TLRPC.Photo photo2 = pq6Var2.K;
                        if (photo2 != null) {
                            tL_wallPaper2 = null;
                            TLRPC.PhotoSize w4 = ad4.w(photo2.sizes, this.J1, true, null, false);
                            ad4.G(this.currentAccount);
                            w2 = ad4.J(w4, null, true, true);
                        } else {
                            tL_wallPaper2 = null;
                            w2 = dp5.w(pq6Var2.C);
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
            vqb vqbVar222 = new vqb();
            vqbVar222.a = h2;
            vqbVar222.b = h;
            vqbVar222.c = str;
            vqbVar222.i = this.H1;
            vqbVar222.j = this.G1;
            vqbVar222.d = i8;
            vqbVar222.e = i4;
            vqbVar222.f = i3;
            vqbVar222.g = i5;
            vqbVar222.h = i2;
            if (this.O1) {
                float f3 = this.p1;
                if (f3 >= f) {
                    vqbVar222.k = f3;
                    obj2 = this.D1;
                    if (obj2 instanceof ezc) {
                        ezc ezcVar = (ezc) obj2;
                        String str6 = ("c".equals(str) || "t".equals(str) || "d".equals(str)) ? null : str;
                        float f4 = ezcVar.h;
                        if (f4 < f && !brb.I.o()) {
                            f4 *= -1.0f;
                        }
                        if (ezcVar.k != null && ezcVar.b == i8 && ezcVar.c == i4 && ezcVar.d == i3 && ezcVar.e == i5 && TextUtils.equals(ezcVar.a, str6) && ezcVar.f == i2 && (this.Y0 == null || Math.abs(f4 - this.n1) < 0.001f)) {
                            TLRPC.WallPaper wallPaper = ezcVar.k;
                            vqbVar222.l = wallPaper.id;
                            vqbVar222.m = wallPaper.access_hash;
                        }
                    }
                    j2 = this.L1;
                    vqbVar222.n = j2;
                    if (j2 != j && (Z1 = getMessagesController().Z1(this.L1)) != null) {
                        vqbVar222.t = Z1.wallpaper;
                    }
                    vqbVar222.o = z;
                    ye7.t1(this.currentAccount).M4(file2, vqbVar222, str == null && this.L1 == j, 0L);
                    if (z5) {
                        z6 = true;
                    } else {
                        if (this.L1 != j) {
                            if (file2 == null || getMessagesController().K2 != vqbVar222) {
                                z8 = false;
                                gg2.e(this.currentAccount).s(this.L1, null, vqbVar222, this.s0, new kd((byte) 10));
                            } else {
                                tL_wallPaper = new TLRPC.TL_wallPaper();
                                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                                tL_wallPaper.settings = tL_wallPaperSettings;
                                tL_wallPaperSettings.intensity = (int) (vqbVar222.k * 100.0f);
                                tL_wallPaperSettings.blur = vqbVar222.i;
                                tL_wallPaperSettings.motion = vqbVar222.j;
                                tL_wallPaper.uploadingImage = file2.getAbsolutePath();
                                Bitmap createBitmap2 = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                                Canvas canvas2 = new Canvas(createBitmap2);
                                float max = Math.max(50.0f / this.z0.getMeasuredWidth(), 50.0f / this.z0.getMeasuredHeight());
                                canvas2.scale(max, max);
                                int measuredHeight = this.z0.getMeasuredHeight();
                                int measuredWidth = this.z0.getMeasuredWidth();
                                itb itbVar = this.z0;
                                if (measuredHeight > measuredWidth) {
                                    f2 = f;
                                    canvas2.translate(f2, (-(itbVar.getMeasuredHeight() - this.z0.getMeasuredWidth())) / 2.0f);
                                } else {
                                    f2 = f;
                                    canvas2.translate((-(itbVar.getMeasuredWidth() - this.z0.getMeasuredHeight())) / 2.0f, f2);
                                }
                                float f5 = this.p1;
                                this.p1 = f2;
                                this.z0.draw(canvas2);
                                this.p1 = f5;
                                Utilities.blurBitmap(createBitmap2, 3);
                                tL_wallPaper.stripedThumb = createBitmap2;
                                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                                jaa.B(this.currentAccount);
                                tL_messageService.random_id = jaa.D();
                                tL_messageService.dialog_id = this.L1;
                                tL_messageService.unread = true;
                                tL_messageService.out = true;
                                int i12 = getUserConfig().i();
                                tL_messageService.id = i12;
                                tL_messageService.local_id = i12;
                                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-this.L1));
                                if (de2.T(N0)) {
                                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                    tL_messageService.from_id = tL_peerChannel;
                                    tL_peerChannel.channel_id = N0.id;
                                    TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                    tL_messageService.peer_id = tL_peerChannel2;
                                    tL_peerChannel2.channel_id = N0.id;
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
                                arrayList.add(new s67(this.currentAccount, tL_messageService, false, false));
                                new ArrayList().add(tL_messageService);
                                ye7.t1(this.currentAccount).A5(0, this.L1, arrayList);
                                if (this.L1 >= j) {
                                    TLRPC.UserFull Z12 = getMessagesController().Z1(this.L1);
                                    if (Z12 != null) {
                                        Z12.wallpaper = tL_wallPaper;
                                        op7.f(this.currentAccount).k(op7.E0, Long.valueOf(this.L1), Z12);
                                    }
                                } else {
                                    TLRPC.ChatFull O0 = getMessagesController().O0(-this.L1);
                                    if (O0 != null) {
                                        O0.wallpaper = tL_wallPaper;
                                        op7 f6 = op7.f(this.currentAccount);
                                        z8 = false;
                                        Object[] objArr = new Object[i];
                                        objArr[0] = O0;
                                        objArr[1] = 0;
                                        Boolean bool = Boolean.FALSE;
                                        objArr[2] = bool;
                                        objArr[3] = bool;
                                        f6.k(op7.T, objArr);
                                    }
                                }
                                z8 = false;
                            }
                            this.f2 = true;
                            rtb rtbVar = this.K1;
                            if (rtbVar != null) {
                                rtbVar.a(tL_wallPaper);
                            }
                            finishFragment();
                            z7 = z8;
                            if (z7) {
                                rtb rtbVar2 = this.K1;
                                if (rtbVar2 != null) {
                                    rtbVar2.a(tL_wallPaper);
                                }
                                finishFragment();
                                return;
                            }
                            return;
                        }
                        brb.b0 = getThemedColor(brb.cd);
                        brb.I.v("t".equals(vqbVar222.c) ? null : vqbVar222);
                        z6 = true;
                        brb.s1(true);
                        if (!z4) {
                            dp5.z().M(Utilities.a(e.getAbsolutePath()) + "@100_100");
                        }
                    }
                    z7 = z6;
                    if (z7) {
                    }
                }
            }
            vqbVar222.k = this.n1;
            obj2 = this.D1;
            if (obj2 instanceof ezc) {
            }
            j2 = this.L1;
            vqbVar222.n = j2;
            if (j2 != j) {
                vqbVar222.t = Z1.wallpaper;
            }
            vqbVar222.o = z;
            ye7.t1(this.currentAccount).M4(file2, vqbVar222, str == null && this.L1 == j, 0L);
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
        vqb vqbVar2222 = new vqb();
        vqbVar2222.a = h2;
        vqbVar2222.b = h;
        vqbVar2222.c = str;
        vqbVar2222.i = this.H1;
        vqbVar2222.j = this.G1;
        vqbVar2222.d = i8;
        vqbVar2222.e = i4;
        vqbVar2222.f = i3;
        vqbVar2222.g = i5;
        vqbVar2222.h = i2;
        if (this.O1) {
        }
        vqbVar2222.k = this.n1;
        obj2 = this.D1;
        if (obj2 instanceof ezc) {
        }
        j2 = this.L1;
        vqbVar2222.n = j2;
        if (j2 != j) {
        }
        vqbVar2222.o = z;
        ye7.t1(this.currentAccount).M4(file2, vqbVar2222, str == null && this.L1 == j, 0L);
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
        brb.o();
        op7.e().n(this, op7.C4);
        zqb zqbVar = this.w;
        if (b == 1) {
            if (this.i0) {
                zqbVar.c = this.y;
                zqbVar.d = this.E;
                zqbVar.e = this.F;
                zqbVar.f = this.G;
                zqbVar.g = this.H;
                zqbVar.h = this.I;
                zqbVar.i = this.J;
                zqbVar.j = this.K;
                zqbVar.k = this.L;
                zqbVar.l = this.M;
                zqbVar.m = this.N;
                zqbVar.n = this.Q;
                zqbVar.o = this.P;
                zqbVar.p = this.O;
            }
            brb.x1(this.g0, false, true, false, false, false);
        } else {
            if (zqbVar != null) {
                brb.x1(this.g0, false, this.j0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).W(false, false);
            if (this.j0) {
                arb arbVar = this.g0;
                if (arbVar.b != null && brb.H.get(arbVar.k()) == null) {
                    new File(arbVar.b).delete();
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
        hm.l2(colorMatrix, 0.94f);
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
            zqb zqbVar = this.w;
            if (zqbVar.c == this.y && zqbVar.d == this.E && zqbVar.e == this.F && zqbVar.f == this.G && zqbVar.g == this.H && zqbVar.h == this.I && zqbVar.i == this.J && zqbVar.j == this.K && zqbVar.k == this.L && zqbVar.l == this.M && zqbVar.m == this.N && Math.abs(zqbVar.p - this.O) <= 0.001f && zqbVar.n == this.Q) {
                String str = zqbVar.o;
                TLRPC.TL_wallPaper tL_wallPaper = this.Y0;
                if (str.equals(tL_wallPaper != null ? tL_wallPaper.slug : "")) {
                    if (this.Y0 != null) {
                        if (zqbVar.q == this.G1) {
                        }
                    }
                }
            }
            if (!z) {
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = nd6.M0(2131745640, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(2131745641, null);
            alertDialog$Builder.j(nd6.M0(2131745642, null), new isb(this, (byte) 3));
            alertDialog$Builder.g(nd6.M0(2131747275, null), new isb(this, (byte) 4));
            showDialog(ieVar);
            return false;
        }
        return true;
    }

    public final void S0() {
        int themedColor;
        o62 o62Var = this.e;
        int i = 0;
        if (o62Var != null) {
            o62Var.I(getThemedColor(brb.G8));
            this.e.O(getThemedColor(brb.E8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(brb.d6)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        vc0 vc0Var = this.E0;
        if (vc0Var != null) {
            vc0Var.invalidate();
        }
        if (this.r1 != null) {
            qm5 qm5Var = this.parentLayout;
            if (qm5Var == null || qm5Var.getBottomSheet() == null) {
                setNavigationBarColor(getThemedColor(brb.h5));
            } else {
                this.parentLayout.getBottomSheet().K(getThemedColor(brb.h5));
                if (this.b == 2 && this.L1 != 0) {
                    this.parentLayout.getBottomSheet().y0(-16777216);
                }
            }
        }
        if (this.L0 != null) {
            int i2 = 0;
            while (true) {
                kyc[] kycVarArr = this.L0;
                if (i2 >= kycVarArr.length) {
                    break;
                }
                kyc kycVar = kycVarArr[i2];
                if (kycVar != null) {
                    kycVar.invalidate();
                }
                i2++;
            }
        }
        if (this.M0 != null) {
            while (true) {
                kyc[] kycVarArr2 = this.M0;
                if (i >= kycVarArr2.length) {
                    break;
                }
                kyc kycVar2 = kycVarArr2[i];
                if (kycVar2 != null) {
                    kycVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.g2;
        if (textView != null) {
            asb.X(textView, brb.G6, this.a);
        }
        p pVar = this.X;
        if (pVar != null) {
            pVar.invalidate();
        }
        br4 br4Var = this.r0;
        if (br4Var != null) {
            br4Var.updateColors();
        }
    }

    public final int T0() {
        return de2.U(this.currentAccount, -this.L1) ? getMessagesController().m4.o2.f() : getMessagesController().m4.g2.f();
    }

    public final ArrayList U0() {
        t10 t10Var = new t10(this, (byte) 22);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.l0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.s8));
        arrayList.add(new csb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.C8));
        arrayList.add(new csb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.D8));
        arrayList.add(new csb(this.u0, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, brb.G8));
        arrayList.add(new csb(this.u0, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, brb.E8));
        p pVar = this.X;
        if (pVar != null) {
            r7 r7Var = pVar.J;
            EditTextBoldCursor[] editTextBoldCursorArr = pVar.F;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new csb(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.L6));
                arrayList.add(new csb(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.k6));
                arrayList.add(new csb(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.l6));
            }
            arrayList.add(new csb(pVar.G, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.I5));
            if (r7Var != null) {
                t10 t10Var2 = new t10(pVar, (byte) 5);
                arrayList.add(new csb(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var2, brb.G6));
                arrayList.add(new csb(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var2, brb.E8));
                arrayList.add(new csb(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var2, brb.F8));
                arrayList.add(new csb(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var2, brb.G8));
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
            nqb nqbVar = this.T;
            nqb nqbVar2 = this.V;
            arrayList.add(new csb(this.w0, 0, new Class[]{bd2.class}, (Paint) null, new Drawable[]{nqbVar, nqbVar2}, (bsb) null, brb.ub));
            arrayList.add(new csb(this.w0, 0, new Class[]{bd2.class}, (Paint) null, new Drawable[]{nqbVar, nqbVar2}, (bsb) null, brb.vb));
            arrayList.add(new csb(this.w0, 0, new Class[]{bd2.class}, (Paint) null, new Drawable[]{nqbVar, nqbVar2}, (bsb) null, brb.wb));
            arrayList.add(new csb(this.w0, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Nd));
            arrayList.add(new csb(this.w0, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Tb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((csb) arrayList.get(i6)).n = this.a;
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
    
        r5 = brb.C0(brb.Fe);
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
    
        r5 = brb.C0(brb.Ge);
        r8 = r2.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0057, code lost:
    
        r5 = brb.C0(brb.He);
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
            zqb zqbVar = this.w;
            if (i == 1 || i == 2) {
                long j = this.K;
                if (j == 0) {
                    int C0 = brb.C0(brb.Ee);
                    int i2 = (int) zqbVar.j;
                    if (i2 == 0) {
                        i2 = C0;
                    }
                }
            }
            if (i == 1 || i == 3) {
                if (this.y == zqbVar.d) {
                    int i3 = zqbVar.e;
                    int i4 = this.F;
                    if (i4 == 0 ? i3 == 0 || i3 == zqbVar.c : i4 == i3) {
                        int i5 = zqbVar.f;
                        int i6 = this.G;
                        if (i6 == 0 ? i5 == 0 : i6 == i5) {
                            int i7 = zqbVar.g;
                            int i8 = this.H;
                            if (i8 == 0 ? i7 == 0 : i8 == i7) {
                                int i9 = zqbVar.h;
                                int i10 = this.I;
                                if (i10 == 0 ? i9 == 0 : i10 == i9) {
                                    if (this.J == zqbVar.i) {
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
        qm5 qm5Var = this.parentLayout;
        return (qm5Var == null || qm5Var.getBottomSheet() == null) ? false : true;
    }

    public final void X0() {
        jp0 jp0Var = this.S1;
        if (jp0Var != null) {
            jp0Var.invalidate();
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
                kyc[] kycVarArr = this.L0;
                if (i3 >= kycVarArr.length) {
                    break;
                }
                kyc kycVar = kycVarArr[i3];
                if (kycVar != null) {
                    kycVar.setDimAmount(this.O1 ? this.p1 * this.q1 : 0.0f);
                    this.L0[i3].invalidate();
                }
                i3++;
            }
        }
        if (this.p0 != null) {
            for (int i4 = 0; i4 < this.p0.getChildCount(); i4++) {
                View childAt = this.p0.getChildAt(i4);
                if (childAt instanceof dm1) {
                    i1((dm1) childAt);
                    childAt.invalidate();
                }
            }
        }
        if (this.w0 != null) {
            for (int i5 = 0; i5 < this.w0.getChildCount(); i5++) {
                View childAt2 = this.w0.getChildAt(i5);
                if (childAt2 instanceof dm1) {
                    i1((dm1) childAt2);
                    childAt2.invalidate();
                }
            }
        }
        jtb jtbVar = this.B1;
        if (jtbVar != null) {
            jtbVar.invalidate();
        }
        jtb jtbVar2 = this.C1;
        if (jtbVar2 != null) {
            jtbVar2.invalidate();
        }
        vc0 vc0Var = this.E0;
        if (vc0Var != null) {
            vc0Var.invalidate();
        }
    }

    public final void Y0(wh1 wh1Var) {
        if (getParentActivity() == null) {
            return;
        }
        j66 j66Var = new j66(23, this.currentAccount, this.a, getParentActivity(), this);
        j66Var.s1(wh1Var);
        j66Var.r1(this.X1, true);
        j66Var.t1(this.L1);
        if (!W0()) {
            j66Var.L2 = new gsb(this, (byte) 1);
        }
        showDialog(j66Var);
    }

    public final void Z0() {
        arb arbVar = brb.M;
        if (arbVar == null) {
            return;
        }
        int i = arbVar.a0;
        zqb i2 = i >= 0 ? (zqb) arbVar.b0.get(i) : arbVar.i(false);
        if (this.w != null) {
            b1();
            brb.x1(this.g0, true, false, false, false, false);
            if (brb.M != null) {
                brb.O = false;
                brb.P = false;
                brb.M = null;
            }
            brb.t(this.g0, true, this.h0);
            ((ActionBarLayout) this.parentLayout).W(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).W(false, false);
            File file = new File(this.g0.b);
            arb arbVar2 = this.g0;
            brb.u(file, arbVar2.a, arbVar2.G, false);
            ye7.t1(this.g0.F).J4(this.g0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.g0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            op7.e().k(op7.s4, arbVar, i2, Boolean.valueOf(this.j0));
        }
        brb.K1(eVar);
    }

    public final /* synthetic */ void a1(TLObject tLObject) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        boolean z = tLObject instanceof TL_account.TL_wallPapers;
        zqb zqbVar = this.w;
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
                        if (zqbVar != null && (str = zqbVar.o) != null && str.equals(tL_wallPaper2.slug)) {
                            this.Y0 = tL_wallPaper2;
                            g1(false);
                            o1();
                        } else if (zqbVar == null) {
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
            qtb qtbVar = this.S0;
            if (qtbVar != null) {
                qtbVar.f();
            }
            nh7.a0(this.currentAccount).q1(1, tL_wallPapers.wallpapers);
        }
        if (this.Y0 != null || zqbVar == null || TextUtils.isEmpty(zqbVar.o)) {
            return;
        }
        TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
        TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
        tL_inputWallPaperSlug.slug = zqbVar.o;
        getwallpaper.wallpaper = tL_inputWallPaperSlug;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(getwallpaper, new msb(this, b)), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.i5));
        hashSet.add(Integer.valueOf(brb.h5));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.ec));
        hashSet.add(Integer.valueOf(brb.fe));
        hashSet.add(Integer.valueOf(brb.jc));
        hashSet.add(Integer.valueOf(brb.ee));
        hashSet.add(Integer.valueOf(brb.Wb));
        hashSet.add(Integer.valueOf(brb.Rd));
        hashSet.add(Integer.valueOf(brb.Ub));
        hashSet.add(Integer.valueOf(brb.Pd));
        hashSet.add(Integer.valueOf(brb.Rb));
        hashSet.add(Integer.valueOf(brb.Ld));
        hashSet.add(Integer.valueOf(brb.jd));
        hashSet.add(Integer.valueOf(brb.Db));
        hashSet.add(Integer.valueOf(brb.Cb));
        hashSet.add(Integer.valueOf(brb.Bb));
        hashSet.add(Integer.valueOf(brb.Ab));
        hashSet.add(Integer.valueOf(brb.Wc));
        hashSet.add(Integer.valueOf(brb.Vc));
        hashSet.add(Integer.valueOf(brb.tb));
        hashSet.add(Integer.valueOf(brb.sb));
        hashSet.add(Integer.valueOf(brb.rb));
        hashSet.add(Integer.valueOf(brb.ta));
        hashSet.add(Integer.valueOf(brb.Uc));
        hashSet.add(Integer.valueOf(brb.ra));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.Mj));
        hashSet.add(Integer.valueOf(brb.Kj));
        hashSet.add(Integer.valueOf(brb.Je));
        hashSet.add(Integer.valueOf(brb.Ke));
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.B8));
    }

    public final void b1() {
        TLRPC.TL_wallPaper tL_wallPaper;
        zqb zqbVar = this.w;
        if (zqbVar == null || TextUtils.isEmpty(zqbVar.o) || (tL_wallPaper = this.Y0) == null || tL_wallPaper.document == null) {
            return;
        }
        try {
            ad4.G(this.currentAccount);
            syc.e(jk5.c(zqbVar.o), new wab(ad4.J(this.Y0.document, null, true, true), (byte) 3));
        } catch (Throwable th) {
            fd4.g(th, true);
        }
    }

    public final void c1() {
        d1(2, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (r7.pattern == false) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0fa0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0e10  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0744  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0834  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x08b8  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0900  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0910 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x08d1  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x091b A[EDGE_INSN: B:246:0x091b->B:247:0x091b BREAK  A[LOOP:2: B:197:0x0830->B:223:0x0910], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0922  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0a43  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0da3  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0dad  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0a50  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x082a  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01a0 A[LOOP:0: B:45:0x019c->B:47:0x01a0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01cb A[EDGE_INSN: B:48:0x01cb->B:49:0x01cb BREAK  A[LOOP:0: B:45:0x019c->B:47:0x01a0], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0e0e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0e48  */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v21 */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        boolean z;
        qm5 qm5Var;
        final byte b;
        byte b2;
        int i;
        itb[] itbVarArr;
        boolean z2;
        int i2;
        float f;
        int i3;
        int i4;
        Object obj;
        int i5;
        byte b3;
        zqb zqbVar;
        int i6;
        final int i7;
        tsb tsbVar;
        byte b4;
        zqb zqbVar2;
        final int i8;
        FrameLayout.LayoutParams e;
        float f2;
        float f3;
        arb arbVar;
        ?? r14;
        byte b5;
        zqb zqbVar3;
        final byte b6;
        qm5 qm5Var2;
        int i9;
        this.T.p = getResourceProvider();
        this.U.p = getResourceProvider();
        this.V.p = getResourceProvider();
        this.W.p = getResourceProvider();
        byte b7 = 1;
        this.hasOwnBackground = true;
        ktb ktbVar = this.r1;
        byte b8 = 0;
        boolean z3 = (ktbVar == null || this.L1 == 0) ? false : true;
        this.N1 = z3;
        if (z3) {
            Object obj2 = this.D1;
            if (!(obj2 instanceof fzc)) {
                if (obj2 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                    if (tL_wallPaper.document != null) {
                    }
                }
            }
            z = true;
            this.O1 = z;
            if (z) {
                this.q1 = ktbVar.a() ? 1.0f : 0.0f;
            }
            qm5Var = this.parentLayout;
            if (qm5Var != null && ((ActionBarLayout) qm5Var).y()) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.o0 = new FrameLayout(context);
            b = 3;
            if (this.O1 && rha.R < 3) {
                hm.d3(new gsb(this, b), 2000L);
            }
            this.actionBar.u().a(0, R.drawable.outline_header_search).M().K(new etb()).setSearchFieldHint(nd6.L0(2131745532));
            this.actionBar.setBackButtonDrawable(new f47());
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitle(nd6.L0(2131743793));
            ebb ebbVar = new ebb(b, context, this);
            this.o0 = ebbVar;
            asb.h(brb.d6, getResourceProvider(), ebbVar);
            this.o0.addView(this.actionBar, dve.c(-2.0f, -1));
            u99 u99Var = new u99(context);
            this.p0 = u99Var;
            u99Var.setVerticalScrollBarEnabled(true);
            this.p0.setItemAnimator(null);
            this.p0.setLayoutAnimation(null);
            this.p0.setLayoutManager(new v66(1, false));
            final byte b9 = 2;
            this.p0.setVerticalScrollbarPosition(!nd6.a0 ? 1 : 2);
            u99 u99Var2 = this.p0;
            b2 = this.b;
            u99Var2.setPadding(0, 0, 0, hm.L(b2 == 0 ? 12.0f : 0.0f));
            this.p0.setOnItemClickListener(new m5(b8));
            this.o0.addView(this.p0, dve.e(-1, -1, 51));
            br4 br4Var = new br4(context, this.resourceProvider);
            this.r0 = br4Var;
            br4Var.setImageResource(R.drawable.floating_pencil);
            this.o0.addView(this.r0, br4.b());
            s30 s30Var = new s30(context);
            this.q0 = s30Var;
            this.p0.setAdapter(s30Var);
            this.v0 = new k7(b, context, this);
            this.x0 = new otb(this, context);
            this.u0 = createActionBar(context);
            if (hm.O1()) {
                this.u0.setOccupyStatusBar(false);
            }
            this.u0.setBackButtonDrawable(new ge0(false));
            this.u0.setActionBarMenuOnItemClick(new htb(this));
            i = 0;
            while (true) {
                itbVarArr = this.y0;
                if (i < 2) {
                    break;
                }
                itbVarArr[i] = new itb(this, (Activity) getContext());
                this.v0.addView(itbVarArr[i], dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                i++;
            }
            itb itbVar = itbVarArr[0];
            this.z0 = itbVar;
            itbVar.setVisibility(0);
            itbVarArr[1].setVisibility(8);
            if (b2 == 2) {
                this.z0.getImageReceiver().h1 = new isb(this, b8);
            }
            z2 = this.x0.e;
            arb arbVar2 = this.g0;
            final byte b10 = 4;
            if (!z2) {
                this.u0.setTitle("Telegram Beta Chat");
                this.u0.setSubtitle(nd6.G(505, "Members", new Object[0]));
            } else if (b2 == 2) {
                long j = this.L1;
                a aVar = this.u0;
                if (j != 0) {
                    aVar.setTitle(nd6.L0(2131742551));
                } else {
                    aVar.setTitle(nd6.L0(2131753702));
                }
                r6 u = this.u0.u();
                Object obj3 = this.D1;
                if ((obj3 instanceof fzc) && ((fzc) obj3).e != null) {
                    u.a(7, R.drawable.msg_header_draw);
                }
                if (this.L1 == 0) {
                    boolean z4 = f21.a;
                    Object obj4 = this.D1;
                    if (((obj4 instanceof ezc) && !"d".equals(((ezc) obj4).a)) || (this.D1 instanceof TLRPC.TL_wallPaper)) {
                        u.a(5, R.drawable.msg_header_share);
                    }
                }
                if (this.L1 != 0 && this.N1) {
                    q49 q49Var = new q49(R.raw.sun, hm.L(28.0f), hm.L(28.0f), true, null);
                    this.P1 = q49Var;
                    this.Q1 = u.d(6, q49Var);
                    this.P1.h = true;
                    ktb ktbVar2 = this.r1;
                    if (ktbVar2 == null || ktbVar2.a()) {
                        this.P1.H(35);
                        this.P1.K(36);
                    } else {
                        this.P1.K(0);
                        this.P1.H(0);
                    }
                    this.P1.a0 = true;
                    int u0 = brb.u0(brb.J9);
                    this.P1.L(u0, "Sunny");
                    this.P1.L(u0, "Path 6");
                    this.P1.L(u0, "Path");
                    this.P1.L(u0, "Path 5");
                    this.P1.j();
                }
            } else if (b2 == 1) {
                r6 u2 = this.u0.u();
                this.f = u2.e(4, nd6.L0(2131745642));
                o62 o62Var = new o62(this, context, u2);
                this.e = o62Var;
                o62Var.setSubMenuOpenSide(1);
                this.e.g(2, nd6.L0(2131751949));
                this.e.g(1, nd6.L0(2131751948));
                this.e.g(3, nd6.L0(2131751947));
                o62 o62Var2 = this.e;
                o62Var2.S = false;
                o62Var2.setForceSmoothKeyboard(true);
                this.u0.addView(this.e, dve.d(-2, -1.0f, 51, hm.O1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
                this.e.setOnClickListener(new View.OnClickListener(this) { // from class: hsb
                    public final /* synthetic */ stb b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = b9;
                        stb stbVar = this.b;
                        switch (b11) {
                            case 0:
                                stbVar.P0(false);
                                break;
                            case 1:
                                stbVar.Z0();
                                break;
                            case 2:
                                stbVar.e.U(null, null);
                                break;
                            case 3:
                                stbVar.O0(false);
                                break;
                            default:
                                stbVar.O0(true);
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
                int i10 = brb.A8;
                asb.X(textView2, i10, getResourceProvider());
                this.h.setTypeface(hm.o());
                this.h.setText(nd6.L0(2131751948));
                Drawable mutate = context.getResources().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                asb.x(this.h, mutate, i10, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                this.h.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
                this.h.setCompoundDrawablePadding(hm.L(4.0f));
                this.h.setPadding(0, 0, hm.L(10.0f), 0);
                this.e.addView(this.h, dve.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 1.0f));
            } else {
                TLRPC.TL_theme tL_theme = arbVar2.G;
                String l = tL_theme != null ? tL_theme.title : arbVar2.l();
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf >= 0) {
                    l = l.substring(0, lastIndexOf);
                }
                this.u0.setTitle(l);
                TLRPC.TL_theme tL_theme2 = arbVar2.G;
                if (tL_theme2 == null || (i2 = tL_theme2.installs_count) <= 0) {
                    this.u0.setSubtitle(nd6.w((System.currentTimeMillis() / 1000) - 3600, null));
                } else {
                    this.u0.setSubtitle(nd6.G(i2, "ThemeInstallCount", new Object[0]));
                }
            }
            this.w0 = new osb(this, context);
            psb psbVar = new psb(this);
            psbVar.C = false;
            this.w0.setItemAnimator(psbVar);
            this.w0.setVerticalScrollBarEnabled(true);
            this.w0.setOverScrollMode(2);
            osb osbVar = this.w0;
            if (b2 != 2) {
                osbVar.setPadding(0, hm.L(4.0f), 0, (hm.L(72 + ((this.M1 || this.L1 <= 0) ? 0 : 58)) - 12) + (W0() ? hm.n : 0));
            } else if (b2 == 1) {
                osbVar.setPadding(0, hm.L(4.0f), 0, hm.L(16.0f));
            } else {
                osbVar.setPadding(0, hm.L(4.0f), 0, hm.L(4.0f));
            }
            this.w0.setClipToPadding(false);
            this.w0.setLayoutManager(new v66(1, true));
            this.w0.setVerticalScrollbarPosition(!nd6.a0 ? 1 : 2);
            k7 k7Var = this.v0;
            osb osbVar2 = this.w0;
            if (b2 != 1) {
                k7Var.addView(osbVar2, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 273.0f));
                this.w0.setOnItemClickListener(new isb(this, b7));
                f = 16.0f;
                i3 = -1;
            } else {
                f = 16.0f;
                i3 = -1;
                k7Var.addView(osbVar2, dve.e(-1, -1, 51));
            }
            this.w0.setOnScrollListener(new c7b(this, b9));
            this.v0.addView(this.u0, dve.c(-2.0f, i3));
            uyc uycVar = new uyc(context);
            this.x1 = uycVar;
            uycVar.n = new isb(this, b9);
            zqb zqbVar4 = this.w;
            if (b2 != 1 || b2 == 2) {
                if (b2 != 2) {
                    vc0 vc0Var = new vc0(this, context, W0());
                    this.E0 = vc0Var;
                    vc0Var.setWillNotDraw(false);
                    i4 = 2;
                    this.E0.setPadding(hm.L(12.0f), hm.L(12.0f), hm.L(12.0f), hm.L(12.0f) + (W0() ? hm.n : 0));
                    this.v0.addView(this.E0, dve.e(-1, 0, 81));
                    jtb jtbVar = new jtb(this, context);
                    this.B1 = jtbVar;
                    s1f.b(jtbVar, 0.033f, 1.2f);
                    m1(false);
                    this.B1.setOnClickListener(new View.OnClickListener(this) { // from class: hsb
                        public final /* synthetic */ stb b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b11 = b;
                            stb stbVar = this.b;
                            switch (b11) {
                                case 0:
                                    stbVar.P0(false);
                                    break;
                                case 1:
                                    stbVar.Z0();
                                    break;
                                case 2:
                                    stbVar.e.U(null, null);
                                    break;
                                case 3:
                                    stbVar.O0(false);
                                    break;
                                default:
                                    stbVar.O0(true);
                                    break;
                            }
                        }
                    });
                    if (this.L1 <= 0 || this.M1 || this.s0 != null) {
                        this.E0.addView(this.B1, dve.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    } else {
                        jtb jtbVar2 = new jtb(this, context);
                        this.C1 = jtbVar2;
                        s1f.b(jtbVar2, 0.033f, 1.2f);
                        TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.L1));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
                        if (!getUserConfig().p()) {
                            spannableStringBuilder.append((CharSequence) "l ");
                            spannableStringBuilder.setSpan(new do2(R.drawable.msg_mini_lock3), 0, 1, 33);
                        }
                        spannableStringBuilder.append((CharSequence) nd6.Z(2131754172, nec.r(Y1)));
                        this.C1.c(spannableStringBuilder);
                        try {
                            jtb jtbVar3 = this.C1;
                            jtbVar3.c(uw3.l(jtbVar3.a(), this.C1.a.g(), false));
                        } catch (Exception unused) {
                        }
                        this.C1.setOnClickListener(new View.OnClickListener(this) { // from class: hsb
                            public final /* synthetic */ stb b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b11 = b10;
                                stb stbVar = this.b;
                                switch (b11) {
                                    case 0:
                                        stbVar.P0(false);
                                        break;
                                    case 1:
                                        stbVar.Z0();
                                        break;
                                    case 2:
                                        stbVar.e.U(null, null);
                                        break;
                                    case 3:
                                        stbVar.O0(false);
                                        break;
                                    default:
                                        stbVar.O0(true);
                                        break;
                                }
                            }
                        });
                        this.E0.addView(this.B1, dve.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 58.0f));
                        this.E0.addView(this.C1, dve.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    }
                    if (this.O1) {
                        jp0 jp0Var = new jp0(this, (Activity) getContext());
                        this.S1 = jp0Var;
                        jp0Var.setPadding(hm.L(f), hm.L(f), hm.L(f), hm.L(f));
                        this.v0.addView(this.S1, dve.e(op7.y3, 76, 49));
                        qsb qsbVar = new qsb(getContext(), 3);
                        this.T1 = qsbVar;
                        qsbVar.c(this.p1);
                        this.T1.b();
                        qsb qsbVar2 = this.T1;
                        qsbVar2.h = new jsb(this, b8);
                        this.S1.addView(qsbVar2);
                        ktb ktbVar3 = this.r1;
                        if (ktbVar3 != null) {
                            this.T1.setVisibility(ktbVar3.a() ? 0 : 8);
                            this.T1.setAlpha(this.r1.a() ? 1.0f : 0.0f);
                            this.T1.c(this.r1.a() ? this.p1 : 0.0f);
                        }
                    }
                } else {
                    i4 = 2;
                }
                Rect rect = new Rect();
                Drawable e2 = b10.e(context, R.drawable.sheet_shadow_round);
                this.r = e2;
                e2.getPadding(rect);
                Drawable drawable = this.r;
                int themedColor = getThemedColor(brb.d6);
                this.s = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                mk9.p(new TextPaint(1), hm.L(14.0f));
                obj = this.D1;
                if (b2 != 1 || (obj instanceof ezc)) {
                    if ((obj instanceof ezc) || !"d".equals(((ezc) obj).a)) {
                        i5 = 3;
                        String[] strArr = new String[i5];
                        int[] iArr = new int[i5];
                        this.L0 = new kyc[i5];
                        if (i5 != 0) {
                            this.A0 = new FrameLayout(context);
                            if (b2 == 1 || (this.D1 instanceof ezc)) {
                                strArr[0] = nd6.L0(2131753706);
                                strArr[1] = nd6.L0(2131753703);
                                strArr[i4] = nd6.L0(2131753704);
                            } else {
                                strArr[0] = nd6.L0(2131753711);
                                strArr[1] = nd6.L0(2131753704);
                            }
                            int i11 = 0;
                            i6 = 0;
                            while (i11 < i5) {
                                byte b11 = b7;
                                int ceil = (int) Math.ceil(r10.measureText(strArr[i11]));
                                iArr[i11] = ceil;
                                i6 = Math.max(i6, ceil);
                                i11++;
                                b7 = b11;
                                zqbVar4 = zqbVar4;
                            }
                            b3 = b7;
                            zqbVar = zqbVar4;
                            rsb rsbVar = new rsb(this, context, (byte) 0);
                            this.F0 = rsbVar;
                            rsbVar.setWillNotDraw(false);
                            this.F0.setVisibility(this.d1 != 0 ? 0 : 4);
                            this.F0.setScaleX(this.d1 != 0 ? 1.0f : 0.1f);
                            this.F0.setScaleY(this.d1 != 0 ? 1.0f : 0.1f);
                            this.F0.setAlpha(this.d1 != 0 ? 1.0f : 0.0f);
                            this.F0.setTag(this.d1 != 0 ? Integer.valueOf(b3) : null);
                            this.A0.addView(this.F0, dve.e(48, 48, 17));
                            this.F0.setOnClickListener(new ssb(this, b8));
                            ImageView imageView = new ImageView(context);
                            this.H0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.H0.setImageResource(R.drawable.bg_rotate_large);
                            this.F0.addView(this.H0, dve.e(-2, -2, 17));
                        } else {
                            b3 = 1;
                            zqbVar = zqbVar4;
                            i6 = 0;
                        }
                        i7 = 0;
                        while (true) {
                            tsbVar = this.a;
                            if (i7 >= i5) {
                                break;
                            }
                            this.L0[i7] = new kyc(context, ((b2 == b3 || (this.D1 instanceof ezc)) && i7 == 0) ? b8 : 1, this.z0, tsbVar);
                            this.L0[i7].setBackgroundColor(this.b1);
                            kyc kycVar = this.L0[i7];
                            String str = strArr[i7];
                            int i12 = iArr[i7];
                            kycVar.f = str;
                            kycVar.h = i12;
                            kycVar.n = i6;
                            int i13 = 1;
                            if (b2 != 1) {
                                if (this.D1 instanceof ezc) {
                                    i13 = 1;
                                } else {
                                    kycVar.a(i7 == 0 ? this.H1 : this.G1, false);
                                    zqbVar3 = zqbVar;
                                    int L = hm.L(56.0f) + i6;
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(L, -2);
                                    layoutParams.gravity = 17;
                                    if (i5 != 3) {
                                        if (i7 == 0 || i7 == 2) {
                                            layoutParams.leftMargin = hm.L(10.0f) + (L / 2);
                                        } else {
                                            layoutParams.rightMargin = hm.L(10.0f) + (L / 2);
                                        }
                                    } else if (i7 == 1) {
                                        layoutParams.leftMargin = hm.L(10.0f) + (L / 2);
                                    } else {
                                        layoutParams.rightMargin = hm.L(10.0f) + (L / 2);
                                    }
                                    this.A0.addView(this.L0[i7], layoutParams);
                                    final kyc kycVar2 = this.L0[i7];
                                    final byte b12 = 0;
                                    kycVar2.setOnClickListener(new View.OnClickListener(this) { // from class: ksb
                                        public final /* synthetic */ stb b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b13 = b12;
                                            kyc kycVar3 = kycVar2;
                                            int i14 = i7;
                                            stb stbVar = this.b;
                                            switch (b13) {
                                                case 0:
                                                    byte b14 = stbVar.b;
                                                    FrameLayout[] frameLayoutArr = stbVar.N0;
                                                    if (stbVar.A0.getAlpha() == 1.0f && stbVar.t1 == null) {
                                                        if ((b14 != 1 && !(stbVar.D1 instanceof ezc)) || i14 != 2) {
                                                            if (i14 != 1 || (b14 != 1 && !(stbVar.D1 instanceof ezc))) {
                                                                if (!(stbVar.D1 instanceof ezc)) {
                                                                    if (b14 != 1) {
                                                                        kycVar3.a(!kycVar3.s, true);
                                                                        boolean z5 = kycVar3.s;
                                                                        if (i14 != 0) {
                                                                            stbVar.G1 = z5;
                                                                            stbVar.x1.b(z5);
                                                                            stbVar.N0();
                                                                            break;
                                                                        } else {
                                                                            stbVar.H1 = z5;
                                                                            if (z5) {
                                                                                stbVar.z0.getImageReceiver().V0 = true;
                                                                            }
                                                                            stbVar.n1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    stbVar.k1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (stbVar.L0[1].s) {
                                                                    stbVar.a1 = stbVar.Y0;
                                                                    stbVar.z0.setImageDrawable(null);
                                                                    stbVar.Y0 = null;
                                                                    stbVar.G1 = false;
                                                                    stbVar.o1();
                                                                    stbVar.N0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b14 == 1) {
                                                                            stbVar.k1(0, true, true);
                                                                        } else {
                                                                            stbVar.k1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    stbVar.e1(stbVar.a1 != null ? -1 : 0);
                                                                    if (b14 == 1) {
                                                                        stbVar.k1(1, true, true);
                                                                    } else {
                                                                        stbVar.k1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                stbVar.L0[1].a(stbVar.Y0 != null, true);
                                                                stbVar.s1();
                                                                stbVar.R0.j1();
                                                                stbVar.q1();
                                                                break;
                                                            }
                                                        } else {
                                                            kycVar3.a(!kycVar3.s, true);
                                                            boolean z6 = kycVar3.s;
                                                            stbVar.G1 = z6;
                                                            stbVar.x1.b(z6);
                                                            stbVar.N0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (stbVar.B0.getAlpha() == 1.0f && i14 == 0) {
                                                        kycVar3.a(!kycVar3.s, true);
                                                        stbVar.w.i = kycVar3.s;
                                                        brb.r1(true, true);
                                                        stbVar.w0.j1();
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
                                    zqbVar = zqbVar3;
                                    b8 = 0;
                                    i4 = 2;
                                    b3 = 1;
                                }
                            }
                            if (i7 == i13) {
                                zqbVar3 = zqbVar;
                                kycVar.a((this.Y0 == null && (zqbVar == null || TextUtils.isEmpty(zqbVar3.o))) ? false : true, false);
                            } else {
                                zqbVar3 = zqbVar;
                                if (i7 == i4) {
                                    kycVar.a(this.G1, false);
                                }
                            }
                            int L2 = hm.L(56.0f) + i6;
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(L2, -2);
                            layoutParams2.gravity = 17;
                            if (i5 != 3) {
                            }
                            this.A0.addView(this.L0[i7], layoutParams2);
                            final kyc kycVar22 = this.L0[i7];
                            final byte b122 = 0;
                            kycVar22.setOnClickListener(new View.OnClickListener(this) { // from class: ksb
                                public final /* synthetic */ stb b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b13 = b122;
                                    kyc kycVar3 = kycVar22;
                                    int i14 = i7;
                                    stb stbVar = this.b;
                                    switch (b13) {
                                        case 0:
                                            byte b14 = stbVar.b;
                                            FrameLayout[] frameLayoutArr = stbVar.N0;
                                            if (stbVar.A0.getAlpha() == 1.0f && stbVar.t1 == null) {
                                                if ((b14 != 1 && !(stbVar.D1 instanceof ezc)) || i14 != 2) {
                                                    if (i14 != 1 || (b14 != 1 && !(stbVar.D1 instanceof ezc))) {
                                                        if (!(stbVar.D1 instanceof ezc)) {
                                                            if (b14 != 1) {
                                                                kycVar3.a(!kycVar3.s, true);
                                                                boolean z5 = kycVar3.s;
                                                                if (i14 != 0) {
                                                                    stbVar.G1 = z5;
                                                                    stbVar.x1.b(z5);
                                                                    stbVar.N0();
                                                                    break;
                                                                } else {
                                                                    stbVar.H1 = z5;
                                                                    if (z5) {
                                                                        stbVar.z0.getImageReceiver().V0 = true;
                                                                    }
                                                                    stbVar.n1();
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            stbVar.k1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                            break;
                                                        }
                                                    } else {
                                                        if (stbVar.L0[1].s) {
                                                            stbVar.a1 = stbVar.Y0;
                                                            stbVar.z0.setImageDrawable(null);
                                                            stbVar.Y0 = null;
                                                            stbVar.G1 = false;
                                                            stbVar.o1();
                                                            stbVar.N0();
                                                            if (frameLayoutArr[1].getVisibility() == 0) {
                                                                if (b14 == 1) {
                                                                    stbVar.k1(0, true, true);
                                                                } else {
                                                                    stbVar.k1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                                }
                                                            }
                                                        } else {
                                                            stbVar.e1(stbVar.a1 != null ? -1 : 0);
                                                            if (b14 == 1) {
                                                                stbVar.k1(1, true, true);
                                                            } else {
                                                                stbVar.k1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                            }
                                                        }
                                                        stbVar.L0[1].a(stbVar.Y0 != null, true);
                                                        stbVar.s1();
                                                        stbVar.R0.j1();
                                                        stbVar.q1();
                                                        break;
                                                    }
                                                } else {
                                                    kycVar3.a(!kycVar3.s, true);
                                                    boolean z6 = kycVar3.s;
                                                    stbVar.G1 = z6;
                                                    stbVar.x1.b(z6);
                                                    stbVar.N0();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (stbVar.B0.getAlpha() == 1.0f && i14 == 0) {
                                                kycVar3.a(!kycVar3.s, true);
                                                stbVar.w.i = kycVar3.s;
                                                brb.r1(true, true);
                                                stbVar.w0.j1();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            if (i7 != 2) {
                            }
                            i7++;
                            zqbVar = zqbVar3;
                            b8 = 0;
                            i4 = 2;
                            b3 = 1;
                        }
                        b4 = b3;
                        zqbVar2 = zqbVar;
                        if (b2 == b4) {
                            int[] iArr2 = new int[2];
                            this.M0 = new kyc[2];
                            this.B0 = new FrameLayout(context);
                            String[] strArr2 = {nd6.L0(2131753713), nd6.L0(2131753706)};
                            int i14 = 0;
                            int i15 = 0;
                            for (int i16 = 2; i14 < i16; i16 = 2) {
                                int ceil2 = (int) Math.ceil(r10.measureText(strArr2[i14]));
                                iArr2[i14] = ceil2;
                                i15 = Math.max(i15, ceil2);
                                i14++;
                            }
                            if (zqbVar2 != null) {
                                rsb rsbVar2 = new rsb(this, context, (byte) 1);
                                this.G0 = rsbVar2;
                                rsbVar2.setWillNotDraw(false);
                                this.G0.setVisibility(zqbVar2.f != 0 ? 0 : 4);
                                this.G0.setScaleX(zqbVar2.f != 0 ? 1.0f : 0.1f);
                                this.G0.setScaleY(zqbVar2.f != 0 ? 1.0f : 0.1f);
                                this.G0.setAlpha(zqbVar2.f != 0 ? 1.0f : 0.0f);
                                this.B0.addView(this.G0, dve.e(48, 48, 17));
                                this.G0.setOnClickListener(new ssb(this, (byte) 1));
                                ImageView imageView2 = new ImageView(context);
                                this.I0 = imageView2;
                                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                                this.I0.setImageResource(R.drawable.bg_rotate_large);
                                this.G0.addView(this.I0, dve.e(-2, -2, 17));
                                final int i17 = 0;
                                while (i17 < 2) {
                                    this.M0[i17] = new kyc(context, i17 == 0, this.z0, tsbVar);
                                    kyc kycVar3 = this.M0[i17];
                                    String str2 = strArr2[i17];
                                    int i18 = iArr2[i17];
                                    kycVar3.f = str2;
                                    kycVar3.h = i18;
                                    kycVar3.n = i15;
                                    if (i17 == 0) {
                                        kycVar3.a(zqbVar2.i, false);
                                    }
                                    int L3 = hm.L(56.0f) + i15;
                                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(L3, -2);
                                    layoutParams3.gravity = 17;
                                    if (i17 == 1) {
                                        layoutParams3.leftMargin = hm.L(10.0f) + (L3 / 2);
                                    } else {
                                        layoutParams3.rightMargin = hm.L(10.0f) + (L3 / 2);
                                    }
                                    this.B0.addView(this.M0[i17], layoutParams3);
                                    final kyc kycVar4 = this.M0[i17];
                                    final byte b13 = 1;
                                    kycVar4.setOnClickListener(new View.OnClickListener(this) { // from class: ksb
                                        public final /* synthetic */ stb b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b132 = b13;
                                            kyc kycVar32 = kycVar4;
                                            int i142 = i17;
                                            stb stbVar = this.b;
                                            switch (b132) {
                                                case 0:
                                                    byte b14 = stbVar.b;
                                                    FrameLayout[] frameLayoutArr = stbVar.N0;
                                                    if (stbVar.A0.getAlpha() == 1.0f && stbVar.t1 == null) {
                                                        if ((b14 != 1 && !(stbVar.D1 instanceof ezc)) || i142 != 2) {
                                                            if (i142 != 1 || (b14 != 1 && !(stbVar.D1 instanceof ezc))) {
                                                                if (!(stbVar.D1 instanceof ezc)) {
                                                                    if (b14 != 1) {
                                                                        kycVar32.a(!kycVar32.s, true);
                                                                        boolean z5 = kycVar32.s;
                                                                        if (i142 != 0) {
                                                                            stbVar.G1 = z5;
                                                                            stbVar.x1.b(z5);
                                                                            stbVar.N0();
                                                                            break;
                                                                        } else {
                                                                            stbVar.H1 = z5;
                                                                            if (z5) {
                                                                                stbVar.z0.getImageReceiver().V0 = true;
                                                                            }
                                                                            stbVar.n1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    stbVar.k1(i142, frameLayoutArr[i142].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (stbVar.L0[1].s) {
                                                                    stbVar.a1 = stbVar.Y0;
                                                                    stbVar.z0.setImageDrawable(null);
                                                                    stbVar.Y0 = null;
                                                                    stbVar.G1 = false;
                                                                    stbVar.o1();
                                                                    stbVar.N0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b14 == 1) {
                                                                            stbVar.k1(0, true, true);
                                                                        } else {
                                                                            stbVar.k1(i142, frameLayoutArr[i142].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    stbVar.e1(stbVar.a1 != null ? -1 : 0);
                                                                    if (b14 == 1) {
                                                                        stbVar.k1(1, true, true);
                                                                    } else {
                                                                        stbVar.k1(i142, frameLayoutArr[i142].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                stbVar.L0[1].a(stbVar.Y0 != null, true);
                                                                stbVar.s1();
                                                                stbVar.R0.j1();
                                                                stbVar.q1();
                                                                break;
                                                            }
                                                        } else {
                                                            kycVar32.a(!kycVar32.s, true);
                                                            boolean z6 = kycVar32.s;
                                                            stbVar.G1 = z6;
                                                            stbVar.x1.b(z6);
                                                            stbVar.N0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (stbVar.B0.getAlpha() == 1.0f && i142 == 0) {
                                                        kycVar32.a(!kycVar32.s, true);
                                                        stbVar.w.i = kycVar32.s;
                                                        brb.r1(true, true);
                                                        stbVar.w0.j1();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    i17++;
                                }
                            }
                            b4 = 1;
                        }
                        if (b2 != b4 || (this.D1 instanceof ezc)) {
                            this.H1 = false;
                            i8 = 0;
                            while (i8 < 2) {
                                usb usbVar = new usb(this, context, i8, rect);
                                ViewGroup[] viewGroupArr = this.N0;
                                viewGroupArr[i8] = usbVar;
                                if (i8 == 1 || b2 == 2) {
                                    usbVar.setVisibility(4);
                                }
                                viewGroupArr[i8].setWillNotDraw(false);
                                int i19 = op7.v4;
                                int i20 = op7.m5;
                                if (b2 == 2) {
                                    if (i8 == 0) {
                                        i20 = 321;
                                    }
                                    e = dve.e(-1, i20, 83);
                                } else {
                                    if (i8 == 0) {
                                        i20 = 273;
                                    }
                                    e = dve.e(-1, i20, 83);
                                }
                                if (i8 == 0) {
                                    if (b2 == 2) {
                                        i19 = 321;
                                    }
                                    f2 = i19;
                                } else {
                                    f2 = 316.0f;
                                }
                                e.height = hm.L(f2);
                                if (W0()) {
                                    e.height += hm.n;
                                }
                                if (i8 == 0) {
                                    Drawable drawable2 = this.r;
                                    Rect rect2 = hm.Q;
                                    drawable2.getPadding(rect2);
                                    e.height = hm.L(12.0f) + rect2.top + e.height;
                                }
                                viewGroupArr[i8].setPadding(0, i8 == 0 ? hm.L(12.0f) + rect.top : 0, 0, W0() ? hm.n : 0);
                                this.v0.addView(viewGroupArr[i8], e);
                                if (i8 == 1 || b2 == 2) {
                                    vsb vsbVar = new vsb(this, context, (byte) 0);
                                    ViewGroup[] viewGroupArr2 = this.Q0;
                                    viewGroupArr2[i8] = vsbVar;
                                    vsbVar.setWillNotDraw(false);
                                    viewGroupArr2[i8].setPadding(0, hm.L(3.0f), 0, 0);
                                    viewGroupArr2[i8].setClickable(true);
                                    f3 = 21.0f;
                                    viewGroupArr[i8].addView(viewGroupArr2[i8], dve.e(-1, 51, 80));
                                    TextView textView3 = new TextView(context);
                                    TextView[] textViewArr = this.O0;
                                    textViewArr[i8] = textView3;
                                    textView3.setTextSize(1, 15.0f);
                                    textViewArr[i8].setTypeface(hm.o());
                                    TextView textView4 = textViewArr[i8];
                                    int i21 = brb.sf;
                                    asb.X(textView4, i21, getResourceProvider());
                                    textViewArr[i8].setText(nd6.L0(2131752538));
                                    textViewArr[i8].setGravity(17);
                                    textViewArr[i8].setPadding(hm.L(21.0f), 0, hm.L(21.0f), 0);
                                    TextView textView5 = textViewArr[i8];
                                    int i22 = brb.i6;
                                    arbVar = arbVar2;
                                    asb.R(textView5, brb.e0(getThemedColor(i22), 0), null, asb.M(i22), getResourceProvider());
                                    viewGroupArr2[i8].addView(textViewArr[i8], dve.e(-2, -1, 51));
                                    final byte b14 = 0;
                                    textViewArr[i8].setOnClickListener(new View.OnClickListener(this) { // from class: nsb
                                        public final /* synthetic */ stb b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b15 = b14;
                                            int i23 = i8;
                                            stb stbVar = this.b;
                                            switch (b15) {
                                                case 0:
                                                    if (stbVar.t1 == null) {
                                                        if (i23 == 0) {
                                                            stbVar.j1 = stbVar.k1;
                                                            stbVar.f1(stbVar.i1, 3, true);
                                                            stbVar.f1(stbVar.h1, 2, true);
                                                            stbVar.f1(stbVar.g1, 1, true);
                                                            stbVar.f1(stbVar.c1, 0, true);
                                                        } else {
                                                            TLRPC.TL_wallPaper tL_wallPaper2 = stbVar.Z0;
                                                            stbVar.Y0 = tL_wallPaper2;
                                                            itb itbVar2 = stbVar.z0;
                                                            if (tL_wallPaper2 == null) {
                                                                itbVar2.setImageDrawable(null);
                                                            } else {
                                                                ep5 b16 = ep5.b(tL_wallPaper2.document);
                                                                String str3 = stbVar.I1;
                                                                TLRPC.TL_wallPaper tL_wallPaper3 = stbVar.Y0;
                                                                itbVar2.i(1, tL_wallPaper3.document.size, b16, null, tL_wallPaper3, str3, null, "jpg");
                                                            }
                                                            stbVar.L0[1].a(stbVar.Y0 != null, false);
                                                            float f4 = stbVar.o1;
                                                            stbVar.n1 = f4;
                                                            stbVar.V0.setProgress(f4);
                                                            stbVar.z0.getImageReceiver().setAlpha(stbVar.n1);
                                                            stbVar.o1();
                                                            stbVar.s1();
                                                        }
                                                        if (stbVar.b != 2) {
                                                            if (stbVar.Y0 == null) {
                                                                if (stbVar.G1) {
                                                                    stbVar.G1 = false;
                                                                    stbVar.L0[0].a(false, true);
                                                                    stbVar.N0();
                                                                }
                                                                stbVar.q1();
                                                            }
                                                            stbVar.k1(0, true, true);
                                                            break;
                                                        } else {
                                                            stbVar.k1(i23, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (stbVar.t1 == null) {
                                                        if (stbVar.b != 2) {
                                                            stbVar.k1(0, true, true);
                                                            break;
                                                        } else {
                                                            stbVar.k1(i23, false, true);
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
                                    textViewArr2[i8].setTypeface(hm.o());
                                    asb.X(textViewArr2[i8], i21, getResourceProvider());
                                    textViewArr2[i8].setText(nd6.L0(2131754177));
                                    textViewArr2[i8].setGravity(17);
                                    textViewArr2[i8].setPadding(hm.L(21.0f), 0, hm.L(21.0f), 0);
                                    asb.R(textViewArr2[i8], brb.e0(getThemedColor(i22), 0), null, asb.M(i22), getResourceProvider());
                                    viewGroupArr2[i8].addView(textViewArr2[i8], dve.e(-2, -1, 53));
                                    TextView textView7 = textViewArr2[i8];
                                    r14 = 1;
                                    final char c = 1 == true ? 1 : 0;
                                    textView7.setOnClickListener(new View.OnClickListener(this) { // from class: nsb
                                        public final /* synthetic */ stb b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b15 = c;
                                            int i23 = i8;
                                            stb stbVar = this.b;
                                            switch (b15) {
                                                case 0:
                                                    if (stbVar.t1 == null) {
                                                        if (i23 == 0) {
                                                            stbVar.j1 = stbVar.k1;
                                                            stbVar.f1(stbVar.i1, 3, true);
                                                            stbVar.f1(stbVar.h1, 2, true);
                                                            stbVar.f1(stbVar.g1, 1, true);
                                                            stbVar.f1(stbVar.c1, 0, true);
                                                        } else {
                                                            TLRPC.TL_wallPaper tL_wallPaper2 = stbVar.Z0;
                                                            stbVar.Y0 = tL_wallPaper2;
                                                            itb itbVar2 = stbVar.z0;
                                                            if (tL_wallPaper2 == null) {
                                                                itbVar2.setImageDrawable(null);
                                                            } else {
                                                                ep5 b16 = ep5.b(tL_wallPaper2.document);
                                                                String str3 = stbVar.I1;
                                                                TLRPC.TL_wallPaper tL_wallPaper3 = stbVar.Y0;
                                                                itbVar2.i(1, tL_wallPaper3.document.size, b16, null, tL_wallPaper3, str3, null, "jpg");
                                                            }
                                                            stbVar.L0[1].a(stbVar.Y0 != null, false);
                                                            float f4 = stbVar.o1;
                                                            stbVar.n1 = f4;
                                                            stbVar.V0.setProgress(f4);
                                                            stbVar.z0.getImageReceiver().setAlpha(stbVar.n1);
                                                            stbVar.o1();
                                                            stbVar.s1();
                                                        }
                                                        if (stbVar.b != 2) {
                                                            if (stbVar.Y0 == null) {
                                                                if (stbVar.G1) {
                                                                    stbVar.G1 = false;
                                                                    stbVar.L0[0].a(false, true);
                                                                    stbVar.N0();
                                                                }
                                                                stbVar.q1();
                                                            }
                                                            stbVar.k1(0, true, true);
                                                            break;
                                                        } else {
                                                            stbVar.k1(i23, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (stbVar.t1 == null) {
                                                        if (stbVar.b != 2) {
                                                            stbVar.k1(0, true, true);
                                                            break;
                                                        } else {
                                                            stbVar.k1(i23, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                } else {
                                    arbVar = arbVar2;
                                    r14 = 1;
                                    f3 = 21.0f;
                                }
                                if (i8 == r14) {
                                    TextView textView8 = new TextView(context);
                                    this.g2 = textView8;
                                    textView8.setLines(r14);
                                    this.g2.setSingleLine(r14);
                                    this.g2.setText(nd6.L0(2131753710));
                                    asb.X(this.g2, brb.G6, getResourceProvider());
                                    this.g2.setTextSize(r14, 20.0f);
                                    this.g2.setTypeface(hm.o());
                                    this.g2.setPadding(hm.L(f3), hm.L(6.0f), hm.L(f3), hm.L(8.0f));
                                    this.g2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                                    this.g2.setGravity(16);
                                    viewGroupArr[i8].addView(this.g2, dve.d(-1, 48.0f, 51, 0.0f, 21.0f, 0.0f, 0.0f));
                                    srb srbVar = new srb(context);
                                    this.R0 = srbVar;
                                    v66 v66Var = new v66(0, false);
                                    this.T0 = v66Var;
                                    srbVar.setLayoutManager(v66Var);
                                    srb srbVar2 = this.R0;
                                    qtb qtbVar = new qtb(this, context);
                                    this.S0 = qtbVar;
                                    srbVar2.setAdapter(qtbVar);
                                    this.R0.i(new bs1((byte) 15));
                                    viewGroupArr[i8].addView(this.R0, dve.d(-1, 100.0f, 51, 0.0f, 76.0f, 0.0f, 0.0f));
                                    byte b15 = 23;
                                    this.R0.setOnItemClickListener(new u59(this, b15));
                                    fh5 fh5Var = new fh5(context);
                                    this.U0 = fh5Var;
                                    fh5Var.setText(nd6.L0(2131753705));
                                    viewGroupArr[i8].addView(this.U0, dve.d(-1, -2.0f, 51, 0.0f, 175.0f, 0.0f, 0.0f));
                                    b01 b01Var = new b01(context, (tsb) getResourceProvider());
                                    this.V0 = b01Var;
                                    b01Var.setProgress(this.n1);
                                    this.V0.setReportChanges(true);
                                    this.V0.setDelegate(new dr8(this, b15));
                                    viewGroupArr[i8].addView(this.V0, dve.d(-1, 38.0f, 51, 5.0f, 211.0f, 5.0f, 0.0f));
                                } else {
                                    p pVar = new p(context, this.i0, new wsb(this));
                                    this.X = pVar;
                                    pVar.setResourcesProvider(getResourceProvider());
                                    if (b2 == 1) {
                                        viewGroupArr[i8].addView(this.X, dve.e(-1, -1, 1));
                                        boolean o = arbVar.o();
                                        p pVar2 = this.X;
                                        if (o) {
                                            pVar2.setMinBrightness(0.2f);
                                        } else {
                                            pVar2.setMinBrightness(0.05f);
                                            this.X.setMaxBrightness(0.8f);
                                        }
                                        if (zqbVar2 != null) {
                                            int i23 = zqbVar2.d != 0 ? 2 : 1;
                                            p pVar3 = this.X;
                                            V0(1);
                                            pVar3.f(1, 2, i23, false);
                                            this.X.e(zqbVar2.c, 0);
                                            int i24 = zqbVar2.d;
                                            if (i24 != 0) {
                                                this.X.e(i24, 1);
                                            }
                                        }
                                    } else {
                                        viewGroupArr[i8].addView(this.X, dve.d(-1, -1.0f, 1, 0.0f, 0.0f, 0.0f, 48.0f));
                                    }
                                }
                                i8++;
                                arbVar2 = arbVar;
                            }
                        }
                        o1();
                        if (!this.z0.getImageReceiver().B()) {
                            this.v0.setBackgroundColor(-16777216);
                        }
                        b5 = 1;
                        if (b2 != 1 && !(this.D1 instanceof ezc)) {
                            this.z0.getImageReceiver().B0 = true;
                        }
                    }
                    i5 = 0;
                    String[] strArr3 = new String[i5];
                    int[] iArr3 = new int[i5];
                    this.L0 = new kyc[i5];
                    if (i5 != 0) {
                    }
                    i7 = 0;
                    while (true) {
                        tsbVar = this.a;
                        if (i7 >= i5) {
                        }
                        i7++;
                        zqbVar = zqbVar3;
                        b8 = 0;
                        i4 = 2;
                        b3 = 1;
                    }
                    b4 = b3;
                    zqbVar2 = zqbVar;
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
                    if (!(obj instanceof fzc) || !"t".equals(((fzc) obj).a)) {
                        i5 = i4;
                        String[] strArr32 = new String[i5];
                        int[] iArr32 = new int[i5];
                        this.L0 = new kyc[i5];
                        if (i5 != 0) {
                        }
                        i7 = 0;
                        while (true) {
                            tsbVar = this.a;
                            if (i7 >= i5) {
                            }
                            i7++;
                            zqbVar = zqbVar3;
                            b8 = 0;
                            i4 = 2;
                            b3 = 1;
                        }
                        b4 = b3;
                        zqbVar2 = zqbVar;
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
                    this.L0 = new kyc[i5];
                    if (i5 != 0) {
                    }
                    i7 = 0;
                    while (true) {
                        tsbVar = this.a;
                        if (i7 >= i5) {
                        }
                        i7++;
                        zqbVar = zqbVar3;
                        b8 = 0;
                        i4 = 2;
                        b3 = 1;
                    }
                    b4 = b3;
                    zqbVar2 = zqbVar;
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
                zqbVar2 = zqbVar4;
            }
            this.w0.setAdapter(this.x0);
            vsb vsbVar2 = new vsb(this, context, b5);
            this.m0 = vsbVar2;
            vsbVar2.setWillNotDraw(false);
            vsb vsbVar3 = this.m0;
            this.fragmentView = vsbVar3;
            ViewTreeObserver viewTreeObserver = vsbVar3.getViewTreeObserver();
            d65 d65Var = new d65(this, (byte) 3);
            this.S = d65Var;
            viewTreeObserver.addOnGlobalLayoutListener(d65Var);
            hlc hlcVar = new hlc(context);
            this.l0 = hlcVar;
            hlcVar.b(new lw(this, (byte) 5));
            this.l0.setAdapter(new ad5(this, (byte) 4));
            hm.w3(this.l0, getThemedColor(brb.s8));
            this.m0.addView(this.l0, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b2 != 0 ? 48.0f : 0.0f));
            UndoView undoView = new UndoView(this, context);
            this.n0 = undoView;
            undoView.setAdditionalTranslationY(hm.L(51.0f));
            this.m0.addView(this.n0, dve.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            if (b2 != 0) {
                View view = new View(context);
                asb.h(brb.V5, getResourceProvider(), view);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, 1, 83);
                layoutParams4.bottomMargin = hm.L(48.0f);
                this.m0.addView(view, layoutParams4);
                FrameLayout frameLayout = new FrameLayout(context);
                this.d0 = frameLayout;
                boolean z5 = this.d;
                if (z5) {
                    int i25 = brb.d6;
                    frameLayout.setBackgroundColor(z5 ? brb.D0(i25) : getThemedColor(i25));
                } else {
                    asb.h(brb.d6, getResourceProvider(), frameLayout);
                }
                this.m0.addView(this.d0, dve.e(-1, 48, 83));
                b91 b91Var = new b91(this, context);
                this.c0 = b91Var;
                this.d0.addView(b91Var, dve.e(22, 8, 17));
                TextView textView9 = new TextView(context);
                this.f0 = textView9;
                textView9.setTextSize(1, 14.0f);
                TextView textView10 = this.f0;
                if (z5) {
                    i9 = brb.sf;
                    textView10.setTextColor(z5 ? brb.D0(i9) : getThemedColor(i9));
                } else {
                    i9 = brb.sf;
                    asb.X(textView10, i9, getResourceProvider());
                }
                this.f0.setGravity(17);
                this.f0.setBackgroundDrawable(brb.e0(251658240, 0));
                this.f0.setPadding(hm.L(29.0f), 0, hm.L(29.0f), 0);
                this.f0.setText(nd6.L0(2131752538));
                this.f0.setTypeface(hm.o());
                this.d0.addView(this.f0, dve.e(-2, -1, 51));
                final byte b16 = 0;
                this.f0.setOnClickListener(new View.OnClickListener(this) { // from class: hsb
                    public final /* synthetic */ stb b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b112 = b16;
                        stb stbVar = this.b;
                        switch (b112) {
                            case 0:
                                stbVar.P0(false);
                                break;
                            case 1:
                                stbVar.Z0();
                                break;
                            case 2:
                                stbVar.e.U(null, null);
                                break;
                            case 3:
                                stbVar.O0(false);
                                break;
                            default:
                                stbVar.O0(true);
                                break;
                        }
                    }
                });
                TextView textView11 = new TextView(context);
                this.e0 = textView11;
                textView11.setTextSize(1, 14.0f);
                TextView textView12 = this.e0;
                if (z5) {
                    textView12.setTextColor(z5 ? brb.D0(i9) : getThemedColor(i9));
                } else {
                    asb.X(textView12, i9, getResourceProvider());
                }
                this.e0.setGravity(17);
                this.e0.setBackgroundDrawable(brb.e0(251658240, 0));
                this.e0.setPadding(hm.L(29.0f), 0, hm.L(29.0f), 0);
                this.e0.setText(nd6.L0(2131754177));
                this.e0.setTypeface(hm.o());
                this.d0.addView(this.e0, dve.e(-2, -1, 53));
                b6 = 1;
                this.e0.setOnClickListener(new View.OnClickListener(this) { // from class: hsb
                    public final /* synthetic */ stb b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b112 = b6;
                        stb stbVar = this.b;
                        switch (b112) {
                            case 0:
                                stbVar.P0(false);
                                break;
                            case 1:
                                stbVar.Z0();
                                break;
                            case 2:
                                stbVar.e.U(null, null);
                                break;
                            case 3:
                                stbVar.O0(false);
                                break;
                            default:
                                stbVar.O0(true);
                                break;
                        }
                    }
                });
            } else {
                b6 = 1;
            }
            if (b2 == b6 && !brb.a1() && zqbVar2 != null && zqbVar2.j != 4294967296L) {
                c1();
            }
            this.k0 = U0();
            g1(true);
            r1(false);
            this.c = new Scroller(getContext());
            qm5Var2 = this.parentLayout;
            if (qm5Var2 != null && qm5Var2.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().K(getThemedColor(brb.h5));
                if (b2 == 2 && this.L1 != 0) {
                    this.parentLayout.getBottomSheet().y0(-16777216);
                }
            }
            return this.fragmentView;
        }
        z = false;
        this.O1 = z;
        if (z) {
        }
        qm5Var = this.parentLayout;
        if (qm5Var != null) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.o0 = new FrameLayout(context);
        b = 3;
        if (this.O1) {
            hm.d3(new gsb(this, b), 2000L);
        }
        this.actionBar.u().a(0, R.drawable.outline_header_search).M().K(new etb()).setSearchFieldHint(nd6.L0(2131745532));
        this.actionBar.setBackButtonDrawable(new f47());
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle(nd6.L0(2131743793));
        ebb ebbVar2 = new ebb(b, context, this);
        this.o0 = ebbVar2;
        asb.h(brb.d6, getResourceProvider(), ebbVar2);
        this.o0.addView(this.actionBar, dve.c(-2.0f, -1));
        u99 u99Var3 = new u99(context);
        this.p0 = u99Var3;
        u99Var3.setVerticalScrollBarEnabled(true);
        this.p0.setItemAnimator(null);
        this.p0.setLayoutAnimation(null);
        this.p0.setLayoutManager(new v66(1, false));
        final byte b92 = 2;
        this.p0.setVerticalScrollbarPosition(!nd6.a0 ? 1 : 2);
        u99 u99Var22 = this.p0;
        b2 = this.b;
        u99Var22.setPadding(0, 0, 0, hm.L(b2 == 0 ? 12.0f : 0.0f));
        this.p0.setOnItemClickListener(new m5(b8));
        this.o0.addView(this.p0, dve.e(-1, -1, 51));
        br4 br4Var2 = new br4(context, this.resourceProvider);
        this.r0 = br4Var2;
        br4Var2.setImageResource(R.drawable.floating_pencil);
        this.o0.addView(this.r0, br4.b());
        s30 s30Var2 = new s30(context);
        this.q0 = s30Var2;
        this.p0.setAdapter(s30Var2);
        this.v0 = new k7(b, context, this);
        this.x0 = new otb(this, context);
        this.u0 = createActionBar(context);
        if (hm.O1()) {
        }
        this.u0.setBackButtonDrawable(new ge0(false));
        this.u0.setActionBarMenuOnItemClick(new htb(this));
        i = 0;
        while (true) {
            itbVarArr = this.y0;
            if (i < 2) {
            }
            itbVarArr[i] = new itb(this, (Activity) getContext());
            this.v0.addView(itbVarArr[i], dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
            i++;
        }
        itb itbVar2 = itbVarArr[0];
        this.z0 = itbVar2;
        itbVar2.setVisibility(0);
        itbVarArr[1].setVisibility(8);
        if (b2 == 2) {
        }
        z2 = this.x0.e;
        arb arbVar22 = this.g0;
        final byte b102 = 4;
        if (!z2) {
        }
        this.w0 = new osb(this, context);
        psb psbVar2 = new psb(this);
        psbVar2.C = false;
        this.w0.setItemAnimator(psbVar2);
        this.w0.setVerticalScrollBarEnabled(true);
        this.w0.setOverScrollMode(2);
        osb osbVar3 = this.w0;
        if (b2 != 2) {
        }
        this.w0.setClipToPadding(false);
        this.w0.setLayoutManager(new v66(1, true));
        this.w0.setVerticalScrollbarPosition(!nd6.a0 ? 1 : 2);
        k7 k7Var2 = this.v0;
        osb osbVar22 = this.w0;
        if (b2 != 1) {
        }
        this.w0.setOnScrollListener(new c7b(this, b92));
        this.v0.addView(this.u0, dve.c(-2.0f, i3));
        uyc uycVar2 = new uyc(context);
        this.x1 = uycVar2;
        uycVar2.n = new isb(this, b92);
        zqb zqbVar42 = this.w;
        if (b2 != 1) {
        }
        if (b2 != 2) {
        }
        Rect rect3 = new Rect();
        Drawable e22 = b10.e(context, R.drawable.sheet_shadow_round);
        this.r = e22;
        e22.getPadding(rect3);
        Drawable drawable3 = this.r;
        int themedColor2 = getThemedColor(brb.d6);
        this.s = themedColor2;
        drawable3.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
        mk9.p(new TextPaint(1), hm.L(14.0f));
        obj = this.D1;
        if (b2 != 1) {
        }
        if (obj instanceof ezc) {
        }
        i5 = 3;
        String[] strArr3222 = new String[i5];
        int[] iArr3222 = new int[i5];
        this.L0 = new kyc[i5];
        if (i5 != 0) {
        }
        i7 = 0;
        while (true) {
            tsbVar = this.a;
            if (i7 >= i5) {
            }
            i7++;
            zqbVar = zqbVar3;
            b8 = 0;
            i4 = 2;
            b3 = 1;
        }
        b4 = b3;
        zqbVar2 = zqbVar;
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
        vsb vsbVar22 = new vsb(this, context, b5);
        this.m0 = vsbVar22;
        vsbVar22.setWillNotDraw(false);
        vsb vsbVar32 = this.m0;
        this.fragmentView = vsbVar32;
        ViewTreeObserver viewTreeObserver2 = vsbVar32.getViewTreeObserver();
        d65 d65Var2 = new d65(this, (byte) 3);
        this.S = d65Var2;
        viewTreeObserver2.addOnGlobalLayoutListener(d65Var2);
        hlc hlcVar2 = new hlc(context);
        this.l0 = hlcVar2;
        hlcVar2.b(new lw(this, (byte) 5));
        this.l0.setAdapter(new ad5(this, (byte) 4));
        hm.w3(this.l0, getThemedColor(brb.s8));
        this.m0.addView(this.l0, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b2 != 0 ? 48.0f : 0.0f));
        UndoView undoView2 = new UndoView(this, context);
        this.n0 = undoView2;
        undoView2.setAdditionalTranslationY(hm.L(51.0f));
        this.m0.addView(this.n0, dve.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        if (b2 != 0) {
        }
        if (b2 == b6) {
            c1();
        }
        this.k0 = U0();
        g1(true);
        r1(false);
        this.c = new Scroller(getContext());
        qm5Var2 = this.parentLayout;
        if (qm5Var2 != null) {
            this.parentLayout.getBottomSheet().K(getThemedColor(brb.h5));
            if (b2 == 2) {
                this.parentLayout.getBottomSheet().y0(-16777216);
            }
        }
        return this.fragmentView;
    }

    public final void d1(int i, boolean z) {
        zqb zqbVar;
        int i2;
        if (getParentActivity() == null || this.n == i || this.t1 != null || (zqbVar = this.w) == null) {
            return;
        }
        if (z && i == 2 && (brb.a1() || zqbVar.j == 4294967296L)) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = nd6.M0(2131752499, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            if (!brb.a1() || (brb.a1() && brb.I.j0.d != 0)) {
                ieVar.U = nd6.M0(2131752498, null);
                alertDialog$Builder.j(nd6.M0(2131745813, null), new isb(this, (byte) 5));
                alertDialog$Builder.g(nd6.M0(2131751704, null), new isb(this, (byte) 6));
            } else {
                ieVar.U = nd6.M0(2131752478, null);
                alertDialog$Builder.j(nd6.M0(2131752501, null), new isb(this, (byte) 7));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            }
            showDialog(ieVar);
            return;
        }
        int i3 = this.n;
        this.n = i;
        if (i == 1) {
            i2 = i3;
            this.h.setText(nd6.M0(2131751948, null));
            int i4 = zqbVar.d != 0 ? 2 : 1;
            p pVar = this.X;
            V0(1);
            pVar.f(1, 2, i4, false);
            this.X.e(zqbVar.c, 0);
            int i5 = zqbVar.d;
            if (i5 != 0) {
                this.X.e(i5, 1);
            }
            if (i2 == 2 || (i2 == 3 && zqbVar.g != 0)) {
                this.x0.s(0);
            }
        } else if (i != 2) {
            if (i == 3) {
                this.h.setText(nd6.M0(2131751947, null));
                int i6 = zqbVar.f != 0 ? zqbVar.h != 0 ? 4 : zqbVar.g != 0 ? 3 : 2 : 1;
                p pVar2 = this.X;
                V0(3);
                pVar2.f(2, 4, i6, true);
                this.X.e(zqbVar.h, 3);
                this.X.e(zqbVar.g, 2);
                this.X.e(zqbVar.f, 1);
                p pVar3 = this.X;
                int i7 = zqbVar.e;
                if (i7 == 0) {
                    i7 = zqbVar.c;
                }
                pVar3.e(i7, 0);
                this.M0[1].b(0, zqbVar.e);
                this.M0[1].b(1, zqbVar.f);
                this.M0[1].b(2, zqbVar.g);
                this.M0[1].b(3, zqbVar.h);
                if (zqbVar.g != 0) {
                    otb otbVar = this.x0;
                    if (i3 == 1) {
                        otbVar.i(0);
                    } else {
                        otbVar.g(0);
                    }
                } else if (i3 == 2) {
                    this.x0.s(0);
                }
                this.w0.y0(0, hm.L(60.0f), null);
                j1();
            }
            i2 = i3;
        } else {
            this.h.setText(nd6.M0(2131751949, null));
            int themedColor = getThemedColor(brb.Ee);
            int i8 = brb.Fe;
            int themedColor2 = brb.d1(i8) ? getThemedColor(i8) : 0;
            int i9 = brb.Ge;
            int themedColor3 = brb.d1(i9) ? getThemedColor(i9) : 0;
            int i10 = brb.He;
            int themedColor4 = brb.d1(i10) ? getThemedColor(i10) : 0;
            long j = zqbVar.k;
            int i11 = (int) j;
            if (i11 == 0 && j != 0) {
                themedColor2 = 0;
            }
            long j2 = zqbVar.l;
            int i12 = (int) j2;
            if (i12 == 0 && j2 != 0) {
                themedColor3 = 0;
            }
            long j3 = zqbVar.m;
            int i13 = (int) j3;
            if (i13 == 0 && j3 != 0) {
                themedColor4 = 0;
            }
            int i14 = (int) zqbVar.j;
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
            if (i2 == 1 || zqbVar.g == 0) {
                this.x0.i(0);
            } else {
                this.x0.g(0);
            }
            this.w0.y0(0, hm.L(60.0f), null);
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

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        byte b = 1;
        if (i == op7.q3) {
            if (this.L1 == ((Long) objArr[2]).longValue()) {
                this.X1 = (TL_stories.TL_premium_boostsStatus) objArr[0];
                m1(true);
                return;
            }
            return;
        }
        if (i == op7.l4) {
            u99 u99Var = this.p0;
            if (u99Var != null) {
                int childCount = u99Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.p0.getChildAt(i3);
                    if (childAt instanceof xg3) {
                        ((xg3) childAt).k0(0, true);
                    }
                }
                return;
            }
            return;
        }
        if (i == op7.m4) {
            osb osbVar = this.w0;
            if (osbVar != null) {
                osbVar.j1();
                return;
            }
            return;
        }
        if (i == op7.C4) {
            if (this.v0 != null) {
                g1(true);
                return;
            }
            return;
        }
        if (i == op7.i4) {
            Object obj = this.D1;
            if (obj instanceof fzc) {
                fzc fzcVar = (fzc) obj;
                if (fzcVar.a == null) {
                    fzcVar.a = (String) objArr[0];
                    return;
                }
                return;
            }
            return;
        }
        long j = 0;
        if (i != op7.h4) {
            if (i != op7.x5 || this.L1 == 0) {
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
                zqb zqbVar = this.w;
                if (zqbVar != null && (str = zqbVar.o) != null && str.equals(wallPaper.slug)) {
                    this.Y0 = (TLRPC.TL_wallPaper) wallPaper;
                    g1(false);
                    o1();
                } else if (zqbVar == null) {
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
        qtb qtbVar = this.S0;
        if (qtbVar != null) {
            qtbVar.f();
        }
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) arrayList.get(i5);
            if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                j = iu6.r(j, wallPaper2.id);
            }
        }
        TL_account.getWallPapers getwallpapers = new TL_account.getWallPapers();
        getwallpapers.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(getwallpapers, new msb(this, b)), this.classGuid);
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
        itb[] itbVarArr = this.y0;
        itb itbVar = itbVarArr[0];
        itb itbVar2 = itbVarArr[1];
        itbVarArr[0] = itbVar2;
        itbVarArr[1] = itbVar;
        this.v0.removeView(itbVar2);
        this.v0.addView(itbVarArr[0], this.v0.indexOfChild(itbVarArr[1]) + 1);
        itb itbVar3 = itbVarArr[0];
        this.z0 = itbVar3;
        itbVar3.setBackground(itbVarArr[1].getBackground());
        this.z0.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
        r1(false);
        p1();
        itbVarArr[1].setVisibility(0);
        itbVarArr[1].setAlpha(1.0f);
        this.z0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.e2 = ofFloat;
        ofFloat.addUpdateListener(new cf0(this, (byte) 15));
        this.e2.addListener(new xsb(this, (byte) 0));
        this.e2.setInterpolator(r53.f);
        this.e2.setDuration(300L);
        this.e2.start();
        this.z0.getImageReceiver().t1 = (short) 300;
        this.z0.getImageReceiver().Z(ep5.b(tL_wallPaper.document), this.I1, null, null, null, tL_wallPaper.document.size, "jpg", tL_wallPaper, 1);
        this.z0.f();
        this.Y0 = tL_wallPaper;
        this.G1 = this.L0[2].s;
        o1();
    }

    public final void f1(int i, int i2, boolean z) {
        lj7 lj7Var;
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
                kyc[] kycVarArr = this.L0;
                if (i3 >= kycVarArr.length) {
                    break;
                }
                kyc kycVar = kycVarArr[i3];
                if (kycVar != null) {
                    kycVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.e1 != 0) {
            if (this.V0 != null && brb.I.o()) {
                this.V0.setTwoSided(true);
            }
            Drawable background = this.z0.getBackground();
            if (background instanceof lj7) {
                lj7Var = (lj7) background;
            } else {
                lj7Var = new lj7();
                lj7Var.p(this.z0);
                if (this.F1) {
                    lj7Var.m(false);
                }
            }
            lj7 lj7Var2 = lj7Var;
            lj7Var2.n(true, this.b1, this.d1, this.e1, this.f1);
            this.z0.setBackground(lj7Var2);
            this.l1 = lj7Var2.f();
            this.m1 = 754974720;
        } else if (this.d1 != 0) {
            this.z0.setBackground(new GradientDrawable(ye0.c(this.j1), new int[]{this.b1, this.d1}));
            int U0 = hm.U0(hm.w0(this.b1, this.d1), false);
            this.m1 = U0;
            this.l1 = U0;
        } else {
            this.z0.setBackgroundColor(this.b1);
            int U02 = hm.U0(this.b1, false);
            this.m1 = U02;
            this.l1 = U02;
        }
        int i4 = brb.cd;
        boolean d1 = brb.d1(i4);
        tsb tsbVar = this.a;
        if (!d1 || (this.z0.getBackground() instanceof lj7)) {
            tsbVar.k(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        } else if (brb.s0() instanceof lj7) {
            getThemedColor(i4);
            tsbVar.k(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        }
        ImageView imageView = this.H0;
        if (imageView != null) {
            asb.s(imageView, brb.Zc, tsbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.I0;
        if (imageView2 != null) {
            asb.s(imageView2, brb.Zc, tsbVar, PorterDuff.Mode.MULTIPLY);
        }
        itb itbVar = this.z0;
        if (itbVar != null) {
            itbVar.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
            this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
            this.z0.invalidate();
            if (brb.I.o() && (this.z0.getBackground() instanceof lj7)) {
                b01 b01Var = this.V0;
                if (b01Var != null) {
                    b01Var.setTwoSided(true);
                }
                if (this.n1 < 0.0f) {
                    this.z0.getImageReceiver().W(((lj7) this.z0.getBackground()).k);
                }
            } else {
                this.z0.getImageReceiver().W(null);
                b01 b01Var2 = this.V0;
                if (b01Var2 != null) {
                    b01Var2.setTwoSided(false);
                }
            }
            b01 b01Var3 = this.V0;
            if (b01Var3 != null) {
                b01Var3.setProgress(this.n1);
            }
        }
        osb osbVar = this.w0;
        if (osbVar != null) {
            osbVar.j1();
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
        itb itbVar;
        ImageView imageView;
        ImageView imageView2;
        ColorDrawable colorDrawable;
        lj7 lj7Var;
        zqb zqbVar = this.w;
        byte b = 0;
        byte b2 = this.b;
        if (b2 == 0 && zqbVar == null) {
            this.z0.setBackground(brb.r0());
        } else {
            if (b2 == 2) {
                Object obj = this.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
                    TLRPC.PhotoSize w = z ? ad4.w(tL_wallPaper.document.thumbs, 100, false, null, false) : null;
                    BitmapDrawable bitmapDrawable = w instanceof TLRPC.TL_photoStrippedSize ? new BitmapDrawable(dp5.B("b", w.bytes)) : null;
                    itb itbVar2 = this.z0;
                    itbVar2.a.Z(ep5.b(tL_wallPaper.document), this.I1, ep5.c(w, tL_wallPaper.document), "100_100_b", bitmapDrawable, tL_wallPaper.document.size, "jpg", tL_wallPaper, 1);
                    itbVar2.f();
                } else if (obj instanceof ezc) {
                    ezc ezcVar = (ezc) obj;
                    int i4 = ezcVar.f;
                    int i5 = ezcVar.e;
                    int i6 = ezcVar.d;
                    int i7 = ezcVar.c;
                    int i8 = ezcVar.b;
                    this.j1 = i4;
                    f1(i8, 0, false);
                    if (i7 != 0) {
                        f1(i7, 1, false);
                    }
                    f1(i6, 2, false);
                    f1(i5, 3, false);
                    TLRPC.TL_wallPaper tL_wallPaper2 = this.Y0;
                    if (tL_wallPaper2 != null) {
                        itb itbVar3 = this.z0;
                        ep5 b3 = ep5.b(tL_wallPaper2.document);
                        String str = this.I1;
                        TLRPC.TL_wallPaper tL_wallPaper3 = this.Y0;
                        itbVar3.i(1, tL_wallPaper3.document.size, b3, null, tL_wallPaper3, str, null, "jpg");
                    } else if ("d".equals(ezcVar.a)) {
                        Point point = hm.q;
                        this.z0.setImageBitmap(hjb.d(R.raw.default_pattern, Math.min(point.x, point.y), Math.max(point.x, point.y), Build.VERSION.SDK_INT >= 29 ? 1459617792 : lj7.g(i8, i7, i6, i5)));
                    }
                } else if (obj instanceof fzc) {
                    Bitmap bitmap = this.E1;
                    if (bitmap != null) {
                        this.z0.setImageBitmap(bitmap);
                    } else {
                        fzc fzcVar = (fzc) obj;
                        File file = fzcVar.e;
                        if (file != null) {
                            this.z0.p(file.getAbsolutePath(), this.I1, null);
                        } else {
                            File file2 = fzcVar.d;
                            if (file2 != null) {
                                this.z0.p(file2.getAbsolutePath(), this.I1, null);
                            } else if ("t".equals(fzcVar.a)) {
                                this.z0.setImageDrawable(brb.X0(false));
                            } else {
                                int i9 = fzcVar.b;
                                if (i9 != 0) {
                                    this.z0.setImageResource(i9);
                                }
                            }
                        }
                    }
                } else if (obj instanceof pq6) {
                    pq6 pq6Var = (pq6) obj;
                    TLRPC.Photo photo = pq6Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize w2 = ad4.w(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize w3 = ad4.w(pq6Var.K.sizes, this.J1, true, null, false);
                        TLRPC.PhotoSize photoSize = w3 != w2 ? w3 : null;
                        this.z0.i(1, photoSize != null ? photoSize.size : 0, ep5.i(photoSize, pq6Var.K), ep5.i(w2, pq6Var.K), pq6Var, this.I1, "100_100_b", "jpg");
                    } else {
                        itb itbVar4 = this.z0;
                        String str2 = pq6Var.C;
                        String str3 = this.I1;
                        String str4 = pq6Var.D;
                        itbVar4.getClass();
                        itbVar4.m(ep5.g(str2), str3, ep5.g(str4), "100_100_b", null, null, 0, null);
                    }
                }
            } else if (zqbVar == null) {
                this.z0.setBackground(brb.r0());
            } else {
                ue0 ue0Var = this.w1;
                if (ue0Var != null) {
                    ue0Var.dispose();
                    this.w1 = null;
                }
                int C0 = brb.C0(brb.Ee);
                int i10 = (int) zqbVar.j;
                int i11 = i10 != 0 ? i10 : C0;
                int C02 = brb.C0(brb.Fe);
                long j = zqbVar.k;
                int i12 = (int) j;
                if (i12 != 0) {
                    C02 = i12;
                } else if (j != 0) {
                    C02 = 0;
                }
                int C03 = brb.C0(brb.Ge);
                long j2 = zqbVar.l;
                int i13 = (int) j2;
                if (i13 != 0) {
                    C03 = i13;
                } else if (j2 != 0) {
                    C03 = 0;
                }
                int C04 = brb.C0(brb.He);
                long j3 = zqbVar.m;
                int i14 = (int) j3;
                if (i14 != 0) {
                    C04 = i14;
                } else if (j3 != 0) {
                    i = 0;
                    if (!TextUtils.isEmpty(zqbVar.o) || brb.a1()) {
                        i2 = C02;
                        i3 = C03;
                        s0 = brb.s0();
                        if (s0 != null) {
                            if (s0 instanceof lj7) {
                                ((lj7) s0).p(this.z0);
                            }
                            this.z0.setBackground(s0);
                        }
                    } else {
                        if (C03 != 0) {
                            Drawable background = this.z0.getBackground();
                            if (background instanceof lj7) {
                                lj7Var = (lj7) background;
                            } else {
                                lj7Var = new lj7();
                                lj7Var.p(this.z0);
                                if (this.F1) {
                                    lj7Var.m(false);
                                }
                            }
                            lj7 lj7Var2 = lj7Var;
                            i2 = C02;
                            i3 = C03;
                            lj7Var2.n(true, i11, i2, i3, i);
                            colorDrawable = lj7Var2;
                        } else {
                            i2 = C02;
                            i3 = C03;
                            if (i2 != 0) {
                                ye0 ye0Var = new ye0(ye0.c(zqbVar.n), new int[]{i11, i2});
                                this.w1 = ye0Var.f(rk6.A(3), new btb(this, b), 100L);
                                colorDrawable = ye0Var;
                            } else {
                                colorDrawable = new ColorDrawable(i11);
                            }
                        }
                        this.z0.setBackground(colorDrawable);
                        TLRPC.TL_wallPaper tL_wallPaper4 = this.Y0;
                        if (tL_wallPaper4 != null) {
                            itb itbVar5 = this.z0;
                            ep5 b4 = ep5.b(tL_wallPaper4.document);
                            String str5 = this.I1;
                            TLRPC.TL_wallPaper tL_wallPaper5 = this.Y0;
                            itbVar5.i(1, tL_wallPaper5.document.size, b4, null, tL_wallPaper5, str5, null, "jpg");
                        }
                    }
                    if (i2 != 0) {
                        int U0 = hm.U0(i11, false);
                        this.m1 = U0;
                        this.l1 = U0;
                    } else if (i3 != 0) {
                        this.l1 = lj7.g(i11, i2, i3, i);
                        this.m1 = 754974720;
                    } else {
                        int U02 = hm.U0(hm.w0(i11, i2), false);
                        this.m1 = U02;
                        this.l1 = U02;
                    }
                    itbVar = this.z0;
                    if (itbVar != null) {
                        itbVar.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
                        this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
                        this.z0.invalidate();
                        if (brb.I.o() && (this.z0.getBackground() instanceof lj7)) {
                            b01 b01Var = this.V0;
                            if (b01Var != null) {
                                b01Var.setTwoSided(true);
                            }
                            if (this.n1 < 0.0f) {
                                this.z0.getImageReceiver().W(((lj7) this.z0.getBackground()).k);
                            }
                        } else {
                            this.z0.getImageReceiver().W(null);
                            b01 b01Var2 = this.V0;
                            if (b01Var2 != null) {
                                b01Var2.setTwoSided(false);
                            }
                        }
                        b01 b01Var3 = this.V0;
                        if (b01Var3 != null) {
                            b01Var3.setProgress(this.n1);
                        }
                    }
                    if (this.L0 != null) {
                        int i15 = 0;
                        while (true) {
                            kyc[] kycVarArr = this.L0;
                            if (i15 >= kycVarArr.length) {
                                break;
                            }
                            kycVarArr[i15].b(0, i11);
                            this.L0[i15].b(1, i2);
                            this.L0[i15].b(2, i3);
                            this.L0[i15].b(3, i);
                            i15++;
                        }
                    }
                    imageView = this.H0;
                    tsb tsbVar = this.a;
                    if (imageView != null) {
                        asb.s(imageView, brb.Zc, tsbVar, PorterDuff.Mode.MULTIPLY);
                    }
                    imageView2 = this.I0;
                    if (imageView2 != null) {
                        asb.s(imageView2, brb.Zc, tsbVar, PorterDuff.Mode.MULTIPLY);
                    }
                    X0();
                }
                i = C04;
                if (TextUtils.isEmpty(zqbVar.o)) {
                }
                i2 = C02;
                i3 = C03;
                s0 = brb.s0();
                if (s0 != null) {
                }
                if (i2 != 0) {
                }
                itbVar = this.z0;
                if (itbVar != null) {
                }
                if (this.L0 != null) {
                }
                imageView = this.H0;
                tsb tsbVar2 = this.a;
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
    public final wqb getResourceProvider() {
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

    public final void i1(dm1 dm1Var) {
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
        float y = dm1Var.getY() - ((-this.z0.K) + 0.0f);
        int measuredHeight = this.z0.getMeasuredHeight();
        float f2 = this.O1 ? this.p1 * this.q1 : 0.0f;
        dm1Var.x0 = true;
        dm1Var.w0 = measuredHeight;
        dm1Var.u0 = y;
        dm1Var.v0 = f;
        dm1Var.h2 = f2;
        dm1Var.i2.setColor(co2.p(-16777216, (int) (f2 * 255.0f)));
        dm1Var.invalidate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.b != 2) {
            return false;
        }
        if (!this.c2 || motionEvent == null) {
            return true;
        }
        return motionEvent.getY() <= ((float) (a.getCurrentActionBarHeight() + hm.m));
    }

    public final void j1() {
        if (this.v0 == null || this.M0 == null || this.w.g == 0) {
            return;
        }
        SharedPreferences f1 = ye7.f1();
        if (f1.getBoolean("bganimationhint", false)) {
            return;
        }
        if (this.C0 == null) {
            fi5 fi5Var = new fi5(getParentActivity(), 8);
            this.C0 = fi5Var;
            fi5Var.setShowingDuration(5000L);
            this.C0.setAlpha(0.0f);
            this.C0.setVisibility(4);
            this.C0.setText(nd6.M0(2131753712, null));
            this.C0.setExtraTranslationY(hm.L(6.0f));
            this.m0.addView(this.C0, dve.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        hm.d3(new wbb((Object) this, (Object) f1, (byte) 9), 500L);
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
                    this.T0.g1(indexOf, (this.R0.getMeasuredWidth() - hm.L(124.0f)) / 2);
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
            b01 b01Var = this.V0;
            if (!b01Var.N) {
                float f = this.n1;
                if (f < 0.0f) {
                    float f2 = -f;
                    this.n1 = f2;
                    b01Var.setProgress(f2);
                }
            }
        }
        FrameLayout[] frameLayoutArr = this.N0;
        if (!z2) {
            char c = i == 0 ? (char) 1 : (char) 0;
            if (z) {
                frameLayoutArr[i].setVisibility(0);
                if (b == 1) {
                    this.w0.setTranslationY(i == 1 ? -hm.L(21.0f) : 0.0f);
                    this.L0[2].setAlpha(z3 ? 1.0f : 0.0f);
                    this.L0[0].setAlpha(z3 ? 0.0f : 1.0f);
                    if (i == 1) {
                        frameLayoutArr[i].setAlpha(1.0f);
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        frameLayoutArr[c].setAlpha(0.0f);
                    }
                    hm.t1(this.X.F[1]);
                } else if (b == 2) {
                    this.w0.setTranslationY(hm.L((this.C1 == null ? 0 : 58) + 72) + (-hm.L(i == 0 ? 343.0f : 316.0f)) + (W0() ? hm.n : 0));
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
                    hm.t1(this.X.F[1]);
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
                arrayList2.add(ObjectAnimator.ofFloat(this.w0, (Property<osb, Float>) View.TRANSLATION_Y, i == 1 ? -hm.L(21.0f) : 0.0f));
                kyc kycVar = this.L0[2];
                Property property = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(kycVar, (Property<kyc, Float>) property, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.L0[0], (Property<kyc, Float>) property, z3 ? 0.0f : 1.0f));
                if (i == 1) {
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property, 0.0f, 1.0f));
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i5], (Property<FrameLayout, Float>) property, 0.0f));
                }
                hm.t1(this.X.F[1]);
            } else if (b == 2) {
                osb osbVar = this.w0;
                Property property2 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(osbVar, (Property<osb, Float>) property2, hm.L((this.C1 == null ? 0 : 58) + 72) + (-frameLayoutArr[i].getMeasuredHeight()) + (W0() ? hm.n : 0)));
                kyc kycVar2 = this.L0[2];
                Property property3 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(kycVar2, (Property<kyc, Float>) property3, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.L0[0], (Property<kyc, Float>) property3, z3 ? 0.0f : 1.0f));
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
                hm.t1(this.X.F[1]);
            }
        } else {
            osb osbVar2 = this.w0;
            Property property4 = View.TRANSLATION_Y;
            arrayList2.add(ObjectAnimator.ofFloat(osbVar2, (Property<osb, Float>) property4, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property4, r6.getMeasuredHeight()));
            kyc kycVar3 = this.L0[0];
            Property property5 = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(kycVar3, (Property<kyc, Float>) property5, 1.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.L0[2], (Property<kyc, Float>) property5, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.z0, (Property<itb, Float>) property5, 1.0f));
        }
        this.t1.playTogether(arrayList2);
        this.t1.addListener(new atb(this, z, i5, i, z3));
        this.t1.setInterpolator(r53.g);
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
        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + hm.n;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        gi1 gi1Var = new gi1(this, getParentActivity(), canvas, (this.Q1.getMeasuredWidth() / 2.0f) + f, (this.Q1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 2);
        this.j2 = gi1Var;
        gi1Var.setOnTouchListener(new a12((byte) 28));
        this.k2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.l2 = ofFloat;
        ofFloat.addUpdateListener(new hi1(this, (byte) 3));
        this.l2.addListener(new xsb(this, (byte) 4));
        this.l2.setDuration(400L);
        this.l2.setInterpolator(mu3.e);
        this.l2.start();
        frameLayout.addView(this.j2, new ViewGroup.LayoutParams(-1, -1));
        hm.c3(new gsb(this, (byte) 2));
    }

    public final void m1(boolean z) {
        long j = this.L1;
        if (j > 0) {
            this.B1.c(nd6.M0(2131754173, null));
            return;
        }
        if (j >= 0) {
            this.B1.c(nd6.M0(2131754175, null));
            return;
        }
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-this.L1));
        jtb jtbVar = this.B1;
        byte b = 1;
        if (N0 == null) {
            jtbVar.c(nd6.a0(null, null, 2131754174, nd6.M0(2131754900, null).toLowerCase()));
            return;
        }
        jtbVar.c(nd6.a0(null, null, 2131754174, N0.title));
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X1;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < T0()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
            do2 do2Var = this.s1;
            if (do2Var == null) {
                do2Var = new do2(R.drawable.mini_switch_lock, 0);
                this.s1 = do2Var;
                do2Var.n = 1;
            }
            spannableStringBuilder.setSpan(do2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) nd6.G(T0(), "ReactionLevelRequiredBtn", new Object[0]));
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
        getMessagesController().H0().a(this.L1, new jsb(this, b));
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
            String r = ad4.r(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(r)) {
                return;
            }
            ad4.G(this.currentAccount);
            File J = ad4.J(tL_wallPaper.document, null, true, true);
            j = tL_wallPaper.document.size;
            str = r;
            file = J;
        } else {
            if (!(obj instanceof pq6)) {
                return;
            }
            pq6 pq6Var = (pq6) obj;
            TLRPC.Photo photo = pq6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize w = ad4.w(photo.sizes, this.J1, true, null, false);
                ad4.G(this.currentAccount);
                file = ad4.J(w, null, true, true);
                str = ad4.r(null, w);
                i = w.size;
            } else {
                file = dp5.w(pq6Var.C);
                str = file.getName();
                i = pq6Var.G;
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
                    this.u0.setSubtitle(hm.i0(j, false, false));
                }
            }
        } else {
            sr3.q(i2).a(str, null, this);
            if (b == 2 && this.L1 == 0) {
                this.u0.setSubtitle(nd6.M0(2131748500, null));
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
        jtb jtbVar = this.B1;
        if (jtbVar != null) {
            jtbVar.setAlpha(exists ? 1.0f : 0.5f);
        }
        jtb jtbVar2 = this.C1;
        if (jtbVar2 != null) {
            jtbVar2.setAlpha(exists ? 1.0f : 0.5f);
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
        qm5 qm5Var = this.parentLayout;
        if (qm5Var == null || qm5Var.getBottomSheet() == null) {
            return;
        }
        this.parentLayout.getBottomSheet().K(getThemedColor(brb.h5));
        if (this.b != 2 || this.L1 == 0) {
            return;
        }
        this.parentLayout.getBottomSheet().y0(-16777216);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        op7.f(this.currentAccount).b(this, op7.q3);
        op7.e().b(this, op7.l4);
        op7.e().b(this, op7.m4);
        getNotificationCenter().b(this, op7.x5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            op7.e().b(this, op7.C4);
        }
        if (b == 2 || b == 1) {
            brb.N = true;
        }
        if (b == 0 && this.w == null) {
            this.G1 = brb.h0;
        } else {
            Point point = hm.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / hm.p));
            sb.append("_");
            this.I1 = mk9.l(sb, (int) (max / hm.p), "_f");
            this.J1 = Math.max(point.x, point.y);
            op7.e().b(this, op7.i4);
            op7.e().b(this, op7.h4);
            this.v1 = sr3.q(this.currentAccount).k();
            if (this.W0 == null) {
                this.W0 = new ArrayList();
                nh7.a0(this.currentAccount).o0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        op7.f(this.currentAccount).n(this, op7.q3);
        op7.e().n(this, op7.l4);
        op7.e().n(this, op7.m4);
        getNotificationCenter().n(this, op7.x5);
        vsb vsbVar = this.m0;
        if (vsbVar != null && this.S != null) {
            vsbVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.S);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.r1 == null) {
            hm.c3(new jva((byte) 8));
        }
        int i = op7.C4;
        if (b == 2) {
            Bitmap bitmap = this.y1;
            if (bitmap != null) {
                bitmap.recycle();
                this.y1 = null;
            }
            this.a.k(null, null, null);
            op7.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            op7.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            op7.e().n(this, op7.i4);
            op7.e().n(this, op7.h4);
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
        brb.b = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        s30 s30Var = this.q0;
        if (s30Var != null) {
            s30Var.f();
        }
        otb otbVar = this.x0;
        if (otbVar != null) {
            otbVar.f();
        }
        if (this.G1) {
            this.x1.b(true);
        }
        brb.b = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            S0();
            try {
                hlc hlcVar = this.l0;
                if (hlcVar != null) {
                    hm.w3(hlcVar, getThemedColor(brb.s8));
                }
                b01 b01Var = this.V0;
                if (b01Var != null) {
                    b01Var.setOuterColor(getThemedColor(brb.Mj));
                    this.V0.invalidate();
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (z || this.b != 2) {
            return;
        }
        this.a.k(null, null, null);
        op7.e().k(op7.C4, new Object[0]);
    }

    public final void p1() {
        this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
        this.z0.invalidate();
        this.R0.j1();
        if (this.n1 >= 0.0f) {
            this.z0.getImageReceiver().W(null);
        } else {
            if (Build.VERSION.SDK_INT >= 29) {
                this.z0.getImageReceiver().P(null);
            }
            if (this.z0.getBackground() instanceof lj7) {
                this.z0.getImageReceiver().W(((lj7) this.z0.getBackground()).k);
            }
        }
        this.a.k(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        X0();
    }

    public final void q1() {
        byte b = this.b;
        if (b == 1 || b == 2) {
            if (this.Y0 == null && (this.D1 instanceof ezc)) {
                this.L0[2].a(false, true);
            }
            this.L0[this.Y0 != null ? (char) 2 : (char) 0].setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            kyc kycVar = this.L0[2];
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(kycVar, (Property<kyc, Float>) property, this.Y0 != null ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.L0[0], (Property<kyc, Float>) property, this.Y0 != null ? 0.0f : 1.0f));
            animatorSet.addListener(new ysb(this));
            animatorSet.setInterpolator(r53.g);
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
        int L = (hm.L(9.0f) + layoutParams.width) / 2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.L0[0], (Property<kyc, Float>) View.ALPHA, this.Y0 == null ? 0.0f : 1.0f));
        kyc kycVar2 = this.L0[0];
        Property property2 = View.TRANSLATION_X;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(kycVar2, (Property<kyc, Float>) property2, this.Y0 != null ? 0.0f : L));
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.L0[1], (Property<kyc, Float>) property2, this.Y0 == null ? -L : 0.0f));
        animatorSet2.setInterpolator(r53.g);
        animatorSet2.setDuration(200L);
        animatorSet2.addListener(new zsb(this));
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
        rsb rsbVar;
        boolean z2;
        int i3;
        BlendMode blendMode;
        int i4 = Build.VERSION.SDK_INT;
        byte b2 = this.b;
        zqb zqbVar = this.w;
        if (i4 >= 29) {
            if (b2 == 0) {
                i3 = zqbVar != null ? (int) zqbVar.l : getThemedColor(brb.Ge);
            } else if (b2 == 1) {
                i3 = brb.C0(brb.Ge);
                long j = zqbVar.l;
                int i5 = (int) j;
                if (i5 != 0) {
                    i3 = i5;
                }
            } else {
                if (this.D1 instanceof ezc) {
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
                    int C0 = brb.C0(brb.Fe);
                    long j2 = zqbVar.k;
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
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.F0, (Property<rsb, Float>) View.ALPHA, z2 ? 1.0f : 0.0f);
                    c = 4;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.F0, (Property<rsb, Float>) View.SCALE_X, z2 ? 1.0f : 0.0f);
                    f = 1.0f;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.F0, (Property<rsb, Float>) View.SCALE_Y, z2 ? 1.0f : 0.0f);
                    kyc kycVar = this.L0[0];
                    Property property = View.TRANSLATION_X;
                    b = 3;
                    i2 = 5;
                    i = 0;
                    animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(kycVar, (Property<kyc, Float>) property, z2 ? hm.L(34.0f) : 0.0f), ObjectAnimator.ofFloat(this.L0[1], (Property<kyc, Float>) property, z2 ? -hm.L(34.0f) : 0.0f), ObjectAnimator.ofFloat(this.L0[2], (Property<kyc, Float>) property, z2 ? hm.L(34.0f) : 0.0f));
                    this.J0.setDuration(180L);
                    this.J0.addListener(new xsb(this, b3));
                    this.J0.setInterpolator(r53.g);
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
                    this.L0[0].setTranslationX(z2 ? hm.L(34.0f) : 0.0f);
                    this.L0[1].setTranslationX(z2 ? -hm.L(34.0f) : 0.0f);
                    this.L0[2].setTranslationX(z2 ? hm.L(34.0f) : 0.0f);
                }
                rsbVar = this.G0;
                if (rsbVar == null) {
                    int i7 = rsbVar.getTag() != null ? 1 : i;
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
                            this.M0[0].setTranslationX(-hm.L(34.0f));
                            this.M0[1].setTranslationX(hm.L(34.0f));
                            return;
                        }
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.K0 = animatorSet4;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.G0, (Property<rsb, Float>) View.ALPHA, f);
                        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.G0, (Property<rsb, Float>) View.SCALE_X, f);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.G0, (Property<rsb, Float>) View.SCALE_Y, f);
                        kyc kycVar2 = this.M0[0];
                        Property property2 = View.TRANSLATION_X;
                        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(kycVar2, (Property<kyc, Float>) property2, -hm.L(34.0f));
                        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.M0[1], (Property<kyc, Float>) property2, hm.L(34.0f));
                        Animator[] animatorArr = new Animator[i2];
                        animatorArr[0] = ofFloat4;
                        animatorArr[1] = ofFloat5;
                        animatorArr[2] = ofFloat6;
                        animatorArr[b] = ofFloat7;
                        animatorArr[c] = ofFloat8;
                        animatorSet4.playTogether(animatorArr);
                        this.K0.setDuration(180L);
                        this.K0.addListener(new xsb(this, b));
                        this.K0.setInterpolator(r53.g);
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
        rsbVar = this.G0;
        if (rsbVar == null) {
        }
    }

    public final void s1() {
        int childCount = this.R0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.R0.getChildAt(i);
            if (childAt instanceof z38) {
                ((z38) childAt).w(true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(wqb wqbVar) {
        this.a.a = wqbVar;
    }

    @Override // qr3
    public final void h(long j, long j2) {
    }

    @Override // qr3
    public final void l(long j, long j2) {
    }

    public stb(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new tsb(this);
        this.d = true;
        this.n = 1;
        nqb nqbVar = new nqb(this, 0, false);
        this.T = nqbVar;
        nqb nqbVar2 = new nqb(this, 0, true);
        this.U = nqbVar2;
        nqb nqbVar3 = new nqb(this, 1, false);
        this.V = nqbVar3;
        nqb nqbVar4 = new nqb(this, 1, true);
        this.W = nqbVar4;
        this.Z = -1;
        this.a0 = new gsb(this, (byte) 0);
        this.y0 = new itb[2];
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
        this.U1 = new jw4(getParentActivity(), new ha9((Object) this, (byte) 16));
        this.V1 = false;
        this.W1 = false;
        this.b = (byte) 2;
        this.D1 = obj;
        this.E1 = bitmap;
        this.F1 = z;
        if (obj instanceof ezc) {
            ezc ezcVar = (ezc) obj;
            this.G1 = ezcVar.i;
            TLRPC.TL_wallPaper tL_wallPaper = ezcVar.g;
            this.Y0 = tL_wallPaper;
            if (tL_wallPaper != null) {
                float f = ezcVar.h;
                this.n1 = f;
                if (f < 0.0f && !brb.I.o()) {
                    this.n1 *= -1.0f;
                }
            }
        }
        nqbVar.v = true;
        nqbVar3.v = true;
        nqbVar2.v = true;
        nqbVar4.v = true;
    }

    public stb(arb arbVar) {
        this(arbVar, false, 0, false, false);
    }
}
