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
import org.telegram.ui.Components.q;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class hbc extends e implements gx3, f38 {
    public dbc A0;
    public qjd A1;
    public final xac[] B0;
    public Bitmap B1;
    public xac C0;
    public Bitmap C1;
    public FrameLayout D0;
    public float D1;
    public FrameLayout E0;
    public yac E1;
    public xs5 F0;
    public yac F1;
    public AnimatorSet G0;
    public Object G1;
    public final int H;
    public eac H0;
    public Bitmap H1;
    public final int I;
    public gac I0;
    public boolean I1;
    public final int J;
    public gac J0;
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
    public gbc N1;
    public final long O;
    public djd[] O0;
    public long O1;
    public final long P;
    public djd[] P0;
    public boolean P1;
    public final long Q;
    public final FrameLayout[] Q0;
    public boolean Q1;
    public final float R;
    public final TextView[] R0;
    public boolean R1;
    public final String S;
    public final TextView[] S0;
    public vj9 S1;
    public final int T;
    public final FrameLayout[] T0;
    public t7 T1;
    public long U;
    public b9c U0;
    public ValueAnimator U1;
    public qg5 V;
    public fbc V0;
    public hq8 V1;
    public final z7c W;
    public di6 W0;
    public fac W1;
    public final z7c X;
    public xr5 X0;
    public final p45 X1;
    public final z7c Y;
    public a21 Y0;
    public boolean Y1;
    public final z7c Z;
    public ArrayList Z0;
    public boolean Z1;
    public final iac a;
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
    public c92 e;
    public boolean e0;
    public int e1;
    public float e2;
    public t7 f;
    public eb1 f0;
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
    public final k8c j0;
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
    public kk1 m2;
    public int n;
    public ArrayList n0;
    public int n1;
    public float n2;
    public j5d o0;
    public int o1;
    public ValueAnimator o2;
    public kac p0;
    public int p1;
    public UndoView q0;
    public float q1;
    public Drawable r;
    public FrameLayout r0;
    public float r1;
    public int s;
    public uo9 s0;
    public float s1;
    public ta2 t0;
    public float t1;
    public wy4 u0;
    public zac u1;
    public fi7 v0;
    public pr2 v1;
    public final j8c w;
    public boolean w0;
    public AnimatorSet w1;
    public boolean x;
    public a x0;
    public final PorterDuff.Mode x1;
    public final int y;
    public m7 y0;
    public int y1;
    public cac z0;
    public og0 z1;

    /* JADX WARN: Multi-variable type inference failed */
    public hbc(k8c k8cVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        j8c i2;
        this.a = new iac(this);
        this.d = true;
        this.n = 1;
        z7c z7cVar = new z7c(this, 0, false);
        this.W = z7cVar;
        z7c z7cVar2 = new z7c(this, 0, true);
        this.X = z7cVar2;
        z7c z7cVar3 = new z7c(this, 1, false);
        this.Y = z7cVar3;
        z7c z7cVar4 = new z7c(this, 1, true);
        this.Z = z7cVar4;
        this.c0 = -1;
        this.d0 = new t9c(this, (byte) 0);
        this.B0 = new xac[2];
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
        this.X1 = new p45(getParentActivity(), new r39((Object) this, (byte) 20));
        this.Y1 = false;
        this.Z1 = false;
        this.b = i;
        this.k0 = z3;
        this.j0 = k8cVar;
        this.m0 = z;
        this.l0 = z2;
        if (i == 1) {
            i2 = k8cVar.i(!z2);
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
            i2 = k8cVar.i(false);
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
            l8c.M = l8c.B0();
            l8c.O = true;
            l8c.P = true;
            l8c.q(k8cVar, false, false);
        }
        j38.e().k(j38.D4, new Object[0]);
        z7cVar.v = true;
        z7cVar3.v = true;
        z7cVar2.v = true;
        z7cVar4.v = true;
    }

    public final void A1() {
        int childCount = this.U0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.U0.getChildAt(i);
            if (childAt instanceof ni8) {
                ((ni8) childAt).w(true);
            }
        }
    }

    @Override // gx3
    public final void G(boolean z) {
        w1();
    }

    @Override // gx3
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
        xac xacVar = this.C0;
        byte b = 1;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(xacVar, (Property<xac, Float>) View.SCALE_X, this.D1), ObjectAnimator.ofFloat(this.C0, (Property<xac, Float>) View.SCALE_Y, this.D1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(xacVar, (Property<xac, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.C0, (Property<xac, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.C0, (Property<xac, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.C0, (Property<xac, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.G0.setInterpolator(m93.g);
        this.G0.addListener(new mac(this, b));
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
        TLRPC.UserFull b2;
        byte b = 2;
        if (this.O1 < 0) {
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.a2;
            if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < b1()) {
                getMessagesController().H0().b(this.O1, this.a2, new w9c(this, b));
                return;
            } else if (this.a2 == null) {
                return;
            }
        }
        if (!getUserConfig().p() && z) {
            showDialog(new z19((e) this, 22, true));
            return;
        }
        k8c k8cVar = l8c.I;
        String h = k8cVar.h(null, this.K1);
        int i8 = 0;
        String h2 = this.K1 ? k8cVar.h(null, false) : h;
        File e = ejd.e(h);
        Object obj3 = this.G1;
        if (obj3 instanceof TLRPC.TL_wallPaper) {
            Bitmap bitmap = this.C1;
            if (bitmap != null) {
                try {
                    ejd.c(bitmap, Bitmap.CompressFormat.JPEG, e);
                } catch (Exception e2) {
                    tk4.g(e2, true);
                }
            } else {
                ImageReceiver imageReceiver = this.C0.getImageReceiver();
                if (imageReceiver.D() || imageReceiver.q0 != null) {
                    try {
                        ejd.c(imageReceiver.m(), Bitmap.CompressFormat.JPEG, e);
                    } catch (Exception e3) {
                        tk4.g(e3, true);
                    }
                }
                z2 = false;
                if (!z2) {
                    TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) this.G1;
                    ok4.I(this.currentAccount);
                    try {
                        z2 = ejd.a(ok4.M(tL_wallPaper3.document, null, true, true), e);
                    } catch (Exception e4) {
                        tk4.g(e4, true);
                        z2 = false;
                    }
                }
                j = 0;
            }
            z2 = true;
            if (!z2) {
            }
            j = 0;
        } else if (obj3 instanceof zjd) {
            TLRPC.TL_wallPaper tL_wallPaper4 = this.b1;
            if (tL_wallPaper4 == null || tL_wallPaper4.document == null) {
                j = 0;
            } else {
                try {
                    ok4.I(this.currentAccount);
                    j = 0;
                    try {
                        mjd.e(av5.c(kjd.b(this.b1)), new yrb(ok4.M(this.b1.document, null, true, true), (byte) 4));
                    } catch (Throwable th) {
                        th = th;
                        tk4.g(th, true);
                        z2 = true;
                        z3 = false;
                        i = 4;
                        if (this.K1) {
                        }
                        obj = this.G1;
                        int i9 = 45;
                        if (obj instanceof TLRPC.TL_wallPaper) {
                        }
                        g8c g8cVar = new g8c();
                        g8cVar.a = h2;
                        g8cVar.b = h;
                        g8cVar.c = str;
                        g8cVar.i = this.K1;
                        g8cVar.j = this.J1;
                        g8cVar.d = i8;
                        g8cVar.e = i4;
                        g8cVar.f = i3;
                        g8cVar.g = i5;
                        g8cVar.h = i2;
                        if (this.R1) {
                        }
                        g8cVar.k = this.q1;
                        obj2 = this.G1;
                        if (obj2 instanceof zjd) {
                        }
                        j2 = this.O1;
                        g8cVar.n = j2;
                        if (j2 != j) {
                        }
                        g8cVar.o = z;
                        pq7.v1(this.currentAccount).Q4(file2, g8cVar, str == null && this.O1 == j, 0L);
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
            if (obj3 instanceof akd) {
                akd akdVar = (akd) obj3;
                if (akdVar.b != 0 || "t".equals(akdVar.a)) {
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
                            File file3 = akdVar.e;
                            file = file3 != null ? file3 : akdVar.d;
                        } else {
                            Bitmap createBitmap = Bitmap.createBitmap((int) this.e2, this.H1.getHeight(), Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(createBitmap);
                            i = 4;
                            canvas.translate(-((this.c2 / this.b2) * (this.H1.getWidth() - createBitmap.getWidth())), 0.0f);
                            canvas.drawBitmap(this.H1, 0.0f, 0.0f, (Paint) null);
                            File file4 = new File(ok4.B(4), Utilities.b.nextInt() + ".jpg");
                            akdVar.d = file4;
                            ejd.c(createBitmap, Bitmap.CompressFormat.JPEG, file4);
                            createBitmap.recycle();
                            file = akdVar.d;
                        }
                        z3 = file.equals(e);
                        if (z3) {
                            z2 = true;
                        } else {
                            try {
                                z2 = ejd.a(file, e);
                            } catch (Exception e6) {
                                e = e6;
                                tk4.g(e, true);
                                z2 = false;
                                if (this.K1) {
                                }
                                obj = this.G1;
                                int i92 = 45;
                                if (obj instanceof TLRPC.TL_wallPaper) {
                                }
                                g8c g8cVar2 = new g8c();
                                g8cVar2.a = h2;
                                g8cVar2.b = h;
                                g8cVar2.c = str;
                                g8cVar2.i = this.K1;
                                g8cVar2.j = this.J1;
                                g8cVar2.d = i8;
                                g8cVar2.e = i4;
                                g8cVar2.f = i3;
                                g8cVar2.g = i5;
                                g8cVar2.h = i2;
                                if (this.R1) {
                                }
                                g8cVar2.k = this.q1;
                                obj2 = this.G1;
                                if (obj2 instanceof zjd) {
                                }
                                j2 = this.O1;
                                g8cVar2.n = j2;
                                if (j2 != j) {
                                }
                                g8cVar2.o = z;
                                pq7.v1(this.currentAccount).Q4(file2, g8cVar2, str == null && this.O1 == j, 0L);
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
                        tk4.g(e, true);
                        z2 = false;
                        if (this.K1) {
                        }
                        obj = this.G1;
                        int i922 = 45;
                        if (obj instanceof TLRPC.TL_wallPaper) {
                        }
                        g8c g8cVar22 = new g8c();
                        g8cVar22.a = h2;
                        g8cVar22.b = h;
                        g8cVar22.c = str;
                        g8cVar22.i = this.K1;
                        g8cVar22.j = this.J1;
                        g8cVar22.d = i8;
                        g8cVar22.e = i4;
                        g8cVar22.f = i3;
                        g8cVar22.g = i5;
                        g8cVar22.h = i2;
                        if (this.R1) {
                        }
                        g8cVar22.k = this.q1;
                        obj2 = this.G1;
                        if (obj2 instanceof zjd) {
                        }
                        j2 = this.O1;
                        g8cVar22.n = j2;
                        if (j2 != j) {
                        }
                        g8cVar22.o = z;
                        pq7.v1(this.currentAccount).Q4(file2, g8cVar22, str == null && this.O1 == j, 0L);
                        if (z5) {
                        }
                        z7 = z6;
                        if (z7) {
                        }
                    }
                }
            } else {
                i = 4;
                if (obj3 instanceof e27) {
                    e27 e27Var = (e27) obj3;
                    TLRPC.Photo photo = e27Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize y = ok4.y(photo.sizes, this.M1, true, null, false);
                        ok4.I(this.currentAccount);
                        w = ok4.M(y, null, true, true);
                    } else {
                        w = wz5.w(e27Var.C);
                    }
                    try {
                        z2 = ejd.a(w, e);
                    } catch (Exception e8) {
                        tk4.g(e8, true);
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
                    ejd.c(this.B1, Bitmap.CompressFormat.JPEG, ejd.e(h2));
                    z2 = true;
                } catch (Throwable th3) {
                    tk4.g(th3, true);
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
            } else if (obj instanceof zjd) {
                if ("d".equals(((zjd) obj).a)) {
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
                if (obj instanceof akd) {
                    akd akdVar2 = (akd) obj;
                    String str5 = akdVar2.a;
                    z4 = z3;
                    file2 = akdVar2.d;
                    str = str5;
                    i2 = 45;
                    tL_wallPaper = null;
                } else {
                    if (obj instanceof e27) {
                        e27 e27Var2 = (e27) obj;
                        TLRPC.Photo photo2 = e27Var2.K;
                        if (photo2 != null) {
                            tL_wallPaper2 = null;
                            TLRPC.PhotoSize y2 = ok4.y(photo2.sizes, this.M1, true, null, false);
                            ok4.I(this.currentAccount);
                            w2 = ok4.M(y2, null, true, true);
                        } else {
                            tL_wallPaper2 = null;
                            w2 = wz5.w(e27Var2.C);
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
            g8c g8cVar222 = new g8c();
            g8cVar222.a = h2;
            g8cVar222.b = h;
            g8cVar222.c = str;
            g8cVar222.i = this.K1;
            g8cVar222.j = this.J1;
            g8cVar222.d = i8;
            g8cVar222.e = i4;
            g8cVar222.f = i3;
            g8cVar222.g = i5;
            g8cVar222.h = i2;
            if (this.R1) {
                float f3 = this.s1;
                if (f3 >= f) {
                    g8cVar222.k = f3;
                    obj2 = this.G1;
                    if (obj2 instanceof zjd) {
                        zjd zjdVar = (zjd) obj2;
                        String str6 = ("c".equals(str) || "t".equals(str) || "d".equals(str)) ? null : str;
                        float f4 = zjdVar.h;
                        if (f4 < f && !l8c.I.o()) {
                            f4 *= -1.0f;
                        }
                        if (zjdVar.k != null && zjdVar.b == i8 && zjdVar.c == i4 && zjdVar.d == i3 && zjdVar.e == i5 && TextUtils.equals(zjdVar.a, str6) && zjdVar.f == i2 && (this.b1 == null || Math.abs(f4 - this.q1) < 0.001f)) {
                            TLRPC.WallPaper wallPaper = zjdVar.k;
                            g8cVar222.l = wallPaper.id;
                            g8cVar222.m = wallPaper.access_hash;
                        }
                    }
                    j2 = this.O1;
                    g8cVar222.n = j2;
                    if (j2 != j && (b2 = getMessagesController().b2(this.O1)) != null) {
                        g8cVar222.t = b2.wallpaper;
                    }
                    g8cVar222.o = z;
                    pq7.v1(this.currentAccount).Q4(file2, g8cVar222, str == null && this.O1 == j, 0L);
                    if (z5) {
                        z6 = true;
                    } else {
                        if (this.O1 != j) {
                            if (file2 == null || getMessagesController().P2 != g8cVar222) {
                                z8 = false;
                                oj2.e(this.currentAccount).s(this.O1, null, g8cVar222, this.v0, new wd((byte) 10));
                            } else {
                                tL_wallPaper = new TLRPC.TL_wallPaper();
                                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                                tL_wallPaper.settings = tL_wallPaperSettings;
                                tL_wallPaperSettings.intensity = (int) (g8cVar222.k * 100.0f);
                                tL_wallPaperSettings.blur = g8cVar222.i;
                                tL_wallPaperSettings.motion = g8cVar222.j;
                                tL_wallPaper.uploadingImage = file2.getAbsolutePath();
                                Bitmap createBitmap2 = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                                Canvas canvas2 = new Canvas(createBitmap2);
                                float max = Math.max(50.0f / this.C0.getMeasuredWidth(), 50.0f / this.C0.getMeasuredHeight());
                                canvas2.scale(max, max);
                                int measuredHeight = this.C0.getMeasuredHeight();
                                int measuredWidth = this.C0.getMeasuredWidth();
                                xac xacVar = this.C0;
                                if (measuredHeight > measuredWidth) {
                                    f2 = f;
                                    canvas2.translate(f2, (-(xacVar.getMeasuredHeight() - this.C0.getMeasuredWidth())) / 2.0f);
                                } else {
                                    f2 = f;
                                    canvas2.translate((-(xacVar.getMeasuredWidth() - this.C0.getMeasuredHeight())) / 2.0f, f2);
                                }
                                float f5 = this.s1;
                                this.s1 = f2;
                                this.C0.draw(canvas2);
                                this.s1 = f5;
                                Utilities.blurBitmap(createBitmap2, 3);
                                tL_wallPaper.stripedThumb = createBitmap2;
                                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                                eqa.B(this.currentAccount);
                                tL_messageService.random_id = eqa.D();
                                tL_messageService.dialog_id = this.O1;
                                tL_messageService.unread = true;
                                tL_messageService.out = true;
                                int i12 = getUserConfig().i();
                                tL_messageService.id = i12;
                                tL_messageService.local_id = i12;
                                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-this.O1));
                                if (hh2.T(N0)) {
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
                                    tL_peerUser2.user_id = this.O1;
                                }
                                tL_messageService.flags |= 256;
                                tL_messageService.date = getConnectionsManager().getCurrentTime();
                                TLRPC.TL_messageActionSetChatWallPaper tL_messageActionSetChatWallPaper = new TLRPC.TL_messageActionSetChatWallPaper();
                                tL_messageService.action = tL_messageActionSetChatWallPaper;
                                tL_messageActionSetChatWallPaper.wallpaper = tL_wallPaper;
                                tL_messageActionSetChatWallPaper.for_both = z;
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(new fi7(this.currentAccount, tL_messageService, false, false));
                                new ArrayList().add(tL_messageService);
                                pq7.v1(this.currentAccount).E5(0, this.O1, arrayList);
                                if (this.O1 >= j) {
                                    TLRPC.UserFull b22 = getMessagesController().b2(this.O1);
                                    if (b22 != null) {
                                        b22.wallpaper = tL_wallPaper;
                                        j38.f(this.currentAccount).k(j38.G0, Long.valueOf(this.O1), b22);
                                    }
                                } else {
                                    TLRPC.ChatFull O0 = getMessagesController().O0(-this.O1);
                                    if (O0 != null) {
                                        O0.wallpaper = tL_wallPaper;
                                        j38 f6 = j38.f(this.currentAccount);
                                        z8 = false;
                                        Object[] objArr = new Object[i];
                                        objArr[0] = O0;
                                        objArr[1] = 0;
                                        Boolean bool = Boolean.FALSE;
                                        objArr[2] = bool;
                                        objArr[3] = bool;
                                        f6.k(j38.V, objArr);
                                    }
                                }
                                z8 = false;
                            }
                            this.i2 = true;
                            gbc gbcVar = this.N1;
                            if (gbcVar != null) {
                                gbcVar.a(tL_wallPaper);
                            }
                            finishFragment();
                            z7 = z8;
                            if (z7) {
                                gbc gbcVar2 = this.N1;
                                if (gbcVar2 != null) {
                                    gbcVar2.a(tL_wallPaper);
                                }
                                finishFragment();
                                return;
                            }
                            return;
                        }
                        l8c.Z = getThemedColor(l8c.Wc);
                        l8c.I.v("t".equals(g8cVar222.c) ? null : g8cVar222);
                        z6 = true;
                        l8c.t1(true);
                        if (!z4) {
                            wz5.z().N(Utilities.a(e.getAbsolutePath()) + "@100_100");
                        }
                    }
                    z7 = z6;
                    if (z7) {
                    }
                }
            }
            g8cVar222.k = this.q1;
            obj2 = this.G1;
            if (obj2 instanceof zjd) {
            }
            j2 = this.O1;
            g8cVar222.n = j2;
            if (j2 != j) {
                g8cVar222.t = b2.wallpaper;
            }
            g8cVar222.o = z;
            pq7.v1(this.currentAccount).Q4(file2, g8cVar222, str == null && this.O1 == j, 0L);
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
        g8c g8cVar2222 = new g8c();
        g8cVar2222.a = h2;
        g8cVar2222.b = h;
        g8cVar2222.c = str;
        g8cVar2222.i = this.K1;
        g8cVar2222.j = this.J1;
        g8cVar2222.d = i8;
        g8cVar2222.e = i4;
        g8cVar2222.f = i3;
        g8cVar2222.g = i5;
        g8cVar2222.h = i2;
        if (this.R1) {
        }
        g8cVar2222.k = this.q1;
        obj2 = this.G1;
        if (obj2 instanceof zjd) {
        }
        j2 = this.O1;
        g8cVar2222.n = j2;
        if (j2 != j) {
        }
        g8cVar2222.o = z;
        pq7.v1(this.currentAccount).Q4(file2, g8cVar2222, str == null && this.O1 == j, 0L);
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
        l8c.o();
        j38.e().n(this, j38.I4);
        j8c j8cVar = this.w;
        if (b == 1) {
            if (this.l0) {
                j8cVar.c = this.y;
                j8cVar.d = this.H;
                j8cVar.e = this.I;
                j8cVar.f = this.J;
                j8cVar.g = this.K;
                j8cVar.h = this.L;
                j8cVar.i = this.M;
                j8cVar.j = this.N;
                j8cVar.k = this.O;
                j8cVar.l = this.P;
                j8cVar.m = this.Q;
                j8cVar.n = this.T;
                j8cVar.o = this.S;
                j8cVar.p = this.R;
            }
            l8c.y1(this.j0, false, true, false, false, false);
        } else {
            if (j8cVar != null) {
                l8c.y1(this.j0, false, this.m0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).W(false, false);
            if (this.m0) {
                k8c k8cVar = this.j0;
                if (k8cVar.b != null && l8c.H.get(k8cVar.k()) == null) {
                    new File(k8cVar.b).delete();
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
        cn.p2(colorMatrix, 0.94f);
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
            j8c j8cVar = this.w;
            if (j8cVar.c == this.y && j8cVar.d == this.H && j8cVar.e == this.I && j8cVar.f == this.J && j8cVar.g == this.K && j8cVar.h == this.L && j8cVar.i == this.M && j8cVar.j == this.N && j8cVar.k == this.O && j8cVar.l == this.P && j8cVar.m == this.Q && Math.abs(j8cVar.p - this.R) <= 0.001f && j8cVar.n == this.T) {
                String str = j8cVar.o;
                TLRPC.TL_wallPaper tL_wallPaper = this.b1;
                if (str.equals(tL_wallPaper != null ? tL_wallPaper.slug : "")) {
                    if (this.b1 != null) {
                        if (j8cVar.q == this.J1) {
                        }
                    }
                }
            }
            if (!z) {
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = xo6.M0(2131745503, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.M0(2131745504, null);
            alertDialog$Builder.j(xo6.M0(2131745505, null), new v9c(this, (byte) 3));
            alertDialog$Builder.g(xo6.M0(2131747142, null), new v9c(this, (byte) 4));
            showDialog(efVar);
            return false;
        }
        return true;
    }

    public final void a1() {
        int themedColor;
        c92 c92Var = this.e;
        int i = 0;
        if (c92Var != null) {
            c92Var.I(getThemedColor(l8c.A8));
            this.e.O(getThemedColor(l8c.y8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(l8c.X5)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        eac eacVar = this.H0;
        if (eacVar != null) {
            eacVar.invalidate();
        }
        if (this.u1 != null) {
            hx5 hx5Var = this.parentLayout;
            if (hx5Var == null || hx5Var.getBottomSheet() == null) {
                setNavigationBarColor(getThemedColor(l8c.b5));
            } else {
                this.parentLayout.getBottomSheet().F(getThemedColor(l8c.b5));
                if (this.b == 2 && this.O1 != 0) {
                    this.parentLayout.getBottomSheet().t0(-16777216);
                }
            }
        }
        if (this.O0 != null) {
            int i2 = 0;
            while (true) {
                djd[] djdVarArr = this.O0;
                if (i2 >= djdVarArr.length) {
                    break;
                }
                djd djdVar = djdVarArr[i2];
                if (djdVar != null) {
                    djdVar.invalidate();
                }
                i2++;
            }
        }
        if (this.P0 != null) {
            while (true) {
                djd[] djdVarArr2 = this.P0;
                if (i >= djdVarArr2.length) {
                    break;
                }
                djd djdVar2 = djdVarArr2[i];
                if (djdVar2 != null) {
                    djdVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.j2;
        if (textView != null) {
            n9c.X(textView, l8c.A6, this.a);
        }
        q qVar = this.a0;
        if (qVar != null) {
            qVar.invalidate();
        }
        wy4 wy4Var = this.u0;
        if (wy4Var != null) {
            wy4Var.updateColors();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.c5));
        hashSet.add(Integer.valueOf(l8c.b5));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.Yb));
        hashSet.add(Integer.valueOf(l8c.Zd));
        hashSet.add(Integer.valueOf(l8c.dc));
        hashSet.add(Integer.valueOf(l8c.Yd));
        hashSet.add(Integer.valueOf(l8c.Qb));
        hashSet.add(Integer.valueOf(l8c.Ld));
        hashSet.add(Integer.valueOf(l8c.Ob));
        hashSet.add(Integer.valueOf(l8c.Jd));
        hashSet.add(Integer.valueOf(l8c.Lb));
        hashSet.add(Integer.valueOf(l8c.Fd));
        hashSet.add(Integer.valueOf(l8c.dd));
        hashSet.add(Integer.valueOf(l8c.xb));
        hashSet.add(Integer.valueOf(l8c.wb));
        hashSet.add(Integer.valueOf(l8c.vb));
        hashSet.add(Integer.valueOf(l8c.ub));
        hashSet.add(Integer.valueOf(l8c.Qc));
        hashSet.add(Integer.valueOf(l8c.Pc));
        hashSet.add(Integer.valueOf(l8c.nb));
        hashSet.add(Integer.valueOf(l8c.mb));
        hashSet.add(Integer.valueOf(l8c.lb));
        hashSet.add(Integer.valueOf(l8c.na));
        hashSet.add(Integer.valueOf(l8c.Oc));
        hashSet.add(Integer.valueOf(l8c.la));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.Ej));
        hashSet.add(Integer.valueOf(l8c.Cj));
        hashSet.add(Integer.valueOf(l8c.De));
        hashSet.add(Integer.valueOf(l8c.Ee));
        hashSet.add(Integer.valueOf(l8c.m8));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.v8));
    }

    public final int b1() {
        return hh2.U(this.currentAccount, -this.O1) ? getMessagesController().r4.v2.f() : getMessagesController().r4.n2.f();
    }

    public final ArrayList c1() {
        m30 m30Var = new m30(this, (byte) 22);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.o0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.m8));
        arrayList.add(new p9c(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.w8));
        arrayList.add(new p9c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.x8));
        arrayList.add(new p9c(this.x0, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, l8c.A8));
        arrayList.add(new p9c(this.x0, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, l8c.y8));
        q qVar = this.a0;
        if (qVar != null) {
            t7 t7Var = qVar.M;
            EditTextBoldCursor[] editTextBoldCursorArr = qVar.I;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new p9c(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.F6));
                arrayList.add(new p9c(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.e6));
                arrayList.add(new p9c(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.f6));
            }
            arrayList.add(new p9c(qVar.J, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.C5));
            if (t7Var != null) {
                m30 m30Var2 = new m30(qVar, (byte) 5);
                arrayList.add(new p9c(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var2, l8c.A6));
                arrayList.add(new p9c(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var2, l8c.y8));
                arrayList.add(new p9c(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var2, l8c.z8));
                arrayList.add(new p9c(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var2, l8c.A8));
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
            z7c z7cVar = this.W;
            z7c z7cVar2 = this.Y;
            arrayList.add(new p9c(this.z0, 0, new Class[]{eg2.class}, (Paint) null, new Drawable[]{z7cVar, z7cVar2}, (o9c) null, l8c.ob));
            arrayList.add(new p9c(this.z0, 0, new Class[]{eg2.class}, (Paint) null, new Drawable[]{z7cVar, z7cVar2}, (o9c) null, l8c.pb));
            arrayList.add(new p9c(this.z0, 0, new Class[]{eg2.class}, (Paint) null, new Drawable[]{z7cVar, z7cVar2}, (o9c) null, l8c.qb));
            arrayList.add(new p9c(this.z0, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Hd));
            arrayList.add(new p9c(this.z0, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Nb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((p9c) arrayList.get(i6)).n = this.a;
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (r7.pattern == false) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0fa4  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0e0f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0832  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x08b3  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x08fb  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x090b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x08cc  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0917 A[EDGE_INSN: B:247:0x0917->B:248:0x0917 BREAK  A[LOOP:2: B:197:0x082c->B:224:0x090b], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x091e  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0a41  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0da1  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0dab  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0a4e  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0a3e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0826  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01a0 A[LOOP:0: B:45:0x019c->B:47:0x01a0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01cb A[EDGE_INSN: B:48:0x01cb->B:49:0x01cb BREAK  A[LOOP:0: B:45:0x019c->B:47:0x01a0], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0e0c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0e4c  */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v19 */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        boolean z;
        hx5 hx5Var;
        final byte b;
        byte b2;
        int i;
        xac[] xacVarArr;
        boolean z2;
        k8c k8cVar;
        int i2;
        float f;
        int i3;
        int i4;
        Object obj;
        int i5;
        byte b3;
        int i6;
        int i7;
        final int i8;
        iac iacVar;
        int i9;
        byte b4;
        byte b5;
        final int i10;
        FrameLayout.LayoutParams e;
        float f2;
        float f3;
        ViewGroup[] viewGroupArr;
        ?? r9;
        byte b6;
        final byte b7;
        hx5 hx5Var2;
        int i11;
        this.W.p = getResourceProvider();
        this.X.p = getResourceProvider();
        this.Y.p = getResourceProvider();
        this.Z.p = getResourceProvider();
        byte b8 = 1;
        this.hasOwnBackground = true;
        zac zacVar = this.u1;
        byte b9 = 0;
        boolean z3 = (zacVar == null || this.O1 == 0) ? false : true;
        this.Q1 = z3;
        if (z3) {
            Object obj2 = this.G1;
            if (!(obj2 instanceof akd)) {
                if (obj2 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                    if (tL_wallPaper.document != null) {
                    }
                }
            }
            z = true;
            this.R1 = z;
            if (z) {
                this.t1 = zacVar.a() ? 1.0f : 0.0f;
            }
            hx5Var = this.parentLayout;
            if (hx5Var != null && ((ActionBarLayout) hx5Var).y()) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.r0 = new FrameLayout(context);
            b = 3;
            if (this.R1 && yxa.Q < 3) {
                cn.h3(new t9c(this, b), 2000L);
            }
            this.actionBar.y().a(0, R.drawable.outline_header_search).M().K(new tac()).setSearchFieldHint(xo6.L0(2131745395));
            this.actionBar.setBackButtonDrawable(new sf7());
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitle(xo6.L0(2131743618));
            gsb gsbVar = new gsb(b, context, this);
            this.r0 = gsbVar;
            n9c.h(l8c.X5, getResourceProvider(), gsbVar);
            this.r0.addView(this.actionBar, mgf.c(-2.0f, -1));
            uo9 uo9Var = new uo9(context);
            this.s0 = uo9Var;
            uo9Var.setVerticalScrollBarEnabled(true);
            this.s0.setItemAnimator(null);
            this.s0.setLayoutAnimation(null);
            this.s0.setLayoutManager(new di6(1, false));
            final byte b10 = 2;
            this.s0.setVerticalScrollbarPosition(!xo6.a0 ? 1 : 2);
            uo9 uo9Var2 = this.s0;
            b2 = this.b;
            uo9Var2.setPadding(0, 0, 0, cn.M(b2 == 0 ? 12.0f : 0.0f));
            this.s0.setOnItemClickListener(new m5(b9));
            this.r0.addView(this.s0, mgf.e(-1, -1, 51));
            wy4 wy4Var = new wy4(context, this.resourceProvider);
            this.u0 = wy4Var;
            wy4Var.setImageResource(R.drawable.floating_pencil);
            this.r0.addView(this.u0, wy4.b());
            ta2 ta2Var = new ta2(context);
            this.t0 = ta2Var;
            this.s0.setAdapter(ta2Var);
            this.y0 = new m7(b, context, this);
            this.A0 = new dbc(this, context);
            this.x0 = createActionBar(context);
            if (cn.S1()) {
                this.x0.setOccupyStatusBar(false);
            }
            this.x0.setBackButtonDrawable(new ag0(false));
            this.x0.setActionBarMenuOnItemClick(new wac(this));
            i = 0;
            while (true) {
                xacVarArr = this.B0;
                if (i < 2) {
                    break;
                }
                xacVarArr[i] = new xac(this, (Activity) getContext());
                this.y0.addView(xacVarArr[i], mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                i++;
            }
            xac xacVar = xacVarArr[0];
            this.C0 = xacVar;
            xacVar.setVisibility(0);
            xacVarArr[1].setVisibility(8);
            if (b2 == 2) {
                this.C0.getImageReceiver().k1 = new v9c(this, b9);
            }
            z2 = this.A0.e;
            byte b11 = 6;
            k8cVar = this.j0;
            if (!z2) {
                this.x0.setTitle("Telegram Beta Chat");
                this.x0.setSubtitle(xo6.G(505, "Members", new Object[0]));
            } else if (b2 == 2) {
                long j = this.O1;
                a aVar = this.x0;
                if (j != 0) {
                    aVar.setTitle(xo6.L0(2131742295));
                } else {
                    aVar.setTitle(xo6.L0(2131753695));
                }
                s6 y = this.x0.y();
                Object obj3 = this.G1;
                if ((obj3 instanceof akd) && ((akd) obj3).e != null) {
                    y.a(7, R.drawable.msg_header_draw);
                }
                if (this.O1 == 0) {
                    boolean z4 = g41.a;
                    Object obj4 = this.G1;
                    if (((obj4 instanceof zjd) && !"d".equals(((zjd) obj4).a)) || (this.G1 instanceof TLRPC.TL_wallPaper)) {
                        y.a(5, R.drawable.msg_header_share);
                    }
                }
                if (this.O1 != 0 && this.Q1) {
                    vj9 vj9Var = new vj9(R.raw.sun, cn.M(28.0f), cn.M(28.0f), true, null);
                    this.S1 = vj9Var;
                    this.T1 = y.c(6, vj9Var);
                    this.S1.h = true;
                    zac zacVar2 = this.u1;
                    if (zacVar2 == null || zacVar2.a()) {
                        this.S1.I(35);
                        this.S1.L(36);
                    } else {
                        this.S1.L(0);
                        this.S1.I(0);
                    }
                    this.S1.d0 = true;
                    int t0 = l8c.t0(l8c.D9);
                    this.S1.M(t0, "Sunny");
                    this.S1.M(t0, "Path 6");
                    this.S1.M(t0, "Path");
                    this.S1.M(t0, "Path 5");
                    this.S1.j();
                }
            } else if (b2 == 1) {
                s6 y2 = this.x0.y();
                this.f = y2.d(4, xo6.L0(2131745505));
                c92 c92Var = new c92(this, context, y2);
                this.e = c92Var;
                c92Var.setSubMenuOpenSide(1);
                this.e.g(2, xo6.L0(2131751939));
                this.e.g(1, xo6.L0(2131751938));
                this.e.g(3, xo6.L0(2131751937));
                c92 c92Var2 = this.e;
                c92Var2.V = false;
                c92Var2.setForceSmoothKeyboard(true);
                this.x0.addView(this.e, mgf.d(-2, -1.0f, 51, cn.S1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
                this.e.setOnClickListener(new View.OnClickListener(this) { // from class: u9c
                    public final /* synthetic */ hbc b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b12 = b10;
                        hbc hbcVar = this.b;
                        switch (b12) {
                            case 0:
                                hbcVar.X0(false);
                                break;
                            case 1:
                                hbcVar.h1();
                                break;
                            case 2:
                                hbcVar.e.U(null, null);
                                break;
                            case 3:
                                hbcVar.W0(false);
                                break;
                            default:
                                hbcVar.W0(true);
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
                int i12 = l8c.u8;
                n9c.X(textView2, i12, getResourceProvider());
                this.h.setTypeface(cn.o());
                this.h.setText(xo6.L0(2131751938));
                Drawable mutate = context.getResources().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                n9c.x(this.h, mutate, i12, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                this.h.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
                this.h.setCompoundDrawablePadding(cn.M(4.0f));
                this.h.setPadding(0, 0, cn.M(10.0f), 0);
                this.e.addView(this.h, mgf.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 1.0f));
            } else {
                TLRPC.TL_theme tL_theme = k8cVar.J;
                String l = tL_theme != null ? tL_theme.title : k8cVar.l();
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf >= 0) {
                    l = l.substring(0, lastIndexOf);
                }
                this.x0.setTitle(l);
                TLRPC.TL_theme tL_theme2 = k8cVar.J;
                if (tL_theme2 == null || (i2 = tL_theme2.installs_count) <= 0) {
                    this.x0.setSubtitle(xo6.w((System.currentTimeMillis() / 1000) - 3600, null));
                } else {
                    this.x0.setSubtitle(xo6.G(i2, "ThemeInstallCount", new Object[0]));
                }
            }
            this.z0 = new cac(this, context);
            dac dacVar = new dac(this);
            dacVar.C = false;
            this.z0.setItemAnimator(dacVar);
            this.z0.setVerticalScrollBarEnabled(true);
            this.z0.setOverScrollMode(2);
            cac cacVar = this.z0;
            if (b2 != 2) {
                cacVar.setPadding(0, cn.M(4.0f), 0, (cn.M(72 + ((this.P1 || this.O1 <= 0) ? 0 : 58)) - 12) + (e1() ? cn.n : 0));
            } else if (b2 == 1) {
                cacVar.setPadding(0, cn.M(4.0f), 0, cn.M(16.0f));
            } else {
                cacVar.setPadding(0, cn.M(4.0f), 0, cn.M(4.0f));
            }
            this.z0.setClipToPadding(false);
            this.z0.setLayoutManager(new di6(1, true));
            this.z0.setVerticalScrollbarPosition(!xo6.a0 ? 1 : 2);
            m7 m7Var = this.y0;
            cac cacVar2 = this.z0;
            if (b2 != 1) {
                m7Var.addView(cacVar2, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 273.0f));
                this.z0.setOnItemClickListener(new v9c(this, b8));
                f = 16.0f;
                i3 = -1;
            } else {
                f = 16.0f;
                i3 = -1;
                m7Var.addView(cacVar2, mgf.e(-1, -1, 51));
            }
            this.z0.setOnScrollListener(new ucb(this, b11));
            this.y0.addView(this.x0, mgf.c(-2.0f, i3));
            qjd qjdVar = new qjd(context);
            this.A1 = qjdVar;
            qjdVar.n = new v9c(this, b10);
            j8c j8cVar = this.w;
            if (b2 != 1 || b2 == 2) {
                if (b2 != 2) {
                    eac eacVar = new eac(this, context, e1());
                    this.H0 = eacVar;
                    eacVar.setWillNotDraw(false);
                    i4 = 2;
                    this.H0.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(12.0f) + (e1() ? cn.n : 0));
                    this.y0.addView(this.H0, mgf.e(-1, 0, 81));
                    yac yacVar = new yac(this, context);
                    this.E1 = yacVar;
                    anf.b(yacVar, 0.033f, 1.2f);
                    u1(false);
                    this.E1.setOnClickListener(new View.OnClickListener(this) { // from class: u9c
                        public final /* synthetic */ hbc b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b12 = b;
                            hbc hbcVar = this.b;
                            switch (b12) {
                                case 0:
                                    hbcVar.X0(false);
                                    break;
                                case 1:
                                    hbcVar.h1();
                                    break;
                                case 2:
                                    hbcVar.e.U(null, null);
                                    break;
                                case 3:
                                    hbcVar.W0(false);
                                    break;
                                default:
                                    hbcVar.W0(true);
                                    break;
                            }
                        }
                    });
                    if (this.O1 <= 0 || this.P1 || this.v0 != null) {
                        this.H0.addView(this.E1, mgf.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    } else {
                        yac yacVar2 = new yac(this, context);
                        this.F1 = yacVar2;
                        anf.b(yacVar2, 0.033f, 1.2f);
                        TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.O1));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
                        if (!getUserConfig().p()) {
                            spannableStringBuilder.append((CharSequence) "l ");
                            spannableStringBuilder.setSpan(new pr2(R.drawable.msg_mini_lock3), 0, 1, 33);
                        }
                        spannableStringBuilder.append((CharSequence) xo6.Z(2131754164, uwc.r(a2)));
                        this.F1.c(spannableStringBuilder);
                        try {
                            yac yacVar3 = this.F1;
                            yacVar3.c(u24.l(yacVar3.a(), this.F1.a.g(), false));
                        } catch (Exception unused) {
                        }
                        final byte b12 = 4;
                        this.F1.setOnClickListener(new View.OnClickListener(this) { // from class: u9c
                            public final /* synthetic */ hbc b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b122 = b12;
                                hbc hbcVar = this.b;
                                switch (b122) {
                                    case 0:
                                        hbcVar.X0(false);
                                        break;
                                    case 1:
                                        hbcVar.h1();
                                        break;
                                    case 2:
                                        hbcVar.e.U(null, null);
                                        break;
                                    case 3:
                                        hbcVar.W0(false);
                                        break;
                                    default:
                                        hbcVar.W0(true);
                                        break;
                                }
                            }
                        });
                        this.H0.addView(this.E1, mgf.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 58.0f));
                        this.H0.addView(this.F1, mgf.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    }
                    if (this.R1) {
                        hq8 hq8Var = new hq8(this, (Activity) getContext());
                        this.V1 = hq8Var;
                        hq8Var.setPadding(cn.M(f), cn.M(f), cn.M(f), cn.M(f));
                        this.y0.addView(this.V1, mgf.e(j38.y3, 76, 49));
                        fac facVar = new fac(getContext(), 3);
                        this.W1 = facVar;
                        facVar.c(this.s1);
                        this.W1.b();
                        fac facVar2 = this.W1;
                        facVar2.h = new w9c(this, b9);
                        this.V1.addView(facVar2);
                        zac zacVar3 = this.u1;
                        if (zacVar3 != null) {
                            this.W1.setVisibility(zacVar3.a() ? 0 : 8);
                            this.W1.setAlpha(this.u1.a() ? 1.0f : 0.0f);
                            this.W1.c(this.u1.a() ? this.s1 : 0.0f);
                        }
                    }
                } else {
                    i4 = 2;
                }
                Rect rect = new Rect();
                Drawable e2 = y50.e(context, R.drawable.sheet_shadow_round);
                this.r = e2;
                e2.getPadding(rect);
                Drawable drawable = this.r;
                int themedColor = getThemedColor(l8c.X5);
                this.s = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                dg9.p(new TextPaint(1), cn.M(14.0f));
                obj = this.G1;
                if (b2 != 1 || (obj instanceof zjd)) {
                    if ((obj instanceof zjd) || !"d".equals(((zjd) obj).a)) {
                        i5 = 3;
                        String[] strArr = new String[i5];
                        int[] iArr = new int[i5];
                        this.O0 = new djd[i5];
                        if (i5 != 0) {
                            this.D0 = new FrameLayout(context);
                            if (b2 == 1 || (this.G1 instanceof zjd)) {
                                strArr[0] = xo6.L0(2131753699);
                                strArr[1] = xo6.L0(2131753696);
                                strArr[i4] = xo6.L0(2131753697);
                            } else {
                                strArr[0] = xo6.L0(2131753704);
                                strArr[1] = xo6.L0(2131753697);
                            }
                            b3 = 1;
                            i7 = 0;
                            int i13 = 0;
                            while (i13 < i5) {
                                int ceil = (int) Math.ceil(r8.measureText(strArr[i13]));
                                iArr[i13] = ceil;
                                i7 = Math.max(i7, ceil);
                                i13++;
                                i5 = i5;
                            }
                            i6 = i5;
                            gac gacVar = new gac(this, context, (byte) 0);
                            this.I0 = gacVar;
                            gacVar.setWillNotDraw(false);
                            this.I0.setVisibility(this.g1 != 0 ? 0 : 4);
                            this.I0.setScaleX(this.g1 != 0 ? 1.0f : 0.1f);
                            this.I0.setScaleY(this.g1 != 0 ? 1.0f : 0.1f);
                            this.I0.setAlpha(this.g1 != 0 ? 1.0f : 0.0f);
                            this.I0.setTag(this.g1 != 0 ? 1 : null);
                            this.D0.addView(this.I0, mgf.e(48, 48, 17));
                            this.I0.setOnClickListener(new hac(this, b9));
                            ImageView imageView = new ImageView(context);
                            this.K0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.K0.setImageResource(R.drawable.bg_rotate_large);
                            this.I0.addView(this.K0, mgf.e(-2, -2, 17));
                        } else {
                            b3 = 1;
                            i6 = i5;
                            i7 = 0;
                        }
                        i8 = 0;
                        while (true) {
                            iacVar = this.a;
                            i9 = i6;
                            if (i8 >= i9) {
                                break;
                            }
                            k8c k8cVar2 = k8cVar;
                            this.O0[i8] = new djd(context, ((b2 == b3 || (this.G1 instanceof zjd)) && i8 == 0) ? false : true, this.C0, iacVar);
                            this.O0[i8].setBackgroundColor(this.e1);
                            djd djdVar = this.O0[i8];
                            String str = strArr[i8];
                            int i14 = iArr[i8];
                            djdVar.h = str;
                            djdVar.n = i14;
                            djdVar.r = i7;
                            int i15 = 1;
                            if (b2 != 1) {
                                if (this.G1 instanceof zjd) {
                                    i15 = 1;
                                } else {
                                    djdVar.a(i8 == 0 ? this.K1 : this.J1, false);
                                    int M = cn.M(56.0f) + i7;
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, -2);
                                    layoutParams.gravity = 17;
                                    if (i9 != 3) {
                                        if (i8 == 0 || i8 == 2) {
                                            layoutParams.leftMargin = cn.M(10.0f) + (M / 2);
                                        } else {
                                            layoutParams.rightMargin = cn.M(10.0f) + (M / 2);
                                        }
                                    } else if (i8 == 1) {
                                        layoutParams.leftMargin = cn.M(10.0f) + (M / 2);
                                    } else {
                                        layoutParams.rightMargin = cn.M(10.0f) + (M / 2);
                                    }
                                    this.D0.addView(this.O0[i8], layoutParams);
                                    final djd djdVar2 = this.O0[i8];
                                    final byte b13 = 0;
                                    djdVar2.setOnClickListener(new View.OnClickListener(this) { // from class: x9c
                                        public final /* synthetic */ hbc b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b14 = b13;
                                            djd djdVar3 = djdVar2;
                                            int i16 = i8;
                                            hbc hbcVar = this.b;
                                            switch (b14) {
                                                case 0:
                                                    byte b15 = hbcVar.b;
                                                    FrameLayout[] frameLayoutArr = hbcVar.Q0;
                                                    if (hbcVar.D0.getAlpha() == 1.0f && hbcVar.w1 == null) {
                                                        if ((b15 != 1 && !(hbcVar.G1 instanceof zjd)) || i16 != 2) {
                                                            if (i16 != 1 || (b15 != 1 && !(hbcVar.G1 instanceof zjd))) {
                                                                if (!(hbcVar.G1 instanceof zjd)) {
                                                                    if (b15 != 1) {
                                                                        djdVar3.a(!djdVar3.w, true);
                                                                        boolean z5 = djdVar3.w;
                                                                        if (i16 != 0) {
                                                                            hbcVar.J1 = z5;
                                                                            hbcVar.A1.b(z5);
                                                                            hbcVar.V0();
                                                                            break;
                                                                        } else {
                                                                            hbcVar.K1 = z5;
                                                                            if (z5) {
                                                                                hbcVar.C0.getImageReceiver().Y0 = true;
                                                                            }
                                                                            hbcVar.v1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    hbcVar.s1(i16, frameLayoutArr[i16].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (hbcVar.O0[1].w) {
                                                                    hbcVar.d1 = hbcVar.b1;
                                                                    hbcVar.C0.setImageDrawable(null);
                                                                    hbcVar.b1 = null;
                                                                    hbcVar.J1 = false;
                                                                    hbcVar.w1();
                                                                    hbcVar.V0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b15 == 1) {
                                                                            hbcVar.s1(0, true, true);
                                                                        } else {
                                                                            hbcVar.s1(i16, frameLayoutArr[i16].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    hbcVar.m1(hbcVar.d1 != null ? -1 : 0);
                                                                    if (b15 == 1) {
                                                                        hbcVar.s1(1, true, true);
                                                                    } else {
                                                                        hbcVar.s1(i16, frameLayoutArr[i16].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                hbcVar.O0[1].a(hbcVar.b1 != null, true);
                                                                hbcVar.A1();
                                                                hbcVar.U0.n1();
                                                                hbcVar.y1();
                                                                break;
                                                            }
                                                        } else {
                                                            djdVar3.a(!djdVar3.w, true);
                                                            boolean z6 = djdVar3.w;
                                                            hbcVar.J1 = z6;
                                                            hbcVar.A1.b(z6);
                                                            hbcVar.V0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (hbcVar.E0.getAlpha() == 1.0f && i16 == 0) {
                                                        djdVar3.a(!djdVar3.w, true);
                                                        hbcVar.w.i = djdVar3.w;
                                                        l8c.s1(true, true);
                                                        hbcVar.z0.n1();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    if (i8 != 2) {
                                        this.O0[i8].setAlpha(0.0f);
                                        this.O0[i8].setVisibility(4);
                                    }
                                    i8++;
                                    i6 = i9;
                                    k8cVar = k8cVar2;
                                    i4 = 2;
                                    b3 = 1;
                                }
                            }
                            if (i8 == i15) {
                                djdVar.a((this.b1 == null && (j8cVar == null || TextUtils.isEmpty(j8cVar.o))) ? false : true, false);
                            } else if (i8 == i4) {
                                djdVar.a(this.J1, false);
                            }
                            int M2 = cn.M(56.0f) + i7;
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(M2, -2);
                            layoutParams2.gravity = 17;
                            if (i9 != 3) {
                            }
                            this.D0.addView(this.O0[i8], layoutParams2);
                            final djd djdVar22 = this.O0[i8];
                            final byte b132 = 0;
                            djdVar22.setOnClickListener(new View.OnClickListener(this) { // from class: x9c
                                public final /* synthetic */ hbc b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b14 = b132;
                                    djd djdVar3 = djdVar22;
                                    int i16 = i8;
                                    hbc hbcVar = this.b;
                                    switch (b14) {
                                        case 0:
                                            byte b15 = hbcVar.b;
                                            FrameLayout[] frameLayoutArr = hbcVar.Q0;
                                            if (hbcVar.D0.getAlpha() == 1.0f && hbcVar.w1 == null) {
                                                if ((b15 != 1 && !(hbcVar.G1 instanceof zjd)) || i16 != 2) {
                                                    if (i16 != 1 || (b15 != 1 && !(hbcVar.G1 instanceof zjd))) {
                                                        if (!(hbcVar.G1 instanceof zjd)) {
                                                            if (b15 != 1) {
                                                                djdVar3.a(!djdVar3.w, true);
                                                                boolean z5 = djdVar3.w;
                                                                if (i16 != 0) {
                                                                    hbcVar.J1 = z5;
                                                                    hbcVar.A1.b(z5);
                                                                    hbcVar.V0();
                                                                    break;
                                                                } else {
                                                                    hbcVar.K1 = z5;
                                                                    if (z5) {
                                                                        hbcVar.C0.getImageReceiver().Y0 = true;
                                                                    }
                                                                    hbcVar.v1();
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            hbcVar.s1(i16, frameLayoutArr[i16].getVisibility() != 0, true);
                                                            break;
                                                        }
                                                    } else {
                                                        if (hbcVar.O0[1].w) {
                                                            hbcVar.d1 = hbcVar.b1;
                                                            hbcVar.C0.setImageDrawable(null);
                                                            hbcVar.b1 = null;
                                                            hbcVar.J1 = false;
                                                            hbcVar.w1();
                                                            hbcVar.V0();
                                                            if (frameLayoutArr[1].getVisibility() == 0) {
                                                                if (b15 == 1) {
                                                                    hbcVar.s1(0, true, true);
                                                                } else {
                                                                    hbcVar.s1(i16, frameLayoutArr[i16].getVisibility() != 0, true);
                                                                }
                                                            }
                                                        } else {
                                                            hbcVar.m1(hbcVar.d1 != null ? -1 : 0);
                                                            if (b15 == 1) {
                                                                hbcVar.s1(1, true, true);
                                                            } else {
                                                                hbcVar.s1(i16, frameLayoutArr[i16].getVisibility() != 0, true);
                                                            }
                                                        }
                                                        hbcVar.O0[1].a(hbcVar.b1 != null, true);
                                                        hbcVar.A1();
                                                        hbcVar.U0.n1();
                                                        hbcVar.y1();
                                                        break;
                                                    }
                                                } else {
                                                    djdVar3.a(!djdVar3.w, true);
                                                    boolean z6 = djdVar3.w;
                                                    hbcVar.J1 = z6;
                                                    hbcVar.A1.b(z6);
                                                    hbcVar.V0();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (hbcVar.E0.getAlpha() == 1.0f && i16 == 0) {
                                                djdVar3.a(!djdVar3.w, true);
                                                hbcVar.w.i = djdVar3.w;
                                                l8c.s1(true, true);
                                                hbcVar.z0.n1();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            if (i8 != 2) {
                            }
                            i8++;
                            i6 = i9;
                            k8cVar = k8cVar2;
                            i4 = 2;
                            b3 = 1;
                        }
                        k8c k8cVar3 = k8cVar;
                        b4 = b3;
                        if (b2 == b4) {
                            int[] iArr2 = new int[2];
                            this.P0 = new djd[2];
                            this.E0 = new FrameLayout(context);
                            String[] strArr2 = {xo6.L0(2131753706), xo6.L0(2131753699)};
                            int i16 = 0;
                            int i17 = 0;
                            for (int i18 = 2; i16 < i18; i18 = 2) {
                                int ceil2 = (int) Math.ceil(r8.measureText(strArr2[i16]));
                                iArr2[i16] = ceil2;
                                i17 = Math.max(i17, ceil2);
                                i16++;
                            }
                            if (j8cVar != null) {
                                gac gacVar2 = new gac(this, context, (byte) 1);
                                this.J0 = gacVar2;
                                gacVar2.setWillNotDraw(false);
                                this.J0.setVisibility(j8cVar.f != 0 ? 0 : 4);
                                this.J0.setScaleX(j8cVar.f != 0 ? 1.0f : 0.1f);
                                this.J0.setScaleY(j8cVar.f != 0 ? 1.0f : 0.1f);
                                this.J0.setAlpha(j8cVar.f != 0 ? 1.0f : 0.0f);
                                this.E0.addView(this.J0, mgf.e(48, 48, 17));
                                this.J0.setOnClickListener(new hac(this, (byte) 1));
                                ImageView imageView2 = new ImageView(context);
                                this.L0 = imageView2;
                                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                                this.L0.setImageResource(R.drawable.bg_rotate_large);
                                this.J0.addView(this.L0, mgf.e(-2, -2, 17));
                                final int i19 = 0;
                                while (i19 < 2) {
                                    this.P0[i19] = new djd(context, i19 == 0, this.C0, iacVar);
                                    djd djdVar3 = this.P0[i19];
                                    String str2 = strArr2[i19];
                                    int i20 = iArr2[i19];
                                    djdVar3.h = str2;
                                    djdVar3.n = i20;
                                    djdVar3.r = i17;
                                    if (i19 == 0) {
                                        djdVar3.a(j8cVar.i, false);
                                    }
                                    int M3 = cn.M(56.0f) + i17;
                                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(M3, -2);
                                    layoutParams3.gravity = 17;
                                    if (i19 == 1) {
                                        layoutParams3.leftMargin = cn.M(10.0f) + (M3 / 2);
                                    } else {
                                        layoutParams3.rightMargin = cn.M(10.0f) + (M3 / 2);
                                    }
                                    this.E0.addView(this.P0[i19], layoutParams3);
                                    final djd djdVar4 = this.P0[i19];
                                    final byte b14 = 1;
                                    djdVar4.setOnClickListener(new View.OnClickListener(this) { // from class: x9c
                                        public final /* synthetic */ hbc b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b142 = b14;
                                            djd djdVar32 = djdVar4;
                                            int i162 = i19;
                                            hbc hbcVar = this.b;
                                            switch (b142) {
                                                case 0:
                                                    byte b15 = hbcVar.b;
                                                    FrameLayout[] frameLayoutArr = hbcVar.Q0;
                                                    if (hbcVar.D0.getAlpha() == 1.0f && hbcVar.w1 == null) {
                                                        if ((b15 != 1 && !(hbcVar.G1 instanceof zjd)) || i162 != 2) {
                                                            if (i162 != 1 || (b15 != 1 && !(hbcVar.G1 instanceof zjd))) {
                                                                if (!(hbcVar.G1 instanceof zjd)) {
                                                                    if (b15 != 1) {
                                                                        djdVar32.a(!djdVar32.w, true);
                                                                        boolean z5 = djdVar32.w;
                                                                        if (i162 != 0) {
                                                                            hbcVar.J1 = z5;
                                                                            hbcVar.A1.b(z5);
                                                                            hbcVar.V0();
                                                                            break;
                                                                        } else {
                                                                            hbcVar.K1 = z5;
                                                                            if (z5) {
                                                                                hbcVar.C0.getImageReceiver().Y0 = true;
                                                                            }
                                                                            hbcVar.v1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    hbcVar.s1(i162, frameLayoutArr[i162].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (hbcVar.O0[1].w) {
                                                                    hbcVar.d1 = hbcVar.b1;
                                                                    hbcVar.C0.setImageDrawable(null);
                                                                    hbcVar.b1 = null;
                                                                    hbcVar.J1 = false;
                                                                    hbcVar.w1();
                                                                    hbcVar.V0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b15 == 1) {
                                                                            hbcVar.s1(0, true, true);
                                                                        } else {
                                                                            hbcVar.s1(i162, frameLayoutArr[i162].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    hbcVar.m1(hbcVar.d1 != null ? -1 : 0);
                                                                    if (b15 == 1) {
                                                                        hbcVar.s1(1, true, true);
                                                                    } else {
                                                                        hbcVar.s1(i162, frameLayoutArr[i162].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                hbcVar.O0[1].a(hbcVar.b1 != null, true);
                                                                hbcVar.A1();
                                                                hbcVar.U0.n1();
                                                                hbcVar.y1();
                                                                break;
                                                            }
                                                        } else {
                                                            djdVar32.a(!djdVar32.w, true);
                                                            boolean z6 = djdVar32.w;
                                                            hbcVar.J1 = z6;
                                                            hbcVar.A1.b(z6);
                                                            hbcVar.V0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (hbcVar.E0.getAlpha() == 1.0f && i162 == 0) {
                                                        djdVar32.a(!djdVar32.w, true);
                                                        hbcVar.w.i = djdVar32.w;
                                                        l8c.s1(true, true);
                                                        hbcVar.z0.n1();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    i19++;
                                }
                            }
                            b5 = 1;
                        } else {
                            b5 = b4;
                        }
                        if (b2 != b5 || (this.G1 instanceof zjd)) {
                            this.K1 = false;
                            i10 = 0;
                            while (i10 < 2) {
                                jac jacVar = new jac(this, context, i10, rect);
                                ViewGroup[] viewGroupArr2 = this.Q0;
                                viewGroupArr2[i10] = jacVar;
                                if (i10 == 1 || b2 == 2) {
                                    jacVar.setVisibility(4);
                                }
                                viewGroupArr2[i10].setWillNotDraw(false);
                                int i21 = j38.v4;
                                int i22 = j38.m5;
                                if (b2 == 2) {
                                    if (i10 == 0) {
                                        i22 = 321;
                                    }
                                    e = mgf.e(-1, i22, 83);
                                } else {
                                    if (i10 == 0) {
                                        i22 = 273;
                                    }
                                    e = mgf.e(-1, i22, 83);
                                }
                                if (i10 == 0) {
                                    if (b2 == 2) {
                                        i21 = 321;
                                    }
                                    f2 = i21;
                                } else {
                                    f2 = 316.0f;
                                }
                                e.height = cn.M(f2);
                                if (e1()) {
                                    e.height += cn.n;
                                }
                                if (i10 == 0) {
                                    Drawable drawable2 = this.r;
                                    Rect rect2 = cn.Q;
                                    drawable2.getPadding(rect2);
                                    e.height = cn.M(12.0f) + rect2.top + e.height;
                                }
                                viewGroupArr2[i10].setPadding(0, i10 == 0 ? cn.M(12.0f) + rect.top : 0, 0, e1() ? cn.n : 0);
                                this.y0.addView(viewGroupArr2[i10], e);
                                if (i10 == 1 || b2 == 2) {
                                    kac kacVar = new kac(this, context, (byte) 0);
                                    ViewGroup[] viewGroupArr3 = this.T0;
                                    viewGroupArr3[i10] = kacVar;
                                    kacVar.setWillNotDraw(false);
                                    viewGroupArr3[i10].setPadding(0, cn.M(3.0f), 0, 0);
                                    viewGroupArr3[i10].setClickable(true);
                                    viewGroupArr2[i10].addView(viewGroupArr3[i10], mgf.e(-1, 51, 80));
                                    TextView textView3 = new TextView(context);
                                    TextView[] textViewArr = this.R0;
                                    textViewArr[i10] = textView3;
                                    textView3.setTextSize(1, 15.0f);
                                    textViewArr[i10].setTypeface(cn.o());
                                    TextView textView4 = textViewArr[i10];
                                    int i23 = l8c.mf;
                                    n9c.X(textView4, i23, getResourceProvider());
                                    textViewArr[i10].setText(xo6.L0(2131752532));
                                    textViewArr[i10].setGravity(17);
                                    textViewArr[i10].setPadding(cn.M(21.0f), 0, cn.M(21.0f), 0);
                                    TextView textView5 = textViewArr[i10];
                                    int i24 = l8c.c6;
                                    f3 = 21.0f;
                                    n9c.R(textView5, l8c.c0(getThemedColor(i24), 0), null, n9c.M(i24), getResourceProvider());
                                    viewGroupArr = viewGroupArr2;
                                    viewGroupArr3[i10].addView(textViewArr[i10], mgf.e(-2, -1, 51));
                                    final byte b15 = 0;
                                    textViewArr[i10].setOnClickListener(new View.OnClickListener(this) { // from class: bac
                                        public final /* synthetic */ hbc b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b16 = b15;
                                            int i25 = i10;
                                            hbc hbcVar = this.b;
                                            switch (b16) {
                                                case 0:
                                                    if (hbcVar.w1 == null) {
                                                        if (i25 == 0) {
                                                            hbcVar.m1 = hbcVar.n1;
                                                            hbcVar.n1(hbcVar.l1, 3, true);
                                                            hbcVar.n1(hbcVar.k1, 2, true);
                                                            hbcVar.n1(hbcVar.j1, 1, true);
                                                            hbcVar.n1(hbcVar.f1, 0, true);
                                                        } else {
                                                            TLRPC.TL_wallPaper tL_wallPaper2 = hbcVar.c1;
                                                            hbcVar.b1 = tL_wallPaper2;
                                                            xac xacVar2 = hbcVar.C0;
                                                            if (tL_wallPaper2 == null) {
                                                                xacVar2.setImageDrawable(null);
                                                            } else {
                                                                xz5 b17 = xz5.b(tL_wallPaper2.document);
                                                                String str3 = hbcVar.L1;
                                                                TLRPC.TL_wallPaper tL_wallPaper3 = hbcVar.b1;
                                                                xacVar2.h(1, tL_wallPaper3.document.size, b17, null, tL_wallPaper3, str3, null, "jpg");
                                                            }
                                                            hbcVar.O0[1].a(hbcVar.b1 != null, false);
                                                            float f4 = hbcVar.r1;
                                                            hbcVar.q1 = f4;
                                                            hbcVar.Y0.setProgress(f4);
                                                            hbcVar.C0.getImageReceiver().setAlpha(hbcVar.q1);
                                                            hbcVar.w1();
                                                            hbcVar.A1();
                                                        }
                                                        if (hbcVar.b != 2) {
                                                            if (hbcVar.b1 == null) {
                                                                if (hbcVar.J1) {
                                                                    hbcVar.J1 = false;
                                                                    hbcVar.O0[0].a(false, true);
                                                                    hbcVar.V0();
                                                                }
                                                                hbcVar.y1();
                                                            }
                                                            hbcVar.s1(0, true, true);
                                                            break;
                                                        } else {
                                                            hbcVar.s1(i25, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (hbcVar.w1 == null) {
                                                        if (hbcVar.b != 2) {
                                                            hbcVar.s1(0, true, true);
                                                            break;
                                                        } else {
                                                            hbcVar.s1(i25, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    TextView textView6 = new TextView(context);
                                    TextView[] textViewArr2 = this.S0;
                                    textViewArr2[i10] = textView6;
                                    textView6.setTextSize(1, 15.0f);
                                    textViewArr2[i10].setTypeface(cn.o());
                                    n9c.X(textViewArr2[i10], i23, getResourceProvider());
                                    textViewArr2[i10].setText(xo6.L0(2131754169));
                                    textViewArr2[i10].setGravity(17);
                                    textViewArr2[i10].setPadding(cn.M(21.0f), 0, cn.M(21.0f), 0);
                                    n9c.R(textViewArr2[i10], l8c.c0(getThemedColor(i24), 0), null, n9c.M(i24), getResourceProvider());
                                    viewGroupArr3[i10].addView(textViewArr2[i10], mgf.e(-2, -1, 53));
                                    TextView textView7 = textViewArr2[i10];
                                    r9 = 1;
                                    final char c = 1 == true ? 1 : 0;
                                    textView7.setOnClickListener(new View.OnClickListener(this) { // from class: bac
                                        public final /* synthetic */ hbc b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b16 = c;
                                            int i25 = i10;
                                            hbc hbcVar = this.b;
                                            switch (b16) {
                                                case 0:
                                                    if (hbcVar.w1 == null) {
                                                        if (i25 == 0) {
                                                            hbcVar.m1 = hbcVar.n1;
                                                            hbcVar.n1(hbcVar.l1, 3, true);
                                                            hbcVar.n1(hbcVar.k1, 2, true);
                                                            hbcVar.n1(hbcVar.j1, 1, true);
                                                            hbcVar.n1(hbcVar.f1, 0, true);
                                                        } else {
                                                            TLRPC.TL_wallPaper tL_wallPaper2 = hbcVar.c1;
                                                            hbcVar.b1 = tL_wallPaper2;
                                                            xac xacVar2 = hbcVar.C0;
                                                            if (tL_wallPaper2 == null) {
                                                                xacVar2.setImageDrawable(null);
                                                            } else {
                                                                xz5 b17 = xz5.b(tL_wallPaper2.document);
                                                                String str3 = hbcVar.L1;
                                                                TLRPC.TL_wallPaper tL_wallPaper3 = hbcVar.b1;
                                                                xacVar2.h(1, tL_wallPaper3.document.size, b17, null, tL_wallPaper3, str3, null, "jpg");
                                                            }
                                                            hbcVar.O0[1].a(hbcVar.b1 != null, false);
                                                            float f4 = hbcVar.r1;
                                                            hbcVar.q1 = f4;
                                                            hbcVar.Y0.setProgress(f4);
                                                            hbcVar.C0.getImageReceiver().setAlpha(hbcVar.q1);
                                                            hbcVar.w1();
                                                            hbcVar.A1();
                                                        }
                                                        if (hbcVar.b != 2) {
                                                            if (hbcVar.b1 == null) {
                                                                if (hbcVar.J1) {
                                                                    hbcVar.J1 = false;
                                                                    hbcVar.O0[0].a(false, true);
                                                                    hbcVar.V0();
                                                                }
                                                                hbcVar.y1();
                                                            }
                                                            hbcVar.s1(0, true, true);
                                                            break;
                                                        } else {
                                                            hbcVar.s1(i25, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (hbcVar.w1 == null) {
                                                        if (hbcVar.b != 2) {
                                                            hbcVar.s1(0, true, true);
                                                            break;
                                                        } else {
                                                            hbcVar.s1(i25, false, true);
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
                                    r9 = 1;
                                }
                                if (i10 == r9) {
                                    TextView textView8 = new TextView(context);
                                    this.j2 = textView8;
                                    textView8.setLines(r9);
                                    this.j2.setSingleLine(r9);
                                    this.j2.setText(xo6.L0(2131753703));
                                    n9c.X(this.j2, l8c.A6, getResourceProvider());
                                    this.j2.setTextSize(r9, 20.0f);
                                    this.j2.setTypeface(cn.o());
                                    this.j2.setPadding(cn.M(f3), cn.M(6.0f), cn.M(f3), cn.M(8.0f));
                                    this.j2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                                    this.j2.setGravity(16);
                                    viewGroupArr[i10].addView(this.j2, mgf.d(-1, 48.0f, 51, 0.0f, 21.0f, 0.0f, 0.0f));
                                    b9c b9cVar = new b9c(context);
                                    this.U0 = b9cVar;
                                    di6 di6Var = new di6(0, false);
                                    this.W0 = di6Var;
                                    b9cVar.setLayoutManager(di6Var);
                                    b9c b9cVar2 = this.U0;
                                    fbc fbcVar = new fbc(this, context);
                                    this.V0 = fbcVar;
                                    b9cVar2.setAdapter(fbcVar);
                                    this.U0.i(new ym3((byte) 15));
                                    viewGroupArr[i10].addView(this.U0, mgf.d(-1, 100.0f, 51, 0.0f, 76.0f, 0.0f, 0.0f));
                                    this.U0.setOnItemClickListener(new ng9(this, (byte) 24));
                                    xr5 xr5Var = new xr5(context);
                                    this.X0 = xr5Var;
                                    xr5Var.setText(xo6.L0(2131753698));
                                    viewGroupArr[i10].addView(this.X0, mgf.d(-1, -2.0f, 51, 0.0f, 175.0f, 0.0f, 0.0f));
                                    a21 a21Var = new a21(context, (iac) getResourceProvider());
                                    this.Y0 = a21Var;
                                    a21Var.setProgress(this.q1);
                                    this.Y0.setReportChanges(true);
                                    this.Y0.setDelegate(new eg9(this, (byte) 21));
                                    viewGroupArr[i10].addView(this.Y0, mgf.d(-1, 38.0f, 51, 5.0f, 211.0f, 5.0f, 0.0f));
                                } else {
                                    q qVar = new q(context, this.l0, new lac(this));
                                    this.a0 = qVar;
                                    qVar.setResourcesProvider(getResourceProvider());
                                    if (b2 == 1) {
                                        viewGroupArr[i10].addView(this.a0, mgf.e(-1, -1, 1));
                                        boolean o = k8cVar3.o();
                                        q qVar2 = this.a0;
                                        if (o) {
                                            qVar2.setMinBrightness(0.2f);
                                        } else {
                                            qVar2.setMinBrightness(0.05f);
                                            this.a0.setMaxBrightness(0.8f);
                                        }
                                        if (j8cVar != null) {
                                            int i25 = j8cVar.d != 0 ? 2 : 1;
                                            q qVar3 = this.a0;
                                            d1(1);
                                            qVar3.f(1, 2, i25, false);
                                            this.a0.e(j8cVar.c, 0);
                                            int i26 = j8cVar.d;
                                            if (i26 != 0) {
                                                this.a0.e(i26, 1);
                                            }
                                        }
                                    } else {
                                        viewGroupArr[i10].addView(this.a0, mgf.d(-1, -1.0f, 1, 0.0f, 0.0f, 0.0f, 48.0f));
                                    }
                                }
                                i10++;
                            }
                        }
                        w1();
                        if (!this.C0.getImageReceiver().A()) {
                            this.y0.setBackgroundColor(-16777216);
                        }
                        b6 = 1;
                        if (b2 != 1 && !(this.G1 instanceof zjd)) {
                            this.C0.getImageReceiver().E0 = true;
                        }
                    }
                    i5 = 0;
                    String[] strArr3 = new String[i5];
                    int[] iArr3 = new int[i5];
                    this.O0 = new djd[i5];
                    if (i5 != 0) {
                    }
                    i8 = 0;
                    while (true) {
                        iacVar = this.a;
                        i9 = i6;
                        if (i8 >= i9) {
                        }
                        i8++;
                        i6 = i9;
                        k8cVar = k8cVar2;
                        i4 = 2;
                        b3 = 1;
                    }
                    k8c k8cVar32 = k8cVar;
                    b4 = b3;
                    if (b2 == b4) {
                    }
                    if (b2 != b5) {
                    }
                    this.K1 = false;
                    i10 = 0;
                    while (i10 < 2) {
                    }
                    w1();
                    if (!this.C0.getImageReceiver().A()) {
                    }
                    b6 = 1;
                    if (b2 != 1) {
                        this.C0.getImageReceiver().E0 = true;
                    }
                } else {
                    if (!(obj instanceof akd) || !"t".equals(((akd) obj).a)) {
                        i5 = i4;
                        String[] strArr32 = new String[i5];
                        int[] iArr32 = new int[i5];
                        this.O0 = new djd[i5];
                        if (i5 != 0) {
                        }
                        i8 = 0;
                        while (true) {
                            iacVar = this.a;
                            i9 = i6;
                            if (i8 >= i9) {
                            }
                            i8++;
                            i6 = i9;
                            k8cVar = k8cVar2;
                            i4 = 2;
                            b3 = 1;
                        }
                        k8c k8cVar322 = k8cVar;
                        b4 = b3;
                        if (b2 == b4) {
                        }
                        if (b2 != b5) {
                        }
                        this.K1 = false;
                        i10 = 0;
                        while (i10 < 2) {
                        }
                        w1();
                        if (!this.C0.getImageReceiver().A()) {
                        }
                        b6 = 1;
                        if (b2 != 1) {
                        }
                    }
                    i5 = 0;
                    String[] strArr322 = new String[i5];
                    int[] iArr322 = new int[i5];
                    this.O0 = new djd[i5];
                    if (i5 != 0) {
                    }
                    i8 = 0;
                    while (true) {
                        iacVar = this.a;
                        i9 = i6;
                        if (i8 >= i9) {
                        }
                        i8++;
                        i6 = i9;
                        k8cVar = k8cVar2;
                        i4 = 2;
                        b3 = 1;
                    }
                    k8c k8cVar3222 = k8cVar;
                    b4 = b3;
                    if (b2 == b4) {
                    }
                    if (b2 != b5) {
                    }
                    this.K1 = false;
                    i10 = 0;
                    while (i10 < 2) {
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
            kac kacVar2 = new kac(this, context, b6);
            this.p0 = kacVar2;
            kacVar2.setWillNotDraw(false);
            kac kacVar3 = this.p0;
            this.fragmentView = kacVar3;
            ViewTreeObserver viewTreeObserver = kacVar3.getViewTreeObserver();
            qg5 qg5Var = new qg5(this, (byte) 3);
            this.V = qg5Var;
            viewTreeObserver.addOnGlobalLayoutListener(qg5Var);
            j5d j5dVar = new j5d(context);
            this.o0 = j5dVar;
            j5dVar.b(new kx(this, (byte) 5));
            this.o0.setAdapter(new tn5(this, (byte) 4));
            cn.A3(this.o0, getThemedColor(l8c.m8));
            this.p0.addView(this.o0, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b2 != 0 ? 48.0f : 0.0f));
            UndoView undoView = new UndoView(this, context);
            this.q0 = undoView;
            undoView.setAdditionalTranslationY(cn.M(51.0f));
            this.p0.addView(this.q0, mgf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            if (b2 != 0) {
                View view = new View(context);
                n9c.h(l8c.P5, getResourceProvider(), view);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, 1, 83);
                layoutParams4.bottomMargin = cn.M(48.0f);
                this.p0.addView(view, layoutParams4);
                FrameLayout frameLayout = new FrameLayout(context);
                this.g0 = frameLayout;
                boolean z5 = this.d;
                if (z5) {
                    int i27 = l8c.X5;
                    frameLayout.setBackgroundColor(z5 ? l8c.D0(i27) : getThemedColor(i27));
                } else {
                    n9c.h(l8c.X5, getResourceProvider(), frameLayout);
                }
                this.p0.addView(this.g0, mgf.e(-1, 48, 83));
                eb1 eb1Var = new eb1(this, context);
                this.f0 = eb1Var;
                this.g0.addView(eb1Var, mgf.e(22, 8, 17));
                TextView textView9 = new TextView(context);
                this.i0 = textView9;
                textView9.setTextSize(1, 14.0f);
                TextView textView10 = this.i0;
                if (z5) {
                    i11 = l8c.mf;
                    textView10.setTextColor(z5 ? l8c.D0(i11) : getThemedColor(i11));
                } else {
                    i11 = l8c.mf;
                    n9c.X(textView10, i11, getResourceProvider());
                }
                this.i0.setGravity(17);
                this.i0.setBackgroundDrawable(l8c.c0(251658240, 0));
                this.i0.setPadding(cn.M(29.0f), 0, cn.M(29.0f), 0);
                this.i0.setText(xo6.L0(2131752532));
                this.i0.setTypeface(cn.o());
                this.g0.addView(this.i0, mgf.e(-2, -1, 51));
                final byte b16 = 0;
                this.i0.setOnClickListener(new View.OnClickListener(this) { // from class: u9c
                    public final /* synthetic */ hbc b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b122 = b16;
                        hbc hbcVar = this.b;
                        switch (b122) {
                            case 0:
                                hbcVar.X0(false);
                                break;
                            case 1:
                                hbcVar.h1();
                                break;
                            case 2:
                                hbcVar.e.U(null, null);
                                break;
                            case 3:
                                hbcVar.W0(false);
                                break;
                            default:
                                hbcVar.W0(true);
                                break;
                        }
                    }
                });
                TextView textView11 = new TextView(context);
                this.h0 = textView11;
                textView11.setTextSize(1, 14.0f);
                TextView textView12 = this.h0;
                if (z5) {
                    textView12.setTextColor(z5 ? l8c.D0(i11) : getThemedColor(i11));
                } else {
                    n9c.X(textView12, i11, getResourceProvider());
                }
                this.h0.setGravity(17);
                this.h0.setBackgroundDrawable(l8c.c0(251658240, 0));
                this.h0.setPadding(cn.M(29.0f), 0, cn.M(29.0f), 0);
                this.h0.setText(xo6.L0(2131754169));
                this.h0.setTypeface(cn.o());
                this.g0.addView(this.h0, mgf.e(-2, -1, 53));
                b7 = 1;
                this.h0.setOnClickListener(new View.OnClickListener(this) { // from class: u9c
                    public final /* synthetic */ hbc b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b122 = b7;
                        hbc hbcVar = this.b;
                        switch (b122) {
                            case 0:
                                hbcVar.X0(false);
                                break;
                            case 1:
                                hbcVar.h1();
                                break;
                            case 2:
                                hbcVar.e.U(null, null);
                                break;
                            case 3:
                                hbcVar.W0(false);
                                break;
                            default:
                                hbcVar.W0(true);
                                break;
                        }
                    }
                });
            } else {
                b7 = 1;
            }
            if (b2 == b7 && !l8c.c1() && j8cVar != null && j8cVar.j != 4294967296L) {
                k1();
            }
            this.n0 = c1();
            o1(true);
            z1(false);
            this.c = new Scroller(getContext());
            hx5Var2 = this.parentLayout;
            if (hx5Var2 != null && hx5Var2.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().F(getThemedColor(l8c.b5));
                if (b2 == 2 && this.O1 != 0) {
                    this.parentLayout.getBottomSheet().t0(-16777216);
                }
            }
            return this.fragmentView;
        }
        z = false;
        this.R1 = z;
        if (z) {
        }
        hx5Var = this.parentLayout;
        if (hx5Var != null) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.r0 = new FrameLayout(context);
        b = 3;
        if (this.R1) {
            cn.h3(new t9c(this, b), 2000L);
        }
        this.actionBar.y().a(0, R.drawable.outline_header_search).M().K(new tac()).setSearchFieldHint(xo6.L0(2131745395));
        this.actionBar.setBackButtonDrawable(new sf7());
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle(xo6.L0(2131743618));
        gsb gsbVar2 = new gsb(b, context, this);
        this.r0 = gsbVar2;
        n9c.h(l8c.X5, getResourceProvider(), gsbVar2);
        this.r0.addView(this.actionBar, mgf.c(-2.0f, -1));
        uo9 uo9Var3 = new uo9(context);
        this.s0 = uo9Var3;
        uo9Var3.setVerticalScrollBarEnabled(true);
        this.s0.setItemAnimator(null);
        this.s0.setLayoutAnimation(null);
        this.s0.setLayoutManager(new di6(1, false));
        final byte b102 = 2;
        this.s0.setVerticalScrollbarPosition(!xo6.a0 ? 1 : 2);
        uo9 uo9Var22 = this.s0;
        b2 = this.b;
        uo9Var22.setPadding(0, 0, 0, cn.M(b2 == 0 ? 12.0f : 0.0f));
        this.s0.setOnItemClickListener(new m5(b9));
        this.r0.addView(this.s0, mgf.e(-1, -1, 51));
        wy4 wy4Var2 = new wy4(context, this.resourceProvider);
        this.u0 = wy4Var2;
        wy4Var2.setImageResource(R.drawable.floating_pencil);
        this.r0.addView(this.u0, wy4.b());
        ta2 ta2Var2 = new ta2(context);
        this.t0 = ta2Var2;
        this.s0.setAdapter(ta2Var2);
        this.y0 = new m7(b, context, this);
        this.A0 = new dbc(this, context);
        this.x0 = createActionBar(context);
        if (cn.S1()) {
        }
        this.x0.setBackButtonDrawable(new ag0(false));
        this.x0.setActionBarMenuOnItemClick(new wac(this));
        i = 0;
        while (true) {
            xacVarArr = this.B0;
            if (i < 2) {
            }
            xacVarArr[i] = new xac(this, (Activity) getContext());
            this.y0.addView(xacVarArr[i], mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
            i++;
        }
        xac xacVar2 = xacVarArr[0];
        this.C0 = xacVar2;
        xacVar2.setVisibility(0);
        xacVarArr[1].setVisibility(8);
        if (b2 == 2) {
        }
        z2 = this.A0.e;
        byte b112 = 6;
        k8cVar = this.j0;
        if (!z2) {
        }
        this.z0 = new cac(this, context);
        dac dacVar2 = new dac(this);
        dacVar2.C = false;
        this.z0.setItemAnimator(dacVar2);
        this.z0.setVerticalScrollBarEnabled(true);
        this.z0.setOverScrollMode(2);
        cac cacVar3 = this.z0;
        if (b2 != 2) {
        }
        this.z0.setClipToPadding(false);
        this.z0.setLayoutManager(new di6(1, true));
        this.z0.setVerticalScrollbarPosition(!xo6.a0 ? 1 : 2);
        m7 m7Var2 = this.y0;
        cac cacVar22 = this.z0;
        if (b2 != 1) {
        }
        this.z0.setOnScrollListener(new ucb(this, b112));
        this.y0.addView(this.x0, mgf.c(-2.0f, i3));
        qjd qjdVar2 = new qjd(context);
        this.A1 = qjdVar2;
        qjdVar2.n = new v9c(this, b102);
        j8c j8cVar2 = this.w;
        if (b2 != 1) {
        }
        if (b2 != 2) {
        }
        Rect rect3 = new Rect();
        Drawable e22 = y50.e(context, R.drawable.sheet_shadow_round);
        this.r = e22;
        e22.getPadding(rect3);
        Drawable drawable3 = this.r;
        int themedColor2 = getThemedColor(l8c.X5);
        this.s = themedColor2;
        drawable3.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
        dg9.p(new TextPaint(1), cn.M(14.0f));
        obj = this.G1;
        if (b2 != 1) {
        }
        if (obj instanceof zjd) {
        }
        i5 = 3;
        String[] strArr3222 = new String[i5];
        int[] iArr3222 = new int[i5];
        this.O0 = new djd[i5];
        if (i5 != 0) {
        }
        i8 = 0;
        while (true) {
            iacVar = this.a;
            i9 = i6;
            if (i8 >= i9) {
            }
            i8++;
            i6 = i9;
            k8cVar = k8cVar2;
            i4 = 2;
            b3 = 1;
        }
        k8c k8cVar32222 = k8cVar;
        b4 = b3;
        if (b2 == b4) {
        }
        if (b2 != b5) {
        }
        this.K1 = false;
        i10 = 0;
        while (i10 < 2) {
        }
        w1();
        if (!this.C0.getImageReceiver().A()) {
        }
        b6 = 1;
        if (b2 != 1) {
        }
        this.z0.setAdapter(this.A0);
        kac kacVar22 = new kac(this, context, b6);
        this.p0 = kacVar22;
        kacVar22.setWillNotDraw(false);
        kac kacVar32 = this.p0;
        this.fragmentView = kacVar32;
        ViewTreeObserver viewTreeObserver2 = kacVar32.getViewTreeObserver();
        qg5 qg5Var2 = new qg5(this, (byte) 3);
        this.V = qg5Var2;
        viewTreeObserver2.addOnGlobalLayoutListener(qg5Var2);
        j5d j5dVar2 = new j5d(context);
        this.o0 = j5dVar2;
        j5dVar2.b(new kx(this, (byte) 5));
        this.o0.setAdapter(new tn5(this, (byte) 4));
        cn.A3(this.o0, getThemedColor(l8c.m8));
        this.p0.addView(this.o0, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b2 != 0 ? 48.0f : 0.0f));
        UndoView undoView2 = new UndoView(this, context);
        this.q0 = undoView2;
        undoView2.setAdditionalTranslationY(cn.M(51.0f));
        this.p0.addView(this.q0, mgf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        if (b2 != 0) {
        }
        if (b2 == b7) {
            k1();
        }
        this.n0 = c1();
        o1(true);
        z1(false);
        this.c = new Scroller(getContext());
        hx5Var2 = this.parentLayout;
        if (hx5Var2 != null) {
            this.parentLayout.getBottomSheet().F(getThemedColor(l8c.b5));
            if (b2 == 2) {
                this.parentLayout.getBottomSheet().t0(-16777216);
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
    
        r5 = l8c.C0(l8c.ze);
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
    
        r5 = l8c.C0(l8c.Ae);
        r8 = r2.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0057, code lost:
    
        r5 = l8c.C0(l8c.Be);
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
            j8c j8cVar = this.w;
            if (i == 1 || i == 2) {
                long j = this.N;
                if (j == 0) {
                    int C0 = l8c.C0(l8c.ye);
                    int i2 = (int) j8cVar.j;
                    if (i2 == 0) {
                        i2 = C0;
                    }
                }
            }
            if (i == 1 || i == 3) {
                if (this.y == j8cVar.d) {
                    int i3 = j8cVar.e;
                    int i4 = this.I;
                    if (i4 == 0 ? i3 == 0 || i3 == j8cVar.c : i4 == i3) {
                        int i5 = j8cVar.f;
                        int i6 = this.J;
                        if (i6 == 0 ? i5 == 0 : i6 == i5) {
                            int i7 = j8cVar.g;
                            int i8 = this.K;
                            if (i8 == 0 ? i7 == 0 : i8 == i7) {
                                int i9 = j8cVar.h;
                                int i10 = this.L;
                                if (i10 == 0 ? i9 == 0 : i10 == i9) {
                                    if (this.M == j8cVar.i) {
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

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        byte b = 1;
        if (i == j38.v3) {
            if (this.O1 == ((Long) objArr[2]).longValue()) {
                this.a2 = (TL_stories.TL_premium_boostsStatus) objArr[0];
                u1(true);
                return;
            }
            return;
        }
        if (i == j38.r4) {
            uo9 uo9Var = this.s0;
            if (uo9Var != null) {
                int childCount = uo9Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.s0.getChildAt(i3);
                    if (childAt instanceof cm3) {
                        ((cm3) childAt).g0(0, true);
                    }
                }
                return;
            }
            return;
        }
        if (i == j38.s4) {
            cac cacVar = this.z0;
            if (cacVar != null) {
                cacVar.n1();
                return;
            }
            return;
        }
        if (i == j38.I4) {
            if (this.y0 != null) {
                o1(true);
                return;
            }
            return;
        }
        if (i == j38.o4) {
            Object obj = this.G1;
            if (obj instanceof akd) {
                akd akdVar = (akd) obj;
                if (akdVar.a == null) {
                    akdVar.a = (String) objArr[0];
                    return;
                }
                return;
            }
            return;
        }
        long j = 0;
        if (i != j38.n4) {
            if (i != j38.D5 || this.O1 == 0) {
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
                j8c j8cVar = this.w;
                if (j8cVar != null && (str = j8cVar.o) != null && str.equals(wallPaper.slug)) {
                    this.b1 = (TLRPC.TL_wallPaper) wallPaper;
                    o1(false);
                    w1();
                } else if (j8cVar == null) {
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
        fbc fbcVar = this.V0;
        if (fbcVar != null) {
            fbcVar.f();
        }
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) arrayList.get(i5);
            if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                j = x57.s(j, wallPaper2.id);
            }
        }
        TLMethod_account_getWallPapers tLMethod_account_getWallPapers = new TLMethod_account_getWallPapers();
        tLMethod_account_getWallPapers.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_getWallPapers, new aac(this, b)), this.classGuid);
    }

    public boolean e1() {
        hx5 hx5Var = this.parentLayout;
        return (hx5Var == null || hx5Var.getBottomSheet() == null) ? false : true;
    }

    public final void f1() {
        hq8 hq8Var = this.V1;
        if (hq8Var != null) {
            hq8Var.invalidate();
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
                djd[] djdVarArr = this.O0;
                if (i3 >= djdVarArr.length) {
                    break;
                }
                djd djdVar = djdVarArr[i3];
                if (djdVar != null) {
                    djdVar.setDimAmount(this.R1 ? this.s1 * this.t1 : 0.0f);
                    this.O0[i3].invalidate();
                }
                i3++;
            }
        }
        if (this.s0 != null) {
            for (int i4 = 0; i4 < this.s0.getChildCount(); i4++) {
                View childAt = this.s0.getChildAt(i4);
                if (childAt instanceof fo1) {
                    q1((fo1) childAt);
                    childAt.invalidate();
                }
            }
        }
        if (this.z0 != null) {
            for (int i5 = 0; i5 < this.z0.getChildCount(); i5++) {
                View childAt2 = this.z0.getChildAt(i5);
                if (childAt2 instanceof fo1) {
                    q1((fo1) childAt2);
                    childAt2.invalidate();
                }
            }
        }
        yac yacVar = this.E1;
        if (yacVar != null) {
            yacVar.invalidate();
        }
        yac yacVar2 = this.F1;
        if (yacVar2 != null) {
            yacVar2.invalidate();
        }
        eac eacVar = this.H0;
        if (eacVar != null) {
            eacVar.invalidate();
        }
    }

    public final void g1(ak1 ak1Var) {
        if (getParentActivity() == null) {
            return;
        }
        rh6 rh6Var = new rh6(23, this.currentAccount, this.a, getParentActivity(), this);
        rh6Var.n1(ak1Var);
        rh6Var.m1(this.a2, true);
        rh6Var.o1(this.O1);
        if (!e1()) {
            rh6Var.K2 = new t9c(this, (byte) 1);
        }
        showDialog(rh6Var);
    }

    @Override // gx3
    public final int getObserverTag() {
        return this.y1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final h8c getResourceProvider() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return this.Q1 ? c1() : super.getThemeDescriptions();
    }

    public final void h1() {
        k8c k8cVar = l8c.M;
        if (k8cVar == null) {
            return;
        }
        int i = k8cVar.d0;
        j8c i2 = i >= 0 ? (j8c) k8cVar.e0.get(i) : k8cVar.i(false);
        if (this.w != null) {
            j1();
            l8c.y1(this.j0, true, false, false, false, false);
            if (l8c.M != null) {
                l8c.O = false;
                l8c.P = false;
                l8c.M = null;
            }
            l8c.q(this.j0, true, this.k0);
            ((ActionBarLayout) this.parentLayout).W(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).W(false, false);
            File file = new File(this.j0.b);
            k8c k8cVar2 = this.j0;
            l8c.r(file, k8cVar2.a, k8cVar2.J, false);
            pq7.v1(this.j0.I).N4(this.j0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.j0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            j38.e().k(j38.y4, k8cVar, i2, Boolean.valueOf(this.m0));
        }
        l8c.M1(eVar);
    }

    public final /* synthetic */ void i1(TLObject tLObject) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        boolean z = tLObject instanceof TL_account.TL_wallPapers;
        j8c j8cVar = this.w;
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
                        if (j8cVar != null && (str = j8cVar.o) != null && str.equals(tL_wallPaper2.slug)) {
                            this.b1 = tL_wallPaper2;
                            o1(false);
                            w1();
                        } else if (j8cVar == null) {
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
            fbc fbcVar = this.V0;
            if (fbcVar != null) {
                fbcVar.f();
            }
            et7.a0(this.currentAccount).t1(1, tL_wallPapers.wallpapers);
        }
        if (this.b1 != null || j8cVar == null || TextUtils.isEmpty(j8cVar.o)) {
            return;
        }
        TLMethod_account_getWallPaper tLMethod_account_getWallPaper = new TLMethod_account_getWallPaper();
        TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
        tL_inputWallPaperSlug.slug = j8cVar.o;
        tLMethod_account_getWallPaper.wallpaper = tL_inputWallPaperSlug;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_account_getWallPaper, new aac(this, b)), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.b != 2) {
            return false;
        }
        if (!this.f2 || motionEvent == null) {
            return true;
        }
        return motionEvent.getY() <= ((float) (a.getCurrentActionBarHeight() + cn.m));
    }

    public final void j1() {
        TLRPC.TL_wallPaper tL_wallPaper;
        j8c j8cVar = this.w;
        if (j8cVar == null || TextUtils.isEmpty(j8cVar.o) || (tL_wallPaper = this.b1) == null || tL_wallPaper.document == null) {
            return;
        }
        try {
            ok4.I(this.currentAccount);
            mjd.e(av5.c(j8cVar.o), new yrb(ok4.M(this.b1.document, null, true, true), (byte) 3));
        } catch (Throwable th) {
            tk4.g(th, true);
        }
    }

    public final void k1() {
        l1(2, true);
    }

    public final void l1(int i, boolean z) {
        j8c j8cVar;
        int i2;
        if (getParentActivity() == null || this.n == i || this.w1 != null || (j8cVar = this.w) == null) {
            return;
        }
        if (z && i == 2 && (l8c.c1() || j8cVar.j == 4294967296L)) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = xo6.M0(2131752493, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            if (!l8c.c1() || (l8c.c1() && l8c.I.m0.d != 0)) {
                efVar.X = xo6.M0(2131752492, null);
                alertDialog$Builder.j(xo6.M0(2131745676, null), new v9c(this, (byte) 5));
                alertDialog$Builder.g(xo6.M0(2131751694, null), new v9c(this, (byte) 6));
            } else {
                efVar.X = xo6.M0(2131752472, null);
                alertDialog$Builder.j(xo6.M0(2131752495, null), new v9c(this, (byte) 7));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            }
            showDialog(efVar);
            return;
        }
        int i3 = this.n;
        this.n = i;
        if (i == 1) {
            i2 = i3;
            this.h.setText(xo6.M0(2131751938, null));
            int i4 = j8cVar.d != 0 ? 2 : 1;
            q qVar = this.a0;
            d1(1);
            qVar.f(1, 2, i4, false);
            this.a0.e(j8cVar.c, 0);
            int i5 = j8cVar.d;
            if (i5 != 0) {
                this.a0.e(i5, 1);
            }
            if (i2 == 2 || (i2 == 3 && j8cVar.g != 0)) {
                this.A0.s(0);
            }
        } else if (i != 2) {
            if (i == 3) {
                this.h.setText(xo6.M0(2131751937, null));
                int i6 = j8cVar.f != 0 ? j8cVar.h != 0 ? 4 : j8cVar.g != 0 ? 3 : 2 : 1;
                q qVar2 = this.a0;
                d1(3);
                qVar2.f(2, 4, i6, true);
                this.a0.e(j8cVar.h, 3);
                this.a0.e(j8cVar.g, 2);
                this.a0.e(j8cVar.f, 1);
                q qVar3 = this.a0;
                int i7 = j8cVar.e;
                if (i7 == 0) {
                    i7 = j8cVar.c;
                }
                qVar3.e(i7, 0);
                this.P0[1].b(0, j8cVar.e);
                this.P0[1].b(1, j8cVar.f);
                this.P0[1].b(2, j8cVar.g);
                this.P0[1].b(3, j8cVar.h);
                if (j8cVar.g != 0) {
                    dbc dbcVar = this.A0;
                    if (i3 == 1) {
                        dbcVar.i(0);
                    } else {
                        dbcVar.g(0);
                    }
                } else if (i3 == 2) {
                    this.A0.s(0);
                }
                this.z0.C0(0, cn.M(60.0f), null);
                r1();
            }
            i2 = i3;
        } else {
            this.h.setText(xo6.M0(2131751939, null));
            int themedColor = getThemedColor(l8c.ye);
            int i8 = l8c.ze;
            int themedColor2 = l8c.e1(i8) ? getThemedColor(i8) : 0;
            int i9 = l8c.Ae;
            int themedColor3 = l8c.e1(i9) ? getThemedColor(i9) : 0;
            int i10 = l8c.Be;
            int themedColor4 = l8c.e1(i10) ? getThemedColor(i10) : 0;
            long j = j8cVar.k;
            int i11 = (int) j;
            if (i11 == 0 && j != 0) {
                themedColor2 = 0;
            }
            long j2 = j8cVar.l;
            int i12 = (int) j2;
            if (i12 == 0 && j2 != 0) {
                themedColor3 = 0;
            }
            long j3 = j8cVar.m;
            int i13 = (int) j3;
            if (i13 == 0 && j3 != 0) {
                themedColor4 = 0;
            }
            int i14 = (int) j8cVar.j;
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
            if (i2 == 1 || j8cVar.g == 0) {
                this.A0.i(0);
            } else {
                this.A0.g(0);
            }
            this.z0.C0(0, cn.M(60.0f), null);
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
        xac[] xacVarArr = this.B0;
        xac xacVar = xacVarArr[0];
        xac xacVar2 = xacVarArr[1];
        xacVarArr[0] = xacVar2;
        xacVarArr[1] = xacVar;
        this.y0.removeView(xacVar2);
        this.y0.addView(xacVarArr[0], this.y0.indexOfChild(xacVarArr[1]) + 1);
        xac xacVar3 = xacVarArr[0];
        this.C0 = xacVar3;
        xacVar3.setBackground(xacVarArr[1].getBackground());
        this.C0.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
        z1(false);
        x1();
        xacVarArr[1].setVisibility(0);
        xacVarArr[1].setAlpha(1.0f);
        this.C0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h2 = ofFloat;
        ofFloat.addUpdateListener(new xg0(this, (byte) 14));
        this.h2.addListener(new mac(this, (byte) 0));
        this.h2.setInterpolator(m93.f);
        this.h2.setDuration(300L);
        this.h2.start();
        this.C0.getImageReceiver().v1 = (short) 300;
        this.C0.getImageReceiver().Y(xz5.b(tL_wallPaper.document), this.L1, null, null, null, tL_wallPaper.document.size, "jpg", tL_wallPaper, 1);
        this.C0.f();
        this.b1 = tL_wallPaper;
        this.J1 = this.O0[2].w;
        w1();
    }

    public final void n1(int i, int i2, boolean z) {
        dv7 dv7Var;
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
                djd[] djdVarArr = this.O0;
                if (i3 >= djdVarArr.length) {
                    break;
                }
                djd djdVar = djdVarArr[i3];
                if (djdVar != null) {
                    djdVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.h1 != 0) {
            if (this.Y0 != null && l8c.I.o()) {
                this.Y0.setTwoSided(true);
            }
            Drawable background = this.C0.getBackground();
            if (background instanceof dv7) {
                dv7Var = (dv7) background;
            } else {
                dv7Var = new dv7();
                dv7Var.t(this.C0);
                if (this.I1) {
                    dv7Var.p(false);
                }
            }
            dv7 dv7Var2 = dv7Var;
            dv7Var2.q(true, this.e1, this.g1, this.h1, this.i1);
            this.C0.setBackground(dv7Var2);
            this.o1 = dv7.g(this.e1, this.g1, this.h1, this.i1);
            this.p1 = 754974720;
        } else if (this.g1 != 0) {
            this.C0.setBackground(new GradientDrawable(sg0.c(this.m1), new int[]{this.e1, this.g1}));
            int X0 = cn.X0(cn.y0(this.e1, this.g1), false);
            this.p1 = X0;
            this.o1 = X0;
        } else {
            this.C0.setBackgroundColor(this.e1);
            int X02 = cn.X0(this.e1, false);
            this.p1 = X02;
            this.o1 = X02;
        }
        int i4 = l8c.Wc;
        boolean e1 = l8c.e1(i4);
        iac iacVar = this.a;
        if (!e1 || (this.C0.getBackground() instanceof dv7)) {
            iacVar.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        } else if (l8c.r0() instanceof dv7) {
            getThemedColor(i4);
            iacVar.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        }
        ImageView imageView = this.K0;
        if (imageView != null) {
            n9c.s(imageView, l8c.Tc, iacVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.L0;
        if (imageView2 != null) {
            n9c.s(imageView2, l8c.Tc, iacVar, PorterDuff.Mode.MULTIPLY);
        }
        xac xacVar = this.C0;
        if (xacVar != null) {
            xacVar.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
            this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
            this.C0.invalidate();
            if (l8c.I.o() && (this.C0.getBackground() instanceof dv7)) {
                a21 a21Var = this.Y0;
                if (a21Var != null) {
                    a21Var.setTwoSided(true);
                }
                if (this.q1 < 0.0f) {
                    this.C0.getImageReceiver().V(((dv7) this.C0.getBackground()).h);
                }
            } else {
                this.C0.getImageReceiver().V(null);
                a21 a21Var2 = this.Y0;
                if (a21Var2 != null) {
                    a21Var2.setTwoSided(false);
                }
            }
            a21 a21Var3 = this.Y0;
            if (a21Var3 != null) {
                a21Var3.setProgress(this.q1);
            }
        }
        cac cacVar = this.z0;
        if (cacVar != null) {
            cacVar.n1();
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
        xac xacVar;
        ImageView imageView;
        ImageView imageView2;
        ColorDrawable colorDrawable;
        dv7 dv7Var;
        j8c j8cVar = this.w;
        byte b = 0;
        byte b2 = this.b;
        if (b2 == 0 && j8cVar == null) {
            this.C0.setBackground(l8c.q0());
        } else {
            if (b2 == 2) {
                Object obj = this.G1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
                    TLRPC.PhotoSize y = z ? ok4.y(tL_wallPaper.document.thumbs, 100, false, null, false) : null;
                    BitmapDrawable bitmapDrawable = y instanceof TLRPC.TL_photoStrippedSize ? new BitmapDrawable(wz5.B("b", y.bytes)) : null;
                    xac xacVar2 = this.C0;
                    xacVar2.a.Y(xz5.b(tL_wallPaper.document), this.L1, xz5.c(y, tL_wallPaper.document), "100_100_b", bitmapDrawable, tL_wallPaper.document.size, "jpg", tL_wallPaper, 1);
                    xacVar2.f();
                } else if (obj instanceof zjd) {
                    zjd zjdVar = (zjd) obj;
                    int i4 = zjdVar.f;
                    int i5 = zjdVar.e;
                    int i6 = zjdVar.d;
                    int i7 = zjdVar.c;
                    int i8 = zjdVar.b;
                    this.m1 = i4;
                    n1(i8, 0, false);
                    if (i7 != 0) {
                        n1(i7, 1, false);
                    }
                    n1(i6, 2, false);
                    n1(i5, 3, false);
                    TLRPC.TL_wallPaper tL_wallPaper2 = this.b1;
                    if (tL_wallPaper2 != null) {
                        xac xacVar3 = this.C0;
                        xz5 b3 = xz5.b(tL_wallPaper2.document);
                        String str = this.L1;
                        TLRPC.TL_wallPaper tL_wallPaper3 = this.b1;
                        xacVar3.h(1, tL_wallPaper3.document.size, b3, null, tL_wallPaper3, str, null, "jpg");
                    } else if ("d".equals(zjdVar.a)) {
                        Point point = cn.q;
                        this.C0.setImageBitmap(r0c.d(R.raw.default_pattern, Math.min(point.x, point.y), Math.max(point.x, point.y), Build.VERSION.SDK_INT >= 29 ? 1459617792 : dv7.g(i8, i7, i6, i5)));
                    }
                } else if (obj instanceof akd) {
                    Bitmap bitmap = this.H1;
                    if (bitmap != null) {
                        this.C0.setImageBitmap(bitmap);
                    } else {
                        akd akdVar = (akd) obj;
                        File file = akdVar.e;
                        if (file != null) {
                            this.C0.p(file.getAbsolutePath(), this.L1, null);
                        } else {
                            File file2 = akdVar.d;
                            if (file2 != null) {
                                this.C0.p(file2.getAbsolutePath(), this.L1, null);
                            } else if ("t".equals(akdVar.a)) {
                                this.C0.setImageDrawable(l8c.Z0(false));
                            } else {
                                int i9 = akdVar.b;
                                if (i9 != 0) {
                                    this.C0.setImageResource(i9);
                                }
                            }
                        }
                    }
                } else if (obj instanceof e27) {
                    e27 e27Var = (e27) obj;
                    TLRPC.Photo photo = e27Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize y2 = ok4.y(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize y3 = ok4.y(e27Var.K.sizes, this.M1, true, null, false);
                        TLRPC.PhotoSize photoSize = y3 != y2 ? y3 : null;
                        this.C0.h(1, photoSize != null ? photoSize.size : 0, xz5.i(photoSize, e27Var.K), xz5.i(y2, e27Var.K), e27Var, this.L1, "100_100_b", "jpg");
                    } else {
                        xac xacVar4 = this.C0;
                        String str2 = e27Var.C;
                        String str3 = this.L1;
                        String str4 = e27Var.D;
                        xacVar4.getClass();
                        xacVar4.l(xz5.g(str2), str3, xz5.g(str4), "100_100_b", null, null, 0, null);
                    }
                }
            } else if (j8cVar == null) {
                this.C0.setBackground(l8c.q0());
            } else {
                og0 og0Var = this.z1;
                if (og0Var != null) {
                    og0Var.dispose();
                    this.z1 = null;
                }
                int C0 = l8c.C0(l8c.ye);
                int i10 = (int) j8cVar.j;
                int i11 = i10 != 0 ? i10 : C0;
                int C02 = l8c.C0(l8c.ze);
                long j = j8cVar.k;
                int i12 = (int) j;
                if (i12 != 0) {
                    C02 = i12;
                } else if (j != 0) {
                    C02 = 0;
                }
                int C03 = l8c.C0(l8c.Ae);
                long j2 = j8cVar.l;
                int i13 = (int) j2;
                if (i13 != 0) {
                    C03 = i13;
                } else if (j2 != 0) {
                    C03 = 0;
                }
                int C04 = l8c.C0(l8c.Be);
                long j3 = j8cVar.m;
                int i14 = (int) j3;
                if (i14 != 0) {
                    C04 = i14;
                } else if (j3 != 0) {
                    i = 0;
                    if (!TextUtils.isEmpty(j8cVar.o) || l8c.c1()) {
                        i2 = C02;
                        i3 = C03;
                        r0 = l8c.r0();
                        if (r0 != null) {
                            if (r0 instanceof dv7) {
                                ((dv7) r0).t(this.C0);
                            }
                            this.C0.setBackground(r0);
                        }
                    } else {
                        if (C03 != 0) {
                            Drawable background = this.C0.getBackground();
                            if (background instanceof dv7) {
                                dv7Var = (dv7) background;
                            } else {
                                dv7Var = new dv7();
                                dv7Var.t(this.C0);
                                if (this.I1) {
                                    dv7Var.p(false);
                                }
                            }
                            dv7 dv7Var2 = dv7Var;
                            i2 = C02;
                            i3 = C03;
                            dv7Var2.q(true, i11, i2, i3, i);
                            colorDrawable = dv7Var2;
                        } else {
                            i2 = C02;
                            i3 = C03;
                            if (i2 != 0) {
                                sg0 sg0Var = new sg0(sg0.c(j8cVar.n), new int[]{i11, i2});
                                this.z1 = sg0Var.f(fxd.b1(3), new qac(this, b), 100L);
                                colorDrawable = sg0Var;
                            } else {
                                colorDrawable = new ColorDrawable(i11);
                            }
                        }
                        this.C0.setBackground(colorDrawable);
                        TLRPC.TL_wallPaper tL_wallPaper4 = this.b1;
                        if (tL_wallPaper4 != null) {
                            xac xacVar5 = this.C0;
                            xz5 b4 = xz5.b(tL_wallPaper4.document);
                            String str5 = this.L1;
                            TLRPC.TL_wallPaper tL_wallPaper5 = this.b1;
                            xacVar5.h(1, tL_wallPaper5.document.size, b4, null, tL_wallPaper5, str5, null, "jpg");
                        }
                    }
                    if (i2 != 0) {
                        int X0 = cn.X0(i11, false);
                        this.p1 = X0;
                        this.o1 = X0;
                    } else if (i3 != 0) {
                        this.o1 = dv7.g(i11, i2, i3, i);
                        this.p1 = 754974720;
                    } else {
                        int X02 = cn.X0(cn.y0(i11, i2), false);
                        this.p1 = X02;
                        this.o1 = X02;
                    }
                    xacVar = this.C0;
                    if (xacVar != null) {
                        xacVar.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
                        this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
                        this.C0.invalidate();
                        if (l8c.I.o() && (this.C0.getBackground() instanceof dv7)) {
                            a21 a21Var = this.Y0;
                            if (a21Var != null) {
                                a21Var.setTwoSided(true);
                            }
                            if (this.q1 < 0.0f) {
                                this.C0.getImageReceiver().V(((dv7) this.C0.getBackground()).h);
                            }
                        } else {
                            this.C0.getImageReceiver().V(null);
                            a21 a21Var2 = this.Y0;
                            if (a21Var2 != null) {
                                a21Var2.setTwoSided(false);
                            }
                        }
                        a21 a21Var3 = this.Y0;
                        if (a21Var3 != null) {
                            a21Var3.setProgress(this.q1);
                        }
                    }
                    if (this.O0 != null) {
                        int i15 = 0;
                        while (true) {
                            djd[] djdVarArr = this.O0;
                            if (i15 >= djdVarArr.length) {
                                break;
                            }
                            djdVarArr[i15].b(0, i11);
                            this.O0[i15].b(1, i2);
                            this.O0[i15].b(2, i3);
                            this.O0[i15].b(3, i);
                            i15++;
                        }
                    }
                    imageView = this.K0;
                    iac iacVar = this.a;
                    if (imageView != null) {
                        n9c.s(imageView, l8c.Tc, iacVar, PorterDuff.Mode.MULTIPLY);
                    }
                    imageView2 = this.L0;
                    if (imageView2 != null) {
                        n9c.s(imageView2, l8c.Tc, iacVar, PorterDuff.Mode.MULTIPLY);
                    }
                    f1();
                }
                i = C04;
                if (TextUtils.isEmpty(j8cVar.o)) {
                }
                i2 = C02;
                i3 = C03;
                r0 = l8c.r0();
                if (r0 != null) {
                }
                if (i2 != 0) {
                }
                xacVar = this.C0;
                if (xacVar != null) {
                }
                if (this.O0 != null) {
                }
                imageView = this.K0;
                iac iacVar2 = this.a;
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
        hx5 hx5Var = this.parentLayout;
        if (hx5Var == null || hx5Var.getBottomSheet() == null) {
            return;
        }
        this.parentLayout.getBottomSheet().F(getThemedColor(l8c.b5));
        if (this.b != 2 || this.O1 == 0) {
            return;
        }
        this.parentLayout.getBottomSheet().t0(-16777216);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        j38.f(this.currentAccount).b(this, j38.v3);
        j38.e().b(this, j38.r4);
        j38.e().b(this, j38.s4);
        getNotificationCenter().b(this, j38.D5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            j38.e().b(this, j38.I4);
        }
        if (b == 2 || b == 1) {
            l8c.N = true;
        }
        if (b == 0 && this.w == null) {
            this.J1 = l8c.f0;
        } else {
            Point point = cn.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / cn.p));
            sb.append("_");
            this.L1 = xyb.i(sb, (int) (max / cn.p), "_f");
            this.M1 = Math.max(point.x, point.y);
            j38.e().b(this, j38.o4);
            j38.e().b(this, j38.n4);
            this.y1 = ix3.q(this.currentAccount).k();
            if (this.Z0 == null) {
                this.Z0 = new ArrayList();
                et7.a0(this.currentAccount).o0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        j38.f(this.currentAccount).n(this, j38.v3);
        j38.e().n(this, j38.r4);
        j38.e().n(this, j38.s4);
        getNotificationCenter().n(this, j38.D5);
        kac kacVar = this.p0;
        if (kacVar != null && this.V != null) {
            kacVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.V);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.u1 == null) {
            cn.g3(new ccb((byte) 9));
        }
        int i = j38.I4;
        if (b == 2) {
            Bitmap bitmap = this.B1;
            if (bitmap != null) {
                bitmap.recycle();
                this.B1 = null;
            }
            this.a.k(null, null, null);
            j38.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            j38.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            j38.e().n(this, j38.o4);
            j38.e().n(this, j38.n4);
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
        l8c.b = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ta2 ta2Var = this.t0;
        if (ta2Var != null) {
            ta2Var.f();
        }
        dbc dbcVar = this.A0;
        if (dbcVar != null) {
            dbcVar.f();
        }
        if (this.J1) {
            this.A1.b(true);
        }
        l8c.b = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a1();
            try {
                j5d j5dVar = this.o0;
                if (j5dVar != null) {
                    cn.A3(j5dVar, getThemedColor(l8c.m8));
                }
                a21 a21Var = this.Y0;
                if (a21Var != null) {
                    a21Var.setOuterColor(getThemedColor(l8c.Ej));
                    this.Y0.invalidate();
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (z || this.b != 2) {
            return;
        }
        this.a.k(null, null, null);
        j38.e().k(j38.I4, new Object[0]);
    }

    public final void p1(long j) {
        this.O1 = j;
        this.P1 = j == 0 || j == getUserConfig().e();
    }

    public final void q1(fo1 fo1Var) {
        float f;
        if (this.C0 == null) {
            return;
        }
        lra lraVar = this.a.c.a[0];
        Bitmap bitmap = lraVar.g;
        if (bitmap == null || lraVar.h != null) {
            f = this.c2 + 0.0f;
        } else {
            float width = bitmap.getWidth();
            f = ((this.C0.getMeasuredWidth() - (Math.max(this.C0.getMeasuredWidth() / width, this.C0.getMeasuredHeight() / bitmap.getHeight()) * width)) / 2.0f) + this.c2 + 0.0f;
        }
        fo1Var.e0(fo1Var.getY() - ((-this.C0.N) + 0.0f), f, this.R1 ? this.s1 * this.t1 : 0.0f, this.C0.getMeasuredHeight());
    }

    public final void r1() {
        if (this.y0 == null || this.P0 == null || this.w.g == 0) {
            return;
        }
        SharedPreferences f1 = pq7.f1();
        byte b = 0;
        if (f1.getBoolean("bganimationhint", false)) {
            return;
        }
        if (this.F0 == null) {
            xs5 xs5Var = new xs5(getParentActivity(), 8);
            this.F0 = xs5Var;
            xs5Var.setShowingDuration(5000L);
            this.F0.setAlpha(0.0f);
            this.F0.setVisibility(4);
            this.F0.setText(xo6.M0(2131753705, null));
            this.F0.setExtraTranslationY(cn.M(6.0f));
            this.p0.addView(this.F0, mgf.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        cn.h3(new y9c(this, f1, b), 500L);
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
                    this.W0.g1(indexOf, (this.U0.getMeasuredWidth() - cn.M(124.0f)) / 2);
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
            a21 a21Var = this.Y0;
            if (!a21Var.Q) {
                float f = this.q1;
                if (f < 0.0f) {
                    float f2 = -f;
                    this.q1 = f2;
                    a21Var.setProgress(f2);
                }
            }
        }
        FrameLayout[] frameLayoutArr = this.Q0;
        if (!z2) {
            char c = i == 0 ? (char) 1 : (char) 0;
            if (z) {
                frameLayoutArr[i].setVisibility(0);
                if (b == 1) {
                    this.z0.setTranslationY(i == 1 ? -cn.M(21.0f) : 0.0f);
                    this.O0[2].setAlpha(z3 ? 1.0f : 0.0f);
                    this.O0[0].setAlpha(z3 ? 0.0f : 1.0f);
                    if (i == 1) {
                        frameLayoutArr[i].setAlpha(1.0f);
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        frameLayoutArr[c].setAlpha(0.0f);
                    }
                    cn.x1(this.a0.I[1]);
                } else if (b == 2) {
                    this.z0.setTranslationY(cn.M((this.F1 == null ? 0 : 58) + 72) + (-cn.M(i == 0 ? 343.0f : 316.0f)) + (e1() ? cn.n : 0));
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
                    cn.x1(this.a0.I[1]);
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
                arrayList2.add(ObjectAnimator.ofFloat(this.z0, (Property<cac, Float>) View.TRANSLATION_Y, i == 1 ? -cn.M(21.0f) : 0.0f));
                djd djdVar = this.O0[2];
                Property property = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(djdVar, (Property<djd, Float>) property, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.O0[0], (Property<djd, Float>) property, z3 ? 0.0f : 1.0f));
                if (i == 1) {
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property, 0.0f, 1.0f));
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i5], (Property<FrameLayout, Float>) property, 0.0f));
                }
                cn.x1(this.a0.I[1]);
            } else if (b == 2) {
                cac cacVar = this.z0;
                Property property2 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(cacVar, (Property<cac, Float>) property2, cn.M((this.F1 == null ? 0 : 58) + 72) + (-frameLayoutArr[i].getMeasuredHeight()) + (e1() ? cn.n : 0)));
                djd djdVar2 = this.O0[2];
                Property property3 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(djdVar2, (Property<djd, Float>) property3, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.O0[0], (Property<djd, Float>) property3, z3 ? 0.0f : 1.0f));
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
                cn.x1(this.a0.I[1]);
            }
        } else {
            cac cacVar2 = this.z0;
            Property property4 = View.TRANSLATION_Y;
            arrayList2.add(ObjectAnimator.ofFloat(cacVar2, (Property<cac, Float>) property4, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property4, r6.getMeasuredHeight()));
            djd djdVar3 = this.O0[0];
            Property property5 = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(djdVar3, (Property<djd, Float>) property5, 1.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.O0[2], (Property<djd, Float>) property5, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.C0, (Property<xac, Float>) property5, 1.0f));
        }
        this.w1.playTogether(arrayList2);
        this.w1.addListener(new pac(this, z, i5, i, z3));
        this.w1.setInterpolator(m93.g);
        this.w1.setDuration(200L);
        this.w1.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(h8c h8cVar) {
        this.a.a = h8cVar;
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
        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cn.n;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        kk1 kk1Var = new kk1(this, getParentActivity(), canvas, (this.T1.getMeasuredWidth() / 2.0f) + f, (this.T1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 2);
        this.m2 = kk1Var;
        kk1Var.setOnTouchListener(new x72((byte) 24));
        this.n2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o2 = ofFloat;
        ofFloat.addUpdateListener(new lk1(this, (byte) 3));
        this.o2.addListener(new mac(this, (byte) 4));
        this.o2.setDuration(400L);
        this.o2.setInterpolator(zz3.e);
        this.o2.start();
        frameLayout.addView(this.m2, new ViewGroup.LayoutParams(-1, -1));
        cn.g3(new t9c(this, (byte) 2));
    }

    public final void u1(boolean z) {
        long j = this.O1;
        if (j > 0) {
            this.E1.c(xo6.M0(2131754165, null));
            return;
        }
        if (j >= 0) {
            this.E1.c(xo6.M0(2131754167, null));
            return;
        }
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-this.O1));
        yac yacVar = this.E1;
        byte b = 1;
        if (N0 == null) {
            yacVar.c(xo6.a0(null, null, 2131754166, xo6.M0(2131754900, null).toLowerCase()));
            return;
        }
        yacVar.c(xo6.a0(null, null, 2131754166, N0.title));
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.a2;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < b1()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
            pr2 pr2Var = this.v1;
            if (pr2Var == null) {
                pr2Var = new pr2(R.drawable.mini_switch_lock, 0);
                this.v1 = pr2Var;
                pr2Var.n = 1;
            }
            spannableStringBuilder.setSpan(pr2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) xo6.G(b1(), "ReactionLevelRequiredBtn", new Object[0]));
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
        getMessagesController().H0().a(this.O1, new w9c(this, b));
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
            String t = ok4.t(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(t)) {
                return;
            }
            ok4.I(this.currentAccount);
            File M = ok4.M(tL_wallPaper.document, null, true, true);
            j = tL_wallPaper.document.size;
            str = t;
            file = M;
        } else {
            if (!(obj instanceof e27)) {
                return;
            }
            e27 e27Var = (e27) obj;
            TLRPC.Photo photo = e27Var.K;
            if (photo != null) {
                TLRPC.PhotoSize y = ok4.y(photo.sizes, this.M1, true, null, false);
                ok4.I(this.currentAccount);
                file = ok4.M(y, null, true, true);
                str = ok4.t(null, y);
                i = y.size;
            } else {
                file = wz5.w(e27Var.C);
                str = file.getName();
                i = e27Var.G;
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
            ix3.q(i2).v(this);
            this.C0.invalidate();
            if (b == 2) {
                if (j == 0 || this.O1 != 0) {
                    this.x0.setSubtitle(null);
                } else {
                    this.x0.setSubtitle(cn.j0(j, false, false));
                }
            }
        } else {
            ix3.q(i2).a(str, null, this);
            if (b == 2 && this.O1 == 0) {
                this.x0.setSubtitle(xo6.M0(2131748414, null));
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
        yac yacVar = this.E1;
        if (yacVar != null) {
            yacVar.setAlpha(exists ? 1.0f : 0.5f);
        }
        yac yacVar2 = this.F1;
        if (yacVar2 != null) {
            yacVar2.setAlpha(exists ? 1.0f : 0.5f);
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
            if (this.C0.getBackground() instanceof dv7) {
                this.C0.getImageReceiver().V(((dv7) this.C0.getBackground()).h);
            }
        }
        this.a.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        f1();
    }

    public final void y1() {
        byte b = this.b;
        if (b == 1 || b == 2) {
            if (this.b1 == null && (this.G1 instanceof zjd)) {
                this.O0[2].a(false, true);
            }
            this.O0[this.b1 != null ? (char) 2 : (char) 0].setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            djd djdVar = this.O0[2];
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(djdVar, (Property<djd, Float>) property, this.b1 != null ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.O0[0], (Property<djd, Float>) property, this.b1 != null ? 0.0f : 1.0f));
            animatorSet.addListener(new nac(this));
            animatorSet.setInterpolator(m93.g);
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
        int M = (cn.M(9.0f) + layoutParams.width) / 2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.O0[0], (Property<djd, Float>) View.ALPHA, this.b1 == null ? 0.0f : 1.0f));
        djd djdVar2 = this.O0[0];
        Property property2 = View.TRANSLATION_X;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(djdVar2, (Property<djd, Float>) property2, this.b1 != null ? 0.0f : M));
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.O0[1], (Property<djd, Float>) property2, this.b1 == null ? -M : 0.0f));
        animatorSet2.setInterpolator(m93.g);
        animatorSet2.setDuration(200L);
        animatorSet2.addListener(new oac(this));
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
        gac gacVar;
        boolean z2;
        int i3;
        BlendMode blendMode;
        int i4 = Build.VERSION.SDK_INT;
        byte b2 = this.b;
        j8c j8cVar = this.w;
        if (i4 >= 29) {
            if (b2 == 0) {
                i3 = j8cVar != null ? (int) j8cVar.l : getThemedColor(l8c.Ae);
            } else if (b2 == 1) {
                i3 = l8c.C0(l8c.Ae);
                long j = j8cVar.l;
                int i5 = (int) j;
                if (i5 != 0) {
                    i3 = i5;
                }
            } else {
                if (this.G1 instanceof zjd) {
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
                    int C0 = l8c.C0(l8c.ze);
                    long j2 = j8cVar.k;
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
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.I0, (Property<gac, Float>) View.ALPHA, z2 ? 1.0f : 0.0f);
                    c = 4;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.I0, (Property<gac, Float>) View.SCALE_X, z2 ? 1.0f : 0.0f);
                    f = 1.0f;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.I0, (Property<gac, Float>) View.SCALE_Y, z2 ? 1.0f : 0.0f);
                    djd djdVar = this.O0[0];
                    Property property = View.TRANSLATION_X;
                    b = 3;
                    i2 = 5;
                    i = 0;
                    animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(djdVar, (Property<djd, Float>) property, z2 ? cn.M(34.0f) : 0.0f), ObjectAnimator.ofFloat(this.O0[1], (Property<djd, Float>) property, z2 ? -cn.M(34.0f) : 0.0f), ObjectAnimator.ofFloat(this.O0[2], (Property<djd, Float>) property, z2 ? cn.M(34.0f) : 0.0f));
                    this.M0.setDuration(180L);
                    this.M0.addListener(new mac(this, b3));
                    this.M0.setInterpolator(m93.g);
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
                    this.O0[0].setTranslationX(z2 ? cn.M(34.0f) : 0.0f);
                    this.O0[1].setTranslationX(z2 ? -cn.M(34.0f) : 0.0f);
                    this.O0[2].setTranslationX(z2 ? cn.M(34.0f) : 0.0f);
                }
                gacVar = this.J0;
                if (gacVar == null) {
                    int i7 = gacVar.getTag() != null ? 1 : i;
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
                            this.P0[0].setTranslationX(-cn.M(34.0f));
                            this.P0[1].setTranslationX(cn.M(34.0f));
                            return;
                        }
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.N0 = animatorSet4;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.J0, (Property<gac, Float>) View.ALPHA, f);
                        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.J0, (Property<gac, Float>) View.SCALE_X, f);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.J0, (Property<gac, Float>) View.SCALE_Y, f);
                        djd djdVar2 = this.P0[0];
                        Property property2 = View.TRANSLATION_X;
                        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(djdVar2, (Property<djd, Float>) property2, -cn.M(34.0f));
                        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.P0[1], (Property<djd, Float>) property2, cn.M(34.0f));
                        Animator[] animatorArr = new Animator[i2];
                        animatorArr[0] = ofFloat4;
                        animatorArr[1] = ofFloat5;
                        animatorArr[2] = ofFloat6;
                        animatorArr[b] = ofFloat7;
                        animatorArr[c] = ofFloat8;
                        animatorSet4.playTogether(animatorArr);
                        this.N0.setDuration(180L);
                        this.N0.addListener(new mac(this, b));
                        this.N0.setInterpolator(m93.g);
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
        gacVar = this.J0;
        if (gacVar == null) {
        }
    }

    @Override // gx3
    public final void i(long j, long j2) {
    }

    @Override // gx3
    public final void n(long j, long j2) {
    }

    public hbc(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new iac(this);
        this.d = true;
        this.n = 1;
        z7c z7cVar = new z7c(this, 0, false);
        this.W = z7cVar;
        z7c z7cVar2 = new z7c(this, 0, true);
        this.X = z7cVar2;
        z7c z7cVar3 = new z7c(this, 1, false);
        this.Y = z7cVar3;
        z7c z7cVar4 = new z7c(this, 1, true);
        this.Z = z7cVar4;
        this.c0 = -1;
        this.d0 = new t9c(this, (byte) 0);
        this.B0 = new xac[2];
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
        this.X1 = new p45(getParentActivity(), new r39((Object) this, (byte) 20));
        this.Y1 = false;
        this.Z1 = false;
        this.b = (byte) 2;
        this.G1 = obj;
        this.H1 = bitmap;
        this.I1 = z;
        if (obj instanceof zjd) {
            zjd zjdVar = (zjd) obj;
            this.J1 = zjdVar.i;
            TLRPC.TL_wallPaper tL_wallPaper = zjdVar.g;
            this.b1 = tL_wallPaper;
            if (tL_wallPaper != null) {
                float f = zjdVar.h;
                this.q1 = f;
                if (f < 0.0f && !l8c.I.o()) {
                    this.q1 *= -1.0f;
                }
            }
        }
        z7cVar.v = true;
        z7cVar3.v = true;
        z7cVar2.v = true;
        z7cVar4.v = true;
    }

    public hbc(k8c k8cVar) {
        this(k8cVar, false, 0, false, false);
    }
}
