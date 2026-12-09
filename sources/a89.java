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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class a89 extends e {
    public boolean E;
    public boolean F;
    public s79 G;
    public boolean H;
    public final w79 I;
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
    public h79 a0;
    public long b;
    public int b0;
    public cv4 c;
    public int c0;
    public o89 d;
    public int d0;
    public e89 e;
    public float e0;
    public FrameLayout f;
    public boolean f0;
    public LinearGradient g0;
    public y79 h;
    public final Paint h0;
    public final RectF i0;
    public final int[] j0;
    public final int[] k0;
    public final int[] l0;
    private final Path m0;
    public float n;
    public final RectF n0;
    public Paint o0;
    public final ou9 p0;
    public final RectF q0;
    public float r;
    public boolean r0;
    public float s;
    public Boolean s0;
    public float w;
    public float x;
    public a14 y;

    public a89(Bundle bundle) {
        super(bundle);
        this.I = new w79(this, (byte) 0);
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
        this.p0 = new ou9();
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
        wb1.j0(eVar.getParentActivity(), 1, new qd(eVar.getCurrentAccount(), (Object) eVar, (byte) 13));
    }

    public static LinearGradient j0(boolean z) {
        int[] iArr = new int[9];
        float[] fArr = new float[9];
        for (int i = 0; i < 9; i++) {
            float f = i / 8.0f;
            float B = kwb.B(f, 2.0f, 3.0f, f * f);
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
            bm.k3(parentActivity, false);
            bm.q3(window, false);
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
        this.X = dv7.f(i).p(null, -1, z);
        this.Y = dv7.e().p(null, -1, z);
        animatorSet.start();
    }

    public final void c0() {
        o89 o89Var;
        if (this.h == null || (o89Var = this.d) == null || o89Var.getWidth() == 0) {
            return;
        }
        int max = Math.max(1, (int) (this.d.a1() - ((int) this.d.H0())));
        this.d.getClass();
        int width = (int) (this.f.getWidth() - (this.d.getWidth() - bm.M(10.0f)));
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
        s79 s79Var = this.G;
        if (s79Var != null) {
            s79Var.g();
            this.G = null;
        }
        e89 e89Var = this.e;
        if (e89Var != null) {
            e89Var.l();
            this.e = null;
        }
        super.clearViews();
        o89 o89Var = this.d;
        if (o89Var != null) {
            o89Var.O0();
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
        c89 c89Var;
        long j;
        ArrayList v;
        char c;
        boolean startsWith;
        c89 c89Var2;
        TLRPC.ShareTheme shareTheme;
        int i = this.currentAccount;
        z69[] z69VarArr = z69.f;
        if (z69VarArr[i] == null) {
            z69VarArr[i] = new z69(i);
        }
        z69 z69Var = z69VarArr[i];
        TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = z69Var.b;
        ve0.a(tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null);
        TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops2 = z69Var.b;
        wd8 wd8Var = new wd8((Object) this, (Object) z69Var, (Object) (tL_shareThemeBackdrops2 != null ? tL_shareThemeBackdrops2.backdrops : null), (byte) 19);
        byte b = 0;
        byte b2 = 1;
        if (z69Var.d) {
            wd8Var.run();
        } else {
            z69Var.e.add(wd8Var);
            if (!z69Var.c) {
                z69Var.c = true;
                TLRPC.TL_messages_getShareThemeBackdrops tL_messages_getShareThemeBackdrops = new TLRPC.TL_messages_getShareThemeBackdrops();
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops3 = z69Var.b;
                tL_messages_getShareThemeBackdrops.hash = tL_shareThemeBackdrops3 != null ? tL_shareThemeBackdrops3.hash : 0;
                ConnectionsManager.getInstance(z69Var.a).sendRequestTyped(tL_messages_getShareThemeBackdrops, new tc(b), new mq8(z69Var, (byte) 8));
            }
        }
        Activity parentActivity = getParentActivity();
        x18 x18Var = parentActivity instanceof LaunchActivity ? ((LaunchActivity) parentActivity).t1 : null;
        if (x18Var != null && this.c == null) {
            cv4 cv4Var = new cv4(x18Var);
            x18Var.b.add(cv4Var);
            x18Var.a();
            this.c = cv4Var;
        }
        int i2 = this.currentAccount;
        long j2 = this.a;
        long j3 = this.b;
        xi7 s1 = xi7.s1(i2);
        String k = k10.k(new StringBuilder("https://"), s1.P2, "/");
        if (j2 != 0 || j3 == 0) {
            if (j2 == njc.h(i2).e()) {
                str = "";
                z = true;
            } else {
                str = "";
                z = false;
            }
            TLRPC.User X1 = s1.X1(Long.valueOf(j2));
            String p = X1 != null ? bkc.p(X1) : null;
            if (p != null) {
                j = 0;
                c89Var = new c89(k.concat(p), p, true, false, z, j2, z);
            } else if (z) {
                if (X1 != null && X1.phone != null && (v = sx2.r(i2).v(6)) != null) {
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
                        ArrayList v2 = sx2.r(i2).v(7);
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
                            str2 = k10.i("+", str2);
                        }
                        String str3 = str2;
                        j = 0;
                        c89Var = new c89(k10.i(k, str3), str3, false, false, true, j2, true);
                    }
                    if (c != 0) {
                    }
                    startsWith = X1.phone.startsWith("+");
                    String str22 = X1.phone;
                    if (!startsWith) {
                    }
                    String str32 = str22;
                    j = 0;
                    c89Var = new c89(k10.i(k, str32), str32, false, false, true, j2, true);
                }
                TLRPC.TL_exportedContactToken tL_exportedContactToken = s1.R4;
                TLRPC.TL_exportedContactToken tL_exportedContactToken2 = (tL_exportedContactToken == null || ((long) tL_exportedContactToken.expires) <= System.currentTimeMillis() / 1000) ? null : s1.R4;
                String str4 = tL_exportedContactToken2 != null ? tL_exportedContactToken2.url : null;
                j = 0;
                c89Var = new c89(str4, X1 != null ? bkc.r(X1) : str, false, true, true, j2, true);
            } else {
                j = 0;
                c89Var = new c89(k, X1 != null ? bkc.r(X1) : str, false, false, false, j2, false);
            }
            c89Var2 = c89Var;
        } else {
            TLRPC.Chat M0 = s1.M0(Long.valueOf(j3));
            String K = we2.K(M0, false);
            if (K != null) {
                c89Var2 = new c89(k.concat(K), K, true, false, false, -j3, we2.w(1, M0));
                j = 0;
            } else {
                String str5 = M0 != null ? M0.title : "";
                j = 0;
                c89Var2 = new c89(k, str5, false, false, false, -j3, false);
            }
        }
        this.f = new FrameLayout(context);
        o89 o89Var = new o89(context, this.currentAccount, c89Var2.a, c89Var2.b, c89Var2.c, new n19(this, b2));
        this.d = o89Var;
        this.f.addView(o89Var, k1f.c(-1.0f, -1));
        this.d.setImmediateOnOpen(this.E);
        this.d.setRevealOpening(true);
        if (this.H) {
            this.d.setReveal(1.0f);
            this.f.postDelayed(this.I, 680L);
        } else {
            boolean R1 = bm.R1();
            o89 o89Var2 = this.d;
            if (R1) {
                o89Var2.setReveal(1.0f);
                o89Var2.T4 = false;
            } else {
                o89Var2.setReveal(0.0f);
            }
        }
        this.fragmentView = this.f;
        e89 e89Var = this.e;
        if (e89Var != null) {
            e89Var.l();
        }
        int i5 = this.currentAccount;
        o89 o89Var3 = this.d;
        e89 e89Var2 = new e89(i5, o89Var3, c89Var2);
        this.e = e89Var2;
        boolean z2 = c89Var2.d;
        o89Var3.setTimerOnly(z2);
        o89Var3.setTemporaryLink(z2);
        LongSparseArray h = e89.h(i5);
        long j4 = c89Var2.f;
        d89 d89Var = (d89) h.get(j4);
        if (d89Var != null) {
            shareTheme = d89Var.a;
        } else {
            xi7 s12 = xi7.s1(i5);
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
            o89Var3.setInstantTheme(true);
            e89Var2.a(shareTheme);
            o89Var3.setInstantTheme(false);
        }
        boolean z3 = c89Var2.g;
        o89Var3.setThemeEditable(z3);
        if (z3) {
            o89Var3.setGiftsOwner(j4);
        }
        if (c89Var2.e) {
            dv7.f(i5).b(e89Var2, dv7.m0);
            if (z2) {
                xi7 s13 = xi7.s1(i5);
                TLRPC.TL_exportedContactToken tL_exportedContactToken3 = s13.R4;
                TLRPC.TL_exportedContactToken tL_exportedContactToken4 = (tL_exportedContactToken3 == null || ((long) tL_exportedContactToken3.expires) <= System.currentTimeMillis() / 1000) ? null : s13.R4;
                e89Var2.r = tL_exportedContactToken4;
                if (tL_exportedContactToken4 == null) {
                    e89Var2.m();
                } else {
                    o89Var3.setLinkExpires(tL_exportedContactToken4.expires);
                }
            }
            e89Var2.r();
            e89Var2.g();
            e89Var2.p();
        } else {
            o89Var3.setFeeStars(j);
            e89Var2.g();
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
        a35 a35Var = new a35(getParentActivity(), this.currentAccount, getUserConfig().e(), null, null);
        if (!a35Var.j2) {
            a35Var.j2 = true;
            d7b d7bVar = a35Var.l2;
            if (d7bVar != null && (d7bVar.getParent() instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) a35Var.l2.getParent();
                int indexOfChild = viewGroup.indexOfChild(a35Var.l2);
                viewGroup.removeView(a35Var.l2);
                d7b d7bVar2 = new d7b(a35Var.getContext(), dv7.Y3, 2);
                a35Var.l2 = d7bVar2;
                viewGroup.addView(d7bVar2, indexOfChild, k1f.c(-1.0f, -1));
            }
            ic6 ic6Var = a35Var.m2;
            if (ic6Var != null) {
                String M0 = kh6.M0(2131750240, null);
                k31 k31Var = a35Var.a2;
                k31Var.setText(M0);
                k31Var.setBreakStrategy(2);
                ic6Var.setVisibility(8);
            }
            a35Var.P1.O(false);
        }
        a35Var.show();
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
            rectF.set((this.f.getWidth() / 2.0f) - bm.M(20.0f), (this.f.getHeight() / 2.0f) - bm.M(20.0f), (this.f.getWidth() / 2.0f) + bm.M(20.0f), (this.f.getHeight() / 2.0f) + bm.M(20.0f));
        }
        this.d.setScanHidden(true);
        s79 s79Var = new s79(getParentActivity(), rectF, rectF2, new cv4(this));
        this.G = s79Var;
        s79Var.setButtonLabel(kh6.M0(2131746136, null));
        s79 s79Var2 = this.G;
        s79Var2.setOnGallery(new rz8(this, s79Var2, (byte) 16));
        this.f.addView(this.G, k1f.c(-1.0f, -1));
    }

    public final void g0(float f, float f2, boolean z) {
        y79 y79Var = this.h;
        if (!z) {
            if (y79Var != null && y79Var.getVisibility() == 0) {
                this.h.setVisibility(4);
            }
            a14 a14Var = this.y;
            if (a14Var == null || a14Var.getVisibility() != 0) {
                return;
            }
            this.y.setVisibility(4);
            return;
        }
        if (y79Var == null) {
            if (getParentActivity() == null) {
                return;
            }
            y79 y79Var2 = new y79(this, getParentActivity(), this.currentAccount, new x79(this));
            this.h = y79Var2;
            y79Var2.setOutlineProvider(new z79(this, (byte) 0));
            this.h.setClipToOutline(true);
            a14 a14Var2 = new a14(getParentActivity(), new tm4((Object) this, (byte) 26));
            this.y = a14Var2;
            a14Var2.b = this.h;
            this.d.setOnPicksChanged(new w79(this, (byte) 1));
            this.y.setOutlineProvider(this.h.getOutlineProvider());
            this.y.setClipToOutline(true);
            this.f.addView(this.h, k1f.e(-1, -1, 48));
            c0();
            this.f.post(new w79(this, (byte) 2));
        }
        c0();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        int i = layoutParams.height;
        int i2 = layoutParams.leftMargin;
        int i3 = layoutParams.rightMargin;
        if (this.y.getParent() == null) {
            this.f.addView(this.y, k1f.e(-1, -1, 48));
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
        m89 m89Var = this.d.n;
        int i4 = t0 ^ (m89Var != null ? m89Var.h : 872415231);
        if (this.h.getTranslationY() != f || i4 != this.J) {
            this.h.setTranslationY(f);
            this.J = i4;
            this.h.getTabs().invalidate();
        }
        this.h.invalidateOutline();
        this.h.setAlpha(f2);
        y79 y79Var3 = this.h;
        o89 o89Var = this.d;
        m89 m89Var2 = o89Var.n;
        int i5 = m89Var2 != null ? m89Var2.b : -16777216;
        if (i5 != o89Var.c2) {
            o89Var.c2 = i5;
            o89Var.d2 = (vo2.f(0.13f, -1, o89.D0(0.75f, 1.3f, 0.16f, i5)) & 16777215) | (-1728053248);
        }
        y79Var3.setHeaderColor(o89Var.d2);
        if (this.h.getVisibility() != 0) {
            y79 y79Var4 = this.h;
            if (y79Var4.K) {
                y79Var4.K = false;
                y79Var4.e();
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
        o89 o89Var;
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || (o89Var = this.d) == null || o89Var.getCurrentLink() == null) {
            return;
        }
        if ((Build.VERSION.SDK_INT <= 28 || o21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            this.F = true;
            parentActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
        } else {
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                Utilities.e.b(new rz8(this, T0, (byte) 15));
            }
        }
    }

    public final void i0(String str) {
        o89 o89Var;
        if (getParentActivity() == null || (o89Var = this.d) == null || o89Var.getCurrentLink() == null) {
            return;
        }
        Bitmap T0 = this.d.T0();
        Uri C0 = T0 != null ? bm.C0(T0, "qr_tmp.jpg", Bitmap.CompressFormat.JPEG) : null;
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
            getParentActivity().startActivity(Intent.createChooser(intent, kh6.M0(2131748908, null)));
        } catch (ActivityNotFoundException e) {
            mf4.g(e, true);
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
        o89 o89Var = this.d;
        int[] iArr2 = this.l0;
        o89Var.getLocationOnScreen(iArr2);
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
        o89 o89Var2 = this.d;
        int i = iArr[0];
        int i2 = iArr2[0];
        int i3 = iArr[1];
        int i4 = iArr2[1];
        Paint paint = o89Var2.A1;
        paint.setColor(o89Var2.t0());
        canvas.drawRect(rectF2, paint);
        canvas.restore();
        Paint paint2 = this.o0;
        if (paint2 == null) {
            paint2 = new Paint(1);
            this.o0 = paint2;
        }
        m89 m89Var = this.d.n;
        paint2.setColor(m89Var != null ? m89Var.h : 872415231);
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.o0);
    }

    public final void l0() {
        y79 y79Var;
        if (this.r0 || (y79Var = this.h) == null) {
            return;
        }
        l79 tabs = y79Var.getTabs();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(872415231);
        gradientDrawable.setCornerRadius(bm.M(20.0f));
        float[] fArr = qqd.a[0];
        int ceil = (int) Math.ceil(bm.O(Math.max(0.0f, -fArr[8]) + fArr[4]));
        int i = ceil - 3;
        this.b0 = Math.max(0, i);
        this.c0 = Math.max(0, i);
        this.d0 = Math.max(0, ceil - 4);
        tabs.a = new gg8((Object) this, (Object) tabs, (byte) 17);
        tabs.b = new t79(this);
        int paddingLeft = tabs.getPaddingLeft();
        int paddingTop = tabs.getPaddingTop();
        int paddingRight = tabs.getPaddingRight();
        int paddingBottom = tabs.getPaddingBottom();
        int i2 = this.b0;
        tabs.setBackground(new InsetDrawable((Drawable) gradientDrawable, i2, this.c0, i2, this.d0));
        tabs.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        tabs.setOutlineProvider(new z79(this, (byte) 1));
        tabs.setClipToOutline(true);
        if (tabs.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tabs.getLayoutParams();
            int M = bm.M(10.0f);
            int M2 = bm.M(2.0f);
            if (marginLayoutParams.leftMargin != M || marginLayoutParams.rightMargin != M || marginLayoutParams.topMargin != M2) {
                marginLayoutParams.leftMargin = M;
                marginLayoutParams.rightMargin = M;
                marginLayoutParams.topMargin = M2;
                tabs.setLayoutParams(marginLayoutParams);
            }
        }
        h79 grid = this.h.getGrid();
        this.r0 = true;
        grid.h3 = new u79(this, grid, tabs);
        grid.g3 = new b13(this, grid, (byte) 2);
        a14 a14Var = this.y;
        if (a14Var.U != grid) {
            a14Var.U = grid;
            grid.setVerticalScrollBarEnabled(false);
            grid.j(new qq2(a14Var, (byte) 10));
        }
        int M3 = bm.M(44.0f);
        this.a0 = grid;
        grid.setPadding(grid.getPaddingLeft(), M3, bm.M(5.0f) + grid.getPaddingRight(), grid.getPaddingBottom());
        n0();
        grid.setClipToPadding(false);
        grid.j(new ok1(this, tabs, (byte) 9));
        tabs.bringToFront();
    }

    public final void m0() {
        if (this.X >= 0) {
            dv7.f(this.Z).j(this.X);
        }
        if (this.Y >= 0) {
            dv7.e().j(this.Y);
        }
        this.Y = -1;
        this.X = -1;
    }

    public final void n0() {
        o89 o89Var;
        h79 h79Var = this.a0;
        if (h79Var == null || (o89Var = this.d) == null) {
            return;
        }
        int M = bm.M(o89Var.J.isEmpty() ? 12.0f : 73.0f);
        if (h79Var.getPaddingBottom() != M) {
            h79Var.setPadding(h79Var.getPaddingLeft(), h79Var.getPaddingTop(), h79Var.getPaddingRight(), M);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        s79 s79Var = this.G;
        if (s79Var != null) {
            if (z) {
                s79Var.e();
            }
            return false;
        }
        o89 o89Var = this.d;
        if (o89Var != null) {
            float f = o89Var.l1;
            if (f > 0.5f || o89Var.g1 > 0.5f) {
                if (z) {
                    if (f > 0.5f) {
                        o89Var.m1 = 0.0f;
                    } else if (o89Var.g1 > 0.5f) {
                        o89Var.h1 = 0.0f;
                    }
                }
                return false;
            }
        }
        return super.onBackPressed(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (this.d == null || bm.R1()) {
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
        ofFloat.addUpdateListener(new f09(this, (byte) 6));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat);
        animatorSet.setDuration(z ? 860L : 200L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new nx((Object) this, z, (Object) runnable, (byte) 9));
        bm.f3(new rz8(this, animatorSet, (byte) 14));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Bundle bundle = this.arguments;
        this.a = bundle != null ? bundle.getLong("user_id") : 0L;
        Bundle bundle2 = this.arguments;
        this.b = bundle2 != null ? bundle2.getLong("chat_id") : 0L;
        Bundle bundle3 = this.arguments;
        this.E = bundle3 != null && bundle3.getBoolean("immediate") && bna.o() == 2;
        if (this.a == 0 && this.b == 0) {
            this.a = getUserConfig().e();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        m0();
        cv4 cv4Var = this.c;
        if (cv4Var != null) {
            x18 x18Var = (x18) cv4Var.a;
            if (x18Var.b.remove(cv4Var)) {
                x18Var.a();
            }
            this.c = null;
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.I);
        }
        s79 s79Var = this.G;
        if (s79Var != null) {
            s79Var.g();
            this.G = null;
        }
        e89 e89Var = this.e;
        if (e89Var != null) {
            e89Var.l();
            this.e = null;
        }
        o89 o89Var = this.d;
        if (o89Var != null) {
            o89Var.O0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        s79 s79Var = this.G;
        if (s79Var != null) {
            s79Var.g();
            s79 s79Var2 = this.G;
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                frameLayout.removeView(s79Var2);
            }
            if (this.G == s79Var2) {
                this.G = null;
            }
            o89 o89Var = this.d;
            if (o89Var != null) {
                o89Var.setScanHidden(false);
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
        alertDialog$Builder.a.U = bm.V2(kh6.M0(2131746169, null));
        alertDialog$Builder.j(kh6.M0(2131746966, null), new t79(this));
        alertDialog$Builder.g(kh6.M0(2131751730, null), null);
        int i2 = nwb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, nwb.x0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        Z();
        if (getParentActivity() != null) {
            bm.k3(getParentActivity(), false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.H = true;
            o89 o89Var = this.d;
            if (o89Var != null) {
                o89Var.setReveal(1.0f);
            }
        }
        if (!z || z2 || this.f == null) {
            return;
        }
        float f = b79.S;
        long j = 0;
        if (Build.VERSION.SDK_INT >= 29 && bna.o() == 2) {
            j = Math.max(0L, Math.round(qqd.b[51]) - 860);
        }
        FrameLayout frameLayout = this.f;
        w79 w79Var = this.I;
        frameLayout.removeCallbacks(w79Var);
        this.f.postDelayed(w79Var, j + 680);
    }
}
