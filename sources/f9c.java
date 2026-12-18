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
import org.telegram.ui.Components.q;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class f9c extends e implements zv3, r18 {
    public b9c A0;
    public bhd A1;
    public final v8c[] B0;
    public Bitmap B1;
    public v8c C0;
    public Bitmap C1;
    public FrameLayout D0;
    public float D1;
    public FrameLayout E0;
    public w8c E1;
    public qr5 F0;
    public w8c F1;
    public AnimatorSet G0;
    public Object G1;
    public final int H;
    public c8c H0;
    public Bitmap H1;
    public final int I;
    public e8c I0;
    public boolean I1;
    public final int J;
    public e8c J0;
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
    public e9c N1;
    public final long O;
    public ogd[] O0;
    public long O1;
    public final long P;
    public ogd[] P0;
    public boolean P1;
    public final long Q;
    public final FrameLayout[] Q0;
    public boolean Q1;
    public final float R;
    public final TextView[] R0;
    public boolean R1;
    public final String S;
    public final TextView[] S0;
    public bi9 S1;
    public final int T;
    public final FrameLayout[] T0;
    public t7 T1;
    public long U;
    public a7c U0;
    public ValueAnimator U1;
    public hf5 V;
    public d9c V0;
    public to8 V1;
    public final x5c W;
    public ug6 W0;
    public d8c W1;
    public final x5c X;
    public qq5 X0;
    public final l35 X1;
    public final x5c Y;
    public a11 Y0;
    public boolean Y1;
    public final x5c Z;
    public ArrayList Z0;
    public boolean Z1;
    public final g8c a;
    public q a0;
    public final HashMap a1;
    public TL_stories.TL_premium_boostsStatus a2;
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
    public f82 e;
    public boolean e0;
    public int e1;
    public float e2;
    public t7 f;
    public ea1 f0;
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
    public final i6c j0;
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
    public mj1 m2;
    public int n;
    public ArrayList n0;
    public int n1;
    public float n2;
    public z2d o0;
    public int o1;
    public ValueAnimator o2;
    public i8c p0;
    public int p1;
    public UndoView q0;
    public float q1;
    public Drawable r;
    public FrameLayout r0;
    public float r1;
    public int s;
    public bn9 s0;
    public float s1;
    public w92 t0;
    public float t1;
    public sx4 u0;
    public x8c u1;
    public ug7 v0;
    public mq2 v1;
    public final h6c w;
    public boolean w0;
    public AnimatorSet w1;
    public boolean x;
    public a x0;
    public final PorterDuff.Mode x1;
    public final int y;
    public m7 y0;
    public int y1;
    public a8c z0;
    public of0 z1;

    /* JADX WARN: Multi-variable type inference failed */
    public f9c(i6c i6cVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        h6c i2;
        this.a = new g8c(this);
        this.d = true;
        this.n = 1;
        x5c x5cVar = new x5c(this, 0, false);
        this.W = x5cVar;
        x5c x5cVar2 = new x5c(this, 0, true);
        this.X = x5cVar2;
        x5c x5cVar3 = new x5c(this, 1, false);
        this.Y = x5cVar3;
        x5c x5cVar4 = new x5c(this, 1, true);
        this.Z = x5cVar4;
        this.c0 = -1;
        this.d0 = new s7c(this, (byte) 0);
        this.B0 = new v8c[2];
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
        this.X1 = new l35(getParentActivity(), new d99((Object) this, (byte) 16));
        this.Y1 = false;
        this.Z1 = false;
        this.b = i;
        this.k0 = z3;
        this.j0 = i6cVar;
        this.m0 = z;
        this.l0 = z2;
        if (i == 1) {
            i2 = i6cVar.i(!z2);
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
            i2 = i6cVar.i(false);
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
            j6c.M = j6c.A0();
            j6c.O = true;
            j6c.P = true;
            j6c.q(i6cVar, false, false);
        }
        v18.e().k(v18.z4, new Object[0]);
        x5cVar.v = true;
        x5cVar3.v = true;
        x5cVar2.v = true;
        x5cVar4.v = true;
    }

    public final void A1() {
        int childCount = this.U0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.U0.getChildAt(i);
            if (childAt instanceof bh8) {
                ((bh8) childAt).w(true);
            }
        }
    }

    @Override // zv3
    public final void F(boolean z) {
        w1();
    }

    @Override // zv3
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
        v8c v8cVar = this.C0;
        byte b = 1;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(v8cVar, (Property<v8c, Float>) View.SCALE_X, this.D1), ObjectAnimator.ofFloat(this.C0, (Property<v8c, Float>) View.SCALE_Y, this.D1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(v8cVar, (Property<v8c, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.C0, (Property<v8c, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.C0, (Property<v8c, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.C0, (Property<v8c, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.G0.setInterpolator(i83.g);
        this.G0.addListener(new k8c(this, b));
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
        TLRPC.UserFull Y1;
        byte b = 2;
        if (this.O1 < 0) {
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.a2;
            if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < b1()) {
                getMessagesController().G0().b(this.O1, this.a2, new v7c(this, b));
                return;
            } else if (this.a2 == null) {
                return;
            }
        }
        if (!getUserConfig().p() && z) {
            showDialog(new m09((e) this, 22, true));
            return;
        }
        i6c i6cVar = j6c.I;
        String h = i6cVar.h(null, this.K1);
        int i8 = 0;
        String h2 = this.K1 ? i6cVar.h(null, false) : h;
        File e = pgd.e(h);
        Object obj3 = this.G1;
        if (obj3 instanceof TLRPC.TL_wallPaper) {
            Bitmap bitmap = this.C1;
            if (bitmap != null) {
                try {
                    pgd.c(bitmap, Bitmap.CompressFormat.JPEG, e);
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
            } else {
                ImageReceiver imageReceiver = this.C0.getImageReceiver();
                if (imageReceiver.D() || imageReceiver.q0 != null) {
                    try {
                        pgd.c(imageReceiver.m(), Bitmap.CompressFormat.JPEG, e);
                    } catch (Exception e3) {
                        pj4.g(e3, true);
                    }
                }
                z2 = false;
                if (!z2) {
                    TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) this.G1;
                    kj4.H(this.currentAccount);
                    try {
                        z2 = pgd.a(kj4.L(tL_wallPaper3.document, null, true, true), e);
                    } catch (Exception e4) {
                        pj4.g(e4, true);
                        z2 = false;
                    }
                }
                j = 0;
            }
            z2 = true;
            if (!z2) {
            }
            j = 0;
        } else if (obj3 instanceof lhd) {
            TLRPC.TL_wallPaper tL_wallPaper4 = this.b1;
            if (tL_wallPaper4 == null || tL_wallPaper4.document == null) {
                j = 0;
            } else {
                try {
                    kj4.H(this.currentAccount);
                    j = 0;
                    try {
                        xgd.e(tt5.c(vgd.b(this.b1)), new xpb(kj4.L(this.b1.document, null, true, true), (byte) 4));
                    } catch (Throwable th) {
                        th = th;
                        pj4.g(th, true);
                        z2 = true;
                        z3 = false;
                        i = 4;
                        if (this.K1) {
                        }
                        obj = this.G1;
                        int i9 = 45;
                        if (obj instanceof TLRPC.TL_wallPaper) {
                        }
                        e6c e6cVar = new e6c();
                        e6cVar.a = h2;
                        e6cVar.b = h;
                        e6cVar.c = str;
                        e6cVar.i = this.K1;
                        e6cVar.j = this.J1;
                        e6cVar.d = i8;
                        e6cVar.e = i4;
                        e6cVar.f = i3;
                        e6cVar.g = i5;
                        e6cVar.h = i2;
                        if (this.R1) {
                        }
                        e6cVar.k = this.q1;
                        obj2 = this.G1;
                        if (obj2 instanceof lhd) {
                        }
                        j2 = this.O1;
                        e6cVar.n = j2;
                        if (j2 != j) {
                        }
                        e6cVar.o = z;
                        ep7.s1(this.currentAccount).M4(file2, e6cVar, str == null && this.O1 == j, 0L);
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
            if (obj3 instanceof mhd) {
                mhd mhdVar = (mhd) obj3;
                if (mhdVar.b != 0 || "t".equals(mhdVar.a)) {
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
                            File file3 = mhdVar.e;
                            file = file3 != null ? file3 : mhdVar.d;
                        } else {
                            Bitmap createBitmap = Bitmap.createBitmap((int) this.e2, this.H1.getHeight(), Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(createBitmap);
                            i = 4;
                            canvas.translate(-((this.c2 / this.b2) * (this.H1.getWidth() - createBitmap.getWidth())), 0.0f);
                            canvas.drawBitmap(this.H1, 0.0f, 0.0f, (Paint) null);
                            File file4 = new File(kj4.A(4), Utilities.b.nextInt() + ".jpg");
                            mhdVar.d = file4;
                            pgd.c(createBitmap, Bitmap.CompressFormat.JPEG, file4);
                            createBitmap.recycle();
                            file = mhdVar.d;
                        }
                        z3 = file.equals(e);
                        if (z3) {
                            z2 = true;
                        } else {
                            try {
                                z2 = pgd.a(file, e);
                            } catch (Exception e6) {
                                e = e6;
                                pj4.g(e, true);
                                z2 = false;
                                if (this.K1) {
                                }
                                obj = this.G1;
                                int i92 = 45;
                                if (obj instanceof TLRPC.TL_wallPaper) {
                                }
                                e6c e6cVar2 = new e6c();
                                e6cVar2.a = h2;
                                e6cVar2.b = h;
                                e6cVar2.c = str;
                                e6cVar2.i = this.K1;
                                e6cVar2.j = this.J1;
                                e6cVar2.d = i8;
                                e6cVar2.e = i4;
                                e6cVar2.f = i3;
                                e6cVar2.g = i5;
                                e6cVar2.h = i2;
                                if (this.R1) {
                                }
                                e6cVar2.k = this.q1;
                                obj2 = this.G1;
                                if (obj2 instanceof lhd) {
                                }
                                j2 = this.O1;
                                e6cVar2.n = j2;
                                if (j2 != j) {
                                }
                                e6cVar2.o = z;
                                ep7.s1(this.currentAccount).M4(file2, e6cVar2, str == null && this.O1 == j, 0L);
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
                        pj4.g(e, true);
                        z2 = false;
                        if (this.K1) {
                        }
                        obj = this.G1;
                        int i922 = 45;
                        if (obj instanceof TLRPC.TL_wallPaper) {
                        }
                        e6c e6cVar22 = new e6c();
                        e6cVar22.a = h2;
                        e6cVar22.b = h;
                        e6cVar22.c = str;
                        e6cVar22.i = this.K1;
                        e6cVar22.j = this.J1;
                        e6cVar22.d = i8;
                        e6cVar22.e = i4;
                        e6cVar22.f = i3;
                        e6cVar22.g = i5;
                        e6cVar22.h = i2;
                        if (this.R1) {
                        }
                        e6cVar22.k = this.q1;
                        obj2 = this.G1;
                        if (obj2 instanceof lhd) {
                        }
                        j2 = this.O1;
                        e6cVar22.n = j2;
                        if (j2 != j) {
                        }
                        e6cVar22.o = z;
                        ep7.s1(this.currentAccount).M4(file2, e6cVar22, str == null && this.O1 == j, 0L);
                        if (z5) {
                        }
                        z7 = z6;
                        if (z7) {
                        }
                    }
                }
            } else {
                i = 4;
                if (obj3 instanceof t07) {
                    t07 t07Var = (t07) obj3;
                    TLRPC.Photo photo = t07Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize x = kj4.x(photo.sizes, this.M1, true, null, false);
                        kj4.H(this.currentAccount);
                        w = kj4.L(x, null, true, true);
                    } else {
                        w = py5.w(t07Var.C);
                    }
                    try {
                        z2 = pgd.a(w, e);
                    } catch (Exception e8) {
                        pj4.g(e8, true);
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
                    pgd.c(this.B1, Bitmap.CompressFormat.JPEG, pgd.e(h2));
                    z2 = true;
                } catch (Throwable th3) {
                    pj4.g(th3, true);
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
            } else if (obj instanceof lhd) {
                if ("d".equals(((lhd) obj).a)) {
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
                if (obj instanceof mhd) {
                    mhd mhdVar2 = (mhd) obj;
                    String str5 = mhdVar2.a;
                    z4 = z3;
                    file2 = mhdVar2.d;
                    str = str5;
                    i2 = 45;
                    tL_wallPaper = null;
                } else {
                    if (obj instanceof t07) {
                        t07 t07Var2 = (t07) obj;
                        TLRPC.Photo photo2 = t07Var2.K;
                        if (photo2 != null) {
                            tL_wallPaper2 = null;
                            TLRPC.PhotoSize x2 = kj4.x(photo2.sizes, this.M1, true, null, false);
                            kj4.H(this.currentAccount);
                            w2 = kj4.L(x2, null, true, true);
                        } else {
                            tL_wallPaper2 = null;
                            w2 = py5.w(t07Var2.C);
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
            e6c e6cVar222 = new e6c();
            e6cVar222.a = h2;
            e6cVar222.b = h;
            e6cVar222.c = str;
            e6cVar222.i = this.K1;
            e6cVar222.j = this.J1;
            e6cVar222.d = i8;
            e6cVar222.e = i4;
            e6cVar222.f = i3;
            e6cVar222.g = i5;
            e6cVar222.h = i2;
            if (this.R1) {
                float f3 = this.s1;
                if (f3 >= f) {
                    e6cVar222.k = f3;
                    obj2 = this.G1;
                    if (obj2 instanceof lhd) {
                        lhd lhdVar = (lhd) obj2;
                        String str6 = ("c".equals(str) || "t".equals(str) || "d".equals(str)) ? null : str;
                        float f4 = lhdVar.h;
                        if (f4 < f && !j6c.I.o()) {
                            f4 *= -1.0f;
                        }
                        if (lhdVar.k != null && lhdVar.b == i8 && lhdVar.c == i4 && lhdVar.d == i3 && lhdVar.e == i5 && TextUtils.equals(lhdVar.a, str6) && lhdVar.f == i2 && (this.b1 == null || Math.abs(f4 - this.q1) < 0.001f)) {
                            TLRPC.WallPaper wallPaper = lhdVar.k;
                            e6cVar222.l = wallPaper.id;
                            e6cVar222.m = wallPaper.access_hash;
                        }
                    }
                    j2 = this.O1;
                    e6cVar222.n = j2;
                    if (j2 != j && (Y1 = getMessagesController().Y1(this.O1)) != null) {
                        e6cVar222.t = Y1.wallpaper;
                    }
                    e6cVar222.o = z;
                    ep7.s1(this.currentAccount).M4(file2, e6cVar222, str == null && this.O1 == j, 0L);
                    if (z5) {
                        z6 = true;
                    } else {
                        if (this.O1 != j) {
                            if (file2 == null || getMessagesController().P2 != e6cVar222) {
                                z8 = false;
                                ki2.e(this.currentAccount).s(this.O1, null, e6cVar222, this.v0, new vc((byte) 10));
                            } else {
                                tL_wallPaper = new TLRPC.TL_wallPaper();
                                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                                tL_wallPaper.settings = tL_wallPaperSettings;
                                tL_wallPaperSettings.intensity = (int) (e6cVar222.k * 100.0f);
                                tL_wallPaperSettings.blur = e6cVar222.i;
                                tL_wallPaperSettings.motion = e6cVar222.j;
                                tL_wallPaper.uploadingImage = file2.getAbsolutePath();
                                Bitmap createBitmap2 = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                                Canvas canvas2 = new Canvas(createBitmap2);
                                float max = Math.max(50.0f / this.C0.getMeasuredWidth(), 50.0f / this.C0.getMeasuredHeight());
                                canvas2.scale(max, max);
                                int measuredHeight = this.C0.getMeasuredHeight();
                                int measuredWidth = this.C0.getMeasuredWidth();
                                v8c v8cVar = this.C0;
                                if (measuredHeight > measuredWidth) {
                                    f2 = f;
                                    canvas2.translate(f2, (-(v8cVar.getMeasuredHeight() - this.C0.getMeasuredWidth())) / 2.0f);
                                } else {
                                    f2 = f;
                                    canvas2.translate((-(v8cVar.getMeasuredWidth() - this.C0.getMeasuredHeight())) / 2.0f, f2);
                                }
                                float f5 = this.s1;
                                this.s1 = f2;
                                this.C0.draw(canvas2);
                                this.s1 = f5;
                                Utilities.blurBitmap(createBitmap2, 3);
                                tL_wallPaper.stripedThumb = createBitmap2;
                                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                                noa.B(this.currentAccount);
                                tL_messageService.random_id = noa.D();
                                tL_messageService.dialog_id = this.O1;
                                tL_messageService.unread = true;
                                tL_messageService.out = true;
                                int i12 = getUserConfig().i();
                                tL_messageService.id = i12;
                                tL_messageService.local_id = i12;
                                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.O1));
                                if (dg2.T(M0)) {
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
                                    tL_peerUser2.user_id = this.O1;
                                }
                                tL_messageService.flags |= 256;
                                tL_messageService.date = getConnectionsManager().getCurrentTime();
                                TLRPC.TL_messageActionSetChatWallPaper tL_messageActionSetChatWallPaper = new TLRPC.TL_messageActionSetChatWallPaper();
                                tL_messageService.action = tL_messageActionSetChatWallPaper;
                                tL_messageActionSetChatWallPaper.wallpaper = tL_wallPaper;
                                tL_messageActionSetChatWallPaper.for_both = z;
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(new ug7(this.currentAccount, tL_messageService, false, false));
                                new ArrayList().add(tL_messageService);
                                ep7.s1(this.currentAccount).A5(0, this.O1, arrayList);
                                if (this.O1 >= j) {
                                    TLRPC.UserFull Y12 = getMessagesController().Y1(this.O1);
                                    if (Y12 != null) {
                                        Y12.wallpaper = tL_wallPaper;
                                        v18.f(this.currentAccount).k(v18.G0, Long.valueOf(this.O1), Y12);
                                    }
                                } else {
                                    TLRPC.ChatFull N0 = getMessagesController().N0(-this.O1);
                                    if (N0 != null) {
                                        N0.wallpaper = tL_wallPaper;
                                        v18 f6 = v18.f(this.currentAccount);
                                        z8 = false;
                                        Object[] objArr = new Object[i];
                                        objArr[0] = N0;
                                        objArr[1] = 0;
                                        Boolean bool = Boolean.FALSE;
                                        objArr[2] = bool;
                                        objArr[3] = bool;
                                        f6.k(v18.V, objArr);
                                    }
                                }
                                z8 = false;
                            }
                            this.i2 = true;
                            e9c e9cVar = this.N1;
                            if (e9cVar != null) {
                                e9cVar.a(tL_wallPaper);
                            }
                            finishFragment();
                            z7 = z8;
                            if (z7) {
                                e9c e9cVar2 = this.N1;
                                if (e9cVar2 != null) {
                                    e9cVar2.a(tL_wallPaper);
                                }
                                finishFragment();
                                return;
                            }
                            return;
                        }
                        j6c.Z = getThemedColor(j6c.Wc);
                        j6c.I.v("t".equals(e6cVar222.c) ? null : e6cVar222);
                        z6 = true;
                        j6c.s1(true);
                        if (!z4) {
                            py5.z().N(Utilities.a(e.getAbsolutePath()) + "@100_100");
                        }
                    }
                    z7 = z6;
                    if (z7) {
                    }
                }
            }
            e6cVar222.k = this.q1;
            obj2 = this.G1;
            if (obj2 instanceof lhd) {
            }
            j2 = this.O1;
            e6cVar222.n = j2;
            if (j2 != j) {
                e6cVar222.t = Y1.wallpaper;
            }
            e6cVar222.o = z;
            ep7.s1(this.currentAccount).M4(file2, e6cVar222, str == null && this.O1 == j, 0L);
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
        e6c e6cVar2222 = new e6c();
        e6cVar2222.a = h2;
        e6cVar2222.b = h;
        e6cVar2222.c = str;
        e6cVar2222.i = this.K1;
        e6cVar2222.j = this.J1;
        e6cVar2222.d = i8;
        e6cVar2222.e = i4;
        e6cVar2222.f = i3;
        e6cVar2222.g = i5;
        e6cVar2222.h = i2;
        if (this.R1) {
        }
        e6cVar2222.k = this.q1;
        obj2 = this.G1;
        if (obj2 instanceof lhd) {
        }
        j2 = this.O1;
        e6cVar2222.n = j2;
        if (j2 != j) {
        }
        e6cVar2222.o = z;
        ep7.s1(this.currentAccount).M4(file2, e6cVar2222, str == null && this.O1 == j, 0L);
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
        j6c.o();
        v18.e().n(this, v18.E4);
        h6c h6cVar = this.w;
        if (b == 1) {
            if (this.l0) {
                h6cVar.c = this.y;
                h6cVar.d = this.H;
                h6cVar.e = this.I;
                h6cVar.f = this.J;
                h6cVar.g = this.K;
                h6cVar.h = this.L;
                h6cVar.i = this.M;
                h6cVar.j = this.N;
                h6cVar.k = this.O;
                h6cVar.l = this.P;
                h6cVar.m = this.Q;
                h6cVar.n = this.T;
                h6cVar.o = this.S;
                h6cVar.p = this.R;
            }
            j6c.x1(this.j0, false, true, false, false, false);
        } else {
            if (h6cVar != null) {
                j6c.x1(this.j0, false, this.m0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).V(false, false);
            if (this.m0) {
                i6c i6cVar = this.j0;
                if (i6cVar.b != null && j6c.H.get(i6cVar.k()) == null) {
                    new File(i6cVar.b).delete();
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
        cm.o2(colorMatrix, 0.94f);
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
            h6c h6cVar = this.w;
            if (h6cVar.c == this.y && h6cVar.d == this.H && h6cVar.e == this.I && h6cVar.f == this.J && h6cVar.g == this.K && h6cVar.h == this.L && h6cVar.i == this.M && h6cVar.j == this.N && h6cVar.k == this.O && h6cVar.l == this.P && h6cVar.m == this.Q && Math.abs(h6cVar.p - this.R) <= 0.001f && h6cVar.n == this.T) {
                String str = h6cVar.o;
                TLRPC.TL_wallPaper tL_wallPaper = this.b1;
                if (str.equals(tL_wallPaper != null ? tL_wallPaper.slug : "")) {
                    if (this.b1 != null) {
                        if (h6cVar.q == this.J1) {
                        }
                    }
                }
            }
            if (!z) {
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = on6.M0(2131745548, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131745549, null);
            alertDialog$Builder.j(on6.M0(2131745550, null), new u7c(this, (byte) 3));
            alertDialog$Builder.g(on6.M0(2131747186, null), new u7c(this, (byte) 4));
            showDialog(eeVar);
            return false;
        }
        return true;
    }

    public final void a1() {
        int themedColor;
        f82 f82Var = this.e;
        int i = 0;
        if (f82Var != null) {
            f82Var.I(getThemedColor(j6c.A8));
            this.e.O(getThemedColor(j6c.y8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(j6c.X5)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        c8c c8cVar = this.H0;
        if (c8cVar != null) {
            c8cVar.invalidate();
        }
        if (this.u1 != null) {
            aw5 aw5Var = this.parentLayout;
            if (aw5Var == null || aw5Var.getBottomSheet() == null) {
                setNavigationBarColor(getThemedColor(j6c.b5));
            } else {
                this.parentLayout.getBottomSheet().E(getThemedColor(j6c.b5));
                if (this.b == 2 && this.O1 != 0) {
                    this.parentLayout.getBottomSheet().s0(-16777216);
                }
            }
        }
        if (this.O0 != null) {
            int i2 = 0;
            while (true) {
                ogd[] ogdVarArr = this.O0;
                if (i2 >= ogdVarArr.length) {
                    break;
                }
                ogd ogdVar = ogdVarArr[i2];
                if (ogdVar != null) {
                    ogdVar.invalidate();
                }
                i2++;
            }
        }
        if (this.P0 != null) {
            while (true) {
                ogd[] ogdVarArr2 = this.P0;
                if (i >= ogdVarArr2.length) {
                    break;
                }
                ogd ogdVar2 = ogdVarArr2[i];
                if (ogdVar2 != null) {
                    ogdVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.j2;
        if (textView != null) {
            m7c.X(textView, j6c.A6, this.a);
        }
        q qVar = this.a0;
        if (qVar != null) {
            qVar.invalidate();
        }
        sx4 sx4Var = this.u0;
        if (sx4Var != null) {
            sx4Var.updateColors();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.c5));
        hashSet.add(Integer.valueOf(j6c.b5));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.Yb));
        hashSet.add(Integer.valueOf(j6c.Zd));
        hashSet.add(Integer.valueOf(j6c.dc));
        hashSet.add(Integer.valueOf(j6c.Yd));
        hashSet.add(Integer.valueOf(j6c.Qb));
        hashSet.add(Integer.valueOf(j6c.Ld));
        hashSet.add(Integer.valueOf(j6c.Ob));
        hashSet.add(Integer.valueOf(j6c.Jd));
        hashSet.add(Integer.valueOf(j6c.Lb));
        hashSet.add(Integer.valueOf(j6c.Fd));
        hashSet.add(Integer.valueOf(j6c.dd));
        hashSet.add(Integer.valueOf(j6c.xb));
        hashSet.add(Integer.valueOf(j6c.wb));
        hashSet.add(Integer.valueOf(j6c.vb));
        hashSet.add(Integer.valueOf(j6c.ub));
        hashSet.add(Integer.valueOf(j6c.Qc));
        hashSet.add(Integer.valueOf(j6c.Pc));
        hashSet.add(Integer.valueOf(j6c.nb));
        hashSet.add(Integer.valueOf(j6c.mb));
        hashSet.add(Integer.valueOf(j6c.lb));
        hashSet.add(Integer.valueOf(j6c.na));
        hashSet.add(Integer.valueOf(j6c.Oc));
        hashSet.add(Integer.valueOf(j6c.la));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.Ej));
        hashSet.add(Integer.valueOf(j6c.Cj));
        hashSet.add(Integer.valueOf(j6c.De));
        hashSet.add(Integer.valueOf(j6c.Ee));
        hashSet.add(Integer.valueOf(j6c.m8));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.v8));
    }

    public final int b1() {
        return dg2.U(this.currentAccount, -this.O1) ? getMessagesController().q4.q2.f() : getMessagesController().q4.i2.f();
    }

    public final ArrayList c1() {
        l20 l20Var = new l20(this, (byte) 22);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.o0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.m8));
        arrayList.add(new o7c(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.w8));
        arrayList.add(new o7c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.x8));
        arrayList.add(new o7c(this.x0, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, j6c.A8));
        arrayList.add(new o7c(this.x0, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, j6c.y8));
        q qVar = this.a0;
        if (qVar != null) {
            t7 t7Var = qVar.M;
            EditTextBoldCursor[] editTextBoldCursorArr = qVar.I;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new o7c(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.F6));
                arrayList.add(new o7c(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.e6));
                arrayList.add(new o7c(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.f6));
            }
            arrayList.add(new o7c(qVar.J, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.C5));
            if (t7Var != null) {
                l20 l20Var2 = new l20(qVar, (byte) 5);
                arrayList.add(new o7c(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var2, j6c.A6));
                arrayList.add(new o7c(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var2, j6c.y8));
                arrayList.add(new o7c(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var2, j6c.z8));
                arrayList.add(new o7c(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var2, j6c.A8));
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
            x5c x5cVar = this.W;
            x5c x5cVar2 = this.Y;
            arrayList.add(new o7c(this.z0, 0, new Class[]{bf2.class}, (Paint) null, new Drawable[]{x5cVar, x5cVar2}, (n7c) null, j6c.ob));
            arrayList.add(new o7c(this.z0, 0, new Class[]{bf2.class}, (Paint) null, new Drawable[]{x5cVar, x5cVar2}, (n7c) null, j6c.pb));
            arrayList.add(new o7c(this.z0, 0, new Class[]{bf2.class}, (Paint) null, new Drawable[]{x5cVar, x5cVar2}, (n7c) null, j6c.qb));
            arrayList.add(new o7c(this.z0, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Hd));
            arrayList.add(new o7c(this.z0, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Nb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((o7c) arrayList.get(i6)).n = this.a;
        }
        return arrayList;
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
    /* JADX WARN: Type inference failed for: r6v28 */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        boolean z;
        aw5 aw5Var;
        final byte b;
        byte b2;
        int i;
        v8c[] v8cVarArr;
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
        g8c g8cVar;
        byte b5;
        byte b6;
        byte b7;
        final int i8;
        FrameLayout.LayoutParams e;
        float f2;
        float f3;
        ViewGroup[] viewGroupArr;
        i6c i6cVar;
        ?? r6;
        byte b8;
        final byte b9;
        aw5 aw5Var2;
        int i9;
        this.W.p = getResourceProvider();
        this.X.p = getResourceProvider();
        this.Y.p = getResourceProvider();
        this.Z.p = getResourceProvider();
        byte b10 = 1;
        this.hasOwnBackground = true;
        x8c x8cVar = this.u1;
        byte b11 = 0;
        boolean z3 = (x8cVar == null || this.O1 == 0) ? false : true;
        this.Q1 = z3;
        if (z3) {
            Object obj2 = this.G1;
            if (!(obj2 instanceof mhd)) {
                if (obj2 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                    if (tL_wallPaper.document != null) {
                    }
                }
            }
            z = true;
            this.R1 = z;
            if (z) {
                this.t1 = x8cVar.a() ? 1.0f : 0.0f;
            }
            aw5Var = this.parentLayout;
            if (aw5Var != null && ((ActionBarLayout) aw5Var).x()) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.r0 = new FrameLayout(context);
            b = 3;
            if (this.R1 && hwa.R < 3) {
                cm.g3(new s7c(this, b), 2000L);
            }
            this.actionBar.w().a(0, R.drawable.outline_header_search).M().K(new r8c()).setSearchFieldHint(on6.L0(2131745440));
            this.actionBar.setBackButtonDrawable(new fe7());
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitle(on6.L0(2131743692));
            ylb ylbVar = new ylb((byte) 4, context, this);
            this.r0 = ylbVar;
            m7c.h(j6c.X5, getResourceProvider(), ylbVar);
            this.r0.addView(this.actionBar, zdf.c(-2.0f, -1));
            bn9 bn9Var = new bn9(context);
            this.s0 = bn9Var;
            bn9Var.setVerticalScrollBarEnabled(true);
            this.s0.setItemAnimator(null);
            this.s0.setLayoutAnimation(null);
            this.s0.setLayoutManager(new ug6(1, false));
            final byte b12 = 2;
            this.s0.setVerticalScrollbarPosition(!on6.a0 ? 1 : 2);
            bn9 bn9Var2 = this.s0;
            b2 = this.b;
            bn9Var2.setPadding(0, 0, 0, cm.M(b2 == 0 ? 12.0f : 0.0f));
            this.s0.setOnItemClickListener(new m5(b11));
            this.r0.addView(this.s0, zdf.e(-1, -1, 51));
            sx4 sx4Var = new sx4(context, this.resourceProvider);
            this.u0 = sx4Var;
            sx4Var.setImageResource(R.drawable.floating_pencil);
            this.r0.addView(this.u0, sx4.b());
            w92 w92Var = new w92(context);
            this.t0 = w92Var;
            this.s0.setAdapter(w92Var);
            this.y0 = new m7(b, context, this);
            this.A0 = new b9c(this, context);
            this.x0 = createActionBar(context);
            if (cm.R1()) {
                this.x0.setOccupyStatusBar(false);
            }
            this.x0.setBackButtonDrawable(new af0(false));
            this.x0.setActionBarMenuOnItemClick(new u8c(this));
            i = 0;
            while (true) {
                v8cVarArr = this.B0;
                if (i < 2) {
                    break;
                }
                v8cVarArr[i] = new v8c(this, (Activity) getContext());
                this.y0.addView(v8cVarArr[i], zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                i++;
            }
            v8c v8cVar = v8cVarArr[0];
            this.C0 = v8cVar;
            v8cVar.setVisibility(0);
            v8cVarArr[1].setVisibility(8);
            if (b2 == 2) {
                this.C0.getImageReceiver().k1 = new u7c(this, b11);
            }
            z2 = this.A0.e;
            byte b13 = 5;
            i6c i6cVar2 = this.j0;
            if (!z2) {
                this.x0.setTitle("Telegram Beta Chat");
                this.x0.setSubtitle(on6.G(505, "Members", new Object[0]));
            } else if (b2 == 2) {
                long j = this.O1;
                a aVar = this.x0;
                if (j != 0) {
                    aVar.setTitle(on6.L0(2131742371));
                } else {
                    aVar.setTitle(on6.L0(2131753727));
                }
                s6 w = this.x0.w();
                Object obj3 = this.G1;
                if ((obj3 instanceof mhd) && ((mhd) obj3).e != null) {
                    w.a(7, R.drawable.msg_header_draw);
                }
                if (this.O1 == 0) {
                    boolean z4 = g31.a;
                    Object obj4 = this.G1;
                    if (((obj4 instanceof lhd) && !"d".equals(((lhd) obj4).a)) || (this.G1 instanceof TLRPC.TL_wallPaper)) {
                        w.a(5, R.drawable.msg_header_share);
                    }
                }
                if (this.O1 != 0 && this.Q1) {
                    bi9 bi9Var = new bi9(R.raw.sun, cm.M(28.0f), cm.M(28.0f), true, null);
                    this.S1 = bi9Var;
                    this.T1 = w.c(6, bi9Var);
                    this.S1.h = true;
                    x8c x8cVar2 = this.u1;
                    if (x8cVar2 == null || x8cVar2.a()) {
                        this.S1.I(35);
                        this.S1.L(36);
                    } else {
                        this.S1.L(0);
                        this.S1.I(0);
                    }
                    this.S1.d0 = true;
                    int t0 = j6c.t0(j6c.D9);
                    this.S1.M(t0, "Sunny");
                    this.S1.M(t0, "Path 6");
                    this.S1.M(t0, "Path");
                    this.S1.M(t0, "Path 5");
                    this.S1.j();
                }
            } else if (b2 == 1) {
                s6 w2 = this.x0.w();
                this.f = w2.d(4, on6.L0(2131745550));
                f82 f82Var = new f82(this, context, w2);
                this.e = f82Var;
                f82Var.setSubMenuOpenSide(1);
                this.e.g(2, on6.L0(2131751975));
                this.e.g(1, on6.L0(2131751974));
                this.e.g(3, on6.L0(2131751973));
                f82 f82Var2 = this.e;
                f82Var2.V = false;
                f82Var2.setForceSmoothKeyboard(true);
                this.x0.addView(this.e, zdf.d(-2, -1.0f, 51, cm.R1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
                this.e.setOnClickListener(new View.OnClickListener(this) { // from class: t7c
                    public final /* synthetic */ f9c b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b14 = b12;
                        f9c f9cVar = this.b;
                        switch (b14) {
                            case 0:
                                f9cVar.X0(false);
                                break;
                            case 1:
                                f9cVar.h1();
                                break;
                            case 2:
                                f9cVar.e.U(null, null);
                                break;
                            case 3:
                                f9cVar.W0(false);
                                break;
                            default:
                                f9cVar.W0(true);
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
                int i10 = j6c.u8;
                m7c.X(textView2, i10, getResourceProvider());
                this.h.setTypeface(cm.o());
                this.h.setText(on6.L0(2131751974));
                Drawable mutate = context.getResources().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                m7c.x(this.h, mutate, i10, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                this.h.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
                this.h.setCompoundDrawablePadding(cm.M(4.0f));
                this.h.setPadding(0, 0, cm.M(10.0f), 0);
                this.e.addView(this.h, zdf.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 1.0f));
            } else {
                TLRPC.TL_theme tL_theme = i6cVar2.J;
                String l = tL_theme != null ? tL_theme.title : i6cVar2.l();
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf >= 0) {
                    l = l.substring(0, lastIndexOf);
                }
                this.x0.setTitle(l);
                TLRPC.TL_theme tL_theme2 = i6cVar2.J;
                if (tL_theme2 == null || (i2 = tL_theme2.installs_count) <= 0) {
                    this.x0.setSubtitle(on6.w((System.currentTimeMillis() / 1000) - 3600, null));
                } else {
                    this.x0.setSubtitle(on6.G(i2, "ThemeInstallCount", new Object[0]));
                }
            }
            this.z0 = new a8c(this, context);
            b8c b8cVar = new b8c(this);
            b8cVar.C = false;
            this.z0.setItemAnimator(b8cVar);
            this.z0.setVerticalScrollBarEnabled(true);
            this.z0.setOverScrollMode(2);
            a8c a8cVar = this.z0;
            if (b2 != 2) {
                a8cVar.setPadding(0, cm.M(4.0f), 0, (cm.M(72 + ((this.P1 || this.O1 <= 0) ? 0 : 58)) - 12) + (e1() ? cm.n : 0));
            } else if (b2 == 1) {
                a8cVar.setPadding(0, cm.M(4.0f), 0, cm.M(16.0f));
            } else {
                a8cVar.setPadding(0, cm.M(4.0f), 0, cm.M(4.0f));
            }
            this.z0.setClipToPadding(false);
            this.z0.setLayoutManager(new ug6(1, true));
            this.z0.setVerticalScrollbarPosition(!on6.a0 ? 1 : 2);
            m7 m7Var = this.y0;
            a8c a8cVar2 = this.z0;
            if (b2 != 1) {
                m7Var.addView(a8cVar2, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 273.0f));
                this.z0.setOnItemClickListener(new u7c(this, b10));
                f = 16.0f;
                i3 = -1;
            } else {
                f = 16.0f;
                i3 = -1;
                m7Var.addView(a8cVar2, zdf.e(-1, -1, 51));
            }
            this.z0.setOnScrollListener(new kgb(this, b13));
            this.y0.addView(this.x0, zdf.c(-2.0f, i3));
            bhd bhdVar = new bhd(context);
            this.A1 = bhdVar;
            bhdVar.n = new u7c(this, b12);
            h6c h6cVar = this.w;
            if (b2 != 1 || b2 == 2) {
                if (b2 != 2) {
                    c8c c8cVar = new c8c(this, context, e1());
                    this.H0 = c8cVar;
                    c8cVar.setWillNotDraw(false);
                    i4 = 2;
                    this.H0.setPadding(cm.M(12.0f), cm.M(12.0f), cm.M(12.0f), cm.M(12.0f) + (e1() ? cm.n : 0));
                    this.y0.addView(this.H0, zdf.e(-1, 0, 81));
                    w8c w8cVar = new w8c(this, context);
                    this.E1 = w8cVar;
                    nkf.b(w8cVar, 0.033f, 1.2f);
                    u1(false);
                    this.E1.setOnClickListener(new View.OnClickListener(this) { // from class: t7c
                        public final /* synthetic */ f9c b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b14 = b;
                            f9c f9cVar = this.b;
                            switch (b14) {
                                case 0:
                                    f9cVar.X0(false);
                                    break;
                                case 1:
                                    f9cVar.h1();
                                    break;
                                case 2:
                                    f9cVar.e.U(null, null);
                                    break;
                                case 3:
                                    f9cVar.W0(false);
                                    break;
                                default:
                                    f9cVar.W0(true);
                                    break;
                            }
                        }
                    });
                    if (this.O1 <= 0 || this.P1 || this.v0 != null) {
                        this.H0.addView(this.E1, zdf.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    } else {
                        w8c w8cVar2 = new w8c(this, context);
                        this.F1 = w8cVar2;
                        nkf.b(w8cVar2, 0.033f, 1.2f);
                        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.O1));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
                        if (!getUserConfig().p()) {
                            spannableStringBuilder.append((CharSequence) "l ");
                            spannableStringBuilder.setSpan(new mq2(R.drawable.msg_mini_lock3), 0, 1, 33);
                        }
                        spannableStringBuilder.append((CharSequence) on6.Z(2131754196, muc.r(X1)));
                        this.F1.c(spannableStringBuilder);
                        try {
                            w8c w8cVar3 = this.F1;
                            w8cVar3.c(m14.l(w8cVar3.a(), this.F1.a.g(), false));
                        } catch (Exception unused) {
                        }
                        final byte b14 = 4;
                        this.F1.setOnClickListener(new View.OnClickListener(this) { // from class: t7c
                            public final /* synthetic */ f9c b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b142 = b14;
                                f9c f9cVar = this.b;
                                switch (b142) {
                                    case 0:
                                        f9cVar.X0(false);
                                        break;
                                    case 1:
                                        f9cVar.h1();
                                        break;
                                    case 2:
                                        f9cVar.e.U(null, null);
                                        break;
                                    case 3:
                                        f9cVar.W0(false);
                                        break;
                                    default:
                                        f9cVar.W0(true);
                                        break;
                                }
                            }
                        });
                        this.H0.addView(this.E1, zdf.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 58.0f));
                        this.H0.addView(this.F1, zdf.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    }
                    if (this.R1) {
                        to8 to8Var = new to8(this, (Activity) getContext());
                        this.V1 = to8Var;
                        to8Var.setPadding(cm.M(f), cm.M(f), cm.M(f), cm.M(f));
                        this.y0.addView(this.V1, zdf.e(v18.y3, 76, 49));
                        d8c d8cVar = new d8c(getContext(), 3);
                        this.W1 = d8cVar;
                        d8cVar.c(this.s1);
                        this.W1.b();
                        d8c d8cVar2 = this.W1;
                        d8cVar2.h = new v7c(this, b11);
                        this.V1.addView(d8cVar2);
                        x8c x8cVar3 = this.u1;
                        if (x8cVar3 != null) {
                            this.W1.setVisibility(x8cVar3.a() ? 0 : 8);
                            this.W1.setAlpha(this.u1.a() ? 1.0f : 0.0f);
                            this.W1.c(this.u1.a() ? this.s1 : 0.0f);
                        }
                    }
                } else {
                    i4 = 2;
                }
                Rect rect = new Rect();
                Drawable e2 = y40.e(context, R.drawable.sheet_shadow_round);
                this.r = e2;
                e2.getPadding(rect);
                Drawable drawable = this.r;
                int themedColor = getThemedColor(j6c.X5);
                this.s = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                le9.p(new TextPaint(1), cm.M(14.0f));
                obj = this.G1;
                if (b2 != 1 || (obj instanceof lhd)) {
                    if ((obj instanceof lhd) || !"d".equals(((lhd) obj).a)) {
                        i5 = 3;
                        String[] strArr = new String[i5];
                        int[] iArr = new int[i5];
                        this.O0 = new ogd[i5];
                        if (i5 != 0) {
                            this.D0 = new FrameLayout(context);
                            if (b2 == 1 || (this.G1 instanceof lhd)) {
                                strArr[0] = on6.L0(2131753731);
                                strArr[1] = on6.L0(2131753728);
                                strArr[i4] = on6.L0(2131753729);
                            } else {
                                strArr[0] = on6.L0(2131753736);
                                strArr[1] = on6.L0(2131753729);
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
                            e8c e8cVar = new e8c(this, context, (byte) 0);
                            this.I0 = e8cVar;
                            e8cVar.setWillNotDraw(false);
                            this.I0.setVisibility(this.g1 != 0 ? 0 : 4);
                            this.I0.setScaleX(this.g1 != 0 ? 1.0f : 0.1f);
                            this.I0.setScaleY(this.g1 != 0 ? 1.0f : 0.1f);
                            this.I0.setAlpha(this.g1 != 0 ? 1.0f : 0.0f);
                            this.I0.setTag(this.g1 != 0 ? Integer.valueOf(b3) : null);
                            this.D0.addView(this.I0, zdf.e(48, 48, 17));
                            this.I0.setOnClickListener(new f8c(this, b11));
                            ImageView imageView = new ImageView(context);
                            this.K0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.K0.setImageResource(R.drawable.bg_rotate_large);
                            this.I0.addView(this.K0, zdf.e(-2, -2, 17));
                        } else {
                            b3 = 1;
                            b4 = b2;
                            i6 = 0;
                        }
                        i7 = 0;
                        while (true) {
                            g8cVar = this.a;
                            if (i7 >= i5) {
                                break;
                            }
                            byte b15 = b4;
                            this.O0[i7] = new ogd(context, ((b15 == b3 || (this.G1 instanceof lhd)) && i7 == 0) ? false : true, this.C0, g8cVar);
                            this.O0[i7].setBackgroundColor(this.e1);
                            ogd ogdVar = this.O0[i7];
                            String str = strArr[i7];
                            int i12 = iArr[i7];
                            ogdVar.h = str;
                            ogdVar.n = i12;
                            ogdVar.r = i6;
                            int i13 = 1;
                            if (b15 != 1) {
                                if (this.G1 instanceof lhd) {
                                    i13 = 1;
                                } else {
                                    ogdVar.a(i7 == 0 ? this.K1 : this.J1, false);
                                    int M = cm.M(56.0f) + i6;
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, -2);
                                    layoutParams.gravity = 17;
                                    if (i5 != 3) {
                                        if (i7 == 0 || i7 == 2) {
                                            layoutParams.leftMargin = cm.M(10.0f) + (M / 2);
                                        } else {
                                            layoutParams.rightMargin = cm.M(10.0f) + (M / 2);
                                        }
                                    } else if (i7 == 1) {
                                        layoutParams.leftMargin = cm.M(10.0f) + (M / 2);
                                    } else {
                                        layoutParams.rightMargin = cm.M(10.0f) + (M / 2);
                                    }
                                    this.D0.addView(this.O0[i7], layoutParams);
                                    final ogd ogdVar2 = this.O0[i7];
                                    final byte b16 = 0;
                                    ogdVar2.setOnClickListener(new View.OnClickListener(this) { // from class: w7c
                                        public final /* synthetic */ f9c b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b17 = b16;
                                            ogd ogdVar3 = ogdVar2;
                                            int i14 = i7;
                                            f9c f9cVar = this.b;
                                            switch (b17) {
                                                case 0:
                                                    byte b18 = f9cVar.b;
                                                    FrameLayout[] frameLayoutArr = f9cVar.Q0;
                                                    if (f9cVar.D0.getAlpha() == 1.0f && f9cVar.w1 == null) {
                                                        if ((b18 != 1 && !(f9cVar.G1 instanceof lhd)) || i14 != 2) {
                                                            if (i14 != 1 || (b18 != 1 && !(f9cVar.G1 instanceof lhd))) {
                                                                if (!(f9cVar.G1 instanceof lhd)) {
                                                                    if (b18 != 1) {
                                                                        ogdVar3.a(!ogdVar3.w, true);
                                                                        boolean z5 = ogdVar3.w;
                                                                        if (i14 != 0) {
                                                                            f9cVar.J1 = z5;
                                                                            f9cVar.A1.b(z5);
                                                                            f9cVar.V0();
                                                                            break;
                                                                        } else {
                                                                            f9cVar.K1 = z5;
                                                                            if (z5) {
                                                                                f9cVar.C0.getImageReceiver().Y0 = true;
                                                                            }
                                                                            f9cVar.v1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    f9cVar.s1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (f9cVar.O0[1].w) {
                                                                    f9cVar.d1 = f9cVar.b1;
                                                                    f9cVar.C0.setImageDrawable(null);
                                                                    f9cVar.b1 = null;
                                                                    f9cVar.J1 = false;
                                                                    f9cVar.w1();
                                                                    f9cVar.V0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b18 == 1) {
                                                                            f9cVar.s1(0, true, true);
                                                                        } else {
                                                                            f9cVar.s1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    f9cVar.m1(f9cVar.d1 != null ? -1 : 0);
                                                                    if (b18 == 1) {
                                                                        f9cVar.s1(1, true, true);
                                                                    } else {
                                                                        f9cVar.s1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                f9cVar.O0[1].a(f9cVar.b1 != null, true);
                                                                f9cVar.A1();
                                                                f9cVar.U0.m1();
                                                                f9cVar.y1();
                                                                break;
                                                            }
                                                        } else {
                                                            ogdVar3.a(!ogdVar3.w, true);
                                                            boolean z6 = ogdVar3.w;
                                                            f9cVar.J1 = z6;
                                                            f9cVar.A1.b(z6);
                                                            f9cVar.V0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (f9cVar.E0.getAlpha() == 1.0f && i14 == 0) {
                                                        ogdVar3.a(!ogdVar3.w, true);
                                                        f9cVar.w.i = ogdVar3.w;
                                                        j6c.r1(true, true);
                                                        f9cVar.z0.m1();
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
                                    b4 = b15;
                                    i4 = 2;
                                    b3 = 1;
                                }
                            }
                            if (i7 == i13) {
                                ogdVar.a((this.b1 == null && (h6cVar == null || TextUtils.isEmpty(h6cVar.o))) ? false : true, false);
                            } else if (i7 == i4) {
                                ogdVar.a(this.J1, false);
                            }
                            int M2 = cm.M(56.0f) + i6;
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(M2, -2);
                            layoutParams2.gravity = 17;
                            if (i5 != 3) {
                            }
                            this.D0.addView(this.O0[i7], layoutParams2);
                            final ogd ogdVar22 = this.O0[i7];
                            final byte b162 = 0;
                            ogdVar22.setOnClickListener(new View.OnClickListener(this) { // from class: w7c
                                public final /* synthetic */ f9c b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b17 = b162;
                                    ogd ogdVar3 = ogdVar22;
                                    int i14 = i7;
                                    f9c f9cVar = this.b;
                                    switch (b17) {
                                        case 0:
                                            byte b18 = f9cVar.b;
                                            FrameLayout[] frameLayoutArr = f9cVar.Q0;
                                            if (f9cVar.D0.getAlpha() == 1.0f && f9cVar.w1 == null) {
                                                if ((b18 != 1 && !(f9cVar.G1 instanceof lhd)) || i14 != 2) {
                                                    if (i14 != 1 || (b18 != 1 && !(f9cVar.G1 instanceof lhd))) {
                                                        if (!(f9cVar.G1 instanceof lhd)) {
                                                            if (b18 != 1) {
                                                                ogdVar3.a(!ogdVar3.w, true);
                                                                boolean z5 = ogdVar3.w;
                                                                if (i14 != 0) {
                                                                    f9cVar.J1 = z5;
                                                                    f9cVar.A1.b(z5);
                                                                    f9cVar.V0();
                                                                    break;
                                                                } else {
                                                                    f9cVar.K1 = z5;
                                                                    if (z5) {
                                                                        f9cVar.C0.getImageReceiver().Y0 = true;
                                                                    }
                                                                    f9cVar.v1();
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            f9cVar.s1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                            break;
                                                        }
                                                    } else {
                                                        if (f9cVar.O0[1].w) {
                                                            f9cVar.d1 = f9cVar.b1;
                                                            f9cVar.C0.setImageDrawable(null);
                                                            f9cVar.b1 = null;
                                                            f9cVar.J1 = false;
                                                            f9cVar.w1();
                                                            f9cVar.V0();
                                                            if (frameLayoutArr[1].getVisibility() == 0) {
                                                                if (b18 == 1) {
                                                                    f9cVar.s1(0, true, true);
                                                                } else {
                                                                    f9cVar.s1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                                }
                                                            }
                                                        } else {
                                                            f9cVar.m1(f9cVar.d1 != null ? -1 : 0);
                                                            if (b18 == 1) {
                                                                f9cVar.s1(1, true, true);
                                                            } else {
                                                                f9cVar.s1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                            }
                                                        }
                                                        f9cVar.O0[1].a(f9cVar.b1 != null, true);
                                                        f9cVar.A1();
                                                        f9cVar.U0.m1();
                                                        f9cVar.y1();
                                                        break;
                                                    }
                                                } else {
                                                    ogdVar3.a(!ogdVar3.w, true);
                                                    boolean z6 = ogdVar3.w;
                                                    f9cVar.J1 = z6;
                                                    f9cVar.A1.b(z6);
                                                    f9cVar.V0();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (f9cVar.E0.getAlpha() == 1.0f && i14 == 0) {
                                                ogdVar3.a(!ogdVar3.w, true);
                                                f9cVar.w.i = ogdVar3.w;
                                                j6c.r1(true, true);
                                                f9cVar.z0.m1();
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
                            this.P0 = new ogd[2];
                            this.E0 = new FrameLayout(context);
                            String[] strArr2 = {on6.L0(2131753738), on6.L0(2131753731)};
                            int i14 = 0;
                            int i15 = 0;
                            for (int i16 = 2; i14 < i16; i16 = 2) {
                                int ceil2 = (int) Math.ceil(r11.measureText(strArr2[i14]));
                                iArr2[i14] = ceil2;
                                i15 = Math.max(i15, ceil2);
                                i14++;
                            }
                            if (h6cVar != null) {
                                e8c e8cVar2 = new e8c(this, context, (byte) 1);
                                this.J0 = e8cVar2;
                                e8cVar2.setWillNotDraw(false);
                                this.J0.setVisibility(h6cVar.f != 0 ? 0 : 4);
                                this.J0.setScaleX(h6cVar.f != 0 ? 1.0f : 0.1f);
                                this.J0.setScaleY(h6cVar.f != 0 ? 1.0f : 0.1f);
                                this.J0.setAlpha(h6cVar.f != 0 ? 1.0f : 0.0f);
                                this.E0.addView(this.J0, zdf.e(48, 48, 17));
                                this.J0.setOnClickListener(new f8c(this, (byte) 1));
                                ImageView imageView2 = new ImageView(context);
                                this.L0 = imageView2;
                                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                                this.L0.setImageResource(R.drawable.bg_rotate_large);
                                this.J0.addView(this.L0, zdf.e(-2, -2, 17));
                                final int i17 = 0;
                                while (i17 < 2) {
                                    this.P0[i17] = new ogd(context, i17 == 0, this.C0, g8cVar);
                                    ogd ogdVar3 = this.P0[i17];
                                    String str2 = strArr2[i17];
                                    int i18 = iArr2[i17];
                                    ogdVar3.h = str2;
                                    ogdVar3.n = i18;
                                    ogdVar3.r = i15;
                                    if (i17 == 0) {
                                        ogdVar3.a(h6cVar.i, false);
                                    }
                                    int M3 = cm.M(56.0f) + i15;
                                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(M3, -2);
                                    layoutParams3.gravity = 17;
                                    if (i17 == 1) {
                                        layoutParams3.leftMargin = cm.M(10.0f) + (M3 / 2);
                                    } else {
                                        layoutParams3.rightMargin = cm.M(10.0f) + (M3 / 2);
                                    }
                                    this.E0.addView(this.P0[i17], layoutParams3);
                                    final ogd ogdVar4 = this.P0[i17];
                                    final byte b17 = 1;
                                    ogdVar4.setOnClickListener(new View.OnClickListener(this) { // from class: w7c
                                        public final /* synthetic */ f9c b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b172 = b17;
                                            ogd ogdVar32 = ogdVar4;
                                            int i142 = i17;
                                            f9c f9cVar = this.b;
                                            switch (b172) {
                                                case 0:
                                                    byte b18 = f9cVar.b;
                                                    FrameLayout[] frameLayoutArr = f9cVar.Q0;
                                                    if (f9cVar.D0.getAlpha() == 1.0f && f9cVar.w1 == null) {
                                                        if ((b18 != 1 && !(f9cVar.G1 instanceof lhd)) || i142 != 2) {
                                                            if (i142 != 1 || (b18 != 1 && !(f9cVar.G1 instanceof lhd))) {
                                                                if (!(f9cVar.G1 instanceof lhd)) {
                                                                    if (b18 != 1) {
                                                                        ogdVar32.a(!ogdVar32.w, true);
                                                                        boolean z5 = ogdVar32.w;
                                                                        if (i142 != 0) {
                                                                            f9cVar.J1 = z5;
                                                                            f9cVar.A1.b(z5);
                                                                            f9cVar.V0();
                                                                            break;
                                                                        } else {
                                                                            f9cVar.K1 = z5;
                                                                            if (z5) {
                                                                                f9cVar.C0.getImageReceiver().Y0 = true;
                                                                            }
                                                                            f9cVar.v1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    f9cVar.s1(i142, frameLayoutArr[i142].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (f9cVar.O0[1].w) {
                                                                    f9cVar.d1 = f9cVar.b1;
                                                                    f9cVar.C0.setImageDrawable(null);
                                                                    f9cVar.b1 = null;
                                                                    f9cVar.J1 = false;
                                                                    f9cVar.w1();
                                                                    f9cVar.V0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b18 == 1) {
                                                                            f9cVar.s1(0, true, true);
                                                                        } else {
                                                                            f9cVar.s1(i142, frameLayoutArr[i142].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    f9cVar.m1(f9cVar.d1 != null ? -1 : 0);
                                                                    if (b18 == 1) {
                                                                        f9cVar.s1(1, true, true);
                                                                    } else {
                                                                        f9cVar.s1(i142, frameLayoutArr[i142].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                f9cVar.O0[1].a(f9cVar.b1 != null, true);
                                                                f9cVar.A1();
                                                                f9cVar.U0.m1();
                                                                f9cVar.y1();
                                                                break;
                                                            }
                                                        } else {
                                                            ogdVar32.a(!ogdVar32.w, true);
                                                            boolean z6 = ogdVar32.w;
                                                            f9cVar.J1 = z6;
                                                            f9cVar.A1.b(z6);
                                                            f9cVar.V0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (f9cVar.E0.getAlpha() == 1.0f && i142 == 0) {
                                                        ogdVar32.a(!ogdVar32.w, true);
                                                        f9cVar.w.i = ogdVar32.w;
                                                        j6c.r1(true, true);
                                                        f9cVar.z0.m1();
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
                        if (b6 != b7 || (this.G1 instanceof lhd)) {
                            this.K1 = false;
                            i8 = 0;
                            while (i8 < 2) {
                                h8c h8cVar = new h8c(this, context, i8, rect);
                                ViewGroup[] viewGroupArr2 = this.Q0;
                                viewGroupArr2[i8] = h8cVar;
                                if (i8 == 1 || b6 == 2) {
                                    h8cVar.setVisibility(4);
                                }
                                viewGroupArr2[i8].setWillNotDraw(false);
                                int i19 = v18.v4;
                                int i20 = v18.m5;
                                if (b6 == 2) {
                                    if (i8 == 0) {
                                        i20 = 321;
                                    }
                                    e = zdf.e(-1, i20, 83);
                                } else {
                                    if (i8 == 0) {
                                        i20 = 273;
                                    }
                                    e = zdf.e(-1, i20, 83);
                                }
                                if (i8 == 0) {
                                    if (b6 == 2) {
                                        i19 = 321;
                                    }
                                    f2 = i19;
                                } else {
                                    f2 = 316.0f;
                                }
                                e.height = cm.M(f2);
                                if (e1()) {
                                    e.height += cm.n;
                                }
                                if (i8 == 0) {
                                    Drawable drawable2 = this.r;
                                    Rect rect2 = cm.Q;
                                    drawable2.getPadding(rect2);
                                    e.height = cm.M(12.0f) + rect2.top + e.height;
                                }
                                viewGroupArr2[i8].setPadding(0, i8 == 0 ? cm.M(12.0f) + rect.top : 0, 0, e1() ? cm.n : 0);
                                this.y0.addView(viewGroupArr2[i8], e);
                                if (i8 == 1 || b6 == 2) {
                                    i8c i8cVar = new i8c(this, context, (byte) 0);
                                    ViewGroup[] viewGroupArr3 = this.T0;
                                    viewGroupArr3[i8] = i8cVar;
                                    i8cVar.setWillNotDraw(false);
                                    viewGroupArr3[i8].setPadding(0, cm.M(3.0f), 0, 0);
                                    viewGroupArr3[i8].setClickable(true);
                                    f3 = 21.0f;
                                    viewGroupArr2[i8].addView(viewGroupArr3[i8], zdf.e(-1, 51, 80));
                                    TextView textView3 = new TextView(context);
                                    TextView[] textViewArr = this.R0;
                                    textViewArr[i8] = textView3;
                                    textView3.setTextSize(1, 15.0f);
                                    textViewArr[i8].setTypeface(cm.o());
                                    TextView textView4 = textViewArr[i8];
                                    int i21 = j6c.mf;
                                    m7c.X(textView4, i21, getResourceProvider());
                                    textViewArr[i8].setText(on6.L0(2131752564));
                                    textViewArr[i8].setGravity(17);
                                    textViewArr[i8].setPadding(cm.M(21.0f), 0, cm.M(21.0f), 0);
                                    TextView textView5 = textViewArr[i8];
                                    int i22 = j6c.c6;
                                    viewGroupArr = viewGroupArr2;
                                    m7c.R(textView5, j6c.b0(getThemedColor(i22), 0), null, m7c.M(i22), getResourceProvider());
                                    i6cVar = i6cVar2;
                                    viewGroupArr3[i8].addView(textViewArr[i8], zdf.e(-2, -1, 51));
                                    TextView textView6 = textViewArr[i8];
                                    final byte b18 = 0;
                                    textView6.setOnClickListener(new View.OnClickListener(this) { // from class: z7c
                                        public final /* synthetic */ f9c b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b19 = b18;
                                            int i23 = i8;
                                            f9c f9cVar = this.b;
                                            switch (b19) {
                                                case 0:
                                                    if (f9cVar.w1 == null) {
                                                        if (i23 == 0) {
                                                            f9cVar.m1 = f9cVar.n1;
                                                            f9cVar.n1(f9cVar.l1, 3, true);
                                                            f9cVar.n1(f9cVar.k1, 2, true);
                                                            f9cVar.n1(f9cVar.j1, 1, true);
                                                            f9cVar.n1(f9cVar.f1, 0, true);
                                                        } else {
                                                            TLRPC.TL_wallPaper tL_wallPaper2 = f9cVar.c1;
                                                            f9cVar.b1 = tL_wallPaper2;
                                                            v8c v8cVar2 = f9cVar.C0;
                                                            if (tL_wallPaper2 == null) {
                                                                v8cVar2.setImageDrawable(null);
                                                            } else {
                                                                qy5 b20 = qy5.b(tL_wallPaper2.document);
                                                                String str3 = f9cVar.L1;
                                                                TLRPC.TL_wallPaper tL_wallPaper3 = f9cVar.b1;
                                                                v8cVar2.h(1, tL_wallPaper3.document.size, b20, null, tL_wallPaper3, str3, null, "jpg");
                                                            }
                                                            f9cVar.O0[1].a(f9cVar.b1 != null, false);
                                                            float f4 = f9cVar.r1;
                                                            f9cVar.q1 = f4;
                                                            f9cVar.Y0.setProgress(f4);
                                                            f9cVar.C0.getImageReceiver().setAlpha(f9cVar.q1);
                                                            f9cVar.w1();
                                                            f9cVar.A1();
                                                        }
                                                        if (f9cVar.b != 2) {
                                                            if (f9cVar.b1 == null) {
                                                                if (f9cVar.J1) {
                                                                    f9cVar.J1 = false;
                                                                    f9cVar.O0[0].a(false, true);
                                                                    f9cVar.V0();
                                                                }
                                                                f9cVar.y1();
                                                            }
                                                            f9cVar.s1(0, true, true);
                                                            break;
                                                        } else {
                                                            f9cVar.s1(i23, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (f9cVar.w1 == null) {
                                                        if (f9cVar.b != 2) {
                                                            f9cVar.s1(0, true, true);
                                                            break;
                                                        } else {
                                                            f9cVar.s1(i23, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    TextView textView7 = new TextView(context);
                                    TextView[] textViewArr2 = this.S0;
                                    textViewArr2[i8] = textView7;
                                    textView7.setTextSize(1, 15.0f);
                                    textViewArr2[i8].setTypeface(cm.o());
                                    m7c.X(textViewArr2[i8], i21, getResourceProvider());
                                    textViewArr2[i8].setText(on6.L0(2131754201));
                                    textViewArr2[i8].setGravity(17);
                                    textViewArr2[i8].setPadding(cm.M(21.0f), 0, cm.M(21.0f), 0);
                                    m7c.R(textViewArr2[i8], j6c.b0(getThemedColor(i22), 0), null, m7c.M(i22), getResourceProvider());
                                    viewGroupArr3[i8].addView(textViewArr2[i8], zdf.e(-2, -1, 53));
                                    TextView textView8 = textViewArr2[i8];
                                    r6 = 1;
                                    final char c = 1 == true ? 1 : 0;
                                    textView8.setOnClickListener(new View.OnClickListener(this) { // from class: z7c
                                        public final /* synthetic */ f9c b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b19 = c;
                                            int i23 = i8;
                                            f9c f9cVar = this.b;
                                            switch (b19) {
                                                case 0:
                                                    if (f9cVar.w1 == null) {
                                                        if (i23 == 0) {
                                                            f9cVar.m1 = f9cVar.n1;
                                                            f9cVar.n1(f9cVar.l1, 3, true);
                                                            f9cVar.n1(f9cVar.k1, 2, true);
                                                            f9cVar.n1(f9cVar.j1, 1, true);
                                                            f9cVar.n1(f9cVar.f1, 0, true);
                                                        } else {
                                                            TLRPC.TL_wallPaper tL_wallPaper2 = f9cVar.c1;
                                                            f9cVar.b1 = tL_wallPaper2;
                                                            v8c v8cVar2 = f9cVar.C0;
                                                            if (tL_wallPaper2 == null) {
                                                                v8cVar2.setImageDrawable(null);
                                                            } else {
                                                                qy5 b20 = qy5.b(tL_wallPaper2.document);
                                                                String str3 = f9cVar.L1;
                                                                TLRPC.TL_wallPaper tL_wallPaper3 = f9cVar.b1;
                                                                v8cVar2.h(1, tL_wallPaper3.document.size, b20, null, tL_wallPaper3, str3, null, "jpg");
                                                            }
                                                            f9cVar.O0[1].a(f9cVar.b1 != null, false);
                                                            float f4 = f9cVar.r1;
                                                            f9cVar.q1 = f4;
                                                            f9cVar.Y0.setProgress(f4);
                                                            f9cVar.C0.getImageReceiver().setAlpha(f9cVar.q1);
                                                            f9cVar.w1();
                                                            f9cVar.A1();
                                                        }
                                                        if (f9cVar.b != 2) {
                                                            if (f9cVar.b1 == null) {
                                                                if (f9cVar.J1) {
                                                                    f9cVar.J1 = false;
                                                                    f9cVar.O0[0].a(false, true);
                                                                    f9cVar.V0();
                                                                }
                                                                f9cVar.y1();
                                                            }
                                                            f9cVar.s1(0, true, true);
                                                            break;
                                                        } else {
                                                            f9cVar.s1(i23, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (f9cVar.w1 == null) {
                                                        if (f9cVar.b != 2) {
                                                            f9cVar.s1(0, true, true);
                                                            break;
                                                        } else {
                                                            f9cVar.s1(i23, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                } else {
                                    viewGroupArr = viewGroupArr2;
                                    i6cVar = i6cVar2;
                                    r6 = 1;
                                    f3 = 21.0f;
                                }
                                if (i8 == r6) {
                                    TextView textView9 = new TextView(context);
                                    this.j2 = textView9;
                                    textView9.setLines(r6);
                                    this.j2.setSingleLine(r6);
                                    this.j2.setText(on6.L0(2131753735));
                                    m7c.X(this.j2, j6c.A6, getResourceProvider());
                                    this.j2.setTextSize(r6, 20.0f);
                                    this.j2.setTypeface(cm.o());
                                    this.j2.setPadding(cm.M(f3), cm.M(6.0f), cm.M(f3), cm.M(8.0f));
                                    this.j2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                                    this.j2.setGravity(16);
                                    viewGroupArr[i8].addView(this.j2, zdf.d(-1, 48.0f, 51, 0.0f, 21.0f, 0.0f, 0.0f));
                                    a7c a7cVar = new a7c(context);
                                    this.U0 = a7cVar;
                                    ug6 ug6Var = new ug6(0, false);
                                    this.W0 = ug6Var;
                                    a7cVar.setLayoutManager(ug6Var);
                                    a7c a7cVar2 = this.U0;
                                    d9c d9cVar = new d9c(this, context);
                                    this.V0 = d9cVar;
                                    a7cVar2.setAdapter(d9cVar);
                                    this.U0.i(new bt1((byte) 16));
                                    viewGroupArr[i8].addView(this.U0, zdf.d(-1, 100.0f, 51, 0.0f, 76.0f, 0.0f, 0.0f));
                                    this.U0.setOnItemClickListener(new fj9(this, (byte) 23));
                                    qq5 qq5Var = new qq5(context);
                                    this.X0 = qq5Var;
                                    qq5Var.setText(on6.L0(2131753730));
                                    viewGroupArr[i8].addView(this.X0, zdf.d(-1, -2.0f, 51, 0.0f, 175.0f, 0.0f, 0.0f));
                                    a11 a11Var = new a11(context, (g8c) getResourceProvider());
                                    this.Y0 = a11Var;
                                    a11Var.setProgress(this.q1);
                                    this.Y0.setReportChanges(true);
                                    this.Y0.setDelegate(new zzb((Object) this, (byte) 1));
                                    viewGroupArr[i8].addView(this.Y0, zdf.d(-1, 38.0f, 51, 5.0f, 211.0f, 5.0f, 0.0f));
                                } else {
                                    q qVar = new q(context, this.l0, new j8c(this));
                                    this.a0 = qVar;
                                    qVar.setResourcesProvider(getResourceProvider());
                                    if (b6 == 1) {
                                        viewGroupArr[i8].addView(this.a0, zdf.e(-1, -1, 1));
                                        boolean o = i6cVar.o();
                                        q qVar2 = this.a0;
                                        if (o) {
                                            qVar2.setMinBrightness(0.2f);
                                        } else {
                                            qVar2.setMinBrightness(0.05f);
                                            this.a0.setMaxBrightness(0.8f);
                                        }
                                        if (h6cVar != null) {
                                            int i23 = h6cVar.d != 0 ? 2 : 1;
                                            q qVar3 = this.a0;
                                            d1(1);
                                            qVar3.f(1, 2, i23, false);
                                            this.a0.e(h6cVar.c, 0);
                                            int i24 = h6cVar.d;
                                            if (i24 != 0) {
                                                this.a0.e(i24, 1);
                                            }
                                        }
                                    } else {
                                        viewGroupArr[i8].addView(this.a0, zdf.d(-1, -1.0f, 1, 0.0f, 0.0f, 0.0f, 48.0f));
                                    }
                                }
                                i8++;
                                i6cVar2 = i6cVar;
                            }
                        }
                        w1();
                        if (!this.C0.getImageReceiver().A()) {
                            this.y0.setBackgroundColor(-16777216);
                        }
                        b8 = 1;
                        if (b6 != 1 && !(this.G1 instanceof lhd)) {
                            this.C0.getImageReceiver().E0 = true;
                        }
                    }
                    i5 = 0;
                    String[] strArr3 = new String[i5];
                    int[] iArr3 = new int[i5];
                    this.O0 = new ogd[i5];
                    if (i5 != 0) {
                    }
                    i7 = 0;
                    while (true) {
                        g8cVar = this.a;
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
                    this.K1 = false;
                    i8 = 0;
                    while (i8 < 2) {
                    }
                    w1();
                    if (!this.C0.getImageReceiver().A()) {
                    }
                    b8 = 1;
                    if (b6 != 1) {
                        this.C0.getImageReceiver().E0 = true;
                    }
                } else {
                    if (!(obj instanceof mhd) || !"t".equals(((mhd) obj).a)) {
                        i5 = i4;
                        String[] strArr32 = new String[i5];
                        int[] iArr32 = new int[i5];
                        this.O0 = new ogd[i5];
                        if (i5 != 0) {
                        }
                        i7 = 0;
                        while (true) {
                            g8cVar = this.a;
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
                        this.K1 = false;
                        i8 = 0;
                        while (i8 < 2) {
                        }
                        w1();
                        if (!this.C0.getImageReceiver().A()) {
                        }
                        b8 = 1;
                        if (b6 != 1) {
                        }
                    }
                    i5 = 0;
                    String[] strArr322 = new String[i5];
                    int[] iArr322 = new int[i5];
                    this.O0 = new ogd[i5];
                    if (i5 != 0) {
                    }
                    i7 = 0;
                    while (true) {
                        g8cVar = this.a;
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
                    this.K1 = false;
                    i8 = 0;
                    while (i8 < 2) {
                    }
                    w1();
                    if (!this.C0.getImageReceiver().A()) {
                    }
                    b8 = 1;
                    if (b6 != 1) {
                    }
                }
            } else {
                b8 = 1;
                b6 = b2;
            }
            this.z0.setAdapter(this.A0);
            i8c i8cVar2 = new i8c(this, context, b8);
            this.p0 = i8cVar2;
            i8cVar2.setWillNotDraw(false);
            i8c i8cVar3 = this.p0;
            this.fragmentView = i8cVar3;
            ViewTreeObserver viewTreeObserver = i8cVar3.getViewTreeObserver();
            hf5 hf5Var = new hf5(this, (byte) 3);
            this.V = hf5Var;
            viewTreeObserver.addOnGlobalLayoutListener(hf5Var);
            z2d z2dVar = new z2d(context);
            this.o0 = z2dVar;
            z2dVar.b(new kw(this, (byte) 5));
            this.o0.setAdapter(new mm5(this, (byte) 4));
            cm.z3(this.o0, getThemedColor(j6c.m8));
            this.p0.addView(this.o0, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b6 != 0 ? 48.0f : 0.0f));
            UndoView undoView = new UndoView(this, context);
            this.q0 = undoView;
            undoView.setAdditionalTranslationY(cm.M(51.0f));
            this.p0.addView(this.q0, zdf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            if (b6 != 0) {
                View view = new View(context);
                m7c.h(j6c.P5, getResourceProvider(), view);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, 1, 83);
                layoutParams4.bottomMargin = cm.M(48.0f);
                this.p0.addView(view, layoutParams4);
                FrameLayout frameLayout = new FrameLayout(context);
                this.g0 = frameLayout;
                boolean z5 = this.d;
                if (z5) {
                    int i25 = j6c.X5;
                    frameLayout.setBackgroundColor(z5 ? j6c.C0(i25) : getThemedColor(i25));
                } else {
                    m7c.h(j6c.X5, getResourceProvider(), frameLayout);
                }
                this.p0.addView(this.g0, zdf.e(-1, 48, 83));
                ea1 ea1Var = new ea1(this, context);
                this.f0 = ea1Var;
                this.g0.addView(ea1Var, zdf.e(22, 8, 17));
                TextView textView10 = new TextView(context);
                this.i0 = textView10;
                textView10.setTextSize(1, 14.0f);
                TextView textView11 = this.i0;
                if (z5) {
                    i9 = j6c.mf;
                    textView11.setTextColor(z5 ? j6c.C0(i9) : getThemedColor(i9));
                } else {
                    i9 = j6c.mf;
                    m7c.X(textView11, i9, getResourceProvider());
                }
                this.i0.setGravity(17);
                this.i0.setBackgroundDrawable(j6c.b0(251658240, 0));
                this.i0.setPadding(cm.M(29.0f), 0, cm.M(29.0f), 0);
                this.i0.setText(on6.L0(2131752564));
                this.i0.setTypeface(cm.o());
                this.g0.addView(this.i0, zdf.e(-2, -1, 51));
                final byte b19 = 0;
                this.i0.setOnClickListener(new View.OnClickListener(this) { // from class: t7c
                    public final /* synthetic */ f9c b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b142 = b19;
                        f9c f9cVar = this.b;
                        switch (b142) {
                            case 0:
                                f9cVar.X0(false);
                                break;
                            case 1:
                                f9cVar.h1();
                                break;
                            case 2:
                                f9cVar.e.U(null, null);
                                break;
                            case 3:
                                f9cVar.W0(false);
                                break;
                            default:
                                f9cVar.W0(true);
                                break;
                        }
                    }
                });
                TextView textView12 = new TextView(context);
                this.h0 = textView12;
                textView12.setTextSize(1, 14.0f);
                TextView textView13 = this.h0;
                if (z5) {
                    textView13.setTextColor(z5 ? j6c.C0(i9) : getThemedColor(i9));
                } else {
                    m7c.X(textView13, i9, getResourceProvider());
                }
                this.h0.setGravity(17);
                this.h0.setBackgroundDrawable(j6c.b0(251658240, 0));
                this.h0.setPadding(cm.M(29.0f), 0, cm.M(29.0f), 0);
                this.h0.setText(on6.L0(2131754201));
                this.h0.setTypeface(cm.o());
                this.g0.addView(this.h0, zdf.e(-2, -1, 53));
                b9 = 1;
                this.h0.setOnClickListener(new View.OnClickListener(this) { // from class: t7c
                    public final /* synthetic */ f9c b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b142 = b9;
                        f9c f9cVar = this.b;
                        switch (b142) {
                            case 0:
                                f9cVar.X0(false);
                                break;
                            case 1:
                                f9cVar.h1();
                                break;
                            case 2:
                                f9cVar.e.U(null, null);
                                break;
                            case 3:
                                f9cVar.W0(false);
                                break;
                            default:
                                f9cVar.W0(true);
                                break;
                        }
                    }
                });
            } else {
                b9 = 1;
            }
            if (b6 == b9 && !j6c.b1() && h6cVar != null && h6cVar.j != 4294967296L) {
                k1();
            }
            this.n0 = c1();
            o1(true);
            z1(false);
            this.c = new Scroller(getContext());
            aw5Var2 = this.parentLayout;
            if (aw5Var2 != null && aw5Var2.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().E(getThemedColor(j6c.b5));
                if (b6 == 2 && this.O1 != 0) {
                    this.parentLayout.getBottomSheet().s0(-16777216);
                }
            }
            return this.fragmentView;
        }
        z = false;
        this.R1 = z;
        if (z) {
        }
        aw5Var = this.parentLayout;
        if (aw5Var != null) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.r0 = new FrameLayout(context);
        b = 3;
        if (this.R1) {
            cm.g3(new s7c(this, b), 2000L);
        }
        this.actionBar.w().a(0, R.drawable.outline_header_search).M().K(new r8c()).setSearchFieldHint(on6.L0(2131745440));
        this.actionBar.setBackButtonDrawable(new fe7());
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle(on6.L0(2131743692));
        ylb ylbVar2 = new ylb((byte) 4, context, this);
        this.r0 = ylbVar2;
        m7c.h(j6c.X5, getResourceProvider(), ylbVar2);
        this.r0.addView(this.actionBar, zdf.c(-2.0f, -1));
        bn9 bn9Var3 = new bn9(context);
        this.s0 = bn9Var3;
        bn9Var3.setVerticalScrollBarEnabled(true);
        this.s0.setItemAnimator(null);
        this.s0.setLayoutAnimation(null);
        this.s0.setLayoutManager(new ug6(1, false));
        final byte b122 = 2;
        this.s0.setVerticalScrollbarPosition(!on6.a0 ? 1 : 2);
        bn9 bn9Var22 = this.s0;
        b2 = this.b;
        bn9Var22.setPadding(0, 0, 0, cm.M(b2 == 0 ? 12.0f : 0.0f));
        this.s0.setOnItemClickListener(new m5(b11));
        this.r0.addView(this.s0, zdf.e(-1, -1, 51));
        sx4 sx4Var2 = new sx4(context, this.resourceProvider);
        this.u0 = sx4Var2;
        sx4Var2.setImageResource(R.drawable.floating_pencil);
        this.r0.addView(this.u0, sx4.b());
        w92 w92Var2 = new w92(context);
        this.t0 = w92Var2;
        this.s0.setAdapter(w92Var2);
        this.y0 = new m7(b, context, this);
        this.A0 = new b9c(this, context);
        this.x0 = createActionBar(context);
        if (cm.R1()) {
        }
        this.x0.setBackButtonDrawable(new af0(false));
        this.x0.setActionBarMenuOnItemClick(new u8c(this));
        i = 0;
        while (true) {
            v8cVarArr = this.B0;
            if (i < 2) {
            }
            v8cVarArr[i] = new v8c(this, (Activity) getContext());
            this.y0.addView(v8cVarArr[i], zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
            i++;
        }
        v8c v8cVar2 = v8cVarArr[0];
        this.C0 = v8cVar2;
        v8cVar2.setVisibility(0);
        v8cVarArr[1].setVisibility(8);
        if (b2 == 2) {
        }
        z2 = this.A0.e;
        byte b132 = 5;
        i6c i6cVar22 = this.j0;
        if (!z2) {
        }
        this.z0 = new a8c(this, context);
        b8c b8cVar2 = new b8c(this);
        b8cVar2.C = false;
        this.z0.setItemAnimator(b8cVar2);
        this.z0.setVerticalScrollBarEnabled(true);
        this.z0.setOverScrollMode(2);
        a8c a8cVar3 = this.z0;
        if (b2 != 2) {
        }
        this.z0.setClipToPadding(false);
        this.z0.setLayoutManager(new ug6(1, true));
        this.z0.setVerticalScrollbarPosition(!on6.a0 ? 1 : 2);
        m7 m7Var2 = this.y0;
        a8c a8cVar22 = this.z0;
        if (b2 != 1) {
        }
        this.z0.setOnScrollListener(new kgb(this, b132));
        this.y0.addView(this.x0, zdf.c(-2.0f, i3));
        bhd bhdVar2 = new bhd(context);
        this.A1 = bhdVar2;
        bhdVar2.n = new u7c(this, b122);
        h6c h6cVar2 = this.w;
        if (b2 != 1) {
        }
        if (b2 != 2) {
        }
        Rect rect3 = new Rect();
        Drawable e22 = y40.e(context, R.drawable.sheet_shadow_round);
        this.r = e22;
        e22.getPadding(rect3);
        Drawable drawable3 = this.r;
        int themedColor2 = getThemedColor(j6c.X5);
        this.s = themedColor2;
        drawable3.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
        le9.p(new TextPaint(1), cm.M(14.0f));
        obj = this.G1;
        if (b2 != 1) {
        }
        if (obj instanceof lhd) {
        }
        i5 = 3;
        String[] strArr3222 = new String[i5];
        int[] iArr3222 = new int[i5];
        this.O0 = new ogd[i5];
        if (i5 != 0) {
        }
        i7 = 0;
        while (true) {
            g8cVar = this.a;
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
        this.K1 = false;
        i8 = 0;
        while (i8 < 2) {
        }
        w1();
        if (!this.C0.getImageReceiver().A()) {
        }
        b8 = 1;
        if (b6 != 1) {
        }
        this.z0.setAdapter(this.A0);
        i8c i8cVar22 = new i8c(this, context, b8);
        this.p0 = i8cVar22;
        i8cVar22.setWillNotDraw(false);
        i8c i8cVar32 = this.p0;
        this.fragmentView = i8cVar32;
        ViewTreeObserver viewTreeObserver2 = i8cVar32.getViewTreeObserver();
        hf5 hf5Var2 = new hf5(this, (byte) 3);
        this.V = hf5Var2;
        viewTreeObserver2.addOnGlobalLayoutListener(hf5Var2);
        z2d z2dVar2 = new z2d(context);
        this.o0 = z2dVar2;
        z2dVar2.b(new kw(this, (byte) 5));
        this.o0.setAdapter(new mm5(this, (byte) 4));
        cm.z3(this.o0, getThemedColor(j6c.m8));
        this.p0.addView(this.o0, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b6 != 0 ? 48.0f : 0.0f));
        UndoView undoView2 = new UndoView(this, context);
        this.q0 = undoView2;
        undoView2.setAdditionalTranslationY(cm.M(51.0f));
        this.p0.addView(this.q0, zdf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        if (b6 != 0) {
        }
        if (b6 == b9) {
            k1();
        }
        this.n0 = c1();
        o1(true);
        z1(false);
        this.c = new Scroller(getContext());
        aw5Var2 = this.parentLayout;
        if (aw5Var2 != null) {
            this.parentLayout.getBottomSheet().E(getThemedColor(j6c.b5));
            if (b6 == 2) {
                this.parentLayout.getBottomSheet().s0(-16777216);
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
    
        r5 = j6c.B0(j6c.ze);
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
    
        r5 = j6c.B0(j6c.Ae);
        r8 = r2.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0057, code lost:
    
        r5 = j6c.B0(j6c.Be);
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
            h6c h6cVar = this.w;
            if (i == 1 || i == 2) {
                long j = this.N;
                if (j == 0) {
                    int B0 = j6c.B0(j6c.ye);
                    int i2 = (int) h6cVar.j;
                    if (i2 == 0) {
                        i2 = B0;
                    }
                }
            }
            if (i == 1 || i == 3) {
                if (this.y == h6cVar.d) {
                    int i3 = h6cVar.e;
                    int i4 = this.I;
                    if (i4 == 0 ? i3 == 0 || i3 == h6cVar.c : i4 == i3) {
                        int i5 = h6cVar.f;
                        int i6 = this.J;
                        if (i6 == 0 ? i5 == 0 : i6 == i5) {
                            int i7 = h6cVar.g;
                            int i8 = this.K;
                            if (i8 == 0 ? i7 == 0 : i8 == i7) {
                                int i9 = h6cVar.h;
                                int i10 = this.L;
                                if (i10 == 0 ? i9 == 0 : i10 == i9) {
                                    if (this.M == h6cVar.i) {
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

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        byte b = 1;
        if (i == v18.s3) {
            if (this.O1 == ((Long) objArr[2]).longValue()) {
                this.a2 = (TL_stories.TL_premium_boostsStatus) objArr[0];
                u1(true);
                return;
            }
            return;
        }
        if (i == v18.n4) {
            bn9 bn9Var = this.s0;
            if (bn9Var != null) {
                int childCount = bn9Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.s0.getChildAt(i3);
                    if (childAt instanceof yk3) {
                        ((yk3) childAt).h0(0, true);
                    }
                }
                return;
            }
            return;
        }
        if (i == v18.o4) {
            a8c a8cVar = this.z0;
            if (a8cVar != null) {
                a8cVar.m1();
                return;
            }
            return;
        }
        if (i == v18.E4) {
            if (this.y0 != null) {
                o1(true);
                return;
            }
            return;
        }
        if (i == v18.k4) {
            Object obj = this.G1;
            if (obj instanceof mhd) {
                mhd mhdVar = (mhd) obj;
                if (mhdVar.a == null) {
                    mhdVar.a = (String) objArr[0];
                    return;
                }
                return;
            }
            return;
        }
        long j = 0;
        if (i != v18.j4) {
            if (i != v18.z5 || this.O1 == 0) {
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
                h6c h6cVar = this.w;
                if (h6cVar != null && (str = h6cVar.o) != null && str.equals(wallPaper.slug)) {
                    this.b1 = (TLRPC.TL_wallPaper) wallPaper;
                    o1(false);
                    w1();
                } else if (h6cVar == null) {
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
        d9c d9cVar = this.V0;
        if (d9cVar != null) {
            d9cVar.f();
        }
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) arrayList.get(i5);
            if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                j = l47.r(j, wallPaper2.id);
            }
        }
        TL_account.getWallPapers getwallpapers = new TL_account.getWallPapers();
        getwallpapers.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(getwallpapers, new y7c(this, b)), this.classGuid);
    }

    public boolean e1() {
        aw5 aw5Var = this.parentLayout;
        return (aw5Var == null || aw5Var.getBottomSheet() == null) ? false : true;
    }

    public final void f1() {
        to8 to8Var = this.V1;
        if (to8Var != null) {
            to8Var.invalidate();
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
                ogd[] ogdVarArr = this.O0;
                if (i3 >= ogdVarArr.length) {
                    break;
                }
                ogd ogdVar = ogdVarArr[i3];
                if (ogdVar != null) {
                    ogdVar.setDimAmount(this.R1 ? this.s1 * this.t1 : 0.0f);
                    this.O0[i3].invalidate();
                }
                i3++;
            }
        }
        if (this.s0 != null) {
            for (int i4 = 0; i4 < this.s0.getChildCount(); i4++) {
                View childAt = this.s0.getChildAt(i4);
                if (childAt instanceof hn1) {
                    q1((hn1) childAt);
                    childAt.invalidate();
                }
            }
        }
        if (this.z0 != null) {
            for (int i5 = 0; i5 < this.z0.getChildCount(); i5++) {
                View childAt2 = this.z0.getChildAt(i5);
                if (childAt2 instanceof hn1) {
                    q1((hn1) childAt2);
                    childAt2.invalidate();
                }
            }
        }
        w8c w8cVar = this.E1;
        if (w8cVar != null) {
            w8cVar.invalidate();
        }
        w8c w8cVar2 = this.F1;
        if (w8cVar2 != null) {
            w8cVar2.invalidate();
        }
        c8c c8cVar = this.H0;
        if (c8cVar != null) {
            c8cVar.invalidate();
        }
    }

    public final void g1(cj1 cj1Var) {
        if (getParentActivity() == null) {
            return;
        }
        ig6 ig6Var = new ig6(23, this.currentAccount, this.a, getParentActivity(), this);
        ig6Var.m1(cj1Var);
        ig6Var.l1(this.a2, true);
        ig6Var.n1(this.O1);
        if (!e1()) {
            ig6Var.K2 = new s7c(this, (byte) 1);
        }
        showDialog(ig6Var);
    }

    @Override // zv3
    public final int getObserverTag() {
        return this.y1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final f6c getResourceProvider() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return this.Q1 ? c1() : super.getThemeDescriptions();
    }

    public final void h1() {
        i6c i6cVar = j6c.M;
        if (i6cVar == null) {
            return;
        }
        int i = i6cVar.d0;
        h6c i2 = i >= 0 ? (h6c) i6cVar.e0.get(i) : i6cVar.i(false);
        if (this.w != null) {
            j1();
            j6c.x1(this.j0, true, false, false, false, false);
            if (j6c.M != null) {
                j6c.O = false;
                j6c.P = false;
                j6c.M = null;
            }
            j6c.q(this.j0, true, this.k0);
            ((ActionBarLayout) this.parentLayout).V(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).V(false, false);
            File file = new File(this.j0.b);
            i6c i6cVar2 = this.j0;
            j6c.r(file, i6cVar2.a, i6cVar2.J, false);
            ep7.s1(this.j0.I).J4(this.j0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.j0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            v18.e().k(v18.u4, i6cVar, i2, Boolean.valueOf(this.m0));
        }
        j6c.L1(eVar);
    }

    public final /* synthetic */ void i1(TLObject tLObject) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        boolean z = tLObject instanceof TL_account.TL_wallPapers;
        h6c h6cVar = this.w;
        byte b = 0;
        if (z) {
            TL_account.TL_wallPapers tL_wallPapers = (TL_account.TL_wallPapers) tLObject;
            this.Z0.clear();
            HashMap hashMap = this.a1;
            hashMap.clear();
            int size = tL_wallPapers.wallpapers.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                if (tL_wallPapers.wallpapers.get(i) instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) tL_wallPapers.wallpapers.get(i);
                    if (tL_wallPaper2.pattern) {
                        TLRPC.Document document = tL_wallPaper2.document;
                        if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                            this.Z0.add(tL_wallPaper2);
                            hashMap.put(Long.valueOf(tL_wallPaper2.document.id), tL_wallPaper2);
                        }
                        if (h6cVar != null && (str = h6cVar.o) != null && str.equals(tL_wallPaper2.slug)) {
                            this.b1 = tL_wallPaper2;
                            o1(false);
                            w1();
                        } else if (h6cVar == null) {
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
            d9c d9cVar = this.V0;
            if (d9cVar != null) {
                d9cVar.f();
            }
            sr7.a0(this.currentAccount).t1(1, tL_wallPapers.wallpapers);
        }
        if (this.b1 != null || h6cVar == null || TextUtils.isEmpty(h6cVar.o)) {
            return;
        }
        TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
        TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
        tL_inputWallPaperSlug.slug = h6cVar.o;
        getwallpaper.wallpaper = tL_inputWallPaperSlug;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(getwallpaper, new y7c(this, b)), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.b != 2) {
            return false;
        }
        if (!this.f2 || motionEvent == null) {
            return true;
        }
        return motionEvent.getY() <= ((float) (a.getCurrentActionBarHeight() + cm.m));
    }

    public final void j1() {
        TLRPC.TL_wallPaper tL_wallPaper;
        h6c h6cVar = this.w;
        if (h6cVar == null || TextUtils.isEmpty(h6cVar.o) || (tL_wallPaper = this.b1) == null || tL_wallPaper.document == null) {
            return;
        }
        try {
            kj4.H(this.currentAccount);
            xgd.e(tt5.c(h6cVar.o), new xpb(kj4.L(this.b1.document, null, true, true), (byte) 3));
        } catch (Throwable th) {
            pj4.g(th, true);
        }
    }

    public final void k1() {
        l1(2, true);
    }

    public final void l1(int i, boolean z) {
        h6c h6cVar;
        int i2;
        if (getParentActivity() == null || this.n == i || this.w1 != null || (h6cVar = this.w) == null) {
            return;
        }
        if (z && i == 2 && (j6c.b1() || h6cVar.j == 4294967296L)) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = on6.M0(2131752525, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            if (!j6c.b1() || (j6c.b1() && j6c.I.m0.d != 0)) {
                eeVar.X = on6.M0(2131752524, null);
                alertDialog$Builder.j(on6.M0(2131745721, null), new u7c(this, (byte) 5));
                alertDialog$Builder.g(on6.M0(2131751730, null), new u7c(this, (byte) 6));
            } else {
                eeVar.X = on6.M0(2131752504, null);
                alertDialog$Builder.j(on6.M0(2131752527, null), new u7c(this, (byte) 7));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
            }
            showDialog(eeVar);
            return;
        }
        int i3 = this.n;
        this.n = i;
        if (i == 1) {
            i2 = i3;
            this.h.setText(on6.M0(2131751974, null));
            int i4 = h6cVar.d != 0 ? 2 : 1;
            q qVar = this.a0;
            d1(1);
            qVar.f(1, 2, i4, false);
            this.a0.e(h6cVar.c, 0);
            int i5 = h6cVar.d;
            if (i5 != 0) {
                this.a0.e(i5, 1);
            }
            if (i2 == 2 || (i2 == 3 && h6cVar.g != 0)) {
                this.A0.s(0);
            }
        } else if (i != 2) {
            if (i == 3) {
                this.h.setText(on6.M0(2131751973, null));
                int i6 = h6cVar.f != 0 ? h6cVar.h != 0 ? 4 : h6cVar.g != 0 ? 3 : 2 : 1;
                q qVar2 = this.a0;
                d1(3);
                qVar2.f(2, 4, i6, true);
                this.a0.e(h6cVar.h, 3);
                this.a0.e(h6cVar.g, 2);
                this.a0.e(h6cVar.f, 1);
                q qVar3 = this.a0;
                int i7 = h6cVar.e;
                if (i7 == 0) {
                    i7 = h6cVar.c;
                }
                qVar3.e(i7, 0);
                this.P0[1].b(0, h6cVar.e);
                this.P0[1].b(1, h6cVar.f);
                this.P0[1].b(2, h6cVar.g);
                this.P0[1].b(3, h6cVar.h);
                if (h6cVar.g != 0) {
                    b9c b9cVar = this.A0;
                    if (i3 == 1) {
                        b9cVar.i(0);
                    } else {
                        b9cVar.g(0);
                    }
                } else if (i3 == 2) {
                    this.A0.s(0);
                }
                this.z0.C0(0, cm.M(60.0f), null);
                r1();
            }
            i2 = i3;
        } else {
            this.h.setText(on6.M0(2131751975, null));
            int themedColor = getThemedColor(j6c.ye);
            int i8 = j6c.ze;
            int themedColor2 = j6c.d1(i8) ? getThemedColor(i8) : 0;
            int i9 = j6c.Ae;
            int themedColor3 = j6c.d1(i9) ? getThemedColor(i9) : 0;
            int i10 = j6c.Be;
            int themedColor4 = j6c.d1(i10) ? getThemedColor(i10) : 0;
            long j = h6cVar.k;
            int i11 = (int) j;
            if (i11 == 0 && j != 0) {
                themedColor2 = 0;
            }
            long j2 = h6cVar.l;
            int i12 = (int) j2;
            if (i12 == 0 && j2 != 0) {
                themedColor3 = 0;
            }
            long j3 = h6cVar.m;
            int i13 = (int) j3;
            if (i13 == 0 && j3 != 0) {
                themedColor4 = 0;
            }
            int i14 = (int) h6cVar.j;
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
            if (i2 == 1 || h6cVar.g == 0) {
                this.A0.i(0);
            } else {
                this.A0.g(0);
            }
            this.z0.C0(0, cm.M(60.0f), null);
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
        v8c[] v8cVarArr = this.B0;
        v8c v8cVar = v8cVarArr[0];
        v8c v8cVar2 = v8cVarArr[1];
        v8cVarArr[0] = v8cVar2;
        v8cVarArr[1] = v8cVar;
        this.y0.removeView(v8cVar2);
        this.y0.addView(v8cVarArr[0], this.y0.indexOfChild(v8cVarArr[1]) + 1);
        v8c v8cVar3 = v8cVarArr[0];
        this.C0 = v8cVar3;
        v8cVar3.setBackground(v8cVarArr[1].getBackground());
        this.C0.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
        z1(false);
        x1();
        v8cVarArr[1].setVisibility(0);
        v8cVarArr[1].setAlpha(1.0f);
        this.C0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h2 = ofFloat;
        ofFloat.addUpdateListener(new wf0(this, (byte) 14));
        this.h2.addListener(new k8c(this, (byte) 0));
        this.h2.setInterpolator(i83.f);
        this.h2.setDuration(300L);
        this.h2.start();
        this.C0.getImageReceiver().v1 = (short) 300;
        this.C0.getImageReceiver().Y(qy5.b(tL_wallPaper.document), this.L1, null, null, null, tL_wallPaper.document.size, "jpg", tL_wallPaper, 1);
        this.C0.f();
        this.b1 = tL_wallPaper;
        this.J1 = this.O0[2].w;
        w1();
    }

    public final void n1(int i, int i2, boolean z) {
        rt7 rt7Var;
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
                ogd[] ogdVarArr = this.O0;
                if (i3 >= ogdVarArr.length) {
                    break;
                }
                ogd ogdVar = ogdVarArr[i3];
                if (ogdVar != null) {
                    ogdVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.h1 != 0) {
            if (this.Y0 != null && j6c.I.o()) {
                this.Y0.setTwoSided(true);
            }
            Drawable background = this.C0.getBackground();
            if (background instanceof rt7) {
                rt7Var = (rt7) background;
            } else {
                rt7Var = new rt7();
                rt7Var.t(this.C0);
                if (this.I1) {
                    rt7Var.p(false);
                }
            }
            rt7 rt7Var2 = rt7Var;
            rt7Var2.q(true, this.e1, this.g1, this.h1, this.i1);
            this.C0.setBackground(rt7Var2);
            this.o1 = rt7.g(this.e1, this.g1, this.h1, this.i1);
            this.p1 = 754974720;
        } else if (this.g1 != 0) {
            this.C0.setBackground(new GradientDrawable(sf0.c(this.m1), new int[]{this.e1, this.g1}));
            int W0 = cm.W0(cm.x0(this.e1, this.g1), false);
            this.p1 = W0;
            this.o1 = W0;
        } else {
            this.C0.setBackgroundColor(this.e1);
            int W02 = cm.W0(this.e1, false);
            this.p1 = W02;
            this.o1 = W02;
        }
        int i4 = j6c.Wc;
        boolean d1 = j6c.d1(i4);
        g8c g8cVar = this.a;
        if (!d1 || (this.C0.getBackground() instanceof rt7)) {
            g8cVar.l(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        } else if (j6c.q0() instanceof rt7) {
            getThemedColor(i4);
            g8cVar.l(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        }
        ImageView imageView = this.K0;
        if (imageView != null) {
            m7c.s(imageView, j6c.Tc, g8cVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.L0;
        if (imageView2 != null) {
            m7c.s(imageView2, j6c.Tc, g8cVar, PorterDuff.Mode.MULTIPLY);
        }
        v8c v8cVar = this.C0;
        if (v8cVar != null) {
            v8cVar.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
            this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
            this.C0.invalidate();
            if (j6c.I.o() && (this.C0.getBackground() instanceof rt7)) {
                a11 a11Var = this.Y0;
                if (a11Var != null) {
                    a11Var.setTwoSided(true);
                }
                if (this.q1 < 0.0f) {
                    this.C0.getImageReceiver().V(((rt7) this.C0.getBackground()).h);
                }
            } else {
                this.C0.getImageReceiver().V(null);
                a11 a11Var2 = this.Y0;
                if (a11Var2 != null) {
                    a11Var2.setTwoSided(false);
                }
            }
            a11 a11Var3 = this.Y0;
            if (a11Var3 != null) {
                a11Var3.setProgress(this.q1);
            }
        }
        a8c a8cVar = this.z0;
        if (a8cVar != null) {
            a8cVar.m1();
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
        Drawable q0;
        v8c v8cVar;
        ImageView imageView;
        ImageView imageView2;
        ColorDrawable colorDrawable;
        rt7 rt7Var;
        h6c h6cVar = this.w;
        byte b = 0;
        byte b2 = this.b;
        if (b2 == 0 && h6cVar == null) {
            this.C0.setBackground(j6c.p0());
        } else {
            if (b2 == 2) {
                Object obj = this.G1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
                    TLRPC.PhotoSize x = z ? kj4.x(tL_wallPaper.document.thumbs, 100, false, null, false) : null;
                    BitmapDrawable bitmapDrawable = x instanceof TLRPC.TL_photoStrippedSize ? new BitmapDrawable(py5.B("b", x.bytes)) : null;
                    v8c v8cVar2 = this.C0;
                    v8cVar2.a.Y(qy5.b(tL_wallPaper.document), this.L1, qy5.c(x, tL_wallPaper.document), "100_100_b", bitmapDrawable, tL_wallPaper.document.size, "jpg", tL_wallPaper, 1);
                    v8cVar2.f();
                } else if (obj instanceof lhd) {
                    lhd lhdVar = (lhd) obj;
                    int i4 = lhdVar.f;
                    int i5 = lhdVar.e;
                    int i6 = lhdVar.d;
                    int i7 = lhdVar.c;
                    int i8 = lhdVar.b;
                    this.m1 = i4;
                    n1(i8, 0, false);
                    if (i7 != 0) {
                        n1(i7, 1, false);
                    }
                    n1(i6, 2, false);
                    n1(i5, 3, false);
                    TLRPC.TL_wallPaper tL_wallPaper2 = this.b1;
                    if (tL_wallPaper2 != null) {
                        v8c v8cVar3 = this.C0;
                        qy5 b3 = qy5.b(tL_wallPaper2.document);
                        String str = this.L1;
                        TLRPC.TL_wallPaper tL_wallPaper3 = this.b1;
                        v8cVar3.h(1, tL_wallPaper3.document.size, b3, null, tL_wallPaper3, str, null, "jpg");
                    } else if ("d".equals(lhdVar.a)) {
                        Point point = cm.q;
                        this.C0.setImageBitmap(pyb.d(R.raw.default_pattern, Math.min(point.x, point.y), Math.max(point.x, point.y), Build.VERSION.SDK_INT >= 29 ? 1459617792 : rt7.g(i8, i7, i6, i5)));
                    }
                } else if (obj instanceof mhd) {
                    Bitmap bitmap = this.H1;
                    if (bitmap != null) {
                        this.C0.setImageBitmap(bitmap);
                    } else {
                        mhd mhdVar = (mhd) obj;
                        File file = mhdVar.e;
                        if (file != null) {
                            this.C0.p(file.getAbsolutePath(), this.L1, null);
                        } else {
                            File file2 = mhdVar.d;
                            if (file2 != null) {
                                this.C0.p(file2.getAbsolutePath(), this.L1, null);
                            } else if ("t".equals(mhdVar.a)) {
                                this.C0.setImageDrawable(j6c.X0(false));
                            } else {
                                int i9 = mhdVar.b;
                                if (i9 != 0) {
                                    this.C0.setImageResource(i9);
                                }
                            }
                        }
                    }
                } else if (obj instanceof t07) {
                    t07 t07Var = (t07) obj;
                    TLRPC.Photo photo = t07Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize x2 = kj4.x(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize x3 = kj4.x(t07Var.K.sizes, this.M1, true, null, false);
                        TLRPC.PhotoSize photoSize = x3 != x2 ? x3 : null;
                        this.C0.h(1, photoSize != null ? photoSize.size : 0, qy5.i(photoSize, t07Var.K), qy5.i(x2, t07Var.K), t07Var, this.L1, "100_100_b", "jpg");
                    } else {
                        v8c v8cVar4 = this.C0;
                        String str2 = t07Var.C;
                        String str3 = this.L1;
                        String str4 = t07Var.D;
                        v8cVar4.getClass();
                        v8cVar4.l(qy5.g(str2), str3, qy5.g(str4), "100_100_b", null, null, 0, null);
                    }
                }
            } else if (h6cVar == null) {
                this.C0.setBackground(j6c.p0());
            } else {
                of0 of0Var = this.z1;
                if (of0Var != null) {
                    of0Var.dispose();
                    this.z1 = null;
                }
                int B0 = j6c.B0(j6c.ye);
                int i10 = (int) h6cVar.j;
                int i11 = i10 != 0 ? i10 : B0;
                int B02 = j6c.B0(j6c.ze);
                long j = h6cVar.k;
                int i12 = (int) j;
                if (i12 != 0) {
                    B02 = i12;
                } else if (j != 0) {
                    B02 = 0;
                }
                int B03 = j6c.B0(j6c.Ae);
                long j2 = h6cVar.l;
                int i13 = (int) j2;
                if (i13 != 0) {
                    B03 = i13;
                } else if (j2 != 0) {
                    B03 = 0;
                }
                int B04 = j6c.B0(j6c.Be);
                long j3 = h6cVar.m;
                int i14 = (int) j3;
                if (i14 != 0) {
                    B04 = i14;
                } else if (j3 != 0) {
                    i = 0;
                    if (!TextUtils.isEmpty(h6cVar.o) || j6c.b1()) {
                        i2 = B02;
                        i3 = B03;
                        q0 = j6c.q0();
                        if (q0 != null) {
                            if (q0 instanceof rt7) {
                                ((rt7) q0).t(this.C0);
                            }
                            this.C0.setBackground(q0);
                        }
                    } else {
                        if (B03 != 0) {
                            Drawable background = this.C0.getBackground();
                            if (background instanceof rt7) {
                                rt7Var = (rt7) background;
                            } else {
                                rt7Var = new rt7();
                                rt7Var.t(this.C0);
                                if (this.I1) {
                                    rt7Var.p(false);
                                }
                            }
                            rt7 rt7Var2 = rt7Var;
                            i2 = B02;
                            i3 = B03;
                            rt7Var2.q(true, i11, i2, i3, i);
                            colorDrawable = rt7Var2;
                        } else {
                            i2 = B02;
                            i3 = B03;
                            if (i2 != 0) {
                                sf0 sf0Var = new sf0(sf0.c(h6cVar.n), new int[]{i11, i2});
                                this.z1 = sf0Var.f(sud.g0(3), new o8c(this, b), 100L);
                                colorDrawable = sf0Var;
                            } else {
                                colorDrawable = new ColorDrawable(i11);
                            }
                        }
                        this.C0.setBackground(colorDrawable);
                        TLRPC.TL_wallPaper tL_wallPaper4 = this.b1;
                        if (tL_wallPaper4 != null) {
                            v8c v8cVar5 = this.C0;
                            qy5 b4 = qy5.b(tL_wallPaper4.document);
                            String str5 = this.L1;
                            TLRPC.TL_wallPaper tL_wallPaper5 = this.b1;
                            v8cVar5.h(1, tL_wallPaper5.document.size, b4, null, tL_wallPaper5, str5, null, "jpg");
                        }
                    }
                    if (i2 != 0) {
                        int W0 = cm.W0(i11, false);
                        this.p1 = W0;
                        this.o1 = W0;
                    } else if (i3 != 0) {
                        this.o1 = rt7.g(i11, i2, i3, i);
                        this.p1 = 754974720;
                    } else {
                        int W02 = cm.W0(cm.x0(i11, i2), false);
                        this.p1 = W02;
                        this.o1 = W02;
                    }
                    v8cVar = this.C0;
                    if (v8cVar != null) {
                        v8cVar.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
                        this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
                        this.C0.invalidate();
                        if (j6c.I.o() && (this.C0.getBackground() instanceof rt7)) {
                            a11 a11Var = this.Y0;
                            if (a11Var != null) {
                                a11Var.setTwoSided(true);
                            }
                            if (this.q1 < 0.0f) {
                                this.C0.getImageReceiver().V(((rt7) this.C0.getBackground()).h);
                            }
                        } else {
                            this.C0.getImageReceiver().V(null);
                            a11 a11Var2 = this.Y0;
                            if (a11Var2 != null) {
                                a11Var2.setTwoSided(false);
                            }
                        }
                        a11 a11Var3 = this.Y0;
                        if (a11Var3 != null) {
                            a11Var3.setProgress(this.q1);
                        }
                    }
                    if (this.O0 != null) {
                        int i15 = 0;
                        while (true) {
                            ogd[] ogdVarArr = this.O0;
                            if (i15 >= ogdVarArr.length) {
                                break;
                            }
                            ogdVarArr[i15].b(0, i11);
                            this.O0[i15].b(1, i2);
                            this.O0[i15].b(2, i3);
                            this.O0[i15].b(3, i);
                            i15++;
                        }
                    }
                    imageView = this.K0;
                    g8c g8cVar = this.a;
                    if (imageView != null) {
                        m7c.s(imageView, j6c.Tc, g8cVar, PorterDuff.Mode.MULTIPLY);
                    }
                    imageView2 = this.L0;
                    if (imageView2 != null) {
                        m7c.s(imageView2, j6c.Tc, g8cVar, PorterDuff.Mode.MULTIPLY);
                    }
                    f1();
                }
                i = B04;
                if (TextUtils.isEmpty(h6cVar.o)) {
                }
                i2 = B02;
                i3 = B03;
                q0 = j6c.q0();
                if (q0 != null) {
                }
                if (i2 != 0) {
                }
                v8cVar = this.C0;
                if (v8cVar != null) {
                }
                if (this.O0 != null) {
                }
                imageView = this.K0;
                g8c g8cVar2 = this.a;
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
        aw5 aw5Var = this.parentLayout;
        if (aw5Var == null || aw5Var.getBottomSheet() == null) {
            return;
        }
        this.parentLayout.getBottomSheet().E(getThemedColor(j6c.b5));
        if (this.b != 2 || this.O1 == 0) {
            return;
        }
        this.parentLayout.getBottomSheet().s0(-16777216);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        v18.f(this.currentAccount).b(this, v18.s3);
        v18.e().b(this, v18.n4);
        v18.e().b(this, v18.o4);
        getNotificationCenter().b(this, v18.z5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            v18.e().b(this, v18.E4);
        }
        if (b == 2 || b == 1) {
            j6c.N = true;
        }
        if (b == 0 && this.w == null) {
            this.J1 = j6c.f0;
        } else {
            Point point = cm.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / cm.p));
            sb.append("_");
            this.L1 = cyb.h(sb, (int) (max / cm.p), "_f");
            this.M1 = Math.max(point.x, point.y);
            v18.e().b(this, v18.k4);
            v18.e().b(this, v18.j4);
            this.y1 = bw3.q(this.currentAccount).k();
            if (this.Z0 == null) {
                this.Z0 = new ArrayList();
                sr7.a0(this.currentAccount).o0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        v18.f(this.currentAccount).n(this, v18.s3);
        v18.e().n(this, v18.n4);
        v18.e().n(this, v18.o4);
        getNotificationCenter().n(this, v18.z5);
        i8c i8cVar = this.p0;
        if (i8cVar != null && this.V != null) {
            i8cVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.V);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.u1 == null) {
            cm.f3(new f5b((byte) 10));
        }
        int i = v18.E4;
        if (b == 2) {
            Bitmap bitmap = this.B1;
            if (bitmap != null) {
                bitmap.recycle();
                this.B1 = null;
            }
            this.a.l(null, null, null);
            v18.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            v18.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            v18.e().n(this, v18.k4);
            v18.e().n(this, v18.j4);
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
        j6c.b = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        w92 w92Var = this.t0;
        if (w92Var != null) {
            w92Var.f();
        }
        b9c b9cVar = this.A0;
        if (b9cVar != null) {
            b9cVar.f();
        }
        if (this.J1) {
            this.A1.b(true);
        }
        j6c.b = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a1();
            try {
                z2d z2dVar = this.o0;
                if (z2dVar != null) {
                    cm.z3(z2dVar, getThemedColor(j6c.m8));
                }
                a11 a11Var = this.Y0;
                if (a11Var != null) {
                    a11Var.setOuterColor(getThemedColor(j6c.Ej));
                    this.Y0.invalidate();
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (z || this.b != 2) {
            return;
        }
        this.a.l(null, null, null);
        v18.e().k(v18.E4, new Object[0]);
    }

    public final void p1(long j) {
        this.O1 = j;
        this.P1 = j == 0 || j == getUserConfig().e();
    }

    public final void q1(hn1 hn1Var) {
        float f;
        if (this.C0 == null) {
            return;
        }
        upa upaVar = this.a.c.a[0];
        Bitmap bitmap = upaVar.g;
        if (bitmap == null || upaVar.h != null) {
            f = this.c2 + 0.0f;
        } else {
            float width = bitmap.getWidth();
            f = ((this.C0.getMeasuredWidth() - (Math.max(this.C0.getMeasuredWidth() / width, this.C0.getMeasuredHeight() / bitmap.getHeight()) * width)) / 2.0f) + this.c2 + 0.0f;
        }
        hn1Var.f0(hn1Var.getY() - ((-this.C0.N) + 0.0f), f, this.R1 ? this.s1 * this.t1 : 0.0f, this.C0.getMeasuredHeight());
    }

    public final void r1() {
        if (this.y0 == null || this.P0 == null || this.w.g == 0) {
            return;
        }
        SharedPreferences e1 = ep7.e1();
        if (e1.getBoolean("bganimationhint", false)) {
            return;
        }
        if (this.F0 == null) {
            qr5 qr5Var = new qr5(getParentActivity(), 8);
            this.F0 = qr5Var;
            qr5Var.setShowingDuration(5000L);
            this.F0.setAlpha(0.0f);
            this.F0.setVisibility(4);
            this.F0.setText(on6.M0(2131753737, null));
            this.F0.setExtraTranslationY(cm.M(6.0f));
            this.p0.addView(this.F0, zdf.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        cm.g3(new hob(this, e1, (byte) 20), 500L);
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
                    this.W0.g1(indexOf, (this.U0.getMeasuredWidth() - cm.M(124.0f)) / 2);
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
            a11 a11Var = this.Y0;
            if (!a11Var.Q) {
                float f = this.q1;
                if (f < 0.0f) {
                    float f2 = -f;
                    this.q1 = f2;
                    a11Var.setProgress(f2);
                }
            }
        }
        FrameLayout[] frameLayoutArr = this.Q0;
        if (!z2) {
            char c = i == 0 ? (char) 1 : (char) 0;
            if (z) {
                frameLayoutArr[i].setVisibility(0);
                if (b == 1) {
                    this.z0.setTranslationY(i == 1 ? -cm.M(21.0f) : 0.0f);
                    this.O0[2].setAlpha(z3 ? 1.0f : 0.0f);
                    this.O0[0].setAlpha(z3 ? 0.0f : 1.0f);
                    if (i == 1) {
                        frameLayoutArr[i].setAlpha(1.0f);
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        frameLayoutArr[c].setAlpha(0.0f);
                    }
                    cm.w1(this.a0.I[1]);
                } else if (b == 2) {
                    this.z0.setTranslationY(cm.M((this.F1 == null ? 0 : 58) + 72) + (-cm.M(i == 0 ? 343.0f : 316.0f)) + (e1() ? cm.n : 0));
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
                    cm.w1(this.a0.I[1]);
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
                arrayList2.add(ObjectAnimator.ofFloat(this.z0, (Property<a8c, Float>) View.TRANSLATION_Y, i == 1 ? -cm.M(21.0f) : 0.0f));
                ogd ogdVar = this.O0[2];
                Property property = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(ogdVar, (Property<ogd, Float>) property, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.O0[0], (Property<ogd, Float>) property, z3 ? 0.0f : 1.0f));
                if (i == 1) {
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property, 0.0f, 1.0f));
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i5], (Property<FrameLayout, Float>) property, 0.0f));
                }
                cm.w1(this.a0.I[1]);
            } else if (b == 2) {
                a8c a8cVar = this.z0;
                Property property2 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(a8cVar, (Property<a8c, Float>) property2, cm.M((this.F1 == null ? 0 : 58) + 72) + (-frameLayoutArr[i].getMeasuredHeight()) + (e1() ? cm.n : 0)));
                ogd ogdVar2 = this.O0[2];
                Property property3 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(ogdVar2, (Property<ogd, Float>) property3, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.O0[0], (Property<ogd, Float>) property3, z3 ? 0.0f : 1.0f));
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
                cm.w1(this.a0.I[1]);
            }
        } else {
            a8c a8cVar2 = this.z0;
            Property property4 = View.TRANSLATION_Y;
            arrayList2.add(ObjectAnimator.ofFloat(a8cVar2, (Property<a8c, Float>) property4, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property4, r6.getMeasuredHeight()));
            ogd ogdVar3 = this.O0[0];
            Property property5 = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(ogdVar3, (Property<ogd, Float>) property5, 1.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.O0[2], (Property<ogd, Float>) property5, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.C0, (Property<v8c, Float>) property5, 1.0f));
        }
        this.w1.playTogether(arrayList2);
        this.w1.addListener(new n8c(this, z, i5, i, z3));
        this.w1.setInterpolator(i83.g);
        this.w1.setDuration(200L);
        this.w1.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(f6c f6cVar) {
        this.a.a = f6cVar;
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
        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cm.n;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        mj1 mj1Var = new mj1(this, getParentActivity(), canvas, (this.T1.getMeasuredWidth() / 2.0f) + f, (this.T1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 2);
        this.m2 = mj1Var;
        mj1Var.setOnTouchListener(new a72((byte) 24));
        this.n2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o2 = ofFloat;
        ofFloat.addUpdateListener(new nj1(this, (byte) 3));
        this.o2.addListener(new k8c(this, (byte) 4));
        this.o2.setDuration(400L);
        this.o2.setInterpolator(ry3.e);
        this.o2.start();
        frameLayout.addView(this.m2, new ViewGroup.LayoutParams(-1, -1));
        cm.f3(new s7c(this, (byte) 2));
    }

    public final void u1(boolean z) {
        long j = this.O1;
        if (j > 0) {
            this.E1.c(on6.M0(2131754197, null));
            return;
        }
        if (j >= 0) {
            this.E1.c(on6.M0(2131754199, null));
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.O1));
        w8c w8cVar = this.E1;
        byte b = 1;
        if (M0 == null) {
            w8cVar.c(on6.a0(null, null, 2131754198, on6.M0(2131754900, null).toLowerCase()));
            return;
        }
        w8cVar.c(on6.a0(null, null, 2131754198, M0.title));
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.a2;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < b1()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
            mq2 mq2Var = this.v1;
            if (mq2Var == null) {
                mq2Var = new mq2(R.drawable.mini_switch_lock, 0);
                this.v1 = mq2Var;
                mq2Var.n = 1;
            }
            spannableStringBuilder.setSpan(mq2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) on6.G(b1(), "ReactionLevelRequiredBtn", new Object[0]));
            this.E1.b(spannableStringBuilder, z);
            return;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.a2;
        if (tL_premium_boostsStatus2 != null) {
            this.E1.b(null, z);
            return;
        }
        if (this.O1 >= 0 || this.Y1 || this.Z1 || tL_premium_boostsStatus2 != null) {
            return;
        }
        this.Y1 = true;
        getMessagesController().G0().a(this.O1, new v7c(this, b));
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
            String s = kj4.s(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(s)) {
                return;
            }
            kj4.H(this.currentAccount);
            File L = kj4.L(tL_wallPaper.document, null, true, true);
            j = tL_wallPaper.document.size;
            str = s;
            file = L;
        } else {
            if (!(obj instanceof t07)) {
                return;
            }
            t07 t07Var = (t07) obj;
            TLRPC.Photo photo = t07Var.K;
            if (photo != null) {
                TLRPC.PhotoSize x = kj4.x(photo.sizes, this.M1, true, null, false);
                kj4.H(this.currentAccount);
                file = kj4.L(x, null, true, true);
                str = kj4.s(null, x);
                i = x.size;
            } else {
                file = py5.w(t07Var.C);
                str = file.getName();
                i = t07Var.G;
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
            bw3.q(i2).v(this);
            this.C0.invalidate();
            if (b == 2) {
                if (j == 0 || this.O1 != 0) {
                    this.x0.setSubtitle(null);
                } else {
                    this.x0.setSubtitle(cm.j0(j, false, false));
                }
            }
        } else {
            bw3.q(i2).a(str, null, this);
            if (b == 2 && this.O1 == 0) {
                this.x0.setSubtitle(on6.M0(2131748460, null));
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
        w8c w8cVar = this.E1;
        if (w8cVar != null) {
            w8cVar.setAlpha(exists ? 1.0f : 0.5f);
        }
        w8c w8cVar2 = this.F1;
        if (w8cVar2 != null) {
            w8cVar2.setAlpha(exists ? 1.0f : 0.5f);
        }
    }

    public final void x1() {
        this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
        this.C0.invalidate();
        this.U0.m1();
        if (this.q1 >= 0.0f) {
            this.C0.getImageReceiver().V(null);
        } else {
            if (Build.VERSION.SDK_INT >= 29) {
                this.C0.getImageReceiver().O(null);
            }
            if (this.C0.getBackground() instanceof rt7) {
                this.C0.getImageReceiver().V(((rt7) this.C0.getBackground()).h);
            }
        }
        this.a.l(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        f1();
    }

    public final void y1() {
        byte b = this.b;
        if (b == 1 || b == 2) {
            if (this.b1 == null && (this.G1 instanceof lhd)) {
                this.O0[2].a(false, true);
            }
            this.O0[this.b1 != null ? (char) 2 : (char) 0].setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            ogd ogdVar = this.O0[2];
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(ogdVar, (Property<ogd, Float>) property, this.b1 != null ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.O0[0], (Property<ogd, Float>) property, this.b1 != null ? 0.0f : 1.0f));
            animatorSet.addListener(new l8c(this));
            animatorSet.setInterpolator(i83.g);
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
        int M = (cm.M(9.0f) + layoutParams.width) / 2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.O0[0], (Property<ogd, Float>) View.ALPHA, this.b1 == null ? 0.0f : 1.0f));
        ogd ogdVar2 = this.O0[0];
        Property property2 = View.TRANSLATION_X;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(ogdVar2, (Property<ogd, Float>) property2, this.b1 != null ? 0.0f : M));
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.O0[1], (Property<ogd, Float>) property2, this.b1 == null ? -M : 0.0f));
        animatorSet2.setInterpolator(i83.g);
        animatorSet2.setDuration(200L);
        animatorSet2.addListener(new m8c(this));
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
        e8c e8cVar;
        boolean z2;
        int i3;
        BlendMode blendMode;
        int i4 = Build.VERSION.SDK_INT;
        byte b2 = this.b;
        h6c h6cVar = this.w;
        if (i4 >= 29) {
            if (b2 == 0) {
                i3 = h6cVar != null ? (int) h6cVar.l : getThemedColor(j6c.Ae);
            } else if (b2 == 1) {
                i3 = j6c.B0(j6c.Ae);
                long j = h6cVar.l;
                int i5 = (int) j;
                if (i5 != 0) {
                    i3 = i5;
                }
            } else {
                if (this.G1 instanceof lhd) {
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
                    int B0 = j6c.B0(j6c.ze);
                    long j2 = h6cVar.k;
                    int i6 = (int) j2;
                    if (i6 != 0) {
                        B0 = i6;
                    } else if (j2 != 0) {
                        B0 = 0;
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
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.I0, (Property<e8c, Float>) View.ALPHA, z2 ? 1.0f : 0.0f);
                    c = 4;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.I0, (Property<e8c, Float>) View.SCALE_X, z2 ? 1.0f : 0.0f);
                    f = 1.0f;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.I0, (Property<e8c, Float>) View.SCALE_Y, z2 ? 1.0f : 0.0f);
                    ogd ogdVar = this.O0[0];
                    Property property = View.TRANSLATION_X;
                    b = 3;
                    i2 = 5;
                    i = 0;
                    animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(ogdVar, (Property<ogd, Float>) property, z2 ? cm.M(34.0f) : 0.0f), ObjectAnimator.ofFloat(this.O0[1], (Property<ogd, Float>) property, z2 ? -cm.M(34.0f) : 0.0f), ObjectAnimator.ofFloat(this.O0[2], (Property<ogd, Float>) property, z2 ? cm.M(34.0f) : 0.0f));
                    this.M0.setDuration(180L);
                    this.M0.addListener(new k8c(this, b3));
                    this.M0.setInterpolator(i83.g);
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
                    this.O0[0].setTranslationX(z2 ? cm.M(34.0f) : 0.0f);
                    this.O0[1].setTranslationX(z2 ? -cm.M(34.0f) : 0.0f);
                    this.O0[2].setTranslationX(z2 ? cm.M(34.0f) : 0.0f);
                }
                e8cVar = this.J0;
                if (e8cVar == null) {
                    int i7 = e8cVar.getTag() != null ? 1 : i;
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
                            this.P0[0].setTranslationX(-cm.M(34.0f));
                            this.P0[1].setTranslationX(cm.M(34.0f));
                            return;
                        }
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.N0 = animatorSet4;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.J0, (Property<e8c, Float>) View.ALPHA, f);
                        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.J0, (Property<e8c, Float>) View.SCALE_X, f);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.J0, (Property<e8c, Float>) View.SCALE_Y, f);
                        ogd ogdVar2 = this.P0[0];
                        Property property2 = View.TRANSLATION_X;
                        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(ogdVar2, (Property<ogd, Float>) property2, -cm.M(34.0f));
                        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.P0[1], (Property<ogd, Float>) property2, cm.M(34.0f));
                        Animator[] animatorArr = new Animator[i2];
                        animatorArr[0] = ofFloat4;
                        animatorArr[1] = ofFloat5;
                        animatorArr[2] = ofFloat6;
                        animatorArr[b] = ofFloat7;
                        animatorArr[c] = ofFloat8;
                        animatorSet4.playTogether(animatorArr);
                        this.N0.setDuration(180L);
                        this.N0.addListener(new k8c(this, b));
                        this.N0.setInterpolator(i83.g);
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
        e8cVar = this.J0;
        if (e8cVar == null) {
        }
    }

    @Override // zv3
    public final void i(long j, long j2) {
    }

    @Override // zv3
    public final void n(long j, long j2) {
    }

    public f9c(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new g8c(this);
        this.d = true;
        this.n = 1;
        x5c x5cVar = new x5c(this, 0, false);
        this.W = x5cVar;
        x5c x5cVar2 = new x5c(this, 0, true);
        this.X = x5cVar2;
        x5c x5cVar3 = new x5c(this, 1, false);
        this.Y = x5cVar3;
        x5c x5cVar4 = new x5c(this, 1, true);
        this.Z = x5cVar4;
        this.c0 = -1;
        this.d0 = new s7c(this, (byte) 0);
        this.B0 = new v8c[2];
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
        this.X1 = new l35(getParentActivity(), new d99((Object) this, (byte) 16));
        this.Y1 = false;
        this.Z1 = false;
        this.b = (byte) 2;
        this.G1 = obj;
        this.H1 = bitmap;
        this.I1 = z;
        if (obj instanceof lhd) {
            lhd lhdVar = (lhd) obj;
            this.J1 = lhdVar.i;
            TLRPC.TL_wallPaper tL_wallPaper = lhdVar.g;
            this.b1 = tL_wallPaper;
            if (tL_wallPaper != null) {
                float f = lhdVar.h;
                this.q1 = f;
                if (f < 0.0f && !j6c.I.o()) {
                    this.q1 *= -1.0f;
                }
            }
        }
        x5cVar.v = true;
        x5cVar3.v = true;
        x5cVar2.v = true;
        x5cVar4.v = true;
    }

    public f9c(i6c i6cVar) {
        this(i6cVar, false, 0, false, false);
    }
}
