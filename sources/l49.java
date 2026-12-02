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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class l49 extends e {
    public boolean E;
    public boolean F;
    public d49 G;
    public boolean H;
    public final h49 I;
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
    public q39 a0;
    public long b;
    public int b0;
    public li4 c;
    public int c0;
    public z49 d;
    public int d0;
    public p49 e;
    public float e0;
    public FrameLayout f;
    public boolean f0;
    public LinearGradient g0;
    public j49 h;
    public final Paint h0;
    public final RectF i0;
    public final int[] j0;
    public final int[] k0;
    public final int[] l0;
    private final Path m0;
    public float n;
    public final RectF n0;
    public Paint o0;
    public final mr9 p0;
    public final RectF q0;
    public float r;
    public boolean r0;
    public float s;
    public Boolean s0;
    public float w;
    public float x;
    public vz3 y;

    public l49(Bundle bundle) {
        super(bundle);
        this.I = new h49(this, (byte) 0);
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
        this.p0 = new mr9();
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
        za1.j0(eVar.getParentActivity(), 1, new dd(eVar.getCurrentAccount(), (Object) eVar, (byte) 14));
    }

    public static LinearGradient j0(boolean z) {
        int[] iArr = new int[9];
        float[] fArr = new float[9];
        for (int i = 0; i < 9; i++) {
            float f = i / 8.0f;
            float B = psb.B(f, 2.0f, 3.0f, f * f);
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
            gl.i3(parentActivity, false);
            gl.o3(window, false);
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
        this.X = or7.f(i).p(null, -1, z);
        this.Y = or7.e().p(null, -1, z);
        animatorSet.start();
    }

    public final void c0() {
        z49 z49Var;
        if (this.h == null || (z49Var = this.d) == null || z49Var.getWidth() == 0) {
            return;
        }
        int max = Math.max(1, (int) (this.d.a1() - ((int) this.d.H0())));
        this.d.getClass();
        int width = (int) (this.f.getWidth() - (this.d.getWidth() - gl.M(10.0f)));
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
        d49 d49Var = this.G;
        if (d49Var != null) {
            d49Var.g();
            this.G = null;
        }
        p49 p49Var = this.e;
        if (p49Var != null) {
            p49Var.l();
            this.e = null;
        }
        super.clearViews();
        z49 z49Var = this.d;
        if (z49Var != null) {
            z49Var.O0();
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

    /* JADX WARN: Code restructure failed: missing block: B:136:0x01b1, code lost:
    
        if (r13 != 1) goto L97;
     */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01c1  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        byte b;
        boolean z;
        n49 n49Var;
        ArrayList v;
        byte b2;
        boolean startsWith;
        long j;
        TLRPC.ShareTheme shareTheme;
        int i = this.currentAccount;
        i39[] i39VarArr = i39.f;
        if (i39VarArr[i] == null) {
            i39VarArr[i] = new i39(i);
        }
        i39 i39Var = i39VarArr[i];
        TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = i39Var.b;
        xd0.a(tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null);
        TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops2 = i39Var.b;
        la8 la8Var = new la8((Object) this, (Object) i39Var, (Object) (tL_shareThemeBackdrops2 != null ? tL_shareThemeBackdrops2.backdrops : null), (byte) 19);
        byte b3 = 7;
        byte b4 = 0;
        if (i39Var.d) {
            la8Var.run();
        } else {
            i39Var.e.add(la8Var);
            if (!i39Var.c) {
                i39Var.c = true;
                TLRPC.TL_messages_getShareThemeBackdrops tL_messages_getShareThemeBackdrops = new TLRPC.TL_messages_getShareThemeBackdrops();
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops3 = i39Var.b;
                tL_messages_getShareThemeBackdrops.hash = tL_shareThemeBackdrops3 != null ? tL_shareThemeBackdrops3.hash : 0;
                ConnectionsManager.getInstance(i39Var.a).sendRequestTyped(tL_messages_getShareThemeBackdrops, new hc(b4), new cn8(i39Var, b3));
            }
        }
        Activity parentActivity = getParentActivity();
        ny7 ny7Var = parentActivity instanceof LaunchActivity ? ((LaunchActivity) parentActivity).t1 : null;
        if (ny7Var != null && this.c == null) {
            li4 li4Var = new li4((Object) ny7Var, (byte) 20);
            ny7Var.b.add(li4Var);
            ny7Var.a();
            this.c = li4Var;
        }
        int i2 = this.currentAccount;
        long j2 = this.a;
        long j3 = this.b;
        fg7 s1 = fg7.s1(i2);
        String k = m00.k(new StringBuilder("https://"), s1.N2, "/");
        if (j2 != 0 || j3 == 0) {
            if (j2 == dgc.h(i2).e()) {
                b = 2;
                z = true;
            } else {
                b = 2;
                z = false;
            }
            TLRPC.User X1 = s1.X1(Long.valueOf(j2));
            String p = X1 != null ? rgc.p(X1) : null;
            if (p != null) {
                n49Var = new n49(k.concat(p), p, true, false, z, j2, z);
            } else if (z) {
                if (X1 != null && X1.phone != null && (v = pw2.r(i2).v(6)) != null) {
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
                                b2 = 1;
                                break;
                            }
                        } else {
                            b2 = 0;
                            break;
                        }
                    }
                    b2 = b;
                    if (b2 == b) {
                        ArrayList v2 = pw2.r(i2).v(7);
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
                        String str = X1.phone;
                        if (!startsWith) {
                            str = m00.i("+", str);
                        }
                        String str2 = str;
                        n49Var = new n49(m00.i(k, str2), str2, false, false, true, j2, true);
                    }
                    if (b2 != 0) {
                    }
                    startsWith = X1.phone.startsWith("+");
                    String str3 = X1.phone;
                    if (!startsWith) {
                    }
                    String str22 = str3;
                    n49Var = new n49(m00.i(k, str22), str22, false, false, true, j2, true);
                }
                TLRPC.TL_exportedContactToken tL_exportedContactToken = s1.N4;
                TLRPC.TL_exportedContactToken tL_exportedContactToken2 = (tL_exportedContactToken == null || ((long) tL_exportedContactToken.expires) <= System.currentTimeMillis() / 1000) ? null : s1.N4;
                n49Var = new n49(tL_exportedContactToken2 != null ? tL_exportedContactToken2.url : null, X1 != null ? rgc.r(X1) : "", false, true, true, j2, true);
            } else {
                n49Var = new n49(k, X1 != null ? rgc.r(X1) : "", false, false, false, j2, false);
            }
        } else {
            TLRPC.Chat M0 = s1.M0(Long.valueOf(j3));
            String K = ae2.K(M0, false);
            if (K != null) {
                n49 n49Var2 = new n49(k.concat(K), K, true, false, false, -j3, ae2.w(1, M0));
                b = 2;
                n49Var = n49Var2;
            } else {
                n49 n49Var3 = new n49(k, M0 != null ? M0.title : "", false, false, false, -j3, false);
                b = 2;
                n49Var = n49Var3;
            }
        }
        this.f = new FrameLayout(context);
        z49 z49Var = new z49(context, this.currentAccount, n49Var.a, n49Var.b, n49Var.c, new ru8(this, b));
        this.d = z49Var;
        this.f.addView(z49Var, vxe.c(-1.0f, -1));
        this.d.setImmediateOnOpen(this.E);
        this.d.setRevealOpening(true);
        if (this.H) {
            this.d.setReveal(1.0f);
            this.f.postDelayed(this.I, 680L);
        } else {
            boolean P1 = gl.P1();
            z49 z49Var2 = this.d;
            if (P1) {
                z49Var2.setReveal(1.0f);
                z49Var2.T4 = false;
            } else {
                z49Var2.setReveal(0.0f);
            }
        }
        this.fragmentView = this.f;
        p49 p49Var = this.e;
        if (p49Var != null) {
            p49Var.l();
        }
        int i5 = this.currentAccount;
        z49 z49Var3 = this.d;
        p49 p49Var2 = new p49(i5, z49Var3, n49Var);
        this.e = p49Var2;
        boolean z2 = n49Var.d;
        z49Var3.setTimerOnly(z2);
        z49Var3.setTemporaryLink(z2);
        LongSparseArray h = p49.h(i5);
        long j4 = n49Var.f;
        o49 o49Var = (o49) h.get(j4);
        if (o49Var != null) {
            shareTheme = o49Var.a;
            j = 0;
        } else {
            fg7 s12 = fg7.s1(i5);
            j = 0;
            if (j4 > 0) {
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
            z49Var3.setInstantTheme(true);
            p49Var2.a(shareTheme);
            z49Var3.setInstantTheme(false);
        }
        boolean z3 = n49Var.g;
        z49Var3.setThemeEditable(z3);
        if (z3) {
            z49Var3.setGiftsOwner(j4);
        }
        if (n49Var.e) {
            or7.f(i5).b(p49Var2, or7.k0);
            if (z2) {
                fg7 s13 = fg7.s1(i5);
                TLRPC.TL_exportedContactToken tL_exportedContactToken3 = s13.N4;
                TLRPC.TL_exportedContactToken tL_exportedContactToken4 = (tL_exportedContactToken3 == null || ((long) tL_exportedContactToken3.expires) <= System.currentTimeMillis() / 1000) ? null : s13.N4;
                p49Var2.r = tL_exportedContactToken4;
                if (tL_exportedContactToken4 == null) {
                    p49Var2.m();
                } else {
                    z49Var3.setLinkExpires(tL_exportedContactToken4.expires);
                }
            }
            p49Var2.r();
            p49Var2.g();
            p49Var2.p();
        } else {
            z49Var3.setFeeStars(j);
            p49Var2.g();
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
        m05 m05Var = new m05(getParentActivity(), this.currentAccount, getUserConfig().e(), null, null);
        if (!m05Var.j2) {
            m05Var.j2 = true;
            t3b t3bVar = m05Var.l2;
            if (t3bVar != null && (t3bVar.getParent() instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) m05Var.l2.getParent();
                int indexOfChild = viewGroup.indexOfChild(m05Var.l2);
                viewGroup.removeView(m05Var.l2);
                t3b t3bVar2 = new t3b(m05Var.getContext(), or7.Y3, 2);
                m05Var.l2 = t3bVar2;
                viewGroup.addView(t3bVar2, indexOfChild, vxe.c(-1.0f, -1));
            }
            t96 t96Var = m05Var.m2;
            if (t96Var != null) {
                String M0 = ue6.M0(2131750239, null);
                n21 n21Var = m05Var.a2;
                n21Var.setText(M0);
                n21Var.setBreakStrategy(2);
                t96Var.setVisibility(8);
            }
            m05Var.P1.O(false);
        }
        m05Var.show();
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
            rectF.set((this.f.getWidth() / 2.0f) - gl.M(20.0f), (this.f.getHeight() / 2.0f) - gl.M(20.0f), (this.f.getWidth() / 2.0f) + gl.M(20.0f), (this.f.getHeight() / 2.0f) + gl.M(20.0f));
        }
        this.d.setScanHidden(true);
        d49 d49Var = new d49(getParentActivity(), rectF, rectF2, new xm8((Object) this, (byte) 4));
        this.G = d49Var;
        d49Var.setButtonLabel(ue6.M0(2131746184, null));
        d49 d49Var2 = this.G;
        d49Var2.setOnGallery(new b49(this, d49Var2, (byte) 3));
        this.f.addView(this.G, vxe.c(-1.0f, -1));
    }

    public final void g0(float f, float f2, boolean z) {
        j49 j49Var = this.h;
        if (!z) {
            if (j49Var != null && j49Var.getVisibility() == 0) {
                this.h.setVisibility(4);
            }
            vz3 vz3Var = this.y;
            if (vz3Var == null || vz3Var.getVisibility() != 0) {
                return;
            }
            this.y.setVisibility(4);
            return;
        }
        if (j49Var == null) {
            if (getParentActivity() == null) {
                return;
            }
            j49 j49Var2 = new j49(this, getParentActivity(), this.currentAccount, new i49(this));
            this.h = j49Var2;
            j49Var2.setOutlineProvider(new k49(this, (byte) 0));
            this.h.setClipToOutline(true);
            vz3 vz3Var2 = new vz3(getParentActivity(), new li4((Object) this, (byte) 28));
            this.y = vz3Var2;
            vz3Var2.b = this.h;
            this.d.setOnPicksChanged(new h49(this, (byte) 1));
            this.y.setOutlineProvider(this.h.getOutlineProvider());
            this.y.setClipToOutline(true);
            this.f.addView(this.h, vxe.e(-1, -1, 48));
            c0();
            this.f.post(new h49(this, (byte) 2));
        }
        c0();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        int i = layoutParams.height;
        int i2 = layoutParams.leftMargin;
        int i3 = layoutParams.rightMargin;
        if (this.y.getParent() == null) {
            this.f.addView(this.y, vxe.e(-1, -1, 48));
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
        x49 x49Var = this.d.n;
        int i4 = t0 ^ (x49Var != null ? x49Var.h : 872415231);
        if (this.h.getTranslationY() != f || i4 != this.J) {
            this.h.setTranslationY(f);
            this.J = i4;
            this.h.getTabs().invalidate();
        }
        this.h.invalidateOutline();
        this.h.setAlpha(f2);
        j49 j49Var3 = this.h;
        z49 z49Var = this.d;
        x49 x49Var2 = z49Var.n;
        int i5 = x49Var2 != null ? x49Var2.b : -16777216;
        if (i5 != z49Var.c2) {
            z49Var.c2 = i5;
            z49Var.d2 = (yn2.f(0.13f, -1, z49.D0(0.75f, 1.3f, 0.16f, i5)) & 16777215) | (-1728053248);
        }
        j49Var3.setHeaderColor(z49Var.d2);
        if (this.h.getVisibility() != 0) {
            j49 j49Var4 = this.h;
            if (j49Var4.K) {
                j49Var4.K = false;
                j49Var4.e();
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
        z49 z49Var;
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || (z49Var = this.d) == null || z49Var.getCurrentLink() == null) {
            return;
        }
        if ((Build.VERSION.SDK_INT <= 28 || r11.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            this.F = true;
            parentActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
        } else {
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                Utilities.e.c(new b49(this, T0, (byte) 2));
            }
        }
    }

    public final void i0(String str) {
        z49 z49Var;
        if (getParentActivity() == null || (z49Var = this.d) == null || z49Var.getCurrentLink() == null) {
            return;
        }
        Bitmap T0 = this.d.T0();
        Uri C0 = T0 != null ? gl.C0(T0, "qr_tmp.jpg", Bitmap.CompressFormat.JPEG) : null;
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
            getParentActivity().startActivity(Intent.createChooser(intent, ue6.M0(2131748916, null)));
        } catch (ActivityNotFoundException e) {
            zd4.g(e, true);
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
        z49 z49Var = this.d;
        int[] iArr2 = this.l0;
        z49Var.getLocationOnScreen(iArr2);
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
        z49 z49Var2 = this.d;
        int i = iArr[0];
        int i2 = iArr2[0];
        int i3 = iArr[1];
        int i4 = iArr2[1];
        Paint paint = z49Var2.A1;
        paint.setColor(z49Var2.t0());
        canvas.drawRect(rectF2, paint);
        canvas.restore();
        Paint paint2 = this.o0;
        if (paint2 == null) {
            paint2 = new Paint(1);
            this.o0 = paint2;
        }
        x49 x49Var = this.d.n;
        paint2.setColor(x49Var != null ? x49Var.h : 872415231);
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.o0);
    }

    public final void l0() {
        j49 j49Var;
        if (this.r0 || (j49Var = this.h) == null) {
            return;
        }
        u39 tabs = j49Var.getTabs();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(872415231);
        gradientDrawable.setCornerRadius(gl.M(20.0f));
        float[] fArr = end.a[0];
        int ceil = (int) Math.ceil(gl.O(Math.max(0.0f, -fArr[8]) + fArr[4]));
        int i = ceil - 3;
        this.b0 = Math.max(0, i);
        this.c0 = Math.max(0, i);
        this.d0 = Math.max(0, ceil - 4);
        tabs.a = new wc8((Object) this, (Object) tabs, (byte) 18);
        tabs.b = new e49(this);
        int paddingLeft = tabs.getPaddingLeft();
        int paddingTop = tabs.getPaddingTop();
        int paddingRight = tabs.getPaddingRight();
        int paddingBottom = tabs.getPaddingBottom();
        int i2 = this.b0;
        tabs.setBackground(new InsetDrawable((Drawable) gradientDrawable, i2, this.c0, i2, this.d0));
        tabs.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        tabs.setOutlineProvider(new k49(this, (byte) 1));
        tabs.setClipToOutline(true);
        if (tabs.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tabs.getLayoutParams();
            int M = gl.M(10.0f);
            int M2 = gl.M(2.0f);
            if (marginLayoutParams.leftMargin != M || marginLayoutParams.rightMargin != M || marginLayoutParams.topMargin != M2) {
                marginLayoutParams.leftMargin = M;
                marginLayoutParams.rightMargin = M;
                marginLayoutParams.topMargin = M2;
                tabs.setLayoutParams(marginLayoutParams);
            }
        }
        q39 grid = this.h.getGrid();
        this.r0 = true;
        grid.g3 = new f49(this, grid, tabs);
        grid.f3 = new yz2(this, grid, (byte) 2);
        vz3 vz3Var = this.y;
        if (vz3Var.U != grid) {
            vz3Var.U = grid;
            grid.setVerticalScrollBarEnabled(false);
            grid.j(new tp2(vz3Var, (byte) 10));
        }
        int M3 = gl.M(44.0f);
        this.a0 = grid;
        grid.setPadding(grid.getPaddingLeft(), M3, gl.M(5.0f) + grid.getPaddingRight(), grid.getPaddingBottom());
        n0();
        grid.setClipToPadding(false);
        grid.j(new pj1(this, tabs, (byte) 9));
        tabs.bringToFront();
    }

    public final void m0() {
        if (this.X >= 0) {
            or7.f(this.Z).j(this.X);
        }
        if (this.Y >= 0) {
            or7.e().j(this.Y);
        }
        this.Y = -1;
        this.X = -1;
    }

    public final void n0() {
        z49 z49Var;
        q39 q39Var = this.a0;
        if (q39Var == null || (z49Var = this.d) == null) {
            return;
        }
        int M = gl.M(z49Var.J.isEmpty() ? 12.0f : 73.0f);
        if (q39Var.getPaddingBottom() != M) {
            q39Var.setPadding(q39Var.getPaddingLeft(), q39Var.getPaddingTop(), q39Var.getPaddingRight(), M);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        d49 d49Var = this.G;
        if (d49Var != null) {
            if (z) {
                d49Var.e();
            }
            return false;
        }
        z49 z49Var = this.d;
        if (z49Var != null) {
            float f = z49Var.l1;
            if (f > 0.5f || z49Var.g1 > 0.5f) {
                if (z) {
                    if (f > 0.5f) {
                        z49Var.m1 = 0.0f;
                    } else if (z49Var.g1 > 0.5f) {
                        z49Var.h1 = 0.0f;
                    }
                }
                return false;
            }
        }
        return super.onBackPressed(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (this.d == null || gl.P1()) {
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
        byte b = 1;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        ofFloat.addUpdateListener(new ws7(this, (byte) 28));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat);
        animatorSet.setDuration(z ? 860L : 200L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new pw((Object) this, z, (Object) runnable, (byte) 9));
        gl.d3(new b49(this, animatorSet, b));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Bundle bundle = this.arguments;
        this.a = bundle != null ? bundle.getLong("user_id") : 0L;
        Bundle bundle2 = this.arguments;
        this.b = bundle2 != null ? bundle2.getLong("chat_id") : 0L;
        Bundle bundle3 = this.arguments;
        this.E = bundle3 != null && bundle3.getBoolean("immediate") && wja.o() == 2;
        if (this.a == 0 && this.b == 0) {
            this.a = getUserConfig().e();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        m0();
        li4 li4Var = this.c;
        if (li4Var != null) {
            ny7 ny7Var = (ny7) li4Var.b;
            if (ny7Var.b.remove(li4Var)) {
                ny7Var.a();
            }
            this.c = null;
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.I);
        }
        d49 d49Var = this.G;
        if (d49Var != null) {
            d49Var.g();
            this.G = null;
        }
        p49 p49Var = this.e;
        if (p49Var != null) {
            p49Var.l();
            this.e = null;
        }
        z49 z49Var = this.d;
        if (z49Var != null) {
            z49Var.O0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        d49 d49Var = this.G;
        if (d49Var != null) {
            d49Var.g();
            d49 d49Var2 = this.G;
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                frameLayout.removeView(d49Var2);
            }
            if (this.G == d49Var2) {
                this.G = null;
            }
            z49 z49Var = this.d;
            if (z49Var != null) {
                z49Var.setScanHidden(false);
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
        alertDialog$Builder.a.U = gl.T2(ue6.M0(2131746217, null));
        alertDialog$Builder.j(ue6.M0(2131747014, null), new e49(this));
        alertDialog$Builder.g(ue6.M0(2131751729, null), null);
        int i2 = etb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, etb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        Z();
        if (getParentActivity() != null) {
            gl.i3(getParentActivity(), false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.H = true;
            z49 z49Var = this.d;
            if (z49Var != null) {
                z49Var.setReveal(1.0f);
            }
        }
        if (!z || z2 || this.f == null) {
            return;
        }
        float f = k39.S;
        long j = 0;
        if (Build.VERSION.SDK_INT >= 29 && wja.o() == 2) {
            j = Math.max(0L, Math.round(end.b[51]) - 860);
        }
        FrameLayout frameLayout = this.f;
        h49 h49Var = this.I;
        frameLayout.removeCallbacks(h49Var);
        this.f.postDelayed(h49Var, j + 680);
    }
}
