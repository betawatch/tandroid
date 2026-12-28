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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class ple extends e implements yt3, uv7 {
    public mle A0;
    public itf A1;
    public final gle[] B0;
    public Bitmap B1;
    public gle C0;
    public Bitmap C1;
    public FrameLayout D0;
    public float D1;
    public FrameLayout E0;
    public hle E1;
    public zm5 F0;
    public hle F1;
    public AnimatorSet G0;
    public Object G1;
    public final int H;
    public ske H0;
    public Bitmap H1;
    public final int I;
    public uke I0;
    public boolean I1;
    public final int J;
    public uke J0;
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
    public ole N1;
    public final long O;
    public vsf[] O0;
    public long O1;
    public final long P;
    public vsf[] P0;
    public boolean P1;
    public final long Q;
    public final FrameLayout[] Q0;
    public boolean Q1;
    public final float R;
    public final TextView[] R0;
    public boolean R1;
    public final String S;
    public final TextView[] S0;
    public pa9 S1;
    public final int T;
    public final FrameLayout[] T0;
    public r7 T1;
    public long U;
    public qje U0;
    public ValueAnimator U1;
    public dc5 V;
    public nle V0;
    public th8 V1;
    public final oie W;
    public tb6 W0;
    public tke W1;
    public final oie X;
    public zl5 X0;
    public final j05 X1;
    public final oie Y;
    public s01 Y0;
    public boolean Y1;
    public final oie Z;
    public ArrayList Z0;
    public boolean Z1;
    public final wke a;
    public q a0;
    public final HashMap a1;
    public ahd a2;
    public final byte b;
    public int b0;
    public w1d b1;
    public float b2;
    public Scroller c;
    public int c0;
    public w1d c1;
    public float c2;
    public final boolean d;
    public final Runnable d0;
    public w1d d1;
    public float d2;
    public v62 e;
    public boolean e0;
    public int e1;
    public float e2;
    public r7 f;
    public t91 f0;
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
    public final zie j0;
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
    public ti1 m2;
    public int n;
    public ArrayList n0;
    public int n1;
    public float n2;
    public dff o0;
    public int o1;
    public ValueAnimator o2;
    public i8a p0;
    public int p1;
    public UndoView q0;
    public float q1;
    public Drawable r;
    public FrameLayout r0;
    public float r1;
    public int s;
    public kf9 s0;
    public float s1;
    public m82 t0;
    public float t1;
    public qu4 u0;
    public ile u1;
    public xa7 v0;
    public so2 v1;
    public final yie w;
    public boolean w0;
    public AnimatorSet w1;
    public boolean x;
    public a x0;
    public final PorterDuff.Mode x1;
    public final int y;
    public k7 y0;
    public int y1;
    public qke z0;
    public sf0 z1;

    /* JADX WARN: Multi-variable type inference failed */
    public ple(zie zieVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        yie i2;
        this.a = new wke(this);
        this.d = true;
        this.n = 1;
        oie oieVar = new oie(this, 0, false);
        this.W = oieVar;
        oie oieVar2 = new oie(this, 0, true);
        this.X = oieVar2;
        oie oieVar3 = new oie(this, 1, false);
        this.Y = oieVar3;
        oie oieVar4 = new oie(this, 1, true);
        this.Z = oieVar4;
        this.c0 = -1;
        this.d0 = new ike(this, (byte) 0);
        this.B0 = new gle[2];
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
        this.X1 = new j05(getParentActivity(), new afe(this, (byte) 1));
        this.Y1 = false;
        this.Z1 = false;
        this.b = i;
        this.k0 = z3;
        this.j0 = zieVar;
        this.m0 = z;
        this.l0 = z2;
        if (i == 1) {
            i2 = zieVar.i(!z2);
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
            i2 = zieVar.i(false);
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
            aje.M = aje.B0();
            aje.O = true;
            aje.P = true;
            aje.q(zieVar, false, false);
        }
        yv7.e().k(yv7.D4, new Object[0]);
        oieVar.v = true;
        oieVar3.v = true;
        oieVar2.v = true;
        oieVar4.v = true;
    }

    public final void A1() {
        int childCount = this.U0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.U0.getChildAt(i);
            if (childAt instanceof ka8) {
                ((ka8) childAt).w(true);
            }
        }
    }

    @Override // yt3
    public final void H(boolean z) {
        w1();
    }

    @Override // yt3
    public final void T(String str) {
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
        gle gleVar = this.C0;
        byte b = 3;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(gleVar, (Property<gle, Float>) View.SCALE_X, this.D1), ObjectAnimator.ofFloat(this.C0, (Property<gle, Float>) View.SCALE_Y, this.D1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(gleVar, (Property<gle, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.C0, (Property<gle, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.C0, (Property<gle, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.C0, (Property<gle, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.G0.setInterpolator(h63.g);
        this.G0.addListener(new zke(this, b));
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
        w1d w1dVar;
        File file2;
        String str;
        int i2;
        w1d w1dVar2;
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
        rzc c2;
        byte b = 2;
        if (this.O1 < 0) {
            ahd ahdVar = this.a2;
            if (ahdVar != null && ahdVar.level < b1()) {
                getMessagesController().I0().b(this.O1, this.a2, new lke(this, b));
                return;
            } else if (this.a2 == null) {
                return;
            }
        }
        if (!getUserConfig().p() && z) {
            showDialog(new lt8((e) this, 22, true));
            return;
        }
        zie zieVar = aje.I;
        String h = zieVar.h(null, this.K1);
        int i8 = 0;
        String h2 = this.K1 ? zieVar.h(null, false) : h;
        File e = wsf.e(h);
        Object obj3 = this.G1;
        if (obj3 instanceof w1d) {
            Bitmap bitmap = this.C1;
            if (bitmap != null) {
                try {
                    wsf.c(bitmap, Bitmap.CompressFormat.JPEG, e);
                } catch (Exception e2) {
                    tg4.g(e2, true);
                }
            } else {
                ImageReceiver imageReceiver = this.C0.getImageReceiver();
                if (imageReceiver.D() || imageReceiver.q0 != null) {
                    try {
                        wsf.c(imageReceiver.m(), Bitmap.CompressFormat.JPEG, e);
                    } catch (Exception e3) {
                        tg4.g(e3, true);
                    }
                }
                z2 = false;
                if (!z2) {
                    w1d w1dVar3 = (w1d) this.G1;
                    og4.I(this.currentAccount);
                    try {
                        z2 = wsf.a(og4.M(w1dVar3.document, null, true, true), e);
                    } catch (Exception e4) {
                        tg4.g(e4, true);
                        z2 = false;
                    }
                }
                j = 0;
            }
            z2 = true;
            if (!z2) {
            }
            j = 0;
        } else if (obj3 instanceof qtf) {
            w1d w1dVar4 = this.b1;
            if (w1dVar4 == null || w1dVar4.document == null) {
                j = 0;
            } else {
                try {
                    og4.I(this.currentAccount);
                    j = 0;
                    try {
                        etf.e(cp5.c(ctf.b(this.b1)), new hgb(og4.M(this.b1.document, null, true, true), (byte) 4));
                    } catch (Throwable th) {
                        th = th;
                        tg4.g(th, true);
                        z2 = true;
                        z3 = false;
                        i = 4;
                        if (this.K1) {
                        }
                        obj = this.G1;
                        int i9 = 45;
                        if (obj instanceof w1d) {
                        }
                        vie vieVar = new vie();
                        vieVar.a = h2;
                        vieVar.b = h;
                        vieVar.c = str;
                        vieVar.i = this.K1;
                        vieVar.j = this.J1;
                        vieVar.d = i8;
                        vieVar.e = i4;
                        vieVar.f = i3;
                        vieVar.g = i5;
                        vieVar.h = i2;
                        if (this.R1) {
                        }
                        vieVar.k = this.q1;
                        obj2 = this.G1;
                        if (obj2 instanceof qtf) {
                        }
                        j2 = this.O1;
                        vieVar.n = j2;
                        if (j2 != j) {
                        }
                        vieVar.o = z;
                        gj7.w1(this.currentAccount).S4(file2, vieVar, str == null && this.O1 == j, 0L);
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
            if (obj3 instanceof rtf) {
                rtf rtfVar = (rtf) obj3;
                if (rtfVar.b != 0 || "t".equals(rtfVar.a)) {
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
                            File file3 = rtfVar.e;
                            file = file3 != null ? file3 : rtfVar.d;
                        } else {
                            Bitmap createBitmap = Bitmap.createBitmap((int) this.e2, this.H1.getHeight(), Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(createBitmap);
                            i = 4;
                            canvas.translate(-((this.c2 / this.b2) * (this.H1.getWidth() - createBitmap.getWidth())), 0.0f);
                            canvas.drawBitmap(this.H1, 0.0f, 0.0f, (Paint) null);
                            File file4 = new File(og4.B(4), Utilities.b.nextInt() + ".jpg");
                            rtfVar.d = file4;
                            wsf.c(createBitmap, Bitmap.CompressFormat.JPEG, file4);
                            createBitmap.recycle();
                            file = rtfVar.d;
                        }
                        z3 = file.equals(e);
                        if (z3) {
                            z2 = true;
                        } else {
                            try {
                                z2 = wsf.a(file, e);
                            } catch (Exception e6) {
                                e = e6;
                                tg4.g(e, true);
                                z2 = false;
                                if (this.K1) {
                                }
                                obj = this.G1;
                                int i92 = 45;
                                if (obj instanceof w1d) {
                                }
                                vie vieVar2 = new vie();
                                vieVar2.a = h2;
                                vieVar2.b = h;
                                vieVar2.c = str;
                                vieVar2.i = this.K1;
                                vieVar2.j = this.J1;
                                vieVar2.d = i8;
                                vieVar2.e = i4;
                                vieVar2.f = i3;
                                vieVar2.g = i5;
                                vieVar2.h = i2;
                                if (this.R1) {
                                }
                                vieVar2.k = this.q1;
                                obj2 = this.G1;
                                if (obj2 instanceof qtf) {
                                }
                                j2 = this.O1;
                                vieVar2.n = j2;
                                if (j2 != j) {
                                }
                                vieVar2.o = z;
                                gj7.w1(this.currentAccount).S4(file2, vieVar2, str == null && this.O1 == j, 0L);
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
                        tg4.g(e, true);
                        z2 = false;
                        if (this.K1) {
                        }
                        obj = this.G1;
                        int i922 = 45;
                        if (obj instanceof w1d) {
                        }
                        vie vieVar22 = new vie();
                        vieVar22.a = h2;
                        vieVar22.b = h;
                        vieVar22.c = str;
                        vieVar22.i = this.K1;
                        vieVar22.j = this.J1;
                        vieVar22.d = i8;
                        vieVar22.e = i4;
                        vieVar22.f = i3;
                        vieVar22.g = i5;
                        vieVar22.h = i2;
                        if (this.R1) {
                        }
                        vieVar22.k = this.q1;
                        obj2 = this.G1;
                        if (obj2 instanceof qtf) {
                        }
                        j2 = this.O1;
                        vieVar22.n = j2;
                        if (j2 != j) {
                        }
                        vieVar22.o = z;
                        gj7.w1(this.currentAccount).S4(file2, vieVar22, str == null && this.O1 == j, 0L);
                        if (z5) {
                        }
                        z7 = z6;
                        if (z7) {
                        }
                    }
                }
            } else {
                i = 4;
                if (obj3 instanceof yu6) {
                    yu6 yu6Var = (yu6) obj3;
                    TLRPC.Photo photo = yu6Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize y = og4.y(photo.sizes, this.M1, true, null, false);
                        og4.I(this.currentAccount);
                        w = og4.M(y, null, true, true);
                    } else {
                        w = xt5.w(yu6Var.C);
                    }
                    try {
                        z2 = wsf.a(w, e);
                    } catch (Exception e8) {
                        tg4.g(e8, true);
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
                    wsf.c(this.B1, Bitmap.CompressFormat.JPEG, wsf.e(h2));
                    z2 = true;
                } catch (Throwable th3) {
                    tg4.g(th3, true);
                    z2 = false;
                }
            }
            obj = this.G1;
            int i9222 = 45;
            if (obj instanceof w1d) {
                w1dVar = (w1d) obj;
                z4 = z3;
                str = w1dVar.slug;
                file2 = null;
                i3 = 0;
                f = 0.0f;
                i2 = 45;
                z5 = z2;
                i5 = 0;
                i4 = 0;
            } else if (obj instanceof qtf) {
                if ("d".equals(((qtf) obj).a)) {
                    i6 = 0;
                    i7 = 0;
                    str2 = "d";
                    f = 0.0f;
                    i4 = 0;
                } else {
                    w1d w1dVar5 = this.b1;
                    String str3 = w1dVar5 != null ? w1dVar5.slug : "c";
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
                w1dVar = null;
                file2 = null;
            } else {
                f = 0.0f;
                if (obj instanceof rtf) {
                    rtf rtfVar2 = (rtf) obj;
                    String str5 = rtfVar2.a;
                    z4 = z3;
                    file2 = rtfVar2.d;
                    str = str5;
                    i2 = 45;
                    w1dVar = null;
                } else {
                    if (obj instanceof yu6) {
                        yu6 yu6Var2 = (yu6) obj;
                        TLRPC.Photo photo2 = yu6Var2.K;
                        if (photo2 != null) {
                            w1dVar2 = null;
                            TLRPC.PhotoSize y2 = og4.y(photo2.sizes, this.M1, true, null, false);
                            og4.I(this.currentAccount);
                            w2 = og4.M(y2, null, true, true);
                        } else {
                            w1dVar2 = null;
                            w2 = xt5.w(yu6Var2.C);
                        }
                        z4 = z3;
                        file2 = w2;
                        str = "";
                        w1dVar = w1dVar2;
                    } else {
                        z4 = z3;
                        w1dVar = null;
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
            vie vieVar222 = new vie();
            vieVar222.a = h2;
            vieVar222.b = h;
            vieVar222.c = str;
            vieVar222.i = this.K1;
            vieVar222.j = this.J1;
            vieVar222.d = i8;
            vieVar222.e = i4;
            vieVar222.f = i3;
            vieVar222.g = i5;
            vieVar222.h = i2;
            if (this.R1) {
                float f3 = this.s1;
                if (f3 >= f) {
                    vieVar222.k = f3;
                    obj2 = this.G1;
                    if (obj2 instanceof qtf) {
                        qtf qtfVar = (qtf) obj2;
                        String str6 = ("c".equals(str) || "t".equals(str) || "d".equals(str)) ? null : str;
                        float f4 = qtfVar.h;
                        if (f4 < f && !aje.I.o()) {
                            f4 *= -1.0f;
                        }
                        if (qtfVar.k != null && qtfVar.b == i8 && qtfVar.c == i4 && qtfVar.d == i3 && qtfVar.e == i5 && TextUtils.equals(qtfVar.a, str6) && qtfVar.f == i2 && (this.b1 == null || Math.abs(f4 - this.q1) < 0.001f)) {
                            s1d s1dVar = qtfVar.k;
                            vieVar222.l = s1dVar.id;
                            vieVar222.m = s1dVar.access_hash;
                        }
                    }
                    j2 = this.O1;
                    vieVar222.n = j2;
                    if (j2 != j && (c2 = getMessagesController().c2(this.O1)) != null) {
                        vieVar222.t = c2.wallpaper;
                    }
                    vieVar222.o = z;
                    gj7.w1(this.currentAccount).S4(file2, vieVar222, str == null && this.O1 == j, 0L);
                    if (z5) {
                        z6 = true;
                    } else {
                        if (this.O1 != j) {
                            if (file2 == null || getMessagesController().P2 != vieVar222) {
                                z8 = false;
                                sg2.e(this.currentAccount).s(this.O1, null, vieVar222, this.v0, new sd((byte) 10));
                            } else {
                                w1dVar = new w1d();
                                u1d u1dVar = new u1d();
                                w1dVar.settings = u1dVar;
                                u1dVar.intensity = (int) (vieVar222.k * 100.0f);
                                u1dVar.blur = vieVar222.i;
                                u1dVar.motion = vieVar222.j;
                                w1dVar.uploadingImage = file2.getAbsolutePath();
                                Bitmap createBitmap2 = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                                Canvas canvas2 = new Canvas(createBitmap2);
                                float max = Math.max(50.0f / this.C0.getMeasuredWidth(), 50.0f / this.C0.getMeasuredHeight());
                                canvas2.scale(max, max);
                                int measuredHeight = this.C0.getMeasuredHeight();
                                int measuredWidth = this.C0.getMeasuredWidth();
                                gle gleVar = this.C0;
                                if (measuredHeight > measuredWidth) {
                                    f2 = f;
                                    canvas2.translate(f2, (-(gleVar.getMeasuredHeight() - this.C0.getMeasuredWidth())) / 2.0f);
                                } else {
                                    f2 = f;
                                    canvas2.translate((-(gleVar.getMeasuredWidth() - this.C0.getMeasuredHeight())) / 2.0f, f2);
                                }
                                float f5 = this.s1;
                                this.s1 = f2;
                                this.C0.draw(canvas2);
                                this.s1 = f5;
                                Utilities.blurBitmap(createBitmap2, 3);
                                w1dVar.stripedThumb = createBitmap2;
                                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                                vfa.B(this.currentAccount);
                                tL_messageService.random_id = vfa.D();
                                tL_messageService.dialog_id = this.O1;
                                tL_messageService.unread = true;
                                tL_messageService.out = true;
                                int i12 = getUserConfig().i();
                                tL_messageService.id = i12;
                                tL_messageService.local_id = i12;
                                tub O0 = getMessagesController().O0(Long.valueOf(-this.O1));
                                if (pe2.T(O0)) {
                                    pic picVar = new pic();
                                    tL_messageService.from_id = picVar;
                                    picVar.channel_id = O0.id;
                                    pic picVar2 = new pic();
                                    tL_messageService.peer_id = picVar2;
                                    picVar2.channel_id = O0.id;
                                } else {
                                    tic ticVar = new tic();
                                    tL_messageService.from_id = ticVar;
                                    ticVar.user_id = getUserConfig().e();
                                    tic ticVar2 = new tic();
                                    tL_messageService.peer_id = ticVar2;
                                    ticVar2.user_id = this.O1;
                                }
                                tL_messageService.flags |= 256;
                                tL_messageService.date = getConnectionsManager().getCurrentTime();
                                ydc ydcVar = new ydc();
                                tL_messageService.action = ydcVar;
                                ydcVar.wallpaper = w1dVar;
                                ydcVar.for_both = z;
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(new xa7(this.currentAccount, tL_messageService, false, false));
                                new ArrayList().add(tL_messageService);
                                gj7.w1(this.currentAccount).G5(0, this.O1, arrayList);
                                if (this.O1 >= j) {
                                    rzc c22 = getMessagesController().c2(this.O1);
                                    if (c22 != null) {
                                        c22.wallpaper = w1dVar;
                                        yv7.f(this.currentAccount).k(yv7.G0, Long.valueOf(this.O1), c22);
                                    }
                                } else {
                                    vub P0 = getMessagesController().P0(-this.O1);
                                    if (P0 != null) {
                                        P0.wallpaper = w1dVar;
                                        yv7 f6 = yv7.f(this.currentAccount);
                                        z8 = false;
                                        Object[] objArr = new Object[i];
                                        objArr[0] = P0;
                                        objArr[1] = 0;
                                        Boolean bool = Boolean.FALSE;
                                        objArr[2] = bool;
                                        objArr[3] = bool;
                                        f6.k(yv7.V, objArr);
                                    }
                                }
                                z8 = false;
                            }
                            this.i2 = true;
                            ole oleVar = this.N1;
                            if (oleVar != null) {
                                oleVar.a(w1dVar);
                            }
                            finishFragment();
                            z7 = z8;
                            if (z7) {
                                ole oleVar2 = this.N1;
                                if (oleVar2 != null) {
                                    oleVar2.a(w1dVar);
                                }
                                finishFragment();
                                return;
                            }
                            return;
                        }
                        aje.Z = getThemedColor(aje.Wc);
                        aje.I.v("t".equals(vieVar222.c) ? null : vieVar222);
                        z6 = true;
                        aje.t1(true);
                        if (!z4) {
                            xt5.z().N(Utilities.a(e.getAbsolutePath()) + "@100_100");
                        }
                    }
                    z7 = z6;
                    if (z7) {
                    }
                }
            }
            vieVar222.k = this.q1;
            obj2 = this.G1;
            if (obj2 instanceof qtf) {
            }
            j2 = this.O1;
            vieVar222.n = j2;
            if (j2 != j) {
                vieVar222.t = c2.wallpaper;
            }
            vieVar222.o = z;
            gj7.w1(this.currentAccount).S4(file2, vieVar222, str == null && this.O1 == j, 0L);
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
        if (obj instanceof w1d) {
        }
        vie vieVar2222 = new vie();
        vieVar2222.a = h2;
        vieVar2222.b = h;
        vieVar2222.c = str;
        vieVar2222.i = this.K1;
        vieVar2222.j = this.J1;
        vieVar2222.d = i8;
        vieVar2222.e = i4;
        vieVar2222.f = i3;
        vieVar2222.g = i5;
        vieVar2222.h = i2;
        if (this.R1) {
        }
        vieVar2222.k = this.q1;
        obj2 = this.G1;
        if (obj2 instanceof qtf) {
        }
        j2 = this.O1;
        vieVar2222.n = j2;
        if (j2 != j) {
        }
        vieVar2222.o = z;
        gj7.w1(this.currentAccount).S4(file2, vieVar2222, str == null && this.O1 == j, 0L);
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
        aje.o();
        yv7.e().n(this, yv7.I4);
        yie yieVar = this.w;
        if (b == 1) {
            if (this.l0) {
                yieVar.c = this.y;
                yieVar.d = this.H;
                yieVar.e = this.I;
                yieVar.f = this.J;
                yieVar.g = this.K;
                yieVar.h = this.L;
                yieVar.i = this.M;
                yieVar.j = this.N;
                yieVar.k = this.O;
                yieVar.l = this.P;
                yieVar.m = this.Q;
                yieVar.n = this.T;
                yieVar.o = this.S;
                yieVar.p = this.R;
            }
            aje.y1(this.j0, false, true, false, false, false);
        } else {
            if (yieVar != null) {
                aje.y1(this.j0, false, this.m0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).W(false, false);
            if (this.m0) {
                zie zieVar = this.j0;
                if (zieVar.b != null && aje.H.get(zieVar.k()) == null) {
                    new File(zieVar.b).delete();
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
        nm.p2(colorMatrix, 0.94f);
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
            yie yieVar = this.w;
            if (yieVar.c == this.y && yieVar.d == this.H && yieVar.e == this.I && yieVar.f == this.J && yieVar.g == this.K && yieVar.h == this.L && yieVar.i == this.M && yieVar.j == this.N && yieVar.k == this.O && yieVar.l == this.P && yieVar.m == this.Q && Math.abs(yieVar.p - this.R) <= 0.001f && yieVar.n == this.T) {
                String str = yieVar.o;
                w1d w1dVar = this.b1;
                if (str.equals(w1dVar != null ? w1dVar.slug : "")) {
                    if (this.b1 != null) {
                        if (yieVar.q == this.J1) {
                        }
                    }
                }
            }
            if (!z) {
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ki6.M0(2131745506, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131745507, null);
            alertDialog$Builder.j(ki6.M0(2131745508, null), new kke(this, (byte) 3));
            alertDialog$Builder.g(ki6.M0(2131747145, null), new kke(this, (byte) 4));
            showDialog(zeVar);
            return false;
        }
        return true;
    }

    public final void a1() {
        int themedColor;
        v62 v62Var = this.e;
        int i = 0;
        if (v62Var != null) {
            v62Var.I(getThemedColor(aje.A8));
            this.e.O(getThemedColor(aje.y8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(aje.X5)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        ske skeVar = this.H0;
        if (skeVar != null) {
            skeVar.invalidate();
        }
        if (this.u1 != null) {
            jr5 jr5Var = this.parentLayout;
            if (jr5Var == null || jr5Var.getBottomSheet() == null) {
                setNavigationBarColor(getThemedColor(aje.b5));
            } else {
                this.parentLayout.getBottomSheet().E(getThemedColor(aje.b5));
                if (this.b == 2 && this.O1 != 0) {
                    this.parentLayout.getBottomSheet().u0(-16777216);
                }
            }
        }
        if (this.O0 != null) {
            int i2 = 0;
            while (true) {
                vsf[] vsfVarArr = this.O0;
                if (i2 >= vsfVarArr.length) {
                    break;
                }
                vsf vsfVar = vsfVarArr[i2];
                if (vsfVar != null) {
                    vsfVar.invalidate();
                }
                i2++;
            }
        }
        if (this.P0 != null) {
            while (true) {
                vsf[] vsfVarArr2 = this.P0;
                if (i >= vsfVarArr2.length) {
                    break;
                }
                vsf vsfVar2 = vsfVarArr2[i];
                if (vsfVar2 != null) {
                    vsfVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.j2;
        if (textView != null) {
            cke.X(textView, aje.A6, this.a);
        }
        q qVar = this.a0;
        if (qVar != null) {
            qVar.invalidate();
        }
        qu4 qu4Var = this.u0;
        if (qu4Var != null) {
            qu4Var.updateColors();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.c5));
        hashSet.add(Integer.valueOf(aje.b5));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.Yb));
        hashSet.add(Integer.valueOf(aje.Zd));
        hashSet.add(Integer.valueOf(aje.dc));
        hashSet.add(Integer.valueOf(aje.Yd));
        hashSet.add(Integer.valueOf(aje.Qb));
        hashSet.add(Integer.valueOf(aje.Ld));
        hashSet.add(Integer.valueOf(aje.Ob));
        hashSet.add(Integer.valueOf(aje.Jd));
        hashSet.add(Integer.valueOf(aje.Lb));
        hashSet.add(Integer.valueOf(aje.Fd));
        hashSet.add(Integer.valueOf(aje.dd));
        hashSet.add(Integer.valueOf(aje.xb));
        hashSet.add(Integer.valueOf(aje.wb));
        hashSet.add(Integer.valueOf(aje.vb));
        hashSet.add(Integer.valueOf(aje.ub));
        hashSet.add(Integer.valueOf(aje.Qc));
        hashSet.add(Integer.valueOf(aje.Pc));
        hashSet.add(Integer.valueOf(aje.nb));
        hashSet.add(Integer.valueOf(aje.mb));
        hashSet.add(Integer.valueOf(aje.lb));
        hashSet.add(Integer.valueOf(aje.na));
        hashSet.add(Integer.valueOf(aje.Oc));
        hashSet.add(Integer.valueOf(aje.la));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.Ej));
        hashSet.add(Integer.valueOf(aje.Cj));
        hashSet.add(Integer.valueOf(aje.De));
        hashSet.add(Integer.valueOf(aje.Ee));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.v8));
    }

    public final int b1() {
        return pe2.U(this.currentAccount, -this.O1) ? getMessagesController().r4.w2.f() : getMessagesController().r4.o2.f();
    }

    public final ArrayList c1() {
        v20 v20Var = new v20(this, (byte) 22);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.o0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.m8));
        arrayList.add(new eke(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.w8));
        arrayList.add(new eke(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.x8));
        arrayList.add(new eke(this.x0, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, aje.A8));
        arrayList.add(new eke(this.x0, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, aje.y8));
        q qVar = this.a0;
        if (qVar != null) {
            r7 r7Var = qVar.M;
            EditTextBoldCursor[] editTextBoldCursorArr = qVar.I;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new eke(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.F6));
                arrayList.add(new eke(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.e6));
                arrayList.add(new eke(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.f6));
            }
            arrayList.add(new eke(qVar.J, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.C5));
            if (r7Var != null) {
                v20 v20Var2 = new v20(qVar, (byte) 5);
                arrayList.add(new eke(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var2, aje.A6));
                arrayList.add(new eke(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var2, aje.y8));
                arrayList.add(new eke(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var2, aje.z8));
                arrayList.add(new eke(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var2, aje.A8));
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
            oie oieVar = this.W;
            oie oieVar2 = this.Y;
            arrayList.add(new eke(this.z0, 0, new Class[]{od2.class}, (Paint) null, new Drawable[]{oieVar, oieVar2}, (dke) null, aje.ob));
            arrayList.add(new eke(this.z0, 0, new Class[]{od2.class}, (Paint) null, new Drawable[]{oieVar, oieVar2}, (dke) null, aje.pb));
            arrayList.add(new eke(this.z0, 0, new Class[]{od2.class}, (Paint) null, new Drawable[]{oieVar, oieVar2}, (dke) null, aje.qb));
            arrayList.add(new eke(this.z0, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Hd));
            arrayList.add(new eke(this.z0, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Nb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((eke) arrayList.get(i6)).n = this.a;
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (r7.pattern == false) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0f9d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0e08  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0744  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x082f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x08b0  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x08f8  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0908 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x08c9  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0910 A[EDGE_INSN: B:245:0x0910->B:246:0x0910 BREAK  A[LOOP:2: B:195:0x082b->B:222:0x0908], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0914  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0a3a  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0d9a  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0da4  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0a47  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0a37  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0827  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01a4 A[LOOP:0: B:44:0x01a0->B:46:0x01a4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01cf A[EDGE_INSN: B:47:0x01cf->B:48:0x01cf BREAK  A[LOOP:0: B:44:0x01a0->B:46:0x01a4], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0e05  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0e45  */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v20 */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        boolean z;
        jr5 jr5Var;
        final byte b;
        byte b2;
        int i;
        gle[] gleVarArr;
        boolean z2;
        int i2;
        String str;
        float f;
        int i3;
        int i4;
        Object obj;
        int i5;
        byte b3;
        int i6;
        final int i7;
        wke wkeVar;
        byte b4;
        Rect rect;
        final int i8;
        FrameLayout.LayoutParams e;
        float f2;
        float f3;
        ViewGroup[] viewGroupArr;
        ?? r15;
        final byte b5;
        jr5 jr5Var2;
        int i9;
        this.W.p = getResourceProvider();
        this.X.p = getResourceProvider();
        this.Y.p = getResourceProvider();
        this.Z.p = getResourceProvider();
        byte b6 = 1;
        this.hasOwnBackground = true;
        ile ileVar = this.u1;
        byte b7 = 0;
        boolean z3 = (ileVar == null || this.O1 == 0) ? false : true;
        this.Q1 = z3;
        if (z3) {
            Object obj2 = this.G1;
            if (!(obj2 instanceof rtf)) {
                if (obj2 instanceof w1d) {
                    w1d w1dVar = (w1d) obj2;
                    if (w1dVar.document != null) {
                    }
                }
            }
            z = true;
            this.R1 = z;
            if (z) {
                this.t1 = ileVar.a() ? 1.0f : 0.0f;
            }
            jr5Var = this.parentLayout;
            if (jr5Var != null && ((ActionBarLayout) jr5Var).y()) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.r0 = new FrameLayout(context);
            b = 3;
            if (this.R1 && fna.Q < 3) {
                nm.i3(new ike(this, b), 2000L);
            }
            this.actionBar.y().a(0, R.drawable.outline_header_search).M().K(new dle()).setSearchFieldHint(ki6.L0(2131745398));
            this.actionBar.setBackButtonDrawable(new l87());
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitle(ki6.L0(2131743621));
            j1b j1bVar = new j1b((byte) 7, context, this);
            this.r0 = j1bVar;
            cke.h(aje.X5, getResourceProvider(), j1bVar);
            this.r0.addView(this.actionBar, nqh.c(-2.0f, -1));
            kf9 kf9Var = new kf9(context);
            this.s0 = kf9Var;
            kf9Var.setVerticalScrollBarEnabled(true);
            this.s0.setItemAnimator(null);
            this.s0.setLayoutAnimation(null);
            this.s0.setLayoutManager(new tb6(1, false));
            final byte b8 = 2;
            this.s0.setVerticalScrollbarPosition(!ki6.a0 ? 1 : 2);
            kf9 kf9Var2 = this.s0;
            b2 = this.b;
            kf9Var2.setPadding(0, 0, 0, nm.M(b2 == 0 ? 12.0f : 0.0f));
            this.s0.setOnItemClickListener(new l5(b7));
            this.r0.addView(this.s0, nqh.e(-1, -1, 51));
            qu4 qu4Var = new qu4(context, this.resourceProvider);
            this.u0 = qu4Var;
            qu4Var.setImageResource(R.drawable.floating_pencil);
            this.r0.addView(this.u0, qu4.b());
            m82 m82Var = new m82(context);
            this.t0 = m82Var;
            this.s0.setAdapter(m82Var);
            final byte b9 = 4;
            this.y0 = new k7(b9, context, this);
            this.A0 = new mle(this, context);
            this.x0 = createActionBar(context);
            if (nm.S1()) {
                this.x0.setOccupyStatusBar(false);
            }
            this.x0.setBackButtonDrawable(new ff0(false));
            this.x0.setActionBarMenuOnItemClick(new uv8(this, (byte) 22));
            i = 0;
            while (true) {
                gleVarArr = this.B0;
                if (i < 2) {
                    break;
                }
                gleVarArr[i] = new gle(this, (Activity) getContext());
                this.y0.addView(gleVarArr[i], nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                i++;
            }
            gle gleVar = gleVarArr[0];
            this.C0 = gleVar;
            gleVar.setVisibility(0);
            gleVarArr[1].setVisibility(8);
            if (b2 == 2) {
                this.C0.getImageReceiver().k1 = new kke(this, b7);
            }
            z2 = this.A0.e;
            zie zieVar = this.j0;
            if (!z2) {
                this.x0.setTitle("Telegram Beta Chat");
                this.x0.setSubtitle(ki6.G(505, "Members", new Object[0]));
            } else if (b2 == 2) {
                long j = this.O1;
                a aVar = this.x0;
                if (j != 0) {
                    aVar.setTitle(ki6.L0(2131742298));
                } else {
                    aVar.setTitle(ki6.L0(2131753695));
                }
                r6 y = this.x0.y();
                Object obj3 = this.G1;
                if ((obj3 instanceof rtf) && ((rtf) obj3).e != null) {
                    y.a(7, R.drawable.msg_header_draw);
                }
                if (this.O1 == 0) {
                    boolean z4 = y21.a;
                    Object obj4 = this.G1;
                    if (((obj4 instanceof qtf) && !"d".equals(((qtf) obj4).a)) || (this.G1 instanceof w1d)) {
                        y.a(5, R.drawable.msg_header_share);
                    }
                }
                if (this.O1 != 0 && this.Q1) {
                    pa9 pa9Var = new pa9(R.raw.sun, nm.M(28.0f), nm.M(28.0f), true, null);
                    this.S1 = pa9Var;
                    this.T1 = y.c(6, pa9Var);
                    this.S1.h = true;
                    ile ileVar2 = this.u1;
                    if (ileVar2 == null || ileVar2.a()) {
                        this.S1.I(35);
                        this.S1.L(36);
                    } else {
                        this.S1.L(0);
                        this.S1.I(0);
                    }
                    this.S1.d0 = true;
                    int t0 = aje.t0(aje.D9);
                    this.S1.M(t0, "Sunny");
                    this.S1.M(t0, "Path 6");
                    this.S1.M(t0, "Path");
                    this.S1.M(t0, "Path 5");
                    this.S1.j();
                }
            } else if (b2 == 1) {
                r6 y2 = this.x0.y();
                this.f = y2.d(4, ki6.L0(2131745508));
                v62 v62Var = new v62(this, context, y2);
                this.e = v62Var;
                v62Var.setSubMenuOpenSide(1);
                this.e.g(2, ki6.L0(2131751939));
                this.e.g(1, ki6.L0(2131751938));
                this.e.g(3, ki6.L0(2131751937));
                v62 v62Var2 = this.e;
                v62Var2.V = false;
                v62Var2.setForceSmoothKeyboard(true);
                this.x0.addView(this.e, nqh.d(-2, -1.0f, 51, nm.S1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
                this.e.setOnClickListener(new View.OnClickListener(this) { // from class: jke
                    public final /* synthetic */ ple b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b10 = b8;
                        ple pleVar = this.b;
                        switch (b10) {
                            case 0:
                                pleVar.X0(false);
                                break;
                            case 1:
                                pleVar.h1();
                                break;
                            case 2:
                                pleVar.e.U(null, null);
                                break;
                            case 3:
                                pleVar.W0(false);
                                break;
                            default:
                                pleVar.W0(true);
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
                int i10 = aje.u8;
                cke.X(textView2, i10, getResourceProvider());
                this.h.setTypeface(nm.o());
                this.h.setText(ki6.L0(2131751938));
                Drawable mutate = context.getResources().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                cke.x(this.h, mutate, i10, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                this.h.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
                this.h.setCompoundDrawablePadding(nm.M(4.0f));
                this.h.setPadding(0, 0, nm.M(10.0f), 0);
                this.e.addView(this.h, nqh.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 1.0f));
            } else {
                TLRPC.TL_theme tL_theme = zieVar.J;
                String l = tL_theme != null ? tL_theme.title : zieVar.l();
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf >= 0) {
                    l = l.substring(0, lastIndexOf);
                }
                this.x0.setTitle(l);
                TLRPC.TL_theme tL_theme2 = zieVar.J;
                if (tL_theme2 == null || (i2 = tL_theme2.installs_count) <= 0) {
                    this.x0.setSubtitle(ki6.w((System.currentTimeMillis() / 1000) - 3600, null));
                } else {
                    this.x0.setSubtitle(ki6.G(i2, "ThemeInstallCount", new Object[0]));
                }
            }
            this.z0 = new qke(this, context);
            rke rkeVar = new rke(this);
            rkeVar.C = false;
            this.z0.setItemAnimator(rkeVar);
            this.z0.setVerticalScrollBarEnabled(true);
            this.z0.setOverScrollMode(2);
            qke qkeVar = this.z0;
            if (b2 != 2) {
                str = "d";
                qkeVar.setPadding(0, nm.M(4.0f), 0, (nm.M(72 + ((this.P1 || this.O1 <= 0) ? 0 : 58)) - 12) + (e1() ? nm.n : 0));
            } else {
                str = "d";
                if (b2 == 1) {
                    qkeVar.setPadding(0, nm.M(4.0f), 0, nm.M(16.0f));
                } else {
                    qkeVar.setPadding(0, nm.M(4.0f), 0, nm.M(4.0f));
                }
            }
            this.z0.setClipToPadding(false);
            this.z0.setLayoutManager(new tb6(1, true));
            this.z0.setVerticalScrollbarPosition(!ki6.a0 ? 1 : 2);
            k7 k7Var = this.y0;
            qke qkeVar2 = this.z0;
            if (b2 != 1) {
                k7Var.addView(qkeVar2, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 273.0f));
                this.z0.setOnItemClickListener(new kke(this, b6));
                f = 16.0f;
                i3 = -1;
            } else {
                f = 16.0f;
                i3 = -1;
                k7Var.addView(qkeVar2, nqh.e(-1, -1, 51));
            }
            this.z0.setOnScrollListener(new hsa(this, (byte) 10));
            this.y0.addView(this.x0, nqh.c(-2.0f, i3));
            itf itfVar = new itf(context);
            this.A1 = itfVar;
            itfVar.n = new kke(this, b8);
            yie yieVar = this.w;
            if (b2 != 1 || b2 == 2) {
                if (b2 != 2) {
                    ske skeVar = new ske(this, context, e1());
                    this.H0 = skeVar;
                    skeVar.setWillNotDraw(false);
                    i4 = 2;
                    this.H0.setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(12.0f) + (e1() ? nm.n : 0));
                    this.y0.addView(this.H0, nqh.e(-1, 0, 81));
                    hle hleVar = new hle(this, context);
                    this.E1 = hleVar;
                    cxh.b(hleVar, 0.033f, 1.2f);
                    u1(false);
                    this.E1.setOnClickListener(new View.OnClickListener(this) { // from class: jke
                        public final /* synthetic */ ple b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b10 = b;
                            ple pleVar = this.b;
                            switch (b10) {
                                case 0:
                                    pleVar.X0(false);
                                    break;
                                case 1:
                                    pleVar.h1();
                                    break;
                                case 2:
                                    pleVar.e.U(null, null);
                                    break;
                                case 3:
                                    pleVar.W0(false);
                                    break;
                                default:
                                    pleVar.W0(true);
                                    break;
                            }
                        }
                    });
                    if (this.O1 <= 0 || this.P1 || this.v0 != null) {
                        this.H0.addView(this.E1, nqh.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    } else {
                        hle hleVar2 = new hle(this, context);
                        this.F1 = hleVar2;
                        cxh.b(hleVar2, 0.033f, 1.2f);
                        qzc b22 = getMessagesController().b2(Long.valueOf(this.O1));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
                        if (!getUserConfig().p()) {
                            spannableStringBuilder.append((CharSequence) "l ");
                            spannableStringBuilder.setSpan(new so2(R.drawable.msg_mini_lock3), 0, 1, 33);
                        }
                        spannableStringBuilder.append((CharSequence) ki6.Z(2131754164, n6f.r(b22)));
                        this.F1.c(spannableStringBuilder);
                        try {
                            hle hleVar3 = this.F1;
                            hleVar3.c(nz3.l(hleVar3.a(), this.F1.a.g(), false));
                        } catch (Exception unused) {
                        }
                        this.F1.setOnClickListener(new View.OnClickListener(this) { // from class: jke
                            public final /* synthetic */ ple b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b10 = b9;
                                ple pleVar = this.b;
                                switch (b10) {
                                    case 0:
                                        pleVar.X0(false);
                                        break;
                                    case 1:
                                        pleVar.h1();
                                        break;
                                    case 2:
                                        pleVar.e.U(null, null);
                                        break;
                                    case 3:
                                        pleVar.W0(false);
                                        break;
                                    default:
                                        pleVar.W0(true);
                                        break;
                                }
                            }
                        });
                        this.H0.addView(this.E1, nqh.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 58.0f));
                        this.H0.addView(this.F1, nqh.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    }
                    if (this.R1) {
                        th8 th8Var = new th8(this, (Activity) getContext());
                        this.V1 = th8Var;
                        th8Var.setPadding(nm.M(f), nm.M(f), nm.M(f), nm.M(f));
                        this.y0.addView(this.V1, nqh.e(yv7.y3, 76, 49));
                        tke tkeVar = new tke(getContext(), 3);
                        this.W1 = tkeVar;
                        tkeVar.c(this.s1);
                        this.W1.b();
                        tke tkeVar2 = this.W1;
                        tkeVar2.h = new lke(this, b7);
                        this.V1.addView(tkeVar2);
                        ile ileVar3 = this.u1;
                        if (ileVar3 != null) {
                            this.W1.setVisibility(ileVar3.a() ? 0 : 8);
                            this.W1.setAlpha(this.u1.a() ? 1.0f : 0.0f);
                            this.W1.c(this.u1.a() ? this.s1 : 0.0f);
                        }
                    }
                } else {
                    i4 = 2;
                }
                Rect rect2 = new Rect();
                Drawable e2 = h50.e(context, R.drawable.sheet_shadow_round);
                this.r = e2;
                e2.getPadding(rect2);
                Drawable drawable = this.r;
                int themedColor = getThemedColor(aje.X5);
                this.s = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                g59.o(new TextPaint(1), nm.M(14.0f));
                obj = this.G1;
                if (b2 != 1 || (obj instanceof qtf)) {
                    if ((obj instanceof qtf) || !str.equals(((qtf) obj).a)) {
                        i5 = 3;
                        String[] strArr = new String[i5];
                        int[] iArr = new int[i5];
                        this.O0 = new vsf[i5];
                        if (i5 != 0) {
                            this.D0 = new FrameLayout(context);
                            if (b2 == 1 || (this.G1 instanceof qtf)) {
                                strArr[0] = ki6.L0(2131753699);
                                strArr[1] = ki6.L0(2131753696);
                                strArr[i4] = ki6.L0(2131753697);
                            } else {
                                strArr[0] = ki6.L0(2131753704);
                                strArr[1] = ki6.L0(2131753697);
                            }
                            int i11 = 0;
                            i6 = 0;
                            while (i11 < i5) {
                                byte b10 = b6;
                                int i12 = i11;
                                int ceil = (int) Math.ceil(r9.measureText(strArr[i11]));
                                iArr[i12] = ceil;
                                i6 = Math.max(i6, ceil);
                                i11 = i12 + 1;
                                b6 = b10;
                            }
                            b3 = b6;
                            uke ukeVar = new uke(this, context, (byte) 0);
                            this.I0 = ukeVar;
                            ukeVar.setWillNotDraw(false);
                            this.I0.setVisibility(this.g1 != 0 ? 0 : 4);
                            this.I0.setScaleX(this.g1 != 0 ? 1.0f : 0.1f);
                            this.I0.setScaleY(this.g1 != 0 ? 1.0f : 0.1f);
                            this.I0.setAlpha(this.g1 != 0 ? 1.0f : 0.0f);
                            this.I0.setTag(this.g1 != 0 ? Integer.valueOf(b3) : null);
                            this.D0.addView(this.I0, nqh.e(48, 48, 17));
                            this.I0.setOnClickListener(new vke(this, (byte) 0));
                            ImageView imageView = new ImageView(context);
                            this.K0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.K0.setImageResource(R.drawable.bg_rotate_large);
                            this.I0.addView(this.K0, nqh.e(-2, -2, 17));
                        } else {
                            b3 = 1;
                            i6 = 0;
                        }
                        i7 = 0;
                        while (true) {
                            wkeVar = this.a;
                            if (i7 >= i5) {
                                break;
                            }
                            this.O0[i7] = new vsf(context, ((b2 == b3 || (this.G1 instanceof qtf)) && i7 == 0) ? false : true, this.C0, wkeVar);
                            this.O0[i7].setBackgroundColor(this.e1);
                            vsf vsfVar = this.O0[i7];
                            String str2 = strArr[i7];
                            int i13 = iArr[i7];
                            vsfVar.h = str2;
                            vsfVar.n = i13;
                            vsfVar.r = i6;
                            int i14 = 1;
                            if (b2 != 1) {
                                if (this.G1 instanceof qtf) {
                                    i14 = 1;
                                } else {
                                    vsfVar.a(i7 == 0 ? this.K1 : this.J1, false);
                                    int M = nm.M(56.0f) + i6;
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, -2);
                                    layoutParams.gravity = 17;
                                    if (i5 != 3) {
                                        if (i7 == 0 || i7 == 2) {
                                            layoutParams.leftMargin = nm.M(10.0f) + (M / 2);
                                        } else {
                                            layoutParams.rightMargin = nm.M(10.0f) + (M / 2);
                                        }
                                    } else if (i7 == 1) {
                                        layoutParams.leftMargin = nm.M(10.0f) + (M / 2);
                                    } else {
                                        layoutParams.rightMargin = nm.M(10.0f) + (M / 2);
                                    }
                                    this.D0.addView(this.O0[i7], layoutParams);
                                    final vsf vsfVar2 = this.O0[i7];
                                    final byte b11 = 0;
                                    vsfVar2.setOnClickListener(new View.OnClickListener(this) { // from class: mke
                                        public final /* synthetic */ ple b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b12 = b11;
                                            vsf vsfVar3 = vsfVar2;
                                            int i15 = i7;
                                            ple pleVar = this.b;
                                            switch (b12) {
                                                case 0:
                                                    byte b13 = pleVar.b;
                                                    FrameLayout[] frameLayoutArr = pleVar.Q0;
                                                    if (pleVar.D0.getAlpha() == 1.0f && pleVar.w1 == null) {
                                                        if ((b13 != 1 && !(pleVar.G1 instanceof qtf)) || i15 != 2) {
                                                            if (i15 != 1 || (b13 != 1 && !(pleVar.G1 instanceof qtf))) {
                                                                if (!(pleVar.G1 instanceof qtf)) {
                                                                    if (b13 != 1) {
                                                                        vsfVar3.a(!vsfVar3.w, true);
                                                                        boolean z5 = vsfVar3.w;
                                                                        if (i15 != 0) {
                                                                            pleVar.J1 = z5;
                                                                            pleVar.A1.b(z5);
                                                                            pleVar.V0();
                                                                            break;
                                                                        } else {
                                                                            pleVar.K1 = z5;
                                                                            if (z5) {
                                                                                pleVar.C0.getImageReceiver().Y0 = true;
                                                                            }
                                                                            pleVar.v1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    pleVar.s1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (pleVar.O0[1].w) {
                                                                    pleVar.d1 = pleVar.b1;
                                                                    pleVar.C0.setImageDrawable(null);
                                                                    pleVar.b1 = null;
                                                                    pleVar.J1 = false;
                                                                    pleVar.w1();
                                                                    pleVar.V0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b13 == 1) {
                                                                            pleVar.s1(0, true, true);
                                                                        } else {
                                                                            pleVar.s1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    pleVar.m1(pleVar.d1 != null ? -1 : 0);
                                                                    if (b13 == 1) {
                                                                        pleVar.s1(1, true, true);
                                                                    } else {
                                                                        pleVar.s1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                pleVar.O0[1].a(pleVar.b1 != null, true);
                                                                pleVar.A1();
                                                                pleVar.U0.n1();
                                                                pleVar.y1();
                                                                break;
                                                            }
                                                        } else {
                                                            vsfVar3.a(!vsfVar3.w, true);
                                                            boolean z6 = vsfVar3.w;
                                                            pleVar.J1 = z6;
                                                            pleVar.A1.b(z6);
                                                            pleVar.V0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (pleVar.E0.getAlpha() == 1.0f && i15 == 0) {
                                                        vsfVar3.a(!vsfVar3.w, true);
                                                        pleVar.w.i = vsfVar3.w;
                                                        aje.s1(true, true);
                                                        pleVar.z0.n1();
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
                                    i4 = 2;
                                    b3 = 1;
                                }
                            }
                            if (i7 == i14) {
                                vsfVar.a((this.b1 == null && (yieVar == null || TextUtils.isEmpty(yieVar.o))) ? false : true, false);
                            } else if (i7 == i4) {
                                vsfVar.a(this.J1, false);
                            }
                            int M2 = nm.M(56.0f) + i6;
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(M2, -2);
                            layoutParams2.gravity = 17;
                            if (i5 != 3) {
                            }
                            this.D0.addView(this.O0[i7], layoutParams2);
                            final vsf vsfVar22 = this.O0[i7];
                            final byte b112 = 0;
                            vsfVar22.setOnClickListener(new View.OnClickListener(this) { // from class: mke
                                public final /* synthetic */ ple b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b12 = b112;
                                    vsf vsfVar3 = vsfVar22;
                                    int i15 = i7;
                                    ple pleVar = this.b;
                                    switch (b12) {
                                        case 0:
                                            byte b13 = pleVar.b;
                                            FrameLayout[] frameLayoutArr = pleVar.Q0;
                                            if (pleVar.D0.getAlpha() == 1.0f && pleVar.w1 == null) {
                                                if ((b13 != 1 && !(pleVar.G1 instanceof qtf)) || i15 != 2) {
                                                    if (i15 != 1 || (b13 != 1 && !(pleVar.G1 instanceof qtf))) {
                                                        if (!(pleVar.G1 instanceof qtf)) {
                                                            if (b13 != 1) {
                                                                vsfVar3.a(!vsfVar3.w, true);
                                                                boolean z5 = vsfVar3.w;
                                                                if (i15 != 0) {
                                                                    pleVar.J1 = z5;
                                                                    pleVar.A1.b(z5);
                                                                    pleVar.V0();
                                                                    break;
                                                                } else {
                                                                    pleVar.K1 = z5;
                                                                    if (z5) {
                                                                        pleVar.C0.getImageReceiver().Y0 = true;
                                                                    }
                                                                    pleVar.v1();
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            pleVar.s1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                            break;
                                                        }
                                                    } else {
                                                        if (pleVar.O0[1].w) {
                                                            pleVar.d1 = pleVar.b1;
                                                            pleVar.C0.setImageDrawable(null);
                                                            pleVar.b1 = null;
                                                            pleVar.J1 = false;
                                                            pleVar.w1();
                                                            pleVar.V0();
                                                            if (frameLayoutArr[1].getVisibility() == 0) {
                                                                if (b13 == 1) {
                                                                    pleVar.s1(0, true, true);
                                                                } else {
                                                                    pleVar.s1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                                }
                                                            }
                                                        } else {
                                                            pleVar.m1(pleVar.d1 != null ? -1 : 0);
                                                            if (b13 == 1) {
                                                                pleVar.s1(1, true, true);
                                                            } else {
                                                                pleVar.s1(i15, frameLayoutArr[i15].getVisibility() != 0, true);
                                                            }
                                                        }
                                                        pleVar.O0[1].a(pleVar.b1 != null, true);
                                                        pleVar.A1();
                                                        pleVar.U0.n1();
                                                        pleVar.y1();
                                                        break;
                                                    }
                                                } else {
                                                    vsfVar3.a(!vsfVar3.w, true);
                                                    boolean z6 = vsfVar3.w;
                                                    pleVar.J1 = z6;
                                                    pleVar.A1.b(z6);
                                                    pleVar.V0();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (pleVar.E0.getAlpha() == 1.0f && i15 == 0) {
                                                vsfVar3.a(!vsfVar3.w, true);
                                                pleVar.w.i = vsfVar3.w;
                                                aje.s1(true, true);
                                                pleVar.z0.n1();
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
                            this.P0 = new vsf[2];
                            this.E0 = new FrameLayout(context);
                            String[] strArr2 = {ki6.L0(2131753706), ki6.L0(2131753699)};
                            int i15 = 0;
                            int i16 = 0;
                            for (int i17 = 2; i15 < i17; i17 = 2) {
                                int ceil2 = (int) Math.ceil(r9.measureText(strArr2[i15]));
                                iArr2[i15] = ceil2;
                                i16 = Math.max(i16, ceil2);
                                i15++;
                                rect2 = rect2;
                            }
                            rect = rect2;
                            if (yieVar != null) {
                                uke ukeVar2 = new uke(this, context, (byte) 1);
                                this.J0 = ukeVar2;
                                ukeVar2.setWillNotDraw(false);
                                this.J0.setVisibility(yieVar.f != 0 ? 0 : 4);
                                this.J0.setScaleX(yieVar.f != 0 ? 1.0f : 0.1f);
                                this.J0.setScaleY(yieVar.f != 0 ? 1.0f : 0.1f);
                                this.J0.setAlpha(yieVar.f != 0 ? 1.0f : 0.0f);
                                this.E0.addView(this.J0, nqh.e(48, 48, 17));
                                this.J0.setOnClickListener(new vke(this, (byte) 1));
                                ImageView imageView2 = new ImageView(context);
                                this.L0 = imageView2;
                                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                                this.L0.setImageResource(R.drawable.bg_rotate_large);
                                this.J0.addView(this.L0, nqh.e(-2, -2, 17));
                                final int i18 = 0;
                                while (i18 < 2) {
                                    this.P0[i18] = new vsf(context, i18 == 0, this.C0, wkeVar);
                                    vsf vsfVar3 = this.P0[i18];
                                    String str3 = strArr2[i18];
                                    int i19 = iArr2[i18];
                                    vsfVar3.h = str3;
                                    vsfVar3.n = i19;
                                    vsfVar3.r = i16;
                                    if (i18 == 0) {
                                        vsfVar3.a(yieVar.i, false);
                                    }
                                    int M3 = nm.M(56.0f) + i16;
                                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(M3, -2);
                                    layoutParams3.gravity = 17;
                                    if (i18 == 1) {
                                        layoutParams3.leftMargin = nm.M(10.0f) + (M3 / 2);
                                    } else {
                                        layoutParams3.rightMargin = nm.M(10.0f) + (M3 / 2);
                                    }
                                    this.E0.addView(this.P0[i18], layoutParams3);
                                    final vsf vsfVar4 = this.P0[i18];
                                    final byte b12 = 1;
                                    vsfVar4.setOnClickListener(new View.OnClickListener(this) { // from class: mke
                                        public final /* synthetic */ ple b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b122 = b12;
                                            vsf vsfVar32 = vsfVar4;
                                            int i152 = i18;
                                            ple pleVar = this.b;
                                            switch (b122) {
                                                case 0:
                                                    byte b13 = pleVar.b;
                                                    FrameLayout[] frameLayoutArr = pleVar.Q0;
                                                    if (pleVar.D0.getAlpha() == 1.0f && pleVar.w1 == null) {
                                                        if ((b13 != 1 && !(pleVar.G1 instanceof qtf)) || i152 != 2) {
                                                            if (i152 != 1 || (b13 != 1 && !(pleVar.G1 instanceof qtf))) {
                                                                if (!(pleVar.G1 instanceof qtf)) {
                                                                    if (b13 != 1) {
                                                                        vsfVar32.a(!vsfVar32.w, true);
                                                                        boolean z5 = vsfVar32.w;
                                                                        if (i152 != 0) {
                                                                            pleVar.J1 = z5;
                                                                            pleVar.A1.b(z5);
                                                                            pleVar.V0();
                                                                            break;
                                                                        } else {
                                                                            pleVar.K1 = z5;
                                                                            if (z5) {
                                                                                pleVar.C0.getImageReceiver().Y0 = true;
                                                                            }
                                                                            pleVar.v1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    pleVar.s1(i152, frameLayoutArr[i152].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (pleVar.O0[1].w) {
                                                                    pleVar.d1 = pleVar.b1;
                                                                    pleVar.C0.setImageDrawable(null);
                                                                    pleVar.b1 = null;
                                                                    pleVar.J1 = false;
                                                                    pleVar.w1();
                                                                    pleVar.V0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b13 == 1) {
                                                                            pleVar.s1(0, true, true);
                                                                        } else {
                                                                            pleVar.s1(i152, frameLayoutArr[i152].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    pleVar.m1(pleVar.d1 != null ? -1 : 0);
                                                                    if (b13 == 1) {
                                                                        pleVar.s1(1, true, true);
                                                                    } else {
                                                                        pleVar.s1(i152, frameLayoutArr[i152].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                pleVar.O0[1].a(pleVar.b1 != null, true);
                                                                pleVar.A1();
                                                                pleVar.U0.n1();
                                                                pleVar.y1();
                                                                break;
                                                            }
                                                        } else {
                                                            vsfVar32.a(!vsfVar32.w, true);
                                                            boolean z6 = vsfVar32.w;
                                                            pleVar.J1 = z6;
                                                            pleVar.A1.b(z6);
                                                            pleVar.V0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (pleVar.E0.getAlpha() == 1.0f && i152 == 0) {
                                                        vsfVar32.a(!vsfVar32.w, true);
                                                        pleVar.w.i = vsfVar32.w;
                                                        aje.s1(true, true);
                                                        pleVar.z0.n1();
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
                        } else {
                            rect = rect2;
                        }
                        if (b2 != b4 || (this.G1 instanceof qtf)) {
                            this.K1 = false;
                            i8 = 0;
                            while (i8 < 2) {
                                xke xkeVar = new xke(this, context, i8, rect);
                                ViewGroup[] viewGroupArr2 = this.Q0;
                                viewGroupArr2[i8] = xkeVar;
                                if (i8 == 1 || b2 == 2) {
                                    xkeVar.setVisibility(4);
                                }
                                viewGroupArr2[i8].setWillNotDraw(false);
                                int i20 = yv7.v4;
                                int i21 = yv7.m5;
                                if (b2 == 2) {
                                    if (i8 == 0) {
                                        i21 = 321;
                                    }
                                    e = nqh.e(-1, i21, 83);
                                } else {
                                    if (i8 == 0) {
                                        i21 = 273;
                                    }
                                    e = nqh.e(-1, i21, 83);
                                }
                                if (i8 == 0) {
                                    if (b2 == 2) {
                                        i20 = 321;
                                    }
                                    f2 = i20;
                                } else {
                                    f2 = 316.0f;
                                }
                                e.height = nm.M(f2);
                                if (e1()) {
                                    e.height += nm.n;
                                }
                                if (i8 == 0) {
                                    Drawable drawable2 = this.r;
                                    Rect rect3 = nm.Q;
                                    drawable2.getPadding(rect3);
                                    e.height = nm.M(12.0f) + rect3.top + e.height;
                                }
                                viewGroupArr2[i8].setPadding(0, i8 == 0 ? nm.M(12.0f) + rect.top : 0, 0, e1() ? nm.n : 0);
                                this.y0.addView(viewGroupArr2[i8], e);
                                if (i8 == 1 || b2 == 2) {
                                    i8a i8aVar = new i8a(this, context, (byte) 2);
                                    ViewGroup[] viewGroupArr3 = this.T0;
                                    viewGroupArr3[i8] = i8aVar;
                                    i8aVar.setWillNotDraw(false);
                                    viewGroupArr3[i8].setPadding(0, nm.M(3.0f), 0, 0);
                                    viewGroupArr3[i8].setClickable(true);
                                    viewGroupArr2[i8].addView(viewGroupArr3[i8], nqh.e(-1, 51, 80));
                                    TextView textView3 = new TextView(context);
                                    TextView[] textViewArr = this.R0;
                                    textViewArr[i8] = textView3;
                                    textView3.setTextSize(1, 15.0f);
                                    textViewArr[i8].setTypeface(nm.o());
                                    TextView textView4 = textViewArr[i8];
                                    int i22 = aje.mf;
                                    cke.X(textView4, i22, getResourceProvider());
                                    textViewArr[i8].setText(ki6.L0(2131752532));
                                    textViewArr[i8].setGravity(17);
                                    f3 = 21.0f;
                                    textViewArr[i8].setPadding(nm.M(21.0f), 0, nm.M(21.0f), 0);
                                    TextView textView5 = textViewArr[i8];
                                    int i23 = aje.c6;
                                    cke.R(textView5, aje.c0(getThemedColor(i23), 0), null, cke.M(i23), getResourceProvider());
                                    viewGroupArr = viewGroupArr2;
                                    viewGroupArr3[i8].addView(textViewArr[i8], nqh.e(-2, -1, 51));
                                    final byte b13 = 0;
                                    textViewArr[i8].setOnClickListener(new View.OnClickListener(this) { // from class: pke
                                        public final /* synthetic */ ple b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b14 = b13;
                                            int i24 = i8;
                                            ple pleVar = this.b;
                                            switch (b14) {
                                                case 0:
                                                    if (pleVar.w1 == null) {
                                                        if (i24 == 0) {
                                                            pleVar.m1 = pleVar.n1;
                                                            pleVar.n1(pleVar.l1, 3, true);
                                                            pleVar.n1(pleVar.k1, 2, true);
                                                            pleVar.n1(pleVar.j1, 1, true);
                                                            pleVar.n1(pleVar.f1, 0, true);
                                                        } else {
                                                            w1d w1dVar2 = pleVar.c1;
                                                            pleVar.b1 = w1dVar2;
                                                            gle gleVar2 = pleVar.C0;
                                                            if (w1dVar2 == null) {
                                                                gleVar2.setImageDrawable(null);
                                                            } else {
                                                                yt5 b15 = yt5.b(w1dVar2.document);
                                                                String str4 = pleVar.L1;
                                                                w1d w1dVar3 = pleVar.b1;
                                                                gleVar2.h(1, w1dVar3.document.size, b15, null, w1dVar3, str4, null, "jpg");
                                                            }
                                                            pleVar.O0[1].a(pleVar.b1 != null, false);
                                                            float f4 = pleVar.r1;
                                                            pleVar.q1 = f4;
                                                            pleVar.Y0.setProgress(f4);
                                                            pleVar.C0.getImageReceiver().setAlpha(pleVar.q1);
                                                            pleVar.w1();
                                                            pleVar.A1();
                                                        }
                                                        if (pleVar.b != 2) {
                                                            if (pleVar.b1 == null) {
                                                                if (pleVar.J1) {
                                                                    pleVar.J1 = false;
                                                                    pleVar.O0[0].a(false, true);
                                                                    pleVar.V0();
                                                                }
                                                                pleVar.y1();
                                                            }
                                                            pleVar.s1(0, true, true);
                                                            break;
                                                        } else {
                                                            pleVar.s1(i24, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (pleVar.w1 == null) {
                                                        if (pleVar.b != 2) {
                                                            pleVar.s1(0, true, true);
                                                            break;
                                                        } else {
                                                            pleVar.s1(i24, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    TextView textView6 = new TextView(context);
                                    TextView[] textViewArr2 = this.S0;
                                    textViewArr2[i8] = textView6;
                                    textView6.setTextSize(1, 15.0f);
                                    textViewArr2[i8].setTypeface(nm.o());
                                    cke.X(textViewArr2[i8], i22, getResourceProvider());
                                    textViewArr2[i8].setText(ki6.L0(2131754169));
                                    textViewArr2[i8].setGravity(17);
                                    textViewArr2[i8].setPadding(nm.M(21.0f), 0, nm.M(21.0f), 0);
                                    cke.R(textViewArr2[i8], aje.c0(getThemedColor(i23), 0), null, cke.M(i23), getResourceProvider());
                                    viewGroupArr3[i8].addView(textViewArr2[i8], nqh.e(-2, -1, 53));
                                    TextView textView7 = textViewArr2[i8];
                                    r15 = 1;
                                    final char c = 1 == true ? 1 : 0;
                                    textView7.setOnClickListener(new View.OnClickListener(this) { // from class: pke
                                        public final /* synthetic */ ple b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b14 = c;
                                            int i24 = i8;
                                            ple pleVar = this.b;
                                            switch (b14) {
                                                case 0:
                                                    if (pleVar.w1 == null) {
                                                        if (i24 == 0) {
                                                            pleVar.m1 = pleVar.n1;
                                                            pleVar.n1(pleVar.l1, 3, true);
                                                            pleVar.n1(pleVar.k1, 2, true);
                                                            pleVar.n1(pleVar.j1, 1, true);
                                                            pleVar.n1(pleVar.f1, 0, true);
                                                        } else {
                                                            w1d w1dVar2 = pleVar.c1;
                                                            pleVar.b1 = w1dVar2;
                                                            gle gleVar2 = pleVar.C0;
                                                            if (w1dVar2 == null) {
                                                                gleVar2.setImageDrawable(null);
                                                            } else {
                                                                yt5 b15 = yt5.b(w1dVar2.document);
                                                                String str4 = pleVar.L1;
                                                                w1d w1dVar3 = pleVar.b1;
                                                                gleVar2.h(1, w1dVar3.document.size, b15, null, w1dVar3, str4, null, "jpg");
                                                            }
                                                            pleVar.O0[1].a(pleVar.b1 != null, false);
                                                            float f4 = pleVar.r1;
                                                            pleVar.q1 = f4;
                                                            pleVar.Y0.setProgress(f4);
                                                            pleVar.C0.getImageReceiver().setAlpha(pleVar.q1);
                                                            pleVar.w1();
                                                            pleVar.A1();
                                                        }
                                                        if (pleVar.b != 2) {
                                                            if (pleVar.b1 == null) {
                                                                if (pleVar.J1) {
                                                                    pleVar.J1 = false;
                                                                    pleVar.O0[0].a(false, true);
                                                                    pleVar.V0();
                                                                }
                                                                pleVar.y1();
                                                            }
                                                            pleVar.s1(0, true, true);
                                                            break;
                                                        } else {
                                                            pleVar.s1(i24, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (pleVar.w1 == null) {
                                                        if (pleVar.b != 2) {
                                                            pleVar.s1(0, true, true);
                                                            break;
                                                        } else {
                                                            pleVar.s1(i24, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                } else {
                                    f3 = 21.0f;
                                    viewGroupArr = viewGroupArr2;
                                    r15 = 1;
                                }
                                if (i8 == r15) {
                                    TextView textView8 = new TextView(context);
                                    this.j2 = textView8;
                                    textView8.setLines(r15);
                                    this.j2.setSingleLine(r15);
                                    this.j2.setText(ki6.L0(2131753703));
                                    cke.X(this.j2, aje.A6, getResourceProvider());
                                    this.j2.setTextSize(r15, 20.0f);
                                    this.j2.setTypeface(nm.o());
                                    this.j2.setPadding(nm.M(f3), nm.M(6.0f), nm.M(f3), nm.M(8.0f));
                                    this.j2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                                    this.j2.setGravity(16);
                                    viewGroupArr[i8].addView(this.j2, nqh.d(-1, 48.0f, 51, 0.0f, 21.0f, 0.0f, 0.0f));
                                    qje qjeVar = new qje(context);
                                    this.U0 = qjeVar;
                                    tb6 tb6Var = new tb6(0, false);
                                    this.W0 = tb6Var;
                                    qjeVar.setLayoutManager(tb6Var);
                                    qje qjeVar2 = this.U0;
                                    nle nleVar = new nle(this, context);
                                    this.V0 = nleVar;
                                    qjeVar2.setAdapter(nleVar);
                                    this.U0.i(new tj3((byte) 16));
                                    viewGroupArr[i8].addView(this.U0, nqh.d(-1, 100.0f, 51, 0.0f, 76.0f, 0.0f, 0.0f));
                                    this.U0.setOnItemClickListener(new i79(this, (byte) 24));
                                    zl5 zl5Var = new zl5(context);
                                    this.X0 = zl5Var;
                                    zl5Var.setText(ki6.L0(2131753698));
                                    viewGroupArr[i8].addView(this.X0, nqh.d(-1, -2.0f, 51, 0.0f, 175.0f, 0.0f, 0.0f));
                                    s01 s01Var = new s01(context, (wke) getResourceProvider());
                                    this.Y0 = s01Var;
                                    s01Var.setProgress(this.q1);
                                    this.Y0.setReportChanges(true);
                                    this.Y0.setDelegate(new x6b((Object) this, (byte) 4));
                                    viewGroupArr[i8].addView(this.Y0, nqh.d(-1, 38.0f, 51, 5.0f, 211.0f, 5.0f, 0.0f));
                                } else {
                                    q qVar = new q(context, this.l0, new yke(this));
                                    this.a0 = qVar;
                                    qVar.setResourcesProvider(getResourceProvider());
                                    if (b2 == 1) {
                                        viewGroupArr[i8].addView(this.a0, nqh.e(-1, -1, 1));
                                        boolean o = zieVar.o();
                                        q qVar2 = this.a0;
                                        if (o) {
                                            qVar2.setMinBrightness(0.2f);
                                        } else {
                                            qVar2.setMinBrightness(0.05f);
                                            this.a0.setMaxBrightness(0.8f);
                                        }
                                        if (yieVar != null) {
                                            int i24 = yieVar.d != 0 ? 2 : 1;
                                            q qVar3 = this.a0;
                                            d1(1);
                                            qVar3.f(1, 2, i24, false);
                                            this.a0.e(yieVar.c, 0);
                                            int i25 = yieVar.d;
                                            if (i25 != 0) {
                                                this.a0.e(i25, 1);
                                            }
                                        }
                                    } else {
                                        viewGroupArr[i8].addView(this.a0, nqh.d(-1, -1.0f, 1, 0.0f, 0.0f, 0.0f, 48.0f));
                                    }
                                }
                                i8++;
                            }
                        }
                        w1();
                        if (!this.C0.getImageReceiver().A()) {
                            this.y0.setBackgroundColor(-16777216);
                        }
                        if (b2 != 1 && !(this.G1 instanceof qtf)) {
                            this.C0.getImageReceiver().E0 = true;
                        }
                    }
                    i5 = 0;
                    String[] strArr3 = new String[i5];
                    int[] iArr3 = new int[i5];
                    this.O0 = new vsf[i5];
                    if (i5 != 0) {
                    }
                    i7 = 0;
                    while (true) {
                        wkeVar = this.a;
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
                    this.K1 = false;
                    i8 = 0;
                    while (i8 < 2) {
                    }
                    w1();
                    if (!this.C0.getImageReceiver().A()) {
                    }
                    if (b2 != 1) {
                        this.C0.getImageReceiver().E0 = true;
                    }
                } else {
                    if (!(obj instanceof rtf) || !"t".equals(((rtf) obj).a)) {
                        i5 = i4;
                        String[] strArr32 = new String[i5];
                        int[] iArr32 = new int[i5];
                        this.O0 = new vsf[i5];
                        if (i5 != 0) {
                        }
                        i7 = 0;
                        while (true) {
                            wkeVar = this.a;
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
                        this.K1 = false;
                        i8 = 0;
                        while (i8 < 2) {
                        }
                        w1();
                        if (!this.C0.getImageReceiver().A()) {
                        }
                        if (b2 != 1) {
                        }
                    }
                    i5 = 0;
                    String[] strArr322 = new String[i5];
                    int[] iArr322 = new int[i5];
                    this.O0 = new vsf[i5];
                    if (i5 != 0) {
                    }
                    i7 = 0;
                    while (true) {
                        wkeVar = this.a;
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
                    this.K1 = false;
                    i8 = 0;
                    while (i8 < 2) {
                    }
                    w1();
                    if (!this.C0.getImageReceiver().A()) {
                    }
                    if (b2 != 1) {
                    }
                }
            }
            this.z0.setAdapter(this.A0);
            i8a i8aVar2 = new i8a(this, context, (byte) 3);
            this.p0 = i8aVar2;
            i8aVar2.setWillNotDraw(false);
            i8a i8aVar3 = this.p0;
            this.fragmentView = i8aVar3;
            ViewTreeObserver viewTreeObserver = i8aVar3.getViewTreeObserver();
            dc5 dc5Var = new dc5(this, (byte) 3);
            this.V = dc5Var;
            viewTreeObserver.addOnGlobalLayoutListener(dc5Var);
            dff dffVar = new dff(context);
            this.o0 = dffVar;
            dffVar.b(new uw(this, (byte) 7));
            this.o0.setAdapter(new ai5(this, (byte) 4));
            nm.B3(this.o0, getThemedColor(aje.m8));
            this.p0.addView(this.o0, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b2 != 0 ? 48.0f : 0.0f));
            UndoView undoView = new UndoView(this, context);
            this.q0 = undoView;
            undoView.setAdditionalTranslationY(nm.M(51.0f));
            this.p0.addView(this.q0, nqh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            if (b2 != 0) {
                View view = new View(context);
                cke.h(aje.P5, getResourceProvider(), view);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, 1, 83);
                layoutParams4.bottomMargin = nm.M(48.0f);
                this.p0.addView(view, layoutParams4);
                FrameLayout frameLayout = new FrameLayout(context);
                this.g0 = frameLayout;
                boolean z5 = this.d;
                if (z5) {
                    int i26 = aje.X5;
                    frameLayout.setBackgroundColor(z5 ? aje.D0(i26) : getThemedColor(i26));
                } else {
                    cke.h(aje.X5, getResourceProvider(), frameLayout);
                }
                this.p0.addView(this.g0, nqh.e(-1, 48, 83));
                t91 t91Var = new t91(this, context);
                this.f0 = t91Var;
                this.g0.addView(t91Var, nqh.e(22, 8, 17));
                TextView textView9 = new TextView(context);
                this.i0 = textView9;
                textView9.setTextSize(1, 14.0f);
                TextView textView10 = this.i0;
                if (z5) {
                    i9 = aje.mf;
                    textView10.setTextColor(z5 ? aje.D0(i9) : getThemedColor(i9));
                } else {
                    i9 = aje.mf;
                    cke.X(textView10, i9, getResourceProvider());
                }
                this.i0.setGravity(17);
                this.i0.setBackgroundDrawable(aje.c0(251658240, 0));
                this.i0.setPadding(nm.M(29.0f), 0, nm.M(29.0f), 0);
                this.i0.setText(ki6.L0(2131752532));
                this.i0.setTypeface(nm.o());
                this.g0.addView(this.i0, nqh.e(-2, -1, 51));
                final byte b14 = 0;
                this.i0.setOnClickListener(new View.OnClickListener(this) { // from class: jke
                    public final /* synthetic */ ple b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b102 = b14;
                        ple pleVar = this.b;
                        switch (b102) {
                            case 0:
                                pleVar.X0(false);
                                break;
                            case 1:
                                pleVar.h1();
                                break;
                            case 2:
                                pleVar.e.U(null, null);
                                break;
                            case 3:
                                pleVar.W0(false);
                                break;
                            default:
                                pleVar.W0(true);
                                break;
                        }
                    }
                });
                TextView textView11 = new TextView(context);
                this.h0 = textView11;
                textView11.setTextSize(1, 14.0f);
                TextView textView12 = this.h0;
                if (z5) {
                    textView12.setTextColor(z5 ? aje.D0(i9) : getThemedColor(i9));
                } else {
                    cke.X(textView12, i9, getResourceProvider());
                }
                this.h0.setGravity(17);
                this.h0.setBackgroundDrawable(aje.c0(251658240, 0));
                this.h0.setPadding(nm.M(29.0f), 0, nm.M(29.0f), 0);
                this.h0.setText(ki6.L0(2131754169));
                this.h0.setTypeface(nm.o());
                this.g0.addView(this.h0, nqh.e(-2, -1, 53));
                b5 = 1;
                this.h0.setOnClickListener(new View.OnClickListener(this) { // from class: jke
                    public final /* synthetic */ ple b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b102 = b5;
                        ple pleVar = this.b;
                        switch (b102) {
                            case 0:
                                pleVar.X0(false);
                                break;
                            case 1:
                                pleVar.h1();
                                break;
                            case 2:
                                pleVar.e.U(null, null);
                                break;
                            case 3:
                                pleVar.W0(false);
                                break;
                            default:
                                pleVar.W0(true);
                                break;
                        }
                    }
                });
            } else {
                b5 = 1;
            }
            if (b2 == b5 && !aje.c1() && yieVar != null && yieVar.j != 4294967296L) {
                k1();
            }
            this.n0 = c1();
            o1(true);
            z1(false);
            this.c = new Scroller(getContext());
            jr5Var2 = this.parentLayout;
            if (jr5Var2 != null && jr5Var2.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().E(getThemedColor(aje.b5));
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
        jr5Var = this.parentLayout;
        if (jr5Var != null) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.r0 = new FrameLayout(context);
        b = 3;
        if (this.R1) {
            nm.i3(new ike(this, b), 2000L);
        }
        this.actionBar.y().a(0, R.drawable.outline_header_search).M().K(new dle()).setSearchFieldHint(ki6.L0(2131745398));
        this.actionBar.setBackButtonDrawable(new l87());
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle(ki6.L0(2131743621));
        j1b j1bVar2 = new j1b((byte) 7, context, this);
        this.r0 = j1bVar2;
        cke.h(aje.X5, getResourceProvider(), j1bVar2);
        this.r0.addView(this.actionBar, nqh.c(-2.0f, -1));
        kf9 kf9Var3 = new kf9(context);
        this.s0 = kf9Var3;
        kf9Var3.setVerticalScrollBarEnabled(true);
        this.s0.setItemAnimator(null);
        this.s0.setLayoutAnimation(null);
        this.s0.setLayoutManager(new tb6(1, false));
        final byte b82 = 2;
        this.s0.setVerticalScrollbarPosition(!ki6.a0 ? 1 : 2);
        kf9 kf9Var22 = this.s0;
        b2 = this.b;
        kf9Var22.setPadding(0, 0, 0, nm.M(b2 == 0 ? 12.0f : 0.0f));
        this.s0.setOnItemClickListener(new l5(b7));
        this.r0.addView(this.s0, nqh.e(-1, -1, 51));
        qu4 qu4Var2 = new qu4(context, this.resourceProvider);
        this.u0 = qu4Var2;
        qu4Var2.setImageResource(R.drawable.floating_pencil);
        this.r0.addView(this.u0, qu4.b());
        m82 m82Var2 = new m82(context);
        this.t0 = m82Var2;
        this.s0.setAdapter(m82Var2);
        final byte b92 = 4;
        this.y0 = new k7(b92, context, this);
        this.A0 = new mle(this, context);
        this.x0 = createActionBar(context);
        if (nm.S1()) {
        }
        this.x0.setBackButtonDrawable(new ff0(false));
        this.x0.setActionBarMenuOnItemClick(new uv8(this, (byte) 22));
        i = 0;
        while (true) {
            gleVarArr = this.B0;
            if (i < 2) {
            }
            gleVarArr[i] = new gle(this, (Activity) getContext());
            this.y0.addView(gleVarArr[i], nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
            i++;
        }
        gle gleVar2 = gleVarArr[0];
        this.C0 = gleVar2;
        gleVar2.setVisibility(0);
        gleVarArr[1].setVisibility(8);
        if (b2 == 2) {
        }
        z2 = this.A0.e;
        zie zieVar2 = this.j0;
        if (!z2) {
        }
        this.z0 = new qke(this, context);
        rke rkeVar2 = new rke(this);
        rkeVar2.C = false;
        this.z0.setItemAnimator(rkeVar2);
        this.z0.setVerticalScrollBarEnabled(true);
        this.z0.setOverScrollMode(2);
        qke qkeVar3 = this.z0;
        if (b2 != 2) {
        }
        this.z0.setClipToPadding(false);
        this.z0.setLayoutManager(new tb6(1, true));
        this.z0.setVerticalScrollbarPosition(!ki6.a0 ? 1 : 2);
        k7 k7Var2 = this.y0;
        qke qkeVar22 = this.z0;
        if (b2 != 1) {
        }
        this.z0.setOnScrollListener(new hsa(this, (byte) 10));
        this.y0.addView(this.x0, nqh.c(-2.0f, i3));
        itf itfVar2 = new itf(context);
        this.A1 = itfVar2;
        itfVar2.n = new kke(this, b82);
        yie yieVar2 = this.w;
        if (b2 != 1) {
        }
        if (b2 != 2) {
        }
        Rect rect22 = new Rect();
        Drawable e22 = h50.e(context, R.drawable.sheet_shadow_round);
        this.r = e22;
        e22.getPadding(rect22);
        Drawable drawable3 = this.r;
        int themedColor2 = getThemedColor(aje.X5);
        this.s = themedColor2;
        drawable3.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
        g59.o(new TextPaint(1), nm.M(14.0f));
        obj = this.G1;
        if (b2 != 1) {
        }
        if (obj instanceof qtf) {
        }
        i5 = 3;
        String[] strArr3222 = new String[i5];
        int[] iArr3222 = new int[i5];
        this.O0 = new vsf[i5];
        if (i5 != 0) {
        }
        i7 = 0;
        while (true) {
            wkeVar = this.a;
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
        this.K1 = false;
        i8 = 0;
        while (i8 < 2) {
        }
        w1();
        if (!this.C0.getImageReceiver().A()) {
        }
        if (b2 != 1) {
        }
        this.z0.setAdapter(this.A0);
        i8a i8aVar22 = new i8a(this, context, (byte) 3);
        this.p0 = i8aVar22;
        i8aVar22.setWillNotDraw(false);
        i8a i8aVar32 = this.p0;
        this.fragmentView = i8aVar32;
        ViewTreeObserver viewTreeObserver2 = i8aVar32.getViewTreeObserver();
        dc5 dc5Var2 = new dc5(this, (byte) 3);
        this.V = dc5Var2;
        viewTreeObserver2.addOnGlobalLayoutListener(dc5Var2);
        dff dffVar2 = new dff(context);
        this.o0 = dffVar2;
        dffVar2.b(new uw(this, (byte) 7));
        this.o0.setAdapter(new ai5(this, (byte) 4));
        nm.B3(this.o0, getThemedColor(aje.m8));
        this.p0.addView(this.o0, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b2 != 0 ? 48.0f : 0.0f));
        UndoView undoView2 = new UndoView(this, context);
        this.q0 = undoView2;
        undoView2.setAdditionalTranslationY(nm.M(51.0f));
        this.p0.addView(this.q0, nqh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        if (b2 != 0) {
        }
        if (b2 == b5) {
            k1();
        }
        this.n0 = c1();
        o1(true);
        z1(false);
        this.c = new Scroller(getContext());
        jr5Var2 = this.parentLayout;
        if (jr5Var2 != null) {
            this.parentLayout.getBottomSheet().E(getThemedColor(aje.b5));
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
    
        r5 = aje.C0(aje.ze);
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
    
        r5 = aje.C0(aje.Ae);
        r8 = r2.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0057, code lost:
    
        r5 = aje.C0(aje.Be);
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
            yie yieVar = this.w;
            if (i == 1 || i == 2) {
                long j = this.N;
                if (j == 0) {
                    int C0 = aje.C0(aje.ye);
                    int i2 = (int) yieVar.j;
                    if (i2 == 0) {
                        i2 = C0;
                    }
                }
            }
            if (i == 1 || i == 3) {
                if (this.y == yieVar.d) {
                    int i3 = yieVar.e;
                    int i4 = this.I;
                    if (i4 == 0 ? i3 == 0 || i3 == yieVar.c : i4 == i3) {
                        int i5 = yieVar.f;
                        int i6 = this.J;
                        if (i6 == 0 ? i5 == 0 : i6 == i5) {
                            int i7 = yieVar.g;
                            int i8 = this.K;
                            if (i8 == 0 ? i7 == 0 : i8 == i7) {
                                int i9 = yieVar.h;
                                int i10 = this.L;
                                if (i10 == 0 ? i9 == 0 : i10 == i9) {
                                    if (this.M == yieVar.i) {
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

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        w1d w1dVar;
        String str;
        byte b = 1;
        if (i == yv7.v3) {
            if (this.O1 == ((Long) objArr[2]).longValue()) {
                this.a2 = (ahd) objArr[0];
                u1(true);
                return;
            }
            return;
        }
        if (i == yv7.r4) {
            kf9 kf9Var = this.s0;
            if (kf9Var != null) {
                int childCount = kf9Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.s0.getChildAt(i3);
                    if (childAt instanceof xi3) {
                        ((xi3) childAt).j0(0, true);
                    }
                }
                return;
            }
            return;
        }
        if (i == yv7.s4) {
            qke qkeVar = this.z0;
            if (qkeVar != null) {
                qkeVar.n1();
                return;
            }
            return;
        }
        if (i == yv7.I4) {
            if (this.y0 != null) {
                o1(true);
                return;
            }
            return;
        }
        if (i == yv7.o4) {
            Object obj = this.G1;
            if (obj instanceof rtf) {
                rtf rtfVar = (rtf) obj;
                if (rtfVar.a == null) {
                    rtfVar.a = (String) objArr[0];
                    return;
                }
                return;
            }
            return;
        }
        long j = 0;
        if (i != yv7.n4) {
            if (i != yv7.D5 || this.O1 == 0) {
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
            s1d s1dVar = (s1d) arrayList.get(i4);
            if ((s1dVar instanceof w1d) && s1dVar.pattern) {
                TLRPC.Document document = s1dVar.document;
                if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                    this.Z0.add(s1dVar);
                    hashMap.put(Long.valueOf(s1dVar.document.id), s1dVar);
                }
                yie yieVar = this.w;
                if (yieVar != null && (str = yieVar.o) != null && str.equals(s1dVar.slug)) {
                    this.b1 = (w1d) s1dVar;
                    o1(false);
                    w1();
                } else if (yieVar == null) {
                    w1d w1dVar2 = this.b1;
                    if (w1dVar2 != null) {
                        String str2 = w1dVar2.slug;
                        if (str2 != null) {
                            if (!str2.equals(s1dVar.slug)) {
                            }
                        }
                    }
                }
                z = true;
            }
        }
        if (!z && (w1dVar = this.b1) != null) {
            this.Z0.add(0, w1dVar);
        }
        nle nleVar = this.V0;
        if (nleVar != null) {
            nleVar.f();
        }
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            s1d s1dVar2 = (s1d) arrayList.get(i5);
            if (s1dVar2 instanceof w1d) {
                j = sy6.s(j, s1dVar2.id);
            }
        }
        hld hldVar = new hld();
        hldVar.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(hldVar, new oke(this, b)), this.classGuid);
    }

    public boolean e1() {
        jr5 jr5Var = this.parentLayout;
        return (jr5Var == null || jr5Var.getBottomSheet() == null) ? false : true;
    }

    public final void f1() {
        th8 th8Var = this.V1;
        if (th8Var != null) {
            th8Var.invalidate();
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
                vsf[] vsfVarArr = this.O0;
                if (i3 >= vsfVarArr.length) {
                    break;
                }
                vsf vsfVar = vsfVarArr[i3];
                if (vsfVar != null) {
                    vsfVar.setDimAmount(this.R1 ? this.s1 * this.t1 : 0.0f);
                    this.O0[i3].invalidate();
                }
                i3++;
            }
        }
        if (this.s0 != null) {
            for (int i4 = 0; i4 < this.s0.getChildCount(); i4++) {
                View childAt = this.s0.getChildAt(i4);
                if (childAt instanceof om1) {
                    q1((om1) childAt);
                    childAt.invalidate();
                }
            }
        }
        if (this.z0 != null) {
            for (int i5 = 0; i5 < this.z0.getChildCount(); i5++) {
                View childAt2 = this.z0.getChildAt(i5);
                if (childAt2 instanceof om1) {
                    q1((om1) childAt2);
                    childAt2.invalidate();
                }
            }
        }
        hle hleVar = this.E1;
        if (hleVar != null) {
            hleVar.invalidate();
        }
        hle hleVar2 = this.F1;
        if (hleVar2 != null) {
            hleVar2.invalidate();
        }
        ske skeVar = this.H0;
        if (skeVar != null) {
            skeVar.invalidate();
        }
    }

    public final void g1(ji1 ji1Var) {
        if (getParentActivity() == null) {
            return;
        }
        gb6 gb6Var = new gb6(23, this.currentAccount, this.a, getParentActivity(), this);
        gb6Var.n1(ji1Var);
        gb6Var.m1(this.a2, true);
        gb6Var.o1(this.O1);
        if (!e1()) {
            gb6Var.K2 = new ike(this, (byte) 1);
        }
        showDialog(gb6Var);
    }

    @Override // yt3
    public final int getObserverTag() {
        return this.y1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final wie getResourceProvider() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return this.Q1 ? c1() : super.getThemeDescriptions();
    }

    public final void h1() {
        zie zieVar = aje.M;
        if (zieVar == null) {
            return;
        }
        int i = zieVar.d0;
        yie i2 = i >= 0 ? (yie) zieVar.e0.get(i) : zieVar.i(false);
        if (this.w != null) {
            j1();
            aje.y1(this.j0, true, false, false, false, false);
            if (aje.M != null) {
                aje.O = false;
                aje.P = false;
                aje.M = null;
            }
            aje.q(this.j0, true, this.k0);
            ((ActionBarLayout) this.parentLayout).W(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).W(false, false);
            File file = new File(this.j0.b);
            zie zieVar2 = this.j0;
            aje.r(file, zieVar2.a, zieVar2.J, false);
            gj7.w1(this.j0.I).P4(this.j0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.j0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            yv7.e().k(yv7.y4, zieVar, i2, Boolean.valueOf(this.m0));
        }
        aje.M1(eVar);
    }

    public final void i1(TLObject tLObject) {
        w1d w1dVar;
        String str;
        boolean z = tLObject instanceof r4d;
        yie yieVar = this.w;
        byte b = 0;
        if (z) {
            r4d r4dVar = (r4d) tLObject;
            this.Z0.clear();
            HashMap hashMap = this.a1;
            hashMap.clear();
            int size = r4dVar.wallpapers.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                if (r4dVar.wallpapers.get(i) instanceof w1d) {
                    w1d w1dVar2 = (w1d) r4dVar.wallpapers.get(i);
                    if (w1dVar2.pattern) {
                        TLRPC.Document document = w1dVar2.document;
                        if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                            this.Z0.add(w1dVar2);
                            hashMap.put(Long.valueOf(w1dVar2.document.id), w1dVar2);
                        }
                        if (yieVar != null && (str = yieVar.o) != null && str.equals(w1dVar2.slug)) {
                            this.b1 = w1dVar2;
                            o1(false);
                            w1();
                        } else if (yieVar == null) {
                            w1d w1dVar3 = this.b1;
                            if (w1dVar3 != null) {
                                String str2 = w1dVar3.slug;
                                if (str2 != null) {
                                    if (!str2.equals(w1dVar2.slug)) {
                                    }
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (!z2 && (w1dVar = this.b1) != null) {
                this.Z0.add(0, w1dVar);
            }
            nle nleVar = this.V0;
            if (nleVar != null) {
                nleVar.f();
            }
            xl7.b0(this.currentAccount).u1(1, r4dVar.wallpapers);
        }
        if (this.b1 != null || yieVar == null || TextUtils.isEmpty(yieVar.o)) {
            return;
        }
        gld gldVar = new gld();
        l9c l9cVar = new l9c();
        l9cVar.slug = yieVar.o;
        gldVar.wallpaper = l9cVar;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(gldVar, new oke(this, b)), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.b != 2) {
            return false;
        }
        if (!this.f2 || motionEvent == null) {
            return true;
        }
        return motionEvent.getY() <= ((float) (a.getCurrentActionBarHeight() + nm.m));
    }

    public final void j1() {
        w1d w1dVar;
        yie yieVar = this.w;
        if (yieVar == null || TextUtils.isEmpty(yieVar.o) || (w1dVar = this.b1) == null || w1dVar.document == null) {
            return;
        }
        try {
            og4.I(this.currentAccount);
            etf.e(cp5.c(yieVar.o), new hgb(og4.M(this.b1.document, null, true, true), (byte) 3));
        } catch (Throwable th) {
            tg4.g(th, true);
        }
    }

    public final void k1() {
        l1(2, true);
    }

    public final void l1(int i, boolean z) {
        yie yieVar;
        int i2;
        if (getParentActivity() == null || this.n == i || this.w1 != null || (yieVar = this.w) == null) {
            return;
        }
        if (z && i == 2 && (aje.c1() || yieVar.j == 4294967296L)) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ki6.M0(2131752493, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            if (!aje.c1() || (aje.c1() && aje.I.m0.d != 0)) {
                zeVar.X = ki6.M0(2131752492, null);
                alertDialog$Builder.j(ki6.M0(2131745679, null), new kke(this, (byte) 5));
                alertDialog$Builder.g(ki6.M0(2131751694, null), new kke(this, (byte) 6));
            } else {
                zeVar.X = ki6.M0(2131752472, null);
                alertDialog$Builder.j(ki6.M0(2131752495, null), new kke(this, (byte) 7));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            }
            showDialog(zeVar);
            return;
        }
        int i3 = this.n;
        this.n = i;
        if (i == 1) {
            i2 = i3;
            this.h.setText(ki6.M0(2131751938, null));
            int i4 = yieVar.d != 0 ? 2 : 1;
            q qVar = this.a0;
            d1(1);
            qVar.f(1, 2, i4, false);
            this.a0.e(yieVar.c, 0);
            int i5 = yieVar.d;
            if (i5 != 0) {
                this.a0.e(i5, 1);
            }
            if (i2 == 2 || (i2 == 3 && yieVar.g != 0)) {
                this.A0.s(0);
            }
        } else if (i != 2) {
            if (i == 3) {
                this.h.setText(ki6.M0(2131751937, null));
                int i6 = yieVar.f != 0 ? yieVar.h != 0 ? 4 : yieVar.g != 0 ? 3 : 2 : 1;
                q qVar2 = this.a0;
                d1(3);
                qVar2.f(2, 4, i6, true);
                this.a0.e(yieVar.h, 3);
                this.a0.e(yieVar.g, 2);
                this.a0.e(yieVar.f, 1);
                q qVar3 = this.a0;
                int i7 = yieVar.e;
                if (i7 == 0) {
                    i7 = yieVar.c;
                }
                qVar3.e(i7, 0);
                this.P0[1].b(0, yieVar.e);
                this.P0[1].b(1, yieVar.f);
                this.P0[1].b(2, yieVar.g);
                this.P0[1].b(3, yieVar.h);
                if (yieVar.g != 0) {
                    mle mleVar = this.A0;
                    if (i3 == 1) {
                        mleVar.i(0);
                    } else {
                        mleVar.g(0);
                    }
                } else if (i3 == 2) {
                    this.A0.s(0);
                }
                this.z0.C0(0, nm.M(60.0f), null);
                r1();
            }
            i2 = i3;
        } else {
            this.h.setText(ki6.M0(2131751939, null));
            int themedColor = getThemedColor(aje.ye);
            int i8 = aje.ze;
            int themedColor2 = aje.e1(i8) ? getThemedColor(i8) : 0;
            int i9 = aje.Ae;
            int themedColor3 = aje.e1(i9) ? getThemedColor(i9) : 0;
            int i10 = aje.Be;
            int themedColor4 = aje.e1(i10) ? getThemedColor(i10) : 0;
            long j = yieVar.k;
            int i11 = (int) j;
            if (i11 == 0 && j != 0) {
                themedColor2 = 0;
            }
            long j2 = yieVar.l;
            int i12 = (int) j2;
            if (i12 == 0 && j2 != 0) {
                themedColor3 = 0;
            }
            long j3 = yieVar.m;
            int i13 = (int) j3;
            if (i13 == 0 && j3 != 0) {
                themedColor4 = 0;
            }
            int i14 = (int) yieVar.j;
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
            if (i2 == 1 || yieVar.g == 0) {
                this.A0.i(0);
            } else {
                this.A0.g(0);
            }
            this.z0.C0(0, nm.M(60.0f), null);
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
        w1d w1dVar = (i < 0 || i >= this.Z0.size()) ? this.d1 : (w1d) this.Z0.get(i);
        if (w1dVar == null) {
            return;
        }
        ValueAnimator valueAnimator = this.h2;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.h2.cancel();
        }
        gle[] gleVarArr = this.B0;
        gle gleVar = gleVarArr[0];
        gle gleVar2 = gleVarArr[1];
        gleVarArr[0] = gleVar2;
        gleVarArr[1] = gleVar;
        this.y0.removeView(gleVar2);
        this.y0.addView(gleVarArr[0], this.y0.indexOfChild(gleVarArr[1]) + 1);
        gle gleVar3 = gleVarArr[0];
        this.C0 = gleVar3;
        gleVar3.setBackground(gleVarArr[1].getBackground());
        this.C0.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
        z1(false);
        x1();
        gleVarArr[1].setVisibility(0);
        gleVarArr[1].setAlpha(1.0f);
        this.C0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h2 = ofFloat;
        ofFloat.addUpdateListener(new bg0(this, (byte) 14));
        this.h2.addListener(new zke(this, (byte) 0));
        this.h2.setInterpolator(h63.f);
        this.h2.setDuration(300L);
        this.h2.start();
        this.C0.getImageReceiver().v1 = (short) 300;
        this.C0.getImageReceiver().X(yt5.b(w1dVar.document), this.L1, null, null, null, w1dVar.document.size, "jpg", w1dVar, 1);
        this.C0.f();
        this.b1 = w1dVar;
        this.J1 = this.O0[2].w;
        w1();
    }

    public final void n1(int i, int i2, boolean z) {
        wn7 wn7Var;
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
                vsf[] vsfVarArr = this.O0;
                if (i3 >= vsfVarArr.length) {
                    break;
                }
                vsf vsfVar = vsfVarArr[i3];
                if (vsfVar != null) {
                    vsfVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.h1 != 0) {
            if (this.Y0 != null && aje.I.o()) {
                this.Y0.setTwoSided(true);
            }
            Drawable background = this.C0.getBackground();
            if (background instanceof wn7) {
                wn7Var = (wn7) background;
            } else {
                wn7Var = new wn7();
                wn7Var.t(this.C0);
                if (this.I1) {
                    wn7Var.p(false);
                }
            }
            wn7 wn7Var2 = wn7Var;
            wn7Var2.q(true, this.e1, this.g1, this.h1, this.i1);
            this.C0.setBackground(wn7Var2);
            this.o1 = wn7.g(this.e1, this.g1, this.h1, this.i1);
            this.p1 = 754974720;
        } else if (this.g1 != 0) {
            this.C0.setBackground(new GradientDrawable(wf0.c(this.m1), new int[]{this.e1, this.g1}));
            int X0 = nm.X0(nm.y0(this.e1, this.g1), false);
            this.p1 = X0;
            this.o1 = X0;
        } else {
            this.C0.setBackgroundColor(this.e1);
            int X02 = nm.X0(this.e1, false);
            this.p1 = X02;
            this.o1 = X02;
        }
        int i4 = aje.Wc;
        boolean e1 = aje.e1(i4);
        wke wkeVar = this.a;
        if (!e1 || (this.C0.getBackground() instanceof wn7)) {
            wkeVar.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        } else if (aje.r0() instanceof wn7) {
            getThemedColor(i4);
            wkeVar.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        }
        ImageView imageView = this.K0;
        if (imageView != null) {
            cke.s(imageView, aje.Tc, wkeVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.L0;
        if (imageView2 != null) {
            cke.s(imageView2, aje.Tc, wkeVar, PorterDuff.Mode.MULTIPLY);
        }
        gle gleVar = this.C0;
        if (gleVar != null) {
            gleVar.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
            this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
            this.C0.invalidate();
            if (aje.I.o() && (this.C0.getBackground() instanceof wn7)) {
                s01 s01Var = this.Y0;
                if (s01Var != null) {
                    s01Var.setTwoSided(true);
                }
                if (this.q1 < 0.0f) {
                    this.C0.getImageReceiver().U(((wn7) this.C0.getBackground()).h);
                }
            } else {
                this.C0.getImageReceiver().U(null);
                s01 s01Var2 = this.Y0;
                if (s01Var2 != null) {
                    s01Var2.setTwoSided(false);
                }
            }
            s01 s01Var3 = this.Y0;
            if (s01Var3 != null) {
                s01Var3.setProgress(this.q1);
            }
        }
        qke qkeVar = this.z0;
        if (qkeVar != null) {
            qkeVar.n1();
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
        gle gleVar;
        ImageView imageView;
        ImageView imageView2;
        ColorDrawable colorDrawable;
        wn7 wn7Var;
        yie yieVar = this.w;
        byte b = 0;
        byte b2 = this.b;
        if (b2 == 0 && yieVar == null) {
            this.C0.setBackground(aje.q0());
        } else {
            if (b2 == 2) {
                Object obj = this.G1;
                if (obj instanceof w1d) {
                    w1d w1dVar = (w1d) obj;
                    TLRPC.PhotoSize y = z ? og4.y(w1dVar.document.thumbs, 100, false, null, false) : null;
                    BitmapDrawable bitmapDrawable = y instanceof TLRPC.TL_photoStrippedSize ? new BitmapDrawable(xt5.B("b", y.bytes)) : null;
                    gle gleVar2 = this.C0;
                    gleVar2.a.X(yt5.b(w1dVar.document), this.L1, yt5.c(y, w1dVar.document), "100_100_b", bitmapDrawable, w1dVar.document.size, "jpg", w1dVar, 1);
                    gleVar2.f();
                } else if (obj instanceof qtf) {
                    qtf qtfVar = (qtf) obj;
                    int i4 = qtfVar.f;
                    int i5 = qtfVar.e;
                    int i6 = qtfVar.d;
                    int i7 = qtfVar.c;
                    int i8 = qtfVar.b;
                    this.m1 = i4;
                    n1(i8, 0, false);
                    if (i7 != 0) {
                        n1(i7, 1, false);
                    }
                    n1(i6, 2, false);
                    n1(i5, 3, false);
                    w1d w1dVar2 = this.b1;
                    if (w1dVar2 != null) {
                        gle gleVar3 = this.C0;
                        yt5 b3 = yt5.b(w1dVar2.document);
                        String str = this.L1;
                        w1d w1dVar3 = this.b1;
                        gleVar3.h(1, w1dVar3.document.size, b3, null, w1dVar3, str, null, "jpg");
                    } else if ("d".equals(qtfVar.a)) {
                        Point point = nm.q;
                        this.C0.setImageBitmap(mob.d(R.raw.default_pattern, Math.min(point.x, point.y), Math.max(point.x, point.y), Build.VERSION.SDK_INT >= 29 ? 1459617792 : wn7.g(i8, i7, i6, i5)));
                    }
                } else if (obj instanceof rtf) {
                    Bitmap bitmap = this.H1;
                    if (bitmap != null) {
                        this.C0.setImageBitmap(bitmap);
                    } else {
                        rtf rtfVar = (rtf) obj;
                        File file = rtfVar.e;
                        if (file != null) {
                            this.C0.p(file.getAbsolutePath(), this.L1, null);
                        } else {
                            File file2 = rtfVar.d;
                            if (file2 != null) {
                                this.C0.p(file2.getAbsolutePath(), this.L1, null);
                            } else if ("t".equals(rtfVar.a)) {
                                this.C0.setImageDrawable(aje.Z0(false));
                            } else {
                                int i9 = rtfVar.b;
                                if (i9 != 0) {
                                    this.C0.setImageResource(i9);
                                }
                            }
                        }
                    }
                } else if (obj instanceof yu6) {
                    yu6 yu6Var = (yu6) obj;
                    TLRPC.Photo photo = yu6Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize y2 = og4.y(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize y3 = og4.y(yu6Var.K.sizes, this.M1, true, null, false);
                        TLRPC.PhotoSize photoSize = y3 != y2 ? y3 : null;
                        this.C0.h(1, photoSize != null ? photoSize.size : 0, yt5.i(photoSize, yu6Var.K), yt5.i(y2, yu6Var.K), yu6Var, this.L1, "100_100_b", "jpg");
                    } else {
                        gle gleVar4 = this.C0;
                        String str2 = yu6Var.C;
                        String str3 = this.L1;
                        String str4 = yu6Var.D;
                        gleVar4.getClass();
                        gleVar4.l(yt5.g(str2), str3, yt5.g(str4), "100_100_b", null, null, 0, null);
                    }
                }
            } else if (yieVar == null) {
                this.C0.setBackground(aje.q0());
            } else {
                sf0 sf0Var = this.z1;
                if (sf0Var != null) {
                    sf0Var.dispose();
                    this.z1 = null;
                }
                int C0 = aje.C0(aje.ye);
                int i10 = (int) yieVar.j;
                int i11 = i10 != 0 ? i10 : C0;
                int C02 = aje.C0(aje.ze);
                long j = yieVar.k;
                int i12 = (int) j;
                if (i12 != 0) {
                    C02 = i12;
                } else if (j != 0) {
                    C02 = 0;
                }
                int C03 = aje.C0(aje.Ae);
                long j2 = yieVar.l;
                int i13 = (int) j2;
                if (i13 != 0) {
                    C03 = i13;
                } else if (j2 != 0) {
                    C03 = 0;
                }
                int C04 = aje.C0(aje.Be);
                long j3 = yieVar.m;
                int i14 = (int) j3;
                if (i14 != 0) {
                    C04 = i14;
                } else if (j3 != 0) {
                    i = 0;
                    if (!TextUtils.isEmpty(yieVar.o) || aje.c1()) {
                        i2 = C02;
                        i3 = C03;
                        r0 = aje.r0();
                        if (r0 != null) {
                            if (r0 instanceof wn7) {
                                ((wn7) r0).t(this.C0);
                            }
                            this.C0.setBackground(r0);
                        }
                    } else {
                        if (C03 != 0) {
                            Drawable background = this.C0.getBackground();
                            if (background instanceof wn7) {
                                wn7Var = (wn7) background;
                            } else {
                                wn7Var = new wn7();
                                wn7Var.t(this.C0);
                                if (this.I1) {
                                    wn7Var.p(false);
                                }
                            }
                            wn7 wn7Var2 = wn7Var;
                            i2 = C02;
                            i3 = C03;
                            wn7Var2.q(true, i11, i2, i3, i);
                            colorDrawable = wn7Var2;
                        } else {
                            i2 = C02;
                            i3 = C03;
                            if (i2 != 0) {
                                wf0 wf0Var = new wf0(wf0.c(yieVar.n), new int[]{i11, i2});
                                this.z1 = wf0Var.f(yu9.M0(3), new ble(this, b), 100L);
                                colorDrawable = wf0Var;
                            } else {
                                colorDrawable = new ColorDrawable(i11);
                            }
                        }
                        this.C0.setBackground(colorDrawable);
                        w1d w1dVar4 = this.b1;
                        if (w1dVar4 != null) {
                            gle gleVar5 = this.C0;
                            yt5 b4 = yt5.b(w1dVar4.document);
                            String str5 = this.L1;
                            w1d w1dVar5 = this.b1;
                            gleVar5.h(1, w1dVar5.document.size, b4, null, w1dVar5, str5, null, "jpg");
                        }
                    }
                    if (i2 != 0) {
                        int X0 = nm.X0(i11, false);
                        this.p1 = X0;
                        this.o1 = X0;
                    } else if (i3 != 0) {
                        this.o1 = wn7.g(i11, i2, i3, i);
                        this.p1 = 754974720;
                    } else {
                        int X02 = nm.X0(nm.y0(i11, i2), false);
                        this.p1 = X02;
                        this.o1 = X02;
                    }
                    gleVar = this.C0;
                    if (gleVar != null) {
                        gleVar.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
                        this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
                        this.C0.invalidate();
                        if (aje.I.o() && (this.C0.getBackground() instanceof wn7)) {
                            s01 s01Var = this.Y0;
                            if (s01Var != null) {
                                s01Var.setTwoSided(true);
                            }
                            if (this.q1 < 0.0f) {
                                this.C0.getImageReceiver().U(((wn7) this.C0.getBackground()).h);
                            }
                        } else {
                            this.C0.getImageReceiver().U(null);
                            s01 s01Var2 = this.Y0;
                            if (s01Var2 != null) {
                                s01Var2.setTwoSided(false);
                            }
                        }
                        s01 s01Var3 = this.Y0;
                        if (s01Var3 != null) {
                            s01Var3.setProgress(this.q1);
                        }
                    }
                    if (this.O0 != null) {
                        int i15 = 0;
                        while (true) {
                            vsf[] vsfVarArr = this.O0;
                            if (i15 >= vsfVarArr.length) {
                                break;
                            }
                            vsfVarArr[i15].b(0, i11);
                            this.O0[i15].b(1, i2);
                            this.O0[i15].b(2, i3);
                            this.O0[i15].b(3, i);
                            i15++;
                        }
                    }
                    imageView = this.K0;
                    wke wkeVar = this.a;
                    if (imageView != null) {
                        cke.s(imageView, aje.Tc, wkeVar, PorterDuff.Mode.MULTIPLY);
                    }
                    imageView2 = this.L0;
                    if (imageView2 != null) {
                        cke.s(imageView2, aje.Tc, wkeVar, PorterDuff.Mode.MULTIPLY);
                    }
                    f1();
                }
                i = C04;
                if (TextUtils.isEmpty(yieVar.o)) {
                }
                i2 = C02;
                i3 = C03;
                r0 = aje.r0();
                if (r0 != null) {
                }
                if (i2 != 0) {
                }
                gleVar = this.C0;
                if (gleVar != null) {
                }
                if (this.O0 != null) {
                }
                imageView = this.K0;
                wke wkeVar2 = this.a;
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
        jr5 jr5Var = this.parentLayout;
        if (jr5Var == null || jr5Var.getBottomSheet() == null) {
            return;
        }
        this.parentLayout.getBottomSheet().E(getThemedColor(aje.b5));
        if (this.b != 2 || this.O1 == 0) {
            return;
        }
        this.parentLayout.getBottomSheet().u0(-16777216);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        yv7.f(this.currentAccount).b(this, yv7.v3);
        yv7.e().b(this, yv7.r4);
        yv7.e().b(this, yv7.s4);
        getNotificationCenter().b(this, yv7.D5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            yv7.e().b(this, yv7.I4);
        }
        if (b == 2 || b == 1) {
            aje.N = true;
        }
        if (b == 0 && this.w == null) {
            this.J1 = aje.f0;
        } else {
            Point point = nm.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / nm.p));
            sb.append("_");
            this.L1 = emb.k(sb, (int) (max / nm.p), "_f");
            this.M1 = Math.max(point.x, point.y);
            yv7.e().b(this, yv7.o4);
            yv7.e().b(this, yv7.n4);
            this.y1 = au3.q(this.currentAccount).k();
            if (this.Z0 == null) {
                this.Z0 = new ArrayList();
                xl7.b0(this.currentAccount).p0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        yv7.f(this.currentAccount).n(this, yv7.v3);
        yv7.e().n(this, yv7.r4);
        yv7.e().n(this, yv7.s4);
        getNotificationCenter().n(this, yv7.D5);
        i8a i8aVar = this.p0;
        if (i8aVar != null && this.V != null) {
            i8aVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.V);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.u1 == null) {
            nm.h3(new u0b((byte) 8));
        }
        int i = yv7.I4;
        if (b == 2) {
            Bitmap bitmap = this.B1;
            if (bitmap != null) {
                bitmap.recycle();
                this.B1 = null;
            }
            this.a.k(null, null, null);
            yv7.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            yv7.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            yv7.e().n(this, yv7.o4);
            yv7.e().n(this, yv7.n4);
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
        aje.b = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        m82 m82Var = this.t0;
        if (m82Var != null) {
            m82Var.f();
        }
        mle mleVar = this.A0;
        if (mleVar != null) {
            mleVar.f();
        }
        if (this.J1) {
            this.A1.b(true);
        }
        aje.b = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a1();
            try {
                dff dffVar = this.o0;
                if (dffVar != null) {
                    nm.B3(dffVar, getThemedColor(aje.m8));
                }
                s01 s01Var = this.Y0;
                if (s01Var != null) {
                    s01Var.setOuterColor(getThemedColor(aje.Ej));
                    this.Y0.invalidate();
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (z || this.b != 2) {
            return;
        }
        this.a.k(null, null, null);
        yv7.e().k(yv7.I4, new Object[0]);
    }

    public final void p1(long j) {
        this.O1 = j;
        this.P1 = j == 0 || j == getUserConfig().e();
    }

    public final void q1(om1 om1Var) {
        float f;
        if (this.C0 == null) {
            return;
        }
        aha ahaVar = this.a.c.a[0];
        Bitmap bitmap = ahaVar.g;
        if (bitmap == null || ahaVar.h != null) {
            f = this.c2 + 0.0f;
        } else {
            float width = bitmap.getWidth();
            f = ((this.C0.getMeasuredWidth() - (Math.max(this.C0.getMeasuredWidth() / width, this.C0.getMeasuredHeight() / bitmap.getHeight()) * width)) / 2.0f) + this.c2 + 0.0f;
        }
        om1Var.g0(om1Var.getY() - ((-this.C0.N) + 0.0f), f, this.R1 ? this.s1 * this.t1 : 0.0f, this.C0.getMeasuredHeight());
    }

    public final void r1() {
        if (this.y0 == null || this.P0 == null || this.w.g == 0) {
            return;
        }
        SharedPreferences g1 = gj7.g1();
        if (g1.getBoolean("bganimationhint", false)) {
            return;
        }
        if (this.F0 == null) {
            zm5 zm5Var = new zm5(getParentActivity(), 8);
            this.F0 = zm5Var;
            zm5Var.setShowingDuration(5000L);
            this.F0.setAlpha(0.0f);
            this.F0.setVisibility(4);
            this.F0.setText(ki6.M0(2131753705, null));
            this.F0.setExtraTranslationY(nm.M(6.0f));
            this.p0.addView(this.F0, nqh.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        nm.i3(new oeb(this, g1, (byte) 25), 500L);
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
                    w1d w1dVar = this.b1;
                    if (w1dVar == null) {
                        indexOf = 0;
                    } else {
                        indexOf = arrayList.indexOf(w1dVar) + (b == 2 ? 1 : 0);
                    }
                    this.W0.g1(indexOf, (this.U0.getMeasuredWidth() - nm.M(124.0f)) / 2);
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
            s01 s01Var = this.Y0;
            if (!s01Var.Q) {
                float f = this.q1;
                if (f < 0.0f) {
                    float f2 = -f;
                    this.q1 = f2;
                    s01Var.setProgress(f2);
                }
            }
        }
        FrameLayout[] frameLayoutArr = this.Q0;
        if (!z2) {
            char c = i == 0 ? (char) 1 : (char) 0;
            if (z) {
                frameLayoutArr[i].setVisibility(0);
                if (b == 1) {
                    this.z0.setTranslationY(i == 1 ? -nm.M(21.0f) : 0.0f);
                    this.O0[2].setAlpha(z3 ? 1.0f : 0.0f);
                    this.O0[0].setAlpha(z3 ? 0.0f : 1.0f);
                    if (i == 1) {
                        frameLayoutArr[i].setAlpha(1.0f);
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        frameLayoutArr[c].setAlpha(0.0f);
                    }
                    nm.x1(this.a0.I[1]);
                } else if (b == 2) {
                    this.z0.setTranslationY(nm.M((this.F1 == null ? 0 : 58) + 72) + (-nm.M(i == 0 ? 343.0f : 316.0f)) + (e1() ? nm.n : 0));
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
                    nm.x1(this.a0.I[1]);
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
                arrayList2.add(ObjectAnimator.ofFloat(this.z0, (Property<qke, Float>) View.TRANSLATION_Y, i == 1 ? -nm.M(21.0f) : 0.0f));
                vsf vsfVar = this.O0[2];
                Property property = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(vsfVar, (Property<vsf, Float>) property, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.O0[0], (Property<vsf, Float>) property, z3 ? 0.0f : 1.0f));
                if (i == 1) {
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property, 0.0f, 1.0f));
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i5], (Property<FrameLayout, Float>) property, 0.0f));
                }
                nm.x1(this.a0.I[1]);
            } else if (b == 2) {
                qke qkeVar = this.z0;
                Property property2 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(qkeVar, (Property<qke, Float>) property2, nm.M((this.F1 == null ? 0 : 58) + 72) + (-frameLayoutArr[i].getMeasuredHeight()) + (e1() ? nm.n : 0)));
                vsf vsfVar2 = this.O0[2];
                Property property3 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(vsfVar2, (Property<vsf, Float>) property3, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.O0[0], (Property<vsf, Float>) property3, z3 ? 0.0f : 1.0f));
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
                nm.x1(this.a0.I[1]);
            }
        } else {
            qke qkeVar2 = this.z0;
            Property property4 = View.TRANSLATION_Y;
            arrayList2.add(ObjectAnimator.ofFloat(qkeVar2, (Property<qke, Float>) property4, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property4, r6.getMeasuredHeight()));
            vsf vsfVar3 = this.O0[0];
            Property property5 = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(vsfVar3, (Property<vsf, Float>) property5, 1.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.O0[2], (Property<vsf, Float>) property5, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.C0, (Property<gle, Float>) property5, 1.0f));
        }
        this.w1.playTogether(arrayList2);
        this.w1.addListener(new ale(this, z, i5, i, z3));
        this.w1.setInterpolator(h63.g);
        this.w1.setDuration(200L);
        this.w1.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(wie wieVar) {
        this.a.a = wieVar;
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
        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + nm.n;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        ti1 ti1Var = new ti1(this, getParentActivity(), canvas, (this.T1.getMeasuredWidth() / 2.0f) + f, (this.T1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 2);
        this.m2 = ti1Var;
        ti1Var.setOnTouchListener(new q52((byte) 24));
        this.n2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o2 = ofFloat;
        ofFloat.addUpdateListener(new ui1(this, (byte) 3));
        this.o2.addListener(new zke(this, (byte) 6));
        this.o2.setDuration(400L);
        this.o2.setInterpolator(sw3.e);
        this.o2.start();
        frameLayout.addView(this.m2, new ViewGroup.LayoutParams(-1, -1));
        nm.h3(new ike(this, (byte) 2));
    }

    public final void u1(boolean z) {
        long j = this.O1;
        if (j > 0) {
            this.E1.c(ki6.M0(2131754165, null));
            return;
        }
        if (j >= 0) {
            this.E1.c(ki6.M0(2131754167, null));
            return;
        }
        tub O0 = getMessagesController().O0(Long.valueOf(-this.O1));
        hle hleVar = this.E1;
        byte b = 1;
        if (O0 == null) {
            hleVar.c(ki6.a0(null, null, 2131754166, ki6.M0(2131754900, null).toLowerCase()));
            return;
        }
        hleVar.c(ki6.a0(null, null, 2131754166, O0.title));
        ahd ahdVar = this.a2;
        if (ahdVar != null && ahdVar.level < b1()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
            so2 so2Var = this.v1;
            if (so2Var == null) {
                so2Var = new so2(R.drawable.mini_switch_lock, 0);
                this.v1 = so2Var;
                so2Var.n = 1;
            }
            spannableStringBuilder.setSpan(so2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ki6.G(b1(), "ReactionLevelRequiredBtn", new Object[0]));
            this.E1.b(spannableStringBuilder, z);
            return;
        }
        ahd ahdVar2 = this.a2;
        if (ahdVar2 != null) {
            this.E1.b(null, z);
            return;
        }
        if (this.O1 >= 0 || this.Y1 || this.Z1 || ahdVar2 != null) {
            return;
        }
        this.Y1 = true;
        getMessagesController().I0().a(this.O1, new lke(this, b));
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
        if (obj instanceof w1d) {
            w1d w1dVar = (w1d) obj;
            String t = og4.t(null, w1dVar.document);
            if (TextUtils.isEmpty(t)) {
                return;
            }
            og4.I(this.currentAccount);
            File M = og4.M(w1dVar.document, null, true, true);
            j = w1dVar.document.size;
            str = t;
            file = M;
        } else {
            if (!(obj instanceof yu6)) {
                return;
            }
            yu6 yu6Var = (yu6) obj;
            TLRPC.Photo photo = yu6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize y = og4.y(photo.sizes, this.M1, true, null, false);
                og4.I(this.currentAccount);
                file = og4.M(y, null, true, true);
                str = og4.t(null, y);
                i = y.size;
            } else {
                file = xt5.w(yu6Var.C);
                str = file.getName();
                i = yu6Var.G;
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
            au3.q(i2).v(this);
            this.C0.invalidate();
            if (b == 2) {
                if (j == 0 || this.O1 != 0) {
                    this.x0.setSubtitle(null);
                } else {
                    this.x0.setSubtitle(nm.j0(j, false, false));
                }
            }
        } else {
            au3.q(i2).a(str, null, this);
            if (b == 2 && this.O1 == 0) {
                this.x0.setSubtitle(ki6.M0(2131748417, null));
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
        hle hleVar = this.E1;
        if (hleVar != null) {
            hleVar.setAlpha(exists ? 1.0f : 0.5f);
        }
        hle hleVar2 = this.F1;
        if (hleVar2 != null) {
            hleVar2.setAlpha(exists ? 1.0f : 0.5f);
        }
    }

    public final void x1() {
        this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
        this.C0.invalidate();
        this.U0.n1();
        if (this.q1 >= 0.0f) {
            this.C0.getImageReceiver().U(null);
        } else {
            if (Build.VERSION.SDK_INT >= 29) {
                this.C0.getImageReceiver().O(null);
            }
            if (this.C0.getBackground() instanceof wn7) {
                this.C0.getImageReceiver().U(((wn7) this.C0.getBackground()).h);
            }
        }
        this.a.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        f1();
    }

    public final void y1() {
        byte b = 2;
        byte b2 = this.b;
        byte b3 = 1;
        if (b2 == 1 || b2 == 2) {
            if (this.b1 == null && (this.G1 instanceof qtf)) {
                this.O0[2].a(false, true);
            }
            this.O0[this.b1 != null ? (char) 2 : (char) 0].setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            vsf vsfVar = this.O0[2];
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(vsfVar, (Property<vsf, Float>) property, this.b1 != null ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.O0[0], (Property<vsf, Float>) property, this.b1 != null ? 0.0f : 1.0f));
            animatorSet.addListener(new zke(this, b3));
            animatorSet.setInterpolator(h63.g);
            animatorSet.setDuration(200L);
            animatorSet.start();
            return;
        }
        boolean isEnabled = this.O0[0].isEnabled();
        w1d w1dVar = this.b1;
        if (isEnabled == (w1dVar != null)) {
            return;
        }
        if (w1dVar == null) {
            this.O0[0].a(false, true);
        }
        this.O0[0].setEnabled(this.b1 != null);
        if (this.b1 != null) {
            this.O0[0].setVisibility(0);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.O0[1].getLayoutParams();
        AnimatorSet animatorSet2 = new AnimatorSet();
        int M = (nm.M(9.0f) + layoutParams.width) / 2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.O0[0], (Property<vsf, Float>) View.ALPHA, this.b1 == null ? 0.0f : 1.0f));
        vsf vsfVar2 = this.O0[0];
        Property property2 = View.TRANSLATION_X;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(vsfVar2, (Property<vsf, Float>) property2, this.b1 != null ? 0.0f : M));
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.O0[1], (Property<vsf, Float>) property2, this.b1 == null ? -M : 0.0f));
        animatorSet2.setInterpolator(h63.g);
        animatorSet2.setDuration(200L);
        animatorSet2.addListener(new zke(this, b));
        animatorSet2.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r12 != 0) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z1(boolean z) {
        char c;
        int i;
        float f;
        char c2;
        uke ukeVar;
        boolean z2;
        int i2;
        BlendMode blendMode;
        int i3 = Build.VERSION.SDK_INT;
        byte b = this.b;
        yie yieVar = this.w;
        if (i3 >= 29) {
            if (b == 0) {
                i2 = yieVar != null ? (int) yieVar.l : getThemedColor(aje.Ae);
            } else if (b == 1) {
                i2 = aje.C0(aje.Ae);
                long j = yieVar.l;
                int i4 = (int) j;
                if (i4 != 0) {
                    i2 = i4;
                }
            } else {
                if (this.G1 instanceof qtf) {
                    i2 = this.h1;
                }
                i2 = 0;
            }
            if (i2 == 0 || this.q1 < 0.0f) {
                this.C0.getImageReceiver().O(null);
            } else {
                ImageReceiver imageReceiver = this.C0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.O(blendMode);
            }
        }
        byte b2 = 4;
        if (this.I0 != null) {
            if (b == 2) {
                z2 = this.g1 != 0;
                c = 2;
            } else {
                if (b == 1) {
                    int C0 = aje.C0(aje.ze);
                    long j2 = yieVar.k;
                    c = 2;
                    int i5 = (int) j2;
                    if (i5 != 0) {
                        C0 = i5;
                    } else if (j2 != 0) {
                        C0 = 0;
                    }
                    if (C0 != 0) {
                        z2 = true;
                    }
                } else {
                    c = 2;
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
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.I0, (Property<uke, Float>) View.ALPHA, z2 ? 1.0f : 0.0f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.I0, (Property<uke, Float>) View.SCALE_X, z2 ? 1.0f : 0.0f);
                    f = 1.0f;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.I0, (Property<uke, Float>) View.SCALE_Y, z2 ? 1.0f : 0.0f);
                    vsf vsfVar = this.O0[0];
                    Property property = View.TRANSLATION_X;
                    c2 = 5;
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(vsfVar, (Property<vsf, Float>) property, z2 ? nm.M(34.0f) : 0.0f);
                    i = 0;
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.O0[1], (Property<vsf, Float>) property, z2 ? -nm.M(34.0f) : 0.0f);
                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.O0[c], (Property<vsf, Float>) property, z2 ? nm.M(34.0f) : 0.0f);
                    Animator[] animatorArr = new Animator[6];
                    animatorArr[0] = ofFloat;
                    animatorArr[1] = ofFloat2;
                    animatorArr[c] = ofFloat3;
                    animatorArr[3] = ofFloat4;
                    animatorArr[4] = ofFloat5;
                    animatorArr[5] = ofFloat6;
                    animatorSet2.playTogether(animatorArr);
                    this.M0.setDuration(180L);
                    this.M0.addListener(new zke(this, b2));
                    this.M0.setInterpolator(h63.g);
                    this.M0.start();
                } else {
                    i = 0;
                    f = 1.0f;
                    c2 = 5;
                    this.I0.setAlpha(z2 ? 1.0f : 0.0f);
                    this.I0.setScaleX(z2 ? 1.0f : 0.0f);
                    this.I0.setScaleY(z2 ? 1.0f : 0.0f);
                    this.O0[0].setTranslationX(z2 ? nm.M(34.0f) : 0.0f);
                    this.O0[1].setTranslationX(z2 ? -nm.M(34.0f) : 0.0f);
                    this.O0[c].setTranslationX(z2 ? nm.M(34.0f) : 0.0f);
                }
                ukeVar = this.J0;
                if (ukeVar == null) {
                    int i6 = ukeVar.getTag() != null ? 1 : i;
                    this.J0.setTag(1);
                    if (i6 != 1) {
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
                            this.P0[0].setTranslationX(-nm.M(34.0f));
                            this.P0[1].setTranslationX(nm.M(34.0f));
                            return;
                        }
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.N0 = animatorSet4;
                        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.J0, (Property<uke, Float>) View.ALPHA, f);
                        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.J0, (Property<uke, Float>) View.SCALE_X, f);
                        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.J0, (Property<uke, Float>) View.SCALE_Y, f);
                        vsf vsfVar2 = this.P0[0];
                        Property property2 = View.TRANSLATION_X;
                        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(vsfVar2, (Property<vsf, Float>) property2, -nm.M(34.0f));
                        ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(this.P0[1], (Property<vsf, Float>) property2, nm.M(34.0f));
                        int i7 = c2;
                        Animator[] animatorArr2 = new Animator[i7];
                        animatorArr2[0] = ofFloat7;
                        animatorArr2[1] = ofFloat8;
                        animatorArr2[c] = ofFloat9;
                        animatorArr2[3] = ofFloat10;
                        animatorArr2[4] = ofFloat11;
                        animatorSet4.playTogether(animatorArr2);
                        this.N0.setDuration(180L);
                        this.N0.addListener(new zke(this, i7));
                        this.N0.setInterpolator(h63.g);
                        this.N0.start();
                        return;
                    }
                    return;
                }
                return;
            }
        } else {
            c = 2;
        }
        i = 0;
        f = 1.0f;
        c2 = 5;
        ukeVar = this.J0;
        if (ukeVar == null) {
        }
    }

    @Override // yt3
    public final void j(long j, long j2) {
    }

    @Override // yt3
    public final void n(long j, long j2) {
    }

    public ple(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new wke(this);
        this.d = true;
        this.n = 1;
        oie oieVar = new oie(this, 0, false);
        this.W = oieVar;
        oie oieVar2 = new oie(this, 0, true);
        this.X = oieVar2;
        oie oieVar3 = new oie(this, 1, false);
        this.Y = oieVar3;
        oie oieVar4 = new oie(this, 1, true);
        this.Z = oieVar4;
        this.c0 = -1;
        this.d0 = new ike(this, (byte) 0);
        this.B0 = new gle[2];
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
        this.X1 = new j05(getParentActivity(), new afe(this, (byte) 1));
        this.Y1 = false;
        this.Z1 = false;
        this.b = (byte) 2;
        this.G1 = obj;
        this.H1 = bitmap;
        this.I1 = z;
        if (obj instanceof qtf) {
            qtf qtfVar = (qtf) obj;
            this.J1 = qtfVar.i;
            w1d w1dVar = qtfVar.g;
            this.b1 = w1dVar;
            if (w1dVar != null) {
                float f = qtfVar.h;
                this.q1 = f;
                if (f < 0.0f && !aje.I.o()) {
                    this.q1 *= -1.0f;
                }
            }
        }
        oieVar.v = true;
        oieVar3.v = true;
        oieVar2.v = true;
        oieVar4.v = true;
    }

    public ple(zie zieVar) {
        this(zieVar, false, 0, false, false);
    }
}
