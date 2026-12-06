// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class u69 extends e {
    public boolean E;
    public boolean F;
    public m69 G;
    public boolean H;
    public final q69 I;
    public int J;
    public final Paint K;
    public float L;
    public final int[] M;
    public final int[] N;
    public LinearGradient O;
    public final Paint P;
    public final Matrix Q;
    public final Paint R;
    public final RectF S;
    public final float[] T;
    public final int[] U;
    public final int[] V;
    public LinearGradient W;
    public int X;
    public int Y;
    public int Z;
    public long a;
    public a69 a0;
    public long b;
    public int b0;
    public pm4 c;
    public int c0;
    public i79 d;
    public int d0;
    public y69 e;
    public float e0;
    public FrameLayout f;
    public boolean f0;
    public LinearGradient g0;
    public s69 h;
    public final Paint h0;
    public final RectF i0;
    public final int[] j0;
    public final int[] k0;
    public final int[] l0;
    private final Path m0;
    public float n;
    public final RectF n0;
    public Paint o0;
    public final st9 p0;
    public final RectF q0;
    public float r;
    public boolean r0;
    public float s;
    public Boolean s0;
    public float w;
    public float x;
    public v04 y;

    public u69(Bundle bundle) {
        super(bundle);
        this.I = new q69(this, (byte) 0);
        this.K = new Paint();
        this.L = Float.NaN;
        this.M = new int[2];
        this.N = new int[2];
        this.P = new Paint();
        this.Q = new Matrix();
        this.R = new Paint(1);
        this.S = new RectF();
        this.T = new float[2];
        this.U = new int[2];
        this.V = new int[2];
        this.X = -1;
        this.Y = -1;
        this.Z = -1;
        this.h0 = new Paint();
        this.i0 = new RectF();
        this.j0 = new int[2];
        this.k0 = new int[2];
        this.l0 = new int[2];
        this.m0 = new Path();
        this.n0 = new RectF();
        this.p0 = new st9();
        this.q0 = new RectF();
        this.hasOwnBackground = true;
    }

    public static void a0(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                a0(viewGroup.getChildAt(i));
            }
        }
    }

    public static void d0(e eVar) {
        rb1.j0(eVar.getParentActivity(), 1, new rd(eVar.getCurrentAccount(), (Object) eVar, (byte) 13));
    }

    public static LinearGradient j0(boolean z) {
        int[] iArr = new int[9];
        float[] fArr = new float[9];
        for (int i = 0; i < 9; i++) {
            float f = i / 8.0f;
            float B = pvb.B(f, 2.0f, 3.0f, f * f);
            if (!z) {
                B = 1.0f - B;
            }
            iArr[i] = ((int) ((B * 255.0f) + 0.5f)) << 24;
            fArr[i] = f;
        }
        return new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr, fArr, Shader.TileMode.CLAMP);
    }

    public final void Z() {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            Window window = parentActivity.getWindow();
            ul.j3(parentActivity, false);
            ul.p3(window, false);
            if (Build.VERSION.SDK_INT >= 29) {
                if (this.s0 == null) {
                    this.s0 = Boolean.valueOf(window.isNavigationBarContrastEnforced());
                }
                window.setNavigationBarContrastEnforced(false);
            }
        }
    }

    public final void b0(AnimatorSet animatorSet) {
        m0();
        boolean z = !this.E;
        int i = this.currentAccount;
        this.Z = i;
        this.X = yt7.f(i).p(null, -1, z);
        this.Y = yt7.e().p(null, -1, z);
        animatorSet.start();
    }

    public final void c0() {
        i79 i79Var;
        if (this.h == null || (i79Var = this.d) == null || i79Var.getWidth() == 0) {
            return;
        }
        int max = Math.max(1, (int) (this.d.a1() - ((int) this.d.H0())));
        this.d.getClass();
        int width = (int) (this.f.getWidth() - (this.d.getWidth() - ul.M(10.0f)));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        if (layoutParams.height == max && layoutParams.leftMargin == r2 && layoutParams.rightMargin == width) {
            return;
        }
        layoutParams.height = max;
        layoutParams.leftMargin = r2;
        layoutParams.rightMargin = width;
        this.h.setLayoutParams(layoutParams);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void clearViews() {
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.I);
        }
        m69 m69Var = this.G;
        if (m69Var != null) {
            m69Var.g();
            this.G = null;
        }
        y69 y69Var = this.e;
        if (y69Var != null) {
            y69Var.l();
            this.e = null;
        }
        super.clearViews();
        i79 i79Var = this.d;
        if (i79Var != null) {
            i79Var.O0();
            this.d = null;
        }
        this.f = null;
        this.h = null;
        this.y = null;
        this.a0 = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a createActionBar(Context context) {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x01a8, code lost:
    
        if (r3 != 1) goto L99;
     */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01b8  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        String str;
        boolean z;
        w69 w69Var;
        long j;
        ArrayList v;
        char c;
        boolean startsWith;
        w69 w69Var2;
        TLRPC.ShareTheme shareTheme;
        int i = this.currentAccount;
        s59[] s59VarArr = s59.f;
        if (s59VarArr[i] == null) {
            s59VarArr[i] = new s59(i);
        }
        s59 s59Var = s59VarArr[i];
        TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = s59Var.b;
        qe0.a(tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null);
        TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops2 = s59Var.b;
        ic8 ic8Var = new ic8((Object) this, (Object) s59Var, (Object) (tL_shareThemeBackdrops2 != null ? tL_shareThemeBackdrops2.backdrops : null), (byte) 20);
        byte b = 0;
        if (s59Var.d) {
            ic8Var.run();
        } else {
            s59Var.e.add(ic8Var);
            if (!s59Var.c) {
                s59Var.c = true;
                TLRPC.TL_messages_getShareThemeBackdrops tL_messages_getShareThemeBackdrops = new TLRPC.TL_messages_getShareThemeBackdrops();
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops3 = s59Var.b;
                tL_messages_getShareThemeBackdrops.hash = tL_shareThemeBackdrops3 != null ? tL_shareThemeBackdrops3.hash : 0;
                ConnectionsManager.getInstance(s59Var.a).sendRequestTyped(tL_messages_getShareThemeBackdrops, new sc(b), new hp8(s59Var, (byte) 8));
            }
        }
        Activity parentActivity = getParentActivity();
        s08 s08Var = parentActivity instanceof LaunchActivity ? ((LaunchActivity) parentActivity).t1 : null;
        if (s08Var != null && this.c == null) {
            pm4 pm4Var = new pm4(s08Var);
            s08Var.b.add(pm4Var);
            s08Var.a();
            this.c = pm4Var;
        }
        int i2 = this.currentAccount;
        long j2 = this.a;
        long j3 = this.b;
        qh7 s1 = qh7.s1(i2);
        String k = f10.k(new StringBuilder("https://"), s1.P2, "/");
        if (j2 != 0 || j3 == 0) {
            if (j2 == uic.h(i2).e()) {
                str = "";
                z = true;
            } else {
                str = "";
                z = false;
            }
            TLRPC.User X1 = s1.X1(Long.valueOf(j2));
            String p = X1 != null ? ijc.p(X1) : null;
            if (p != null) {
                j = 0;
                w69Var = new w69(k.concat(p), p, true, false, z, j2, z);
            } else if (z) {
                if (X1 != null && X1.phone != null && (v = nx2.r(i2).v(6)) != null) {
                    int size = v.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = v.get(i3);
                        i3++;
                        TLRPC.PrivacyRule privacyRule = (TLRPC.PrivacyRule) obj;
                        if (!(privacyRule instanceof TLRPC.TL_privacyValueAllowAll)) {
                            if (privacyRule instanceof TLRPC.TL_privacyValueDisallowAll) {
                                break;
                            }
                            if (privacyRule instanceof TLRPC.TL_privacyValueAllowContacts) {
                                c = 1;
                                break;
                            }
                        } else {
                            c = 0;
                            break;
                        }
                    }
                    c = 2;
                    if (c == 2) {
                        ArrayList v2 = nx2.r(i2).v(7);
                        if (v2 != null && !v2.isEmpty()) {
                            int size2 = v2.size();
                            int i4 = 0;
                            while (i4 < size2) {
                                Object obj2 = v2.get(i4);
                                i4++;
                                TLRPC.PrivacyRule privacyRule2 = (TLRPC.PrivacyRule) obj2;
                                if (!(privacyRule2 instanceof TLRPC.TL_privacyValueAllowAll)) {
                                    if ((privacyRule2 instanceof TLRPC.TL_privacyValueDisallowAll) || (privacyRule2 instanceof TLRPC.TL_privacyValueAllowContacts)) {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                        }
                        startsWith = X1.phone.startsWith("+");
                        String str2 = X1.phone;
                        if (!startsWith) {
                            str2 = f10.i("+", str2);
                        }
                        String str3 = str2;
                        j = 0;
                        w69Var = new w69(f10.i(k, str3), str3, false, false, true, j2, true);
                    }
                    if (c != 0) {
                    }
                    startsWith = X1.phone.startsWith("+");
                    String str22 = X1.phone;
                    if (!startsWith) {
                    }
                    String str32 = str22;
                    j = 0;
                    w69Var = new w69(f10.i(k, str32), str32, false, false, true, j2, true);
                }
                TLRPC.TL_exportedContactToken tL_exportedContactToken = s1.R4;
                TLRPC.TL_exportedContactToken tL_exportedContactToken2 = (tL_exportedContactToken == null || ((long) tL_exportedContactToken.expires) <= System.currentTimeMillis() / 1000) ? null : s1.R4;
                String str4 = tL_exportedContactToken2 != null ? tL_exportedContactToken2.url : null;
                j = 0;
                w69Var = new w69(str4, X1 != null ? ijc.r(X1) : str, false, true, true, j2, true);
            } else {
                j = 0;
                w69Var = new w69(k, X1 != null ? ijc.r(X1) : str, false, false, false, j2, false);
            }
            w69Var2 = w69Var;
        } else {
            TLRPC.Chat M0 = s1.M0(Long.valueOf(j3));
            String K = se2.K(M0, false);
            if (K != null) {
                w69Var2 = new w69(k.concat(K), K, true, false, false, -j3, se2.w(1, M0));
                j = 0;
            } else {
                String str5 = M0 != null ? M0.title : "";
                j = 0;
                w69Var2 = new w69(k, str5, false, false, false, -j3, false);
            }
        }
        this.f = new FrameLayout(context);
        i79 i79Var = new i79(context, this.currentAccount, w69Var2.a, w69Var2.b, w69Var2.c, new xu4((Object) this, (byte) 28));
        this.d = i79Var;
        this.f.addView(i79Var, n0f.c(-1.0f, -1));
        this.d.setImmediateOnOpen(this.E);
        this.d.setRevealOpening(true);
        if (this.H) {
            this.d.setReveal(1.0f);
            this.f.postDelayed(this.I, 680L);
        } else {
            boolean Q1 = ul.Q1();
            i79 i79Var2 = this.d;
            if (Q1) {
                i79Var2.setReveal(1.0f);
                i79Var2.T4 = false;
            } else {
                i79Var2.setReveal(0.0f);
            }
        }
        this.fragmentView = this.f;
        y69 y69Var = this.e;
        if (y69Var != null) {
            y69Var.l();
        }
        int i5 = this.currentAccount;
        i79 i79Var3 = this.d;
        y69 y69Var2 = new y69(i5, i79Var3, w69Var2);
        this.e = y69Var2;
        boolean z2 = w69Var2.d;
        i79Var3.setTimerOnly(z2);
        i79Var3.setTemporaryLink(z2);
        LongSparseArray h = y69.h(i5);
        long j4 = w69Var2.f;
        x69 x69Var = (x69) h.get(j4);
        if (x69Var != null) {
            shareTheme = x69Var.a;
        } else {
            qh7 s12 = qh7.s1(i5);
            if (j4 > j) {
                TLRPC.UserFull Y1 = s12.Y1(j4);
                if (Y1 != null) {
                    shareTheme = Y1.share_theme;
                    if (shareTheme == null) {
                        shareTheme = new TLRPC.TL_shareThemeDefault();
                    }
                }
                shareTheme = null;
            } else {
                TLRPC.ChatFull N0 = s12.N0(-j4);
                if (N0 != null) {
                    shareTheme = N0.share_theme;
                    if (shareTheme == null) {
                        shareTheme = new TLRPC.TL_shareThemeDefault();
                    }
                }
                shareTheme = null;
            }
        }
        if (shareTheme != null) {
            i79Var3.setInstantTheme(true);
            y69Var2.a(shareTheme);
            i79Var3.setInstantTheme(false);
        }
        boolean z3 = w69Var2.g;
        i79Var3.setThemeEditable(z3);
        if (z3) {
            i79Var3.setGiftsOwner(j4);
        }
        if (w69Var2.e) {
            yt7.f(i5).b(y69Var2, yt7.m0);
            if (z2) {
                qh7 s13 = qh7.s1(i5);
                TLRPC.TL_exportedContactToken tL_exportedContactToken3 = s13.R4;
                TLRPC.TL_exportedContactToken tL_exportedContactToken4 = (tL_exportedContactToken3 == null || ((long) tL_exportedContactToken3.expires) <= System.currentTimeMillis() / 1000) ? null : s13.R4;
                y69Var2.r = tL_exportedContactToken4;
                if (tL_exportedContactToken4 == null) {
                    y69Var2.m();
                } else {
                    i79Var3.setLinkExpires(tL_exportedContactToken4.expires);
                }
            }
            y69Var2.r();
            y69Var2.g();
            y69Var2.p();
        } else {
            i79Var3.setFeeStars(j);
            y69Var2.g();
        }
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e0() {
        if (getParentActivity() == null) {
            return;
        }
        w15 w15Var = new w15(getParentActivity(), this.currentAccount, getUserConfig().e(), null, null);
        if (!w15Var.j2) {
            w15Var.j2 = true;
            h6b h6bVar = w15Var.l2;
            if (h6bVar != null && (h6bVar.getParent() instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) w15Var.l2.getParent();
                int indexOfChild = viewGroup.indexOfChild(w15Var.l2);
                viewGroup.removeView(w15Var.l2);
                h6b h6bVar2 = new h6b(w15Var.getContext(), yt7.Y3, 2);
                w15Var.l2 = h6bVar2;
                viewGroup.addView(h6bVar2, indexOfChild, n0f.c(-1.0f, -1));
            }
            db6 db6Var = w15Var.m2;
            if (db6Var != null) {
                String M0 = fg6.M0(2131750240, null);
                f31 f31Var = w15Var.a2;
                f31Var.setText(M0);
                f31Var.setBreakStrategy(2);
                db6Var.setVisibility(8);
            }
            w15Var.P1.O(false);
        }
        w15Var.show();
    }

    public final void f0() {
        if (this.G != null || this.d == null || this.f == null || getParentActivity() == null) {
            return;
        }
        RectF rectF = new RectF();
        RectF rectF2 = new RectF();
        rectF.set(this.d.k7);
        rectF2.set(this.d.h7);
        if (rectF.isEmpty()) {
            rectF.set((this.f.getWidth() / 2.0f) - ul.M(20.0f), (this.f.getHeight() / 2.0f) - ul.M(20.0f), (this.f.getWidth() / 2.0f) + ul.M(20.0f), (this.f.getHeight() / 2.0f) + ul.M(20.0f));
        }
        this.d.setScanHidden(true);
        m69 m69Var = new m69(getParentActivity(), rectF, rectF2, new pm4(this));
        this.G = m69Var;
        m69Var.setButtonLabel(fg6.M0(2131746145, null));
        m69 m69Var2 = this.G;
        m69Var2.setOnGallery(new zy8(this, m69Var2, (byte) 13));
        this.f.addView(this.G, n0f.c(-1.0f, -1));
    }

    public final void g0(float f, float f2, boolean z) {
        s69 s69Var = this.h;
        if (!z) {
            if (s69Var != null && s69Var.getVisibility() == 0) {
                this.h.setVisibility(4);
            }
            v04 v04Var = this.y;
            if (v04Var == null || v04Var.getVisibility() != 0) {
                return;
            }
            this.y.setVisibility(4);
            return;
        }
        if (s69Var == null) {
            if (getParentActivity() == null) {
                return;
            }
            s69 s69Var2 = new s69(this, getParentActivity(), this.currentAccount, new r69(this));
            this.h = s69Var2;
            s69Var2.setOutlineProvider(new t69(this, (byte) 0));
            this.h.setClipToOutline(true);
            v04 v04Var2 = new v04(getParentActivity(), new cp8(this, (byte) 3));
            this.y = v04Var2;
            v04Var2.b = this.h;
            this.d.setOnPicksChanged(new q69(this, (byte) 1));
            this.y.setOutlineProvider(this.h.getOutlineProvider());
            this.y.setClipToOutline(true);
            this.f.addView(this.h, n0f.e(-1, -1, 48));
            c0();
            this.f.post(new q69(this, (byte) 2));
        }
        c0();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        int i = layoutParams.height;
        int i2 = layoutParams.leftMargin;
        int i3 = layoutParams.rightMargin;
        if (this.y.getParent() == null) {
            this.f.addView(this.y, n0f.e(-1, -1, 48));
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.y.getLayoutParams();
        if (layoutParams2.height != i || layoutParams2.leftMargin != i2 || layoutParams2.rightMargin != i3) {
            layoutParams2.height = i;
            layoutParams2.leftMargin = i2;
            layoutParams2.rightMargin = i3;
            this.y.setLayoutParams(layoutParams2);
        }
        this.y.setTranslationY(f);
        this.y.setAlpha(f2);
        this.y.invalidateOutline();
        this.y.invalidate();
        if (this.y.getVisibility() != 0) {
            this.y.setVisibility(0);
        }
        int t0 = this.d.t0();
        g79 g79Var = this.d.n;
        int i4 = t0 ^ (g79Var != null ? g79Var.h : 872415231);
        if (this.h.getTranslationY() != f || i4 != this.J) {
            this.h.setTranslationY(f);
            this.J = i4;
            this.h.getTabs().invalidate();
        }
        this.h.invalidateOutline();
        this.h.setAlpha(f2);
        s69 s69Var3 = this.h;
        i79 i79Var = this.d;
        g79 g79Var2 = i79Var.n;
        int i5 = g79Var2 != null ? g79Var2.b : -16777216;
        if (i5 != i79Var.c2) {
            i79Var.c2 = i5;
            i79Var.d2 = (qo2.f(0.13f, -1, i79.D0(0.75f, 1.3f, 0.16f, i5)) & 16777215) | (-1728053248);
        }
        s69Var3.setHeaderColor(i79Var.d2);
        if (this.h.getVisibility() != 0) {
            s69 s69Var4 = this.h;
            if (s69Var4.K) {
                s69Var4.K = false;
                s69Var4.e();
            }
            this.h.setVisibility(0);
        }
        if (this.r0) {
            return;
        }
        l0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return -16777216;
    }

    public final void h0() {
        i79 i79Var;
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || (i79Var = this.d) == null || i79Var.getCurrentLink() == null) {
            return;
        }
        if ((Build.VERSION.SDK_INT <= 28 || j21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            this.F = true;
            parentActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
        } else {
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                Utilities.e.b(new zy8(this, T0, (byte) 12));
            }
        }
    }

    public final void i0(String str) {
        i79 i79Var;
        if (getParentActivity() == null || (i79Var = this.d) == null || i79Var.getCurrentLink() == null) {
            return;
        }
        Bitmap T0 = this.d.T0();
        Uri C0 = T0 != null ? ul.C0(T0, "qr_tmp.jpg", Bitmap.CompressFormat.JPEG) : null;
        Intent intent = new Intent("android.intent.action.SEND");
        if (C0 != null) {
            intent.setType("image/*");
            intent.putExtra("android.intent.extra.STREAM", C0);
            intent.addFlags(1);
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.TEXT", str);
        }
        try {
            getParentActivity().startActivity(Intent.createChooser(intent, fg6.M0(2131748917, null)));
        } catch (ActivityNotFoundException e) {
            if4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final void k0(Canvas canvas, View view, float f, float f2, float f3) {
        if (this.a0 == null || this.d == null) {
            return;
        }
        float f4 = this.b0;
        RectF rectF = this.i0;
        rectF.set(f + f4, this.c0 + 0.0f, f2 - f4, f3 - this.d0);
        canvas.save();
        this.m0.rewind();
        this.m0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.clipPath(this.m0);
        int[] iArr = this.j0;
        view.getLocationOnScreen(iArr);
        i79 i79Var = this.d;
        int[] iArr2 = this.l0;
        i79Var.getLocationOnScreen(iArr2);
        float max = Math.max(0.01f, view.getScaleX());
        canvas.translate(f, 0.0f);
        float f5 = 1.0f / max;
        canvas.scale(f5, f5);
        float f6 = (rectF.left - f) * max;
        float f7 = (rectF.top - 0.0f) * max;
        float f8 = (rectF.right - f) * max;
        float f9 = (rectF.bottom - 0.0f) * max;
        RectF rectF2 = this.n0;
        rectF2.set(f6, f7, f8, f9);
        i79 i79Var2 = this.d;
        int i = iArr[0];
        int i2 = iArr2[0];
        int i3 = iArr[1];
        int i4 = iArr2[1];
        Paint paint = i79Var2.A1;
        paint.setColor(i79Var2.t0());
        canvas.drawRect(rectF2, paint);
        canvas.restore();
        Paint paint2 = this.o0;
        if (paint2 == null) {
            paint2 = new Paint(1);
            this.o0 = paint2;
        }
        g79 g79Var = this.d.n;
        paint2.setColor(g79Var != null ? g79Var.h : 872415231);
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.o0);
    }

    public final void l0() {
        s69 s69Var;
        if (this.r0 || (s69Var = this.h) == null) {
            return;
        }
        e69 tabs = s69Var.getTabs();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(872415231);
        gradientDrawable.setCornerRadius(ul.M(20.0f));
        float[] fArr = xpd.a[0];
        int ceil = (int) Math.ceil(ul.O(Math.max(0.0f, -fArr[8]) + fArr[4]));
        int i = ceil - 3;
        this.b0 = Math.max(0, i);
        this.c0 = Math.max(0, i);
        this.d0 = Math.max(0, ceil - 4);
        tabs.a = new bf8((Object) this, (Object) tabs, (byte) 17);
        tabs.b = new n69(this);
        int paddingLeft = tabs.getPaddingLeft();
        int paddingTop = tabs.getPaddingTop();
        int paddingRight = tabs.getPaddingRight();
        int paddingBottom = tabs.getPaddingBottom();
        int i2 = this.b0;
        tabs.setBackground(new InsetDrawable((Drawable) gradientDrawable, i2, this.c0, i2, this.d0));
        tabs.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        tabs.setOutlineProvider(new t69(this, (byte) 1));
        tabs.setClipToOutline(true);
        if (tabs.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tabs.getLayoutParams();
            int M = ul.M(10.0f);
            int M2 = ul.M(2.0f);
            if (marginLayoutParams.leftMargin != M || marginLayoutParams.rightMargin != M || marginLayoutParams.topMargin != M2) {
                marginLayoutParams.leftMargin = M;
                marginLayoutParams.rightMargin = M;
                marginLayoutParams.topMargin = M2;
                tabs.setLayoutParams(marginLayoutParams);
            }
        }
        a69 grid = this.h.getGrid();
        this.r0 = true;
        grid.h3 = new o69(this, grid, tabs);
        grid.g3 = new w03(this, grid, (byte) 2);
        v04 v04Var = this.y;
        if (v04Var.U != grid) {
            v04Var.U = grid;
            grid.setVerticalScrollBarEnabled(false);
            grid.j(new lq2(v04Var, (byte) 10));
        }
        int M3 = ul.M(44.0f);
        this.a0 = grid;
        grid.setPadding(grid.getPaddingLeft(), M3, ul.M(5.0f) + grid.getPaddingRight(), grid.getPaddingBottom());
        n0();
        grid.setClipToPadding(false);
        grid.j(new ik1(this, tabs, (byte) 9));
        tabs.bringToFront();
    }

    public final void m0() {
        if (this.X >= 0) {
            yt7.f(this.Z).j(this.X);
        }
        if (this.Y >= 0) {
            yt7.e().j(this.Y);
        }
        this.Y = -1;
        this.X = -1;
    }

    public final void n0() {
        i79 i79Var;
        a69 a69Var = this.a0;
        if (a69Var == null || (i79Var = this.d) == null) {
            return;
        }
        int M = ul.M(i79Var.J.isEmpty() ? 12.0f : 73.0f);
        if (a69Var.getPaddingBottom() != M) {
            a69Var.setPadding(a69Var.getPaddingLeft(), a69Var.getPaddingTop(), a69Var.getPaddingRight(), M);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        m69 m69Var = this.G;
        if (m69Var != null) {
            if (z) {
                m69Var.e();
            }
            return false;
        }
        i79 i79Var = this.d;
        if (i79Var != null) {
            float f = i79Var.l1;
            if (f > 0.5f || i79Var.g1 > 0.5f) {
                if (z) {
                    if (f > 0.5f) {
                        i79Var.m1 = 0.0f;
                    } else if (i79Var.g1 > 0.5f) {
                        i79Var.h1 = 0.0f;
                    }
                }
                return false;
            }
        }
        return super.onBackPressed(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (this.d == null || ul.Q1()) {
            return null;
        }
        this.d.setRevealOpening(z);
        float f = 1.0f;
        float f2 = 0.0f;
        this.d.setReveal(z ? 0.0f : 1.0f);
        if (!z) {
            f2 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        ofFloat.addUpdateListener(new n49(this, (byte) 2));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat);
        animatorSet.setDuration(z ? 860L : 200L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new ix((Object) this, z, (Object) runnable, (byte) 9));
        ul.e3(new zy8(this, animatorSet, (byte) 11));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Bundle bundle = this.arguments;
        this.a = bundle != null ? bundle.getLong("user_id") : 0L;
        Bundle bundle2 = this.arguments;
        this.b = bundle2 != null ? bundle2.getLong("chat_id") : 0L;
        Bundle bundle3 = this.arguments;
        this.E = bundle3 != null && bundle3.getBoolean("immediate") && fma.o() == 2;
        if (this.a == 0 && this.b == 0) {
            this.a = getUserConfig().e();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        m0();
        pm4 pm4Var = this.c;
        if (pm4Var != null) {
            s08 s08Var = (s08) pm4Var.a;
            if (s08Var.b.remove(pm4Var)) {
                s08Var.a();
            }
            this.c = null;
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.I);
        }
        m69 m69Var = this.G;
        if (m69Var != null) {
            m69Var.g();
            this.G = null;
        }
        y69 y69Var = this.e;
        if (y69Var != null) {
            y69Var.l();
            this.e = null;
        }
        i79 i79Var = this.d;
        if (i79Var != null) {
            i79Var.O0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        m69 m69Var = this.G;
        if (m69Var != null) {
            m69Var.g();
            m69 m69Var2 = this.G;
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                frameLayout.removeView(m69Var2);
            }
            if (this.G == m69Var2) {
                this.G = null;
            }
            i79 i79Var = this.d;
            if (i79Var != null) {
                i79Var.setScanHidden(false);
            }
        }
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || Build.VERSION.SDK_INT < 29 || this.s0 == null) {
            return;
        }
        parentActivity.getWindow().setNavigationBarContrastEnforced(this.s0.booleanValue());
        this.s0 = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 4) {
            boolean z = iArr.length > 0 && iArr[0] == 0;
            if (this.F && z) {
                this.F = false;
                h0();
            }
            this.F = false;
            return;
        }
        if (getParentActivity() == null || i != 34) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            f0();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = ul.U2(fg6.M0(2131746178, null));
        alertDialog$Builder.j(fg6.M0(2131746975, null), new n69(this));
        alertDialog$Builder.g(fg6.M0(2131751730, null), null);
        int i2 = svb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, svb.x0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        Z();
        if (getParentActivity() != null) {
            ul.j3(getParentActivity(), false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.H = true;
            i79 i79Var = this.d;
            if (i79Var != null) {
                i79Var.setReveal(1.0f);
            }
        }
        if (!z || z2 || this.f == null) {
            return;
        }
        float f = u59.S;
        long j = 0;
        if (Build.VERSION.SDK_INT >= 29 && fma.o() == 2) {
            j = Math.max(0L, Math.round(xpd.b[51]) - 860);
        }
        FrameLayout frameLayout = this.f;
        q69 q69Var = this.I;
        frameLayout.removeCallbacks(q69Var);
        this.f.postDelayed(q69Var, j + 680);
    }
}
