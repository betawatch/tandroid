package org.telegram.ui;

import android.animation.AnimatorSet;
import android.animation.IntEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import android.text.style.URLSpan;
import android.util.Property;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Stack;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class l extends gm5 implements ss7 {
    public static Paint A1;
    public static Paint B1;
    public static Paint C1;
    public static Paint D1;
    public static Paint E1;
    public static Paint G1;
    public static TextPaint l1;
    public static TextPaint m1;
    public static TextPaint n1;
    public static TextPaint o1;
    public static TextPaint p1;
    public static TextPaint q1;
    public static TextPaint r1;
    public static TextPaint s1;
    public static Paint t1;
    public static Paint u1;
    public static Paint v1;
    public static Paint w1;
    public static Paint x1;
    public static Paint y1;
    public static Paint z1;
    public final Paint A0;
    public final Paint B0;
    public final Paint C0;
    public boolean D0;
    public final Paint E0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout F0;
    public TextView G0;
    public Rect H0;
    public n7g I0;
    public n7g J0;
    public int K0;
    public int L0;
    public int M0;
    public final boolean N;
    public int N0;
    public final wx O;
    public boolean O0;
    public Activity P;
    public fx P0;
    public org.telegram.ui.ActionBar.e Q;
    public fx Q0;
    public final ArrayList R;
    public fv R0;
    public View S;
    public int S0;
    public FrameLayout T;
    public ate T0;
    public TextureView U;
    public ate U0;
    public ny V;
    public mj8 V0;
    public WebChromeClient.CustomViewCallback W;
    public final ep W0;
    public WindowInsets X;
    public final ke[] X0;
    public boolean Y;
    public boolean Y0;
    public boolean Z;
    public s56 Z0;
    public boolean a0;
    public rg7 a1;
    public int b0;
    public int b1;
    public int c0;
    public ValueAnimator c1;
    public byte d0;
    public float d1;
    public Runnable e0;
    public final tm e1;
    public long f0;
    public final tm f1;
    public final DecelerateInterpolator g0;
    public final ArrayList h0;
    public WindowManager.LayoutParams i0;
    public ArticleViewer$WindowView j0;
    public a k0;
    public gv l0;
    public ib m0;
    public ku n0;
    public sy0 o0;
    public Paint p0;
    public Drawable q0;
    public Paint r0;
    public boolean s0;
    public float t0;
    public c6 u0;
    public ImageView v0;
    public ImageView w0;
    public xo x0;
    public k[] y0;
    public AnimatorSet z0;
    public static final HashSet g1 = new HashSet();
    public static volatile l h1 = null;
    public static final b i1 = new b("innerTranslationX", (byte) 0);
    public static final TextPaint j1 = new TextPaint(1);
    public static final rx k1 = new rx();
    public static final WeakHashMap F1 = new WeakHashMap();

    public l(org.telegram.ui.ActionBar.e eVar) {
        this.R = new ArrayList();
        this.c0 = 1;
        this.g0 = new DecelerateInterpolator(1.5f);
        this.h0 = new ArrayList();
        this.A0 = new Paint();
        this.B0 = new Paint();
        this.C0 = new Paint();
        this.E0 = new Paint();
        this.O0 = false;
        this.P0 = null;
        this.Q0 = null;
        this.W0 = new ep(new int[]{ws7.r, ws7.s});
        this.X0 = new ke[2];
        this.b1 = -1;
        ku kuVar = new ku(this, (byte) 1);
        t43 t43Var = t43.h;
        this.e1 = new tm(kuVar, 320L, t43Var);
        this.f1 = new tm(new ku(this, (byte) 4), 320L, t43Var);
        this.N = true;
        this.O = new wx(this, eVar);
        W(eVar.getParentActivity(), eVar);
    }

    public static int A(urc urcVar) {
        if (urcVar instanceof jsc) {
            return A(urcVar.parentRichText) | 4;
        }
        if (urcVar instanceof msc) {
            return A(urcVar.parentRichText) | 2;
        }
        if (urcVar instanceof asc) {
            return A(urcVar.parentRichText) | 1;
        }
        if (urcVar instanceof ysc) {
            return A(urcVar.parentRichText) | 16;
        }
        if (urcVar instanceof usc) {
            return A(urcVar.parentRichText) | 32;
        }
        if (urcVar instanceof hsc) {
            return A(urcVar.parentRichText) | 8;
        }
        if (urcVar instanceof rsc) {
            return A(urcVar.parentRichText) | 8;
        }
        if (urcVar instanceof zsc) {
            long j = ((zsc) urcVar).webpage_id;
            urc urcVar2 = urcVar.parentRichText;
            return j != 0 ? A(urcVar2) | 512 : A(urcVar2) | 8;
        }
        if (urcVar instanceof vsc) {
            return A(urcVar.parentRichText) | 128;
        }
        if (urcVar instanceof wsc) {
            return A(urcVar.parentRichText) | 256;
        }
        if (urcVar instanceof nsc) {
            return A(urcVar.parentRichText) | 64;
        }
        if (urcVar != null) {
            return A(urcVar.parentRichText);
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x038a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static TextPaint B(gm5 gm5Var, urc urcVar, urc urcVar2, wjc wjcVar) {
        int i;
        int i2;
        int v0;
        SparseArray sparseArray;
        int M;
        int v02;
        int M2;
        int M3;
        int M4;
        int M5;
        int i3;
        int M6;
        int i4;
        int M7;
        int A = A(urcVar2);
        int M8 = pm.M(14.0f);
        ((l) gm5Var).getClass();
        rx rxVar = k1;
        rxVar.getClass();
        SparseArray sparseArray2 = rxVar.x;
        SparseArray sparseArray3 = rxVar.w;
        SparseArray sparseArray4 = rxVar.t;
        SparseArray sparseArray5 = rxVar.c;
        SparseArray sparseArray6 = rxVar.b;
        int M9 = pm.M(oia.V0 - 16);
        if (wjcVar instanceof jlc) {
            urc urcVar3 = ((jlc) wjcVar).caption.text;
            if (urcVar3 == urcVar2 || urcVar3 == urcVar) {
                M7 = pm.M(14.0f);
                sparseArray5 = sparseArray6;
            } else {
                M7 = pm.M(12.0f);
            }
            M8 = M7;
            v0 = ave.v0(null, ave.s6, false);
        } else if (wjcVar instanceof elc) {
            urc urcVar4 = ((elc) wjcVar).caption.text;
            if (urcVar4 == urcVar2 || urcVar4 == urcVar) {
                M6 = pm.M(14.0f);
                sparseArray5 = sparseArray6;
            } else {
                M6 = pm.M(12.0f);
            }
            M8 = M6;
            v0 = ave.v0(null, ave.s6, false);
        } else {
            if (wjcVar instanceof ulc) {
                sparseArray = rxVar.d;
                M8 = pm.M(23.0f);
                i2 = ave.v0(null, ave.A6, false);
            } else if (wjcVar instanceof clc) {
                sparseArray = rxVar.e;
                M8 = pm.M(14.0f);
                i2 = ave.v0(null, ave.A6, false);
            } else if (wjcVar instanceof bkc) {
                sparseArray = rxVar.o;
                M8 = pm.M(14.0f);
                i2 = ave.v0(null, ave.s6, false);
            } else if (wjcVar instanceof tkc) {
                sparseArray = rxVar.p;
                M8 = pm.M(14.0f);
                i2 = ave.v0(null, ave.s6, false);
            } else if (wjcVar instanceof rlc) {
                sparseArray = rxVar.g;
                M8 = pm.M(20.0f);
                i2 = ave.v0(null, ave.A6, false);
            } else if (wjcVar instanceof vkc) {
                sparseArray = rxVar.f;
                M8 = pm.M(20.0f);
                i2 = ave.v0(null, ave.A6, false);
            } else if (wjcVar instanceof qlc) {
                sparseArray = rxVar.h;
                M8 = pm.M(17.0f);
                i2 = ave.v0(null, ave.A6, false);
            } else if (wjcVar instanceof wkc) {
                sparseArray = rxVar.i;
                M8 = pm.M(18.0f);
                i2 = ave.v0(null, ave.A6, false);
            } else if (wjcVar instanceof xkc) {
                sparseArray = rxVar.j;
                M8 = pm.M(16.0f);
                i2 = ave.v0(null, ave.A6, false);
            } else if (wjcVar instanceof ykc) {
                sparseArray = rxVar.k;
                M8 = pm.M(15.0f);
                i2 = ave.v0(null, ave.A6, false);
            } else if (wjcVar instanceof zkc) {
                sparseArray = rxVar.l;
                M8 = pm.M(14.0f);
                i2 = ave.v0(null, ave.A6, false);
            } else if (wjcVar instanceof alc) {
                sparseArray = rxVar.m;
                M8 = pm.M(13.0f);
                i2 = ave.v0(null, ave.A6, false);
            } else {
                if (!(wjcVar instanceof blc)) {
                    if (wjcVar instanceof dkc) {
                        dkc dkcVar = (dkc) wjcVar;
                        if (dkcVar.text == urcVar) {
                            M8 = pm.M(15.0f);
                            i3 = ave.v0(null, ave.A6, false);
                        } else if (dkcVar.caption_text == urcVar) {
                            M8 = pm.M(14.0f);
                            i3 = ave.v0(null, ave.s6, false);
                            sparseArray4 = sparseArray6;
                        } else {
                            sparseArray4 = null;
                            i3 = -65536;
                        }
                        i2 = i3;
                        sparseArray5 = sparseArray4;
                        i = 0;
                    } else if (wjcVar instanceof mlc) {
                        mlc mlcVar = (mlc) wjcVar;
                        if (mlcVar.text == urcVar) {
                            M8 = pm.M(15.0f);
                            i3 = ave.v0(null, ave.A6, false);
                        } else if (mlcVar.caption_text == urcVar) {
                            M8 = pm.M(14.0f);
                            i3 = ave.v0(null, ave.s6, false);
                            sparseArray4 = sparseArray6;
                        } else {
                            i3 = -65536;
                            sparseArray4 = null;
                        }
                        i2 = i3;
                        sparseArray5 = sparseArray4;
                        i = 0;
                    } else if (wjcVar instanceof llc) {
                        llc llcVar = (llc) wjcVar;
                        int i5 = llcVar.codeLength;
                        if (i5 < 0) {
                            i5 = ip6.o(llcVar.text).length();
                            llcVar.codeLength = i5;
                        }
                        int i6 = i5 > 500 ? 3 : i5 > 220 ? 2 : i5 > 80 ? 1 : 0;
                        SparseArray sparseArray7 = rxVar.s;
                        M8 = pm.M(14 - i6);
                        A |= 4;
                        i = i6 << 16;
                        sparseArray5 = sparseArray7;
                        i2 = ave.v0(null, ave.A6, false);
                    } else if (wjcVar instanceof ilc) {
                        sparseArray = rxVar.q;
                        M8 = pm.M(16.0f);
                        i2 = ave.v0(null, ave.A6, false);
                    } else if (I(wjcVar)) {
                        sparseArray = rxVar.r;
                        M8 = pm.M(16.0f);
                        i2 = ave.v0(null, ave.A6, false);
                    } else if (wjcVar instanceof pkc) {
                        urc urcVar5 = ((pkc) wjcVar).caption.text;
                        if (urcVar5 == urcVar2 || urcVar5 == urcVar) {
                            M5 = pm.M(14.0f);
                            sparseArray5 = sparseArray6;
                        } else {
                            M5 = pm.M(12.0f);
                        }
                        M8 = M5;
                        v0 = ave.v0(null, ave.s6, false);
                    } else if (wjcVar instanceof olc) {
                        urc urcVar6 = ((olc) wjcVar).caption.text;
                        if (urcVar6 == urcVar2 || urcVar6 == urcVar) {
                            M4 = pm.M(14.0f);
                            sparseArray5 = sparseArray6;
                        } else {
                            M4 = pm.M(12.0f);
                        }
                        M8 = M4;
                        v0 = ave.v0(null, ave.s6, false);
                    } else if (wjcVar instanceof jkc) {
                        urc urcVar7 = ((jkc) wjcVar).caption.text;
                        if (urcVar7 == urcVar2 || urcVar7 == urcVar) {
                            M3 = pm.M(14.0f);
                            sparseArray5 = sparseArray6;
                        } else {
                            M3 = pm.M(12.0f);
                        }
                        M8 = M3;
                        v0 = ave.v0(null, ave.s6, false);
                    } else if (wjcVar instanceof qkc) {
                        ylc ylcVar = ((qkc) wjcVar).caption;
                        if (urcVar2 == ylcVar.text) {
                            M8 = pm.M(14.0f);
                            v0 = ave.v0(null, ave.s6, false);
                            sparseArray5 = sparseArray6;
                        } else if (urcVar2 == ylcVar.credit) {
                            M8 = pm.M(12.0f);
                            v0 = ave.v0(null, ave.s6, false);
                        } else if (urcVar2 != null) {
                            sparseArray5 = rxVar.u;
                            M8 = pm.M(14.0f);
                            v0 = ave.v0(null, ave.A6, false);
                        } else {
                            v0 = -65536;
                            sparseArray5 = null;
                        }
                    } else {
                        if (wjcVar instanceof wlc) {
                            if (urcVar2 == ((wlc) wjcVar).caption.text) {
                                M2 = pm.M(14.0f);
                                sparseArray2 = sparseArray3;
                            } else {
                                M2 = pm.M(12.0f);
                            }
                            M8 = M2;
                            v02 = ave.v0(null, ave.A6, false);
                        } else if (wjcVar instanceof zjc) {
                            if (urcVar2 == ((zjc) wjcVar).caption.text) {
                                M = pm.M(14.0f);
                                sparseArray2 = sparseArray3;
                            } else {
                                M = pm.M(12.0f);
                            }
                            M8 = M;
                            v02 = ave.v0(null, ave.A6, false);
                        } else if (wjcVar instanceof nlc) {
                            sparseArray = rxVar.y;
                            M8 = pm.M(15.0f);
                            i2 = ave.v0(null, ave.s6, false);
                        } else if (wjcVar instanceof mkc) {
                            sparseArray = rxVar.z;
                            M8 = pm.M(15.0f);
                            i2 = ave.v0(null, ave.A6, false);
                        } else if (wjcVar instanceof slc) {
                            sparseArray5 = rxVar.A;
                            M8 = pm.M(15.0f);
                            v0 = ave.v0(null, ave.A6, false);
                        } else {
                            i = 0;
                            i2 = -65536;
                            sparseArray5 = null;
                        }
                        i2 = v02;
                        sparseArray5 = sparseArray2;
                        i = 0;
                    }
                    i4 = A & 256;
                    if (i4 == 0 || (A & 128) != 0) {
                        M8 -= pm.M(4.0f);
                    }
                    if (sparseArray5 == null) {
                        if (rxVar.a == null) {
                            TextPaint textPaint = new TextPaint(1);
                            rxVar.a = textPaint;
                            textPaint.setColor(-65536);
                        }
                        rxVar.a.setTextSize(pm.M(14.0f));
                        return rxVar.a;
                    }
                    int i7 = i | A;
                    TextPaint textPaint2 = (TextPaint) sparseArray5.get(i7);
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint(1);
                        if ((A & 4) != 0) {
                            textPaint2.setTypeface(pm.r1("fonts/rmono.ttf"));
                        } else if (wjcVar instanceof nlc) {
                            textPaint2.setTypeface(pm.o());
                        } else if (gm5Var.a == 1 || (wjcVar instanceof ulc) || (wjcVar instanceof clc) || (wjcVar instanceof vkc) || (wjcVar instanceof rlc) || (wjcVar instanceof qlc) || H(wjcVar)) {
                            if ((wjcVar instanceof ulc) || (wjcVar instanceof vkc) || (wjcVar instanceof rlc) || (wjcVar instanceof qlc) || H(wjcVar)) {
                                textPaint2.setTypeface(pm.r1("fonts/mw_bold.ttf"));
                            } else if ((A & 1) != 0) {
                                if ((A & 2) != 0) {
                                    textPaint2.setTypeface(Typeface.create("serif", 3));
                                } else {
                                    textPaint2.setTypeface(Typeface.create("serif", 1));
                                }
                            } else if ((A & 2) != 0) {
                                textPaint2.setTypeface(Typeface.create("serif", 2));
                            } else {
                                textPaint2.setTypeface(Typeface.create("serif", 0));
                            }
                        } else if ((A & 1) != 0) {
                            if ((A & 2) != 0) {
                                textPaint2.setTypeface(pm.r1("fonts/rmediumitalic.ttf"));
                            } else {
                                textPaint2.setTypeface(pm.r1("fonts/rmedium.ttf"));
                            }
                        } else if ((A & 2) != 0) {
                            textPaint2.setTypeface(pm.r1("fonts/ritalic.ttf"));
                        }
                        if ((A & 32) != 0) {
                            textPaint2.setFlags(textPaint2.getFlags() | 16);
                        }
                        if ((A & 16) != 0) {
                            textPaint2.setFlags(textPaint2.getFlags() | 8);
                        }
                        if ((A & 8) != 0 || (A & 512) != 0) {
                            textPaint2.setFlags(textPaint2.getFlags());
                            i2 = ave.v0(null, ave.D6, false);
                        }
                        if (i4 != 0) {
                            textPaint2.baselineShift -= pm.M(6.0f);
                        } else if ((A & 128) != 0) {
                            textPaint2.baselineShift = pm.M(2.0f) + textPaint2.baselineShift;
                        }
                        textPaint2.setColor(i2);
                        sparseArray5.put(i7, textPaint2);
                    }
                    textPaint2.setTextSize(M8 + M9);
                    return textPaint2;
                }
                sparseArray = rxVar.n;
                M8 = pm.M(12.0f);
                i2 = ave.v0(null, ave.A6, false);
            }
            sparseArray5 = sparseArray;
            i = 0;
            i4 = A & 256;
            if (i4 == 0) {
            }
            M8 -= pm.M(4.0f);
            if (sparseArray5 == null) {
            }
        }
        i2 = v0;
        i = 0;
        i4 = A & 256;
        if (i4 == 0) {
        }
        M8 -= pm.M(4.0f);
        if (sparseArray5 == null) {
        }
    }

    public static String C(urc urcVar) {
        if (urcVar instanceof jsc) {
            return C(((jsc) urcVar).text);
        }
        if (urcVar instanceof msc) {
            return C(((msc) urcVar).text);
        }
        if (urcVar instanceof asc) {
            return C(((asc) urcVar).text);
        }
        if (urcVar instanceof ysc) {
            return C(((ysc) urcVar).text);
        }
        if (urcVar instanceof usc) {
            return C(((usc) urcVar).text);
        }
        if (urcVar instanceof hsc) {
            return ((hsc) urcVar).email;
        }
        if (urcVar instanceof zsc) {
            return ((zsc) urcVar).url;
        }
        if (urcVar instanceof rsc) {
            return ((rsc) urcVar).phone;
        }
        return null;
    }

    public static boolean F() {
        return h1 != null;
    }

    public static boolean H(wjc wjcVar) {
        return (wjcVar instanceof wkc) || (wjcVar instanceof xkc) || (wjcVar instanceof ykc) || (wjcVar instanceof zkc) || (wjcVar instanceof alc) || (wjcVar instanceof blc);
    }

    public static boolean I(wjc wjcVar) {
        return (wjcVar instanceof zx) || (wjcVar instanceof cy);
    }

    public static /* synthetic */ WindowInsets J(WindowInsets windowInsets) {
        return Build.VERSION.SDK_INT >= 30 ? WindowInsets.CONSUMED : windowInsets.consumeSystemWindowInsets();
    }

    public static boolean M(xx xxVar) {
        boolean z;
        wjc w = w(xxVar.a);
        if (w instanceof mkc) {
            mkc mkcVar = (mkc) w;
            if (!mkcVar.open) {
                mkcVar.open = true;
                return true;
            }
        } else if (w instanceof xx) {
            xx xxVar2 = (xx) w;
            wjc w2 = w(xxVar2.b);
            if (w2 instanceof mkc) {
                mkc mkcVar2 = (mkc) w2;
                if (!mkcVar2.open) {
                    mkcVar2.open = true;
                    z = true;
                    if (!M(xxVar2) || z) {
                        return true;
                    }
                }
            }
            z = false;
            if (!M(xxVar2)) {
            }
            return true;
        }
        return false;
    }

    public static void R(gm5 gm5Var) {
        if (gm5Var.b == null && gm5Var.f == null) {
            return;
        }
        View view = gm5Var.f;
        gm5Var.c.e(true);
        gm5Var.b = null;
        gm5Var.d = null;
        gm5Var.f = null;
        if (view != null) {
            view.invalidate();
        }
    }

    public static void c(String str, int i, FrameLayout frameLayout, wx wxVar, wue wueVar) {
        String r = ww0.r(str);
        long e = zhf.h(i).e();
        hba.B(i).q0(fba.a(e, r));
        thc thcVar = new thc();
        wnc wncVar = new wnc();
        thcVar.peer_id = wncVar;
        wncVar.user_id = e;
        wnc wncVar2 = new wnc();
        thcVar.from_id = wncVar2;
        wncVar2.user_id = e;
        thcVar.message = r;
        ogc ogcVar = new ogc();
        thcVar.media = ogcVar;
        ogcVar.webpage = new edd();
        tcd tcdVar = thcVar.media.webpage;
        tcdVar.url = r;
        tcdVar.display_url = r;
        ws7.f(i).k(ws7.J1, new z77(i, thcVar, false, false));
        new j41(frameLayout, wueVar).Q(R.raw.saved_messages, 36, pm.S2(rf6.M0(2131742249, null), -1, 0, new uu((Object) wxVar, e, (byte) 0), null)).k(true);
    }

    public static void e0(gm5 gm5Var) {
        TextPaint textPaint = r1;
        if (textPaint != null) {
            textPaint.setColor(ave.v0(null, ave.A6, false));
        }
        TextPaint textPaint2 = s1;
        if (textPaint2 != null) {
            textPaint2.setColor(ave.v0(null, ave.A6, false));
        }
        TextPaint textPaint3 = l1;
        if (textPaint3 != null) {
            textPaint3.setColor(ave.v0(null, ave.A6, false));
        }
        TextPaint textPaint4 = n1;
        if (textPaint4 != null) {
            textPaint4.setColor(ave.v0(null, ave.A6, false));
        }
        TextPaint textPaint5 = o1;
        if (textPaint5 != null) {
            textPaint5.setColor(-1);
        }
        TextPaint textPaint6 = p1;
        if (textPaint6 != null) {
            textPaint6.setColor(ave.v0(null, ave.A6, false));
        }
        TextPaint textPaint7 = q1;
        if (textPaint7 != null) {
            textPaint7.setColor(ave.v0(null, ave.s6, false));
        }
        TextPaint textPaint8 = m1;
        if (textPaint8 != null) {
            textPaint8.setColor(ave.v0(null, ave.s6, false));
        }
        o(gm5Var, true);
        rx rxVar = k1;
        rx.a(gm5Var, rxVar.d);
        rx.a(gm5Var, rxVar.e);
        rx.a(gm5Var, rxVar.g);
        rx.a(gm5Var, rxVar.f);
        rx.a(gm5Var, rxVar.h);
        rx.a(gm5Var, rxVar.i);
        rx.a(gm5Var, rxVar.j);
        rx.a(gm5Var, rxVar.k);
        rx.a(gm5Var, rxVar.l);
        rx.a(gm5Var, rxVar.m);
        rx.a(gm5Var, rxVar.n);
        rx.a(gm5Var, rxVar.t);
        rx.a(gm5Var, rxVar.s);
        rx.a(gm5Var, rxVar.q);
        rx.a(gm5Var, rxVar.r);
        rx.a(gm5Var, rxVar.u);
        rx.a(gm5Var, rxVar.w);
        rx.a(gm5Var, rxVar.x);
        rx.a(gm5Var, rxVar.b);
        rx.a(gm5Var, rxVar.c);
        rx.a(gm5Var, rxVar.o);
        rx.a(gm5Var, rxVar.p);
        rx.a(gm5Var, rxVar.v);
        rx.a(gm5Var, rxVar.y);
        rx.a(gm5Var, rxVar.z);
        rx.a(gm5Var, rxVar.A);
    }

    public static SpannableStringBuilder f(int i, CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
        }
        if (spannableStringBuilder.length() > 0) {
            spannableStringBuilder.append((CharSequence) ", ");
        }
        spannableStringBuilder.append((CharSequence) rf6.M0(i, null));
        return spannableStringBuilder;
    }

    public static CharSequence g(gm5 gm5Var, iy iyVar, gx gxVar) {
        StaticLayout staticLayout;
        if (gxVar == null || (staticLayout = gxVar.d) == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = gxVar.H;
        if (spannableStringBuilder != null) {
            return spannableStringBuilder;
        }
        CharSequence text = staticLayout.getText();
        if (!(text instanceof Spannable)) {
            return text;
        }
        Spannable spannable = (Spannable) text;
        ose[] oseVarArr = (ose[]) spannable.getSpans(0, spannable.length(), ose.class);
        CharSequence charSequence = text;
        if (oseVarArr != null) {
            charSequence = text;
            if (oseVarArr.length != 0) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannable);
                for (ose oseVar : oseVarArr) {
                    int spanStart = spannableStringBuilder2.getSpanStart(oseVar);
                    int spanEnd = spannableStringBuilder2.getSpanEnd(oseVar);
                    if (spanStart >= 0 && spanEnd > spanStart) {
                        spannableStringBuilder2.setSpan(new cm(gm5Var, iyVar, oseVar, (byte) 1), spanStart, spanEnd, 33);
                    }
                }
                gxVar.H = spannableStringBuilder2;
                charSequence = spannableStringBuilder2;
            }
        }
        return charSequence;
    }

    public static wjc h0(wjc wjcVar, xx xxVar) {
        if (wjcVar instanceof zx) {
            zx zxVar = (zx) wjcVar;
            zx zxVar2 = new zx();
            zxVar2.a = zxVar.a;
            zxVar2.b = zxVar.b;
            zxVar2.c = zxVar.c;
            zxVar2.d = h0(zxVar.d, xxVar);
            return zxVar2;
        }
        if (!(wjcVar instanceof cy)) {
            return xxVar;
        }
        cy cyVar = (cy) wjcVar;
        cy cyVar2 = new cy();
        cyVar2.a = cyVar.a;
        cyVar2.b = cyVar.b;
        cyVar2.c = cyVar.c;
        cyVar2.d = h0(cyVar.d, xxVar);
        return cyVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x0248, code lost:
    
        if (r0.isShowing() == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x017a, code lost:
    
        r17 = new android.graphics.Path();
        r0 = r29.M;
        r5 = r0.size();
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0186, code lost:
    
        if (r7 >= r5) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0188, code lost:
    
        r8 = r0.get(r7);
        r7 = r7 + 1;
        r8 = ((ssa) r8).getBounds();
        r17.addRect(r8.left, r8.top, r8.right, r8.bottom, android.graphics.Path.Direction.CW);
        r17 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01b2, code lost:
    
        r17.computeBounds(new android.graphics.RectF(), false);
        r0 = (float) java.lang.Math.sqrt((r0.height() * r0.height()) + (r0.width() * r0.width()));
        ((ssa) r29.M.get(0)).q = new wu(r28, r29);
        r3 = r29.M;
        r5 = r3.size();
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01ed, code lost:
    
        if (r7 >= r5) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01ef, code lost:
    
        r8 = r3.get(r7);
        r7 = r7 + 1;
        ((ssa) r8).j(r6, r4, r0, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01fd, code lost:
    
        r28.invalidate();
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0204, code lost:
    
        if (r28.getParent() == null) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0206, code lost:
    
        r28.getParent().requestDisallowInterceptTouchEvent(true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0258  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean i(gm5 gm5Var, iy iyVar, MotionEvent motionEvent, View view, gx gxVar, int i, int i2) {
        ate ateVar;
        l lVar;
        Object obj;
        l lVar2;
        byte b;
        ate ateVar2;
        rte[] rteVarArr;
        boolean z = ((l) gm5Var).z0 == null;
        x96 x96Var = gm5Var.c;
        if (!z || view == null) {
            return false;
        }
        l lVar3 = (l) gm5Var;
        if (view.getTag() == null || view.getTag() != "bottomSheet" || (ateVar = lVar3.U0) == null) {
            ateVar = lVar3.T0;
        }
        if (ateVar != null && !ateVar.e0(view)) {
            return false;
        }
        gm5Var.f = view;
        if (gxVar != null) {
            StaticLayout staticLayout = gxVar.d;
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (motionEvent.getAction() == 0) {
                int lineCount = staticLayout.getLineCount();
                float f = 2.1474836E9f;
                float f2 = 0.0f;
                for (int i3 = 0; i3 < lineCount; i3++) {
                    f2 = Math.max(staticLayout.getLineWidth(i3), f2);
                    f = Math.min(staticLayout.getLineLeft(i3), f);
                }
                float f3 = x;
                float f4 = i + f;
                if (f3 >= f4 && f3 <= f4 + f2 && y >= i2 && y <= staticLayout.getHeight() + i2) {
                    gm5Var.d = gxVar;
                    gm5Var.e = i2;
                    if (staticLayout.getText() instanceof Spannable) {
                        int i4 = x - i;
                        int i5 = y - i2;
                        try {
                            int lineForVertical = staticLayout.getLineForVertical(i5);
                            float f5 = i4;
                            int offsetForHorizontal = staticLayout.getOffsetForHorizontal(lineForVertical, f5);
                            float lineLeft = staticLayout.getLineLeft(lineForVertical);
                            if (lineLeft <= f5 && lineLeft + staticLayout.getLineWidth(lineForVertical) >= f5) {
                                Spannable spannable = (Spannable) staticLayout.getText();
                                ose[] oseVarArr = (ose[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ose.class);
                                if (oseVarArr == null || oseVarArr.length <= 0) {
                                    lVar = lVar3;
                                    obj = "bottomSheet";
                                } else {
                                    ose oseVar = oseVarArr[0];
                                    int spanStart = spannable.getSpanStart(oseVar);
                                    lVar = lVar3;
                                    obj = "bottomSheet";
                                    int spanEnd = spannable.getSpanEnd(oseVar);
                                    int i6 = 1;
                                    while (i6 < oseVarArr.length) {
                                        try {
                                            ose oseVar2 = oseVarArr[i6];
                                            ose[] oseVarArr2 = oseVarArr;
                                            int spanStart2 = spannable.getSpanStart(oseVar2);
                                            int i7 = i6;
                                            int spanEnd2 = spannable.getSpanEnd(oseVar2);
                                            if (spanStart > spanStart2 || spanEnd2 > spanEnd) {
                                                spanStart = spanStart2;
                                                oseVar = oseVar2;
                                                spanEnd = spanEnd2;
                                            }
                                            i6 = i7 + 1;
                                            oseVarArr = oseVarArr2;
                                        } catch (Exception e) {
                                            e = e;
                                            qe4.g(e, true);
                                            if (motionEvent.getAction() == 0) {
                                            }
                                            b = 1;
                                            if (motionEvent.getAction() != 0) {
                                            }
                                            if (view instanceof wv) {
                                            }
                                        }
                                    }
                                    ba6 ba6Var = gm5Var.b;
                                    if (ba6Var != null) {
                                        if (ba6Var.i != oseVar) {
                                            x96Var.l(ba6Var, true);
                                        }
                                    }
                                    ba6 ba6Var2 = new ba6(oseVar, null, f3, y, 0);
                                    gm5Var.b = ba6Var2;
                                    ba6Var2.d(ave.v0(null, ave.E6, false) & 872415231);
                                    x96Var.a(gm5Var.b, gm5Var.d);
                                    try {
                                        q96 b2 = gm5Var.b.b();
                                        b2.d(staticLayout, spanStart, 0.0f);
                                        TextPaint textPaint = oseVar.a;
                                        int i8 = textPaint != null ? textPaint.baselineShift : 0;
                                        b2.o = i8 != 0 ? i8 + pm.M(i8 > 0 ? 5.0f : -2.0f) : 0;
                                        staticLayout.getSelectionPath(spanStart, spanEnd, b2);
                                        view.invalidate();
                                    } catch (Exception e2) {
                                        qe4.g(e2, true);
                                    }
                                }
                                ArrayList arrayList = gxVar.M;
                                if (arrayList != null && !arrayList.isEmpty() && (rteVarArr = (rte[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, rte.class)) != null) {
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 >= rteVarArr.length) {
                                            break;
                                        }
                                        if (rteVarArr[i9].b()) {
                                            break;
                                        }
                                        i9++;
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            lVar = lVar3;
                            obj = "bottomSheet";
                        }
                    }
                }
            } else {
                lVar = lVar3;
                obj = "bottomSheet";
                if (motionEvent.getAction() == 1) {
                    ba6 ba6Var3 = gm5Var.b;
                    if (ba6Var3 != null) {
                        gm5Var.a(iyVar, (ose) ba6Var3.i);
                        R(gm5Var);
                    }
                } else if (motionEvent.getAction() == 3) {
                    o8 o8Var = gm5Var.L;
                    if (o8Var != null) {
                    }
                    R(gm5Var);
                }
            }
            if (motionEvent.getAction() == 0) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                lVar2 = lVar;
                if (!lVar2.O0) {
                    b = 1;
                    lVar2.O0 = true;
                    if (lVar2.Q0 == null) {
                        lVar2.Q0 = new fx(lVar2, b);
                    }
                    if (view.getTag() == null || view.getTag() != obj || (ateVar2 = lVar2.U0) == null) {
                        lVar2.T0.j0(view, (int) x2, (int) y2);
                    } else {
                        ateVar2.j0(view, (int) x2, (int) y2);
                    }
                    lVar2.j0.postDelayed(lVar2.Q0, ViewConfiguration.getTapTimeout());
                    if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                        lVar2.h();
                    }
                    if (view instanceof wv) {
                        if (gm5Var.d != null) {
                            return b;
                        }
                        return false;
                    }
                    if (gm5Var.b != null) {
                        return b;
                    }
                    return false;
                }
            } else {
                lVar2 = lVar;
            }
            b = 1;
            if (motionEvent.getAction() != 0) {
                lVar2.h();
            }
            if (view instanceof wv) {
            }
        }
        lVar = lVar3;
        obj = "bottomSheet";
        if (motionEvent.getAction() == 0) {
        }
        b = 1;
        if (motionEvent.getAction() != 0) {
        }
        if (view instanceof wv) {
        }
    }

    public static gx m(gm5 gm5Var, View view, CharSequence charSequence, urc urcVar, int i, int i2, wjc wjcVar, iy iyVar) {
        return n(gm5Var, view, charSequence, urcVar, i, i2, wjcVar, Layout.Alignment.ALIGN_NORMAL, 0, iyVar);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:51|(3:52|53|(3:57|(3:(2:61|62)(2:64|65)|63|58)|66))|68|(2:69|70)|(11:74|75|76|(5:79|(1:81)(1:91)|(3:(1:84)(1:88)|85|86)(2:89|90)|87|77)|92|93|94|95|(7:99|100|101|(5:104|(1:106)(1:116)|(3:(1:109)(1:113)|110|111)(2:114|115)|112|102)|117|118|119)|152|119)|157|94|95|(8:97|99|100|101|(1:102)|117|118|119)|152|119) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x039a A[Catch: Exception -> 0x03d0, TryCatch #0 {Exception -> 0x03d0, blocks: (B:101:0x0394, B:102:0x0397, B:104:0x039a, B:106:0x03af, B:110:0x03bc, B:112:0x03c4, B:118:0x03cc), top: B:100:0x0394 }] */
    /* JADX WARN: Type inference failed for: r10v13, types: [android.text.Spanned, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v7, types: [android.graphics.Path, q96] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.text.Layout, android.text.StaticLayout] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r9v11, types: [android.graphics.Path, q96] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static gx n(gm5 gm5Var, View view, CharSequence charSequence, urc urcVar, int i, int i2, wjc wjcVar, Layout.Alignment alignment, int i3, iy iyVar) {
        gm5 gm5Var2;
        CharSequence z;
        urc urcVar2;
        wjc wjcVar2;
        TextPaint B;
        ?? r4;
        int i4;
        CharSequence charSequence2;
        StaticLayout staticLayout;
        ?? r12;
        q96 q96Var;
        q96 q96Var2;
        View view2;
        urc urcVar3;
        wjc wjcVar3;
        int i5;
        int i6;
        ?? r13;
        ?? r9;
        mse[] mseVarArr;
        int i7;
        sse[] sseVarArr;
        iy iyVar2;
        if (charSequence != null || (urcVar != null && !(urcVar instanceof isc))) {
            int M = i < 0 ? pm.M(10.0f) : i;
            if (charSequence != null) {
                gm5Var2 = gm5Var;
                urcVar2 = urcVar;
                z = charSequence;
                wjcVar2 = wjcVar;
            } else {
                gm5Var2 = gm5Var;
                z = z(gm5Var2, iyVar != null ? iyVar.I : null, view, urcVar, urcVar, wjcVar, M);
                urcVar2 = urcVar;
                wjcVar2 = wjcVar;
            }
            if (!TextUtils.isEmpty(z)) {
                int M2 = pm.M(oia.V0 - 16);
                if ((wjcVar2 instanceof qkc) && urcVar2 == null) {
                    if (((qkc) wjcVar2).author == charSequence) {
                        if (l1 == null) {
                            TextPaint textPaint = new TextPaint(1);
                            l1 = textPaint;
                            ((l) gm5Var2).getClass();
                            textPaint.setColor(ave.v0(null, ave.A6, false));
                        }
                        l1.setTextSize(pm.M(15.0f) + M2);
                        B = l1;
                    } else {
                        if (m1 == null) {
                            TextPaint textPaint2 = new TextPaint(1);
                            m1 = textPaint2;
                            ((l) gm5Var2).getClass();
                            textPaint2.setColor(ave.v0(null, ave.s6, false));
                        }
                        m1.setTextSize(pm.M(14.0f) + M2);
                        B = m1;
                    }
                } else if (wjcVar2 instanceof ikc) {
                    if (n1 == null) {
                        TextPaint textPaint3 = new TextPaint(1);
                        n1 = textPaint3;
                        TextPaint j = loa.j(textPaint3, 1);
                        o1 = j;
                        j.setTypeface(pm.o());
                    }
                    TextPaint textPaint4 = n1;
                    ((l) gm5Var2).getClass();
                    textPaint4.setColor(ave.v0(null, ave.A6, false));
                    n1.setTextSize(pm.M(15.0f));
                    o1.setColor(-1);
                    o1.setTextSize(pm.M(15.0f));
                    B = (iyVar == null || iyVar.J == null) ? n1 : o1;
                } else if (wjcVar2 instanceof ey) {
                    ey eyVar = (ey) wjcVar2;
                    if (charSequence == eyVar.a.articles.get(eyVar.b).title) {
                        if (p1 == null) {
                            TextPaint textPaint5 = new TextPaint(1);
                            p1 = textPaint5;
                            textPaint5.setTypeface(pm.o());
                        }
                        TextPaint textPaint6 = p1;
                        ((l) gm5Var2).getClass();
                        textPaint6.setColor(ave.v0(null, ave.A6, false));
                        p1.setTextSize(pm.M(15.0f) + M2);
                        B = p1;
                    } else {
                        TextPaint textPaint7 = q1;
                        if (textPaint7 == null) {
                            textPaint7 = new TextPaint(1);
                            q1 = textPaint7;
                        }
                        ((l) gm5Var2).getClass();
                        textPaint7.setColor(ave.v0(null, ave.s6, false));
                        q1.setTextSize(pm.M(14.0f) + M2);
                        B = q1;
                    }
                } else if (!I(wjcVar2) || charSequence == null) {
                    B = B(gm5Var2, urcVar2, urcVar2, wjcVar2);
                } else {
                    if (r1 == null) {
                        TextPaint textPaint8 = new TextPaint(1);
                        r1 = textPaint8;
                        ((l) gm5Var2).getClass();
                        textPaint8.setColor(ave.v0(null, ave.A6, false));
                    }
                    if (s1 == null) {
                        TextPaint textPaint9 = new TextPaint(1);
                        s1 = textPaint9;
                        ((l) gm5Var2).getClass();
                        textPaint9.setColor(ave.v0(null, ave.A6, false));
                    }
                    r1.setTextSize(pm.M(19.0f) + M2);
                    s1.setTextSize(pm.M(16.0f) + M2);
                    B = (!(wjcVar2 instanceof zx) || ((zx) wjcVar2).c.a.ordered) ? s1 : r1;
                }
                CharSequence m = wx3.m(z, B.getFontMetricsInt(), false, null, 2);
                if (i3 == 0) {
                    TextPaint textPaint10 = B;
                    r4 = 0;
                    i4 = 1;
                    if (m.charAt(m.length() - 1) == '\n') {
                        m = m.subSequence(0, m.length() - 1);
                    }
                    if (wjcVar2 instanceof mlc) {
                        charSequence2 = m;
                        staticLayout = new StaticLayout(charSequence2, textPaint10, M, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    } else {
                        charSequence2 = m;
                        staticLayout = new StaticLayout(charSequence2, textPaint10, M, alignment, 1.0f, pm.M(4.0f), false);
                    }
                    r12 = staticLayout;
                    m = charSequence2;
                } else if (wjcVar2 instanceof mlc) {
                    i4 = 1;
                    TextPaint textPaint11 = B;
                    r4 = 0;
                    r12 = o3b.c(m, textPaint11, M, Layout.Alignment.ALIGN_CENTER, 0.0f, TextUtils.TruncateAt.END, M, i3, true);
                } else {
                    TextPaint textPaint12 = B;
                    r4 = 0;
                    i4 = 1;
                    r12 = o3b.c(m, textPaint12, M, alignment, pm.M(4.0f), TextUtils.TruncateAt.END, M, i3, true);
                }
                if (r12 != 0) {
                    CharSequence text = r12.getText();
                    if (i2 >= 0 && !gm5Var2.I.isEmpty() && gm5Var2.J != null && (iyVar2 = ((l) gm5Var2).y0[r4].c) != null) {
                        String lowerCase = m.toString().toLowerCase();
                        int i8 = r4;
                        while (true) {
                            int indexOf = lowerCase.indexOf(gm5Var2.J, i8);
                            if (indexOf < 0) {
                                break;
                            }
                            int length = gm5Var2.J.length() + indexOf;
                            if (indexOf == 0 || pm.M1(lowerCase.charAt(indexOf - 1))) {
                                iyVar2.H.put(gm5Var2.J + wjcVar2 + urcVar2 + indexOf, Integer.valueOf(r12.getLineTop(r12.getLineForOffset(indexOf)) + i2));
                            }
                            i8 = length;
                        }
                    }
                    boolean z2 = text instanceof Spanned;
                    if (z2) {
                        ?? r10 = (Spanned) text;
                        try {
                            el[] elVarArr = (el[]) r10.getSpans(r4, r10.length(), el.class);
                            int lineCount = r12.getLineCount();
                            if (elVarArr != null && elVarArr.length > 0) {
                                for (int i9 = r4; i9 < elVarArr.length; i9++) {
                                    if (lineCount <= i4) {
                                        iyVar.n.put(elVarArr[i9].a, Integer.valueOf(i2));
                                    } else {
                                        HashMap hashMap = iyVar.n;
                                        el elVar = elVarArr[i9];
                                        hashMap.put(elVar.a, Integer.valueOf(i2 + r12.getLineTop(r12.getLineForOffset(r10.getSpanStart(elVar)))));
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                        try {
                            sseVarArr = (sse[]) r10.getSpans(r4, r10.length(), sse.class);
                        } catch (Exception unused2) {
                        }
                        if (sseVarArr != null && sseVarArr.length > 0) {
                            r13 = new q96(i4);
                            try {
                                r13.n = r4;
                                for (int i10 = r4; i10 < sseVarArr.length; i10++) {
                                    int spanStart = r10.getSpanStart(sseVarArr[i10]);
                                    int spanEnd = r10.getSpanEnd(sseVarArr[i10]);
                                    r13.d(r12, spanStart, 0.0f);
                                    TextPaint textPaint13 = sseVarArr[i10].a;
                                    int i11 = textPaint13 != null ? textPaint13.baselineShift : r4;
                                    r13.o = i11 != 0 ? i11 + pm.M(i11 > 0 ? 5.0f : -2.0f) : r4;
                                    r12.getSelectionPath(spanStart, spanEnd, r13);
                                }
                                r13.n = i4;
                            } catch (Exception unused3) {
                            }
                            mseVarArr = (mse[]) r10.getSpans(r4, r10.length(), mse.class);
                            if (mseVarArr != null && mseVarArr.length > 0) {
                                r9 = new q96(i4);
                                try {
                                    r9.n = r4;
                                    for (i7 = r4; i7 < mseVarArr.length; i7++) {
                                        int spanStart2 = r10.getSpanStart(mseVarArr[i7]);
                                        int spanEnd2 = r10.getSpanEnd(mseVarArr[i7]);
                                        r9.d(r12, spanStart2, 0.0f);
                                        TextPaint textPaint14 = mseVarArr[i7].a;
                                        int i12 = textPaint14 != null ? textPaint14.baselineShift : 0;
                                        r9.o = i12 != 0 ? i12 + pm.M(i12 > 0 ? 5.0f : -2.0f) : 0;
                                        r12.getSelectionPath(spanStart2, spanEnd2, r9);
                                    }
                                    r9.n = i4;
                                } catch (Exception unused4) {
                                }
                                q96Var = r9;
                                q96Var2 = r13;
                            }
                            r9 = 0;
                            q96Var = r9;
                            q96Var2 = r13;
                        }
                        r13 = 0;
                        mseVarArr = (mse[]) r10.getSpans(r4, r10.length(), mse.class);
                        if (mseVarArr != null) {
                            r9 = new q96(i4);
                            r9.n = r4;
                            while (i7 < mseVarArr.length) {
                            }
                            r9.n = i4;
                            q96Var = r9;
                            q96Var2 = r13;
                        }
                        r9 = 0;
                        q96Var = r9;
                        q96Var2 = r13;
                    } else {
                        q96Var = null;
                        q96Var2 = null;
                    }
                    gx gxVar = new gx(gm5Var2);
                    gxVar.d = r12;
                    gxVar.e = q96Var2;
                    gxVar.f = q96Var;
                    gxVar.n = wjcVar2;
                    gxVar.r = urcVar2;
                    gxVar.N = new Stack();
                    gxVar.M = new ArrayList();
                    gxVar.O = new AtomicReference();
                    if (z2) {
                        urcVar3 = urcVar;
                        wjcVar3 = wjcVar;
                        i5 = i4;
                        i6 = 0;
                        view2 = view;
                        ssa.a(view2, r12, -1, -1, (Spanned) text, gxVar.N, gxVar.M, null);
                    } else {
                        view2 = view;
                        urcVar3 = urcVar2;
                        wjcVar3 = wjcVar2;
                        i5 = i4;
                        i6 = 0;
                    }
                    if (view2 != null) {
                        WeakHashMap weakHashMap = F1;
                        ArrayList arrayList = (ArrayList) weakHashMap.get(view2);
                        if (arrayList != null) {
                            int i13 = i6;
                            while (i13 < arrayList.size()) {
                                gx gxVar2 = (gx) arrayList.get(i13);
                                if (gxVar2.n != wjcVar3 || (urcVar3 != null && gxVar2.r == urcVar3)) {
                                    gxVar2.h(view2);
                                    arrayList.remove(i13);
                                    i13--;
                                }
                                i13 += i5;
                            }
                        }
                        if (urcVar3 != null) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                weakHashMap.put(view2, arrayList);
                            }
                            arrayList.add(gxVar);
                        }
                        if (view2.isAttachedToWindow()) {
                            gxVar.k(view2);
                        }
                    }
                    return gxVar;
                }
            }
        }
        return null;
    }

    public static void o(gm5 gm5Var, boolean z) {
        if (v1 == null) {
            v1 = new Paint();
            u1 = new Paint();
            Paint paint = new Paint(1);
            x1 = paint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            x1.setStrokeWidth(pm.M(1.0f));
            Paint paint2 = new Paint();
            y1 = paint2;
            paint2.setStyle(style);
            y1.setStrokeWidth(pm.M(1.0f) / 2.0f);
            z1 = new Paint();
            A1 = new Paint();
            B1 = new Paint();
            C1 = new Paint(1);
            D1 = new Paint(1);
            t1 = new Paint();
            w1 = new Paint();
            E1 = new Paint(1);
        } else if (!z) {
            return;
        }
        int v0 = ave.v0(null, ave.X5, false);
        D1.setColor(c50.A((float) Color.blue(v0), 0.0722f, (((float) Color.green(v0)) * 0.7152f) + (((float) Color.red(v0)) * 0.2126f), 255.0f) <= 0.705f ? -3041234 : -6551);
        Paint paint3 = C1;
        int i = ave.E6;
        paint3.setColor(ave.v0(null, i, false) & 872415231);
        C1.setPathEffect(q96.c());
        B1.setColor(ave.v0(null, i, false) & 872415231);
        B1.setPathEffect(q96.c());
        Paint paint4 = y1;
        int i2 = ave.e6;
        paint4.setColor(ave.v0(null, i2, false));
        x1.setColor(ave.v0(null, i2, false));
        t1.setColor(251658240);
        w1.setColor(ave.v0(null, ave.X6, false));
        E1.setColor(ave.v0(null, i, false) & 872415231);
        E1.setPathEffect(q96.c());
        int v02 = ave.v0(null, ave.G6, false);
        int red = Color.red(v02);
        int green = Color.green(v02);
        int blue = Color.blue(v02);
        A1.setColor(Color.argb(20, red, green, blue));
        z1.setColor(Color.argb(34, red, green, blue));
        int v03 = ave.v0(null, i, false);
        u1.setColor(Color.argb(20, Color.red(v03), Color.green(v03), Color.blue(v03)));
        v1.setColor(ave.v0(null, ave.Fd, false));
    }

    public static void r(Canvas canvas, gm5 gm5Var, wjc wjcVar, int i) {
        if (wjcVar == null || gm5Var == null || v1 == null) {
            return;
        }
        int i2 = 0;
        int M = i - (wjcVar.bottom ? pm.M(6.0f) : 0);
        int i3 = wjcVar.quoteLevels;
        if (i3 == 0) {
            if (wjcVar.level > 0) {
                canvas.drawRect(pm.M(18.0f), 0.0f, pm.M(2.0f) + r0, M, v1);
                return;
            }
            return;
        }
        while (i3 != 0) {
            if ((i3 & 1) != 0) {
                canvas.drawRect(pm.M((i2 * 14) + 18), 0.0f, pm.M(2.0f) + r0, M, v1);
            }
            i3 >>>= 1;
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001a, code lost:
    
        if (r0 != null) goto L11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void s(gm5 gm5Var, Canvas canvas, zse zseVar, int i) {
        ate ateVar;
        View view = (View) zseVar;
        l lVar = (l) gm5Var;
        if (view != null) {
            lVar.getClass();
            if (view.getTag() != null) {
                if (view.getTag() == "bottomSheet") {
                    ateVar = lVar.U0;
                }
            }
        }
        ateVar = lVar.T0;
        if (ateVar != null) {
            ateVar.Y(canvas, zseVar, i);
        }
    }

    public static urc t(int i, wjc wjcVar) {
        if (i == 2) {
            urc t = t(0, wjcVar);
            if (t instanceof isc) {
                t = null;
            }
            urc t2 = t(1, wjcVar);
            if (t2 instanceof isc) {
                t2 = null;
            }
            if (t != null) {
                if (t2 == null) {
                    return t;
                }
                ssc sscVar = new ssc();
                sscVar.text_plain = " ";
                dsc dscVar = new dsc();
                dscVar.texts.add(t);
                dscVar.texts.add(sscVar);
                dscVar.texts.add(t2);
                return dscVar;
            }
            if (t2 != null) {
                return t2;
            }
        } else if (wjcVar instanceof qkc) {
            qkc qkcVar = (qkc) wjcVar;
            if (i == 0) {
                return qkcVar.caption.text;
            }
            if (i == 1) {
                return qkcVar.caption.credit;
            }
        } else if (wjcVar instanceof olc) {
            olc olcVar = (olc) wjcVar;
            if (i == 0) {
                return olcVar.caption.text;
            }
            if (i == 1) {
                return olcVar.caption.credit;
            }
        } else if (wjcVar instanceof jlc) {
            jlc jlcVar = (jlc) wjcVar;
            if (i == 0) {
                return jlcVar.caption.text;
            }
            if (i == 1) {
                return jlcVar.caption.credit;
            }
        } else if (wjcVar instanceof jkc) {
            jkc jkcVar = (jkc) wjcVar;
            if (i == 0) {
                return jkcVar.caption.text;
            }
            if (i == 1) {
                return jkcVar.caption.credit;
            }
        } else if (wjcVar instanceof pkc) {
            pkc pkcVar = (pkc) wjcVar;
            if (i == 0) {
                return pkcVar.caption.text;
            }
            if (i == 1) {
                return pkcVar.caption.credit;
            }
        } else {
            if (wjcVar instanceof dkc) {
                return ((dkc) wjcVar).caption_text;
            }
            if (wjcVar instanceof wlc) {
                wlc wlcVar = (wlc) wjcVar;
                if (i == 0) {
                    return wlcVar.caption.text;
                }
                if (i == 1) {
                    return wlcVar.caption.credit;
                }
            } else {
                if (wjcVar instanceof mlc) {
                    return ((mlc) wjcVar).caption_text;
                }
                if (wjcVar instanceof zjc) {
                    zjc zjcVar = (zjc) wjcVar;
                    if (i == 0) {
                        return zjcVar.caption.text;
                    }
                    if (i == 1) {
                        return zjcVar.caption.credit;
                    }
                } else {
                    if (wjcVar instanceof lkc) {
                        return t(i, ((lkc) wjcVar).cover);
                    }
                    if (wjcVar instanceof elc) {
                        elc elcVar = (elc) wjcVar;
                        if (i == 0) {
                            return elcVar.caption.text;
                        }
                        if (i == 1) {
                            return elcVar.caption.credit;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static l u() {
        l lVar;
        l lVar2 = h1;
        if (lVar2 != null) {
            return lVar2;
        }
        synchronized (l.class) {
            lVar = h1;
            if (lVar == null) {
                lVar = new l();
                h1 = lVar;
            }
        }
        return lVar;
    }

    public static View v(View view) {
        bb9 bb9Var;
        if (!(view instanceof fw)) {
            return (!(view instanceof iw) || (bb9Var = ((iw) view).d) == null) ? view : v(bb9Var.a);
        }
        bb9 bb9Var2 = ((fw) view).d;
        return bb9Var2 != null ? v(bb9Var2.a) : view;
    }

    public static wjc w(wjc wjcVar) {
        if (wjcVar instanceof zx) {
            wjc wjcVar2 = ((zx) wjcVar).d;
            return wjcVar2 != null ? w(wjcVar2) : wjcVar2;
        }
        if (!(wjcVar instanceof cy)) {
            return wjcVar;
        }
        wjc wjcVar3 = ((cy) wjcVar).d;
        return wjcVar3 != null ? w(wjcVar3) : wjcVar3;
    }

    public static urc x(urc urcVar) {
        if (urcVar == null) {
            return null;
        }
        if (urcVar instanceof jsc) {
            return x(((jsc) urcVar).text);
        }
        if (urcVar instanceof msc) {
            return x(((msc) urcVar).text);
        }
        if (urcVar instanceof asc) {
            return x(((asc) urcVar).text);
        }
        if (urcVar instanceof ysc) {
            return x(((ysc) urcVar).text);
        }
        if (urcVar instanceof usc) {
            return x(((usc) urcVar).text);
        }
        if (urcVar instanceof hsc) {
            return x(((hsc) urcVar).text);
        }
        if (urcVar instanceof zsc) {
            return x(((zsc) urcVar).text);
        }
        if (!(urcVar instanceof vrc)) {
            return urcVar instanceof vsc ? x(((vsc) urcVar).text) : urcVar instanceof wsc ? x(((wsc) urcVar).text) : urcVar instanceof nsc ? x(((nsc) urcVar).text) : urcVar instanceof rsc ? x(((rsc) urcVar).text) : urcVar instanceof tsc ? x(((tsc) urcVar).text) : urcVar;
        }
        x(((vrc) urcVar).text);
        return urcVar;
    }

    public static CharSequence y(urc urcVar) {
        if (urcVar == null) {
            return "";
        }
        if (urcVar instanceof jsc) {
            return y(((jsc) urcVar).text);
        }
        if (urcVar instanceof msc) {
            return y(((msc) urcVar).text);
        }
        if (urcVar instanceof asc) {
            return y(((asc) urcVar).text);
        }
        if (urcVar instanceof ysc) {
            return y(((ysc) urcVar).text);
        }
        if (urcVar instanceof usc) {
            return y(((usc) urcVar).text);
        }
        if (urcVar instanceof hsc) {
            return y(((hsc) urcVar).text);
        }
        if (urcVar instanceof zsc) {
            return y(((zsc) urcVar).text);
        }
        if (urcVar instanceof ssc) {
            return ((ssc) urcVar).text_plain;
        }
        if (urcVar instanceof vrc) {
            return y(((vrc) urcVar).text);
        }
        if (urcVar instanceof isc) {
            return "";
        }
        if (!(urcVar instanceof dsc)) {
            return urcVar instanceof vsc ? y(((vsc) urcVar).text) : urcVar instanceof wsc ? y(((wsc) urcVar).text) : urcVar instanceof nsc ? y(((nsc) urcVar).text) : urcVar instanceof rsc ? y(((rsc) urcVar).text) : "";
        }
        StringBuilder sb = new StringBuilder();
        int size = urcVar.texts.size();
        for (int i = 0; i < size; i++) {
            sb.append(y(urcVar.texts.get(i)));
        }
        return sb;
    }

    public static CharSequence z(gm5 gm5Var, tcd tcdVar, View view, urc urcVar, urc urcVar2, wjc wjcVar, int i) {
        TextPaint B;
        if (urcVar2 == null) {
            return null;
        }
        if (urcVar2 instanceof jsc) {
            return z(gm5Var, tcdVar, view, urcVar, ((jsc) urcVar2).text, wjcVar, i);
        }
        if (urcVar2 instanceof msc) {
            return z(gm5Var, tcdVar, view, urcVar, ((msc) urcVar2).text, wjcVar, i);
        }
        if (urcVar2 instanceof asc) {
            return z(gm5Var, tcdVar, view, urcVar, ((asc) urcVar2).text, wjcVar, i);
        }
        if (urcVar2 instanceof ysc) {
            return z(gm5Var, tcdVar, view, urcVar, ((ysc) urcVar2).text, wjcVar, i);
        }
        if (urcVar2 instanceof usc) {
            return z(gm5Var, tcdVar, view, urcVar, ((usc) urcVar2).text, wjcVar, i);
        }
        if (urcVar2 instanceof hsc) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z(gm5Var, tcdVar, view, urcVar, ((hsc) urcVar2).text, wjcVar, i));
            MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), MetricAffectingSpan.class);
            if (spannableStringBuilder.length() != 0) {
                spannableStringBuilder.setSpan(new ose((metricAffectingSpanArr == null || metricAffectingSpanArr.length == 0) ? B(gm5Var, urcVar, urcVar2, wjcVar) : null, "mailto:" + C(urcVar2)), 0, spannableStringBuilder.length(), 33);
            }
            return spannableStringBuilder;
        }
        long j = 0;
        if (urcVar2 instanceof zsc) {
            zsc zscVar = (zsc) urcVar2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z(gm5Var, tcdVar, view, urcVar, zscVar.text, wjcVar, i));
            MetricAffectingSpan[] metricAffectingSpanArr2 = (MetricAffectingSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), MetricAffectingSpan.class);
            B = (metricAffectingSpanArr2 == null || metricAffectingSpanArr2.length == 0) ? B(gm5Var, urcVar, urcVar2, wjcVar) : null;
            Object sseVar = zscVar.webpage_id != 0 ? new sse(B, C(urcVar2)) : new ose(B, C(urcVar2));
            if (spannableStringBuilder2.length() != 0) {
                spannableStringBuilder2.setSpan(sseVar, 0, spannableStringBuilder2.length(), 33);
            }
            return spannableStringBuilder2;
        }
        if (urcVar2 instanceof ssc) {
            return ((ssc) urcVar2).text_plain;
        }
        if (urcVar2 instanceof vrc) {
            vrc vrcVar = (vrc) urcVar2;
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(z(gm5Var, tcdVar, view, urcVar, vrcVar.text, wjcVar, i));
            String str = vrcVar.name;
            el elVar = new el();
            elVar.a = str.toLowerCase();
            spannableStringBuilder3.setSpan(elVar, 0, spannableStringBuilder3.length(), 17);
            return spannableStringBuilder3;
        }
        if (!(urcVar2 instanceof isc)) {
            char c = '\n';
            int i2 = 1;
            if (urcVar2 instanceof dsc) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                int size = urcVar2.texts.size();
                int i3 = 0;
                while (i3 < size) {
                    urc urcVar3 = urcVar2.texts.get(i3);
                    urc x = x(urcVar3);
                    int i4 = (i < 0 || !(urcVar3 instanceof zsc) || ((zsc) urcVar3).webpage_id == j) ? 0 : i2;
                    if (i4 != 0 && spannableStringBuilder4.length() != 0 && spannableStringBuilder4.charAt(spannableStringBuilder4.length() - i2) != c) {
                        spannableStringBuilder4.append((CharSequence) " ");
                        spannableStringBuilder4.setSpan(new cte(), spannableStringBuilder4.length() - i2, spannableStringBuilder4.length(), 33);
                    }
                    int i5 = i3;
                    int i6 = i2;
                    CharSequence z = z(gm5Var, tcdVar, view, urcVar, urcVar3, wjcVar, i);
                    int A = A(x);
                    int length = spannableStringBuilder4.length();
                    spannableStringBuilder4.append(z);
                    if (A != 0 && !(z instanceof SpannableStringBuilder)) {
                        if ((A & 8) != 0 || (A & 512) != 0) {
                            String C = C(urcVar3);
                            if (C == null) {
                                C = C(urcVar);
                            }
                            Object sseVar2 = (A & 512) != 0 ? new sse(B(gm5Var, urcVar, x, wjcVar), C) : new ose(B(gm5Var, urcVar, x, wjcVar), C);
                            if (length != spannableStringBuilder4.length()) {
                                spannableStringBuilder4.setSpan(sseVar2, length, spannableStringBuilder4.length(), 33);
                            }
                        } else if (length != spannableStringBuilder4.length()) {
                            TextPaint B2 = B(gm5Var, urcVar, x, wjcVar);
                            nse nseVar = new nse();
                            nseVar.a = B2;
                            spannableStringBuilder4.setSpan(nseVar, length, spannableStringBuilder4.length(), 33);
                        }
                    }
                    if (i4 != 0 && i5 != size - 1) {
                        spannableStringBuilder4.append((CharSequence) " ");
                        spannableStringBuilder4.setSpan(new cte(), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                    }
                    i3 = i5 + 1;
                    i2 = i6;
                    c = '\n';
                    j = 0;
                }
                return spannableStringBuilder4;
            }
            if (urcVar2 instanceof vsc) {
                return z(gm5Var, tcdVar, view, urcVar, ((vsc) urcVar2).text, wjcVar, i);
            }
            if (urcVar2 instanceof wsc) {
                return z(gm5Var, tcdVar, view, urcVar, ((wsc) urcVar2).text, wjcVar, i);
            }
            if (urcVar2 instanceof nsc) {
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(z(gm5Var, tcdVar, view, urcVar, ((nsc) urcVar2).text, wjcVar, i));
                MetricAffectingSpan[] metricAffectingSpanArr3 = (MetricAffectingSpan[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), MetricAffectingSpan.class);
                if (spannableStringBuilder5.length() != 0) {
                    B = (metricAffectingSpanArr3 == null || metricAffectingSpanArr3.length == 0) ? B(gm5Var, urcVar, urcVar2, wjcVar) : null;
                    mse mseVar = new mse();
                    mseVar.a = B;
                    spannableStringBuilder5.setSpan(mseVar, 0, spannableStringBuilder5.length(), 33);
                }
                return spannableStringBuilder5;
            }
            if (urcVar2 instanceof tsc) {
                SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(z(gm5Var, tcdVar, view, urcVar, ((tsc) urcVar2).text, wjcVar, i));
                if (spannableStringBuilder6.length() != 0) {
                    qte qteVar = new qte();
                    qteVar.a |= 256;
                    spannableStringBuilder6.setSpan(new rte(qteVar, 0), 0, spannableStringBuilder6.length(), 33);
                }
                return spannableStringBuilder6;
            }
            if (urcVar2 instanceof rsc) {
                SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder(z(gm5Var, tcdVar, view, urcVar, ((rsc) urcVar2).text, wjcVar, i));
                MetricAffectingSpan[] metricAffectingSpanArr4 = (MetricAffectingSpan[]) spannableStringBuilder7.getSpans(0, spannableStringBuilder7.length(), MetricAffectingSpan.class);
                if (spannableStringBuilder7.length() != 0) {
                    spannableStringBuilder7.setSpan(new ose((metricAffectingSpanArr4 == null || metricAffectingSpanArr4.length == 0) ? B(gm5Var, urcVar, urcVar2, wjcVar) : null, "tel:" + C(urcVar2)), 0, spannableStringBuilder7.length(), 33);
                }
                return spannableStringBuilder7;
            }
            if (urcVar2 instanceof lsc) {
                lsc lscVar = (lsc) urcVar2;
                TLRPC.Document b = hy.b(tcdVar, lscVar.document_id);
                TLRPC.Photo f = hy.f(tcdVar, lscVar.photo_id);
                if (b != null) {
                    SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder("*");
                    int M = pm.M(lscVar.w);
                    int M2 = pm.M(lscVar.h);
                    int abs = Math.abs(i);
                    if (M > abs) {
                        M2 = (int) (M2 * (abs / M));
                        M = abs;
                    }
                    if (view != null) {
                        int i7 = ave.X5;
                        ((l) gm5Var).getClass();
                        boolean z2 = pm.B(ave.v0(null, i7, false)) <= 0.705f;
                        lse lseVar = new lse();
                        Locale locale = Locale.US;
                        String str2 = M + "_" + M2 + "_i";
                        lseVar.b = M;
                        lseVar.c = M2;
                        boolean z3 = z2;
                        ImageReceiver imageReceiver = new ImageReceiver(view);
                        lseVar.a = imageReceiver;
                        imageReceiver.N0 = true;
                        if (z3) {
                            imageReceiver.k1 = new une((byte) 22);
                        }
                        imageReceiver.X(tq5.c(b), str2, tq5.d(le4.y(b.thumbs, 90, false, null, false), b), str2, null, -1L, null, tcdVar, 1);
                        spannableStringBuilder8.setSpan(lseVar, 0, spannableStringBuilder8.length(), 33);
                    }
                    return spannableStringBuilder8;
                }
                if (f instanceof w6g) {
                    w6g w6gVar = (w6g) f;
                    SpannableStringBuilder spannableStringBuilder9 = new SpannableStringBuilder("*");
                    int M3 = pm.M(lscVar.w);
                    int M4 = pm.M(lscVar.h);
                    int abs2 = Math.abs(i);
                    if (M3 > abs2) {
                        M4 = (int) (M4 * (abs2 / M3));
                        M3 = abs2;
                    }
                    if (view != null) {
                        lse lseVar2 = new lse();
                        lseVar2.b = M3;
                        lseVar2.c = M4;
                        ImageReceiver imageReceiver2 = new ImageReceiver(view);
                        lseVar2.a = imageReceiver2;
                        imageReceiver2.N0 = true;
                        x6g.g(w6gVar, imageReceiver2, new ud((byte) 10));
                        spannableStringBuilder9.setSpan(lseVar2, 0, spannableStringBuilder9.length(), 33);
                    }
                    return spannableStringBuilder9;
                }
            } else {
                if (!(urcVar2 instanceof osc)) {
                    return "not supported " + urcVar2;
                }
                osc oscVar = (osc) urcVar2;
                if (oscVar.bitmap == null && !oscVar.tried) {
                    oscVar.tried = true;
                    g36 a = g36.a(oscVar.source, pm.M(20.0f), true);
                    if (a != null) {
                        oscVar.w = a.b;
                        oscVar.h = a.c;
                        oscVar.depth = a.d;
                        oscVar.bitmap = a.a;
                    }
                }
                if (oscVar.bitmap != null) {
                    SpannableStringBuilder spannableStringBuilder10 = new SpannableStringBuilder("￼");
                    Bitmap bitmap = oscVar.bitmap;
                    int i8 = oscVar.w;
                    int i9 = oscVar.h;
                    int i10 = ave.A6;
                    ((l) gm5Var).getClass();
                    spannableStringBuilder10.setSpan(new lse(view, bitmap, i8, i9, ave.v0(null, i10, false), oscVar.depth), 0, spannableStringBuilder10.length(), 33);
                    String str3 = oscVar.source;
                    if (str3 != null && !str3.isEmpty()) {
                        spannableStringBuilder10.setSpan(new fte(oscVar.source), 0, spannableStringBuilder10.length(), 33);
                    }
                    return spannableStringBuilder10;
                }
                String str4 = oscVar.source;
                if (str4 != null) {
                    return str4;
                }
            }
        }
        return "";
    }

    public final void D() {
        ArrayList arrayList = this.h0;
        int size = arrayList.size();
        ArticleViewer$WindowView articleViewer$WindowView = this.j0;
        wx wxVar = this.O;
        boolean z = false;
        z = false;
        byte b = 1;
        if (size <= 1) {
            articleViewer$WindowView.e = false;
            articleViewer$WindowView.d = false;
            float width = wxVar != null ? wxVar.M * wxVar.c.getWidth() : this.k0.getX();
            AnimatorSet animatorSet = new AnimatorSet();
            float measuredWidth = r0.getMeasuredWidth() - width;
            if (wxVar != null) {
                animatorSet.playTogether(wxVar.l(1.0f));
            } else {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this.k0, (Property<a, Float>) View.TRANSLATION_X, r0.getMeasuredWidth()), ObjectAnimator.ofFloat(this.j0, i1, r0.getMeasuredWidth()));
            }
            animatorSet.setDuration(Math.max((int) ((420.0f / r0.getMeasuredWidth()) * measuredWidth), ws7.Y3));
            animatorSet.setInterpolator(t43.h);
            animatorSet.addListener(new d(this, z ? (byte) 1 : (byte) 0));
            animatorSet.start();
            this.Y0 = true;
            return;
        }
        articleViewer$WindowView.f = true;
        articleViewer$WindowView.e = true;
        articleViewer$WindowView.h = this.N0;
        this.y0[1].setVisibility(0);
        this.y0[1].setAlpha(1.0f);
        this.y0[1].setTranslationX(0.0f);
        this.y0[0].setBackgroundColor(wxVar == null ? 0 : this.p0.getColor());
        c0(-1, arrayList.get(arrayList.size() - 2), true);
        k kVar = this.y0[0];
        kVar.getX();
        AnimatorSet animatorSet2 = new AnimatorSet();
        kVar.getMeasuredWidth();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.y0[0], (Property<k, Float>) View.TRANSLATION_X, kVar.getMeasuredWidth()));
        animatorSet2.setDuration(420L);
        animatorSet2.setInterpolator(t43.h);
        animatorSet2.addListener(new d(this, b));
        animatorSet2.start();
        gv gvVar = this.l0;
        k kVar2 = this.y0[0];
        gvVar.setMenuColors((kVar2 == null || !oia.q0) ? ave.v0(null, ave.yl, false) : kVar2.getBackgroundColor());
        gv gvVar2 = this.l0;
        k kVar3 = this.y0[0];
        gvVar2.d((kVar3 == null || !oia.q0) ? ave.v0(null, ave.yl, false) : kVar3.getActionBarColor(), true);
        gv gvVar3 = this.l0;
        k kVar4 = this.y0[0];
        gvVar3.setIsTonsite(kVar4 != null && kVar4.d());
        gv gvVar4 = this.l0;
        k kVar5 = this.y0[0];
        if (kVar5 != null && kVar5.c()) {
            z = true;
        }
        gvVar4.setIsLocal(z);
        this.Y0 = true;
    }

    public final void E(int i) {
        ArrayList arrayList = this.h0;
        int size = arrayList.size();
        ArticleViewer$WindowView articleViewer$WindowView = this.j0;
        wx wxVar = this.O;
        boolean z = false;
        if (size <= 1) {
            articleViewer$WindowView.e = false;
            articleViewer$WindowView.d = false;
            float width = wxVar != null ? wxVar.M * wxVar.c.getWidth() : this.k0.getX();
            AnimatorSet animatorSet = new AnimatorSet();
            float measuredWidth = r10.getMeasuredWidth() - width;
            byte b = 2;
            if (wxVar != null) {
                animatorSet.playTogether(wxVar.l(1.0f));
            } else {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this.k0, (Property<a, Float>) View.TRANSLATION_X, r10.getMeasuredWidth()), ObjectAnimator.ofFloat(this.j0, i1, r10.getMeasuredWidth()));
            }
            animatorSet.setDuration(Math.max((int) ((420.0f / r10.getMeasuredWidth()) * measuredWidth), ws7.Y3));
            animatorSet.setInterpolator(t43.h);
            animatorSet.addListener(new d(this, b));
            animatorSet.start();
            this.Y0 = true;
            return;
        }
        articleViewer$WindowView.f = true;
        this.y0[1].setVisibility(0);
        this.y0[1].setAlpha(1.0f);
        this.y0[1].setTranslationX(0.0f);
        this.y0[0].setBackgroundColor(wxVar == null ? 0 : this.p0.getColor());
        c0(-1, arrayList.get(i), true);
        k kVar = this.y0[0];
        kVar.getX();
        AnimatorSet animatorSet2 = new AnimatorSet();
        kVar.getMeasuredWidth();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.y0[0], (Property<k, Float>) View.TRANSLATION_X, kVar.getMeasuredWidth()));
        animatorSet2.setDuration(420L);
        animatorSet2.setInterpolator(t43.h);
        animatorSet2.addListener(new e(this, i));
        animatorSet2.start();
        gv gvVar = this.l0;
        k kVar2 = this.y0[0];
        gvVar.setMenuColors((kVar2 == null || !oia.q0) ? ave.v0(null, ave.yl, false) : kVar2.getBackgroundColor());
        gv gvVar2 = this.l0;
        k kVar3 = this.y0[0];
        gvVar2.d((kVar3 == null || !oia.q0) ? ave.v0(null, ave.yl, false) : kVar3.getActionBarColor(), true);
        gv gvVar3 = this.l0;
        k kVar4 = this.y0[0];
        gvVar3.setIsTonsite(kVar4 != null && kVar4.d());
        gv gvVar4 = this.l0;
        k kVar5 = this.y0[0];
        if (kVar5 != null && kVar5.c()) {
            z = true;
        }
        gvVar4.setIsLocal(z);
        this.Y0 = true;
    }

    public final boolean G() {
        ArrayList arrayList = this.h0;
        return arrayList.size() > 0 && (arrayList.get(0) instanceof tcd);
    }

    public final void K() {
        this.Z = false;
        int i = 0;
        while (true) {
            k[] kVarArr = this.y0;
            if (i < kVarArr.length) {
                kVarArr[i].a();
                i++;
            } else {
                try {
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        }
        this.P.getWindow().clearFlags(128);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.R;
            if (i2 >= arrayList.size()) {
                this.k0.post(new ku(this, (byte) 11));
                ws7.f(this.b0).k(ws7.f1, new Object[0]);
                return;
            } else {
                ((h) arrayList.get(i2)).a(false);
                i2++;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v36, types: [tcd] */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r16v0, types: [java.lang.Object, org.telegram.ui.l] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final boolean L(z77 z77Var, edd eddVar, String str, String str2) {
        edd eddVar2;
        boolean z;
        int lastIndexOf;
        String substring;
        boolean z2;
        ?? r5;
        vjc vjcVar;
        byte b = 0;
        if (this.P == null) {
            return false;
        }
        wx wxVar = this.O;
        if (wxVar == null && this.Z) {
            return false;
        }
        org.telegram.ui.ActionBar.e eVar = this.Q;
        if (eVar != null && (eVar.getParentLayout() instanceof ActionBarLayout)) {
            pm.x1((ActionBarLayout) this.Q.getParentLayout());
        }
        if (z77Var != null) {
            eddVar2 = eddVar == null ? z77Var.k.media.webpage : eddVar;
            z = (eddVar2 == null || (vjcVar = eddVar2.cached_page) == null || vjcVar.local == null) ? false : true;
            for (int i = 0; i < z77Var.k.entities.size(); i++) {
                fec fecVar = z77Var.k.entities.get(i);
                if (fecVar instanceof ffc) {
                    try {
                        String str3 = z77Var.k.message;
                        int i2 = fecVar.offset;
                        ?? lowerCase = str3.substring(i2, fecVar.length + i2).toLowerCase();
                        ?? lowerCase2 = !TextUtils.isEmpty(eddVar2.cached_page.url) ? eddVar2.cached_page.url.toLowerCase() : eddVar2.url.toLowerCase();
                        if (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase)) {
                            int lastIndexOf2 = lowerCase.lastIndexOf(35);
                            if (lastIndexOf2 == -1) {
                                break;
                            }
                            substring = lowerCase.substring(lastIndexOf2 + 1);
                            break;
                        }
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                }
            }
            substring = null;
        } else if (str == null || (lastIndexOf = str.lastIndexOf(35)) == -1) {
            eddVar2 = eddVar;
            z = false;
            substring = null;
        } else {
            substring = str.substring(lastIndexOf + 1);
            eddVar2 = eddVar;
            z = false;
        }
        ArrayList arrayList = this.h0;
        if (wxVar == null || arrayList.isEmpty()) {
            z2 = z;
            r5 = 0;
        } else {
            z2 = z;
            r5 = 1;
        }
        if (r5 == 0) {
            arrayList.clear();
            this.k0.setTranslationX(0.0f);
            if (wxVar != null) {
                wxVar.M = 0.0f;
                wxVar.c.invalidate();
                wxVar.u();
                wxVar.r();
            }
            this.k0.setTranslationY(0.0f);
            this.y0[0].setTranslationY(0.0f);
            this.y0[0].setTranslationX(0.0f);
            this.y0[1].setTranslationX(0.0f);
            this.y0[0].setAlpha(1.0f);
            this.j0.setInnerTranslationX(0.0f);
            this.y0[0].f();
            V(pm.M(56.0f));
        }
        if (wxVar != null && ww0.U0) {
            wxVar.a.d();
        }
        if (eddVar2 != null) {
            boolean e2 = e(eddVar2, substring, r5);
            if (!z2) {
                String str4 = (e2 || substring == null) ? null : substring;
                oce oceVar = new oce();
                oceVar.url = eddVar2.url;
                vjc vjcVar2 = eddVar2.cached_page;
                if ((vjcVar2 instanceof TL_iv.TL_pagePart_layer82) || vjcVar2.part) {
                    oceVar.hash = 0;
                } else {
                    oceVar.hash = eddVar2.hash;
                }
                int i3 = z77Var != null ? z77Var.K1 : zhf.w0;
                ConnectionsManager.getInstance(i3).sendRequest(oceVar, new yu((l) this, i3, eddVar2, z77Var, (boolean) r5, str4));
            }
        } else {
            d(r5, str2);
        }
        gv gvVar = this.l0;
        if (gvVar != null && r5 == 0) {
            gvVar.setIsLocal(this.y0[0].c());
        }
        this.X = null;
        byte b2 = 28;
        if (wxVar != null) {
            if (r5 == 0) {
                pm.F2(this.j0);
                wxVar.d = this.j0;
                wxVar.A();
                wxVar.c.addView(this.j0, g2i.c(-1.0f, -1));
            }
        } else if (this.Z) {
            this.i0.flags &= -17;
            ((WindowManager) this.P.getSystemService("window")).updateViewLayout(this.j0, this.i0);
        } else {
            WindowManager windowManager = (WindowManager) this.P.getSystemService("window");
            if (this.a0) {
                try {
                    windowManager.removeView(this.j0);
                } catch (Exception unused) {
                }
            }
            try {
                WindowManager.LayoutParams layoutParams = this.i0;
                layoutParams.flags = -2013200384;
                if (Build.VERSION.SDK_INT >= 28) {
                    layoutParams.layoutInDisplayCutoutMode = 1;
                }
                this.j0.setFocusable(false);
                this.k0.setFocusable(false);
                windowManager.addView(this.j0, this.i0);
            } catch (Exception e3) {
                qe4.g(e3, true);
                return false;
            }
        }
        this.Z = true;
        this.d0 = (byte) 1;
        if (r5 == 0) {
            if (wxVar == null) {
                this.j0.setAlpha(0.0f);
                this.k0.setAlpha(0.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                ArticleViewer$WindowView articleViewer$WindowView = this.j0;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(articleViewer$WindowView, (Property<ArticleViewer$WindowView, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.k0, (Property<a, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.j0, (Property<ArticleViewer$WindowView, Float>) View.TRANSLATION_X, pm.M(56.0f), 0.0f));
                this.e0 = new ku(this, (byte) 9);
                animatorSet.setDuration(150L);
                animatorSet.setInterpolator(this.g0);
                animatorSet.addListener(new kv(this, b));
                this.f0 = System.currentTimeMillis();
                pm.h3(new cf2(this, animatorSet, b2));
            } else if (r5 != 0) {
                wxVar.a.e();
            } else if (!wxVar.h) {
                wxVar.q(wxVar.b);
                wxVar.o();
            }
        }
        this.k0.setLayerType(2, null);
        return true;
    }

    public final void N(long j, s8d s8dVar) {
        if (s8dVar == null || !(this.P instanceof LaunchActivity)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", s8dVar.id);
        bundle.putString("botUser", "webpage" + j);
        ((LaunchActivity) this.P).v0(new wu1(bundle), false, true);
        l(false, true);
    }

    public final void O(String str, String str2, fv fvVar) {
        Activity activity = this.P;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        k kVar = this.y0[0];
        if (kVar == null || !kVar.c()) {
            P(str, str2, fvVar);
            return;
        }
        String M0 = rf6.M0(2131747314, null);
        int indexOf = M0.indexOf("%");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(String.format(M0, str));
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new URLSpan(str), indexOf, str.length() + indexOf, 33);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, this.P);
        String M02 = rf6.M0(2131747311, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M02;
        bfVar.X = spannableStringBuilder;
        bfVar.l0 = false;
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.j(rf6.M0(2131747349, null), new zu((Object) this, (Object) str, (Object) str2, (Object) fvVar, (byte) 0));
        alertDialog$Builder.o();
    }

    public final void P(String str, String str2, fv fvVar) {
        wx wxVar;
        fv fvVar2 = this.R0;
        if (fvVar2 != null) {
            fvVar2.a(false);
        }
        this.R0 = fvVar;
        if (this.K0 != 0) {
            ConnectionsManager.getInstance(this.b0).cancelRequest(this.K0, false);
            this.K0 = 0;
        }
        boolean[] zArr = new boolean[1];
        if (j4h.n(this.P, str, false)) {
            if (!this.h0.isEmpty() || (wxVar = this.O) == null) {
                return;
            }
            wxVar.a(false);
            return;
        }
        av avVar = new av(this, str, zArr, fvVar);
        int i = this.M0 + 1;
        this.M0 = i;
        Z(true);
        oce oceVar = new oce();
        oceVar.url = str;
        oceVar.hash = 0;
        this.K0 = ConnectionsManager.getInstance(this.b0).sendRequest(oceVar, new bv(this, i, fvVar, str2, avVar, oceVar));
        if (fvVar != null) {
            fvVar.b = new rg7((Object) this, i, (Object) fvVar, (byte) 5);
            fvVar.d();
        }
    }

    public final void Q() {
        TextView textView = this.G0;
        if (textView != null) {
            int i = ave.c6;
            rq9 d0 = ave.d0(ave.v0(null, i, false), 2, -1);
            xve M = bwe.M(i);
            textView.setBackground(d0);
            bwe.j(textView, d0, null, M, null);
            bwe.X(this.G0, ave.y8, null);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.F0;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            bwe.h(ave.A8, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
        }
        ImageView imageView = this.v0;
        if (imageView != null) {
            bwe.s(imageView, ave.A6, null, PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.v0;
            int i2 = ave.t8;
            bwe.R(imageView2, ave.d0(ave.v0(null, i2, false), 1, -1), null, bwe.M(i2), null);
        }
        ImageView imageView3 = this.w0;
        if (imageView3 != null) {
            bwe.s(imageView3, ave.A6, null, PorterDuff.Mode.MULTIPLY);
            ImageView imageView4 = this.w0;
            int i3 = ave.t8;
            bwe.R(imageView4, ave.d0(ave.v0(null, i3, false), 1, -1), null, bwe.M(i3), null);
        }
        xo xoVar = this.x0;
        if (xoVar != null) {
            bwe.U(xoVar, ave.A6, null);
        }
        gv gvVar = this.l0;
        if (gvVar != null) {
            k kVar = this.y0[0];
            gvVar.setMenuColors((kVar == null || !oia.q0) ? ave.v0(null, ave.yl, false) : kVar.getBackgroundColor());
            gv gvVar2 = this.l0;
            k kVar2 = this.y0[0];
            gvVar2.d((kVar2 == null || !oia.q0) ? ave.v0(null, ave.yl, false) : kVar2.getActionBarColor(), true);
        }
        this.p0.setColor(ave.v0(null, ave.yl, false));
    }

    public final void S() {
        int K0;
        k kVar = this.y0[0];
        if (kVar.c.I == null || (K0 = kVar.d.K0()) == -1) {
            return;
        }
        View m = this.y0[0].d.m(K0);
        int top = m != null ? m.getTop() : 0;
        SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("articles", 0).edit();
        String str = "article" + this.y0[0].c.I.id;
        SharedPreferences.Editor putInt = edit.putInt(str, K0).putInt(str.concat("o"), top);
        String concat = str.concat("r");
        Point point = pm.q;
        putInt.putBoolean(concat, point.x > point.y).commit();
    }

    public final boolean T(String str, boolean z) {
        byte b = 0;
        Integer num = 0;
        if (!TextUtils.isEmpty(str)) {
            String lowerCase = str.toLowerCase();
            Integer num2 = (Integer) this.y0[0].c.h.get(lowerCase);
            if (num2 != null) {
                vrc vrcVar = (vrc) this.y0[0].c.r.get(lowerCase);
                byte b2 = 1;
                if (vrcVar != null) {
                    ilc ilcVar = new ilc();
                    boolean isEmpty = TextUtils.isEmpty(this.y0[0].c.I.cached_page.url);
                    k[] kVarArr = this.y0;
                    ilcVar.text = x6g.d(vrcVar.text, !isEmpty ? kVarArr[0].c.I.cached_page.url.toLowerCase() : kVarArr[0].c.I.url.toLowerCase(), lowerCase);
                    this.y0[0].c.getClass();
                    int I = iy.I(ilcVar);
                    rc9 x = this.y0[0].c.x(null, I);
                    View view = x.a;
                    this.y0[0].c.H(I, x, ilcVar, 0, 0, false);
                    sy0 j = qp8.j(this.P, false, 1, null);
                    j.w0 = false;
                    j.x0 = false;
                    LinearLayout linearLayout = new LinearLayout(this.P);
                    linearLayout.setOrientation(1);
                    ate ateVar = new ate();
                    this.U0 = ateVar;
                    ateVar.Q(linearLayout);
                    this.U0.D = new iv(this, b2);
                    ac acVar = new ac(this.P, (byte) 15);
                    acVar.setTextSize(1, 16.0f);
                    acVar.setTypeface(pm.o());
                    acVar.setText(rf6.M0(2131748834, null));
                    acVar.setGravity((this.y0[0].c.K ? 5 : 3) | 16);
                    acVar.setTextColor(ave.v0(null, ave.A6, false));
                    acVar.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
                    linearLayout.addView(acVar, new LinearLayout.LayoutParams(-1, pm.M(48.0f) + 1));
                    view.setTag("bottomSheet");
                    linearLayout.addView(view, g2i.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
                    lte m = this.U0.m(this.P);
                    o2a o2aVar = new o2a(this, this.P, linearLayout, b2);
                    j.A0 = new dv(this, b);
                    o2aVar.addView(linearLayout, -1, -2);
                    o2aVar.addView(m, -1, -2);
                    j.Q = o2aVar;
                    if (this.T0.w()) {
                        this.T0.e(false);
                    }
                    this.M = j;
                    Y(j);
                    return true;
                }
                if (num2.intValue() >= 0 && num2.intValue() < this.y0[0].c.e.size()) {
                    wjc wjcVar = (wjc) this.y0[0].c.e.get(num2.intValue());
                    wjc w = w(wjcVar);
                    if ((w instanceof xx) && M((xx) w)) {
                        this.y0[0].c.M();
                        this.y0[0].c.f();
                    }
                    int indexOf = this.y0[0].c.d.indexOf(wjcVar);
                    if (indexOf != -1) {
                        num2 = Integer.valueOf(indexOf);
                    }
                    Integer num3 = (Integer) this.y0[0].c.n.get(lowerCase);
                    if (num3 != null) {
                        if (num3.intValue() == -1) {
                            this.y0[0].c.getClass();
                            int I2 = iy.I(wjcVar);
                            rc9 x2 = this.y0[0].c.x(null, I2);
                            this.y0[0].c.H(I2, x2, wjcVar, 0, 0, false);
                            x2.a.measure(View.MeasureSpec.makeMeasureSpec(this.y0[0].b.getMeasuredWidth(), TLObject.FLAG_30), 0);
                            Integer num4 = (Integer) this.y0[0].c.n.get(lowerCase);
                            if (num4.intValue() != -1) {
                                num = num4;
                            }
                        } else {
                            num = num3;
                        }
                    }
                    if (this.y0[0].c.M) {
                        num2 = Integer.valueOf(num2.intValue() + 1);
                    }
                    if (!z) {
                        this.y0[0].d.g1(num2.intValue(), (-pm.M(56.0f)) - num.intValue());
                        return true;
                    }
                    ev evVar = new ev(this.y0[0].getContext());
                    evVar.a = num2.intValue();
                    evVar.s = (-pm.M(56.0f)) - num.intValue();
                    this.y0[0].d.v0(evVar);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0098 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U(int i) {
        int size;
        int i2;
        wjc wjcVar;
        xx xxVar;
        wjc wjcVar2;
        if (i < 0 || i >= this.I.size()) {
            f0();
            return;
        }
        this.K = i;
        f0();
        sx sxVar = (sx) this.I.get(i);
        wjc w = w(sxVar.c);
        int size2 = this.y0[0].c.e.size();
        for (int i3 = 0; i3 < size2; i3++) {
            wjc wjcVar3 = (wjc) this.y0[0].c.e.get(i3);
            if ((wjcVar3 instanceof xx) && ((wjcVar2 = (xxVar = (xx) wjcVar3).b) == sxVar.c || wjcVar2 == w)) {
                if (M(xxVar)) {
                    this.y0[0].c.M();
                    this.y0[0].c.f();
                }
                size = this.y0[0].c.d.size();
                i2 = 0;
                while (true) {
                    if (i2 < size) {
                        i2 = -1;
                        break;
                    }
                    wjc wjcVar4 = (wjc) this.y0[0].c.d.get(i2);
                    wjc wjcVar5 = sxVar.c;
                    if (wjcVar4 == wjcVar5 || wjcVar4 == w || ((wjcVar4 instanceof xx) && ((wjcVar = ((xx) wjcVar4).b) == wjcVar5 || wjcVar == w))) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 != -1) {
                    return;
                }
                if ((w instanceof xx) && M((xx) w)) {
                    this.y0[0].c.M();
                    this.y0[0].c.f();
                }
                String str = this.J + sxVar.c + sxVar.b + sxVar.a;
                Integer num = (Integer) this.y0[0].c.H.get(str);
                if (num == null) {
                    iy iyVar = this.y0[0].c;
                    wjc wjcVar6 = sxVar.c;
                    iyVar.getClass();
                    int I = iy.I(wjcVar6);
                    rc9 x = this.y0[0].c.x(null, I);
                    this.y0[0].c.H(I, x, sxVar.c, 0, 0, false);
                    x.a.measure(View.MeasureSpec.makeMeasureSpec(this.y0[0].b.getMeasuredWidth(), TLObject.FLAG_30), 0);
                    num = (Integer) this.y0[0].c.H.get(str);
                    if (num == null) {
                        num = 0;
                    }
                }
                jv jvVar = new jv(this.y0[0].getContext());
                if (this.y0[0].c.M) {
                    i2++;
                }
                jvVar.a = i2;
                jvVar.s = -(pm.M(100.0f) + ((this.N0 - pm.M(56.0f)) - num.intValue()));
                jvVar.t = 1.2f;
                this.y0[0].d.v0(jvVar);
                this.y0[0].b.n1();
                return;
            }
        }
        size = this.y0[0].c.d.size();
        i2 = 0;
        while (true) {
            if (i2 < size) {
            }
            i2++;
        }
        if (i2 != -1) {
        }
    }

    public final void V(int i) {
        gv gvVar = this.l0;
        if (gvVar == null || gvVar.a0 || gvVar.d0) {
            return;
        }
        int j = Utilities.j(i, pm.M(56.0f), pm.M(24.0f));
        this.N0 = j;
        this.l0.setHeight(j);
        this.T0.x = this.N0;
        int i2 = 0;
        while (true) {
            k[] kVarArr = this.y0;
            if (i2 >= kVarArr.length) {
                return;
            }
            kVarArr[i2].b.setTopGlowOffset(this.N0);
            i2++;
        }
    }

    public final void W(Activity activity, org.telegram.ui.ActionBar.e eVar) {
        wx wxVar;
        s56 s56Var = this.Z0;
        if (s56Var != null) {
            s56Var.a();
            this.Z0 = null;
        }
        this.Z0 = LaunchActivity.d0();
        this.Q = eVar;
        int currentAccount = !(eVar instanceof a44) ? eVar.getCurrentAccount() : zhf.w0;
        this.b0 = currentAccount;
        ws7.f(currentAccount).b(this, ws7.g2);
        ws7.f(this.b0).b(this, ws7.h2);
        ws7.f(this.b0).b(this, ws7.i2);
        ws7.f(this.b0).b(this, ws7.j2);
        ws7.f(this.b0).b(this, ws7.r4);
        Activity activity2 = this.P;
        if (activity2 == activity || !(activity2 == null || !this.N || (wxVar = this.O) == null || wxVar.e == null)) {
            e0(this);
            Q();
            return;
        }
        this.P = activity;
        byte b = 0;
        this.a = org.telegram.messenger.a.b.getSharedPreferences("articles", 0).getInt("font_type", 0);
        o(this, false);
        this.p0 = new Paint();
        this.q0 = activity.getResources().getDrawable(R.drawable.layer_shadow);
        this.r0 = new Paint();
        ArticleViewer$WindowView articleViewer$WindowView = new ArticleViewer$WindowView(this, activity);
        this.j0 = articleViewer$WindowView;
        articleViewer$WindowView.setWillNotDraw(false);
        byte b2 = 1;
        this.j0.setClipChildren(true);
        this.j0.setFocusable(false);
        a aVar = new a(this, activity);
        this.k0 = aVar;
        this.j0.addView(aVar, g2i.e(-1, -1, 51));
        if (this.O == null) {
            this.j0.setFitsSystemWindows(true);
            this.k0.setOnApplyWindowInsetsListener(new gu(b));
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        this.T = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        byte b3 = 4;
        this.T.setVisibility(4);
        this.j0.addView(this.T, g2i.c(-1.0f, -1));
        ny nyVar = new ny(activity);
        this.V = nyVar;
        nyVar.setVisibility(0);
        this.V.setBackgroundColor(-16777216);
        byte b4 = 17;
        this.T.addView(this.V, g2i.e(-1, -1, 17));
        this.U = new TextureView(activity);
        byte b5 = 2;
        this.y0 = new k[2];
        int i = 0;
        while (true) {
            k[] kVarArr = this.y0;
            byte b6 = 14;
            if (i >= kVarArr.length) {
                break;
            }
            k kVar = new k(this, activity);
            kVarArr[i] = kVar;
            kVar.setVisibility(i == 0 ? 0 : 8);
            this.k0.addView(kVar, g2i.d(-1, -1.0f, ws7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
            kVar.b.setOnItemLongClickListener(new ju(this));
            kVar.b.setOnItemClickListener(new n(this, kVar, b6));
            i++;
        }
        this.k0.addView(new FrameLayout(activity), g2i.d(-1, -1.0f, ws7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.A0.setColor(-16777216);
        this.B0.setColor(-16777216);
        this.E0.setColor(-14408666);
        this.C0.setColor(-16777216);
        gv gvVar = new gv(this, activity);
        this.l0 = gvVar;
        gvVar.i0 = this.O != null;
        this.k0.addView(gvVar, g2i.e(-1, -2, 48));
        this.l0.setOnClickListener(new s(this, activity, b4));
        this.l0.f0.addTextChangedListener(new u(this, b3));
        ib ibVar = new ib(activity);
        this.m0 = ibVar;
        ibVar.setOpenProgress(0.0f);
        this.m0.x.l(new x(this, b3));
        this.k0.addView(this.m0, g2i.c(-1.0f, -1));
        this.n0 = new ku(this, b);
        this.l0.P.setOnClickListener(new iu(this, b5));
        this.l0.P.setOnLongClickListener(new lu(this, b));
        byte b7 = 3;
        this.l0.setMenuListener(new x0(this, activity, b7));
        this.l0.S.setOnClickListener(new iu(this, b7));
        c6 c6Var = new c6(this.P, b2);
        this.u0 = c6Var;
        c6Var.setOnTouchListener(new s8((byte) 14));
        this.u0.setWillNotDraw(false);
        this.u0.setTranslationY(pm.M(51.0f));
        this.u0.setVisibility(4);
        this.u0.setFocusable(true);
        this.u0.setFocusableInTouchMode(true);
        this.u0.setClickable(true);
        this.u0.setPadding(0, pm.M(3.0f), 0, 0);
        this.k0.addView(this.u0, g2i.e(-1, 51, 80));
        new d16(this.j0, false, new hu(this, b));
        ImageView imageView = new ImageView(this.P);
        this.v0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.v0.setImageResource(R.drawable.msg_go_up);
        ImageView imageView2 = this.v0;
        int i2 = ave.A6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        bwe.s(imageView2, i2, null, mode);
        ImageView imageView3 = this.v0;
        int i3 = ave.t8;
        bwe.R(imageView3, ave.d0(ave.v0(null, i3, false), 1, -1), null, bwe.M(i3), null);
        this.u0.addView(this.v0, g2i.d(48, 48.0f, 53, 0.0f, 0.0f, 48.0f, 0.0f));
        this.v0.setOnClickListener(new iu(this, b));
        this.v0.setContentDescription(rf6.M0(2131754774, null));
        ImageView imageView4 = new ImageView(this.P);
        this.w0 = imageView4;
        imageView4.setScaleType(scaleType);
        this.w0.setImageResource(R.drawable.msg_go_down);
        bwe.s(this.w0, i2, null, mode);
        bwe.R(this.w0, ave.d0(ave.v0(null, i3, false), 1, -1), null, bwe.M(i3), null);
        this.u0.addView(this.w0, g2i.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        this.w0.setOnClickListener(new iu(this, b2));
        this.w0.setContentDescription(rf6.M0(2131754773, null));
        xo xoVar = new xo(this.P, true, true, true);
        this.x0 = xoVar;
        xoVar.setScaleProperty(0.6f);
        this.x0.b(0.4f, 350L, t43.h);
        bwe.U(this.x0, i2, null);
        this.x0.setTextSize(pm.M(15.0f));
        this.x0.setTypeface(pm.o());
        this.x0.setGravity(3);
        this.x0.getDrawable().N = pm.q.x;
        this.u0.addView(this.x0, g2i.d(-2, -2.0f, 19, 18.0f, 0.0f, 108.0f, 0.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.i0 = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 51;
        layoutParams.type = 98;
        layoutParams.softInputMode = 48;
        layoutParams.flags = 131072;
        int v0 = this.O == null ? ave.v0(null, ave.U6, true) : ave.v0(null, ave.U6, false);
        int i4 = (pm.B(v0) < 0.721f || Build.VERSION.SDK_INT < 26) ? 1792 : 1808;
        this.C0.setColor(v0);
        this.D0 = true;
        WindowManager.LayoutParams layoutParams2 = this.i0;
        layoutParams2.systemUiVisibility = i4;
        layoutParams2.flags |= -2147417856;
        if (Build.VERSION.SDK_INT >= 28) {
            layoutParams2.layoutInDisplayCutoutMode = 1;
        }
        ate ateVar = new ate();
        this.T0 = ateVar;
        ateVar.Q(this.y0[0].b);
        if (gg7.w1(this.b0).o4.w()) {
            this.T0.k0 = new ju(this);
        }
        ate ateVar2 = this.T0;
        ateVar2.z0 = this.y0[0].d;
        ateVar2.D = new iv(this, b);
        this.k0.addView(ateVar2.m(activity));
        a aVar2 = this.k0;
        mj8 mj8Var = new mj8(aVar2, aVar2);
        this.V0 = mj8Var;
        mj8Var.F = new ju(this);
        mj8Var.E = new dig(this);
        this.p0.setColor(ave.v0(null, ave.yl, false));
        e0(this);
    }

    public final void X(String str) {
        String str2;
        if (this.P == null) {
            return;
        }
        sy0 sy0Var = this.M;
        if (sy0Var != null) {
            sy0Var.dismiss();
            this.M = null;
        }
        byte b = 1;
        sy0 j = qp8.j(this.P, false, 1, null);
        try {
            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e) {
            qe4.g(e, true);
            str2 = str;
        }
        j.R = str2;
        j.S = false;
        j.T = true;
        CharSequence[] charSequenceArr = {rf6.M0(2131747349, null), rf6.M0(2131751690, null)};
        cj cjVar = new cj(this, str, b);
        j.O = charSequenceArr;
        j.N = cjVar;
        j.J0 = new vu(this, b);
        Y(j);
    }

    public final void Y(sy0 sy0Var) {
        if (this.P != null) {
            try {
                sy0 sy0Var2 = this.o0;
                if (sy0Var2 != null) {
                    sy0Var2.dismiss();
                    this.o0 = null;
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
            try {
                this.o0 = sy0Var;
                sy0Var.setCanceledOnTouchOutside(true);
                this.o0.setOnDismissListener(new vu(this, (byte) 0));
                sy0Var.show();
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
        }
    }

    public final void Z(boolean z) {
        pm.r(this.n0);
        gv gvVar = this.l0;
        if (!z) {
            gvVar.h0.a(true, 1.0f);
            return;
        }
        gvVar.h0.a(false, 0.0f);
        this.l0.h0.a(true, 0.3f);
        pm.i3(this.n0, 100L);
    }

    @Override // gm5
    public final void a(iy iyVar, ose oseVar) {
        String str;
        String str2;
        ba6 ba6Var;
        if (oseVar == null || (str = oseVar.b) == null) {
            return;
        }
        sy0 sy0Var = this.M;
        fv fvVar = null;
        if (sy0Var != null) {
            sy0Var.dismiss();
            this.M = null;
        }
        int lastIndexOf = str.lastIndexOf(35);
        boolean z = false;
        if (lastIndexOf != -1) {
            boolean isEmpty = TextUtils.isEmpty(iyVar.I.cached_page.url);
            tcd tcdVar = iyVar.I;
            String lowerCase = !isEmpty ? tcdVar.cached_page.url.toLowerCase() : tcdVar.url.toLowerCase();
            try {
                str2 = URLDecoder.decode(str.substring(lastIndexOf + 1), "UTF-8");
            } catch (Exception unused) {
                str2 = "";
            }
            if (lastIndexOf == 0 || str.toLowerCase().contains(lowerCase)) {
                z = true;
                T(str2, true);
            }
        } else {
            str2 = null;
        }
        if (z) {
            return;
        }
        gx gxVar = this.d;
        if (gxVar != null && (ba6Var = this.b) != null) {
            fvVar = new fv(this, gxVar, ba6Var);
        }
        O(str, str2, fvVar);
    }

    public final void a0() {
        LaunchActivity launchActivity;
        FrameLayout frameLayout;
        if (!this.a0 || (launchActivity = LaunchActivity.N1) == null || launchActivity.isFinishing()) {
            return;
        }
        boolean e = this.y0[0].e();
        k[] kVarArr = this.y0;
        if (!e) {
            k kVar = kVarArr[0];
            tcd tcdVar = kVar.c.I;
            frameLayout = kVar;
            if (tcdVar == null) {
                return;
            }
        } else if (kVarArr[0].getWebView() == null) {
            return;
        } else {
            frameLayout = this.y0[0].f;
        }
        new j41(frameLayout, null).G(R.raw.chats_infotip, 4, pm.S2(rf6.M0(2131752817, null), -1, 0, new ku(this, (byte) 8), null)).k(true);
    }

    @Override // gm5
    public final boolean b(iy iyVar, wjc wjcVar) {
        int indexOf;
        List list;
        org.telegram.ui.ActionBar.e eVar = this.Q;
        if (eVar != null && eVar.getParentActivity() != null) {
            if (!(wjcVar instanceof wlc) || hy.g(iyVar.I, wjcVar)) {
                ArrayList arrayList = new ArrayList(iyVar.f);
                indexOf = iyVar.f.indexOf(wjcVar);
                list = arrayList;
            } else {
                list = Collections.singletonList(wjcVar);
                indexOf = 0;
            }
            PhotoViewer q0 = PhotoViewer.q0();
            q0.U1(null, this.Q, null);
            if (q0.n1(null, null, null, null, null, null, null, indexOf, new jx(this, list), null, 0L, 0L, 0L, true, new px(this, iyVar.I, list), null)) {
                k();
                return true;
            }
        }
        return false;
    }

    public final void b0(boolean z) {
        this.u0.setVisibility(0);
        ValueAnimator valueAnimator = this.c1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d1, z ? 1.0f : 0.0f);
        this.c1 = ofFloat;
        ofFloat.addUpdateListener(new su(this, (byte) 1));
        this.c1.addListener(new a8((Object) this, z, (byte) 2));
        this.c1.setDuration(320L);
        this.c1.setInterpolator(t43.h);
        this.c1.start();
    }

    public final void c0(int i, Object obj, boolean z) {
        if (obj != null) {
            if ((!(obj instanceof tcd) || ((tcd) obj).cached_page == null) && !(obj instanceof ex)) {
                return;
            }
            if (!z && i != 0) {
                k[] kVarArr = this.y0;
                k kVar = kVarArr[1];
                kVarArr[1] = kVarArr[0];
                kVarArr[0] = kVar;
                this.l0.i();
                this.e1.a(this.y0[0].getBackgroundColor(), true);
                this.f1.a(this.y0[1].getBackgroundColor(), true);
                wx wxVar = this.O;
                if (wxVar != null) {
                    wxVar.z();
                }
                int indexOfChild = this.k0.indexOfChild(this.y0[0]);
                int indexOfChild2 = this.k0.indexOfChild(this.y0[1]);
                if (i == 1) {
                    if (indexOfChild < indexOfChild2) {
                        this.k0.removeView(this.y0[0]);
                        this.k0.addView(this.y0[0], indexOfChild2);
                    }
                } else if (indexOfChild2 < indexOfChild) {
                    this.k0.removeView(this.y0[0]);
                    this.k0.addView(this.y0[0], indexOfChild);
                }
                this.z0 = new AnimatorSet();
                this.y0[0].setVisibility(0);
                int i2 = i == 1 ? 0 : 1;
                this.y0[i2].setBackgroundColor(this.O == null ? 0 : this.p0.getColor());
                this.y0[i2].setLayerType(2, null);
                if (i == 1) {
                    k kVar2 = this.y0[0];
                    Point point = pm.q;
                    kVar2.setTranslationX(point.x);
                    this.z0.playTogether(ObjectAnimator.ofFloat(this.y0[0], (Property<k, Float>) View.TRANSLATION_X, point.x, 0.0f));
                } else if (i == -1) {
                    this.y0[0].setTranslationX(0.0f);
                    this.z0.playTogether(ObjectAnimator.ofFloat(this.y0[1], (Property<k, Float>) View.TRANSLATION_X, 0.0f, pm.q.x));
                }
                this.z0.setDuration(320L);
                this.z0.setInterpolator(t43.h);
                this.z0.addListener(new c(this, i2));
                this.j0.f = true;
                gv gvVar = this.l0;
                k kVar3 = this.y0[0];
                gvVar.setMenuColors((kVar3 == null || !oia.q0) ? ave.v0(null, ave.yl, false) : kVar3.getBackgroundColor());
                gv gvVar2 = this.l0;
                k kVar4 = this.y0[0];
                gvVar2.d((kVar4 == null || !oia.q0) ? ave.v0(null, ave.yl, false) : kVar4.getActionBarColor(), true);
                gv gvVar3 = this.l0;
                k kVar5 = this.y0[0];
                gvVar3.setIsTonsite(kVar5 != null && kVar5.d());
                gv gvVar4 = this.l0;
                k kVar6 = this.y0[0];
                gvVar4.setIsLocal(kVar6 != null && kVar6.c());
                AnimatorSet animatorSet = this.z0;
                Objects.requireNonNull(animatorSet);
                pm.h3(new mu(animatorSet, (byte) 0));
            }
            if (!z) {
                this.T0.e(true);
            }
            iy iyVar = this.y0[z ? 1 : 0].c;
            if (z) {
                obj = c50.g(2, this.h0);
            }
            this.y0[z ? 1 : 0].a();
            if (obj instanceof tcd) {
                tcd tcdVar = (tcd) obj;
                this.y0[z ? 1 : 0].setWeb(null);
                this.y0[z ? 1 : 0].setType(0);
                vjc vjcVar = tcdVar.cached_page;
                iyVar.K = vjcVar.rtl;
                iyVar.I = tcdVar;
                int size = vjcVar.blocks.size();
                int i3 = 0;
                while (i3 < size) {
                    wjc wjcVar = tcdVar.cached_page.blocks.get(i3);
                    if (i3 == 0) {
                        wjcVar.first = true;
                        if (wjcVar instanceof lkc) {
                            lkc lkcVar = (lkc) wjcVar;
                            urc t = t(0, lkcVar);
                            urc t2 = t(1, lkcVar);
                            if (((t != null && !(t instanceof isc)) || (t2 != null && !(t2 instanceof isc))) && size > 1) {
                                wjc wjcVar2 = tcdVar.cached_page.blocks.get(1);
                                if (wjcVar2 instanceof ikc) {
                                    iyVar.J = (ikc) wjcVar2;
                                }
                            }
                        }
                    } else if (i3 == 1 && iyVar.J != null) {
                        i3++;
                    }
                    iyVar.F(iyVar, wjcVar, 0, 0, i3 == size + (-1) ? i3 : 0);
                    i3++;
                }
                iyVar.f();
                if (this.h0.size() == 1 || i == -1) {
                    SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("articles", 0);
                    String str = "article" + tcdVar.id;
                    int i4 = sharedPreferences.getInt(str, -1);
                    boolean z2 = sharedPreferences.getBoolean(str.concat("r"), true);
                    Point point2 = pm.q;
                    int i5 = z2 == (point2.x <= point2.y ? 0 : 1) ? sharedPreferences.getInt(str.concat("o"), 0) - this.y0[z ? 1 : 0].b.getPaddingTop() : pm.M(10.0f);
                    if (i4 != -1) {
                        this.y0[z ? 1 : 0].d.g1(i4, i5);
                    }
                } else {
                    l86 l86Var = this.y0[z ? 1 : 0].d;
                    wx wxVar2 = this.O;
                    l86Var.g1(wxVar2 == null ? 0 : 1, wxVar2 != null ? pm.M(32.0f) : 0);
                }
            } else if (obj instanceof ex) {
                this.y0[z ? 1 : 0].setType(1);
                this.y0[z ? 1 : 0].f();
                this.y0[z ? 1 : 0].setWeb((ex) obj);
            }
            if (!z) {
                j(null);
            }
            g0(false);
            d0();
        }
    }

    public final void d(int i, String str) {
        S();
        ex exVar = new ex();
        exVar.x = str;
        this.h0.add(exVar);
        this.l0.h(false);
        c0(i, exVar, false);
    }

    public final void d0() {
        k[] kVarArr;
        k kVar;
        if (this.l0 == null || (kVar = (kVarArr = this.y0)[0]) == null || kVarArr[1] == null) {
            return;
        }
        float translationX = kVar.getVisibility() != 0 ? 0.0f : 1.0f - (this.y0[0].getTranslationX() / this.y0[0].getWidth());
        float f = 1.0f - translationX;
        gv gvVar = this.l0;
        gvVar.d[0] = this.y0[0].getProgress();
        gvVar.invalidate();
        gv gvVar2 = this.l0;
        gvVar2.d[1] = this.y0[1].getProgress();
        gvVar2.invalidate();
        this.l0.setTransitionProgress(f);
        gv gvVar3 = this.l0;
        if (!gvVar3.d0 && !gvVar3.a0) {
            ArticleViewer$WindowView articleViewer$WindowView = this.j0;
            if (articleViewer$WindowView.e || articleViewer$WindowView.f) {
                boolean G = G();
                ArrayList arrayList = this.h0;
                if (G || arrayList.size() > 1) {
                    float V1 = pm.V1((this.y0[0].s || arrayList.size() > 1) ? 1.0f : 0.0f, (this.y0[1].s || arrayList.size() > 2) ? 1.0f : 0.0f, f);
                    this.l0.Q.c(false, 1.0f - V1);
                    this.l0.T.a();
                    this.l0.setBackButtonCached(V1 > 0.5f);
                } else {
                    this.l0.T.a();
                    this.l0.setBackButtonCached(false);
                }
                this.l0.setHasForward(this.y0[0].w);
                this.l0.setIsLocal(this.y0[0].c());
                this.l0.setIsLoaded(this.y0[0].getWebView() != null && this.y0[0].getWebView().b);
            }
        }
        gv gvVar4 = this.l0;
        int actionBarColor = this.y0[0].getActionBarColor();
        ArticleViewer$WindowView articleViewer$WindowView2 = this.j0;
        gvVar4.b(0, this.e1.a(actionBarColor, articleViewer$WindowView2.e || articleViewer$WindowView2.f));
        gv gvVar5 = this.l0;
        int actionBarColor2 = this.y0[1].getActionBarColor();
        ArticleViewer$WindowView articleViewer$WindowView3 = this.j0;
        gvVar5.b(1, this.f1.a(actionBarColor2, articleViewer$WindowView3.e || articleViewer$WindowView3.f));
        this.l0.d(en2.f(f, this.y0[0].getActionBarColor(), this.y0[1].getActionBarColor()), false);
        gv gvVar6 = this.l0;
        k[] kVarArr2 = this.y0;
        gvVar6.setMenuType((translationX > 0.5f ? kVarArr2[0] : kVarArr2[1]).a);
        wx wxVar = this.O;
        if (wxVar != null) {
            wxVar.c.invalidate();
            return;
        }
        ArticleViewer$WindowView articleViewer$WindowView4 = this.j0;
        if (articleViewer$WindowView4 != null) {
            articleViewer$WindowView4.invalidate();
        }
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lv lvVar;
        z77 messageObject;
        if (i == ws7.j2) {
            if (this.y0 == null) {
                return;
            }
            int i3 = 0;
            while (true) {
                k[] kVarArr = this.y0;
                if (i3 >= kVarArr.length) {
                    return;
                }
                int childCount = kVarArr[i3].b.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.y0[i3].b.getChildAt(i4);
                    if (childAt instanceof lv) {
                        ((lv) childAt).a(true);
                    }
                }
                i3++;
            }
        } else if (i == ws7.h2 || i == ws7.i2) {
            if (this.y0 == null) {
                return;
            }
            int i5 = 0;
            while (true) {
                k[] kVarArr2 = this.y0;
                if (i5 >= kVarArr2.length) {
                    return;
                }
                int childCount2 = kVarArr2[i5].b.getChildCount();
                for (int i6 = 0; i6 < childCount2; i6++) {
                    View childAt2 = this.y0[i5].b.getChildAt(i6);
                    if (childAt2 instanceof lv) {
                        lv lvVar2 = (lv) childAt2;
                        if (lvVar2.getMessageObject() != null) {
                            lvVar2.a(true);
                        }
                    }
                }
                i5++;
            }
        } else if (i == ws7.g2) {
            Integer num = (Integer) objArr[0];
            if (this.y0 == null) {
                return;
            }
            int i7 = 0;
            while (true) {
                k[] kVarArr3 = this.y0;
                if (i7 >= kVarArr3.length) {
                    return;
                }
                int childCount3 = kVarArr3[i7].b.getChildCount();
                int i8 = 0;
                while (true) {
                    if (i8 < childCount3) {
                        View childAt3 = this.y0[i7].b.getChildAt(i8);
                        if ((childAt3 instanceof lv) && (messageObject = (lvVar = (lv) childAt3).getMessageObject()) != null && messageObject.j1() == num.intValue()) {
                            z77 z77Var = MediaController.x().y0;
                            if (z77Var != null) {
                                messageObject.b0 = z77Var.b0;
                                messageObject.i0 = z77Var.i0;
                                messageObject.j0 = z77Var.j0;
                                lvVar.b();
                            }
                        } else {
                            i8++;
                        }
                    }
                }
                i7++;
            }
        } else {
            if (i != ws7.r4 || this.y0 == null) {
                return;
            }
            int i9 = 0;
            while (true) {
                k[] kVarArr4 = this.y0;
                if (i9 >= kVarArr4.length) {
                    return;
                }
                int childCount4 = kVarArr4[i9].b.getChildCount();
                for (int i10 = 0; i10 < childCount4; i10++) {
                    View childAt4 = this.y0[i9].b.getChildAt(i10);
                    if (childAt4 instanceof zw) {
                        ((zw) childAt4).e.invalidate();
                    } else {
                        childAt4.invalidate();
                    }
                }
                i9++;
            }
        }
    }

    public final boolean e(tcd tcdVar, String str, int i) {
        S();
        this.h0.add(tcdVar);
        this.l0.h(false);
        c0(i, tcdVar, false);
        return T(str, false);
    }

    public final void f0() {
        int i;
        int size;
        if (this.y0[0].e()) {
            i = this.y0[0].getWebView() == null ? 0 : this.y0[0].getWebView().getSearchIndex();
            size = this.y0[0].getWebView() == null ? 0 : this.y0[0].getWebView().getSearchCount();
        } else {
            i = this.K;
            size = this.I.size();
        }
        this.v0.setEnabled(size > 0 && i != 0);
        this.w0.setEnabled(size > 0 && i != size + (-1));
        ImageView imageView = this.v0;
        imageView.setAlpha(imageView.isEnabled() ? 1.0f : 0.5f);
        ImageView imageView2 = this.w0;
        imageView2.setAlpha(imageView2.isEnabled() ? 1.0f : 0.5f);
        this.x0.a();
        if (size < 0) {
            this.x0.setText("");
            return;
        }
        xo xoVar = this.x0;
        if (size == 0) {
            xoVar.setText(rf6.M0(2131747703, null));
        } else if (size == 1) {
            xoVar.setText(rf6.M0(2131747359, null));
        } else {
            xoVar.setText(String.format(rf6.J0(size, "CountOfResults"), Integer.valueOf(i + 1), Integer.valueOf(size)));
        }
    }

    public final void g0(boolean z) {
        boolean z2 = false;
        this.l0.g(0, this.y0[0].getTitle(), z);
        this.l0.f(0, this.y0[0].getSubtitle());
        this.l0.e(0, this.y0[0].e() && this.y0[0].getWebView() != null && this.y0[0].getWebView().I);
        this.l0.g(1, this.y0[1].getTitle(), z);
        this.l0.f(1, this.y0[1].getSubtitle());
        gv gvVar = this.l0;
        if (this.y0[1].e() && this.y0[1].getWebView() != null && this.y0[1].getWebView().I) {
            z2 = true;
        }
        gvVar.e(1, z2);
    }

    public final void h() {
        this.O0 = false;
        fx fxVar = this.P0;
        if (fxVar != null) {
            this.j0.removeCallbacks(fxVar);
            this.P0 = null;
        }
        fx fxVar2 = this.Q0;
        if (fxVar2 != null) {
            this.j0.removeCallbacks(fxVar2);
            this.Q0 = null;
        }
    }

    public final void j(pu puVar) {
        if (this.N0 == pm.M(56.0f)) {
            if (puVar != null) {
                puVar.run();
                return;
            }
            return;
        }
        ValueAnimator duration = ValueAnimator.ofObject(new IntEvaluator(), Integer.valueOf(this.N0), Integer.valueOf(pm.M(56.0f))).setDuration(180L);
        duration.setInterpolator(new DecelerateInterpolator());
        duration.addUpdateListener(new su(this, (byte) 0));
        duration.addListener(new g0(puVar, (byte) 13));
        if (puVar != null) {
            duration.setDuration(duration.getDuration() / 2);
        }
        duration.start();
    }

    public final void k() {
        cx cxVar;
        byte b = 0;
        mx mxVar = this.y0[0].b;
        if (mxVar == null || !this.a0) {
            return;
        }
        float measuredHeight = mxVar.getMeasuredHeight() / 2.0f;
        float f = 0.0f;
        cx cxVar2 = null;
        for (int i = 0; i < mxVar.getChildCount(); i++) {
            View childAt = mxVar.getChildAt(i);
            if (childAt instanceof cx) {
                float measuredHeight2 = (childAt.getMeasuredHeight() / 2.0f) + childAt.getTop();
                if (cxVar2 == null || Math.abs(measuredHeight - measuredHeight2) < Math.abs(measuredHeight - f)) {
                    cxVar2 = (cx) childAt;
                    f = measuredHeight2;
                }
            }
        }
        boolean z = PhotoViewer.q0().f;
        if (z || ((cxVar = this.y) != null && cxVar != cxVar2 && this.x != null)) {
            VideoPlayerHolderBase videoPlayerHolderBase = this.x;
            if (videoPlayerHolderBase != null) {
                cx cxVar3 = this.y;
                long j = cxVar3.P.video_id;
                dx a = dx.a(videoPlayerHolderBase, cxVar3);
                cxVar3.c(a);
                this.H.k(j, a);
                cx cxVar4 = this.y;
                dx dxVar = cxVar4.Q;
                if (dxVar != null) {
                    Bitmap bitmap = dxVar.b;
                    if (bitmap != null) {
                        cxVar4.e.d0(bitmap);
                    }
                    this.y.e(false);
                }
                this.x.release(null);
            }
            this.x = null;
            this.y = null;
        }
        if (z || cxVar2 == null) {
            return;
        }
        int i2 = cx.c0;
        gm5 gm5Var = cxVar2.a;
        if (cxVar2.S != null && gm5Var.x == null) {
            gm5Var.x = new bx(cxVar2, b).with(cxVar2.n);
            TLRPC.Document document = cxVar2.S;
            for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                if (document.attributes.get(i3) instanceof qvb) {
                    qvb qvbVar = (qvb) document.attributes.get(i3);
                    cxVar2.h.a(qvbVar.w / qvbVar.h, 0);
                }
            }
            tcd tcdVar = cxVar2.b.I;
            Uri g = tcdVar != null ? yf4.g(((l) gm5Var).b0, tcdVar, document) : null;
            if (g != null) {
                VideoPlayerHolderBase videoPlayerHolderBase2 = gm5Var.x;
                dx dxVar2 = cxVar2.Q;
                videoPlayerHolderBase2.seekTo(dxVar2 == null ? 0L : dxVar2.a);
                gm5Var.x.preparePlayer(g, true, 1.0f);
                gm5Var.x.play();
            }
        }
        this.y = cxVar2;
    }

    public final void l(boolean z, boolean z2) {
        if (this.P == null || this.Y0 || !this.Z) {
            return;
        }
        int i = 0;
        if (this.d0 != 0 && Math.abs(this.f0 - System.currentTimeMillis()) >= 500) {
            Runnable runnable = this.e0;
            if (runnable != null) {
                runnable.run();
                this.e0 = null;
            }
            this.d0 = (byte) 0;
        }
        if (this.d0 != 0) {
            return;
        }
        wx wxVar = this.O;
        if (wxVar != null) {
            wxVar.a(false);
            return;
        }
        if (this.T.getVisibility() == 0) {
            if (this.S != null) {
                this.T.setVisibility(4);
                this.W.onCustomViewHidden();
                this.T.removeView(this.S);
                this.S = null;
            } else {
                n7g n7gVar = this.J0;
                if (n7gVar != null && n7gVar.a0) {
                    n7gVar.a0 = false;
                    n7gVar.m();
                    n7gVar.l(false);
                }
            }
            if (!z2) {
                return;
            }
        }
        if (this.T0.w()) {
            this.T0.e(false);
            return;
        }
        gv gvVar = this.l0;
        if (gvVar.a0) {
            gvVar.h(false);
            return;
        }
        if (gvVar.d0) {
            gvVar.k(false);
            return;
        }
        byte b = 1;
        if (this.K0 != 0) {
            ConnectionsManager.getInstance(this.b0).cancelRequest(this.K0, true);
            this.K0 = 0;
            Z(false);
        }
        if (this.L0 != 0) {
            ConnectionsManager.getInstance(this.b0).cancelRequest(this.L0, true);
            this.L0 = 0;
            Z(false);
        }
        S();
        if (z && !z2) {
            ArrayList arrayList = this.h0;
            if (arrayList.size() >= 2) {
                Object o = of4.o(1, arrayList);
                if (o instanceof ex) {
                    ((ex) o).a();
                }
                if (o instanceof tcd) {
                    x6g.o((tcd) o);
                }
                c0(-1, arrayList.get(arrayList.size() - 1), false);
                return;
            }
        }
        ws7.f(this.b0).n(this, ws7.g2);
        ws7.f(this.b0).n(this, ws7.h2);
        ws7.f(this.b0).n(this, ws7.i2);
        ws7.f(this.b0).n(this, ws7.j2);
        ws7.f(this.b0).n(this, ws7.r4);
        s56 s56Var = this.Z0;
        if (s56Var != null) {
            s56Var.a();
            this.Z0 = null;
        }
        this.Q = null;
        try {
            sy0 sy0Var = this.o0;
            if (sy0Var != null) {
                sy0Var.dismiss();
                this.o0 = null;
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ArticleViewer$WindowView articleViewer$WindowView = this.j0;
        Property property = View.ALPHA;
        animatorSet.playTogether(ObjectAnimator.ofFloat(articleViewer$WindowView, (Property<ArticleViewer$WindowView, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.k0, (Property<a, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.j0, (Property<ArticleViewer$WindowView, Float>) View.TRANSLATION_X, 0.0f, pm.M(56.0f)));
        this.d0 = (byte) 2;
        this.e0 = new ku(this, (byte) 6);
        animatorSet.setDuration(150L);
        animatorSet.setInterpolator(this.g0);
        animatorSet.addListener(new kv(this, b));
        this.f0 = System.currentTimeMillis();
        this.k0.setLayerType(2, null);
        animatorSet.start();
        while (true) {
            bm6 bm6Var = this.H;
            if (i >= bm6Var.m()) {
                bm6Var.b();
                return;
            }
            dx dxVar = (dx) bm6Var.n(i);
            Bitmap bitmap = dxVar.b;
            if (bitmap != null) {
                bitmap.recycle();
                dxVar.b = null;
            }
            i++;
        }
    }

    public final void p() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h0;
            if (i >= arrayList.size()) {
                arrayList.clear();
                q();
                return;
            }
            Object obj = arrayList.get(i);
            if (obj instanceof ex) {
                k kVar = this.y0[0];
                if (kVar != null && kVar.O == obj) {
                    ((ex) obj).c(kVar);
                }
                k kVar2 = this.y0[1];
                if (kVar2 != null && kVar2.O == obj) {
                    ((ex) obj).c(kVar2);
                }
                ((ex) obj).a();
            } else if (obj instanceof tcd) {
                x6g.o((tcd) obj);
            }
            i++;
        }
    }

    public final void q() {
        ArticleViewer$WindowView articleViewer$WindowView;
        ArrayList arrayList;
        if (this.P == null || (articleViewer$WindowView = this.j0) == null) {
            return;
        }
        if (this.O == null) {
            try {
                if (articleViewer$WindowView.getParent() != null) {
                    ((WindowManager) this.P.getSystemService("window")).removeViewImmediate(this.j0);
                }
                this.j0 = null;
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        int i = 0;
        while (true) {
            int size = this.R.size();
            arrayList = this.R;
            if (i >= size) {
                break;
            }
            ((h) arrayList.get(i)).a(true);
            i++;
        }
        arrayList.clear();
        try {
            this.P.getWindow().clearFlags(128);
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
        this.P = null;
        this.Q = null;
        h1 = null;
    }

    public l() {
        this.R = new ArrayList();
        this.c0 = 1;
        this.g0 = new DecelerateInterpolator(1.5f);
        this.h0 = new ArrayList();
        this.A0 = new Paint();
        this.B0 = new Paint();
        this.C0 = new Paint();
        this.E0 = new Paint();
        this.O0 = false;
        this.P0 = null;
        this.Q0 = null;
        this.W0 = new ep(new int[]{ws7.r, ws7.s});
        this.X0 = new ke[2];
        this.b1 = -1;
        ku kuVar = new ku(this, (byte) 1);
        t43 t43Var = t43.h;
        this.e1 = new tm(kuVar, 320L, t43Var);
        this.f1 = new tm(new ku(this, (byte) 4), 320L, t43Var);
        this.N = false;
        this.O = null;
    }
}
