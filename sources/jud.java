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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class jud extends e implements ax3, a38 {
    public fud A0;
    public x2f A1;
    public final ztd[] B0;
    public Bitmap B1;
    public ztd C0;
    public Bitmap C1;
    public FrameLayout D0;
    public float D1;
    public FrameLayout E0;
    public aud E1;
    public os5 F0;
    public aud F1;
    public AnimatorSet G0;
    public Object G1;
    public final int H;
    public gtd H0;
    public Bitmap H1;
    public final int I;
    public itd I0;
    public boolean I1;
    public final int J;
    public itd J0;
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
    public iud N1;
    public final long O;
    public k2f[] O0;
    public long O1;
    public final long P;
    public k2f[] P0;
    public boolean P1;
    public final long Q;
    public final FrameLayout[] Q0;
    public boolean Q1;
    public final float R;
    public final TextView[] R0;
    public boolean R1;
    public final String S;
    public final TextView[] S0;
    public qj9 S1;
    public final int T;
    public final FrameLayout[] T0;
    public t7 T1;
    public long U;
    public esd U0;
    public ValueAnimator U1;
    public ig5 V;
    public hud V0;
    public cq8 V1;
    public final crd W;
    public xh6 W0;
    public htd W1;
    public final crd X;
    public or5 X0;
    public final k45 X1;
    public final crd Y;
    public u11 Y0;
    public boolean Y1;
    public final crd Z;
    public ArrayList Z0;
    public boolean Z1;
    public final ktd a;
    public q a0;
    public final HashMap a1;
    public opc a2;
    public final byte b;
    public int b0;
    public TLRPC.TL_wallPaper b1;
    public float b2;
    public Scroller c;
    public int c0;
    public TLRPC.TL_wallPaper c1;
    public float c2;
    public final boolean d;
    public final Runnable d0;
    public TLRPC.TL_wallPaper d1;
    public float d2;
    public v82 e;
    public boolean e0;
    public int e1;
    public float e2;
    public t7 f;
    public ya1 f0;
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
    public final nrd j0;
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
    public ek1 m2;
    public int n;
    public ArrayList n0;
    public int n1;
    public float n2;
    public poe o0;
    public int o1;
    public ValueAnimator o2;
    public mtd p0;
    public int p1;
    public UndoView q0;
    public float q1;
    public Drawable r;
    public FrameLayout r0;
    public float r1;
    public int s;
    public oo9 s0;
    public float s1;
    public ma2 t0;
    public float t1;
    public qy4 u0;
    public bud u1;
    public vh7 v0;
    public hr2 v1;
    public final mrd w;
    public boolean w0;
    public AnimatorSet w1;
    public boolean x;
    public a x0;
    public final PorterDuff.Mode x1;
    public final int y;
    public m7 y0;
    public int y1;
    public etd z0;
    public lg0 z1;

    /* JADX WARN: Multi-variable type inference failed */
    public jud(nrd nrdVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        mrd i2;
        this.a = new ktd(this);
        this.d = true;
        this.n = 1;
        crd crdVar = new crd(this, 0, false);
        this.W = crdVar;
        crd crdVar2 = new crd(this, 0, true);
        this.X = crdVar2;
        crd crdVar3 = new crd(this, 1, false);
        this.Y = crdVar3;
        crd crdVar4 = new crd(this, 1, true);
        this.Z = crdVar4;
        this.c0 = -1;
        this.d0 = new wsd(this, (byte) 0);
        this.B0 = new ztd[2];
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
        this.X1 = new k45(getParentActivity(), new zl8(this, (byte) 27));
        this.Y1 = false;
        this.Z1 = false;
        this.b = i;
        this.k0 = z3;
        this.j0 = nrdVar;
        this.m0 = z;
        this.l0 = z2;
        if (i == 1) {
            i2 = nrdVar.i(!z2);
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
            i2 = nrdVar.i(false);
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
            ord.M = ord.B0();
            ord.O = true;
            ord.P = true;
            ord.q(nrdVar, false, false);
        }
        e38.e().k(e38.D4, new Object[0]);
        crdVar.v = true;
        crdVar3.v = true;
        crdVar2.v = true;
        crdVar4.v = true;
    }

    public final void A1() {
        int childCount = this.U0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.U0.getChildAt(i);
            if (childAt instanceof ii8) {
                ((ii8) childAt).w(true);
            }
        }
    }

    @Override // ax3
    public final void F(boolean z) {
        w1();
    }

    @Override // ax3
    public final void S(String str) {
        w1();
    }

    public final void V0() {
        AnimatorSet animatorSet = this.G0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.G0 = animatorSet2;
        boolean z = this.J1;
        ztd ztdVar = this.C0;
        byte b = 1;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(ztdVar, (Property<ztd, Float>) View.SCALE_X, this.D1), ObjectAnimator.ofFloat(this.C0, (Property<ztd, Float>) View.SCALE_Y, this.D1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(ztdVar, (Property<ztd, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.C0, (Property<ztd, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.C0, (Property<ztd, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.C0, (Property<ztd, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.G0.setInterpolator(d93.g);
        this.G0.addListener(new otd(this, b));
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
        TLRPC.UserFull c2;
        byte b = 2;
        if (this.O1 < 0) {
            opc opcVar = this.a2;
            if (opcVar != null && opcVar.level < b1()) {
                getMessagesController().I0().b(this.O1, this.a2, new zsd(this, b));
                return;
            } else if (this.a2 == null) {
                return;
            }
        }
        if (!getUserConfig().p() && z) {
            showDialog(new w19((e) this, 22, true));
            return;
        }
        nrd nrdVar = ord.I;
        String h = nrdVar.h(null, this.K1);
        int i8 = 0;
        String h2 = this.K1 ? nrdVar.h(null, false) : h;
        File e = l2f.e(h);
        Object obj3 = this.G1;
        if (obj3 instanceof TLRPC.TL_wallPaper) {
            Bitmap bitmap = this.C1;
            if (bitmap != null) {
                try {
                    l2f.c(bitmap, Bitmap.CompressFormat.JPEG, e);
                } catch (Exception e2) {
                    mk4.g(e2, true);
                }
            } else {
                ImageReceiver imageReceiver = this.C0.getImageReceiver();
                if (imageReceiver.D() || imageReceiver.q0 != null) {
                    try {
                        l2f.c(imageReceiver.m(), Bitmap.CompressFormat.JPEG, e);
                    } catch (Exception e3) {
                        mk4.g(e3, true);
                    }
                }
                z2 = false;
                if (!z2) {
                    TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) this.G1;
                    hk4.I(this.currentAccount);
                    try {
                        z2 = l2f.a(hk4.M(tL_wallPaper3.document, null, true, true), e);
                    } catch (Exception e4) {
                        mk4.g(e4, true);
                        z2 = false;
                    }
                }
                j = 0;
            }
            z2 = true;
            if (!z2) {
            }
            j = 0;
        } else if (obj3 instanceof g3f) {
            TLRPC.TL_wallPaper tL_wallPaper4 = this.b1;
            if (tL_wallPaper4 == null || tL_wallPaper4.document == null) {
                j = 0;
            } else {
                try {
                    hk4.I(this.currentAccount);
                    j = 0;
                    try {
                        t2f.e(ru5.c(r2f.b(this.b1)), new rrb(hk4.M(this.b1.document, null, true, true), (byte) 4));
                    } catch (Throwable th) {
                        th = th;
                        mk4.g(th, true);
                        z2 = true;
                        z3 = false;
                        i = 4;
                        if (this.K1) {
                        }
                        obj = this.G1;
                        int i9 = 45;
                        if (obj instanceof TLRPC.TL_wallPaper) {
                        }
                        jrd jrdVar = new jrd();
                        jrdVar.a = h2;
                        jrdVar.b = h;
                        jrdVar.c = str;
                        jrdVar.i = this.K1;
                        jrdVar.j = this.J1;
                        jrdVar.d = i8;
                        jrdVar.e = i4;
                        jrdVar.f = i3;
                        jrdVar.g = i5;
                        jrdVar.h = i2;
                        if (this.R1) {
                        }
                        jrdVar.k = this.q1;
                        obj2 = this.G1;
                        if (obj2 instanceof g3f) {
                        }
                        j2 = this.O1;
                        jrdVar.n = j2;
                        if (j2 != j) {
                        }
                        jrdVar.o = z;
                        kq7.w1(this.currentAccount).S4(file2, jrdVar, str == null && this.O1 == j, 0L);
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
            if (obj3 instanceof h3f) {
                h3f h3fVar = (h3f) obj3;
                if (h3fVar.b != 0 || "t".equals(h3fVar.a)) {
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
                            File file3 = h3fVar.e;
                            file = file3 != null ? file3 : h3fVar.d;
                        } else {
                            Bitmap createBitmap = Bitmap.createBitmap((int) this.e2, this.H1.getHeight(), Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(createBitmap);
                            i = 4;
                            canvas.translate(-((this.c2 / this.b2) * (this.H1.getWidth() - createBitmap.getWidth())), 0.0f);
                            canvas.drawBitmap(this.H1, 0.0f, 0.0f, (Paint) null);
                            File file4 = new File(hk4.B(4), Utilities.b.nextInt() + ".jpg");
                            h3fVar.d = file4;
                            l2f.c(createBitmap, Bitmap.CompressFormat.JPEG, file4);
                            createBitmap.recycle();
                            file = h3fVar.d;
                        }
                        z3 = file.equals(e);
                        if (z3) {
                            z2 = true;
                        } else {
                            try {
                                z2 = l2f.a(file, e);
                            } catch (Exception e6) {
                                e = e6;
                                mk4.g(e, true);
                                z2 = false;
                                if (this.K1) {
                                }
                                obj = this.G1;
                                int i92 = 45;
                                if (obj instanceof TLRPC.TL_wallPaper) {
                                }
                                jrd jrdVar2 = new jrd();
                                jrdVar2.a = h2;
                                jrdVar2.b = h;
                                jrdVar2.c = str;
                                jrdVar2.i = this.K1;
                                jrdVar2.j = this.J1;
                                jrdVar2.d = i8;
                                jrdVar2.e = i4;
                                jrdVar2.f = i3;
                                jrdVar2.g = i5;
                                jrdVar2.h = i2;
                                if (this.R1) {
                                }
                                jrdVar2.k = this.q1;
                                obj2 = this.G1;
                                if (obj2 instanceof g3f) {
                                }
                                j2 = this.O1;
                                jrdVar2.n = j2;
                                if (j2 != j) {
                                }
                                jrdVar2.o = z;
                                kq7.w1(this.currentAccount).S4(file2, jrdVar2, str == null && this.O1 == j, 0L);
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
                        mk4.g(e, true);
                        z2 = false;
                        if (this.K1) {
                        }
                        obj = this.G1;
                        int i922 = 45;
                        if (obj instanceof TLRPC.TL_wallPaper) {
                        }
                        jrd jrdVar22 = new jrd();
                        jrdVar22.a = h2;
                        jrdVar22.b = h;
                        jrdVar22.c = str;
                        jrdVar22.i = this.K1;
                        jrdVar22.j = this.J1;
                        jrdVar22.d = i8;
                        jrdVar22.e = i4;
                        jrdVar22.f = i3;
                        jrdVar22.g = i5;
                        jrdVar22.h = i2;
                        if (this.R1) {
                        }
                        jrdVar22.k = this.q1;
                        obj2 = this.G1;
                        if (obj2 instanceof g3f) {
                        }
                        j2 = this.O1;
                        jrdVar22.n = j2;
                        if (j2 != j) {
                        }
                        jrdVar22.o = z;
                        kq7.w1(this.currentAccount).S4(file2, jrdVar22, str == null && this.O1 == j, 0L);
                        if (z5) {
                        }
                        z7 = z6;
                        if (z7) {
                        }
                    }
                }
            } else {
                i = 4;
                if (obj3 instanceof x17) {
                    x17 x17Var = (x17) obj3;
                    TLRPC.Photo photo = x17Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize y = hk4.y(photo.sizes, this.M1, true, null, false);
                        hk4.I(this.currentAccount);
                        w = hk4.M(y, null, true, true);
                    } else {
                        w = nz5.w(x17Var.C);
                    }
                    try {
                        z2 = l2f.a(w, e);
                    } catch (Exception e8) {
                        mk4.g(e8, true);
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
                    l2f.c(this.B1, Bitmap.CompressFormat.JPEG, l2f.e(h2));
                    z2 = true;
                } catch (Throwable th3) {
                    mk4.g(th3, true);
                    z2 = false;
                }
            }
            obj = this.G1;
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
            } else if (obj instanceof g3f) {
                if ("d".equals(((g3f) obj).a)) {
                    i6 = 0;
                    i7 = 0;
                    str2 = "d";
                    f = 0.0f;
                    i4 = 0;
                } else {
                    TLRPC.TL_wallPaper tL_wallPaper5 = this.b1;
                    String str3 = tL_wallPaper5 != null ? tL_wallPaper5.slug : "c";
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
                tL_wallPaper = null;
                file2 = null;
            } else {
                f = 0.0f;
                if (obj instanceof h3f) {
                    h3f h3fVar2 = (h3f) obj;
                    String str5 = h3fVar2.a;
                    z4 = z3;
                    file2 = h3fVar2.d;
                    str = str5;
                    i2 = 45;
                    tL_wallPaper = null;
                } else {
                    if (obj instanceof x17) {
                        x17 x17Var2 = (x17) obj;
                        TLRPC.Photo photo2 = x17Var2.K;
                        if (photo2 != null) {
                            tL_wallPaper2 = null;
                            TLRPC.PhotoSize y2 = hk4.y(photo2.sizes, this.M1, true, null, false);
                            hk4.I(this.currentAccount);
                            w2 = hk4.M(y2, null, true, true);
                        } else {
                            tL_wallPaper2 = null;
                            w2 = nz5.w(x17Var2.C);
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
            jrd jrdVar222 = new jrd();
            jrdVar222.a = h2;
            jrdVar222.b = h;
            jrdVar222.c = str;
            jrdVar222.i = this.K1;
            jrdVar222.j = this.J1;
            jrdVar222.d = i8;
            jrdVar222.e = i4;
            jrdVar222.f = i3;
            jrdVar222.g = i5;
            jrdVar222.h = i2;
            if (this.R1) {
                float f3 = this.s1;
                if (f3 >= f) {
                    jrdVar222.k = f3;
                    obj2 = this.G1;
                    if (obj2 instanceof g3f) {
                        g3f g3fVar = (g3f) obj2;
                        String str6 = ("c".equals(str) || "t".equals(str) || "d".equals(str)) ? null : str;
                        float f4 = g3fVar.h;
                        if (f4 < f && !ord.I.o()) {
                            f4 *= -1.0f;
                        }
                        if (g3fVar.k != null && g3fVar.b == i8 && g3fVar.c == i4 && g3fVar.d == i3 && g3fVar.e == i5 && TextUtils.equals(g3fVar.a, str6) && g3fVar.f == i2 && (this.b1 == null || Math.abs(f4 - this.q1) < 0.001f)) {
                            TLRPC.WallPaper wallPaper = g3fVar.k;
                            jrdVar222.l = wallPaper.id;
                            jrdVar222.m = wallPaper.access_hash;
                        }
                    }
                    j2 = this.O1;
                    jrdVar222.n = j2;
                    if (j2 != j && (c2 = getMessagesController().c2(this.O1)) != null) {
                        jrdVar222.t = c2.wallpaper;
                    }
                    jrdVar222.o = z;
                    kq7.w1(this.currentAccount).S4(file2, jrdVar222, str == null && this.O1 == j, 0L);
                    if (z5) {
                        z6 = true;
                    } else {
                        if (this.O1 != j) {
                            if (file2 == null || getMessagesController().P2 != jrdVar222) {
                                z8 = false;
                                fj2.e(this.currentAccount).s(this.O1, null, jrdVar222, this.v0, new wd((byte) 10));
                            } else {
                                tL_wallPaper = new TLRPC.TL_wallPaper();
                                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                                tL_wallPaper.settings = tL_wallPaperSettings;
                                tL_wallPaperSettings.intensity = (int) (jrdVar222.k * 100.0f);
                                tL_wallPaperSettings.blur = jrdVar222.i;
                                tL_wallPaperSettings.motion = jrdVar222.j;
                                tL_wallPaper.uploadingImage = file2.getAbsolutePath();
                                Bitmap createBitmap2 = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                                Canvas canvas2 = new Canvas(createBitmap2);
                                float max = Math.max(50.0f / this.C0.getMeasuredWidth(), 50.0f / this.C0.getMeasuredHeight());
                                canvas2.scale(max, max);
                                int measuredHeight = this.C0.getMeasuredHeight();
                                int measuredWidth = this.C0.getMeasuredWidth();
                                ztd ztdVar = this.C0;
                                if (measuredHeight > measuredWidth) {
                                    f2 = f;
                                    canvas2.translate(f2, (-(ztdVar.getMeasuredHeight() - this.C0.getMeasuredWidth())) / 2.0f);
                                } else {
                                    f2 = f;
                                    canvas2.translate((-(ztdVar.getMeasuredWidth() - this.C0.getMeasuredHeight())) / 2.0f, f2);
                                }
                                float f5 = this.s1;
                                this.s1 = f2;
                                this.C0.draw(canvas2);
                                this.s1 = f5;
                                Utilities.blurBitmap(createBitmap2, 3);
                                tL_wallPaper.stripedThumb = createBitmap2;
                                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                                wpa.B(this.currentAccount);
                                tL_messageService.random_id = wpa.D();
                                tL_messageService.dialog_id = this.O1;
                                tL_messageService.unread = true;
                                tL_messageService.out = true;
                                int i12 = getUserConfig().i();
                                tL_messageService.id = i12;
                                tL_messageService.local_id = i12;
                                TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-this.O1));
                                if (yg2.T(O0)) {
                                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                    tL_messageService.from_id = tL_peerChannel;
                                    tL_peerChannel.channel_id = O0.id;
                                    TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                    tL_messageService.peer_id = tL_peerChannel2;
                                    tL_peerChannel2.channel_id = O0.id;
                                } else {
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_messageService.from_id = tL_peerUser;
                                    tL_peerUser.user_id = getUserConfig().e();
                                    TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                                    tL_messageService.peer_id = tL_peerUser2;
                                    tL_peerUser2.user_id = this.O1;
                                }
                                tL_messageService.flags |= 256;
                                tL_messageService.date = getConnectionsManager().getCurrentTime();
                                TLRPC.TL_messageActionSetChatWallPaper tL_messageActionSetChatWallPaper = new TLRPC.TL_messageActionSetChatWallPaper();
                                tL_messageService.action = tL_messageActionSetChatWallPaper;
                                tL_messageActionSetChatWallPaper.wallpaper = tL_wallPaper;
                                tL_messageActionSetChatWallPaper.for_both = z;
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(new vh7(this.currentAccount, tL_messageService, false, false));
                                new ArrayList().add(tL_messageService);
                                kq7.w1(this.currentAccount).G5(0, this.O1, arrayList);
                                if (this.O1 >= j) {
                                    TLRPC.UserFull c22 = getMessagesController().c2(this.O1);
                                    if (c22 != null) {
                                        c22.wallpaper = tL_wallPaper;
                                        e38.f(this.currentAccount).k(e38.G0, Long.valueOf(this.O1), c22);
                                    }
                                } else {
                                    TLRPC.ChatFull P0 = getMessagesController().P0(-this.O1);
                                    if (P0 != null) {
                                        P0.wallpaper = tL_wallPaper;
                                        e38 f6 = e38.f(this.currentAccount);
                                        z8 = false;
                                        Object[] objArr = new Object[i];
                                        objArr[0] = P0;
                                        objArr[1] = 0;
                                        Boolean bool = Boolean.FALSE;
                                        objArr[2] = bool;
                                        objArr[3] = bool;
                                        f6.k(e38.V, objArr);
                                    }
                                }
                                z8 = false;
                            }
                            this.i2 = true;
                            iud iudVar = this.N1;
                            if (iudVar != null) {
                                iudVar.a(tL_wallPaper);
                            }
                            finishFragment();
                            z7 = z8;
                            if (z7) {
                                iud iudVar2 = this.N1;
                                if (iudVar2 != null) {
                                    iudVar2.a(tL_wallPaper);
                                }
                                finishFragment();
                                return;
                            }
                            return;
                        }
                        ord.Z = getThemedColor(ord.Wc);
                        ord.I.v("t".equals(jrdVar222.c) ? null : jrdVar222);
                        z6 = true;
                        ord.t1(true);
                        if (!z4) {
                            nz5.z().N(Utilities.a(e.getAbsolutePath()) + "@100_100");
                        }
                    }
                    z7 = z6;
                    if (z7) {
                    }
                }
            }
            jrdVar222.k = this.q1;
            obj2 = this.G1;
            if (obj2 instanceof g3f) {
            }
            j2 = this.O1;
            jrdVar222.n = j2;
            if (j2 != j) {
                jrdVar222.t = c2.wallpaper;
            }
            jrdVar222.o = z;
            kq7.w1(this.currentAccount).S4(file2, jrdVar222, str == null && this.O1 == j, 0L);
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
        if (obj instanceof TLRPC.TL_wallPaper) {
        }
        jrd jrdVar2222 = new jrd();
        jrdVar2222.a = h2;
        jrdVar2222.b = h;
        jrdVar2222.c = str;
        jrdVar2222.i = this.K1;
        jrdVar2222.j = this.J1;
        jrdVar2222.d = i8;
        jrdVar2222.e = i4;
        jrdVar2222.f = i3;
        jrdVar2222.g = i5;
        jrdVar2222.h = i2;
        if (this.R1) {
        }
        jrdVar2222.k = this.q1;
        obj2 = this.G1;
        if (obj2 instanceof g3f) {
        }
        j2 = this.O1;
        jrdVar2222.n = j2;
        if (j2 != j) {
        }
        jrdVar2222.o = z;
        kq7.w1(this.currentAccount).S4(file2, jrdVar2222, str == null && this.O1 == j, 0L);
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
        ord.o();
        e38.e().n(this, e38.I4);
        mrd mrdVar = this.w;
        if (b == 1) {
            if (this.l0) {
                mrdVar.c = this.y;
                mrdVar.d = this.H;
                mrdVar.e = this.I;
                mrdVar.f = this.J;
                mrdVar.g = this.K;
                mrdVar.h = this.L;
                mrdVar.i = this.M;
                mrdVar.j = this.N;
                mrdVar.k = this.O;
                mrdVar.l = this.P;
                mrdVar.m = this.Q;
                mrdVar.n = this.T;
                mrdVar.o = this.S;
                mrdVar.p = this.R;
            }
            ord.y1(this.j0, false, true, false, false, false);
        } else {
            if (mrdVar != null) {
                ord.y1(this.j0, false, this.m0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).W(false, false);
            if (this.m0) {
                nrd nrdVar = this.j0;
                if (nrdVar.b != null && ord.H.get(nrdVar.k()) == null) {
                    new File(nrdVar.b).delete();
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
        an.p2(colorMatrix, 0.94f);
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
            mrd mrdVar = this.w;
            if (mrdVar.c == this.y && mrdVar.d == this.H && mrdVar.e == this.I && mrdVar.f == this.J && mrdVar.g == this.K && mrdVar.h == this.L && mrdVar.i == this.M && mrdVar.j == this.N && mrdVar.k == this.O && mrdVar.l == this.P && mrdVar.m == this.Q && Math.abs(mrdVar.p - this.R) <= 0.001f && mrdVar.n == this.T) {
                String str = mrdVar.o;
                TLRPC.TL_wallPaper tL_wallPaper = this.b1;
                if (str.equals(tL_wallPaper != null ? tL_wallPaper.slug : "")) {
                    if (this.b1 != null) {
                        if (mrdVar.q == this.J1) {
                        }
                    }
                }
            }
            if (!z) {
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = qo6.M0(2131745506, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131745507, null);
            alertDialog$Builder.j(qo6.M0(2131745508, null), new ysd(this, (byte) 3));
            alertDialog$Builder.g(qo6.M0(2131747145, null), new ysd(this, (byte) 4));
            showDialog(dfVar);
            return false;
        }
        return true;
    }

    public final void a1() {
        int themedColor;
        v82 v82Var = this.e;
        int i = 0;
        if (v82Var != null) {
            v82Var.I(getThemedColor(ord.A8));
            this.e.O(getThemedColor(ord.y8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(ord.X5)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        gtd gtdVar = this.H0;
        if (gtdVar != null) {
            gtdVar.invalidate();
        }
        if (this.u1 != null) {
            yw5 yw5Var = this.parentLayout;
            if (yw5Var == null || yw5Var.getBottomSheet() == null) {
                setNavigationBarColor(getThemedColor(ord.b5));
            } else {
                this.parentLayout.getBottomSheet().E(getThemedColor(ord.b5));
                if (this.b == 2 && this.O1 != 0) {
                    this.parentLayout.getBottomSheet().u0(-16777216);
                }
            }
        }
        if (this.O0 != null) {
            int i2 = 0;
            while (true) {
                k2f[] k2fVarArr = this.O0;
                if (i2 >= k2fVarArr.length) {
                    break;
                }
                k2f k2fVar = k2fVarArr[i2];
                if (k2fVar != null) {
                    k2fVar.invalidate();
                }
                i2++;
            }
        }
        if (this.P0 != null) {
            while (true) {
                k2f[] k2fVarArr2 = this.P0;
                if (i >= k2fVarArr2.length) {
                    break;
                }
                k2f k2fVar2 = k2fVarArr2[i];
                if (k2fVar2 != null) {
                    k2fVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.j2;
        if (textView != null) {
            qsd.X(textView, ord.A6, this.a);
        }
        q qVar = this.a0;
        if (qVar != null) {
            qVar.invalidate();
        }
        qy4 qy4Var = this.u0;
        if (qy4Var != null) {
            qy4Var.updateColors();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.c5));
        hashSet.add(Integer.valueOf(ord.b5));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.Yb));
        hashSet.add(Integer.valueOf(ord.Zd));
        hashSet.add(Integer.valueOf(ord.dc));
        hashSet.add(Integer.valueOf(ord.Yd));
        hashSet.add(Integer.valueOf(ord.Qb));
        hashSet.add(Integer.valueOf(ord.Ld));
        hashSet.add(Integer.valueOf(ord.Ob));
        hashSet.add(Integer.valueOf(ord.Jd));
        hashSet.add(Integer.valueOf(ord.Lb));
        hashSet.add(Integer.valueOf(ord.Fd));
        hashSet.add(Integer.valueOf(ord.dd));
        hashSet.add(Integer.valueOf(ord.xb));
        hashSet.add(Integer.valueOf(ord.wb));
        hashSet.add(Integer.valueOf(ord.vb));
        hashSet.add(Integer.valueOf(ord.ub));
        hashSet.add(Integer.valueOf(ord.Qc));
        hashSet.add(Integer.valueOf(ord.Pc));
        hashSet.add(Integer.valueOf(ord.nb));
        hashSet.add(Integer.valueOf(ord.mb));
        hashSet.add(Integer.valueOf(ord.lb));
        hashSet.add(Integer.valueOf(ord.na));
        hashSet.add(Integer.valueOf(ord.Oc));
        hashSet.add(Integer.valueOf(ord.la));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.Ej));
        hashSet.add(Integer.valueOf(ord.Cj));
        hashSet.add(Integer.valueOf(ord.De));
        hashSet.add(Integer.valueOf(ord.Ee));
        hashSet.add(Integer.valueOf(ord.m8));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.v8));
    }

    public final int b1() {
        return yg2.U(this.currentAccount, -this.O1) ? getMessagesController().r4.x2.f() : getMessagesController().r4.p2.f();
    }

    public final ArrayList c1() {
        k30 k30Var = new k30(this, (byte) 22);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.o0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.m8));
        arrayList.add(new ssd(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.w8));
        arrayList.add(new ssd(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.x8));
        arrayList.add(new ssd(this.x0, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, ord.A8));
        arrayList.add(new ssd(this.x0, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, ord.y8));
        q qVar = this.a0;
        if (qVar != null) {
            t7 t7Var = qVar.M;
            EditTextBoldCursor[] editTextBoldCursorArr = qVar.I;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new ssd(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.F6));
                arrayList.add(new ssd(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.e6));
                arrayList.add(new ssd(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.f6));
            }
            arrayList.add(new ssd(qVar.J, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.C5));
            if (t7Var != null) {
                k30 k30Var2 = new k30(qVar, (byte) 5);
                arrayList.add(new ssd(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var2, ord.A6));
                arrayList.add(new ssd(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var2, ord.y8));
                arrayList.add(new ssd(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var2, ord.z8));
                arrayList.add(new ssd(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var2, ord.A8));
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
            crd crdVar = this.W;
            crd crdVar2 = this.Y;
            arrayList.add(new ssd(this.z0, 0, new Class[]{wf2.class}, (Paint) null, new Drawable[]{crdVar, crdVar2}, (rsd) null, ord.ob));
            arrayList.add(new ssd(this.z0, 0, new Class[]{wf2.class}, (Paint) null, new Drawable[]{crdVar, crdVar2}, (rsd) null, ord.pb));
            arrayList.add(new ssd(this.z0, 0, new Class[]{wf2.class}, (Paint) null, new Drawable[]{crdVar, crdVar2}, (rsd) null, ord.qb));
            arrayList.add(new ssd(this.z0, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Hd));
            arrayList.add(new ssd(this.z0, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Nb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((ssd) arrayList.get(i6)).n = this.a;
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (r7.pattern == false) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0f98  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0e03  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0743  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x082e  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x08ae  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x08f6  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0906 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x08c7  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x090c A[EDGE_INSN: B:251:0x090c->B:252:0x090c BREAK  A[LOOP:2: B:201:0x082a->B:228:0x0906], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0910  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0a33  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0d95  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0d9f  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0a40  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0a30  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0826  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01a0 A[LOOP:0: B:45:0x019c->B:47:0x01a0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01cb A[EDGE_INSN: B:48:0x01cb->B:49:0x01cb BREAK  A[LOOP:0: B:45:0x019c->B:47:0x01a0], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0e00  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0e40  */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v32 */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        boolean z;
        yw5 yw5Var;
        final byte b;
        byte b2;
        int i;
        ztd[] ztdVarArr;
        boolean z2;
        int i2;
        float f;
        int i3;
        Object obj;
        int i4;
        byte b3;
        int i5;
        final int i6;
        ktd ktdVar;
        byte b4;
        byte b5;
        final int i7;
        FrameLayout.LayoutParams e;
        float f2;
        float f3;
        ViewGroup[] viewGroupArr;
        ?? r7;
        byte b6;
        final byte b7;
        yw5 yw5Var2;
        int i8;
        this.W.p = getResourceProvider();
        this.X.p = getResourceProvider();
        this.Y.p = getResourceProvider();
        this.Z.p = getResourceProvider();
        byte b8 = 1;
        this.hasOwnBackground = true;
        bud budVar = this.u1;
        byte b9 = 0;
        boolean z3 = (budVar == null || this.O1 == 0) ? false : true;
        this.Q1 = z3;
        if (z3) {
            Object obj2 = this.G1;
            if (!(obj2 instanceof h3f)) {
                if (obj2 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                    if (tL_wallPaper.document != null) {
                    }
                }
            }
            z = true;
            this.R1 = z;
            if (z) {
                this.t1 = budVar.a() ? 1.0f : 0.0f;
            }
            yw5Var = this.parentLayout;
            if (yw5Var != null && ((ActionBarLayout) yw5Var).y()) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.r0 = new FrameLayout(context);
            b = 3;
            if (this.R1 && pxa.Q < 3) {
                an.i3(new wsd(this, b), 2000L);
            }
            this.actionBar.y().a(0, R.drawable.outline_header_search).M().K(new vtd()).setSearchFieldHint(qo6.L0(2131745398));
            this.actionBar.setBackButtonDrawable(new jf7());
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitle(qo6.L0(2131743621));
            asb asbVar = new asb(b, context, this);
            this.r0 = asbVar;
            qsd.h(ord.X5, getResourceProvider(), asbVar);
            this.r0.addView(this.actionBar, tzg.c(-2.0f, -1));
            oo9 oo9Var = new oo9(context);
            this.s0 = oo9Var;
            oo9Var.setVerticalScrollBarEnabled(true);
            this.s0.setItemAnimator(null);
            this.s0.setLayoutAnimation(null);
            this.s0.setLayoutManager(new xh6(1, false));
            final byte b10 = 2;
            this.s0.setVerticalScrollbarPosition(!qo6.a0 ? 1 : 2);
            oo9 oo9Var2 = this.s0;
            b2 = this.b;
            oo9Var2.setPadding(0, 0, 0, an.M(b2 == 0 ? 12.0f : 0.0f));
            this.s0.setOnItemClickListener(new m5(b9));
            this.r0.addView(this.s0, tzg.e(-1, -1, 51));
            qy4 qy4Var = new qy4(context, this.resourceProvider);
            this.u0 = qy4Var;
            qy4Var.setImageResource(R.drawable.floating_pencil);
            this.r0.addView(this.u0, qy4.b());
            ma2 ma2Var = new ma2(context);
            this.t0 = ma2Var;
            this.s0.setAdapter(ma2Var);
            this.y0 = new m7(b, context, this);
            this.A0 = new fud(this, context);
            this.x0 = createActionBar(context);
            if (an.S1()) {
                this.x0.setOccupyStatusBar(false);
            }
            this.x0.setBackButtonDrawable(new yf0(false));
            this.x0.setActionBarMenuOnItemClick(new ytd(this));
            i = 0;
            while (true) {
                ztdVarArr = this.B0;
                if (i < 2) {
                    break;
                }
                ztdVarArr[i] = new ztd(this, (Activity) getContext());
                this.y0.addView(ztdVarArr[i], tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                i++;
            }
            ztd ztdVar = ztdVarArr[0];
            this.C0 = ztdVar;
            ztdVar.setVisibility(0);
            ztdVarArr[1].setVisibility(8);
            if (b2 == 2) {
                this.C0.getImageReceiver().k1 = new ysd(this, b9);
            }
            z2 = this.A0.e;
            byte b11 = 6;
            nrd nrdVar = this.j0;
            if (!z2) {
                this.x0.setTitle("Telegram Beta Chat");
                this.x0.setSubtitle(qo6.G(505, "Members", new Object[0]));
            } else if (b2 == 2) {
                long j = this.O1;
                a aVar = this.x0;
                if (j != 0) {
                    aVar.setTitle(qo6.L0(2131742298));
                } else {
                    aVar.setTitle(qo6.L0(2131753695));
                }
                s6 y = this.x0.y();
                Object obj3 = this.G1;
                if ((obj3 instanceof h3f) && ((h3f) obj3).e != null) {
                    y.a(7, R.drawable.msg_header_draw);
                }
                if (this.O1 == 0) {
                    boolean z4 = a41.a;
                    Object obj4 = this.G1;
                    if (((obj4 instanceof g3f) && !"d".equals(((g3f) obj4).a)) || (this.G1 instanceof TLRPC.TL_wallPaper)) {
                        y.a(5, R.drawable.msg_header_share);
                    }
                }
                if (this.O1 != 0 && this.Q1) {
                    qj9 qj9Var = new qj9(R.raw.sun, an.M(28.0f), an.M(28.0f), true, null);
                    this.S1 = qj9Var;
                    this.T1 = y.c(6, qj9Var);
                    this.S1.h = true;
                    bud budVar2 = this.u1;
                    if (budVar2 == null || budVar2.a()) {
                        this.S1.I(35);
                        this.S1.L(36);
                    } else {
                        this.S1.L(0);
                        this.S1.I(0);
                    }
                    this.S1.d0 = true;
                    int t0 = ord.t0(ord.D9);
                    this.S1.M(t0, "Sunny");
                    this.S1.M(t0, "Path 6");
                    this.S1.M(t0, "Path");
                    this.S1.M(t0, "Path 5");
                    this.S1.j();
                }
            } else if (b2 == 1) {
                s6 y2 = this.x0.y();
                this.f = y2.d(4, qo6.L0(2131745508));
                v82 v82Var = new v82(this, context, y2);
                this.e = v82Var;
                v82Var.setSubMenuOpenSide(1);
                this.e.g(2, qo6.L0(2131751939));
                this.e.g(1, qo6.L0(2131751938));
                this.e.g(3, qo6.L0(2131751937));
                v82 v82Var2 = this.e;
                v82Var2.V = false;
                v82Var2.setForceSmoothKeyboard(true);
                this.x0.addView(this.e, tzg.d(-2, -1.0f, 51, an.S1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
                this.e.setOnClickListener(new View.OnClickListener(this) { // from class: xsd
                    public final /* synthetic */ jud b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b12 = b10;
                        jud judVar = this.b;
                        switch (b12) {
                            case 0:
                                judVar.X0(false);
                                break;
                            case 1:
                                judVar.h1();
                                break;
                            case 2:
                                judVar.e.U(null, null);
                                break;
                            case 3:
                                judVar.W0(false);
                                break;
                            default:
                                judVar.W0(true);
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
                int i9 = ord.u8;
                qsd.X(textView2, i9, getResourceProvider());
                this.h.setTypeface(an.o());
                this.h.setText(qo6.L0(2131751938));
                Drawable mutate = context.getResources().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                qsd.x(this.h, mutate, i9, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                this.h.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
                this.h.setCompoundDrawablePadding(an.M(4.0f));
                this.h.setPadding(0, 0, an.M(10.0f), 0);
                this.e.addView(this.h, tzg.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 1.0f));
            } else {
                TLRPC.TL_theme tL_theme = nrdVar.J;
                String l = tL_theme != null ? tL_theme.title : nrdVar.l();
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf >= 0) {
                    l = l.substring(0, lastIndexOf);
                }
                this.x0.setTitle(l);
                TLRPC.TL_theme tL_theme2 = nrdVar.J;
                if (tL_theme2 == null || (i2 = tL_theme2.installs_count) <= 0) {
                    this.x0.setSubtitle(qo6.w((System.currentTimeMillis() / 1000) - 3600, null));
                } else {
                    this.x0.setSubtitle(qo6.G(i2, "ThemeInstallCount", new Object[0]));
                }
            }
            this.z0 = new etd(this, context);
            ftd ftdVar = new ftd(this);
            ftdVar.C = false;
            this.z0.setItemAnimator(ftdVar);
            this.z0.setVerticalScrollBarEnabled(true);
            this.z0.setOverScrollMode(2);
            etd etdVar = this.z0;
            if (b2 != 2) {
                etdVar.setPadding(0, an.M(4.0f), 0, (an.M(72 + ((this.P1 || this.O1 <= 0) ? 0 : 58)) - 12) + (e1() ? an.n : 0));
            } else if (b2 == 1) {
                etdVar.setPadding(0, an.M(4.0f), 0, an.M(16.0f));
            } else {
                etdVar.setPadding(0, an.M(4.0f), 0, an.M(4.0f));
            }
            this.z0.setClipToPadding(false);
            this.z0.setLayoutManager(new xh6(1, true));
            this.z0.setVerticalScrollbarPosition(!qo6.a0 ? 1 : 2);
            m7 m7Var = this.y0;
            etd etdVar2 = this.z0;
            if (b2 != 1) {
                m7Var.addView(etdVar2, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 273.0f));
                this.z0.setOnItemClickListener(new ysd(this, b8));
                f = 16.0f;
                i3 = -1;
            } else {
                f = 16.0f;
                i3 = -1;
                m7Var.addView(etdVar2, tzg.e(-1, -1, 51));
            }
            this.z0.setOnScrollListener(new ncb(this, b11));
            this.y0.addView(this.x0, tzg.c(-2.0f, i3));
            x2f x2fVar = new x2f(context);
            this.A1 = x2fVar;
            x2fVar.n = new ysd(this, (byte) 2);
            mrd mrdVar = this.w;
            if (b2 != 1 || b2 == 2) {
                if (b2 == 2) {
                    gtd gtdVar = new gtd(this, context, e1());
                    this.H0 = gtdVar;
                    gtdVar.setWillNotDraw(false);
                    this.H0.setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), an.M(12.0f) + (e1() ? an.n : 0));
                    this.y0.addView(this.H0, tzg.e(-1, 0, 81));
                    aud audVar = new aud(this, context);
                    this.E1 = audVar;
                    m6h.b(audVar, 0.033f, 1.2f);
                    u1(false);
                    this.E1.setOnClickListener(new View.OnClickListener(this) { // from class: xsd
                        public final /* synthetic */ jud b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b12 = b;
                            jud judVar = this.b;
                            switch (b12) {
                                case 0:
                                    judVar.X0(false);
                                    break;
                                case 1:
                                    judVar.h1();
                                    break;
                                case 2:
                                    judVar.e.U(null, null);
                                    break;
                                case 3:
                                    judVar.W0(false);
                                    break;
                                default:
                                    judVar.W0(true);
                                    break;
                            }
                        }
                    });
                    if (this.O1 <= 0 || this.P1 || this.v0 != null) {
                        this.H0.addView(this.E1, tzg.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    } else {
                        aud audVar2 = new aud(this, context);
                        this.F1 = audVar2;
                        m6h.b(audVar2, 0.033f, 1.2f);
                        TLRPC.User b22 = getMessagesController().b2(Long.valueOf(this.O1));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
                        if (!getUserConfig().p()) {
                            spannableStringBuilder.append((CharSequence) "l ");
                            spannableStringBuilder.setSpan(new hr2(R.drawable.msg_mini_lock3), 0, 1, 33);
                        }
                        spannableStringBuilder.append((CharSequence) qo6.Z(2131754164, zfe.r(b22)));
                        this.F1.c(spannableStringBuilder);
                        try {
                            aud audVar3 = this.F1;
                            audVar3.c(p24.l(audVar3.a(), this.F1.a.g(), false));
                        } catch (Exception unused) {
                        }
                        final byte b12 = 4;
                        this.F1.setOnClickListener(new View.OnClickListener(this) { // from class: xsd
                            public final /* synthetic */ jud b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b122 = b12;
                                jud judVar = this.b;
                                switch (b122) {
                                    case 0:
                                        judVar.X0(false);
                                        break;
                                    case 1:
                                        judVar.h1();
                                        break;
                                    case 2:
                                        judVar.e.U(null, null);
                                        break;
                                    case 3:
                                        judVar.W0(false);
                                        break;
                                    default:
                                        judVar.W0(true);
                                        break;
                                }
                            }
                        });
                        this.H0.addView(this.E1, tzg.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 58.0f));
                        this.H0.addView(this.F1, tzg.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    }
                    if (this.R1) {
                        cq8 cq8Var = new cq8(this, (Activity) getContext());
                        this.V1 = cq8Var;
                        cq8Var.setPadding(an.M(f), an.M(f), an.M(f), an.M(f));
                        this.y0.addView(this.V1, tzg.e(e38.y3, 76, 49));
                        htd htdVar = new htd(getContext(), 3);
                        this.W1 = htdVar;
                        htdVar.c(this.s1);
                        this.W1.b();
                        htd htdVar2 = this.W1;
                        htdVar2.h = new zsd(this, b9);
                        this.V1.addView(htdVar2);
                        bud budVar3 = this.u1;
                        if (budVar3 != null) {
                            this.W1.setVisibility(budVar3.a() ? 0 : 8);
                            this.W1.setAlpha(this.u1.a() ? 1.0f : 0.0f);
                            this.W1.c(this.u1.a() ? this.s1 : 0.0f);
                        }
                    }
                }
                Rect rect = new Rect();
                Drawable e2 = w50.e(context, R.drawable.sheet_shadow_round);
                this.r = e2;
                e2.getPadding(rect);
                Drawable drawable = this.r;
                int themedColor = getThemedColor(ord.X5);
                this.s = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                de9.o(new TextPaint(1), an.M(14.0f));
                obj = this.G1;
                if (b2 != 1 || (obj instanceof g3f)) {
                    if ((obj instanceof g3f) || !"d".equals(((g3f) obj).a)) {
                        i4 = 3;
                        String[] strArr = new String[i4];
                        int[] iArr = new int[i4];
                        this.O0 = new k2f[i4];
                        if (i4 != 0) {
                            this.D0 = new FrameLayout(context);
                            if (b2 == 1 || (this.G1 instanceof g3f)) {
                                strArr[0] = qo6.L0(2131753699);
                                strArr[1] = qo6.L0(2131753696);
                                strArr[2] = qo6.L0(2131753697);
                            } else {
                                strArr[0] = qo6.L0(2131753704);
                                strArr[1] = qo6.L0(2131753697);
                            }
                            int i10 = 0;
                            i5 = 0;
                            while (i10 < i4) {
                                byte b13 = b8;
                                int ceil = (int) Math.ceil(r10.measureText(strArr[i10]));
                                iArr[i10] = ceil;
                                i5 = Math.max(i5, ceil);
                                i10++;
                                b8 = b13;
                            }
                            b3 = b8;
                            itd itdVar = new itd(this, context, (byte) 0);
                            this.I0 = itdVar;
                            itdVar.setWillNotDraw(false);
                            this.I0.setVisibility(this.g1 != 0 ? 0 : 4);
                            this.I0.setScaleX(this.g1 != 0 ? 1.0f : 0.1f);
                            this.I0.setScaleY(this.g1 != 0 ? 1.0f : 0.1f);
                            this.I0.setAlpha(this.g1 != 0 ? 1.0f : 0.0f);
                            this.I0.setTag(this.g1 != 0 ? Integer.valueOf(b3) : null);
                            this.D0.addView(this.I0, tzg.e(48, 48, 17));
                            this.I0.setOnClickListener(new jtd(this, (byte) 0));
                            ImageView imageView = new ImageView(context);
                            this.K0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.K0.setImageResource(R.drawable.bg_rotate_large);
                            this.I0.addView(this.K0, tzg.e(-2, -2, 17));
                        } else {
                            b3 = 1;
                            i5 = 0;
                        }
                        i6 = 0;
                        while (true) {
                            ktdVar = this.a;
                            if (i6 >= i4) {
                                break;
                            }
                            this.O0[i6] = new k2f(context, ((b2 == b3 || (this.G1 instanceof g3f)) && i6 == 0) ? false : true, this.C0, ktdVar);
                            this.O0[i6].setBackgroundColor(this.e1);
                            k2f k2fVar = this.O0[i6];
                            String str = strArr[i6];
                            int i11 = iArr[i6];
                            k2fVar.h = str;
                            k2fVar.n = i11;
                            k2fVar.r = i5;
                            int i12 = 1;
                            if (b2 != 1) {
                                if (this.G1 instanceof g3f) {
                                    i12 = 1;
                                } else {
                                    k2fVar.a(i6 == 0 ? this.K1 : this.J1, false);
                                    int M = an.M(56.0f) + i5;
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, -2);
                                    layoutParams.gravity = 17;
                                    if (i4 != 3) {
                                        if (i6 == 0 || i6 == 2) {
                                            layoutParams.leftMargin = an.M(10.0f) + (M / 2);
                                        } else {
                                            layoutParams.rightMargin = an.M(10.0f) + (M / 2);
                                        }
                                    } else if (i6 == 1) {
                                        layoutParams.leftMargin = an.M(10.0f) + (M / 2);
                                    } else {
                                        layoutParams.rightMargin = an.M(10.0f) + (M / 2);
                                    }
                                    this.D0.addView(this.O0[i6], layoutParams);
                                    final k2f k2fVar2 = this.O0[i6];
                                    final byte b14 = 0;
                                    k2fVar2.setOnClickListener(new View.OnClickListener(this) { // from class: atd
                                        public final /* synthetic */ jud b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b15 = b14;
                                            k2f k2fVar3 = k2fVar2;
                                            int i13 = i6;
                                            jud judVar = this.b;
                                            switch (b15) {
                                                case 0:
                                                    byte b16 = judVar.b;
                                                    FrameLayout[] frameLayoutArr = judVar.Q0;
                                                    if (judVar.D0.getAlpha() == 1.0f && judVar.w1 == null) {
                                                        if ((b16 != 1 && !(judVar.G1 instanceof g3f)) || i13 != 2) {
                                                            if (i13 != 1 || (b16 != 1 && !(judVar.G1 instanceof g3f))) {
                                                                if (!(judVar.G1 instanceof g3f)) {
                                                                    if (b16 != 1) {
                                                                        k2fVar3.a(!k2fVar3.w, true);
                                                                        boolean z5 = k2fVar3.w;
                                                                        if (i13 != 0) {
                                                                            judVar.J1 = z5;
                                                                            judVar.A1.b(z5);
                                                                            judVar.V0();
                                                                            break;
                                                                        } else {
                                                                            judVar.K1 = z5;
                                                                            if (z5) {
                                                                                judVar.C0.getImageReceiver().Y0 = true;
                                                                            }
                                                                            judVar.v1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    judVar.s1(i13, frameLayoutArr[i13].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (judVar.O0[1].w) {
                                                                    judVar.d1 = judVar.b1;
                                                                    judVar.C0.setImageDrawable(null);
                                                                    judVar.b1 = null;
                                                                    judVar.J1 = false;
                                                                    judVar.w1();
                                                                    judVar.V0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b16 == 1) {
                                                                            judVar.s1(0, true, true);
                                                                        } else {
                                                                            judVar.s1(i13, frameLayoutArr[i13].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    judVar.m1(judVar.d1 != null ? -1 : 0);
                                                                    if (b16 == 1) {
                                                                        judVar.s1(1, true, true);
                                                                    } else {
                                                                        judVar.s1(i13, frameLayoutArr[i13].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                judVar.O0[1].a(judVar.b1 != null, true);
                                                                judVar.A1();
                                                                judVar.U0.n1();
                                                                judVar.y1();
                                                                break;
                                                            }
                                                        } else {
                                                            k2fVar3.a(!k2fVar3.w, true);
                                                            boolean z6 = k2fVar3.w;
                                                            judVar.J1 = z6;
                                                            judVar.A1.b(z6);
                                                            judVar.V0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (judVar.E0.getAlpha() == 1.0f && i13 == 0) {
                                                        k2fVar3.a(!k2fVar3.w, true);
                                                        judVar.w.i = k2fVar3.w;
                                                        ord.s1(true, true);
                                                        judVar.z0.n1();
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
                                    b3 = 1;
                                }
                            }
                            if (i6 == i12) {
                                k2fVar.a((this.b1 == null && (mrdVar == null || TextUtils.isEmpty(mrdVar.o))) ? false : true, false);
                            } else if (i6 == 2) {
                                k2fVar.a(this.J1, false);
                            }
                            int M2 = an.M(56.0f) + i5;
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(M2, -2);
                            layoutParams2.gravity = 17;
                            if (i4 != 3) {
                            }
                            this.D0.addView(this.O0[i6], layoutParams2);
                            final k2f k2fVar22 = this.O0[i6];
                            final byte b142 = 0;
                            k2fVar22.setOnClickListener(new View.OnClickListener(this) { // from class: atd
                                public final /* synthetic */ jud b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b15 = b142;
                                    k2f k2fVar3 = k2fVar22;
                                    int i13 = i6;
                                    jud judVar = this.b;
                                    switch (b15) {
                                        case 0:
                                            byte b16 = judVar.b;
                                            FrameLayout[] frameLayoutArr = judVar.Q0;
                                            if (judVar.D0.getAlpha() == 1.0f && judVar.w1 == null) {
                                                if ((b16 != 1 && !(judVar.G1 instanceof g3f)) || i13 != 2) {
                                                    if (i13 != 1 || (b16 != 1 && !(judVar.G1 instanceof g3f))) {
                                                        if (!(judVar.G1 instanceof g3f)) {
                                                            if (b16 != 1) {
                                                                k2fVar3.a(!k2fVar3.w, true);
                                                                boolean z5 = k2fVar3.w;
                                                                if (i13 != 0) {
                                                                    judVar.J1 = z5;
                                                                    judVar.A1.b(z5);
                                                                    judVar.V0();
                                                                    break;
                                                                } else {
                                                                    judVar.K1 = z5;
                                                                    if (z5) {
                                                                        judVar.C0.getImageReceiver().Y0 = true;
                                                                    }
                                                                    judVar.v1();
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            judVar.s1(i13, frameLayoutArr[i13].getVisibility() != 0, true);
                                                            break;
                                                        }
                                                    } else {
                                                        if (judVar.O0[1].w) {
                                                            judVar.d1 = judVar.b1;
                                                            judVar.C0.setImageDrawable(null);
                                                            judVar.b1 = null;
                                                            judVar.J1 = false;
                                                            judVar.w1();
                                                            judVar.V0();
                                                            if (frameLayoutArr[1].getVisibility() == 0) {
                                                                if (b16 == 1) {
                                                                    judVar.s1(0, true, true);
                                                                } else {
                                                                    judVar.s1(i13, frameLayoutArr[i13].getVisibility() != 0, true);
                                                                }
                                                            }
                                                        } else {
                                                            judVar.m1(judVar.d1 != null ? -1 : 0);
                                                            if (b16 == 1) {
                                                                judVar.s1(1, true, true);
                                                            } else {
                                                                judVar.s1(i13, frameLayoutArr[i13].getVisibility() != 0, true);
                                                            }
                                                        }
                                                        judVar.O0[1].a(judVar.b1 != null, true);
                                                        judVar.A1();
                                                        judVar.U0.n1();
                                                        judVar.y1();
                                                        break;
                                                    }
                                                } else {
                                                    k2fVar3.a(!k2fVar3.w, true);
                                                    boolean z6 = k2fVar3.w;
                                                    judVar.J1 = z6;
                                                    judVar.A1.b(z6);
                                                    judVar.V0();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (judVar.E0.getAlpha() == 1.0f && i13 == 0) {
                                                k2fVar3.a(!k2fVar3.w, true);
                                                judVar.w.i = k2fVar3.w;
                                                ord.s1(true, true);
                                                judVar.z0.n1();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            if (i6 != 2) {
                            }
                            i6++;
                            b3 = 1;
                        }
                        b4 = b3;
                        if (b2 == b4) {
                            int[] iArr2 = new int[2];
                            this.P0 = new k2f[2];
                            this.E0 = new FrameLayout(context);
                            String[] strArr2 = {qo6.L0(2131753706), qo6.L0(2131753699)};
                            int i13 = 0;
                            int i14 = 0;
                            for (int i15 = 2; i13 < i15; i15 = 2) {
                                int ceil2 = (int) Math.ceil(r10.measureText(strArr2[i13]));
                                iArr2[i13] = ceil2;
                                i14 = Math.max(i14, ceil2);
                                i13++;
                            }
                            if (mrdVar != null) {
                                itd itdVar2 = new itd(this, context, (byte) 1);
                                this.J0 = itdVar2;
                                itdVar2.setWillNotDraw(false);
                                this.J0.setVisibility(mrdVar.f != 0 ? 0 : 4);
                                this.J0.setScaleX(mrdVar.f != 0 ? 1.0f : 0.1f);
                                this.J0.setScaleY(mrdVar.f != 0 ? 1.0f : 0.1f);
                                this.J0.setAlpha(mrdVar.f != 0 ? 1.0f : 0.0f);
                                this.E0.addView(this.J0, tzg.e(48, 48, 17));
                                this.J0.setOnClickListener(new jtd(this, (byte) 1));
                                ImageView imageView2 = new ImageView(context);
                                this.L0 = imageView2;
                                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                                this.L0.setImageResource(R.drawable.bg_rotate_large);
                                this.J0.addView(this.L0, tzg.e(-2, -2, 17));
                                final int i16 = 0;
                                while (i16 < 2) {
                                    this.P0[i16] = new k2f(context, i16 == 0, this.C0, ktdVar);
                                    k2f k2fVar3 = this.P0[i16];
                                    String str2 = strArr2[i16];
                                    int i17 = iArr2[i16];
                                    k2fVar3.h = str2;
                                    k2fVar3.n = i17;
                                    k2fVar3.r = i14;
                                    if (i16 == 0) {
                                        k2fVar3.a(mrdVar.i, false);
                                    }
                                    int M3 = an.M(56.0f) + i14;
                                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(M3, -2);
                                    layoutParams3.gravity = 17;
                                    if (i16 == 1) {
                                        layoutParams3.leftMargin = an.M(10.0f) + (M3 / 2);
                                    } else {
                                        layoutParams3.rightMargin = an.M(10.0f) + (M3 / 2);
                                    }
                                    this.E0.addView(this.P0[i16], layoutParams3);
                                    final k2f k2fVar4 = this.P0[i16];
                                    final byte b15 = 1;
                                    k2fVar4.setOnClickListener(new View.OnClickListener(this) { // from class: atd
                                        public final /* synthetic */ jud b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b152 = b15;
                                            k2f k2fVar32 = k2fVar4;
                                            int i132 = i16;
                                            jud judVar = this.b;
                                            switch (b152) {
                                                case 0:
                                                    byte b16 = judVar.b;
                                                    FrameLayout[] frameLayoutArr = judVar.Q0;
                                                    if (judVar.D0.getAlpha() == 1.0f && judVar.w1 == null) {
                                                        if ((b16 != 1 && !(judVar.G1 instanceof g3f)) || i132 != 2) {
                                                            if (i132 != 1 || (b16 != 1 && !(judVar.G1 instanceof g3f))) {
                                                                if (!(judVar.G1 instanceof g3f)) {
                                                                    if (b16 != 1) {
                                                                        k2fVar32.a(!k2fVar32.w, true);
                                                                        boolean z5 = k2fVar32.w;
                                                                        if (i132 != 0) {
                                                                            judVar.J1 = z5;
                                                                            judVar.A1.b(z5);
                                                                            judVar.V0();
                                                                            break;
                                                                        } else {
                                                                            judVar.K1 = z5;
                                                                            if (z5) {
                                                                                judVar.C0.getImageReceiver().Y0 = true;
                                                                            }
                                                                            judVar.v1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    judVar.s1(i132, frameLayoutArr[i132].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (judVar.O0[1].w) {
                                                                    judVar.d1 = judVar.b1;
                                                                    judVar.C0.setImageDrawable(null);
                                                                    judVar.b1 = null;
                                                                    judVar.J1 = false;
                                                                    judVar.w1();
                                                                    judVar.V0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b16 == 1) {
                                                                            judVar.s1(0, true, true);
                                                                        } else {
                                                                            judVar.s1(i132, frameLayoutArr[i132].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    judVar.m1(judVar.d1 != null ? -1 : 0);
                                                                    if (b16 == 1) {
                                                                        judVar.s1(1, true, true);
                                                                    } else {
                                                                        judVar.s1(i132, frameLayoutArr[i132].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                judVar.O0[1].a(judVar.b1 != null, true);
                                                                judVar.A1();
                                                                judVar.U0.n1();
                                                                judVar.y1();
                                                                break;
                                                            }
                                                        } else {
                                                            k2fVar32.a(!k2fVar32.w, true);
                                                            boolean z6 = k2fVar32.w;
                                                            judVar.J1 = z6;
                                                            judVar.A1.b(z6);
                                                            judVar.V0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (judVar.E0.getAlpha() == 1.0f && i132 == 0) {
                                                        k2fVar32.a(!k2fVar32.w, true);
                                                        judVar.w.i = k2fVar32.w;
                                                        ord.s1(true, true);
                                                        judVar.z0.n1();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    i16++;
                                }
                            }
                            b5 = 1;
                        } else {
                            b5 = b4;
                        }
                        if (b2 != b5 || (this.G1 instanceof g3f)) {
                            this.K1 = false;
                            i7 = 0;
                            while (i7 < 2) {
                                ltd ltdVar = new ltd(this, context, i7, rect);
                                ViewGroup[] viewGroupArr2 = this.Q0;
                                viewGroupArr2[i7] = ltdVar;
                                if (i7 == 1 || b2 == 2) {
                                    ltdVar.setVisibility(4);
                                }
                                viewGroupArr2[i7].setWillNotDraw(false);
                                int i18 = e38.v4;
                                int i19 = e38.m5;
                                if (b2 == 2) {
                                    if (i7 == 0) {
                                        i19 = 321;
                                    }
                                    e = tzg.e(-1, i19, 83);
                                } else {
                                    if (i7 == 0) {
                                        i19 = 273;
                                    }
                                    e = tzg.e(-1, i19, 83);
                                }
                                if (i7 == 0) {
                                    if (b2 == 2) {
                                        i18 = 321;
                                    }
                                    f2 = i18;
                                } else {
                                    f2 = 316.0f;
                                }
                                e.height = an.M(f2);
                                if (e1()) {
                                    e.height += an.n;
                                }
                                if (i7 == 0) {
                                    Drawable drawable2 = this.r;
                                    Rect rect2 = an.Q;
                                    drawable2.getPadding(rect2);
                                    e.height = an.M(12.0f) + rect2.top + e.height;
                                }
                                viewGroupArr2[i7].setPadding(0, i7 == 0 ? an.M(12.0f) + rect.top : 0, 0, e1() ? an.n : 0);
                                this.y0.addView(viewGroupArr2[i7], e);
                                if (i7 == 1 || b2 == 2) {
                                    mtd mtdVar = new mtd(this, context, (byte) 0);
                                    ViewGroup[] viewGroupArr3 = this.T0;
                                    viewGroupArr3[i7] = mtdVar;
                                    mtdVar.setWillNotDraw(false);
                                    viewGroupArr3[i7].setPadding(0, an.M(3.0f), 0, 0);
                                    viewGroupArr3[i7].setClickable(true);
                                    viewGroupArr2[i7].addView(viewGroupArr3[i7], tzg.e(-1, 51, 80));
                                    TextView textView3 = new TextView(context);
                                    TextView[] textViewArr = this.R0;
                                    textViewArr[i7] = textView3;
                                    textView3.setTextSize(1, 15.0f);
                                    textViewArr[i7].setTypeface(an.o());
                                    TextView textView4 = textViewArr[i7];
                                    int i20 = ord.mf;
                                    qsd.X(textView4, i20, getResourceProvider());
                                    textViewArr[i7].setText(qo6.L0(2131752532));
                                    textViewArr[i7].setGravity(17);
                                    f3 = 21.0f;
                                    textViewArr[i7].setPadding(an.M(21.0f), 0, an.M(21.0f), 0);
                                    TextView textView5 = textViewArr[i7];
                                    int i21 = ord.c6;
                                    viewGroupArr = viewGroupArr2;
                                    qsd.R(textView5, ord.c0(getThemedColor(i21), 0), null, qsd.M(i21), getResourceProvider());
                                    viewGroupArr3[i7].addView(textViewArr[i7], tzg.e(-2, -1, 51));
                                    final byte b16 = 0;
                                    textViewArr[i7].setOnClickListener(new View.OnClickListener(this) { // from class: dtd
                                        public final /* synthetic */ jud b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b17 = b16;
                                            int i22 = i7;
                                            jud judVar = this.b;
                                            switch (b17) {
                                                case 0:
                                                    if (judVar.w1 == null) {
                                                        if (i22 == 0) {
                                                            judVar.m1 = judVar.n1;
                                                            judVar.n1(judVar.l1, 3, true);
                                                            judVar.n1(judVar.k1, 2, true);
                                                            judVar.n1(judVar.j1, 1, true);
                                                            judVar.n1(judVar.f1, 0, true);
                                                        } else {
                                                            TLRPC.TL_wallPaper tL_wallPaper2 = judVar.c1;
                                                            judVar.b1 = tL_wallPaper2;
                                                            ztd ztdVar2 = judVar.C0;
                                                            if (tL_wallPaper2 == null) {
                                                                ztdVar2.setImageDrawable(null);
                                                            } else {
                                                                oz5 b18 = oz5.b(tL_wallPaper2.document);
                                                                String str3 = judVar.L1;
                                                                TLRPC.TL_wallPaper tL_wallPaper3 = judVar.b1;
                                                                ztdVar2.h(1, tL_wallPaper3.document.size, b18, null, tL_wallPaper3, str3, null, "jpg");
                                                            }
                                                            judVar.O0[1].a(judVar.b1 != null, false);
                                                            float f4 = judVar.r1;
                                                            judVar.q1 = f4;
                                                            judVar.Y0.setProgress(f4);
                                                            judVar.C0.getImageReceiver().setAlpha(judVar.q1);
                                                            judVar.w1();
                                                            judVar.A1();
                                                        }
                                                        if (judVar.b != 2) {
                                                            if (judVar.b1 == null) {
                                                                if (judVar.J1) {
                                                                    judVar.J1 = false;
                                                                    judVar.O0[0].a(false, true);
                                                                    judVar.V0();
                                                                }
                                                                judVar.y1();
                                                            }
                                                            judVar.s1(0, true, true);
                                                            break;
                                                        } else {
                                                            judVar.s1(i22, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (judVar.w1 == null) {
                                                        if (judVar.b != 2) {
                                                            judVar.s1(0, true, true);
                                                            break;
                                                        } else {
                                                            judVar.s1(i22, false, true);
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
                                    textViewArr2[i7].setTypeface(an.o());
                                    qsd.X(textViewArr2[i7], i20, getResourceProvider());
                                    textViewArr2[i7].setText(qo6.L0(2131754169));
                                    textViewArr2[i7].setGravity(17);
                                    textViewArr2[i7].setPadding(an.M(21.0f), 0, an.M(21.0f), 0);
                                    qsd.R(textViewArr2[i7], ord.c0(getThemedColor(i21), 0), null, qsd.M(i21), getResourceProvider());
                                    viewGroupArr3[i7].addView(textViewArr2[i7], tzg.e(-2, -1, 53));
                                    TextView textView7 = textViewArr2[i7];
                                    r7 = 1;
                                    final char c = 1 == true ? 1 : 0;
                                    textView7.setOnClickListener(new View.OnClickListener(this) { // from class: dtd
                                        public final /* synthetic */ jud b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b17 = c;
                                            int i22 = i7;
                                            jud judVar = this.b;
                                            switch (b17) {
                                                case 0:
                                                    if (judVar.w1 == null) {
                                                        if (i22 == 0) {
                                                            judVar.m1 = judVar.n1;
                                                            judVar.n1(judVar.l1, 3, true);
                                                            judVar.n1(judVar.k1, 2, true);
                                                            judVar.n1(judVar.j1, 1, true);
                                                            judVar.n1(judVar.f1, 0, true);
                                                        } else {
                                                            TLRPC.TL_wallPaper tL_wallPaper2 = judVar.c1;
                                                            judVar.b1 = tL_wallPaper2;
                                                            ztd ztdVar2 = judVar.C0;
                                                            if (tL_wallPaper2 == null) {
                                                                ztdVar2.setImageDrawable(null);
                                                            } else {
                                                                oz5 b18 = oz5.b(tL_wallPaper2.document);
                                                                String str3 = judVar.L1;
                                                                TLRPC.TL_wallPaper tL_wallPaper3 = judVar.b1;
                                                                ztdVar2.h(1, tL_wallPaper3.document.size, b18, null, tL_wallPaper3, str3, null, "jpg");
                                                            }
                                                            judVar.O0[1].a(judVar.b1 != null, false);
                                                            float f4 = judVar.r1;
                                                            judVar.q1 = f4;
                                                            judVar.Y0.setProgress(f4);
                                                            judVar.C0.getImageReceiver().setAlpha(judVar.q1);
                                                            judVar.w1();
                                                            judVar.A1();
                                                        }
                                                        if (judVar.b != 2) {
                                                            if (judVar.b1 == null) {
                                                                if (judVar.J1) {
                                                                    judVar.J1 = false;
                                                                    judVar.O0[0].a(false, true);
                                                                    judVar.V0();
                                                                }
                                                                judVar.y1();
                                                            }
                                                            judVar.s1(0, true, true);
                                                            break;
                                                        } else {
                                                            judVar.s1(i22, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (judVar.w1 == null) {
                                                        if (judVar.b != 2) {
                                                            judVar.s1(0, true, true);
                                                            break;
                                                        } else {
                                                            judVar.s1(i22, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                } else {
                                    viewGroupArr = viewGroupArr2;
                                    f3 = 21.0f;
                                    r7 = 1;
                                }
                                if (i7 == r7) {
                                    TextView textView8 = new TextView(context);
                                    this.j2 = textView8;
                                    textView8.setLines(r7);
                                    this.j2.setSingleLine(r7);
                                    this.j2.setText(qo6.L0(2131753703));
                                    qsd.X(this.j2, ord.A6, getResourceProvider());
                                    this.j2.setTextSize(r7, 20.0f);
                                    this.j2.setTypeface(an.o());
                                    this.j2.setPadding(an.M(f3), an.M(6.0f), an.M(f3), an.M(8.0f));
                                    this.j2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                                    this.j2.setGravity(16);
                                    viewGroupArr[i7].addView(this.j2, tzg.d(-1, 48.0f, 51, 0.0f, 21.0f, 0.0f, 0.0f));
                                    esd esdVar = new esd(context);
                                    this.U0 = esdVar;
                                    xh6 xh6Var = new xh6(0, false);
                                    this.W0 = xh6Var;
                                    esdVar.setLayoutManager(xh6Var);
                                    esd esdVar2 = this.U0;
                                    hud hudVar = new hud(this, context);
                                    this.V0 = hudVar;
                                    esdVar2.setAdapter(hudVar);
                                    this.U0.i(new rm3((byte) 15));
                                    viewGroupArr[i7].addView(this.U0, tzg.d(-1, 100.0f, 51, 0.0f, 76.0f, 0.0f, 0.0f));
                                    this.U0.setOnItemClickListener(new ig9(this, (byte) 24));
                                    or5 or5Var = new or5(context);
                                    this.X0 = or5Var;
                                    or5Var.setText(qo6.L0(2131753698));
                                    viewGroupArr[i7].addView(this.X0, tzg.d(-1, -2.0f, 51, 0.0f, 175.0f, 0.0f, 0.0f));
                                    u11 u11Var = new u11(context, (ktd) getResourceProvider());
                                    this.Y0 = u11Var;
                                    u11Var.setProgress(this.q1);
                                    this.Y0.setReportChanges(true);
                                    this.Y0.setDelegate(new g9a((Object) this, (byte) 12));
                                    viewGroupArr[i7].addView(this.Y0, tzg.d(-1, 38.0f, 51, 5.0f, 211.0f, 5.0f, 0.0f));
                                } else {
                                    q qVar = new q(context, this.l0, new ntd(this));
                                    this.a0 = qVar;
                                    qVar.setResourcesProvider(getResourceProvider());
                                    if (b2 == 1) {
                                        viewGroupArr[i7].addView(this.a0, tzg.e(-1, -1, 1));
                                        boolean o = nrdVar.o();
                                        q qVar2 = this.a0;
                                        if (o) {
                                            qVar2.setMinBrightness(0.2f);
                                        } else {
                                            qVar2.setMinBrightness(0.05f);
                                            this.a0.setMaxBrightness(0.8f);
                                        }
                                        if (mrdVar != null) {
                                            int i22 = mrdVar.d != 0 ? 2 : 1;
                                            q qVar3 = this.a0;
                                            d1(1);
                                            qVar3.f(1, 2, i22, false);
                                            this.a0.e(mrdVar.c, 0);
                                            int i23 = mrdVar.d;
                                            if (i23 != 0) {
                                                this.a0.e(i23, 1);
                                            }
                                        }
                                    } else {
                                        viewGroupArr[i7].addView(this.a0, tzg.d(-1, -1.0f, 1, 0.0f, 0.0f, 0.0f, 48.0f));
                                    }
                                }
                                i7++;
                            }
                        }
                        w1();
                        if (!this.C0.getImageReceiver().A()) {
                            this.y0.setBackgroundColor(-16777216);
                        }
                        b6 = 1;
                        if (b2 != 1 && !(this.G1 instanceof g3f)) {
                            this.C0.getImageReceiver().E0 = true;
                        }
                    }
                    i4 = 0;
                    String[] strArr3 = new String[i4];
                    int[] iArr3 = new int[i4];
                    this.O0 = new k2f[i4];
                    if (i4 != 0) {
                    }
                    i6 = 0;
                    while (true) {
                        ktdVar = this.a;
                        if (i6 >= i4) {
                        }
                        i6++;
                        b3 = 1;
                    }
                    b4 = b3;
                    if (b2 == b4) {
                    }
                    if (b2 != b5) {
                    }
                    this.K1 = false;
                    i7 = 0;
                    while (i7 < 2) {
                    }
                    w1();
                    if (!this.C0.getImageReceiver().A()) {
                    }
                    b6 = 1;
                    if (b2 != 1) {
                        this.C0.getImageReceiver().E0 = true;
                    }
                } else {
                    if (!(obj instanceof h3f) || !"t".equals(((h3f) obj).a)) {
                        i4 = 2;
                        String[] strArr32 = new String[i4];
                        int[] iArr32 = new int[i4];
                        this.O0 = new k2f[i4];
                        if (i4 != 0) {
                        }
                        i6 = 0;
                        while (true) {
                            ktdVar = this.a;
                            if (i6 >= i4) {
                            }
                            i6++;
                            b3 = 1;
                        }
                        b4 = b3;
                        if (b2 == b4) {
                        }
                        if (b2 != b5) {
                        }
                        this.K1 = false;
                        i7 = 0;
                        while (i7 < 2) {
                        }
                        w1();
                        if (!this.C0.getImageReceiver().A()) {
                        }
                        b6 = 1;
                        if (b2 != 1) {
                        }
                    }
                    i4 = 0;
                    String[] strArr322 = new String[i4];
                    int[] iArr322 = new int[i4];
                    this.O0 = new k2f[i4];
                    if (i4 != 0) {
                    }
                    i6 = 0;
                    while (true) {
                        ktdVar = this.a;
                        if (i6 >= i4) {
                        }
                        i6++;
                        b3 = 1;
                    }
                    b4 = b3;
                    if (b2 == b4) {
                    }
                    if (b2 != b5) {
                    }
                    this.K1 = false;
                    i7 = 0;
                    while (i7 < 2) {
                    }
                    w1();
                    if (!this.C0.getImageReceiver().A()) {
                    }
                    b6 = 1;
                    if (b2 != 1) {
                    }
                }
            } else {
                b6 = 1;
            }
            this.z0.setAdapter(this.A0);
            mtd mtdVar2 = new mtd(this, context, b6);
            this.p0 = mtdVar2;
            mtdVar2.setWillNotDraw(false);
            mtd mtdVar3 = this.p0;
            this.fragmentView = mtdVar3;
            ViewTreeObserver viewTreeObserver = mtdVar3.getViewTreeObserver();
            ig5 ig5Var = new ig5(this, (byte) 3);
            this.V = ig5Var;
            viewTreeObserver.addOnGlobalLayoutListener(ig5Var);
            poe poeVar = new poe(context);
            this.o0 = poeVar;
            poeVar.b(new ix(this, (byte) 5));
            this.o0.setAdapter(new kn5(this, (byte) 4));
            an.B3(this.o0, getThemedColor(ord.m8));
            this.p0.addView(this.o0, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b2 != 0 ? 48.0f : 0.0f));
            UndoView undoView = new UndoView(this, context);
            this.q0 = undoView;
            undoView.setAdditionalTranslationY(an.M(51.0f));
            this.p0.addView(this.q0, tzg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            if (b2 != 0) {
                View view = new View(context);
                qsd.h(ord.P5, getResourceProvider(), view);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, 1, 83);
                layoutParams4.bottomMargin = an.M(48.0f);
                this.p0.addView(view, layoutParams4);
                FrameLayout frameLayout = new FrameLayout(context);
                this.g0 = frameLayout;
                boolean z5 = this.d;
                if (z5) {
                    int i24 = ord.X5;
                    frameLayout.setBackgroundColor(z5 ? ord.D0(i24) : getThemedColor(i24));
                } else {
                    qsd.h(ord.X5, getResourceProvider(), frameLayout);
                }
                this.p0.addView(this.g0, tzg.e(-1, 48, 83));
                ya1 ya1Var = new ya1(this, context);
                this.f0 = ya1Var;
                this.g0.addView(ya1Var, tzg.e(22, 8, 17));
                TextView textView9 = new TextView(context);
                this.i0 = textView9;
                textView9.setTextSize(1, 14.0f);
                TextView textView10 = this.i0;
                if (z5) {
                    i8 = ord.mf;
                    textView10.setTextColor(z5 ? ord.D0(i8) : getThemedColor(i8));
                } else {
                    i8 = ord.mf;
                    qsd.X(textView10, i8, getResourceProvider());
                }
                this.i0.setGravity(17);
                this.i0.setBackgroundDrawable(ord.c0(251658240, 0));
                this.i0.setPadding(an.M(29.0f), 0, an.M(29.0f), 0);
                this.i0.setText(qo6.L0(2131752532));
                this.i0.setTypeface(an.o());
                this.g0.addView(this.i0, tzg.e(-2, -1, 51));
                final byte b17 = 0;
                this.i0.setOnClickListener(new View.OnClickListener(this) { // from class: xsd
                    public final /* synthetic */ jud b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b122 = b17;
                        jud judVar = this.b;
                        switch (b122) {
                            case 0:
                                judVar.X0(false);
                                break;
                            case 1:
                                judVar.h1();
                                break;
                            case 2:
                                judVar.e.U(null, null);
                                break;
                            case 3:
                                judVar.W0(false);
                                break;
                            default:
                                judVar.W0(true);
                                break;
                        }
                    }
                });
                TextView textView11 = new TextView(context);
                this.h0 = textView11;
                textView11.setTextSize(1, 14.0f);
                TextView textView12 = this.h0;
                if (z5) {
                    textView12.setTextColor(z5 ? ord.D0(i8) : getThemedColor(i8));
                } else {
                    qsd.X(textView12, i8, getResourceProvider());
                }
                this.h0.setGravity(17);
                this.h0.setBackgroundDrawable(ord.c0(251658240, 0));
                this.h0.setPadding(an.M(29.0f), 0, an.M(29.0f), 0);
                this.h0.setText(qo6.L0(2131754169));
                this.h0.setTypeface(an.o());
                this.g0.addView(this.h0, tzg.e(-2, -1, 53));
                b7 = 1;
                this.h0.setOnClickListener(new View.OnClickListener(this) { // from class: xsd
                    public final /* synthetic */ jud b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b122 = b7;
                        jud judVar = this.b;
                        switch (b122) {
                            case 0:
                                judVar.X0(false);
                                break;
                            case 1:
                                judVar.h1();
                                break;
                            case 2:
                                judVar.e.U(null, null);
                                break;
                            case 3:
                                judVar.W0(false);
                                break;
                            default:
                                judVar.W0(true);
                                break;
                        }
                    }
                });
            } else {
                b7 = 1;
            }
            if (b2 == b7 && !ord.c1() && mrdVar != null && mrdVar.j != 4294967296L) {
                k1();
            }
            this.n0 = c1();
            o1(true);
            z1(false);
            this.c = new Scroller(getContext());
            yw5Var2 = this.parentLayout;
            if (yw5Var2 != null && yw5Var2.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().E(getThemedColor(ord.b5));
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
        yw5Var = this.parentLayout;
        if (yw5Var != null) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.r0 = new FrameLayout(context);
        b = 3;
        if (this.R1) {
            an.i3(new wsd(this, b), 2000L);
        }
        this.actionBar.y().a(0, R.drawable.outline_header_search).M().K(new vtd()).setSearchFieldHint(qo6.L0(2131745398));
        this.actionBar.setBackButtonDrawable(new jf7());
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle(qo6.L0(2131743621));
        asb asbVar2 = new asb(b, context, this);
        this.r0 = asbVar2;
        qsd.h(ord.X5, getResourceProvider(), asbVar2);
        this.r0.addView(this.actionBar, tzg.c(-2.0f, -1));
        oo9 oo9Var3 = new oo9(context);
        this.s0 = oo9Var3;
        oo9Var3.setVerticalScrollBarEnabled(true);
        this.s0.setItemAnimator(null);
        this.s0.setLayoutAnimation(null);
        this.s0.setLayoutManager(new xh6(1, false));
        final byte b102 = 2;
        this.s0.setVerticalScrollbarPosition(!qo6.a0 ? 1 : 2);
        oo9 oo9Var22 = this.s0;
        b2 = this.b;
        oo9Var22.setPadding(0, 0, 0, an.M(b2 == 0 ? 12.0f : 0.0f));
        this.s0.setOnItemClickListener(new m5(b9));
        this.r0.addView(this.s0, tzg.e(-1, -1, 51));
        qy4 qy4Var2 = new qy4(context, this.resourceProvider);
        this.u0 = qy4Var2;
        qy4Var2.setImageResource(R.drawable.floating_pencil);
        this.r0.addView(this.u0, qy4.b());
        ma2 ma2Var2 = new ma2(context);
        this.t0 = ma2Var2;
        this.s0.setAdapter(ma2Var2);
        this.y0 = new m7(b, context, this);
        this.A0 = new fud(this, context);
        this.x0 = createActionBar(context);
        if (an.S1()) {
        }
        this.x0.setBackButtonDrawable(new yf0(false));
        this.x0.setActionBarMenuOnItemClick(new ytd(this));
        i = 0;
        while (true) {
            ztdVarArr = this.B0;
            if (i < 2) {
            }
            ztdVarArr[i] = new ztd(this, (Activity) getContext());
            this.y0.addView(ztdVarArr[i], tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
            i++;
        }
        ztd ztdVar2 = ztdVarArr[0];
        this.C0 = ztdVar2;
        ztdVar2.setVisibility(0);
        ztdVarArr[1].setVisibility(8);
        if (b2 == 2) {
        }
        z2 = this.A0.e;
        byte b112 = 6;
        nrd nrdVar2 = this.j0;
        if (!z2) {
        }
        this.z0 = new etd(this, context);
        ftd ftdVar2 = new ftd(this);
        ftdVar2.C = false;
        this.z0.setItemAnimator(ftdVar2);
        this.z0.setVerticalScrollBarEnabled(true);
        this.z0.setOverScrollMode(2);
        etd etdVar3 = this.z0;
        if (b2 != 2) {
        }
        this.z0.setClipToPadding(false);
        this.z0.setLayoutManager(new xh6(1, true));
        this.z0.setVerticalScrollbarPosition(!qo6.a0 ? 1 : 2);
        m7 m7Var2 = this.y0;
        etd etdVar22 = this.z0;
        if (b2 != 1) {
        }
        this.z0.setOnScrollListener(new ncb(this, b112));
        this.y0.addView(this.x0, tzg.c(-2.0f, i3));
        x2f x2fVar2 = new x2f(context);
        this.A1 = x2fVar2;
        x2fVar2.n = new ysd(this, (byte) 2);
        mrd mrdVar2 = this.w;
        if (b2 != 1) {
        }
        if (b2 == 2) {
        }
        Rect rect3 = new Rect();
        Drawable e22 = w50.e(context, R.drawable.sheet_shadow_round);
        this.r = e22;
        e22.getPadding(rect3);
        Drawable drawable3 = this.r;
        int themedColor2 = getThemedColor(ord.X5);
        this.s = themedColor2;
        drawable3.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
        de9.o(new TextPaint(1), an.M(14.0f));
        obj = this.G1;
        if (b2 != 1) {
        }
        if (obj instanceof g3f) {
        }
        i4 = 3;
        String[] strArr3222 = new String[i4];
        int[] iArr3222 = new int[i4];
        this.O0 = new k2f[i4];
        if (i4 != 0) {
        }
        i6 = 0;
        while (true) {
            ktdVar = this.a;
            if (i6 >= i4) {
            }
            i6++;
            b3 = 1;
        }
        b4 = b3;
        if (b2 == b4) {
        }
        if (b2 != b5) {
        }
        this.K1 = false;
        i7 = 0;
        while (i7 < 2) {
        }
        w1();
        if (!this.C0.getImageReceiver().A()) {
        }
        b6 = 1;
        if (b2 != 1) {
        }
        this.z0.setAdapter(this.A0);
        mtd mtdVar22 = new mtd(this, context, b6);
        this.p0 = mtdVar22;
        mtdVar22.setWillNotDraw(false);
        mtd mtdVar32 = this.p0;
        this.fragmentView = mtdVar32;
        ViewTreeObserver viewTreeObserver2 = mtdVar32.getViewTreeObserver();
        ig5 ig5Var2 = new ig5(this, (byte) 3);
        this.V = ig5Var2;
        viewTreeObserver2.addOnGlobalLayoutListener(ig5Var2);
        poe poeVar2 = new poe(context);
        this.o0 = poeVar2;
        poeVar2.b(new ix(this, (byte) 5));
        this.o0.setAdapter(new kn5(this, (byte) 4));
        an.B3(this.o0, getThemedColor(ord.m8));
        this.p0.addView(this.o0, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b2 != 0 ? 48.0f : 0.0f));
        UndoView undoView2 = new UndoView(this, context);
        this.q0 = undoView2;
        undoView2.setAdditionalTranslationY(an.M(51.0f));
        this.p0.addView(this.q0, tzg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        if (b2 != 0) {
        }
        if (b2 == b7) {
            k1();
        }
        this.n0 = c1();
        o1(true);
        z1(false);
        this.c = new Scroller(getContext());
        yw5Var2 = this.parentLayout;
        if (yw5Var2 != null) {
            this.parentLayout.getBottomSheet().E(getThemedColor(ord.b5));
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
    
        r5 = ord.C0(ord.ze);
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
    
        r5 = ord.C0(ord.Ae);
        r8 = r2.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0057, code lost:
    
        r5 = ord.C0(ord.Be);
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
            mrd mrdVar = this.w;
            if (i == 1 || i == 2) {
                long j = this.N;
                if (j == 0) {
                    int C0 = ord.C0(ord.ye);
                    int i2 = (int) mrdVar.j;
                    if (i2 == 0) {
                        i2 = C0;
                    }
                }
            }
            if (i == 1 || i == 3) {
                if (this.y == mrdVar.d) {
                    int i3 = mrdVar.e;
                    int i4 = this.I;
                    if (i4 == 0 ? i3 == 0 || i3 == mrdVar.c : i4 == i3) {
                        int i5 = mrdVar.f;
                        int i6 = this.J;
                        if (i6 == 0 ? i5 == 0 : i6 == i5) {
                            int i7 = mrdVar.g;
                            int i8 = this.K;
                            if (i8 == 0 ? i7 == 0 : i8 == i7) {
                                int i9 = mrdVar.h;
                                int i10 = this.L;
                                if (i10 == 0 ? i9 == 0 : i10 == i9) {
                                    if (this.M == mrdVar.i) {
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

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        byte b = 1;
        if (i == e38.v3) {
            if (this.O1 == ((Long) objArr[2]).longValue()) {
                this.a2 = (opc) objArr[0];
                u1(true);
                return;
            }
            return;
        }
        if (i == e38.r4) {
            oo9 oo9Var = this.s0;
            if (oo9Var != null) {
                int childCount = oo9Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.s0.getChildAt(i3);
                    if (childAt instanceof vl3) {
                        ((vl3) childAt).i0(0, true);
                    }
                }
                return;
            }
            return;
        }
        if (i == e38.s4) {
            etd etdVar = this.z0;
            if (etdVar != null) {
                etdVar.n1();
                return;
            }
            return;
        }
        if (i == e38.I4) {
            if (this.y0 != null) {
                o1(true);
                return;
            }
            return;
        }
        if (i == e38.o4) {
            Object obj = this.G1;
            if (obj instanceof h3f) {
                h3f h3fVar = (h3f) obj;
                if (h3fVar.a == null) {
                    h3fVar.a = (String) objArr[0];
                    return;
                }
                return;
            }
            return;
        }
        long j = 0;
        if (i != e38.n4) {
            if (i != e38.D5 || this.O1 == 0) {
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
            TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) arrayList.get(i4);
            if ((wallPaper instanceof TLRPC.TL_wallPaper) && wallPaper.pattern) {
                TLRPC.Document document = wallPaper.document;
                if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                    this.Z0.add(wallPaper);
                    hashMap.put(Long.valueOf(wallPaper.document.id), wallPaper);
                }
                mrd mrdVar = this.w;
                if (mrdVar != null && (str = mrdVar.o) != null && str.equals(wallPaper.slug)) {
                    this.b1 = (TLRPC.TL_wallPaper) wallPaper;
                    o1(false);
                    w1();
                } else if (mrdVar == null) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = this.b1;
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
        if (!z && (tL_wallPaper = this.b1) != null) {
            this.Z0.add(0, tL_wallPaper);
        }
        hud hudVar = this.V0;
        if (hudVar != null) {
            hudVar.f();
        }
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) arrayList.get(i5);
            if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                j = q57.s(j, wallPaper2.id);
            }
        }
        ctc ctcVar = new ctc();
        ctcVar.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(ctcVar, new ctd(this, b)), this.classGuid);
    }

    public boolean e1() {
        yw5 yw5Var = this.parentLayout;
        return (yw5Var == null || yw5Var.getBottomSheet() == null) ? false : true;
    }

    public final void f1() {
        cq8 cq8Var = this.V1;
        if (cq8Var != null) {
            cq8Var.invalidate();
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
                k2f[] k2fVarArr = this.O0;
                if (i3 >= k2fVarArr.length) {
                    break;
                }
                k2f k2fVar = k2fVarArr[i3];
                if (k2fVar != null) {
                    k2fVar.setDimAmount(this.R1 ? this.s1 * this.t1 : 0.0f);
                    this.O0[i3].invalidate();
                }
                i3++;
            }
        }
        if (this.s0 != null) {
            for (int i4 = 0; i4 < this.s0.getChildCount(); i4++) {
                View childAt = this.s0.getChildAt(i4);
                if (childAt instanceof zn1) {
                    q1((zn1) childAt);
                    childAt.invalidate();
                }
            }
        }
        if (this.z0 != null) {
            for (int i5 = 0; i5 < this.z0.getChildCount(); i5++) {
                View childAt2 = this.z0.getChildAt(i5);
                if (childAt2 instanceof zn1) {
                    q1((zn1) childAt2);
                    childAt2.invalidate();
                }
            }
        }
        aud audVar = this.E1;
        if (audVar != null) {
            audVar.invalidate();
        }
        aud audVar2 = this.F1;
        if (audVar2 != null) {
            audVar2.invalidate();
        }
        gtd gtdVar = this.H0;
        if (gtdVar != null) {
            gtdVar.invalidate();
        }
    }

    public final void g1(uj1 uj1Var) {
        if (getParentActivity() == null) {
            return;
        }
        kh6 kh6Var = new kh6(23, this.currentAccount, this.a, getParentActivity(), this);
        kh6Var.n1(uj1Var);
        kh6Var.m1(this.a2, true);
        kh6Var.o1(this.O1);
        if (!e1()) {
            kh6Var.K2 = new wsd(this, (byte) 1);
        }
        showDialog(kh6Var);
    }

    @Override // ax3
    public final int getObserverTag() {
        return this.y1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final krd getResourceProvider() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return this.Q1 ? c1() : super.getThemeDescriptions();
    }

    public final void h1() {
        nrd nrdVar = ord.M;
        if (nrdVar == null) {
            return;
        }
        int i = nrdVar.d0;
        mrd i2 = i >= 0 ? (mrd) nrdVar.e0.get(i) : nrdVar.i(false);
        if (this.w != null) {
            j1();
            ord.y1(this.j0, true, false, false, false, false);
            if (ord.M != null) {
                ord.O = false;
                ord.P = false;
                ord.M = null;
            }
            ord.q(this.j0, true, this.k0);
            ((ActionBarLayout) this.parentLayout).W(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).W(false, false);
            File file = new File(this.j0.b);
            nrd nrdVar2 = this.j0;
            ord.r(file, nrdVar2.a, nrdVar2.J, false);
            kq7.w1(this.j0.I).P4(this.j0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.j0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            e38.e().k(e38.y4, nrdVar, i2, Boolean.valueOf(this.m0));
        }
        ord.M1(eVar);
    }

    public final void i1(TLObject tLObject) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        boolean z = tLObject instanceof yhc;
        mrd mrdVar = this.w;
        byte b = 0;
        if (z) {
            yhc yhcVar = (yhc) tLObject;
            this.Z0.clear();
            HashMap hashMap = this.a1;
            hashMap.clear();
            int size = yhcVar.wallpapers.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                if (yhcVar.wallpapers.get(i) instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) yhcVar.wallpapers.get(i);
                    if (tL_wallPaper2.pattern) {
                        TLRPC.Document document = tL_wallPaper2.document;
                        if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                            this.Z0.add(tL_wallPaper2);
                            hashMap.put(Long.valueOf(tL_wallPaper2.document.id), tL_wallPaper2);
                        }
                        if (mrdVar != null && (str = mrdVar.o) != null && str.equals(tL_wallPaper2.slug)) {
                            this.b1 = tL_wallPaper2;
                            o1(false);
                            w1();
                        } else if (mrdVar == null) {
                            TLRPC.TL_wallPaper tL_wallPaper3 = this.b1;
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
            if (!z2 && (tL_wallPaper = this.b1) != null) {
                this.Z0.add(0, tL_wallPaper);
            }
            hud hudVar = this.V0;
            if (hudVar != null) {
                hudVar.f();
            }
            at7.b0(this.currentAccount).u1(1, yhcVar.wallpapers);
        }
        if (this.b1 != null || mrdVar == null || TextUtils.isEmpty(mrdVar.o)) {
            return;
        }
        btc btcVar = new btc();
        TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
        tL_inputWallPaperSlug.slug = mrdVar.o;
        btcVar.wallpaper = tL_inputWallPaperSlug;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(btcVar, new ctd(this, b)), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.b != 2) {
            return false;
        }
        if (!this.f2 || motionEvent == null) {
            return true;
        }
        return motionEvent.getY() <= ((float) (a.getCurrentActionBarHeight() + an.m));
    }

    public final void j1() {
        TLRPC.TL_wallPaper tL_wallPaper;
        mrd mrdVar = this.w;
        if (mrdVar == null || TextUtils.isEmpty(mrdVar.o) || (tL_wallPaper = this.b1) == null || tL_wallPaper.document == null) {
            return;
        }
        try {
            hk4.I(this.currentAccount);
            t2f.e(ru5.c(mrdVar.o), new rrb(hk4.M(this.b1.document, null, true, true), (byte) 3));
        } catch (Throwable th) {
            mk4.g(th, true);
        }
    }

    public final void k1() {
        l1(2, true);
    }

    public final void l1(int i, boolean z) {
        mrd mrdVar;
        int i2;
        if (getParentActivity() == null || this.n == i || this.w1 != null || (mrdVar = this.w) == null) {
            return;
        }
        if (z && i == 2 && (ord.c1() || mrdVar.j == 4294967296L)) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = qo6.M0(2131752493, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            if (!ord.c1() || (ord.c1() && ord.I.m0.d != 0)) {
                dfVar.X = qo6.M0(2131752492, null);
                alertDialog$Builder.j(qo6.M0(2131745679, null), new ysd(this, (byte) 5));
                alertDialog$Builder.g(qo6.M0(2131751694, null), new ysd(this, (byte) 6));
            } else {
                dfVar.X = qo6.M0(2131752472, null);
                alertDialog$Builder.j(qo6.M0(2131752495, null), new ysd(this, (byte) 7));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            }
            showDialog(dfVar);
            return;
        }
        int i3 = this.n;
        this.n = i;
        if (i == 1) {
            i2 = i3;
            this.h.setText(qo6.M0(2131751938, null));
            int i4 = mrdVar.d != 0 ? 2 : 1;
            q qVar = this.a0;
            d1(1);
            qVar.f(1, 2, i4, false);
            this.a0.e(mrdVar.c, 0);
            int i5 = mrdVar.d;
            if (i5 != 0) {
                this.a0.e(i5, 1);
            }
            if (i2 == 2 || (i2 == 3 && mrdVar.g != 0)) {
                this.A0.s(0);
            }
        } else if (i != 2) {
            if (i == 3) {
                this.h.setText(qo6.M0(2131751937, null));
                int i6 = mrdVar.f != 0 ? mrdVar.h != 0 ? 4 : mrdVar.g != 0 ? 3 : 2 : 1;
                q qVar2 = this.a0;
                d1(3);
                qVar2.f(2, 4, i6, true);
                this.a0.e(mrdVar.h, 3);
                this.a0.e(mrdVar.g, 2);
                this.a0.e(mrdVar.f, 1);
                q qVar3 = this.a0;
                int i7 = mrdVar.e;
                if (i7 == 0) {
                    i7 = mrdVar.c;
                }
                qVar3.e(i7, 0);
                this.P0[1].b(0, mrdVar.e);
                this.P0[1].b(1, mrdVar.f);
                this.P0[1].b(2, mrdVar.g);
                this.P0[1].b(3, mrdVar.h);
                if (mrdVar.g != 0) {
                    fud fudVar = this.A0;
                    if (i3 == 1) {
                        fudVar.i(0);
                    } else {
                        fudVar.g(0);
                    }
                } else if (i3 == 2) {
                    this.A0.s(0);
                }
                this.z0.C0(0, an.M(60.0f), null);
                r1();
            }
            i2 = i3;
        } else {
            this.h.setText(qo6.M0(2131751939, null));
            int themedColor = getThemedColor(ord.ye);
            int i8 = ord.ze;
            int themedColor2 = ord.e1(i8) ? getThemedColor(i8) : 0;
            int i9 = ord.Ae;
            int themedColor3 = ord.e1(i9) ? getThemedColor(i9) : 0;
            int i10 = ord.Be;
            int themedColor4 = ord.e1(i10) ? getThemedColor(i10) : 0;
            long j = mrdVar.k;
            int i11 = (int) j;
            if (i11 == 0 && j != 0) {
                themedColor2 = 0;
            }
            long j2 = mrdVar.l;
            int i12 = (int) j2;
            if (i12 == 0 && j2 != 0) {
                themedColor3 = 0;
            }
            long j3 = mrdVar.m;
            int i13 = (int) j3;
            if (i13 == 0 && j3 != 0) {
                themedColor4 = 0;
            }
            int i14 = (int) mrdVar.j;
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
            if (i2 == 1 || mrdVar.g == 0) {
                this.A0.i(0);
            } else {
                this.A0.g(0);
            }
            this.z0.C0(0, an.M(60.0f), null);
        }
        if (i != 1 && i != 3) {
            this.a0.setMinBrightness(0.0f);
            this.a0.setMaxBrightness(1.0f);
            return;
        }
        if (i2 == 2 && this.Q0[1].getVisibility() == 0) {
            s1(0, true, true);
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
        TLRPC.TL_wallPaper tL_wallPaper = (i < 0 || i >= this.Z0.size()) ? this.d1 : (TLRPC.TL_wallPaper) this.Z0.get(i);
        if (tL_wallPaper == null) {
            return;
        }
        ValueAnimator valueAnimator = this.h2;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.h2.cancel();
        }
        ztd[] ztdVarArr = this.B0;
        ztd ztdVar = ztdVarArr[0];
        ztd ztdVar2 = ztdVarArr[1];
        ztdVarArr[0] = ztdVar2;
        ztdVarArr[1] = ztdVar;
        this.y0.removeView(ztdVar2);
        this.y0.addView(ztdVarArr[0], this.y0.indexOfChild(ztdVarArr[1]) + 1);
        ztd ztdVar3 = ztdVarArr[0];
        this.C0 = ztdVar3;
        ztdVar3.setBackground(ztdVarArr[1].getBackground());
        this.C0.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
        z1(false);
        x1();
        ztdVarArr[1].setVisibility(0);
        ztdVarArr[1].setAlpha(1.0f);
        this.C0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h2 = ofFloat;
        ofFloat.addUpdateListener(new ug0(this, (byte) 14));
        this.h2.addListener(new otd(this, (byte) 0));
        this.h2.setInterpolator(d93.f);
        this.h2.setDuration(300L);
        this.h2.start();
        this.C0.getImageReceiver().v1 = (short) 300;
        this.C0.getImageReceiver().Y(oz5.b(tL_wallPaper.document), this.L1, null, null, null, tL_wallPaper.document.size, "jpg", tL_wallPaper, 1);
        this.C0.f();
        this.b1 = tL_wallPaper;
        this.J1 = this.O0[2].w;
        w1();
    }

    public final void n1(int i, int i2, boolean z) {
        zu7 zu7Var;
        if (i2 == 0) {
            this.e1 = i;
        } else if (i2 == 1) {
            this.g1 = i;
        } else if (i2 == 2) {
            this.h1 = i;
        } else if (i2 == 3) {
            this.i1 = i;
        }
        z1(z);
        if (this.O0 != null) {
            int i3 = 0;
            while (true) {
                k2f[] k2fVarArr = this.O0;
                if (i3 >= k2fVarArr.length) {
                    break;
                }
                k2f k2fVar = k2fVarArr[i3];
                if (k2fVar != null) {
                    k2fVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.h1 != 0) {
            if (this.Y0 != null && ord.I.o()) {
                this.Y0.setTwoSided(true);
            }
            Drawable background = this.C0.getBackground();
            if (background instanceof zu7) {
                zu7Var = (zu7) background;
            } else {
                zu7Var = new zu7();
                zu7Var.t(this.C0);
                if (this.I1) {
                    zu7Var.p(false);
                }
            }
            zu7 zu7Var2 = zu7Var;
            zu7Var2.q(true, this.e1, this.g1, this.h1, this.i1);
            this.C0.setBackground(zu7Var2);
            this.o1 = zu7.g(this.e1, this.g1, this.h1, this.i1);
            this.p1 = 754974720;
        } else if (this.g1 != 0) {
            this.C0.setBackground(new GradientDrawable(pg0.c(this.m1), new int[]{this.e1, this.g1}));
            int X0 = an.X0(an.y0(this.e1, this.g1), false);
            this.p1 = X0;
            this.o1 = X0;
        } else {
            this.C0.setBackgroundColor(this.e1);
            int X02 = an.X0(this.e1, false);
            this.p1 = X02;
            this.o1 = X02;
        }
        int i4 = ord.Wc;
        boolean e1 = ord.e1(i4);
        ktd ktdVar = this.a;
        if (!e1 || (this.C0.getBackground() instanceof zu7)) {
            ktdVar.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        } else if (ord.r0() instanceof zu7) {
            getThemedColor(i4);
            ktdVar.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        }
        ImageView imageView = this.K0;
        if (imageView != null) {
            qsd.s(imageView, ord.Tc, ktdVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.L0;
        if (imageView2 != null) {
            qsd.s(imageView2, ord.Tc, ktdVar, PorterDuff.Mode.MULTIPLY);
        }
        ztd ztdVar = this.C0;
        if (ztdVar != null) {
            ztdVar.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
            this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
            this.C0.invalidate();
            if (ord.I.o() && (this.C0.getBackground() instanceof zu7)) {
                u11 u11Var = this.Y0;
                if (u11Var != null) {
                    u11Var.setTwoSided(true);
                }
                if (this.q1 < 0.0f) {
                    this.C0.getImageReceiver().V(((zu7) this.C0.getBackground()).h);
                }
            } else {
                this.C0.getImageReceiver().V(null);
                u11 u11Var2 = this.Y0;
                if (u11Var2 != null) {
                    u11Var2.setTwoSided(false);
                }
            }
            u11 u11Var3 = this.Y0;
            if (u11Var3 != null) {
                u11Var3.setProgress(this.q1);
            }
        }
        etd etdVar = this.z0;
        if (etdVar != null) {
            etdVar.n1();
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
        ztd ztdVar;
        ImageView imageView;
        ImageView imageView2;
        ColorDrawable colorDrawable;
        zu7 zu7Var;
        mrd mrdVar = this.w;
        byte b = 0;
        byte b2 = this.b;
        if (b2 == 0 && mrdVar == null) {
            this.C0.setBackground(ord.q0());
        } else {
            if (b2 == 2) {
                Object obj = this.G1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
                    TLRPC.PhotoSize y = z ? hk4.y(tL_wallPaper.document.thumbs, 100, false, null, false) : null;
                    BitmapDrawable bitmapDrawable = y instanceof TLRPC.TL_photoStrippedSize ? new BitmapDrawable(nz5.B("b", y.bytes)) : null;
                    ztd ztdVar2 = this.C0;
                    ztdVar2.a.Y(oz5.b(tL_wallPaper.document), this.L1, oz5.c(y, tL_wallPaper.document), "100_100_b", bitmapDrawable, tL_wallPaper.document.size, "jpg", tL_wallPaper, 1);
                    ztdVar2.f();
                } else if (obj instanceof g3f) {
                    g3f g3fVar = (g3f) obj;
                    int i4 = g3fVar.f;
                    int i5 = g3fVar.e;
                    int i6 = g3fVar.d;
                    int i7 = g3fVar.c;
                    int i8 = g3fVar.b;
                    this.m1 = i4;
                    n1(i8, 0, false);
                    if (i7 != 0) {
                        n1(i7, 1, false);
                    }
                    n1(i6, 2, false);
                    n1(i5, 3, false);
                    TLRPC.TL_wallPaper tL_wallPaper2 = this.b1;
                    if (tL_wallPaper2 != null) {
                        ztd ztdVar3 = this.C0;
                        oz5 b3 = oz5.b(tL_wallPaper2.document);
                        String str = this.L1;
                        TLRPC.TL_wallPaper tL_wallPaper3 = this.b1;
                        ztdVar3.h(1, tL_wallPaper3.document.size, b3, null, tL_wallPaper3, str, null, "jpg");
                    } else if ("d".equals(g3fVar.a)) {
                        Point point = an.q;
                        this.C0.setImageBitmap(k0c.d(R.raw.default_pattern, Math.min(point.x, point.y), Math.max(point.x, point.y), Build.VERSION.SDK_INT >= 29 ? 1459617792 : zu7.g(i8, i7, i6, i5)));
                    }
                } else if (obj instanceof h3f) {
                    Bitmap bitmap = this.H1;
                    if (bitmap != null) {
                        this.C0.setImageBitmap(bitmap);
                    } else {
                        h3f h3fVar = (h3f) obj;
                        File file = h3fVar.e;
                        if (file != null) {
                            this.C0.p(file.getAbsolutePath(), this.L1, null);
                        } else {
                            File file2 = h3fVar.d;
                            if (file2 != null) {
                                this.C0.p(file2.getAbsolutePath(), this.L1, null);
                            } else if ("t".equals(h3fVar.a)) {
                                this.C0.setImageDrawable(ord.Z0(false));
                            } else {
                                int i9 = h3fVar.b;
                                if (i9 != 0) {
                                    this.C0.setImageResource(i9);
                                }
                            }
                        }
                    }
                } else if (obj instanceof x17) {
                    x17 x17Var = (x17) obj;
                    TLRPC.Photo photo = x17Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize y2 = hk4.y(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize y3 = hk4.y(x17Var.K.sizes, this.M1, true, null, false);
                        TLRPC.PhotoSize photoSize = y3 != y2 ? y3 : null;
                        this.C0.h(1, photoSize != null ? photoSize.size : 0, oz5.i(photoSize, x17Var.K), oz5.i(y2, x17Var.K), x17Var, this.L1, "100_100_b", "jpg");
                    } else {
                        ztd ztdVar4 = this.C0;
                        String str2 = x17Var.C;
                        String str3 = this.L1;
                        String str4 = x17Var.D;
                        ztdVar4.getClass();
                        ztdVar4.l(oz5.g(str2), str3, oz5.g(str4), "100_100_b", null, null, 0, null);
                    }
                }
            } else if (mrdVar == null) {
                this.C0.setBackground(ord.q0());
            } else {
                lg0 lg0Var = this.z1;
                if (lg0Var != null) {
                    lg0Var.dispose();
                    this.z1 = null;
                }
                int C0 = ord.C0(ord.ye);
                int i10 = (int) mrdVar.j;
                int i11 = i10 != 0 ? i10 : C0;
                int C02 = ord.C0(ord.ze);
                long j = mrdVar.k;
                int i12 = (int) j;
                if (i12 != 0) {
                    C02 = i12;
                } else if (j != 0) {
                    C02 = 0;
                }
                int C03 = ord.C0(ord.Ae);
                long j2 = mrdVar.l;
                int i13 = (int) j2;
                if (i13 != 0) {
                    C03 = i13;
                } else if (j2 != 0) {
                    C03 = 0;
                }
                int C04 = ord.C0(ord.Be);
                long j3 = mrdVar.m;
                int i14 = (int) j3;
                if (i14 != 0) {
                    C04 = i14;
                } else if (j3 != 0) {
                    i = 0;
                    if (!TextUtils.isEmpty(mrdVar.o) || ord.c1()) {
                        i2 = C02;
                        i3 = C03;
                        r0 = ord.r0();
                        if (r0 != null) {
                            if (r0 instanceof zu7) {
                                ((zu7) r0).t(this.C0);
                            }
                            this.C0.setBackground(r0);
                        }
                    } else {
                        if (C03 != 0) {
                            Drawable background = this.C0.getBackground();
                            if (background instanceof zu7) {
                                zu7Var = (zu7) background;
                            } else {
                                zu7Var = new zu7();
                                zu7Var.t(this.C0);
                                if (this.I1) {
                                    zu7Var.p(false);
                                }
                            }
                            zu7 zu7Var2 = zu7Var;
                            i2 = C02;
                            i3 = C03;
                            zu7Var2.q(true, i11, i2, i3, i);
                            colorDrawable = zu7Var2;
                        } else {
                            i2 = C02;
                            i3 = C03;
                            if (i2 != 0) {
                                pg0 pg0Var = new pg0(pg0.c(mrdVar.n), new int[]{i11, i2});
                                this.z1 = pg0Var.f(mgf.X0(3), new std(this, b), 100L);
                                colorDrawable = pg0Var;
                            } else {
                                colorDrawable = new ColorDrawable(i11);
                            }
                        }
                        this.C0.setBackground(colorDrawable);
                        TLRPC.TL_wallPaper tL_wallPaper4 = this.b1;
                        if (tL_wallPaper4 != null) {
                            ztd ztdVar5 = this.C0;
                            oz5 b4 = oz5.b(tL_wallPaper4.document);
                            String str5 = this.L1;
                            TLRPC.TL_wallPaper tL_wallPaper5 = this.b1;
                            ztdVar5.h(1, tL_wallPaper5.document.size, b4, null, tL_wallPaper5, str5, null, "jpg");
                        }
                    }
                    if (i2 != 0) {
                        int X0 = an.X0(i11, false);
                        this.p1 = X0;
                        this.o1 = X0;
                    } else if (i3 != 0) {
                        this.o1 = zu7.g(i11, i2, i3, i);
                        this.p1 = 754974720;
                    } else {
                        int X02 = an.X0(an.y0(i11, i2), false);
                        this.p1 = X02;
                        this.o1 = X02;
                    }
                    ztdVar = this.C0;
                    if (ztdVar != null) {
                        ztdVar.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
                        this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
                        this.C0.invalidate();
                        if (ord.I.o() && (this.C0.getBackground() instanceof zu7)) {
                            u11 u11Var = this.Y0;
                            if (u11Var != null) {
                                u11Var.setTwoSided(true);
                            }
                            if (this.q1 < 0.0f) {
                                this.C0.getImageReceiver().V(((zu7) this.C0.getBackground()).h);
                            }
                        } else {
                            this.C0.getImageReceiver().V(null);
                            u11 u11Var2 = this.Y0;
                            if (u11Var2 != null) {
                                u11Var2.setTwoSided(false);
                            }
                        }
                        u11 u11Var3 = this.Y0;
                        if (u11Var3 != null) {
                            u11Var3.setProgress(this.q1);
                        }
                    }
                    if (this.O0 != null) {
                        int i15 = 0;
                        while (true) {
                            k2f[] k2fVarArr = this.O0;
                            if (i15 >= k2fVarArr.length) {
                                break;
                            }
                            k2fVarArr[i15].b(0, i11);
                            this.O0[i15].b(1, i2);
                            this.O0[i15].b(2, i3);
                            this.O0[i15].b(3, i);
                            i15++;
                        }
                    }
                    imageView = this.K0;
                    ktd ktdVar = this.a;
                    if (imageView != null) {
                        qsd.s(imageView, ord.Tc, ktdVar, PorterDuff.Mode.MULTIPLY);
                    }
                    imageView2 = this.L0;
                    if (imageView2 != null) {
                        qsd.s(imageView2, ord.Tc, ktdVar, PorterDuff.Mode.MULTIPLY);
                    }
                    f1();
                }
                i = C04;
                if (TextUtils.isEmpty(mrdVar.o)) {
                }
                i2 = C02;
                i3 = C03;
                r0 = ord.r0();
                if (r0 != null) {
                }
                if (i2 != 0) {
                }
                ztdVar = this.C0;
                if (ztdVar != null) {
                }
                if (this.O0 != null) {
                }
                imageView = this.K0;
                ktd ktdVar2 = this.a;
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
        yw5 yw5Var = this.parentLayout;
        if (yw5Var == null || yw5Var.getBottomSheet() == null) {
            return;
        }
        this.parentLayout.getBottomSheet().E(getThemedColor(ord.b5));
        if (this.b != 2 || this.O1 == 0) {
            return;
        }
        this.parentLayout.getBottomSheet().u0(-16777216);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        e38.f(this.currentAccount).b(this, e38.v3);
        e38.e().b(this, e38.r4);
        e38.e().b(this, e38.s4);
        getNotificationCenter().b(this, e38.D5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            e38.e().b(this, e38.I4);
        }
        if (b == 2 || b == 1) {
            ord.N = true;
        }
        if (b == 0 && this.w == null) {
            this.J1 = ord.f0;
        } else {
            Point point = an.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / an.p));
            sb.append("_");
            this.L1 = ayb.j(sb, (int) (max / an.p), "_f");
            this.M1 = Math.max(point.x, point.y);
            e38.e().b(this, e38.o4);
            e38.e().b(this, e38.n4);
            this.y1 = cx3.q(this.currentAccount).k();
            if (this.Z0 == null) {
                this.Z0 = new ArrayList();
                at7.b0(this.currentAccount).p0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        e38.f(this.currentAccount).n(this, e38.v3);
        e38.e().n(this, e38.r4);
        e38.e().n(this, e38.s4);
        getNotificationCenter().n(this, e38.D5);
        mtd mtdVar = this.p0;
        if (mtdVar != null && this.V != null) {
            mtdVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.V);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.u1 == null) {
            an.h3(new wbb((byte) 8));
        }
        int i = e38.I4;
        if (b == 2) {
            Bitmap bitmap = this.B1;
            if (bitmap != null) {
                bitmap.recycle();
                this.B1 = null;
            }
            this.a.k(null, null, null);
            e38.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            e38.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            e38.e().n(this, e38.o4);
            e38.e().n(this, e38.n4);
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
        ord.b = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ma2 ma2Var = this.t0;
        if (ma2Var != null) {
            ma2Var.f();
        }
        fud fudVar = this.A0;
        if (fudVar != null) {
            fudVar.f();
        }
        if (this.J1) {
            this.A1.b(true);
        }
        ord.b = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a1();
            try {
                poe poeVar = this.o0;
                if (poeVar != null) {
                    an.B3(poeVar, getThemedColor(ord.m8));
                }
                u11 u11Var = this.Y0;
                if (u11Var != null) {
                    u11Var.setOuterColor(getThemedColor(ord.Ej));
                    this.Y0.invalidate();
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (z || this.b != 2) {
            return;
        }
        this.a.k(null, null, null);
        e38.e().k(e38.I4, new Object[0]);
    }

    public final void p1(long j) {
        this.O1 = j;
        this.P1 = j == 0 || j == getUserConfig().e();
    }

    public final void q1(zn1 zn1Var) {
        float f;
        if (this.C0 == null) {
            return;
        }
        dra draVar = this.a.c.a[0];
        Bitmap bitmap = draVar.g;
        if (bitmap == null || draVar.h != null) {
            f = this.c2 + 0.0f;
        } else {
            float width = bitmap.getWidth();
            f = ((this.C0.getMeasuredWidth() - (Math.max(this.C0.getMeasuredWidth() / width, this.C0.getMeasuredHeight() / bitmap.getHeight()) * width)) / 2.0f) + this.c2 + 0.0f;
        }
        zn1Var.f0(zn1Var.getY() - ((-this.C0.N) + 0.0f), f, this.R1 ? this.s1 * this.t1 : 0.0f, this.C0.getMeasuredHeight());
    }

    public final void r1() {
        if (this.y0 == null || this.P0 == null || this.w.g == 0) {
            return;
        }
        SharedPreferences g1 = kq7.g1();
        if (g1.getBoolean("bganimationhint", false)) {
            return;
        }
        if (this.F0 == null) {
            os5 os5Var = new os5(getParentActivity(), 8);
            this.F0 = os5Var;
            os5Var.setShowingDuration(5000L);
            this.F0.setAlpha(0.0f);
            this.F0.setVisibility(4);
            this.F0.setText(qo6.M0(2131753705, null));
            this.F0.setExtraTranslationY(an.M(6.0f));
            this.p0.addView(this.F0, tzg.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        an.i3(new lpb(this, g1, (byte) 28), 500L);
    }

    public final void s1(int i, boolean z, boolean z2) {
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
                    TLRPC.TL_wallPaper tL_wallPaper = this.b1;
                    if (tL_wallPaper == null) {
                        indexOf = 0;
                    } else {
                        indexOf = arrayList.indexOf(tL_wallPaper) + (b == 2 ? 1 : 0);
                    }
                    this.W0.g1(indexOf, (this.U0.getMeasuredWidth() - an.M(124.0f)) / 2);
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
            u11 u11Var = this.Y0;
            if (!u11Var.Q) {
                float f = this.q1;
                if (f < 0.0f) {
                    float f2 = -f;
                    this.q1 = f2;
                    u11Var.setProgress(f2);
                }
            }
        }
        FrameLayout[] frameLayoutArr = this.Q0;
        if (!z2) {
            char c = i == 0 ? (char) 1 : (char) 0;
            if (z) {
                frameLayoutArr[i].setVisibility(0);
                if (b == 1) {
                    this.z0.setTranslationY(i == 1 ? -an.M(21.0f) : 0.0f);
                    this.O0[2].setAlpha(z3 ? 1.0f : 0.0f);
                    this.O0[0].setAlpha(z3 ? 0.0f : 1.0f);
                    if (i == 1) {
                        frameLayoutArr[i].setAlpha(1.0f);
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        frameLayoutArr[c].setAlpha(0.0f);
                    }
                    an.x1(this.a0.I[1]);
                } else if (b == 2) {
                    this.z0.setTranslationY(an.M((this.F1 == null ? 0 : 58) + 72) + (-an.M(i == 0 ? 343.0f : 316.0f)) + (e1() ? an.n : 0));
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
                    an.x1(this.a0.I[1]);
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
                arrayList2.add(ObjectAnimator.ofFloat(this.z0, (Property<etd, Float>) View.TRANSLATION_Y, i == 1 ? -an.M(21.0f) : 0.0f));
                k2f k2fVar = this.O0[2];
                Property property = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(k2fVar, (Property<k2f, Float>) property, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.O0[0], (Property<k2f, Float>) property, z3 ? 0.0f : 1.0f));
                if (i == 1) {
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property, 0.0f, 1.0f));
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i5], (Property<FrameLayout, Float>) property, 0.0f));
                }
                an.x1(this.a0.I[1]);
            } else if (b == 2) {
                etd etdVar = this.z0;
                Property property2 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(etdVar, (Property<etd, Float>) property2, an.M((this.F1 == null ? 0 : 58) + 72) + (-frameLayoutArr[i].getMeasuredHeight()) + (e1() ? an.n : 0)));
                k2f k2fVar2 = this.O0[2];
                Property property3 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(k2fVar2, (Property<k2f, Float>) property3, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.O0[0], (Property<k2f, Float>) property3, z3 ? 0.0f : 1.0f));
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
                an.x1(this.a0.I[1]);
            }
        } else {
            etd etdVar2 = this.z0;
            Property property4 = View.TRANSLATION_Y;
            arrayList2.add(ObjectAnimator.ofFloat(etdVar2, (Property<etd, Float>) property4, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property4, r6.getMeasuredHeight()));
            k2f k2fVar3 = this.O0[0];
            Property property5 = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(k2fVar3, (Property<k2f, Float>) property5, 1.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.O0[2], (Property<k2f, Float>) property5, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.C0, (Property<ztd, Float>) property5, 1.0f));
        }
        this.w1.playTogether(arrayList2);
        this.w1.addListener(new rtd(this, z, i5, i, z3));
        this.w1.setInterpolator(d93.g);
        this.w1.setDuration(200L);
        this.w1.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(krd krdVar) {
        this.a.a = krdVar;
    }

    public final void t1() {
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
        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + an.n;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        ek1 ek1Var = new ek1(this, getParentActivity(), canvas, (this.T1.getMeasuredWidth() / 2.0f) + f, (this.T1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 2);
        this.m2 = ek1Var;
        ek1Var.setOnTouchListener(new q72((byte) 24));
        this.n2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o2 = ofFloat;
        ofFloat.addUpdateListener(new fk1(this, (byte) 3));
        this.o2.addListener(new otd(this, (byte) 4));
        this.o2.setDuration(400L);
        this.o2.setInterpolator(tz3.e);
        this.o2.start();
        frameLayout.addView(this.m2, new ViewGroup.LayoutParams(-1, -1));
        an.h3(new wsd(this, (byte) 2));
    }

    public final void u1(boolean z) {
        long j = this.O1;
        if (j > 0) {
            this.E1.c(qo6.M0(2131754165, null));
            return;
        }
        if (j >= 0) {
            this.E1.c(qo6.M0(2131754167, null));
            return;
        }
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-this.O1));
        aud audVar = this.E1;
        byte b = 1;
        if (O0 == null) {
            audVar.c(qo6.a0(null, null, 2131754166, qo6.M0(2131754900, null).toLowerCase()));
            return;
        }
        audVar.c(qo6.a0(null, null, 2131754166, O0.title));
        opc opcVar = this.a2;
        if (opcVar != null && opcVar.level < b1()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
            hr2 hr2Var = this.v1;
            if (hr2Var == null) {
                hr2Var = new hr2(R.drawable.mini_switch_lock, 0);
                this.v1 = hr2Var;
                hr2Var.n = 1;
            }
            spannableStringBuilder.setSpan(hr2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) qo6.G(b1(), "ReactionLevelRequiredBtn", new Object[0]));
            this.E1.b(spannableStringBuilder, z);
            return;
        }
        opc opcVar2 = this.a2;
        if (opcVar2 != null) {
            this.E1.b(null, z);
            return;
        }
        if (this.O1 >= 0 || this.Y1 || this.Z1 || opcVar2 != null) {
            return;
        }
        this.Y1 = true;
        getMessagesController().I0().a(this.O1, new zsd(this, b));
    }

    public final void v1() {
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

    public final void w1() {
        long j;
        String str;
        File file;
        FrameLayout frameLayout;
        int i;
        Object obj = this.b1;
        if (obj == null) {
            obj = this.G1;
        }
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            String t = hk4.t(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(t)) {
                return;
            }
            hk4.I(this.currentAccount);
            File M = hk4.M(tL_wallPaper.document, null, true, true);
            j = tL_wallPaper.document.size;
            str = t;
            file = M;
        } else {
            if (!(obj instanceof x17)) {
                return;
            }
            x17 x17Var = (x17) obj;
            TLRPC.Photo photo = x17Var.K;
            if (photo != null) {
                TLRPC.PhotoSize y = hk4.y(photo.sizes, this.M1, true, null, false);
                hk4.I(this.currentAccount);
                file = hk4.M(y, null, true, true);
                str = hk4.t(null, y);
                i = y.size;
            } else {
                file = nz5.w(x17Var.C);
                str = file.getName();
                i = x17Var.G;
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
            cx3.q(i2).v(this);
            this.C0.invalidate();
            if (b == 2) {
                if (j == 0 || this.O1 != 0) {
                    this.x0.setSubtitle(null);
                } else {
                    this.x0.setSubtitle(an.j0(j, false, false));
                }
            }
        } else {
            cx3.q(i2).a(str, null, this);
            if (b == 2 && this.O1 == 0) {
                this.x0.setSubtitle(qo6.M0(2131748417, null));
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
        aud audVar = this.E1;
        if (audVar != null) {
            audVar.setAlpha(exists ? 1.0f : 0.5f);
        }
        aud audVar2 = this.F1;
        if (audVar2 != null) {
            audVar2.setAlpha(exists ? 1.0f : 0.5f);
        }
    }

    public final void x1() {
        this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
        this.C0.invalidate();
        this.U0.n1();
        if (this.q1 >= 0.0f) {
            this.C0.getImageReceiver().V(null);
        } else {
            if (Build.VERSION.SDK_INT >= 29) {
                this.C0.getImageReceiver().O(null);
            }
            if (this.C0.getBackground() instanceof zu7) {
                this.C0.getImageReceiver().V(((zu7) this.C0.getBackground()).h);
            }
        }
        this.a.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        f1();
    }

    public final void y1() {
        byte b = this.b;
        if (b == 1 || b == 2) {
            if (this.b1 == null && (this.G1 instanceof g3f)) {
                this.O0[2].a(false, true);
            }
            this.O0[this.b1 != null ? (char) 2 : (char) 0].setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            k2f k2fVar = this.O0[2];
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(k2fVar, (Property<k2f, Float>) property, this.b1 != null ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.O0[0], (Property<k2f, Float>) property, this.b1 != null ? 0.0f : 1.0f));
            animatorSet.addListener(new ptd(this));
            animatorSet.setInterpolator(d93.g);
            animatorSet.setDuration(200L);
            animatorSet.start();
            return;
        }
        boolean isEnabled = this.O0[0].isEnabled();
        TLRPC.TL_wallPaper tL_wallPaper = this.b1;
        if (isEnabled == (tL_wallPaper != null)) {
            return;
        }
        if (tL_wallPaper == null) {
            this.O0[0].a(false, true);
        }
        this.O0[0].setEnabled(this.b1 != null);
        if (this.b1 != null) {
            this.O0[0].setVisibility(0);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.O0[1].getLayoutParams();
        AnimatorSet animatorSet2 = new AnimatorSet();
        int M = (an.M(9.0f) + layoutParams.width) / 2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.O0[0], (Property<k2f, Float>) View.ALPHA, this.b1 == null ? 0.0f : 1.0f));
        k2f k2fVar2 = this.O0[0];
        Property property2 = View.TRANSLATION_X;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(k2fVar2, (Property<k2f, Float>) property2, this.b1 != null ? 0.0f : M));
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.O0[1], (Property<k2f, Float>) property2, this.b1 == null ? -M : 0.0f));
        animatorSet2.setInterpolator(d93.g);
        animatorSet2.setDuration(200L);
        animatorSet2.addListener(new qtd(this));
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
    
        if (r23.g1 != 0) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z1(boolean z) {
        int i;
        byte b;
        char c;
        float f;
        int i2;
        itd itdVar;
        boolean z2;
        int i3;
        BlendMode blendMode;
        int i4 = Build.VERSION.SDK_INT;
        byte b2 = this.b;
        mrd mrdVar = this.w;
        if (i4 >= 29) {
            if (b2 == 0) {
                i3 = mrdVar != null ? (int) mrdVar.l : getThemedColor(ord.Ae);
            } else if (b2 == 1) {
                i3 = ord.C0(ord.Ae);
                long j = mrdVar.l;
                int i5 = (int) j;
                if (i5 != 0) {
                    i3 = i5;
                }
            } else {
                if (this.G1 instanceof g3f) {
                    i3 = this.h1;
                }
                i3 = 0;
            }
            if (i3 == 0 || this.q1 < 0.0f) {
                this.C0.getImageReceiver().O(null);
            } else {
                ImageReceiver imageReceiver = this.C0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.O(blendMode);
            }
        }
        byte b3 = 2;
        if (this.I0 != null) {
            if (b2 != 2) {
                if (b2 == 1) {
                    int C0 = ord.C0(ord.ze);
                    long j2 = mrdVar.k;
                    int i6 = (int) j2;
                    if (i6 != 0) {
                        C0 = i6;
                    } else if (j2 != 0) {
                        C0 = 0;
                    }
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
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.I0, (Property<itd, Float>) View.ALPHA, z2 ? 1.0f : 0.0f);
                    c = 4;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.I0, (Property<itd, Float>) View.SCALE_X, z2 ? 1.0f : 0.0f);
                    f = 1.0f;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.I0, (Property<itd, Float>) View.SCALE_Y, z2 ? 1.0f : 0.0f);
                    k2f k2fVar = this.O0[0];
                    Property property = View.TRANSLATION_X;
                    b = 3;
                    i2 = 5;
                    i = 0;
                    animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(k2fVar, (Property<k2f, Float>) property, z2 ? an.M(34.0f) : 0.0f), ObjectAnimator.ofFloat(this.O0[1], (Property<k2f, Float>) property, z2 ? -an.M(34.0f) : 0.0f), ObjectAnimator.ofFloat(this.O0[2], (Property<k2f, Float>) property, z2 ? an.M(34.0f) : 0.0f));
                    this.M0.setDuration(180L);
                    this.M0.addListener(new otd(this, b3));
                    this.M0.setInterpolator(d93.g);
                    this.M0.start();
                } else {
                    i = 0;
                    b = 3;
                    c = 4;
                    f = 1.0f;
                    i2 = 5;
                    this.I0.setAlpha(z2 ? 1.0f : 0.0f);
                    this.I0.setScaleX(z2 ? 1.0f : 0.0f);
                    this.I0.setScaleY(z2 ? 1.0f : 0.0f);
                    this.O0[0].setTranslationX(z2 ? an.M(34.0f) : 0.0f);
                    this.O0[1].setTranslationX(z2 ? -an.M(34.0f) : 0.0f);
                    this.O0[2].setTranslationX(z2 ? an.M(34.0f) : 0.0f);
                }
                itdVar = this.J0;
                if (itdVar == null) {
                    int i7 = itdVar.getTag() != null ? 1 : i;
                    this.J0.setTag(1);
                    if (i7 != 1) {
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
                            this.P0[0].setTranslationX(-an.M(34.0f));
                            this.P0[1].setTranslationX(an.M(34.0f));
                            return;
                        }
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.N0 = animatorSet4;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.J0, (Property<itd, Float>) View.ALPHA, f);
                        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.J0, (Property<itd, Float>) View.SCALE_X, f);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.J0, (Property<itd, Float>) View.SCALE_Y, f);
                        k2f k2fVar2 = this.P0[0];
                        Property property2 = View.TRANSLATION_X;
                        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(k2fVar2, (Property<k2f, Float>) property2, -an.M(34.0f));
                        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.P0[1], (Property<k2f, Float>) property2, an.M(34.0f));
                        Animator[] animatorArr = new Animator[i2];
                        animatorArr[0] = ofFloat4;
                        animatorArr[1] = ofFloat5;
                        animatorArr[2] = ofFloat6;
                        animatorArr[b] = ofFloat7;
                        animatorArr[c] = ofFloat8;
                        animatorSet4.playTogether(animatorArr);
                        this.N0.setDuration(180L);
                        this.N0.addListener(new otd(this, b));
                        this.N0.setInterpolator(d93.g);
                        this.N0.start();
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
        itdVar = this.J0;
        if (itdVar == null) {
        }
    }

    @Override // ax3
    public final void i(long j, long j2) {
    }

    @Override // ax3
    public final void n(long j, long j2) {
    }

    public jud(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new ktd(this);
        this.d = true;
        this.n = 1;
        crd crdVar = new crd(this, 0, false);
        this.W = crdVar;
        crd crdVar2 = new crd(this, 0, true);
        this.X = crdVar2;
        crd crdVar3 = new crd(this, 1, false);
        this.Y = crdVar3;
        crd crdVar4 = new crd(this, 1, true);
        this.Z = crdVar4;
        this.c0 = -1;
        this.d0 = new wsd(this, (byte) 0);
        this.B0 = new ztd[2];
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
        this.X1 = new k45(getParentActivity(), new zl8(this, (byte) 27));
        this.Y1 = false;
        this.Z1 = false;
        this.b = (byte) 2;
        this.G1 = obj;
        this.H1 = bitmap;
        this.I1 = z;
        if (obj instanceof g3f) {
            g3f g3fVar = (g3f) obj;
            this.J1 = g3fVar.i;
            TLRPC.TL_wallPaper tL_wallPaper = g3fVar.g;
            this.b1 = tL_wallPaper;
            if (tL_wallPaper != null) {
                float f = g3fVar.h;
                this.q1 = f;
                if (f < 0.0f && !ord.I.o()) {
                    this.q1 *= -1.0f;
                }
            }
        }
        crdVar.v = true;
        crdVar3.v = true;
        crdVar2.v = true;
        crdVar4.v = true;
    }

    public jud(nrd nrdVar) {
        this(nrdVar, false, 0, false, false);
    }
}
