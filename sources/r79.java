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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class r79 extends e {
    public boolean E;
    public boolean F;
    public i79 G;
    public boolean H;
    public final m79 I;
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
    public x69 a0;
    public long b;
    public int b0;
    public av4 c;
    public int c0;
    public f89 d;
    public int d0;
    public v79 e;
    public float e0;
    public FrameLayout f;
    public boolean f0;
    public LinearGradient g0;
    public o79 h;
    public final Paint h0;
    public final RectF i0;
    public final int[] j0;
    public final int[] k0;
    public final int[] l0;
    private final Path m0;
    public float n;
    public final RectF n0;
    public Paint o0;
    public final fu9 p0;
    public final RectF q0;
    public float r;
    public boolean r0;
    public float s;
    public Boolean s0;
    public float w;
    public float x;
    public y04 y;

    public r79(Bundle bundle) {
        super(bundle);
        this.I = new m79(this, (byte) 0);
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
        this.p0 = new fu9();
        this.q0 = new RectF();
        this.hasOwnBackground = true;
    }

    public static void b0(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                b0(viewGroup.getChildAt(i));
            }
        }
    }

    public static void e0(e eVar) {
        wb1.k0(eVar.getParentActivity(), 1, new pd(eVar.getCurrentAccount(), (Object) eVar, (byte) 13));
    }

    public static LinearGradient k0(boolean z) {
        int[] iArr = new int[9];
        float[] fArr = new float[9];
        for (int i = 0; i < 9; i++) {
            float f = i / 8.0f;
            float B = gwb.B(f, 2.0f, 3.0f, f * f);
            if (!z) {
                B = 1.0f - B;
            }
            iArr[i] = ((int) ((B * 255.0f) + 0.5f)) << 24;
            fArr[i] = f;
        }
        return new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr, fArr, Shader.TileMode.CLAMP);
    }

    public final void a0() {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            Window window = parentActivity.getWindow();
            am.k3(parentActivity, false);
            am.q3(window, false);
            if (Build.VERSION.SDK_INT >= 29) {
                if (this.s0 == null) {
                    this.s0 = Boolean.valueOf(window.isNavigationBarContrastEnforced());
                }
                window.setNavigationBarContrastEnforced(false);
            }
        }
    }

    public final void c0(AnimatorSet animatorSet) {
        n0();
        boolean z = !this.E;
        int i = this.currentAccount;
        this.Z = i;
        this.X = ru7.f(i).p(null, -1, z);
        this.Y = ru7.e().p(null, -1, z);
        animatorSet.start();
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
        i79 i79Var = this.G;
        if (i79Var != null) {
            i79Var.g();
            this.G = null;
        }
        v79 v79Var = this.e;
        if (v79Var != null) {
            v79Var.l();
            this.e = null;
        }
        super.clearViews();
        f89 f89Var = this.d;
        if (f89Var != null) {
            f89Var.O0();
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
        t79 t79Var;
        long j;
        ArrayList v;
        char c;
        boolean startsWith;
        t79 t79Var2;
        TLRPC.ShareTheme shareTheme;
        int i = this.currentAccount;
        p69[] p69VarArr = p69.f;
        if (p69VarArr[i] == null) {
            p69VarArr[i] = new p69(i);
        }
        p69 p69Var = p69VarArr[i];
        TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = p69Var.b;
        ve0.a(tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null);
        TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops2 = p69Var.b;
        p98 p98Var = new p98((Object) this, (Object) p69Var, (Object) (tL_shareThemeBackdrops2 != null ? tL_shareThemeBackdrops2.backdrops : null), (byte) 21);
        byte b = 0;
        if (p69Var.d) {
            p98Var.run();
        } else {
            p69Var.e.add(p98Var);
            if (!p69Var.c) {
                p69Var.c = true;
                TLRPC.TL_messages_getShareThemeBackdrops tL_messages_getShareThemeBackdrops = new TLRPC.TL_messages_getShareThemeBackdrops();
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops3 = p69Var.b;
                tL_messages_getShareThemeBackdrops.hash = tL_shareThemeBackdrops3 != null ? tL_shareThemeBackdrops3.hash : 0;
                ConnectionsManager.getInstance(p69Var.a).sendRequestTyped(tL_messages_getShareThemeBackdrops, new sc(b), new cq8(p69Var, (byte) 8));
            }
        }
        Activity parentActivity = getParentActivity();
        m18 m18Var = parentActivity instanceof LaunchActivity ? ((LaunchActivity) parentActivity).u1 : null;
        if (m18Var != null && this.c == null) {
            av4 av4Var = new av4(m18Var);
            m18Var.b.add(av4Var);
            m18Var.a();
            this.c = av4Var;
        }
        int i2 = this.currentAccount;
        long j2 = this.a;
        long j3 = this.b;
        li7 s1 = li7.s1(i2);
        String k = j10.k(new StringBuilder("https://"), s1.P2, "/");
        if (j2 != 0 || j3 == 0) {
            if (j2 == djc.h(i2).e()) {
                str = "";
                z = true;
            } else {
                str = "";
                z = false;
            }
            TLRPC.User X1 = s1.X1(Long.valueOf(j2));
            String p = X1 != null ? rjc.p(X1) : null;
            if (p != null) {
                j = 0;
                t79Var = new t79(k.concat(p), p, true, false, z, j2, z);
            } else if (z) {
                if (X1 != null && X1.phone != null && (v = px2.r(i2).v(6)) != null) {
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
                        ArrayList v2 = px2.r(i2).v(7);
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
                            str2 = j10.i("+", str2);
                        }
                        String str3 = str2;
                        j = 0;
                        t79Var = new t79(j10.i(k, str3), str3, false, false, true, j2, true);
                    }
                    if (c != 0) {
                    }
                    startsWith = X1.phone.startsWith("+");
                    String str22 = X1.phone;
                    if (!startsWith) {
                    }
                    String str32 = str22;
                    j = 0;
                    t79Var = new t79(j10.i(k, str32), str32, false, false, true, j2, true);
                }
                TLRPC.TL_exportedContactToken tL_exportedContactToken = s1.R4;
                TLRPC.TL_exportedContactToken tL_exportedContactToken2 = (tL_exportedContactToken == null || ((long) tL_exportedContactToken.expires) <= System.currentTimeMillis() / 1000) ? null : s1.R4;
                String str4 = tL_exportedContactToken2 != null ? tL_exportedContactToken2.url : null;
                j = 0;
                t79Var = new t79(str4, X1 != null ? rjc.r(X1) : str, false, true, true, j2, true);
            } else {
                j = 0;
                t79Var = new t79(k, X1 != null ? rjc.r(X1) : str, false, false, false, j2, false);
            }
            t79Var2 = t79Var;
        } else {
            TLRPC.Chat M0 = s1.M0(Long.valueOf(j3));
            String K = ve2.K(M0, false);
            if (K != null) {
                t79Var2 = new t79(k.concat(K), K, true, false, false, -j3, ve2.w(1, M0));
                j = 0;
            } else {
                String str5 = M0 != null ? M0.title : "";
                j = 0;
                t79Var2 = new t79(k, str5, false, false, false, -j3, false);
            }
        }
        this.f = new FrameLayout(context);
        f89 f89Var = new f89(context, this.currentAccount, t79Var2.a, t79Var2.b, t79Var2.c, new fu8(this, (byte) 3));
        this.d = f89Var;
        this.f.addView(f89Var, b1f.c(-1.0f, -1));
        this.d.setImmediateOnOpen(this.E);
        this.d.setRevealOpening(true);
        if (this.H) {
            this.d.setReveal(1.0f);
            this.f.postDelayed(this.I, 680L);
        } else {
            boolean R1 = am.R1();
            f89 f89Var2 = this.d;
            if (R1) {
                f89Var2.setReveal(1.0f);
                f89Var2.T4 = false;
            } else {
                f89Var2.setReveal(0.0f);
            }
        }
        this.fragmentView = this.f;
        v79 v79Var = this.e;
        if (v79Var != null) {
            v79Var.l();
        }
        int i5 = this.currentAccount;
        f89 f89Var3 = this.d;
        v79 v79Var2 = new v79(i5, f89Var3, t79Var2);
        this.e = v79Var2;
        boolean z2 = t79Var2.d;
        f89Var3.setTimerOnly(z2);
        f89Var3.setTemporaryLink(z2);
        LongSparseArray h = v79.h(i5);
        long j4 = t79Var2.f;
        u79 u79Var = (u79) h.get(j4);
        if (u79Var != null) {
            shareTheme = u79Var.a;
        } else {
            li7 s12 = li7.s1(i5);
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
            f89Var3.setInstantTheme(true);
            v79Var2.a(shareTheme);
            f89Var3.setInstantTheme(false);
        }
        boolean z3 = t79Var2.g;
        f89Var3.setThemeEditable(z3);
        if (z3) {
            f89Var3.setGiftsOwner(j4);
        }
        if (t79Var2.e) {
            ru7.f(i5).b(v79Var2, ru7.m0);
            if (z2) {
                li7 s13 = li7.s1(i5);
                TLRPC.TL_exportedContactToken tL_exportedContactToken3 = s13.R4;
                TLRPC.TL_exportedContactToken tL_exportedContactToken4 = (tL_exportedContactToken3 == null || ((long) tL_exportedContactToken3.expires) <= System.currentTimeMillis() / 1000) ? null : s13.R4;
                v79Var2.r = tL_exportedContactToken4;
                if (tL_exportedContactToken4 == null) {
                    v79Var2.m();
                } else {
                    f89Var3.setLinkExpires(tL_exportedContactToken4.expires);
                }
            }
            v79Var2.r();
            v79Var2.g();
            v79Var2.p();
        } else {
            f89Var3.setFeeStars(j);
            v79Var2.g();
        }
        return this.f;
    }

    public final void d0() {
        f89 f89Var;
        if (this.h == null || (f89Var = this.d) == null || f89Var.getWidth() == 0) {
            return;
        }
        int max = Math.max(1, (int) (this.d.a1() - ((int) this.d.H0())));
        this.d.getClass();
        int width = (int) (this.f.getWidth() - (this.d.getWidth() - am.M(10.0f)));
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
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void f0() {
        if (getParentActivity() == null) {
            return;
        }
        a35 a35Var = new a35(getParentActivity(), this.currentAccount, getUserConfig().e(), null, null);
        if (!a35Var.j2) {
            a35Var.j2 = true;
            z6b z6bVar = a35Var.m2;
            if (z6bVar != null && (z6bVar.getParent() instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) a35Var.m2.getParent();
                int indexOfChild = viewGroup.indexOfChild(a35Var.m2);
                viewGroup.removeView(a35Var.m2);
                z6b z6bVar2 = new z6b(a35Var.getContext(), ru7.Y3, 2);
                a35Var.m2 = z6bVar2;
                viewGroup.addView(z6bVar2, indexOfChild, b1f.c(-1.0f, -1));
            }
            hc6 hc6Var = a35Var.n2;
            if (hc6Var != null) {
                String M0 = jh6.M0(2131750241, null);
                k31 k31Var = a35Var.a2;
                k31Var.setText(M0);
                k31Var.setBreakStrategy(2);
                hc6Var.setVisibility(8);
            }
            a35Var.P1.O(false);
        }
        a35Var.show();
    }

    public final void g0() {
        if (this.G != null || this.d == null || this.f == null || getParentActivity() == null) {
            return;
        }
        RectF rectF = new RectF();
        RectF rectF2 = new RectF();
        rectF.set(this.d.k7);
        rectF2.set(this.d.h7);
        if (rectF.isEmpty()) {
            rectF.set((this.f.getWidth() / 2.0f) - am.M(20.0f), (this.f.getHeight() / 2.0f) - am.M(20.0f), (this.f.getWidth() / 2.0f) + am.M(20.0f), (this.f.getHeight() / 2.0f) + am.M(20.0f));
        }
        this.d.setScanHidden(true);
        i79 i79Var = new i79(getParentActivity(), rectF, rectF2, new av4(this));
        this.G = i79Var;
        i79Var.setButtonLabel(jh6.M0(2131746128, null));
        i79 i79Var2 = this.G;
        i79Var2.setOnGallery(new iz8(this, i79Var2, (byte) 16));
        this.f.addView(this.G, b1f.c(-1.0f, -1));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return -16777216;
    }

    public final void h0(float f, float f2, boolean z) {
        o79 o79Var = this.h;
        if (!z) {
            if (o79Var != null && o79Var.getVisibility() == 0) {
                this.h.setVisibility(4);
            }
            y04 y04Var = this.y;
            if (y04Var == null || y04Var.getVisibility() != 0) {
                return;
            }
            this.y.setVisibility(4);
            return;
        }
        byte b = 0;
        if (o79Var == null) {
            if (getParentActivity() == null) {
                return;
            }
            o79 o79Var2 = new o79(this, getParentActivity(), this.currentAccount, new n79(this));
            this.h = o79Var2;
            o79Var2.setOutlineProvider(new p79(this, (byte) 0));
            this.h.setClipToOutline(true);
            y04 y04Var2 = new y04(getParentActivity(), new q79(this, b));
            this.y = y04Var2;
            y04Var2.b = this.h;
            this.d.setOnPicksChanged(new m79(this, (byte) 1));
            this.y.setOutlineProvider(this.h.getOutlineProvider());
            this.y.setClipToOutline(true);
            this.f.addView(this.h, b1f.e(-1, -1, 48));
            d0();
            this.f.post(new m79(this, (byte) 2));
        }
        d0();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        int i = layoutParams.height;
        int i2 = layoutParams.leftMargin;
        int i3 = layoutParams.rightMargin;
        if (this.y.getParent() == null) {
            this.f.addView(this.y, b1f.e(-1, -1, 48));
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
        d89 d89Var = this.d.n;
        int i4 = t0 ^ (d89Var != null ? d89Var.h : 872415231);
        if (this.h.getTranslationY() != f || i4 != this.J) {
            this.h.setTranslationY(f);
            this.J = i4;
            this.h.getTabs().invalidate();
        }
        this.h.invalidateOutline();
        this.h.setAlpha(f2);
        o79 o79Var3 = this.h;
        f89 f89Var = this.d;
        d89 d89Var2 = f89Var.n;
        int i5 = d89Var2 != null ? d89Var2.b : -16777216;
        if (i5 != f89Var.c2) {
            f89Var.c2 = i5;
            f89Var.d2 = (vo2.f(0.13f, -1, f89.D0(0.75f, 1.3f, 0.16f, i5)) & 16777215) | (-1728053248);
        }
        o79Var3.setHeaderColor(f89Var.d2);
        if (this.h.getVisibility() != 0) {
            o79 o79Var4 = this.h;
            if (o79Var4.K) {
                o79Var4.K = false;
                o79Var4.e();
            }
            this.h.setVisibility(0);
        }
        if (this.r0) {
            return;
        }
        m0();
    }

    public final void i0() {
        f89 f89Var;
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || (f89Var = this.d) == null || f89Var.getCurrentLink() == null) {
            return;
        }
        if ((Build.VERSION.SDK_INT <= 28 || o21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            this.F = true;
            parentActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
        } else {
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                Utilities.e.b(new iz8(this, T0, (byte) 15));
            }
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

    public final void j0(String str) {
        f89 f89Var;
        if (getParentActivity() == null || (f89Var = this.d) == null || f89Var.getCurrentLink() == null) {
            return;
        }
        Bitmap T0 = this.d.T0();
        Uri C0 = T0 != null ? am.C0(T0, "qr_tmp.jpg", Bitmap.CompressFormat.JPEG) : null;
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
            getParentActivity().startActivity(Intent.createChooser(intent, jh6.M0(2131748900, null)));
        } catch (ActivityNotFoundException e) {
            lf4.g(e, true);
        }
    }

    public final void l0(Canvas canvas, View view, float f, float f2, float f3) {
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
        f89 f89Var = this.d;
        int[] iArr2 = this.l0;
        f89Var.getLocationOnScreen(iArr2);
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
        f89 f89Var2 = this.d;
        int i = iArr[0];
        int i2 = iArr2[0];
        int i3 = iArr[1];
        int i4 = iArr2[1];
        Paint paint = f89Var2.A1;
        paint.setColor(f89Var2.t0());
        canvas.drawRect(rectF2, paint);
        canvas.restore();
        Paint paint2 = this.o0;
        if (paint2 == null) {
            paint2 = new Paint(1);
            this.o0 = paint2;
        }
        d89 d89Var = this.d.n;
        paint2.setColor(d89Var != null ? d89Var.h : 872415231);
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.o0);
    }

    public final void m0() {
        o79 o79Var;
        if (this.r0 || (o79Var = this.h) == null) {
            return;
        }
        b79 tabs = o79Var.getTabs();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(872415231);
        gradientDrawable.setCornerRadius(am.M(20.0f));
        float[] fArr = jqd.a[0];
        int ceil = (int) Math.ceil(am.O(Math.max(0.0f, -fArr[8]) + fArr[4]));
        int i = ceil - 3;
        this.b0 = Math.max(0, i);
        this.c0 = Math.max(0, i);
        this.d0 = Math.max(0, ceil - 4);
        tabs.a = new ld8((Object) this, (Object) tabs, (byte) 18);
        tabs.b = new j79(this);
        int paddingLeft = tabs.getPaddingLeft();
        int paddingTop = tabs.getPaddingTop();
        int paddingRight = tabs.getPaddingRight();
        int paddingBottom = tabs.getPaddingBottom();
        int i2 = this.b0;
        tabs.setBackground(new InsetDrawable((Drawable) gradientDrawable, i2, this.c0, i2, this.d0));
        tabs.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        tabs.setOutlineProvider(new p79(this, (byte) 1));
        tabs.setClipToOutline(true);
        if (tabs.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tabs.getLayoutParams();
            int M = am.M(10.0f);
            int M2 = am.M(2.0f);
            if (marginLayoutParams.leftMargin != M || marginLayoutParams.rightMargin != M || marginLayoutParams.topMargin != M2) {
                marginLayoutParams.leftMargin = M;
                marginLayoutParams.rightMargin = M;
                marginLayoutParams.topMargin = M2;
                tabs.setLayoutParams(marginLayoutParams);
            }
        }
        x69 grid = this.h.getGrid();
        this.r0 = true;
        grid.h3 = new k79(this, grid, tabs);
        grid.g3 = new y03(this, grid, (byte) 2);
        y04 y04Var = this.y;
        if (y04Var.U != grid) {
            y04Var.U = grid;
            grid.setVerticalScrollBarEnabled(false);
            grid.j(new pq2(y04Var, (byte) 10));
        }
        int M3 = am.M(44.0f);
        this.a0 = grid;
        grid.setPadding(grid.getPaddingLeft(), M3, am.M(5.0f) + grid.getPaddingRight(), grid.getPaddingBottom());
        o0();
        grid.setClipToPadding(false);
        grid.j(new lk1(this, tabs, (byte) 9));
        tabs.bringToFront();
    }

    public final void n0() {
        if (this.X >= 0) {
            ru7.f(this.Z).j(this.X);
        }
        if (this.Y >= 0) {
            ru7.e().j(this.Y);
        }
        this.Y = -1;
        this.X = -1;
    }

    public final void o0() {
        f89 f89Var;
        x69 x69Var = this.a0;
        if (x69Var == null || (f89Var = this.d) == null) {
            return;
        }
        int M = am.M(f89Var.J.isEmpty() ? 12.0f : 73.0f);
        if (x69Var.getPaddingBottom() != M) {
            x69Var.setPadding(x69Var.getPaddingLeft(), x69Var.getPaddingTop(), x69Var.getPaddingRight(), M);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        i79 i79Var = this.G;
        if (i79Var != null) {
            if (z) {
                i79Var.e();
            }
            return false;
        }
        f89 f89Var = this.d;
        if (f89Var != null) {
            float f = f89Var.l1;
            if (f > 0.5f || f89Var.g1 > 0.5f) {
                if (z) {
                    if (f > 0.5f) {
                        f89Var.m1 = 0.0f;
                    } else if (f89Var.g1 > 0.5f) {
                        f89Var.h1 = 0.0f;
                    }
                }
                return false;
            }
        }
        return super.onBackPressed(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (this.d == null || am.R1()) {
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
        ofFloat.addUpdateListener(new e39(this, (byte) 4));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat);
        animatorSet.setDuration(z ? 860L : 200L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new mx((Object) this, z, (Object) runnable, (byte) 9));
        am.f3(new iz8(this, animatorSet, (byte) 14));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Bundle bundle = this.arguments;
        this.a = bundle != null ? bundle.getLong("user_id") : 0L;
        Bundle bundle2 = this.arguments;
        this.b = bundle2 != null ? bundle2.getLong("chat_id") : 0L;
        Bundle bundle3 = this.arguments;
        this.E = bundle3 != null && bundle3.getBoolean("immediate") && uma.o() == 2;
        if (this.a == 0 && this.b == 0) {
            this.a = getUserConfig().e();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        n0();
        av4 av4Var = this.c;
        if (av4Var != null) {
            m18 m18Var = (m18) av4Var.a;
            if (m18Var.b.remove(av4Var)) {
                m18Var.a();
            }
            this.c = null;
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.I);
        }
        i79 i79Var = this.G;
        if (i79Var != null) {
            i79Var.g();
            this.G = null;
        }
        v79 v79Var = this.e;
        if (v79Var != null) {
            v79Var.l();
            this.e = null;
        }
        f89 f89Var = this.d;
        if (f89Var != null) {
            f89Var.O0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        i79 i79Var = this.G;
        if (i79Var != null) {
            i79Var.g();
            i79 i79Var2 = this.G;
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                frameLayout.removeView(i79Var2);
            }
            if (this.G == i79Var2) {
                this.G = null;
            }
            f89 f89Var = this.d;
            if (f89Var != null) {
                f89Var.setScanHidden(false);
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
                i0();
            }
            this.F = false;
            return;
        }
        if (getParentActivity() == null || i != 34) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            g0();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = am.V2(jh6.M0(2131746161, null));
        alertDialog$Builder.j(jh6.M0(2131746958, null), new j79(this));
        alertDialog$Builder.g(jh6.M0(2131751731, null), null);
        int i2 = jwb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, jwb.x0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        a0();
        if (getParentActivity() != null) {
            am.k3(getParentActivity(), false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.H = true;
            f89 f89Var = this.d;
            if (f89Var != null) {
                f89Var.setReveal(1.0f);
            }
        }
        if (!z || z2 || this.f == null) {
            return;
        }
        float f = r69.S;
        long j = 0;
        if (Build.VERSION.SDK_INT >= 29 && uma.o() == 2) {
            j = Math.max(0L, Math.round(jqd.b[51]) - 860);
        }
        FrameLayout frameLayout = this.f;
        m79 m79Var = this.I;
        frameLayout.removeCallbacks(m79Var);
        this.f.postDelayed(m79Var, j + 680);
    }
}
