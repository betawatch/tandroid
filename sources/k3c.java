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
import org.telegram.tlgen.TLMethod_account_getWallPaper;
import org.telegram.tlgen.TLMethod_account_getWallPapers;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.p;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class k3c extends e implements mt3, tw7 {
    public FrameLayout A0;
    public float A1;
    public FrameLayout B0;
    public b3c B1;
    public jn5 C0;
    public b3c C1;
    public AnimatorSet D0;
    public Object D1;
    public final int E;
    public h2c E0;
    public Bitmap E1;
    public final int F;
    public j2c F0;
    public boolean F1;
    public final int G;
    public j2c G0;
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
    public j3c K1;
    public final long L;
    public n9d[] L0;
    public long L1;
    public final long M;
    public n9d[] M0;
    public boolean M1;
    public final long N;
    public final FrameLayout[] N0;
    public boolean N1;
    public final float O;
    public final TextView[] O0;
    public boolean O1;
    public final String P;
    public final TextView[] P0;
    public cd9 P1;
    public final int Q;
    public final FrameLayout[] Q0;
    public t7 Q1;
    public long R;
    public f1c R0;
    public ValueAnimator R1;
    public ab5 S;
    public i3c S0;
    public sj8 S1;
    public final c0c T;
    public cc6 T0;
    public i2c T1;
    public final c0c U;
    public jm5 U0;
    public final oz4 U1;
    public final c0c V;
    public h01 V0;
    public boolean V1;
    public final c0c W;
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
    public final l2c a;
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
    public x62 e;
    public TextView e0;
    public int e1;
    public ValueAnimator e2;
    public t7 f;
    public TextView f0;
    public int f1;
    public boolean f2;
    public final o0c g0;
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
    public pi1 j2;
    public ArrayList k0;
    public int k1;
    public float k2;
    public yvc l0;
    public int l1;
    public ValueAnimator l2;
    public n2c m0;
    public int m1;
    public int n;
    public UndoView n0;
    public float n1;
    public FrameLayout o0;
    public float o1;
    public bi9 p0;
    public float p1;
    public o82 q0;
    public float q1;
    public Drawable r;
    public wt4 r0;
    public c3c r1;
    public int s;
    public fc7 s0;
    public gp2 s1;
    public boolean t0;
    public AnimatorSet t1;
    public a u0;
    public final PorterDuff.Mode u1;
    public m7 v0;
    public int v1;
    public final n0c w;
    public f2c w0;
    public df0 w1;
    public boolean x;
    public g3c x0;
    public aad x1;
    public final int y;
    public final a3c[] y0;
    public Bitmap y1;
    public a3c z0;
    public Bitmap z1;

    /* JADX WARN: Multi-variable type inference failed */
    public k3c(o0c o0cVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        n0c i2;
        this.a = new l2c(this);
        this.d = true;
        this.n = 1;
        c0c c0cVar = new c0c(this, 0, false);
        this.T = c0cVar;
        c0c c0cVar2 = new c0c(this, 0, true);
        this.U = c0cVar2;
        c0c c0cVar3 = new c0c(this, 1, false);
        this.V = c0cVar3;
        c0c c0cVar4 = new c0c(this, 1, true);
        this.W = c0cVar4;
        this.Z = -1;
        this.a0 = new x1c(this, (byte) 0);
        this.y0 = new a3c[2];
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
        this.U1 = new oz4(getParentActivity(), new oq9((Object) this, (byte) 11));
        this.V1 = false;
        this.W1 = false;
        this.b = i;
        this.h0 = z3;
        this.g0 = o0cVar;
        this.j0 = z;
        this.i0 = z2;
        if (i == 1) {
            i2 = o0cVar.i(!z2);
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
            i2 = o0cVar.i(false);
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
            p0c.M = p0c.B0();
            p0c.O = true;
            p0c.P = true;
            p0c.q(o0cVar, false, false);
        }
        xw7.e().k(xw7.C4, new Object[0]);
        c0cVar.v = true;
        c0cVar3.v = true;
        c0cVar2.v = true;
        c0cVar4.v = true;
    }

    @Override // mt3
    public final void C(boolean z) {
        p1();
    }

    @Override // mt3
    public final void N(String str) {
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
        a3c a3cVar = this.z0;
        byte b = 1;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(a3cVar, (Property<a3c, Float>) View.SCALE_X, this.A1), ObjectAnimator.ofFloat(this.z0, (Property<a3c, Float>) View.SCALE_Y, this.A1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(a3cVar, (Property<a3c, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.z0, (Property<a3c, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.z0, (Property<a3c, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.z0, (Property<a3c, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.D0.setInterpolator(a73.g);
        this.D0.addListener(new p2c(this, b));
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
        TLRPC.UserFull a2;
        byte b = 2;
        if (this.L1 < 0) {
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X1;
            if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < U0()) {
                getMessagesController().G0().b(this.L1, this.X1, new a2c(this, b));
                return;
            } else if (this.X1 == null) {
                return;
            }
        }
        if (!getUserConfig().p() && z) {
            showDialog(new lv8((e) this, 22, true));
            return;
        }
        o0c o0cVar = p0c.I;
        String h = o0cVar.h(null, this.H1);
        int i8 = 0;
        String h2 = this.H1 ? o0cVar.h(null, false) : h;
        File e = o9d.e(h);
        Object obj3 = this.D1;
        if (obj3 instanceof TLRPC.TL_wallPaper) {
            Bitmap bitmap = this.z1;
            if (bitmap != null) {
                try {
                    o9d.c(bitmap, Bitmap.CompressFormat.JPEG, e);
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
            } else {
                ImageReceiver imageReceiver = this.z0.getImageReceiver();
                if (imageReceiver.D() || imageReceiver.n0 != null) {
                    try {
                        o9d.c(imageReceiver.m(), Bitmap.CompressFormat.JPEG, e);
                    } catch (Exception e3) {
                        zf4.g(e3, true);
                    }
                }
                z2 = false;
                if (!z2) {
                    TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) this.D1;
                    uf4.I(this.currentAccount);
                    try {
                        z2 = o9d.a(uf4.M(tL_wallPaper3.document, null, true, true), e);
                    } catch (Exception e4) {
                        zf4.g(e4, true);
                        z2 = false;
                    }
                }
                j = 0;
            }
            z2 = true;
            if (!z2) {
            }
            j = 0;
        } else if (obj3 instanceof kad) {
            TLRPC.TL_wallPaper tL_wallPaper4 = this.Y0;
            if (tL_wallPaper4 == null || tL_wallPaper4.document == null) {
                j = 0;
            } else {
                try {
                    uf4.I(this.currentAccount);
                    j = 0;
                    try {
                        w9d.e(mp5.c(u9d.b(this.Y0)), new ekb(uf4.M(this.Y0.document, null, true, true), (byte) 4));
                    } catch (Throwable th) {
                        th = th;
                        zf4.g(th, true);
                        z2 = true;
                        z3 = false;
                        i = 4;
                        if (this.H1) {
                        }
                        obj = this.D1;
                        int i9 = 45;
                        if (obj instanceof TLRPC.TL_wallPaper) {
                        }
                        j0c j0cVar = new j0c();
                        j0cVar.a = h2;
                        j0cVar.b = h;
                        j0cVar.c = str;
                        j0cVar.i = this.H1;
                        j0cVar.j = this.G1;
                        j0cVar.d = i8;
                        j0cVar.e = i4;
                        j0cVar.f = i3;
                        j0cVar.g = i5;
                        j0cVar.h = i2;
                        if (this.O1) {
                        }
                        j0cVar.k = this.n1;
                        obj2 = this.D1;
                        if (obj2 instanceof kad) {
                        }
                        j2 = this.L1;
                        j0cVar.n = j2;
                        if (j2 != j) {
                        }
                        j0cVar.o = z;
                        pk7.u1(this.currentAccount).O4(file2, j0cVar, str == null && this.L1 == j, 0L);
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
            if (obj3 instanceof lad) {
                lad ladVar = (lad) obj3;
                if (ladVar.b != 0 || "t".equals(ladVar.a)) {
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
                            File file3 = ladVar.e;
                            file = file3 != null ? file3 : ladVar.d;
                        } else {
                            Bitmap createBitmap = Bitmap.createBitmap((int) this.b2, this.E1.getHeight(), Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(createBitmap);
                            i = 4;
                            canvas.translate(-((this.Z1 / this.Y1) * (this.E1.getWidth() - createBitmap.getWidth())), 0.0f);
                            canvas.drawBitmap(this.E1, 0.0f, 0.0f, (Paint) null);
                            File file4 = new File(uf4.B(4), Utilities.b.nextInt() + ".jpg");
                            ladVar.d = file4;
                            o9d.c(createBitmap, Bitmap.CompressFormat.JPEG, file4);
                            createBitmap.recycle();
                            file = ladVar.d;
                        }
                        z3 = file.equals(e);
                        if (z3) {
                            z2 = true;
                        } else {
                            try {
                                z2 = o9d.a(file, e);
                            } catch (Exception e6) {
                                e = e6;
                                zf4.g(e, true);
                                z2 = false;
                                if (this.H1) {
                                }
                                obj = this.D1;
                                int i92 = 45;
                                if (obj instanceof TLRPC.TL_wallPaper) {
                                }
                                j0c j0cVar2 = new j0c();
                                j0cVar2.a = h2;
                                j0cVar2.b = h;
                                j0cVar2.c = str;
                                j0cVar2.i = this.H1;
                                j0cVar2.j = this.G1;
                                j0cVar2.d = i8;
                                j0cVar2.e = i4;
                                j0cVar2.f = i3;
                                j0cVar2.g = i5;
                                j0cVar2.h = i2;
                                if (this.O1) {
                                }
                                j0cVar2.k = this.n1;
                                obj2 = this.D1;
                                if (obj2 instanceof kad) {
                                }
                                j2 = this.L1;
                                j0cVar2.n = j2;
                                if (j2 != j) {
                                }
                                j0cVar2.o = z;
                                pk7.u1(this.currentAccount).O4(file2, j0cVar2, str == null && this.L1 == j, 0L);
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
                        zf4.g(e, true);
                        z2 = false;
                        if (this.H1) {
                        }
                        obj = this.D1;
                        int i922 = 45;
                        if (obj instanceof TLRPC.TL_wallPaper) {
                        }
                        j0c j0cVar22 = new j0c();
                        j0cVar22.a = h2;
                        j0cVar22.b = h;
                        j0cVar22.c = str;
                        j0cVar22.i = this.H1;
                        j0cVar22.j = this.G1;
                        j0cVar22.d = i8;
                        j0cVar22.e = i4;
                        j0cVar22.f = i3;
                        j0cVar22.g = i5;
                        j0cVar22.h = i2;
                        if (this.O1) {
                        }
                        j0cVar22.k = this.n1;
                        obj2 = this.D1;
                        if (obj2 instanceof kad) {
                        }
                        j2 = this.L1;
                        j0cVar22.n = j2;
                        if (j2 != j) {
                        }
                        j0cVar22.o = z;
                        pk7.u1(this.currentAccount).O4(file2, j0cVar22, str == null && this.L1 == j, 0L);
                        if (z5) {
                        }
                        z7 = z6;
                        if (z7) {
                        }
                    }
                }
            } else {
                i = 4;
                if (obj3 instanceof bw6) {
                    bw6 bw6Var = (bw6) obj3;
                    TLRPC.Photo photo = bw6Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize y = uf4.y(photo.sizes, this.J1, true, null, false);
                        uf4.I(this.currentAccount);
                        w = uf4.M(y, null, true, true);
                    } else {
                        w = fu5.w(bw6Var.C);
                    }
                    try {
                        z2 = o9d.a(w, e);
                    } catch (Exception e8) {
                        zf4.g(e8, true);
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
                    o9d.c(this.y1, Bitmap.CompressFormat.JPEG, o9d.e(h2));
                    z2 = true;
                } catch (Throwable th3) {
                    zf4.g(th3, true);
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
            } else if (obj instanceof kad) {
                if ("d".equals(((kad) obj).a)) {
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
                if (obj instanceof lad) {
                    lad ladVar2 = (lad) obj;
                    String str5 = ladVar2.a;
                    z4 = z3;
                    file2 = ladVar2.d;
                    str = str5;
                    i2 = 45;
                    tL_wallPaper = null;
                } else {
                    if (obj instanceof bw6) {
                        bw6 bw6Var2 = (bw6) obj;
                        TLRPC.Photo photo2 = bw6Var2.K;
                        if (photo2 != null) {
                            tL_wallPaper2 = null;
                            TLRPC.PhotoSize y2 = uf4.y(photo2.sizes, this.J1, true, null, false);
                            uf4.I(this.currentAccount);
                            w2 = uf4.M(y2, null, true, true);
                        } else {
                            tL_wallPaper2 = null;
                            w2 = fu5.w(bw6Var2.C);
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
            j0c j0cVar222 = new j0c();
            j0cVar222.a = h2;
            j0cVar222.b = h;
            j0cVar222.c = str;
            j0cVar222.i = this.H1;
            j0cVar222.j = this.G1;
            j0cVar222.d = i8;
            j0cVar222.e = i4;
            j0cVar222.f = i3;
            j0cVar222.g = i5;
            j0cVar222.h = i2;
            if (this.O1) {
                float f3 = this.p1;
                if (f3 >= f) {
                    j0cVar222.k = f3;
                    obj2 = this.D1;
                    if (obj2 instanceof kad) {
                        kad kadVar = (kad) obj2;
                        String str6 = ("c".equals(str) || "t".equals(str) || "d".equals(str)) ? null : str;
                        float f4 = kadVar.h;
                        if (f4 < f && !p0c.I.o()) {
                            f4 *= -1.0f;
                        }
                        if (kadVar.k != null && kadVar.b == i8 && kadVar.c == i4 && kadVar.d == i3 && kadVar.e == i5 && TextUtils.equals(kadVar.a, str6) && kadVar.f == i2 && (this.Y0 == null || Math.abs(f4 - this.n1) < 0.001f)) {
                            TLRPC.WallPaper wallPaper = kadVar.k;
                            j0cVar222.l = wallPaper.id;
                            j0cVar222.m = wallPaper.access_hash;
                        }
                    }
                    j2 = this.L1;
                    j0cVar222.n = j2;
                    if (j2 != j && (a2 = getMessagesController().a2(this.L1)) != null) {
                        j0cVar222.t = a2.wallpaper;
                    }
                    j0cVar222.o = z;
                    pk7.u1(this.currentAccount).O4(file2, j0cVar222, str == null && this.L1 == j, 0L);
                    if (z5) {
                        z6 = true;
                    } else {
                        if (this.L1 != j) {
                            if (file2 == null || getMessagesController().M2 != j0cVar222) {
                                z8 = false;
                                hh2.e(this.currentAccount).s(this.L1, null, j0cVar222, this.s0, new vc((byte) 10));
                            } else {
                                tL_wallPaper = new TLRPC.TL_wallPaper();
                                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                                tL_wallPaper.settings = tL_wallPaperSettings;
                                tL_wallPaperSettings.intensity = (int) (j0cVar222.k * 100.0f);
                                tL_wallPaperSettings.blur = j0cVar222.i;
                                tL_wallPaperSettings.motion = j0cVar222.j;
                                tL_wallPaper.uploadingImage = file2.getAbsolutePath();
                                Bitmap createBitmap2 = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                                Canvas canvas2 = new Canvas(createBitmap2);
                                float max = Math.max(50.0f / this.z0.getMeasuredWidth(), 50.0f / this.z0.getMeasuredHeight());
                                canvas2.scale(max, max);
                                int measuredHeight = this.z0.getMeasuredHeight();
                                int measuredWidth = this.z0.getMeasuredWidth();
                                a3c a3cVar = this.z0;
                                if (measuredHeight > measuredWidth) {
                                    f2 = f;
                                    canvas2.translate(f2, (-(a3cVar.getMeasuredHeight() - this.z0.getMeasuredWidth())) / 2.0f);
                                } else {
                                    f2 = f;
                                    canvas2.translate((-(a3cVar.getMeasuredWidth() - this.z0.getMeasuredHeight())) / 2.0f, f2);
                                }
                                float f5 = this.p1;
                                this.p1 = f2;
                                this.z0.draw(canvas2);
                                this.p1 = f5;
                                Utilities.blurBitmap(createBitmap2, 3);
                                tL_wallPaper.stripedThumb = createBitmap2;
                                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                                pia.B(this.currentAccount);
                                tL_messageService.random_id = pia.D();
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
                                arrayList.add(new fc7(this.currentAccount, tL_messageService, false, false));
                                new ArrayList().add(tL_messageService);
                                pk7.u1(this.currentAccount).C5(0, this.L1, arrayList);
                                if (this.L1 >= j) {
                                    TLRPC.UserFull a22 = getMessagesController().a2(this.L1);
                                    if (a22 != null) {
                                        a22.wallpaper = tL_wallPaper;
                                        xw7.f(this.currentAccount).k(xw7.G0, Long.valueOf(this.L1), a22);
                                    }
                                } else {
                                    TLRPC.ChatFull N0 = getMessagesController().N0(-this.L1);
                                    if (N0 != null) {
                                        N0.wallpaper = tL_wallPaper;
                                        xw7 f6 = xw7.f(this.currentAccount);
                                        z8 = false;
                                        Object[] objArr = new Object[i];
                                        objArr[0] = N0;
                                        objArr[1] = 0;
                                        Boolean bool = Boolean.FALSE;
                                        objArr[2] = bool;
                                        objArr[3] = bool;
                                        f6.k(xw7.V, objArr);
                                    }
                                }
                                z8 = false;
                            }
                            this.f2 = true;
                            j3c j3cVar = this.K1;
                            if (j3cVar != null) {
                                j3cVar.a(tL_wallPaper);
                            }
                            finishFragment();
                            z7 = z8;
                            if (z7) {
                                j3c j3cVar2 = this.K1;
                                if (j3cVar2 != null) {
                                    j3cVar2.a(tL_wallPaper);
                                }
                                finishFragment();
                                return;
                            }
                            return;
                        }
                        p0c.Z = getThemedColor(p0c.Wc);
                        p0c.I.v("t".equals(j0cVar222.c) ? null : j0cVar222);
                        z6 = true;
                        p0c.s1(true);
                        if (!z4) {
                            fu5.z().N(Utilities.a(e.getAbsolutePath()) + "@100_100");
                        }
                    }
                    z7 = z6;
                    if (z7) {
                    }
                }
            }
            j0cVar222.k = this.n1;
            obj2 = this.D1;
            if (obj2 instanceof kad) {
            }
            j2 = this.L1;
            j0cVar222.n = j2;
            if (j2 != j) {
                j0cVar222.t = a2.wallpaper;
            }
            j0cVar222.o = z;
            pk7.u1(this.currentAccount).O4(file2, j0cVar222, str == null && this.L1 == j, 0L);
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
        j0c j0cVar2222 = new j0c();
        j0cVar2222.a = h2;
        j0cVar2222.b = h;
        j0cVar2222.c = str;
        j0cVar2222.i = this.H1;
        j0cVar2222.j = this.G1;
        j0cVar2222.d = i8;
        j0cVar2222.e = i4;
        j0cVar2222.f = i3;
        j0cVar2222.g = i5;
        j0cVar2222.h = i2;
        if (this.O1) {
        }
        j0cVar2222.k = this.n1;
        obj2 = this.D1;
        if (obj2 instanceof kad) {
        }
        j2 = this.L1;
        j0cVar2222.n = j2;
        if (j2 != j) {
        }
        j0cVar2222.o = z;
        pk7.u1(this.currentAccount).O4(file2, j0cVar2222, str == null && this.L1 == j, 0L);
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
        p0c.o();
        xw7.e().n(this, xw7.H4);
        n0c n0cVar = this.w;
        if (b == 1) {
            if (this.i0) {
                n0cVar.c = this.y;
                n0cVar.d = this.E;
                n0cVar.e = this.F;
                n0cVar.f = this.G;
                n0cVar.g = this.H;
                n0cVar.h = this.I;
                n0cVar.i = this.J;
                n0cVar.j = this.K;
                n0cVar.k = this.L;
                n0cVar.l = this.M;
                n0cVar.m = this.N;
                n0cVar.n = this.Q;
                n0cVar.o = this.P;
                n0cVar.p = this.O;
            }
            p0c.x1(this.g0, false, true, false, false, false);
        } else {
            if (n0cVar != null) {
                p0c.x1(this.g0, false, this.j0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).V(false, false);
            if (this.j0) {
                o0c o0cVar = this.g0;
                if (o0cVar.b != null && p0c.H.get(o0cVar.k()) == null) {
                    new File(o0cVar.b).delete();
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
        bm.p2(colorMatrix, 0.94f);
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
            n0c n0cVar = this.w;
            if (n0cVar.c == this.y && n0cVar.d == this.E && n0cVar.e == this.F && n0cVar.f == this.G && n0cVar.g == this.H && n0cVar.h == this.I && n0cVar.i == this.J && n0cVar.j == this.K && n0cVar.k == this.L && n0cVar.l == this.M && n0cVar.m == this.N && Math.abs(n0cVar.p - this.O) <= 0.001f && n0cVar.n == this.Q) {
                String str = n0cVar.o;
                TLRPC.TL_wallPaper tL_wallPaper = this.Y0;
                if (str.equals(tL_wallPaper != null ? tL_wallPaper.slug : "")) {
                    if (this.Y0 != null) {
                        if (n0cVar.q == this.G1) {
                        }
                    }
                }
            }
            if (!z) {
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = wi6.M0(2131745534, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.M0(2131745535, null);
            alertDialog$Builder.j(wi6.M0(2131745536, null), new z1c(this, (byte) 3));
            alertDialog$Builder.g(wi6.M0(2131747173, null), new z1c(this, (byte) 4));
            showDialog(deVar);
            return false;
        }
        return true;
    }

    public final void T0() {
        int themedColor;
        x62 x62Var = this.e;
        int i = 0;
        if (x62Var != null) {
            x62Var.I(getThemedColor(p0c.A8));
            this.e.O(getThemedColor(p0c.y8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(p0c.X5)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        h2c h2cVar = this.E0;
        if (h2cVar != null) {
            h2cVar.invalidate();
        }
        if (this.r1 != null) {
            tr5 tr5Var = this.parentLayout;
            if (tr5Var == null || tr5Var.getBottomSheet() == null) {
                setNavigationBarColor(getThemedColor(p0c.b5));
            } else {
                this.parentLayout.getBottomSheet().G(getThemedColor(p0c.b5));
                if (this.b == 2 && this.L1 != 0) {
                    this.parentLayout.getBottomSheet().u0(-16777216);
                }
            }
        }
        if (this.L0 != null) {
            int i2 = 0;
            while (true) {
                n9d[] n9dVarArr = this.L0;
                if (i2 >= n9dVarArr.length) {
                    break;
                }
                n9d n9dVar = n9dVarArr[i2];
                if (n9dVar != null) {
                    n9dVar.invalidate();
                }
                i2++;
            }
        }
        if (this.M0 != null) {
            while (true) {
                n9d[] n9dVarArr2 = this.M0;
                if (i >= n9dVarArr2.length) {
                    break;
                }
                n9d n9dVar2 = n9dVarArr2[i];
                if (n9dVar2 != null) {
                    n9dVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.g2;
        if (textView != null) {
            r1c.X(textView, p0c.A6, this.a);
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
        return bf2.U(this.currentAccount, -this.L1) ? getMessagesController().n4.v2.f() : getMessagesController().n4.n2.f();
    }

    public final ArrayList V0() {
        b20 b20Var = new b20(this, (byte) 22);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.l0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.m8));
        arrayList.add(new t1c(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.w8));
        arrayList.add(new t1c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.x8));
        arrayList.add(new t1c(this.u0, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, p0c.A8));
        arrayList.add(new t1c(this.u0, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, p0c.y8));
        p pVar = this.X;
        if (pVar != null) {
            t7 t7Var = pVar.J;
            EditTextBoldCursor[] editTextBoldCursorArr = pVar.F;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new t1c(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.F6));
                arrayList.add(new t1c(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.e6));
                arrayList.add(new t1c(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.f6));
            }
            arrayList.add(new t1c(pVar.G, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.C5));
            if (t7Var != null) {
                b20 b20Var2 = new b20(pVar, (byte) 5);
                arrayList.add(new t1c(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var2, p0c.A6));
                arrayList.add(new t1c(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var2, p0c.y8));
                arrayList.add(new t1c(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var2, p0c.z8));
                arrayList.add(new t1c(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var2, p0c.A8));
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
            c0c c0cVar = this.T;
            c0c c0cVar2 = this.V;
            arrayList.add(new t1c(this.w0, 0, new Class[]{yd2.class}, (Paint) null, new Drawable[]{c0cVar, c0cVar2}, (s1c) null, p0c.ob));
            arrayList.add(new t1c(this.w0, 0, new Class[]{yd2.class}, (Paint) null, new Drawable[]{c0cVar, c0cVar2}, (s1c) null, p0c.pb));
            arrayList.add(new t1c(this.w0, 0, new Class[]{yd2.class}, (Paint) null, new Drawable[]{c0cVar, c0cVar2}, (s1c) null, p0c.qb));
            arrayList.add(new t1c(this.w0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Hd));
            arrayList.add(new t1c(this.w0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Nb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((t1c) arrayList.get(i6)).n = this.a;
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
    
        r5 = p0c.C0(p0c.ze);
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
    
        r5 = p0c.C0(p0c.Ae);
        r8 = r2.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0057, code lost:
    
        r5 = p0c.C0(p0c.Be);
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
            n0c n0cVar = this.w;
            if (i == 1 || i == 2) {
                long j = this.K;
                if (j == 0) {
                    int C0 = p0c.C0(p0c.ye);
                    int i2 = (int) n0cVar.j;
                    if (i2 == 0) {
                        i2 = C0;
                    }
                }
            }
            if (i == 1 || i == 3) {
                if (this.y == n0cVar.d) {
                    int i3 = n0cVar.e;
                    int i4 = this.F;
                    if (i4 == 0 ? i3 == 0 || i3 == n0cVar.c : i4 == i3) {
                        int i5 = n0cVar.f;
                        int i6 = this.G;
                        if (i6 == 0 ? i5 == 0 : i6 == i5) {
                            int i7 = n0cVar.g;
                            int i8 = this.H;
                            if (i8 == 0 ? i7 == 0 : i8 == i7) {
                                int i9 = n0cVar.h;
                                int i10 = this.I;
                                if (i10 == 0 ? i9 == 0 : i10 == i9) {
                                    if (this.J == n0cVar.i) {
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
        tr5 tr5Var = this.parentLayout;
        return (tr5Var == null || tr5Var.getBottomSheet() == null) ? false : true;
    }

    public final void Y0() {
        sj8 sj8Var = this.S1;
        if (sj8Var != null) {
            sj8Var.invalidate();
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
                n9d[] n9dVarArr = this.L0;
                if (i3 >= n9dVarArr.length) {
                    break;
                }
                n9d n9dVar = n9dVarArr[i3];
                if (n9dVar != null) {
                    n9dVar.setDimAmount(this.O1 ? this.p1 * this.q1 : 0.0f);
                    this.L0[i3].invalidate();
                }
                i3++;
            }
        }
        if (this.p0 != null) {
            for (int i4 = 0; i4 < this.p0.getChildCount(); i4++) {
                View childAt = this.p0.getChildAt(i4);
                if (childAt instanceof im1) {
                    j1((im1) childAt);
                    childAt.invalidate();
                }
            }
        }
        if (this.w0 != null) {
            for (int i5 = 0; i5 < this.w0.getChildCount(); i5++) {
                View childAt2 = this.w0.getChildAt(i5);
                if (childAt2 instanceof im1) {
                    j1((im1) childAt2);
                    childAt2.invalidate();
                }
            }
        }
        b3c b3cVar = this.B1;
        if (b3cVar != null) {
            b3cVar.invalidate();
        }
        b3c b3cVar2 = this.C1;
        if (b3cVar2 != null) {
            b3cVar2.invalidate();
        }
        h2c h2cVar = this.E0;
        if (h2cVar != null) {
            h2cVar.invalidate();
        }
    }

    public final void Z0(fi1 fi1Var) {
        if (getParentActivity() == null) {
            return;
        }
        qb6 qb6Var = new qb6(23, this.currentAccount, this.a, getParentActivity(), this);
        qb6Var.n1(fi1Var);
        qb6Var.m1(this.X1, true);
        qb6Var.o1(this.L1);
        if (!X0()) {
            qb6Var.H2 = new x1c(this, (byte) 1);
        }
        showDialog(qb6Var);
    }

    public final void a1() {
        o0c o0cVar = p0c.M;
        if (o0cVar == null) {
            return;
        }
        int i = o0cVar.a0;
        n0c i2 = i >= 0 ? (n0c) o0cVar.b0.get(i) : o0cVar.i(false);
        if (this.w != null) {
            c1();
            p0c.x1(this.g0, true, false, false, false, false);
            if (p0c.M != null) {
                p0c.O = false;
                p0c.P = false;
                p0c.M = null;
            }
            p0c.q(this.g0, true, this.h0);
            ((ActionBarLayout) this.parentLayout).V(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).V(false, false);
            File file = new File(this.g0.b);
            o0c o0cVar2 = this.g0;
            p0c.r(file, o0cVar2.a, o0cVar2.G, false);
            pk7.u1(this.g0.F).L4(this.g0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.g0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            xw7.e().k(xw7.x4, o0cVar, i2, Boolean.valueOf(this.j0));
        }
        p0c.L1(eVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.c5));
        hashSet.add(Integer.valueOf(p0c.b5));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.Yb));
        hashSet.add(Integer.valueOf(p0c.Zd));
        hashSet.add(Integer.valueOf(p0c.dc));
        hashSet.add(Integer.valueOf(p0c.Yd));
        hashSet.add(Integer.valueOf(p0c.Qb));
        hashSet.add(Integer.valueOf(p0c.Ld));
        hashSet.add(Integer.valueOf(p0c.Ob));
        hashSet.add(Integer.valueOf(p0c.Jd));
        hashSet.add(Integer.valueOf(p0c.Lb));
        hashSet.add(Integer.valueOf(p0c.Fd));
        hashSet.add(Integer.valueOf(p0c.dd));
        hashSet.add(Integer.valueOf(p0c.xb));
        hashSet.add(Integer.valueOf(p0c.wb));
        hashSet.add(Integer.valueOf(p0c.vb));
        hashSet.add(Integer.valueOf(p0c.ub));
        hashSet.add(Integer.valueOf(p0c.Qc));
        hashSet.add(Integer.valueOf(p0c.Pc));
        hashSet.add(Integer.valueOf(p0c.nb));
        hashSet.add(Integer.valueOf(p0c.mb));
        hashSet.add(Integer.valueOf(p0c.lb));
        hashSet.add(Integer.valueOf(p0c.na));
        hashSet.add(Integer.valueOf(p0c.Oc));
        hashSet.add(Integer.valueOf(p0c.la));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.Ej));
        hashSet.add(Integer.valueOf(p0c.Cj));
        hashSet.add(Integer.valueOf(p0c.De));
        hashSet.add(Integer.valueOf(p0c.Ee));
        hashSet.add(Integer.valueOf(p0c.m8));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.v8));
    }

    public final /* synthetic */ void b1(TLObject tLObject) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        boolean z = tLObject instanceof TL_account.TL_wallPapers;
        n0c n0cVar = this.w;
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
                        if (n0cVar != null && (str = n0cVar.o) != null && str.equals(tL_wallPaper2.slug)) {
                            this.Y0 = tL_wallPaper2;
                            h1(false);
                            p1();
                        } else if (n0cVar == null) {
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
            i3c i3cVar = this.S0;
            if (i3cVar != null) {
                i3cVar.f();
            }
            en7.a0(this.currentAccount).t1(1, tL_wallPapers.wallpapers);
        }
        if (this.Y0 != null || n0cVar == null || TextUtils.isEmpty(n0cVar.o)) {
            return;
        }
        TLMethod_account_getWallPaper tLMethod_account_getWallPaper = new TLMethod_account_getWallPaper();
        TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
        tL_inputWallPaperSlug.slug = n0cVar.o;
        tLMethod_account_getWallPaper.wallpaper = tL_inputWallPaperSlug;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_account_getWallPaper, new d2c(this, b)), this.classGuid);
    }

    public final void c1() {
        TLRPC.TL_wallPaper tL_wallPaper;
        n0c n0cVar = this.w;
        if (n0cVar == null || TextUtils.isEmpty(n0cVar.o) || (tL_wallPaper = this.Y0) == null || tL_wallPaper.document == null) {
            return;
        }
        try {
            uf4.I(this.currentAccount);
            w9d.e(mp5.c(n0cVar.o), new ekb(uf4.M(this.Y0.document, null, true, true), (byte) 3));
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (r7.pattern == false) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0fab  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0e16  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0749  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0835  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x08b8  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0900  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0910 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x08d1  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x091c A[EDGE_INSN: B:248:0x091c->B:249:0x091c BREAK  A[LOOP:2: B:198:0x0831->B:225:0x0910], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0925  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0a48  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0da8  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0db2  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0a55  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0a45  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x082b  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x06d8  */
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
    /* JADX WARN: Removed duplicated region for block: B:78:0x0e13  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0e53  */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v27 */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        boolean z;
        tr5 tr5Var;
        final byte b;
        byte b2;
        int i;
        a3c[] a3cVarArr;
        boolean z2;
        int i2;
        float f;
        int i3;
        o0c o0cVar;
        int i4;
        Object obj;
        int i5;
        byte b3;
        byte b4;
        int i6;
        final int i7;
        l2c l2cVar;
        byte b5;
        byte b6;
        byte b7;
        final int i8;
        FrameLayout.LayoutParams e;
        float f2;
        float f3;
        Rect rect;
        ?? r13;
        byte b8;
        final byte b9;
        tr5 tr5Var2;
        int i9;
        this.T.p = getResourceProvider();
        this.U.p = getResourceProvider();
        this.V.p = getResourceProvider();
        this.W.p = getResourceProvider();
        byte b10 = 1;
        this.hasOwnBackground = true;
        c3c c3cVar = this.r1;
        byte b11 = 0;
        boolean z3 = (c3cVar == null || this.L1 == 0) ? false : true;
        this.N1 = z3;
        if (z3) {
            Object obj2 = this.D1;
            if (!(obj2 instanceof lad)) {
                if (obj2 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                    if (tL_wallPaper.document != null) {
                    }
                }
            }
            z = true;
            this.O1 = z;
            if (z) {
                this.q1 = c3cVar.a() ? 1.0f : 0.0f;
            }
            tr5Var = this.parentLayout;
            if (tr5Var != null && ((ActionBarLayout) tr5Var).x()) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.o0 = new FrameLayout(context);
            b = 3;
            if (this.O1 && hqa.Q < 3) {
                bm.h3(new x1c(this, b), 2000L);
            }
            this.actionBar.w().a(0, R.drawable.outline_header_search).M().K(new w2c()).setSearchFieldHint(wi6.L0(2131745426));
            this.actionBar.setBackButtonDrawable(new r97());
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitle(wi6.L0(2131743649));
            final byte b12 = 2;
            lnb lnbVar = new lnb(b12, context, this);
            this.o0 = lnbVar;
            r1c.h(p0c.X5, getResourceProvider(), lnbVar);
            this.o0.addView(this.actionBar, n6f.c(-2.0f, -1));
            bi9 bi9Var = new bi9(context);
            this.p0 = bi9Var;
            bi9Var.setVerticalScrollBarEnabled(true);
            this.p0.setItemAnimator(null);
            this.p0.setLayoutAnimation(null);
            this.p0.setLayoutManager(new cc6(1, false));
            this.p0.setVerticalScrollbarPosition(!wi6.a0 ? 1 : 2);
            bi9 bi9Var2 = this.p0;
            b2 = this.b;
            bi9Var2.setPadding(0, 0, 0, bm.M(b2 == 0 ? 12.0f : 0.0f));
            this.p0.setOnItemClickListener(new m5(b11));
            this.o0.addView(this.p0, n6f.e(-1, -1, 51));
            wt4 wt4Var = new wt4(context, this.resourceProvider);
            this.r0 = wt4Var;
            wt4Var.setImageResource(R.drawable.floating_pencil);
            this.o0.addView(this.r0, wt4.b());
            o82 o82Var = new o82(context);
            this.q0 = o82Var;
            this.p0.setAdapter(o82Var);
            this.v0 = new m7(b, context, this);
            this.x0 = new g3c(this, context);
            this.u0 = createActionBar(context);
            if (bm.S1()) {
                this.u0.setOccupyStatusBar(false);
            }
            this.u0.setBackButtonDrawable(new pe0(false));
            this.u0.setActionBarMenuOnItemClick(new z2c(this));
            i = 0;
            while (true) {
                a3cVarArr = this.y0;
                if (i < 2) {
                    break;
                }
                a3cVarArr[i] = new a3c(this, (Activity) getContext());
                this.v0.addView(a3cVarArr[i], n6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                i++;
            }
            a3c a3cVar = a3cVarArr[0];
            this.z0 = a3cVar;
            a3cVar.setVisibility(0);
            a3cVarArr[1].setVisibility(8);
            if (b2 == 2) {
                this.z0.getImageReceiver().h1 = new z1c(this, b11);
            }
            z2 = this.x0.e;
            byte b13 = 5;
            o0c o0cVar2 = this.g0;
            if (!z2) {
                this.u0.setTitle("Telegram Beta Chat");
                this.u0.setSubtitle(wi6.G(505, "Members", new Object[0]));
            } else if (b2 == 2) {
                long j = this.L1;
                a aVar = this.u0;
                if (j != 0) {
                    aVar.setTitle(wi6.L0(2131742326));
                } else {
                    aVar.setTitle(wi6.L0(2131753727));
                }
                s6 w = this.u0.w();
                Object obj3 = this.D1;
                if ((obj3 instanceof lad) && ((lad) obj3).e != null) {
                    w.a(7, R.drawable.msg_header_draw);
                }
                if (this.L1 == 0) {
                    boolean z4 = l21.a;
                    Object obj4 = this.D1;
                    if (((obj4 instanceof kad) && !"d".equals(((kad) obj4).a)) || (this.D1 instanceof TLRPC.TL_wallPaper)) {
                        w.a(5, R.drawable.msg_header_share);
                    }
                }
                if (this.L1 != 0 && this.N1) {
                    cd9 cd9Var = new cd9(R.raw.sun, bm.M(28.0f), bm.M(28.0f), true, null);
                    this.P1 = cd9Var;
                    this.Q1 = w.c(6, cd9Var);
                    this.P1.h = true;
                    c3c c3cVar2 = this.r1;
                    if (c3cVar2 == null || c3cVar2.a()) {
                        this.P1.I(35);
                        this.P1.L(36);
                    } else {
                        this.P1.L(0);
                        this.P1.I(0);
                    }
                    this.P1.a0 = true;
                    int t0 = p0c.t0(p0c.D9);
                    this.P1.M(t0, "Sunny");
                    this.P1.M(t0, "Path 6");
                    this.P1.M(t0, "Path");
                    this.P1.M(t0, "Path 5");
                    this.P1.j();
                }
            } else if (b2 == 1) {
                s6 w2 = this.u0.w();
                this.f = w2.d(4, wi6.L0(2131745536));
                x62 x62Var = new x62(this, context, w2);
                this.e = x62Var;
                x62Var.setSubMenuOpenSide(1);
                this.e.g(2, wi6.L0(2131751972));
                this.e.g(1, wi6.L0(2131751971));
                this.e.g(3, wi6.L0(2131751970));
                x62 x62Var2 = this.e;
                x62Var2.S = false;
                x62Var2.setForceSmoothKeyboard(true);
                this.u0.addView(this.e, n6f.d(-2, -1.0f, 51, bm.S1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
                this.e.setOnClickListener(new View.OnClickListener(this) { // from class: y1c
                    public final /* synthetic */ k3c b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b14 = b12;
                        k3c k3cVar = this.b;
                        switch (b14) {
                            case 0:
                                k3cVar.Q0(false);
                                break;
                            case 1:
                                k3cVar.a1();
                                break;
                            case 2:
                                k3cVar.e.U(null, null);
                                break;
                            case 3:
                                k3cVar.P0(false);
                                break;
                            default:
                                k3cVar.P0(true);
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
                int i10 = p0c.u8;
                r1c.X(textView2, i10, getResourceProvider());
                this.h.setTypeface(bm.o());
                this.h.setText(wi6.L0(2131751971));
                Drawable mutate = context.getResources().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                r1c.x(this.h, mutate, i10, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                this.h.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
                this.h.setCompoundDrawablePadding(bm.M(4.0f));
                this.h.setPadding(0, 0, bm.M(10.0f), 0);
                this.e.addView(this.h, n6f.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 1.0f));
            } else {
                TLRPC.TL_theme tL_theme = o0cVar2.G;
                String l = tL_theme != null ? tL_theme.title : o0cVar2.l();
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf >= 0) {
                    l = l.substring(0, lastIndexOf);
                }
                this.u0.setTitle(l);
                TLRPC.TL_theme tL_theme2 = o0cVar2.G;
                if (tL_theme2 == null || (i2 = tL_theme2.installs_count) <= 0) {
                    this.u0.setSubtitle(wi6.w((System.currentTimeMillis() / 1000) - 3600, null));
                } else {
                    this.u0.setSubtitle(wi6.G(i2, "ThemeInstallCount", new Object[0]));
                }
            }
            this.w0 = new f2c(this, context);
            g2c g2cVar = new g2c(this);
            g2cVar.C = false;
            this.w0.setItemAnimator(g2cVar);
            this.w0.setVerticalScrollBarEnabled(true);
            this.w0.setOverScrollMode(2);
            f2c f2cVar = this.w0;
            if (b2 != 2) {
                f2cVar.setPadding(0, bm.M(4.0f), 0, (bm.M(72 + ((this.M1 || this.L1 <= 0) ? 0 : 58)) - 12) + (X0() ? bm.n : 0));
            } else if (b2 == 1) {
                f2cVar.setPadding(0, bm.M(4.0f), 0, bm.M(16.0f));
            } else {
                f2cVar.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
            }
            this.w0.setClipToPadding(false);
            this.w0.setLayoutManager(new cc6(1, true));
            this.w0.setVerticalScrollbarPosition(!wi6.a0 ? 1 : 2);
            m7 m7Var = this.v0;
            f2c f2cVar2 = this.w0;
            if (b2 != 1) {
                m7Var.addView(f2cVar2, n6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 273.0f));
                this.w0.setOnItemClickListener(new z1c(this, b10));
                f = 16.0f;
                i3 = -1;
            } else {
                f = 16.0f;
                i3 = -1;
                m7Var.addView(f2cVar2, n6f.e(-1, -1, 51));
            }
            this.w0.setOnScrollListener(new kab(this, b13));
            this.v0.addView(this.u0, n6f.c(-2.0f, i3));
            aad aadVar = new aad(context);
            this.x1 = aadVar;
            aadVar.n = new z1c(this, b12);
            n0c n0cVar = this.w;
            if (b2 != 1 || b2 == 2) {
                if (b2 != 2) {
                    h2c h2cVar = new h2c(this, context, X0());
                    this.E0 = h2cVar;
                    h2cVar.setWillNotDraw(false);
                    i4 = 2;
                    this.E0.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f) + (X0() ? bm.n : 0));
                    this.v0.addView(this.E0, n6f.e(-1, 0, 81));
                    b3c b3cVar = new b3c(this, context);
                    this.B1 = b3cVar;
                    bdf.b(b3cVar, 0.033f, 1.2f);
                    n1(false);
                    this.B1.setOnClickListener(new View.OnClickListener(this) { // from class: y1c
                        public final /* synthetic */ k3c b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b14 = b;
                            k3c k3cVar = this.b;
                            switch (b14) {
                                case 0:
                                    k3cVar.Q0(false);
                                    break;
                                case 1:
                                    k3cVar.a1();
                                    break;
                                case 2:
                                    k3cVar.e.U(null, null);
                                    break;
                                case 3:
                                    k3cVar.P0(false);
                                    break;
                                default:
                                    k3cVar.P0(true);
                                    break;
                            }
                        }
                    });
                    o0cVar = o0cVar2;
                    if (this.L1 <= 0 || this.M1 || this.s0 != null) {
                        this.E0.addView(this.B1, n6f.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    } else {
                        b3c b3cVar2 = new b3c(this, context);
                        this.C1 = b3cVar2;
                        bdf.b(b3cVar2, 0.033f, 1.2f);
                        TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.L1));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
                        if (!getUserConfig().p()) {
                            spannableStringBuilder.append((CharSequence) "l ");
                            spannableStringBuilder.setSpan(new gp2(R.drawable.msg_mini_lock3), 0, 1, 33);
                        }
                        spannableStringBuilder.append((CharSequence) wi6.Z(2131754196, moc.r(Z1)));
                        this.C1.c(spannableStringBuilder);
                        try {
                            b3c b3cVar3 = this.C1;
                            b3cVar3.c(sy3.l(b3cVar3.a(), this.C1.a.g(), false));
                        } catch (Exception unused) {
                        }
                        final byte b14 = 4;
                        this.C1.setOnClickListener(new View.OnClickListener(this) { // from class: y1c
                            public final /* synthetic */ k3c b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b142 = b14;
                                k3c k3cVar = this.b;
                                switch (b142) {
                                    case 0:
                                        k3cVar.Q0(false);
                                        break;
                                    case 1:
                                        k3cVar.a1();
                                        break;
                                    case 2:
                                        k3cVar.e.U(null, null);
                                        break;
                                    case 3:
                                        k3cVar.P0(false);
                                        break;
                                    default:
                                        k3cVar.P0(true);
                                        break;
                                }
                            }
                        });
                        this.E0.addView(this.B1, n6f.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 58.0f));
                        this.E0.addView(this.C1, n6f.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    }
                    if (this.O1) {
                        sj8 sj8Var = new sj8(this, (Activity) getContext());
                        this.S1 = sj8Var;
                        sj8Var.setPadding(bm.M(f), bm.M(f), bm.M(f), bm.M(f));
                        this.v0.addView(this.S1, n6f.e(xw7.y3, 76, 49));
                        i2c i2cVar = new i2c(getContext(), 3);
                        this.T1 = i2cVar;
                        i2cVar.c(this.p1);
                        this.T1.b();
                        i2c i2cVar2 = this.T1;
                        i2cVar2.h = new a2c(this, b11);
                        this.S1.addView(i2cVar2);
                        c3c c3cVar3 = this.r1;
                        if (c3cVar3 != null) {
                            this.T1.setVisibility(c3cVar3.a() ? 0 : 8);
                            this.T1.setAlpha(this.r1.a() ? 1.0f : 0.0f);
                            this.T1.c(this.r1.a() ? this.p1 : 0.0f);
                        }
                    }
                } else {
                    o0cVar = o0cVar2;
                    i4 = 2;
                }
                Rect rect2 = new Rect();
                Drawable e2 = o40.e(context, R.drawable.sheet_shadow_round);
                this.r = e2;
                e2.getPadding(rect2);
                Drawable drawable = this.r;
                int themedColor = getThemedColor(p0c.X5);
                this.s = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                nu9.p(new TextPaint(1), bm.M(14.0f));
                obj = this.D1;
                if (b2 != 1 || (obj instanceof kad)) {
                    if ((obj instanceof kad) || !"d".equals(((kad) obj).a)) {
                        i5 = 3;
                        String[] strArr = new String[i5];
                        int[] iArr = new int[i5];
                        this.L0 = new n9d[i5];
                        if (i5 != 0) {
                            this.A0 = new FrameLayout(context);
                            if (b2 == 1 || (this.D1 instanceof kad)) {
                                strArr[0] = wi6.L0(2131753731);
                                strArr[1] = wi6.L0(2131753728);
                                strArr[i4] = wi6.L0(2131753729);
                            } else {
                                strArr[0] = wi6.L0(2131753736);
                                strArr[1] = wi6.L0(2131753729);
                            }
                            i6 = 0;
                            int i11 = 0;
                            while (true) {
                                b3 = b10;
                                if (i11 >= i5) {
                                    break;
                                }
                                int ceil = (int) Math.ceil(r4.measureText(strArr[i11]));
                                iArr[i11] = ceil;
                                i6 = Math.max(i6, ceil);
                                i11++;
                                b10 = b3;
                                b2 = b2;
                            }
                            b4 = b2;
                            j2c j2cVar = new j2c(this, context, (byte) 0);
                            this.F0 = j2cVar;
                            j2cVar.setWillNotDraw(false);
                            this.F0.setVisibility(this.d1 != 0 ? 0 : 4);
                            this.F0.setScaleX(this.d1 != 0 ? 1.0f : 0.1f);
                            this.F0.setScaleY(this.d1 != 0 ? 1.0f : 0.1f);
                            this.F0.setAlpha(this.d1 != 0 ? 1.0f : 0.0f);
                            this.F0.setTag(this.d1 != 0 ? Integer.valueOf(b3) : null);
                            this.A0.addView(this.F0, n6f.e(48, 48, 17));
                            this.F0.setOnClickListener(new k2c(this, b11));
                            ImageView imageView = new ImageView(context);
                            this.H0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.H0.setImageResource(R.drawable.bg_rotate_large);
                            this.F0.addView(this.H0, n6f.e(-2, -2, 17));
                        } else {
                            b3 = 1;
                            b4 = b2;
                            i6 = 0;
                        }
                        i7 = 0;
                        while (true) {
                            l2cVar = this.a;
                            if (i7 >= i5) {
                                break;
                            }
                            byte b15 = b4;
                            o0c o0cVar3 = o0cVar;
                            this.L0[i7] = new n9d(context, ((b15 == b3 || (this.D1 instanceof kad)) && i7 == 0) ? false : true, this.z0, l2cVar);
                            this.L0[i7].setBackgroundColor(this.b1);
                            n9d n9dVar = this.L0[i7];
                            String str = strArr[i7];
                            int i12 = iArr[i7];
                            n9dVar.h = str;
                            n9dVar.n = i12;
                            n9dVar.r = i6;
                            int i13 = 1;
                            if (b15 != 1) {
                                if (this.D1 instanceof kad) {
                                    i13 = 1;
                                } else {
                                    n9dVar.a(i7 == 0 ? this.H1 : this.G1, false);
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
                                    final n9d n9dVar2 = this.L0[i7];
                                    final byte b16 = 0;
                                    n9dVar2.setOnClickListener(new View.OnClickListener(this) { // from class: b2c
                                        public final /* synthetic */ k3c b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b17 = b16;
                                            n9d n9dVar3 = n9dVar2;
                                            int i14 = i7;
                                            k3c k3cVar = this.b;
                                            switch (b17) {
                                                case 0:
                                                    byte b18 = k3cVar.b;
                                                    FrameLayout[] frameLayoutArr = k3cVar.N0;
                                                    if (k3cVar.A0.getAlpha() == 1.0f && k3cVar.t1 == null) {
                                                        if ((b18 != 1 && !(k3cVar.D1 instanceof kad)) || i14 != 2) {
                                                            if (i14 != 1 || (b18 != 1 && !(k3cVar.D1 instanceof kad))) {
                                                                if (!(k3cVar.D1 instanceof kad)) {
                                                                    if (b18 != 1) {
                                                                        n9dVar3.a(!n9dVar3.w, true);
                                                                        boolean z5 = n9dVar3.w;
                                                                        if (i14 != 0) {
                                                                            k3cVar.G1 = z5;
                                                                            k3cVar.x1.b(z5);
                                                                            k3cVar.O0();
                                                                            break;
                                                                        } else {
                                                                            k3cVar.H1 = z5;
                                                                            if (z5) {
                                                                                k3cVar.z0.getImageReceiver().V0 = true;
                                                                            }
                                                                            k3cVar.o1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    k3cVar.l1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (k3cVar.L0[1].w) {
                                                                    k3cVar.a1 = k3cVar.Y0;
                                                                    k3cVar.z0.setImageDrawable(null);
                                                                    k3cVar.Y0 = null;
                                                                    k3cVar.G1 = false;
                                                                    k3cVar.p1();
                                                                    k3cVar.O0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b18 == 1) {
                                                                            k3cVar.l1(0, true, true);
                                                                        } else {
                                                                            k3cVar.l1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    k3cVar.f1(k3cVar.a1 != null ? -1 : 0);
                                                                    if (b18 == 1) {
                                                                        k3cVar.l1(1, true, true);
                                                                    } else {
                                                                        k3cVar.l1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                k3cVar.L0[1].a(k3cVar.Y0 != null, true);
                                                                k3cVar.t1();
                                                                k3cVar.R0.n1();
                                                                k3cVar.r1();
                                                                break;
                                                            }
                                                        } else {
                                                            n9dVar3.a(!n9dVar3.w, true);
                                                            boolean z6 = n9dVar3.w;
                                                            k3cVar.G1 = z6;
                                                            k3cVar.x1.b(z6);
                                                            k3cVar.O0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (k3cVar.B0.getAlpha() == 1.0f && i14 == 0) {
                                                        n9dVar3.a(!n9dVar3.w, true);
                                                        k3cVar.w.i = n9dVar3.w;
                                                        p0c.r1(true, true);
                                                        k3cVar.w0.n1();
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
                                    o0cVar = o0cVar3;
                                    i4 = 2;
                                    b3 = 1;
                                }
                            }
                            if (i7 == i13) {
                                n9dVar.a((this.Y0 == null && (n0cVar == null || TextUtils.isEmpty(n0cVar.o))) ? false : true, false);
                            } else if (i7 == i4) {
                                n9dVar.a(this.G1, false);
                            }
                            int M2 = bm.M(56.0f) + i6;
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(M2, -2);
                            layoutParams2.gravity = 17;
                            if (i5 != 3) {
                            }
                            this.A0.addView(this.L0[i7], layoutParams2);
                            final n9d n9dVar22 = this.L0[i7];
                            final byte b162 = 0;
                            n9dVar22.setOnClickListener(new View.OnClickListener(this) { // from class: b2c
                                public final /* synthetic */ k3c b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b17 = b162;
                                    n9d n9dVar3 = n9dVar22;
                                    int i14 = i7;
                                    k3c k3cVar = this.b;
                                    switch (b17) {
                                        case 0:
                                            byte b18 = k3cVar.b;
                                            FrameLayout[] frameLayoutArr = k3cVar.N0;
                                            if (k3cVar.A0.getAlpha() == 1.0f && k3cVar.t1 == null) {
                                                if ((b18 != 1 && !(k3cVar.D1 instanceof kad)) || i14 != 2) {
                                                    if (i14 != 1 || (b18 != 1 && !(k3cVar.D1 instanceof kad))) {
                                                        if (!(k3cVar.D1 instanceof kad)) {
                                                            if (b18 != 1) {
                                                                n9dVar3.a(!n9dVar3.w, true);
                                                                boolean z5 = n9dVar3.w;
                                                                if (i14 != 0) {
                                                                    k3cVar.G1 = z5;
                                                                    k3cVar.x1.b(z5);
                                                                    k3cVar.O0();
                                                                    break;
                                                                } else {
                                                                    k3cVar.H1 = z5;
                                                                    if (z5) {
                                                                        k3cVar.z0.getImageReceiver().V0 = true;
                                                                    }
                                                                    k3cVar.o1();
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            k3cVar.l1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                            break;
                                                        }
                                                    } else {
                                                        if (k3cVar.L0[1].w) {
                                                            k3cVar.a1 = k3cVar.Y0;
                                                            k3cVar.z0.setImageDrawable(null);
                                                            k3cVar.Y0 = null;
                                                            k3cVar.G1 = false;
                                                            k3cVar.p1();
                                                            k3cVar.O0();
                                                            if (frameLayoutArr[1].getVisibility() == 0) {
                                                                if (b18 == 1) {
                                                                    k3cVar.l1(0, true, true);
                                                                } else {
                                                                    k3cVar.l1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                                }
                                                            }
                                                        } else {
                                                            k3cVar.f1(k3cVar.a1 != null ? -1 : 0);
                                                            if (b18 == 1) {
                                                                k3cVar.l1(1, true, true);
                                                            } else {
                                                                k3cVar.l1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                            }
                                                        }
                                                        k3cVar.L0[1].a(k3cVar.Y0 != null, true);
                                                        k3cVar.t1();
                                                        k3cVar.R0.n1();
                                                        k3cVar.r1();
                                                        break;
                                                    }
                                                } else {
                                                    n9dVar3.a(!n9dVar3.w, true);
                                                    boolean z6 = n9dVar3.w;
                                                    k3cVar.G1 = z6;
                                                    k3cVar.x1.b(z6);
                                                    k3cVar.O0();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (k3cVar.B0.getAlpha() == 1.0f && i14 == 0) {
                                                n9dVar3.a(!n9dVar3.w, true);
                                                k3cVar.w.i = n9dVar3.w;
                                                p0c.r1(true, true);
                                                k3cVar.w0.n1();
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
                            o0cVar = o0cVar3;
                            i4 = 2;
                            b3 = 1;
                        }
                        o0c o0cVar4 = o0cVar;
                        b5 = b3;
                        b6 = b4;
                        if (b6 == b5) {
                            int[] iArr2 = new int[2];
                            this.M0 = new n9d[2];
                            this.B0 = new FrameLayout(context);
                            String[] strArr2 = {wi6.L0(2131753738), wi6.L0(2131753731)};
                            int i14 = 0;
                            int i15 = 0;
                            for (int i16 = 2; i14 < i16; i16 = 2) {
                                int ceil2 = (int) Math.ceil(r4.measureText(strArr2[i14]));
                                iArr2[i14] = ceil2;
                                i15 = Math.max(i15, ceil2);
                                i14++;
                            }
                            if (n0cVar != null) {
                                j2c j2cVar2 = new j2c(this, context, (byte) 1);
                                this.G0 = j2cVar2;
                                j2cVar2.setWillNotDraw(false);
                                this.G0.setVisibility(n0cVar.f != 0 ? 0 : 4);
                                this.G0.setScaleX(n0cVar.f != 0 ? 1.0f : 0.1f);
                                this.G0.setScaleY(n0cVar.f != 0 ? 1.0f : 0.1f);
                                this.G0.setAlpha(n0cVar.f != 0 ? 1.0f : 0.0f);
                                this.B0.addView(this.G0, n6f.e(48, 48, 17));
                                this.G0.setOnClickListener(new k2c(this, (byte) 1));
                                ImageView imageView2 = new ImageView(context);
                                this.I0 = imageView2;
                                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                                this.I0.setImageResource(R.drawable.bg_rotate_large);
                                this.G0.addView(this.I0, n6f.e(-2, -2, 17));
                                final int i17 = 0;
                                while (i17 < 2) {
                                    this.M0[i17] = new n9d(context, i17 == 0, this.z0, l2cVar);
                                    n9d n9dVar3 = this.M0[i17];
                                    String str2 = strArr2[i17];
                                    int i18 = iArr2[i17];
                                    n9dVar3.h = str2;
                                    n9dVar3.n = i18;
                                    n9dVar3.r = i15;
                                    if (i17 == 0) {
                                        n9dVar3.a(n0cVar.i, false);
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
                                    final n9d n9dVar4 = this.M0[i17];
                                    final byte b17 = 1;
                                    n9dVar4.setOnClickListener(new View.OnClickListener(this) { // from class: b2c
                                        public final /* synthetic */ k3c b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b172 = b17;
                                            n9d n9dVar32 = n9dVar4;
                                            int i142 = i17;
                                            k3c k3cVar = this.b;
                                            switch (b172) {
                                                case 0:
                                                    byte b18 = k3cVar.b;
                                                    FrameLayout[] frameLayoutArr = k3cVar.N0;
                                                    if (k3cVar.A0.getAlpha() == 1.0f && k3cVar.t1 == null) {
                                                        if ((b18 != 1 && !(k3cVar.D1 instanceof kad)) || i142 != 2) {
                                                            if (i142 != 1 || (b18 != 1 && !(k3cVar.D1 instanceof kad))) {
                                                                if (!(k3cVar.D1 instanceof kad)) {
                                                                    if (b18 != 1) {
                                                                        n9dVar32.a(!n9dVar32.w, true);
                                                                        boolean z5 = n9dVar32.w;
                                                                        if (i142 != 0) {
                                                                            k3cVar.G1 = z5;
                                                                            k3cVar.x1.b(z5);
                                                                            k3cVar.O0();
                                                                            break;
                                                                        } else {
                                                                            k3cVar.H1 = z5;
                                                                            if (z5) {
                                                                                k3cVar.z0.getImageReceiver().V0 = true;
                                                                            }
                                                                            k3cVar.o1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    k3cVar.l1(i142, frameLayoutArr[i142].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (k3cVar.L0[1].w) {
                                                                    k3cVar.a1 = k3cVar.Y0;
                                                                    k3cVar.z0.setImageDrawable(null);
                                                                    k3cVar.Y0 = null;
                                                                    k3cVar.G1 = false;
                                                                    k3cVar.p1();
                                                                    k3cVar.O0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b18 == 1) {
                                                                            k3cVar.l1(0, true, true);
                                                                        } else {
                                                                            k3cVar.l1(i142, frameLayoutArr[i142].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    k3cVar.f1(k3cVar.a1 != null ? -1 : 0);
                                                                    if (b18 == 1) {
                                                                        k3cVar.l1(1, true, true);
                                                                    } else {
                                                                        k3cVar.l1(i142, frameLayoutArr[i142].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                k3cVar.L0[1].a(k3cVar.Y0 != null, true);
                                                                k3cVar.t1();
                                                                k3cVar.R0.n1();
                                                                k3cVar.r1();
                                                                break;
                                                            }
                                                        } else {
                                                            n9dVar32.a(!n9dVar32.w, true);
                                                            boolean z6 = n9dVar32.w;
                                                            k3cVar.G1 = z6;
                                                            k3cVar.x1.b(z6);
                                                            k3cVar.O0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (k3cVar.B0.getAlpha() == 1.0f && i142 == 0) {
                                                        n9dVar32.a(!n9dVar32.w, true);
                                                        k3cVar.w.i = n9dVar32.w;
                                                        p0c.r1(true, true);
                                                        k3cVar.w0.n1();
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
                        if (b6 != b7 || (this.D1 instanceof kad)) {
                            this.H1 = false;
                            i8 = 0;
                            while (i8 < 2) {
                                m2c m2cVar = new m2c(this, context, i8, rect2);
                                ViewGroup[] viewGroupArr = this.N0;
                                viewGroupArr[i8] = m2cVar;
                                if (i8 == 1 || b6 == 2) {
                                    m2cVar.setVisibility(4);
                                }
                                viewGroupArr[i8].setWillNotDraw(false);
                                int i19 = xw7.v4;
                                int i20 = xw7.m5;
                                if (b6 == 2) {
                                    if (i8 == 0) {
                                        i20 = 321;
                                    }
                                    e = n6f.e(-1, i20, 83);
                                } else {
                                    if (i8 == 0) {
                                        i20 = 273;
                                    }
                                    e = n6f.e(-1, i20, 83);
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
                                    n2c n2cVar = new n2c(this, context, (byte) 0);
                                    ViewGroup[] viewGroupArr2 = this.Q0;
                                    viewGroupArr2[i8] = n2cVar;
                                    n2cVar.setWillNotDraw(false);
                                    viewGroupArr2[i8].setPadding(0, bm.M(3.0f), 0, 0);
                                    viewGroupArr2[i8].setClickable(true);
                                    f3 = 21.0f;
                                    viewGroupArr[i8].addView(viewGroupArr2[i8], n6f.e(-1, 51, 80));
                                    TextView textView3 = new TextView(context);
                                    TextView[] textViewArr = this.O0;
                                    textViewArr[i8] = textView3;
                                    textView3.setTextSize(1, 15.0f);
                                    textViewArr[i8].setTypeface(bm.o());
                                    TextView textView4 = textViewArr[i8];
                                    int i21 = p0c.mf;
                                    r1c.X(textView4, i21, getResourceProvider());
                                    textViewArr[i8].setText(wi6.L0(2131752564));
                                    textViewArr[i8].setGravity(17);
                                    textViewArr[i8].setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
                                    TextView textView5 = textViewArr[i8];
                                    int i22 = p0c.c6;
                                    r1c.R(textView5, p0c.c0(getThemedColor(i22), 0), null, r1c.M(i22), getResourceProvider());
                                    rect = rect2;
                                    viewGroupArr2[i8].addView(textViewArr[i8], n6f.e(-2, -1, 51));
                                    final byte b18 = 0;
                                    textViewArr[i8].setOnClickListener(new View.OnClickListener(this) { // from class: e2c
                                        public final /* synthetic */ k3c b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b19 = b18;
                                            int i23 = i8;
                                            k3c k3cVar = this.b;
                                            switch (b19) {
                                                case 0:
                                                    if (k3cVar.t1 == null) {
                                                        if (i23 == 0) {
                                                            k3cVar.j1 = k3cVar.k1;
                                                            k3cVar.g1(k3cVar.i1, 3, true);
                                                            k3cVar.g1(k3cVar.h1, 2, true);
                                                            k3cVar.g1(k3cVar.g1, 1, true);
                                                            k3cVar.g1(k3cVar.c1, 0, true);
                                                        } else {
                                                            TLRPC.TL_wallPaper tL_wallPaper2 = k3cVar.Z0;
                                                            k3cVar.Y0 = tL_wallPaper2;
                                                            a3c a3cVar2 = k3cVar.z0;
                                                            if (tL_wallPaper2 == null) {
                                                                a3cVar2.setImageDrawable(null);
                                                            } else {
                                                                gu5 b20 = gu5.b(tL_wallPaper2.document);
                                                                String str3 = k3cVar.I1;
                                                                TLRPC.TL_wallPaper tL_wallPaper3 = k3cVar.Y0;
                                                                a3cVar2.i(1, tL_wallPaper3.document.size, b20, null, tL_wallPaper3, str3, null, "jpg");
                                                            }
                                                            k3cVar.L0[1].a(k3cVar.Y0 != null, false);
                                                            float f4 = k3cVar.o1;
                                                            k3cVar.n1 = f4;
                                                            k3cVar.V0.setProgress(f4);
                                                            k3cVar.z0.getImageReceiver().setAlpha(k3cVar.n1);
                                                            k3cVar.p1();
                                                            k3cVar.t1();
                                                        }
                                                        if (k3cVar.b != 2) {
                                                            if (k3cVar.Y0 == null) {
                                                                if (k3cVar.G1) {
                                                                    k3cVar.G1 = false;
                                                                    k3cVar.L0[0].a(false, true);
                                                                    k3cVar.O0();
                                                                }
                                                                k3cVar.r1();
                                                            }
                                                            k3cVar.l1(0, true, true);
                                                            break;
                                                        } else {
                                                            k3cVar.l1(i23, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (k3cVar.t1 == null) {
                                                        if (k3cVar.b != 2) {
                                                            k3cVar.l1(0, true, true);
                                                            break;
                                                        } else {
                                                            k3cVar.l1(i23, false, true);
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
                                    r1c.X(textViewArr2[i8], i21, getResourceProvider());
                                    textViewArr2[i8].setText(wi6.L0(2131754201));
                                    textViewArr2[i8].setGravity(17);
                                    textViewArr2[i8].setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
                                    r1c.R(textViewArr2[i8], p0c.c0(getThemedColor(i22), 0), null, r1c.M(i22), getResourceProvider());
                                    viewGroupArr2[i8].addView(textViewArr2[i8], n6f.e(-2, -1, 53));
                                    TextView textView7 = textViewArr2[i8];
                                    r13 = 1;
                                    final char c = 1 == true ? 1 : 0;
                                    textView7.setOnClickListener(new View.OnClickListener(this) { // from class: e2c
                                        public final /* synthetic */ k3c b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b19 = c;
                                            int i23 = i8;
                                            k3c k3cVar = this.b;
                                            switch (b19) {
                                                case 0:
                                                    if (k3cVar.t1 == null) {
                                                        if (i23 == 0) {
                                                            k3cVar.j1 = k3cVar.k1;
                                                            k3cVar.g1(k3cVar.i1, 3, true);
                                                            k3cVar.g1(k3cVar.h1, 2, true);
                                                            k3cVar.g1(k3cVar.g1, 1, true);
                                                            k3cVar.g1(k3cVar.c1, 0, true);
                                                        } else {
                                                            TLRPC.TL_wallPaper tL_wallPaper2 = k3cVar.Z0;
                                                            k3cVar.Y0 = tL_wallPaper2;
                                                            a3c a3cVar2 = k3cVar.z0;
                                                            if (tL_wallPaper2 == null) {
                                                                a3cVar2.setImageDrawable(null);
                                                            } else {
                                                                gu5 b20 = gu5.b(tL_wallPaper2.document);
                                                                String str3 = k3cVar.I1;
                                                                TLRPC.TL_wallPaper tL_wallPaper3 = k3cVar.Y0;
                                                                a3cVar2.i(1, tL_wallPaper3.document.size, b20, null, tL_wallPaper3, str3, null, "jpg");
                                                            }
                                                            k3cVar.L0[1].a(k3cVar.Y0 != null, false);
                                                            float f4 = k3cVar.o1;
                                                            k3cVar.n1 = f4;
                                                            k3cVar.V0.setProgress(f4);
                                                            k3cVar.z0.getImageReceiver().setAlpha(k3cVar.n1);
                                                            k3cVar.p1();
                                                            k3cVar.t1();
                                                        }
                                                        if (k3cVar.b != 2) {
                                                            if (k3cVar.Y0 == null) {
                                                                if (k3cVar.G1) {
                                                                    k3cVar.G1 = false;
                                                                    k3cVar.L0[0].a(false, true);
                                                                    k3cVar.O0();
                                                                }
                                                                k3cVar.r1();
                                                            }
                                                            k3cVar.l1(0, true, true);
                                                            break;
                                                        } else {
                                                            k3cVar.l1(i23, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (k3cVar.t1 == null) {
                                                        if (k3cVar.b != 2) {
                                                            k3cVar.l1(0, true, true);
                                                            break;
                                                        } else {
                                                            k3cVar.l1(i23, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                } else {
                                    rect = rect2;
                                    r13 = 1;
                                    f3 = 21.0f;
                                }
                                if (i8 == r13) {
                                    TextView textView8 = new TextView(context);
                                    this.g2 = textView8;
                                    textView8.setLines(r13);
                                    this.g2.setSingleLine(r13);
                                    this.g2.setText(wi6.L0(2131753735));
                                    r1c.X(this.g2, p0c.A6, getResourceProvider());
                                    this.g2.setTextSize(r13, 20.0f);
                                    this.g2.setTypeface(bm.o());
                                    this.g2.setPadding(bm.M(f3), bm.M(6.0f), bm.M(f3), bm.M(8.0f));
                                    this.g2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                                    this.g2.setGravity(16);
                                    viewGroupArr[i8].addView(this.g2, n6f.d(-1, 48.0f, 51, 0.0f, 21.0f, 0.0f, 0.0f));
                                    f1c f1cVar = new f1c(context);
                                    this.R0 = f1cVar;
                                    cc6 cc6Var = new cc6(0, false);
                                    this.T0 = cc6Var;
                                    f1cVar.setLayoutManager(cc6Var);
                                    f1c f1cVar2 = this.R0;
                                    i3c i3cVar = new i3c(this, context);
                                    this.S0 = i3cVar;
                                    f1cVar2.setAdapter(i3cVar);
                                    this.R0.i(new ej3((byte) 15));
                                    viewGroupArr[i8].addView(this.R0, n6f.d(-1, 100.0f, 51, 0.0f, 76.0f, 0.0f, 0.0f));
                                    this.R0.setOnItemClickListener(new fe9(this, (byte) 23));
                                    jm5 jm5Var = new jm5(context);
                                    this.U0 = jm5Var;
                                    jm5Var.setText(wi6.L0(2131753730));
                                    viewGroupArr[i8].addView(this.U0, n6f.d(-1, -2.0f, 51, 0.0f, 175.0f, 0.0f, 0.0f));
                                    h01 h01Var = new h01(context, (l2c) getResourceProvider());
                                    this.V0 = h01Var;
                                    h01Var.setProgress(this.n1);
                                    this.V0.setReportChanges(true);
                                    this.V0.setDelegate(new wh8((Object) this, (byte) 25));
                                    viewGroupArr[i8].addView(this.V0, n6f.d(-1, 38.0f, 51, 5.0f, 211.0f, 5.0f, 0.0f));
                                } else {
                                    p pVar = new p(context, this.i0, new o2c(this));
                                    this.X = pVar;
                                    pVar.setResourcesProvider(getResourceProvider());
                                    if (b6 == 1) {
                                        viewGroupArr[i8].addView(this.X, n6f.e(-1, -1, 1));
                                        boolean o = o0cVar4.o();
                                        p pVar2 = this.X;
                                        if (o) {
                                            pVar2.setMinBrightness(0.2f);
                                        } else {
                                            pVar2.setMinBrightness(0.05f);
                                            this.X.setMaxBrightness(0.8f);
                                        }
                                        if (n0cVar != null) {
                                            int i23 = n0cVar.d != 0 ? 2 : 1;
                                            p pVar3 = this.X;
                                            W0(1);
                                            pVar3.f(1, 2, i23, false);
                                            this.X.e(n0cVar.c, 0);
                                            int i24 = n0cVar.d;
                                            if (i24 != 0) {
                                                this.X.e(i24, 1);
                                            }
                                        }
                                    } else {
                                        viewGroupArr[i8].addView(this.X, n6f.d(-1, -1.0f, 1, 0.0f, 0.0f, 0.0f, 48.0f));
                                    }
                                }
                                i8++;
                                rect2 = rect;
                            }
                        }
                        p1();
                        if (!this.z0.getImageReceiver().A()) {
                            this.v0.setBackgroundColor(-16777216);
                        }
                        b8 = 1;
                        if (b6 != 1 && !(this.D1 instanceof kad)) {
                            this.z0.getImageReceiver().B0 = true;
                        }
                    }
                    i5 = 0;
                    String[] strArr3 = new String[i5];
                    int[] iArr3 = new int[i5];
                    this.L0 = new n9d[i5];
                    if (i5 != 0) {
                    }
                    i7 = 0;
                    while (true) {
                        l2cVar = this.a;
                        if (i7 >= i5) {
                        }
                        i7++;
                        b4 = b15;
                        o0cVar = o0cVar3;
                        i4 = 2;
                        b3 = 1;
                    }
                    o0c o0cVar42 = o0cVar;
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
                    if (!this.z0.getImageReceiver().A()) {
                    }
                    b8 = 1;
                    if (b6 != 1) {
                        this.z0.getImageReceiver().B0 = true;
                    }
                } else {
                    if (!(obj instanceof lad) || !"t".equals(((lad) obj).a)) {
                        i5 = i4;
                        String[] strArr32 = new String[i5];
                        int[] iArr32 = new int[i5];
                        this.L0 = new n9d[i5];
                        if (i5 != 0) {
                        }
                        i7 = 0;
                        while (true) {
                            l2cVar = this.a;
                            if (i7 >= i5) {
                            }
                            i7++;
                            b4 = b15;
                            o0cVar = o0cVar3;
                            i4 = 2;
                            b3 = 1;
                        }
                        o0c o0cVar422 = o0cVar;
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
                        if (!this.z0.getImageReceiver().A()) {
                        }
                        b8 = 1;
                        if (b6 != 1) {
                        }
                    }
                    i5 = 0;
                    String[] strArr322 = new String[i5];
                    int[] iArr322 = new int[i5];
                    this.L0 = new n9d[i5];
                    if (i5 != 0) {
                    }
                    i7 = 0;
                    while (true) {
                        l2cVar = this.a;
                        if (i7 >= i5) {
                        }
                        i7++;
                        b4 = b15;
                        o0cVar = o0cVar3;
                        i4 = 2;
                        b3 = 1;
                    }
                    o0c o0cVar4222 = o0cVar;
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
                    if (!this.z0.getImageReceiver().A()) {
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
            n2c n2cVar2 = new n2c(this, context, b8);
            this.m0 = n2cVar2;
            n2cVar2.setWillNotDraw(false);
            n2c n2cVar3 = this.m0;
            this.fragmentView = n2cVar3;
            ViewTreeObserver viewTreeObserver = n2cVar3.getViewTreeObserver();
            ab5 ab5Var = new ab5(this, (byte) 3);
            this.S = ab5Var;
            viewTreeObserver.addOnGlobalLayoutListener(ab5Var);
            yvc yvcVar = new yvc(context);
            this.l0 = yvcVar;
            yvcVar.b(new iw(this, (byte) 5));
            this.l0.setAdapter(new ei5(this, (byte) 4));
            bm.A3(this.l0, getThemedColor(p0c.m8));
            this.m0.addView(this.l0, n6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b6 != 0 ? 48.0f : 0.0f));
            UndoView undoView = new UndoView(this, context);
            this.n0 = undoView;
            undoView.setAdditionalTranslationY(bm.M(51.0f));
            this.m0.addView(this.n0, n6f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            if (b6 != 0) {
                View view = new View(context);
                r1c.h(p0c.P5, getResourceProvider(), view);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, 1, 83);
                layoutParams4.bottomMargin = bm.M(48.0f);
                this.m0.addView(view, layoutParams4);
                FrameLayout frameLayout = new FrameLayout(context);
                this.d0 = frameLayout;
                boolean z5 = this.d;
                if (z5) {
                    int i25 = p0c.X5;
                    frameLayout.setBackgroundColor(z5 ? p0c.D0(i25) : getThemedColor(i25));
                } else {
                    r1c.h(p0c.X5, getResourceProvider(), frameLayout);
                }
                this.m0.addView(this.d0, n6f.e(-1, 48, 83));
                k91 k91Var = new k91(this, context);
                this.c0 = k91Var;
                this.d0.addView(k91Var, n6f.e(22, 8, 17));
                TextView textView9 = new TextView(context);
                this.f0 = textView9;
                textView9.setTextSize(1, 14.0f);
                TextView textView10 = this.f0;
                if (z5) {
                    i9 = p0c.mf;
                    textView10.setTextColor(z5 ? p0c.D0(i9) : getThemedColor(i9));
                } else {
                    i9 = p0c.mf;
                    r1c.X(textView10, i9, getResourceProvider());
                }
                this.f0.setGravity(17);
                this.f0.setBackgroundDrawable(p0c.c0(251658240, 0));
                this.f0.setPadding(bm.M(29.0f), 0, bm.M(29.0f), 0);
                this.f0.setText(wi6.L0(2131752564));
                this.f0.setTypeface(bm.o());
                this.d0.addView(this.f0, n6f.e(-2, -1, 51));
                final byte b19 = 0;
                this.f0.setOnClickListener(new View.OnClickListener(this) { // from class: y1c
                    public final /* synthetic */ k3c b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b142 = b19;
                        k3c k3cVar = this.b;
                        switch (b142) {
                            case 0:
                                k3cVar.Q0(false);
                                break;
                            case 1:
                                k3cVar.a1();
                                break;
                            case 2:
                                k3cVar.e.U(null, null);
                                break;
                            case 3:
                                k3cVar.P0(false);
                                break;
                            default:
                                k3cVar.P0(true);
                                break;
                        }
                    }
                });
                TextView textView11 = new TextView(context);
                this.e0 = textView11;
                textView11.setTextSize(1, 14.0f);
                TextView textView12 = this.e0;
                if (z5) {
                    textView12.setTextColor(z5 ? p0c.D0(i9) : getThemedColor(i9));
                } else {
                    r1c.X(textView12, i9, getResourceProvider());
                }
                this.e0.setGravity(17);
                this.e0.setBackgroundDrawable(p0c.c0(251658240, 0));
                this.e0.setPadding(bm.M(29.0f), 0, bm.M(29.0f), 0);
                this.e0.setText(wi6.L0(2131754201));
                this.e0.setTypeface(bm.o());
                this.d0.addView(this.e0, n6f.e(-2, -1, 53));
                b9 = 1;
                this.e0.setOnClickListener(new View.OnClickListener(this) { // from class: y1c
                    public final /* synthetic */ k3c b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b142 = b9;
                        k3c k3cVar = this.b;
                        switch (b142) {
                            case 0:
                                k3cVar.Q0(false);
                                break;
                            case 1:
                                k3cVar.a1();
                                break;
                            case 2:
                                k3cVar.e.U(null, null);
                                break;
                            case 3:
                                k3cVar.P0(false);
                                break;
                            default:
                                k3cVar.P0(true);
                                break;
                        }
                    }
                });
            } else {
                b9 = 1;
            }
            if (b6 == b9 && !p0c.b1() && n0cVar != null && n0cVar.j != 4294967296L) {
                d1();
            }
            this.k0 = V0();
            h1(true);
            s1(false);
            this.c = new Scroller(getContext());
            tr5Var2 = this.parentLayout;
            if (tr5Var2 != null && tr5Var2.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().G(getThemedColor(p0c.b5));
                if (b6 == 2 && this.L1 != 0) {
                    this.parentLayout.getBottomSheet().u0(-16777216);
                }
            }
            return this.fragmentView;
        }
        z = false;
        this.O1 = z;
        if (z) {
        }
        tr5Var = this.parentLayout;
        if (tr5Var != null) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.o0 = new FrameLayout(context);
        b = 3;
        if (this.O1) {
            bm.h3(new x1c(this, b), 2000L);
        }
        this.actionBar.w().a(0, R.drawable.outline_header_search).M().K(new w2c()).setSearchFieldHint(wi6.L0(2131745426));
        this.actionBar.setBackButtonDrawable(new r97());
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle(wi6.L0(2131743649));
        final byte b122 = 2;
        lnb lnbVar2 = new lnb(b122, context, this);
        this.o0 = lnbVar2;
        r1c.h(p0c.X5, getResourceProvider(), lnbVar2);
        this.o0.addView(this.actionBar, n6f.c(-2.0f, -1));
        bi9 bi9Var3 = new bi9(context);
        this.p0 = bi9Var3;
        bi9Var3.setVerticalScrollBarEnabled(true);
        this.p0.setItemAnimator(null);
        this.p0.setLayoutAnimation(null);
        this.p0.setLayoutManager(new cc6(1, false));
        this.p0.setVerticalScrollbarPosition(!wi6.a0 ? 1 : 2);
        bi9 bi9Var22 = this.p0;
        b2 = this.b;
        bi9Var22.setPadding(0, 0, 0, bm.M(b2 == 0 ? 12.0f : 0.0f));
        this.p0.setOnItemClickListener(new m5(b11));
        this.o0.addView(this.p0, n6f.e(-1, -1, 51));
        wt4 wt4Var2 = new wt4(context, this.resourceProvider);
        this.r0 = wt4Var2;
        wt4Var2.setImageResource(R.drawable.floating_pencil);
        this.o0.addView(this.r0, wt4.b());
        o82 o82Var2 = new o82(context);
        this.q0 = o82Var2;
        this.p0.setAdapter(o82Var2);
        this.v0 = new m7(b, context, this);
        this.x0 = new g3c(this, context);
        this.u0 = createActionBar(context);
        if (bm.S1()) {
        }
        this.u0.setBackButtonDrawable(new pe0(false));
        this.u0.setActionBarMenuOnItemClick(new z2c(this));
        i = 0;
        while (true) {
            a3cVarArr = this.y0;
            if (i < 2) {
            }
            a3cVarArr[i] = new a3c(this, (Activity) getContext());
            this.v0.addView(a3cVarArr[i], n6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
            i++;
        }
        a3c a3cVar2 = a3cVarArr[0];
        this.z0 = a3cVar2;
        a3cVar2.setVisibility(0);
        a3cVarArr[1].setVisibility(8);
        if (b2 == 2) {
        }
        z2 = this.x0.e;
        byte b132 = 5;
        o0c o0cVar22 = this.g0;
        if (!z2) {
        }
        this.w0 = new f2c(this, context);
        g2c g2cVar2 = new g2c(this);
        g2cVar2.C = false;
        this.w0.setItemAnimator(g2cVar2);
        this.w0.setVerticalScrollBarEnabled(true);
        this.w0.setOverScrollMode(2);
        f2c f2cVar3 = this.w0;
        if (b2 != 2) {
        }
        this.w0.setClipToPadding(false);
        this.w0.setLayoutManager(new cc6(1, true));
        this.w0.setVerticalScrollbarPosition(!wi6.a0 ? 1 : 2);
        m7 m7Var2 = this.v0;
        f2c f2cVar22 = this.w0;
        if (b2 != 1) {
        }
        this.w0.setOnScrollListener(new kab(this, b132));
        this.v0.addView(this.u0, n6f.c(-2.0f, i3));
        aad aadVar2 = new aad(context);
        this.x1 = aadVar2;
        aadVar2.n = new z1c(this, b122);
        n0c n0cVar2 = this.w;
        if (b2 != 1) {
        }
        if (b2 != 2) {
        }
        Rect rect22 = new Rect();
        Drawable e22 = o40.e(context, R.drawable.sheet_shadow_round);
        this.r = e22;
        e22.getPadding(rect22);
        Drawable drawable3 = this.r;
        int themedColor2 = getThemedColor(p0c.X5);
        this.s = themedColor2;
        drawable3.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
        nu9.p(new TextPaint(1), bm.M(14.0f));
        obj = this.D1;
        if (b2 != 1) {
        }
        if (obj instanceof kad) {
        }
        i5 = 3;
        String[] strArr3222 = new String[i5];
        int[] iArr3222 = new int[i5];
        this.L0 = new n9d[i5];
        if (i5 != 0) {
        }
        i7 = 0;
        while (true) {
            l2cVar = this.a;
            if (i7 >= i5) {
            }
            i7++;
            b4 = b15;
            o0cVar = o0cVar3;
            i4 = 2;
            b3 = 1;
        }
        o0c o0cVar42222 = o0cVar;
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
        if (!this.z0.getImageReceiver().A()) {
        }
        b8 = 1;
        if (b6 != 1) {
        }
        this.w0.setAdapter(this.x0);
        n2c n2cVar22 = new n2c(this, context, b8);
        this.m0 = n2cVar22;
        n2cVar22.setWillNotDraw(false);
        n2c n2cVar32 = this.m0;
        this.fragmentView = n2cVar32;
        ViewTreeObserver viewTreeObserver2 = n2cVar32.getViewTreeObserver();
        ab5 ab5Var2 = new ab5(this, (byte) 3);
        this.S = ab5Var2;
        viewTreeObserver2.addOnGlobalLayoutListener(ab5Var2);
        yvc yvcVar2 = new yvc(context);
        this.l0 = yvcVar2;
        yvcVar2.b(new iw(this, (byte) 5));
        this.l0.setAdapter(new ei5(this, (byte) 4));
        bm.A3(this.l0, getThemedColor(p0c.m8));
        this.m0.addView(this.l0, n6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b6 != 0 ? 48.0f : 0.0f));
        UndoView undoView2 = new UndoView(this, context);
        this.n0 = undoView2;
        undoView2.setAdditionalTranslationY(bm.M(51.0f));
        this.m0.addView(this.n0, n6f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        if (b6 != 0) {
        }
        if (b6 == b9) {
            d1();
        }
        this.k0 = V0();
        h1(true);
        s1(false);
        this.c = new Scroller(getContext());
        tr5Var2 = this.parentLayout;
        if (tr5Var2 != null) {
            this.parentLayout.getBottomSheet().G(getThemedColor(p0c.b5));
            if (b6 == 2) {
                this.parentLayout.getBottomSheet().u0(-16777216);
            }
        }
        return this.fragmentView;
    }

    public final void d1() {
        e1(2, true);
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        byte b = 1;
        if (i == xw7.v3) {
            if (this.L1 == ((Long) objArr[2]).longValue()) {
                this.X1 = (TL_stories.TL_premium_boostsStatus) objArr[0];
                n1(true);
                return;
            }
            return;
        }
        if (i == xw7.q4) {
            bi9 bi9Var = this.p0;
            if (bi9Var != null) {
                int childCount = bi9Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.p0.getChildAt(i3);
                    if (childAt instanceof ii3) {
                        ((ii3) childAt).h0(0, true);
                    }
                }
                return;
            }
            return;
        }
        if (i == xw7.r4) {
            f2c f2cVar = this.w0;
            if (f2cVar != null) {
                f2cVar.n1();
                return;
            }
            return;
        }
        if (i == xw7.H4) {
            if (this.v0 != null) {
                h1(true);
                return;
            }
            return;
        }
        if (i == xw7.n4) {
            Object obj = this.D1;
            if (obj instanceof lad) {
                lad ladVar = (lad) obj;
                if (ladVar.a == null) {
                    ladVar.a = (String) objArr[0];
                    return;
                }
                return;
            }
            return;
        }
        long j = 0;
        if (i != xw7.m4) {
            if (i != xw7.C5 || this.L1 == 0) {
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
                n0c n0cVar = this.w;
                if (n0cVar != null && (str = n0cVar.o) != null && str.equals(wallPaper.slug)) {
                    this.Y0 = (TLRPC.TL_wallPaper) wallPaper;
                    h1(false);
                    p1();
                } else if (n0cVar == null) {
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
        i3c i3cVar = this.S0;
        if (i3cVar != null) {
            i3cVar.f();
        }
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) arrayList.get(i5);
            if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                j = uz6.s(j, wallPaper2.id);
            }
        }
        TLMethod_account_getWallPapers tLMethod_account_getWallPapers = new TLMethod_account_getWallPapers();
        tLMethod_account_getWallPapers.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_getWallPapers, new d2c(this, b)), this.classGuid);
    }

    public final void e1(int i, boolean z) {
        n0c n0cVar;
        int i2;
        if (getParentActivity() == null || this.n == i || this.t1 != null || (n0cVar = this.w) == null) {
            return;
        }
        if (z && i == 2 && (p0c.b1() || n0cVar.j == 4294967296L)) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = wi6.M0(2131752525, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            if (!p0c.b1() || (p0c.b1() && p0c.I.j0.d != 0)) {
                deVar.U = wi6.M0(2131752524, null);
                alertDialog$Builder.j(wi6.M0(2131745707, null), new z1c(this, (byte) 5));
                alertDialog$Builder.g(wi6.M0(2131751727, null), new z1c(this, (byte) 6));
            } else {
                deVar.U = wi6.M0(2131752504, null);
                alertDialog$Builder.j(wi6.M0(2131752527, null), new z1c(this, (byte) 7));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            }
            showDialog(deVar);
            return;
        }
        int i3 = this.n;
        this.n = i;
        if (i == 1) {
            i2 = i3;
            this.h.setText(wi6.M0(2131751971, null));
            int i4 = n0cVar.d != 0 ? 2 : 1;
            p pVar = this.X;
            W0(1);
            pVar.f(1, 2, i4, false);
            this.X.e(n0cVar.c, 0);
            int i5 = n0cVar.d;
            if (i5 != 0) {
                this.X.e(i5, 1);
            }
            if (i2 == 2 || (i2 == 3 && n0cVar.g != 0)) {
                this.x0.s(0);
            }
        } else if (i != 2) {
            if (i == 3) {
                this.h.setText(wi6.M0(2131751970, null));
                int i6 = n0cVar.f != 0 ? n0cVar.h != 0 ? 4 : n0cVar.g != 0 ? 3 : 2 : 1;
                p pVar2 = this.X;
                W0(3);
                pVar2.f(2, 4, i6, true);
                this.X.e(n0cVar.h, 3);
                this.X.e(n0cVar.g, 2);
                this.X.e(n0cVar.f, 1);
                p pVar3 = this.X;
                int i7 = n0cVar.e;
                if (i7 == 0) {
                    i7 = n0cVar.c;
                }
                pVar3.e(i7, 0);
                this.M0[1].b(0, n0cVar.e);
                this.M0[1].b(1, n0cVar.f);
                this.M0[1].b(2, n0cVar.g);
                this.M0[1].b(3, n0cVar.h);
                if (n0cVar.g != 0) {
                    g3c g3cVar = this.x0;
                    if (i3 == 1) {
                        g3cVar.i(0);
                    } else {
                        g3cVar.g(0);
                    }
                } else if (i3 == 2) {
                    this.x0.s(0);
                }
                this.w0.C0(0, bm.M(60.0f), null);
                k1();
            }
            i2 = i3;
        } else {
            this.h.setText(wi6.M0(2131751972, null));
            int themedColor = getThemedColor(p0c.ye);
            int i8 = p0c.ze;
            int themedColor2 = p0c.d1(i8) ? getThemedColor(i8) : 0;
            int i9 = p0c.Ae;
            int themedColor3 = p0c.d1(i9) ? getThemedColor(i9) : 0;
            int i10 = p0c.Be;
            int themedColor4 = p0c.d1(i10) ? getThemedColor(i10) : 0;
            long j = n0cVar.k;
            int i11 = (int) j;
            if (i11 == 0 && j != 0) {
                themedColor2 = 0;
            }
            long j2 = n0cVar.l;
            int i12 = (int) j2;
            if (i12 == 0 && j2 != 0) {
                themedColor3 = 0;
            }
            long j3 = n0cVar.m;
            int i13 = (int) j3;
            if (i13 == 0 && j3 != 0) {
                themedColor4 = 0;
            }
            int i14 = (int) n0cVar.j;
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
            if (i2 == 1 || n0cVar.g == 0) {
                this.x0.i(0);
            } else {
                this.x0.g(0);
            }
            this.w0.C0(0, bm.M(60.0f), null);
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
        a3c[] a3cVarArr = this.y0;
        a3c a3cVar = a3cVarArr[0];
        a3c a3cVar2 = a3cVarArr[1];
        a3cVarArr[0] = a3cVar2;
        a3cVarArr[1] = a3cVar;
        this.v0.removeView(a3cVar2);
        this.v0.addView(a3cVarArr[0], this.v0.indexOfChild(a3cVarArr[1]) + 1);
        a3c a3cVar3 = a3cVarArr[0];
        this.z0 = a3cVar3;
        a3cVar3.setBackground(a3cVarArr[1].getBackground());
        this.z0.getImageReceiver().o1 = new PorterDuffColorFilter(this.l1, this.u1);
        s1(false);
        q1();
        a3cVarArr[1].setVisibility(0);
        a3cVarArr[1].setAlpha(1.0f);
        this.z0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.e2 = ofFloat;
        ofFloat.addUpdateListener(new lf0(this, (byte) 14));
        this.e2.addListener(new p2c(this, (byte) 0));
        this.e2.setInterpolator(a73.f);
        this.e2.setDuration(300L);
        this.e2.start();
        this.z0.getImageReceiver().s1 = (short) 300;
        this.z0.getImageReceiver().X(gu5.b(tL_wallPaper.document), this.I1, null, null, null, tL_wallPaper.document.size, "jpg", tL_wallPaper, 1);
        this.z0.f();
        this.Y0 = tL_wallPaper;
        this.G1 = this.L0[2].w;
        p1();
    }

    public final void g1(int i, int i2, boolean z) {
        cp7 cp7Var;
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
                n9d[] n9dVarArr = this.L0;
                if (i3 >= n9dVarArr.length) {
                    break;
                }
                n9d n9dVar = n9dVarArr[i3];
                if (n9dVar != null) {
                    n9dVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.e1 != 0) {
            if (this.V0 != null && p0c.I.o()) {
                this.V0.setTwoSided(true);
            }
            Drawable background = this.z0.getBackground();
            if (background instanceof cp7) {
                cp7Var = (cp7) background;
            } else {
                cp7Var = new cp7();
                cp7Var.t(this.z0);
                if (this.F1) {
                    cp7Var.p(false);
                }
            }
            cp7 cp7Var2 = cp7Var;
            cp7Var2.q(true, this.b1, this.d1, this.e1, this.f1);
            this.z0.setBackground(cp7Var2);
            this.l1 = cp7.g(this.b1, this.d1, this.e1, this.f1);
            this.m1 = 754974720;
        } else if (this.d1 != 0) {
            this.z0.setBackground(new GradientDrawable(hf0.c(this.j1), new int[]{this.b1, this.d1}));
            int X0 = bm.X0(bm.y0(this.b1, this.d1), false);
            this.m1 = X0;
            this.l1 = X0;
        } else {
            this.z0.setBackgroundColor(this.b1);
            int X02 = bm.X0(this.b1, false);
            this.m1 = X02;
            this.l1 = X02;
        }
        int i4 = p0c.Wc;
        boolean d1 = p0c.d1(i4);
        l2c l2cVar = this.a;
        if (!d1 || (this.z0.getBackground() instanceof cp7)) {
            l2cVar.k(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        } else if (p0c.r0() instanceof cp7) {
            getThemedColor(i4);
            l2cVar.k(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        }
        ImageView imageView = this.H0;
        if (imageView != null) {
            r1c.s(imageView, p0c.Tc, l2cVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.I0;
        if (imageView2 != null) {
            r1c.s(imageView2, p0c.Tc, l2cVar, PorterDuff.Mode.MULTIPLY);
        }
        a3c a3cVar = this.z0;
        if (a3cVar != null) {
            a3cVar.getImageReceiver().o1 = new PorterDuffColorFilter(this.l1, this.u1);
            this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
            this.z0.invalidate();
            if (p0c.I.o() && (this.z0.getBackground() instanceof cp7)) {
                h01 h01Var = this.V0;
                if (h01Var != null) {
                    h01Var.setTwoSided(true);
                }
                if (this.n1 < 0.0f) {
                    this.z0.getImageReceiver().U(((cp7) this.z0.getBackground()).h);
                }
            } else {
                this.z0.getImageReceiver().U(null);
                h01 h01Var2 = this.V0;
                if (h01Var2 != null) {
                    h01Var2.setTwoSided(false);
                }
            }
            h01 h01Var3 = this.V0;
            if (h01Var3 != null) {
                h01Var3.setProgress(this.n1);
            }
        }
        f2c f2cVar = this.w0;
        if (f2cVar != null) {
            f2cVar.n1();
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

    @Override // mt3
    public final int getObserverTag() {
        return this.v1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final k0c getResourceProvider() {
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
        Drawable r0;
        a3c a3cVar;
        ImageView imageView;
        ImageView imageView2;
        ColorDrawable colorDrawable;
        cp7 cp7Var;
        n0c n0cVar = this.w;
        byte b = 0;
        byte b2 = this.b;
        if (b2 == 0 && n0cVar == null) {
            this.z0.setBackground(p0c.q0());
        } else {
            if (b2 == 2) {
                Object obj = this.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
                    TLRPC.PhotoSize y = z ? uf4.y(tL_wallPaper.document.thumbs, 100, false, null, false) : null;
                    BitmapDrawable bitmapDrawable = y instanceof TLRPC.TL_photoStrippedSize ? new BitmapDrawable(fu5.B("b", y.bytes)) : null;
                    a3c a3cVar2 = this.z0;
                    a3cVar2.a.X(gu5.b(tL_wallPaper.document), this.I1, gu5.c(y, tL_wallPaper.document), "100_100_b", bitmapDrawable, tL_wallPaper.document.size, "jpg", tL_wallPaper, 1);
                    a3cVar2.f();
                } else if (obj instanceof kad) {
                    kad kadVar = (kad) obj;
                    int i4 = kadVar.f;
                    int i5 = kadVar.e;
                    int i6 = kadVar.d;
                    int i7 = kadVar.c;
                    int i8 = kadVar.b;
                    this.j1 = i4;
                    g1(i8, 0, false);
                    if (i7 != 0) {
                        g1(i7, 1, false);
                    }
                    g1(i6, 2, false);
                    g1(i5, 3, false);
                    TLRPC.TL_wallPaper tL_wallPaper2 = this.Y0;
                    if (tL_wallPaper2 != null) {
                        a3c a3cVar3 = this.z0;
                        gu5 b3 = gu5.b(tL_wallPaper2.document);
                        String str = this.I1;
                        TLRPC.TL_wallPaper tL_wallPaper3 = this.Y0;
                        a3cVar3.i(1, tL_wallPaper3.document.size, b3, null, tL_wallPaper3, str, null, "jpg");
                    } else if ("d".equals(kadVar.a)) {
                        Point point = bm.q;
                        this.z0.setImageBitmap(usb.d(R.raw.default_pattern, Math.min(point.x, point.y), Math.max(point.x, point.y), Build.VERSION.SDK_INT >= 29 ? 1459617792 : cp7.g(i8, i7, i6, i5)));
                    }
                } else if (obj instanceof lad) {
                    Bitmap bitmap = this.E1;
                    if (bitmap != null) {
                        this.z0.setImageBitmap(bitmap);
                    } else {
                        lad ladVar = (lad) obj;
                        File file = ladVar.e;
                        if (file != null) {
                            this.z0.p(file.getAbsolutePath(), this.I1, null);
                        } else {
                            File file2 = ladVar.d;
                            if (file2 != null) {
                                this.z0.p(file2.getAbsolutePath(), this.I1, null);
                            } else if ("t".equals(ladVar.a)) {
                                this.z0.setImageDrawable(p0c.Y0(false));
                            } else {
                                int i9 = ladVar.b;
                                if (i9 != 0) {
                                    this.z0.setImageResource(i9);
                                }
                            }
                        }
                    }
                } else if (obj instanceof bw6) {
                    bw6 bw6Var = (bw6) obj;
                    TLRPC.Photo photo = bw6Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize y2 = uf4.y(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize y3 = uf4.y(bw6Var.K.sizes, this.J1, true, null, false);
                        TLRPC.PhotoSize photoSize = y3 != y2 ? y3 : null;
                        this.z0.i(1, photoSize != null ? photoSize.size : 0, gu5.i(photoSize, bw6Var.K), gu5.i(y2, bw6Var.K), bw6Var, this.I1, "100_100_b", "jpg");
                    } else {
                        a3c a3cVar4 = this.z0;
                        String str2 = bw6Var.C;
                        String str3 = this.I1;
                        String str4 = bw6Var.D;
                        a3cVar4.getClass();
                        a3cVar4.l(gu5.g(str2), str3, gu5.g(str4), "100_100_b", null, null, 0, null);
                    }
                }
            } else if (n0cVar == null) {
                this.z0.setBackground(p0c.q0());
            } else {
                df0 df0Var = this.w1;
                if (df0Var != null) {
                    df0Var.dispose();
                    this.w1 = null;
                }
                int C0 = p0c.C0(p0c.ye);
                int i10 = (int) n0cVar.j;
                int i11 = i10 != 0 ? i10 : C0;
                int C02 = p0c.C0(p0c.ze);
                long j = n0cVar.k;
                int i12 = (int) j;
                if (i12 != 0) {
                    C02 = i12;
                } else if (j != 0) {
                    C02 = 0;
                }
                int C03 = p0c.C0(p0c.Ae);
                long j2 = n0cVar.l;
                int i13 = (int) j2;
                if (i13 != 0) {
                    C03 = i13;
                } else if (j2 != 0) {
                    C03 = 0;
                }
                int C04 = p0c.C0(p0c.Be);
                long j3 = n0cVar.m;
                int i14 = (int) j3;
                if (i14 != 0) {
                    C04 = i14;
                } else if (j3 != 0) {
                    i = 0;
                    if (!TextUtils.isEmpty(n0cVar.o) || p0c.b1()) {
                        i2 = C02;
                        i3 = C03;
                        r0 = p0c.r0();
                        if (r0 != null) {
                            if (r0 instanceof cp7) {
                                ((cp7) r0).t(this.z0);
                            }
                            this.z0.setBackground(r0);
                        }
                    } else {
                        if (C03 != 0) {
                            Drawable background = this.z0.getBackground();
                            if (background instanceof cp7) {
                                cp7Var = (cp7) background;
                            } else {
                                cp7Var = new cp7();
                                cp7Var.t(this.z0);
                                if (this.F1) {
                                    cp7Var.p(false);
                                }
                            }
                            cp7 cp7Var2 = cp7Var;
                            i2 = C02;
                            i3 = C03;
                            cp7Var2.q(true, i11, i2, i3, i);
                            colorDrawable = cp7Var2;
                        } else {
                            i2 = C02;
                            i3 = C03;
                            if (i2 != 0) {
                                hf0 hf0Var = new hf0(hf0.c(n0cVar.n), new int[]{i11, i2});
                                this.w1 = hf0Var.f(mnd.S0(3), new t2c(this, b), 100L);
                                colorDrawable = hf0Var;
                            } else {
                                colorDrawable = new ColorDrawable(i11);
                            }
                        }
                        this.z0.setBackground(colorDrawable);
                        TLRPC.TL_wallPaper tL_wallPaper4 = this.Y0;
                        if (tL_wallPaper4 != null) {
                            a3c a3cVar5 = this.z0;
                            gu5 b4 = gu5.b(tL_wallPaper4.document);
                            String str5 = this.I1;
                            TLRPC.TL_wallPaper tL_wallPaper5 = this.Y0;
                            a3cVar5.i(1, tL_wallPaper5.document.size, b4, null, tL_wallPaper5, str5, null, "jpg");
                        }
                    }
                    if (i2 != 0) {
                        int X0 = bm.X0(i11, false);
                        this.m1 = X0;
                        this.l1 = X0;
                    } else if (i3 != 0) {
                        this.l1 = cp7.g(i11, i2, i3, i);
                        this.m1 = 754974720;
                    } else {
                        int X02 = bm.X0(bm.y0(i11, i2), false);
                        this.m1 = X02;
                        this.l1 = X02;
                    }
                    a3cVar = this.z0;
                    if (a3cVar != null) {
                        a3cVar.getImageReceiver().o1 = new PorterDuffColorFilter(this.l1, this.u1);
                        this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
                        this.z0.invalidate();
                        if (p0c.I.o() && (this.z0.getBackground() instanceof cp7)) {
                            h01 h01Var = this.V0;
                            if (h01Var != null) {
                                h01Var.setTwoSided(true);
                            }
                            if (this.n1 < 0.0f) {
                                this.z0.getImageReceiver().U(((cp7) this.z0.getBackground()).h);
                            }
                        } else {
                            this.z0.getImageReceiver().U(null);
                            h01 h01Var2 = this.V0;
                            if (h01Var2 != null) {
                                h01Var2.setTwoSided(false);
                            }
                        }
                        h01 h01Var3 = this.V0;
                        if (h01Var3 != null) {
                            h01Var3.setProgress(this.n1);
                        }
                    }
                    if (this.L0 != null) {
                        int i15 = 0;
                        while (true) {
                            n9d[] n9dVarArr = this.L0;
                            if (i15 >= n9dVarArr.length) {
                                break;
                            }
                            n9dVarArr[i15].b(0, i11);
                            this.L0[i15].b(1, i2);
                            this.L0[i15].b(2, i3);
                            this.L0[i15].b(3, i);
                            i15++;
                        }
                    }
                    imageView = this.H0;
                    l2c l2cVar = this.a;
                    if (imageView != null) {
                        r1c.s(imageView, p0c.Tc, l2cVar, PorterDuff.Mode.MULTIPLY);
                    }
                    imageView2 = this.I0;
                    if (imageView2 != null) {
                        r1c.s(imageView2, p0c.Tc, l2cVar, PorterDuff.Mode.MULTIPLY);
                    }
                    Y0();
                }
                i = C04;
                if (TextUtils.isEmpty(n0cVar.o)) {
                }
                i2 = C02;
                i3 = C03;
                r0 = p0c.r0();
                if (r0 != null) {
                }
                if (i2 != 0) {
                }
                a3cVar = this.z0;
                if (a3cVar != null) {
                }
                if (this.L0 != null) {
                }
                imageView = this.H0;
                l2c l2cVar2 = this.a;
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

    public final void j1(im1 im1Var) {
        float f;
        if (this.z0 == null) {
            return;
        }
        tja tjaVar = this.a.c.a[0];
        Bitmap bitmap = tjaVar.g;
        if (bitmap == null || tjaVar.h != null) {
            f = this.Z1 + 0.0f;
        } else {
            float width = bitmap.getWidth();
            f = ((this.z0.getMeasuredWidth() - (Math.max(this.z0.getMeasuredWidth() / width, this.z0.getMeasuredHeight() / bitmap.getHeight()) * width)) / 2.0f) + this.Z1 + 0.0f;
        }
        im1Var.f0(im1Var.getY() - ((-this.z0.K) + 0.0f), f, this.O1 ? this.p1 * this.q1 : 0.0f, this.z0.getMeasuredHeight());
    }

    public final void k1() {
        if (this.v0 == null || this.M0 == null || this.w.g == 0) {
            return;
        }
        SharedPreferences e1 = pk7.e1();
        if (e1.getBoolean("bganimationhint", false)) {
            return;
        }
        if (this.C0 == null) {
            jn5 jn5Var = new jn5(getParentActivity(), 8);
            this.C0 = jn5Var;
            jn5Var.setShowingDuration(5000L);
            this.C0.setAlpha(0.0f);
            this.C0.setVisibility(4);
            this.C0.setText(wi6.M0(2131753737, null));
            this.C0.setExtraTranslationY(bm.M(6.0f));
            this.m0.addView(this.C0, n6f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        bm.h3(new ijb((Object) this, (Object) e1, (byte) 16), 500L);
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
            h01 h01Var = this.V0;
            if (!h01Var.N) {
                float f = this.n1;
                if (f < 0.0f) {
                    float f2 = -f;
                    this.n1 = f2;
                    h01Var.setProgress(f2);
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
                    bm.x1(this.X.F[1]);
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
                    bm.x1(this.X.F[1]);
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
                arrayList2.add(ObjectAnimator.ofFloat(this.w0, (Property<f2c, Float>) View.TRANSLATION_Y, i == 1 ? -bm.M(21.0f) : 0.0f));
                n9d n9dVar = this.L0[2];
                Property property = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(n9dVar, (Property<n9d, Float>) property, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.L0[0], (Property<n9d, Float>) property, z3 ? 0.0f : 1.0f));
                if (i == 1) {
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property, 0.0f, 1.0f));
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i5], (Property<FrameLayout, Float>) property, 0.0f));
                }
                bm.x1(this.X.F[1]);
            } else if (b == 2) {
                f2c f2cVar = this.w0;
                Property property2 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(f2cVar, (Property<f2c, Float>) property2, bm.M((this.C1 == null ? 0 : 58) + 72) + (-frameLayoutArr[i].getMeasuredHeight()) + (X0() ? bm.n : 0)));
                n9d n9dVar2 = this.L0[2];
                Property property3 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(n9dVar2, (Property<n9d, Float>) property3, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.L0[0], (Property<n9d, Float>) property3, z3 ? 0.0f : 1.0f));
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
                bm.x1(this.X.F[1]);
            }
        } else {
            f2c f2cVar2 = this.w0;
            Property property4 = View.TRANSLATION_Y;
            arrayList2.add(ObjectAnimator.ofFloat(f2cVar2, (Property<f2c, Float>) property4, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property4, r6.getMeasuredHeight()));
            n9d n9dVar3 = this.L0[0];
            Property property5 = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(n9dVar3, (Property<n9d, Float>) property5, 1.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.L0[2], (Property<n9d, Float>) property5, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.z0, (Property<a3c, Float>) property5, 1.0f));
        }
        this.t1.playTogether(arrayList2);
        this.t1.addListener(new s2c(this, z, i5, i, z3));
        this.t1.setInterpolator(a73.g);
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
        pi1 pi1Var = new pi1(this, getParentActivity(), canvas, (this.Q1.getMeasuredWidth() / 2.0f) + f, (this.Q1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 2);
        this.j2 = pi1Var;
        pi1Var.setOnTouchListener(new s52((byte) 24));
        this.k2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.l2 = ofFloat;
        ofFloat.addUpdateListener(new qi1(this, (byte) 3));
        this.l2.addListener(new p2c(this, (byte) 4));
        this.l2.setDuration(400L);
        this.l2.setInterpolator(fw3.e);
        this.l2.start();
        frameLayout.addView(this.j2, new ViewGroup.LayoutParams(-1, -1));
        bm.g3(new x1c(this, (byte) 2));
    }

    public final void n1(boolean z) {
        long j = this.L1;
        if (j > 0) {
            this.B1.c(wi6.M0(2131754197, null));
            return;
        }
        if (j >= 0) {
            this.B1.c(wi6.M0(2131754199, null));
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.L1));
        b3c b3cVar = this.B1;
        byte b = 1;
        if (M0 == null) {
            b3cVar.c(wi6.a0(null, null, 2131754198, wi6.M0(2131754900, null).toLowerCase()));
            return;
        }
        b3cVar.c(wi6.a0(null, null, 2131754198, M0.title));
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X1;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < U0()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
            gp2 gp2Var = this.s1;
            if (gp2Var == null) {
                gp2Var = new gp2(R.drawable.mini_switch_lock, 0);
                this.s1 = gp2Var;
                gp2Var.n = 1;
            }
            spannableStringBuilder.setSpan(gp2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) wi6.G(U0(), "ReactionLevelRequiredBtn", new Object[0]));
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
        getMessagesController().G0().a(this.L1, new a2c(this, b));
    }

    public final void o1() {
        if (this.H1 && this.y1 == null) {
            Bitmap bitmap = this.E1;
            if (bitmap != null) {
                this.z1 = bitmap;
                this.y1 = Utilities.e(bitmap);
            } else {
                ImageReceiver imageReceiver = this.z0.getImageReceiver();
                if (imageReceiver.D() || imageReceiver.n0 != null) {
                    this.z1 = imageReceiver.m();
                    this.y1 = Utilities.e(imageReceiver.m());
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
        tr5 tr5Var = this.parentLayout;
        if (tr5Var == null || tr5Var.getBottomSheet() == null) {
            return;
        }
        this.parentLayout.getBottomSheet().G(getThemedColor(p0c.b5));
        if (this.b != 2 || this.L1 == 0) {
            return;
        }
        this.parentLayout.getBottomSheet().u0(-16777216);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        xw7.f(this.currentAccount).b(this, xw7.v3);
        xw7.e().b(this, xw7.q4);
        xw7.e().b(this, xw7.r4);
        getNotificationCenter().b(this, xw7.C5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            xw7.e().b(this, xw7.H4);
        }
        if (b == 2 || b == 1) {
            p0c.N = true;
        }
        if (b == 0 && this.w == null) {
            this.G1 = p0c.f0;
        } else {
            Point point = bm.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / bm.p));
            sb.append("_");
            this.I1 = nu9.l(sb, (int) (max / bm.p), "_f");
            this.J1 = Math.max(point.x, point.y);
            xw7.e().b(this, xw7.n4);
            xw7.e().b(this, xw7.m4);
            this.v1 = ot3.q(this.currentAccount).k();
            if (this.W0 == null) {
                this.W0 = new ArrayList();
                en7.a0(this.currentAccount).o0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        xw7.f(this.currentAccount).n(this, xw7.v3);
        xw7.e().n(this, xw7.q4);
        xw7.e().n(this, xw7.r4);
        getNotificationCenter().n(this, xw7.C5);
        n2c n2cVar = this.m0;
        if (n2cVar != null && this.S != null) {
            n2cVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.S);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.r1 == null) {
            bm.g3(new g4b((byte) 9));
        }
        int i = xw7.H4;
        if (b == 2) {
            Bitmap bitmap = this.y1;
            if (bitmap != null) {
                bitmap.recycle();
                this.y1 = null;
            }
            this.a.k(null, null, null);
            xw7.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            xw7.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            xw7.e().n(this, xw7.n4);
            xw7.e().n(this, xw7.m4);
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
        p0c.b = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        o82 o82Var = this.q0;
        if (o82Var != null) {
            o82Var.f();
        }
        g3c g3cVar = this.x0;
        if (g3cVar != null) {
            g3cVar.f();
        }
        if (this.G1) {
            this.x1.b(true);
        }
        p0c.b = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            T0();
            try {
                yvc yvcVar = this.l0;
                if (yvcVar != null) {
                    bm.A3(yvcVar, getThemedColor(p0c.m8));
                }
                h01 h01Var = this.V0;
                if (h01Var != null) {
                    h01Var.setOuterColor(getThemedColor(p0c.Ej));
                    this.V0.invalidate();
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (z || this.b != 2) {
            return;
        }
        this.a.k(null, null, null);
        xw7.e().k(xw7.H4, new Object[0]);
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
            String t = uf4.t(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(t)) {
                return;
            }
            uf4.I(this.currentAccount);
            File M = uf4.M(tL_wallPaper.document, null, true, true);
            j = tL_wallPaper.document.size;
            str = t;
            file = M;
        } else {
            if (!(obj instanceof bw6)) {
                return;
            }
            bw6 bw6Var = (bw6) obj;
            TLRPC.Photo photo = bw6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize y = uf4.y(photo.sizes, this.J1, true, null, false);
                uf4.I(this.currentAccount);
                file = uf4.M(y, null, true, true);
                str = uf4.t(null, y);
                i = y.size;
            } else {
                file = fu5.w(bw6Var.C);
                str = file.getName();
                i = bw6Var.G;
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
            ot3.q(i2).v(this);
            this.z0.invalidate();
            if (b == 2) {
                if (j == 0 || this.L1 != 0) {
                    this.u0.setSubtitle(null);
                } else {
                    this.u0.setSubtitle(bm.j0(j, false, false));
                }
            }
        } else {
            ot3.q(i2).a(str, null, this);
            if (b == 2 && this.L1 == 0) {
                this.u0.setSubtitle(wi6.M0(2131748447, null));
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
        b3c b3cVar = this.B1;
        if (b3cVar != null) {
            b3cVar.setAlpha(exists ? 1.0f : 0.5f);
        }
        b3c b3cVar2 = this.C1;
        if (b3cVar2 != null) {
            b3cVar2.setAlpha(exists ? 1.0f : 0.5f);
        }
    }

    public final void q1() {
        this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
        this.z0.invalidate();
        this.R0.n1();
        if (this.n1 >= 0.0f) {
            this.z0.getImageReceiver().U(null);
        } else {
            if (Build.VERSION.SDK_INT >= 29) {
                this.z0.getImageReceiver().O(null);
            }
            if (this.z0.getBackground() instanceof cp7) {
                this.z0.getImageReceiver().U(((cp7) this.z0.getBackground()).h);
            }
        }
        this.a.k(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        Y0();
    }

    public final void r1() {
        byte b = this.b;
        if (b == 1 || b == 2) {
            if (this.Y0 == null && (this.D1 instanceof kad)) {
                this.L0[2].a(false, true);
            }
            this.L0[this.Y0 != null ? (char) 2 : (char) 0].setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            n9d n9dVar = this.L0[2];
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(n9dVar, (Property<n9d, Float>) property, this.Y0 != null ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.L0[0], (Property<n9d, Float>) property, this.Y0 != null ? 0.0f : 1.0f));
            animatorSet.addListener(new q2c(this));
            animatorSet.setInterpolator(a73.g);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.L0[0], (Property<n9d, Float>) View.ALPHA, this.Y0 == null ? 0.0f : 1.0f));
        n9d n9dVar2 = this.L0[0];
        Property property2 = View.TRANSLATION_X;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(n9dVar2, (Property<n9d, Float>) property2, this.Y0 != null ? 0.0f : M));
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.L0[1], (Property<n9d, Float>) property2, this.Y0 == null ? -M : 0.0f));
        animatorSet2.setInterpolator(a73.g);
        animatorSet2.setDuration(200L);
        animatorSet2.addListener(new r2c(this));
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
        j2c j2cVar;
        boolean z2;
        int i3;
        BlendMode blendMode;
        int i4 = Build.VERSION.SDK_INT;
        byte b2 = this.b;
        n0c n0cVar = this.w;
        if (i4 >= 29) {
            if (b2 == 0) {
                i3 = n0cVar != null ? (int) n0cVar.l : getThemedColor(p0c.Ae);
            } else if (b2 == 1) {
                i3 = p0c.C0(p0c.Ae);
                long j = n0cVar.l;
                int i5 = (int) j;
                if (i5 != 0) {
                    i3 = i5;
                }
            } else {
                if (this.D1 instanceof kad) {
                    i3 = this.e1;
                }
                i3 = 0;
            }
            if (i3 == 0 || this.n1 < 0.0f) {
                this.z0.getImageReceiver().O(null);
            } else {
                ImageReceiver imageReceiver = this.z0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.O(blendMode);
            }
        }
        byte b3 = 2;
        if (this.F0 != null) {
            if (b2 != 2) {
                if (b2 == 1) {
                    int C0 = p0c.C0(p0c.ze);
                    long j2 = n0cVar.k;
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
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.F0, (Property<j2c, Float>) View.ALPHA, z2 ? 1.0f : 0.0f);
                    c = 4;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.F0, (Property<j2c, Float>) View.SCALE_X, z2 ? 1.0f : 0.0f);
                    f = 1.0f;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.F0, (Property<j2c, Float>) View.SCALE_Y, z2 ? 1.0f : 0.0f);
                    n9d n9dVar = this.L0[0];
                    Property property = View.TRANSLATION_X;
                    b = 3;
                    i2 = 5;
                    i = 0;
                    animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(n9dVar, (Property<n9d, Float>) property, z2 ? bm.M(34.0f) : 0.0f), ObjectAnimator.ofFloat(this.L0[1], (Property<n9d, Float>) property, z2 ? -bm.M(34.0f) : 0.0f), ObjectAnimator.ofFloat(this.L0[2], (Property<n9d, Float>) property, z2 ? bm.M(34.0f) : 0.0f));
                    this.J0.setDuration(180L);
                    this.J0.addListener(new p2c(this, b3));
                    this.J0.setInterpolator(a73.g);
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
                j2cVar = this.G0;
                if (j2cVar == null) {
                    int i7 = j2cVar.getTag() != null ? 1 : i;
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
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.G0, (Property<j2c, Float>) View.ALPHA, f);
                        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.G0, (Property<j2c, Float>) View.SCALE_X, f);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.G0, (Property<j2c, Float>) View.SCALE_Y, f);
                        n9d n9dVar2 = this.M0[0];
                        Property property2 = View.TRANSLATION_X;
                        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(n9dVar2, (Property<n9d, Float>) property2, -bm.M(34.0f));
                        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.M0[1], (Property<n9d, Float>) property2, bm.M(34.0f));
                        Animator[] animatorArr = new Animator[i2];
                        animatorArr[0] = ofFloat4;
                        animatorArr[1] = ofFloat5;
                        animatorArr[2] = ofFloat6;
                        animatorArr[b] = ofFloat7;
                        animatorArr[c] = ofFloat8;
                        animatorSet4.playTogether(animatorArr);
                        this.K0.setDuration(180L);
                        this.K0.addListener(new p2c(this, b));
                        this.K0.setInterpolator(a73.g);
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
        j2cVar = this.G0;
        if (j2cVar == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(k0c k0cVar) {
        this.a.a = k0cVar;
    }

    public final void t1() {
        int childCount = this.R0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.R0.getChildAt(i);
            if (childAt instanceof zb8) {
                ((zb8) childAt).w(true);
            }
        }
    }

    @Override // mt3
    public final void h(long j, long j2) {
    }

    @Override // mt3
    public final void m(long j, long j2) {
    }

    public k3c(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new l2c(this);
        this.d = true;
        this.n = 1;
        c0c c0cVar = new c0c(this, 0, false);
        this.T = c0cVar;
        c0c c0cVar2 = new c0c(this, 0, true);
        this.U = c0cVar2;
        c0c c0cVar3 = new c0c(this, 1, false);
        this.V = c0cVar3;
        c0c c0cVar4 = new c0c(this, 1, true);
        this.W = c0cVar4;
        this.Z = -1;
        this.a0 = new x1c(this, (byte) 0);
        this.y0 = new a3c[2];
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
        this.U1 = new oz4(getParentActivity(), new oq9((Object) this, (byte) 11));
        this.V1 = false;
        this.W1 = false;
        this.b = (byte) 2;
        this.D1 = obj;
        this.E1 = bitmap;
        this.F1 = z;
        if (obj instanceof kad) {
            kad kadVar = (kad) obj;
            this.G1 = kadVar.i;
            TLRPC.TL_wallPaper tL_wallPaper = kadVar.g;
            this.Y0 = tL_wallPaper;
            if (tL_wallPaper != null) {
                float f = kadVar.h;
                this.n1 = f;
                if (f < 0.0f && !p0c.I.o()) {
                    this.n1 *= -1.0f;
                }
            }
        }
        c0cVar.v = true;
        c0cVar3.v = true;
        c0cVar2.v = true;
        c0cVar4.v = true;
    }

    public k3c(o0c o0cVar) {
        this(o0cVar, false, 0, false, false);
    }
}
