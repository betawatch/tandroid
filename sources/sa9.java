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
import org.telegram.tlgen.TLMethod_messages_getShareThemeBackdrops;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class sa9 extends e {
    public boolean E;
    public boolean F;
    public ka9 G;
    public boolean H;
    public final oa9 I;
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
    public z99 a0;
    public long b;
    public int b0;
    public zd3 c;
    public int c0;
    public hb9 d;
    public int d0;
    public wa9 e;
    public float e0;
    public FrameLayout f;
    public boolean f0;
    public LinearGradient g0;
    public qa9 h;
    public final Paint h0;
    public final RectF i0;
    public final int[] j0;
    public final int[] k0;
    public final int[] l0;
    private final Path m0;
    public float n;
    public final RectF n0;
    public Paint o0;
    public final mx9 p0;
    public final RectF q0;
    public float r;
    public boolean r0;
    public float s;
    public Boolean s0;
    public float w;
    public float x;
    public n14 y;

    public sa9(Bundle bundle) {
        super(bundle);
        this.I = new oa9(this, (byte) 0);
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
        this.p0 = new mx9();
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
        wb1.j0(eVar.getParentActivity(), 1, new qd(eVar.getCurrentAccount(), (Object) eVar, (byte) 12));
    }

    public static LinearGradient j0(boolean z) {
        int[] iArr = new int[9];
        float[] fArr = new float[9];
        for (int i = 0; i < 9; i++) {
            float f = i / 8.0f;
            float B = m0c.B(f, 2.0f, 3.0f, f * f);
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
            bm.l3(parentActivity, false);
            bm.r3(window, false);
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
        this.X = xw7.f(i).p(null, -1, z);
        this.Y = xw7.e().p(null, -1, z);
        animatorSet.start();
    }

    public final void c0() {
        hb9 hb9Var;
        if (this.h == null || (hb9Var = this.d) == null || hb9Var.getWidth() == 0) {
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
        ka9 ka9Var = this.G;
        if (ka9Var != null) {
            ka9Var.g();
            this.G = null;
        }
        wa9 wa9Var = this.e;
        if (wa9Var != null) {
            wa9Var.l();
            this.e = null;
        }
        super.clearViews();
        hb9 hb9Var = this.d;
        if (hb9Var != null) {
            hb9Var.O0();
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
        ua9 ua9Var;
        long j;
        ArrayList v;
        char c;
        boolean startsWith;
        ua9 ua9Var2;
        TLRPC.ShareTheme shareTheme;
        int i = this.currentAccount;
        r99[] r99VarArr = r99.f;
        if (r99VarArr[i] == null) {
            r99VarArr[i] = new r99(i);
        }
        r99 r99Var = r99VarArr[i];
        TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = r99Var.b;
        we0.a(tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null);
        TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops2 = r99Var.b;
        w38 w38Var = new w38((Object) this, (Object) r99Var, (Object) (tL_shareThemeBackdrops2 != null ? tL_shareThemeBackdrops2.backdrops : null), (byte) 29);
        byte b = 0;
        if (r99Var.d) {
            w38Var.run();
        } else {
            r99Var.e.add(w38Var);
            if (!r99Var.c) {
                r99Var.c = true;
                TLMethod_messages_getShareThemeBackdrops tLMethod_messages_getShareThemeBackdrops = new TLMethod_messages_getShareThemeBackdrops();
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops3 = r99Var.b;
                tLMethod_messages_getShareThemeBackdrops.hash = tL_shareThemeBackdrops3 != null ? tL_shareThemeBackdrops3.hash : 0;
                ConnectionsManager.getInstance(r99Var.a).sendRequestTyped(tLMethod_messages_getShareThemeBackdrops, new tc(b), new ys8(r99Var, (byte) 8));
            }
        }
        Activity parentActivity = getParentActivity();
        i48 i48Var = parentActivity instanceof LaunchActivity ? ((LaunchActivity) parentActivity).x1 : null;
        if (i48Var != null && this.c == null) {
            zd3 zd3Var = new zd3(i48Var);
            i48Var.b.add(zd3Var);
            i48Var.a();
            this.c = zd3Var;
        }
        int i2 = this.currentAccount;
        long j2 = this.a;
        long j3 = this.b;
        pk7 u1 = pk7.u1(i2);
        String l = o40.l(new StringBuilder("https://"), u1.P2, "/");
        if (j2 != 0 || j3 == 0) {
            if (j2 == znc.h(i2).e()) {
                str = "";
                z = true;
            } else {
                str = "";
                z = false;
            }
            TLRPC.User Z1 = u1.Z1(Long.valueOf(j2));
            String p = Z1 != null ? moc.p(Z1) : null;
            if (p != null) {
                j = 0;
                ua9Var = new ua9(l.concat(p), p, true, false, z, j2, z);
            } else if (z) {
                if (Z1 != null && Z1.phone != null && (v = yx2.r(i2).v(6)) != null) {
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
                        ArrayList v2 = yx2.r(i2).v(7);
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
                        startsWith = Z1.phone.startsWith("+");
                        String str2 = Z1.phone;
                        if (!startsWith) {
                            str2 = o40.j("+", str2);
                        }
                        String str3 = str2;
                        j = 0;
                        ua9Var = new ua9(o40.j(l, str3), str3, false, false, true, j2, true);
                    }
                    if (c != 0) {
                    }
                    startsWith = Z1.phone.startsWith("+");
                    String str22 = Z1.phone;
                    if (!startsWith) {
                    }
                    String str32 = str22;
                    j = 0;
                    ua9Var = new ua9(o40.j(l, str32), str32, false, false, true, j2, true);
                }
                TLRPC.TL_exportedContactToken tL_exportedContactToken = u1.R4;
                TLRPC.TL_exportedContactToken tL_exportedContactToken2 = (tL_exportedContactToken == null || ((long) tL_exportedContactToken.expires) <= System.currentTimeMillis() / 1000) ? null : u1.R4;
                String str4 = tL_exportedContactToken2 != null ? tL_exportedContactToken2.url : null;
                j = 0;
                ua9Var = new ua9(str4, Z1 != null ? moc.r(Z1) : str, false, true, true, j2, true);
            } else {
                j = 0;
                ua9Var = new ua9(l, Z1 != null ? moc.r(Z1) : str, false, false, false, j2, false);
            }
            ua9Var2 = ua9Var;
        } else {
            TLRPC.Chat M0 = u1.M0(Long.valueOf(j3));
            String K = bf2.K(M0, false);
            if (K != null) {
                ua9Var2 = new ua9(l.concat(K), K, true, false, false, -j3, bf2.w(1, M0));
                j = 0;
            } else {
                String str5 = M0 != null ? M0.title : "";
                j = 0;
                ua9Var2 = new ua9(l, str5, false, false, false, -j3, false);
            }
        }
        this.f = new FrameLayout(context);
        hb9 hb9Var = new hb9(context, this.currentAccount, ua9Var2.a, ua9Var2.b, ua9Var2.c, new en4((Object) this, (byte) 26));
        this.d = hb9Var;
        this.f.addView(hb9Var, n6f.c(-1.0f, -1));
        this.d.setImmediateOnOpen(this.E);
        this.d.setRevealOpening(true);
        if (this.H) {
            this.d.setReveal(1.0f);
            this.f.postDelayed(this.I, 680L);
        } else {
            boolean S1 = bm.S1();
            hb9 hb9Var2 = this.d;
            if (S1) {
                hb9Var2.setReveal(1.0f);
                hb9Var2.T4 = false;
            } else {
                hb9Var2.setReveal(0.0f);
            }
        }
        this.fragmentView = this.f;
        wa9 wa9Var = this.e;
        if (wa9Var != null) {
            wa9Var.l();
        }
        int i5 = this.currentAccount;
        hb9 hb9Var3 = this.d;
        wa9 wa9Var2 = new wa9(i5, hb9Var3, ua9Var2);
        this.e = wa9Var2;
        boolean z2 = ua9Var2.d;
        hb9Var3.setTimerOnly(z2);
        hb9Var3.setTemporaryLink(z2);
        LongSparseArray h = wa9.h(i5);
        long j4 = ua9Var2.f;
        va9 va9Var = (va9) h.get(j4);
        if (va9Var != null) {
            shareTheme = va9Var.a;
        } else {
            pk7 u12 = pk7.u1(i5);
            if (j4 > j) {
                TLRPC.UserFull a2 = u12.a2(j4);
                if (a2 != null) {
                    shareTheme = a2.share_theme;
                    if (shareTheme == null) {
                        shareTheme = new TLRPC.TL_shareThemeDefault();
                    }
                }
                shareTheme = null;
            } else {
                TLRPC.ChatFull N0 = u12.N0(-j4);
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
            hb9Var3.setInstantTheme(true);
            wa9Var2.a(shareTheme);
            hb9Var3.setInstantTheme(false);
        }
        boolean z3 = ua9Var2.g;
        hb9Var3.setThemeEditable(z3);
        if (z3) {
            hb9Var3.setGiftsOwner(j4);
        }
        if (ua9Var2.e) {
            xw7.f(i5).b(wa9Var2, xw7.m0);
            if (z2) {
                pk7 u13 = pk7.u1(i5);
                TLRPC.TL_exportedContactToken tL_exportedContactToken3 = u13.R4;
                TLRPC.TL_exportedContactToken tL_exportedContactToken4 = (tL_exportedContactToken3 == null || ((long) tL_exportedContactToken3.expires) <= System.currentTimeMillis() / 1000) ? null : u13.R4;
                wa9Var2.r = tL_exportedContactToken4;
                if (tL_exportedContactToken4 == null) {
                    wa9Var2.m();
                } else {
                    hb9Var3.setLinkExpires(tL_exportedContactToken4.expires);
                }
            }
            wa9Var2.r();
            wa9Var2.g();
            wa9Var2.p();
        } else {
            hb9Var3.setFeeStars(j);
            wa9Var2.g();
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
        a45 a45Var = new a45(getParentActivity(), this.currentAccount, getUserConfig().e(), null, null);
        if (!a45Var.j2) {
            a45Var.j2 = true;
            lab labVar = a45Var.m2;
            if (labVar != null && (labVar.getParent() instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) a45Var.m2.getParent();
                int indexOfChild = viewGroup.indexOfChild(a45Var.m2);
                viewGroup.removeView(a45Var.m2);
                lab labVar2 = new lab(a45Var.getContext(), xw7.Y3, 2);
                a45Var.m2 = labVar2;
                viewGroup.addView(labVar2, indexOfChild, n6f.c(-1.0f, -1));
            }
            ud6 ud6Var = a45Var.n2;
            if (ud6Var != null) {
                String M0 = wi6.M0(2131750200, null);
                h31 h31Var = a45Var.a2;
                h31Var.setText(M0);
                h31Var.setBreakStrategy(2);
                ud6Var.setVisibility(8);
            }
            a45Var.P1.O(false);
        }
        a45Var.show();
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
        ka9 ka9Var = new ka9(getParentActivity(), rectF, rectF2, new k59((Object) this, (byte) 1));
        this.G = ka9Var;
        ka9Var.setButtonLabel(wi6.M0(2131746062, null));
        ka9 ka9Var2 = this.G;
        ka9Var2.setOnGallery(new d09(this, ka9Var2, (byte) 22));
        this.f.addView(this.G, n6f.c(-1.0f, -1));
    }

    public final void g0(float f, float f2, boolean z) {
        qa9 qa9Var = this.h;
        if (!z) {
            if (qa9Var != null && qa9Var.getVisibility() == 0) {
                this.h.setVisibility(4);
            }
            n14 n14Var = this.y;
            if (n14Var == null || n14Var.getVisibility() != 0) {
                return;
            }
            this.y.setVisibility(4);
            return;
        }
        if (qa9Var == null) {
            if (getParentActivity() == null) {
                return;
            }
            qa9 qa9Var2 = new qa9(this, getParentActivity(), this.currentAccount, new pa9(this));
            this.h = qa9Var2;
            qa9Var2.setOutlineProvider(new ra9(this, (byte) 0));
            this.h.setClipToOutline(true);
            n14 n14Var2 = new n14(getParentActivity(), new hm8(this, (byte) 5));
            this.y = n14Var2;
            n14Var2.b = this.h;
            this.d.setOnPicksChanged(new oa9(this, (byte) 1));
            this.y.setOutlineProvider(this.h.getOutlineProvider());
            this.y.setClipToOutline(true);
            this.f.addView(this.h, n6f.e(-1, -1, 48));
            c0();
            this.f.post(new oa9(this, (byte) 2));
        }
        c0();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        int i = layoutParams.height;
        int i2 = layoutParams.leftMargin;
        int i3 = layoutParams.rightMargin;
        if (this.y.getParent() == null) {
            this.f.addView(this.y, n6f.e(-1, -1, 48));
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
        fb9 fb9Var = this.d.n;
        int i4 = t0 ^ (fb9Var != null ? fb9Var.h : 872415231);
        if (this.h.getTranslationY() != f || i4 != this.J) {
            this.h.setTranslationY(f);
            this.J = i4;
            this.h.getTabs().invalidate();
        }
        this.h.invalidateOutline();
        this.h.setAlpha(f2);
        qa9 qa9Var3 = this.h;
        hb9 hb9Var = this.d;
        fb9 fb9Var2 = hb9Var.n;
        int i5 = fb9Var2 != null ? fb9Var2.b : -16777216;
        if (i5 != hb9Var.c2) {
            hb9Var.c2 = i5;
            hb9Var.d2 = (fp2.f(0.13f, -1, hb9.D0(0.75f, 1.3f, 0.16f, i5)) & 16777215) | (-1728053248);
        }
        qa9Var3.setHeaderColor(hb9Var.d2);
        if (this.h.getVisibility() != 0) {
            qa9 qa9Var4 = this.h;
            if (qa9Var4.K) {
                qa9Var4.K = false;
                qa9Var4.e();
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
        hb9 hb9Var;
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || (hb9Var = this.d) == null || hb9Var.getCurrentLink() == null) {
            return;
        }
        if ((Build.VERSION.SDK_INT <= 28 || l21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            this.F = true;
            parentActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
        } else {
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                Utilities.e.b(new d09(this, T0, (byte) 21));
            }
        }
    }

    public final void i0(String str) {
        hb9 hb9Var;
        if (getParentActivity() == null || (hb9Var = this.d) == null || hb9Var.getCurrentLink() == null) {
            return;
        }
        Bitmap T0 = this.d.T0();
        Uri D0 = T0 != null ? bm.D0(T0, "qr_tmp.jpg", Bitmap.CompressFormat.JPEG) : null;
        Intent intent = new Intent("android.intent.action.SEND");
        if (D0 != null) {
            intent.setType("image/*");
            intent.putExtra("android.intent.extra.STREAM", D0);
            intent.addFlags(1);
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.TEXT", str);
        }
        try {
            getParentActivity().startActivity(Intent.createChooser(intent, wi6.M0(2131748842, null)));
        } catch (ActivityNotFoundException e) {
            zf4.g(e, true);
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
        hb9 hb9Var = this.d;
        int[] iArr2 = this.l0;
        hb9Var.getLocationOnScreen(iArr2);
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
        hb9 hb9Var2 = this.d;
        int i = iArr[0];
        int i2 = iArr2[0];
        int i3 = iArr[1];
        int i4 = iArr2[1];
        Paint paint = hb9Var2.A1;
        paint.setColor(hb9Var2.t0());
        canvas.drawRect(rectF2, paint);
        canvas.restore();
        Paint paint2 = this.o0;
        if (paint2 == null) {
            paint2 = new Paint(1);
            this.o0 = paint2;
        }
        fb9 fb9Var = this.d.n;
        paint2.setColor(fb9Var != null ? fb9Var.h : 872415231);
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.o0);
    }

    public final void l0() {
        qa9 qa9Var;
        if (this.r0 || (qa9Var = this.h) == null) {
            return;
        }
        da9 tabs = qa9Var.getTabs();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(872415231);
        gradientDrawable.setCornerRadius(bm.M(20.0f));
        float[] fArr = svd.a[0];
        int ceil = (int) Math.ceil(bm.O(Math.max(0.0f, -fArr[8]) + fArr[4]));
        int i = ceil - 3;
        this.b0 = Math.max(0, i);
        this.c0 = Math.max(0, i);
        this.d0 = Math.max(0, ceil - 4);
        tabs.a = new if8((Object) this, (Object) tabs, (byte) 20);
        tabs.b = new la9(this);
        int paddingLeft = tabs.getPaddingLeft();
        int paddingTop = tabs.getPaddingTop();
        int paddingRight = tabs.getPaddingRight();
        int paddingBottom = tabs.getPaddingBottom();
        int i2 = this.b0;
        tabs.setBackground(new InsetDrawable((Drawable) gradientDrawable, i2, this.c0, i2, this.d0));
        tabs.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        tabs.setOutlineProvider(new ra9(this, (byte) 1));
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
        z99 grid = this.h.getGrid();
        this.r0 = true;
        grid.g3 = new ma9(this, grid, tabs);
        grid.f3 = new i13(this, grid, (byte) 2);
        n14 n14Var = this.y;
        if (n14Var.U != grid) {
            n14Var.U = grid;
            grid.setVerticalScrollBarEnabled(false);
            grid.l(new zq2(n14Var, (byte) 10));
        }
        int M3 = bm.M(44.0f);
        this.a0 = grid;
        grid.setPadding(grid.getPaddingLeft(), M3, bm.M(5.0f) + grid.getPaddingRight(), grid.getPaddingBottom());
        n0();
        grid.setClipToPadding(false);
        grid.l(new lk1(this, tabs, (byte) 9));
        tabs.bringToFront();
    }

    public final void m0() {
        if (this.X >= 0) {
            xw7.f(this.Z).j(this.X);
        }
        if (this.Y >= 0) {
            xw7.e().j(this.Y);
        }
        this.Y = -1;
        this.X = -1;
    }

    public final void n0() {
        hb9 hb9Var;
        z99 z99Var = this.a0;
        if (z99Var == null || (hb9Var = this.d) == null) {
            return;
        }
        int M = bm.M(hb9Var.J.isEmpty() ? 12.0f : 73.0f);
        if (z99Var.getPaddingBottom() != M) {
            z99Var.setPadding(z99Var.getPaddingLeft(), z99Var.getPaddingTop(), z99Var.getPaddingRight(), M);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        ka9 ka9Var = this.G;
        if (ka9Var != null) {
            if (z) {
                ka9Var.e();
            }
            return false;
        }
        hb9 hb9Var = this.d;
        if (hb9Var != null) {
            float f = hb9Var.l1;
            if (f > 0.5f || hb9Var.g1 > 0.5f) {
                if (z) {
                    if (f > 0.5f) {
                        hb9Var.m1 = 0.0f;
                    } else if (hb9Var.g1 > 0.5f) {
                        hb9Var.h1 = 0.0f;
                    }
                }
                return false;
            }
        }
        return super.onBackPressed(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (this.d == null || bm.S1()) {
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
        ofFloat.addUpdateListener(new s39(this, (byte) 5));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat);
        animatorSet.setDuration(z ? 860L : 200L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new nx((Object) this, z, (Object) runnable, (byte) 9));
        bm.g3(new d09(this, animatorSet, (byte) 20));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Bundle bundle = this.arguments;
        this.a = bundle != null ? bundle.getLong("user_id") : 0L;
        Bundle bundle2 = this.arguments;
        this.b = bundle2 != null ? bundle2.getLong("chat_id") : 0L;
        Bundle bundle3 = this.arguments;
        this.E = bundle3 != null && bundle3.getBoolean("immediate") && hqa.o() == 2;
        if (this.a == 0 && this.b == 0) {
            this.a = getUserConfig().e();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        m0();
        zd3 zd3Var = this.c;
        if (zd3Var != null) {
            i48 i48Var = (i48) zd3Var.a;
            if (i48Var.b.remove(zd3Var)) {
                i48Var.a();
            }
            this.c = null;
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.I);
        }
        ka9 ka9Var = this.G;
        if (ka9Var != null) {
            ka9Var.g();
            this.G = null;
        }
        wa9 wa9Var = this.e;
        if (wa9Var != null) {
            wa9Var.l();
            this.e = null;
        }
        hb9 hb9Var = this.d;
        if (hb9Var != null) {
            hb9Var.O0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ka9 ka9Var = this.G;
        if (ka9Var != null) {
            ka9Var.g();
            ka9 ka9Var2 = this.G;
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                frameLayout.removeView(ka9Var2);
            }
            if (this.G == ka9Var2) {
                this.G = null;
            }
            hb9 hb9Var = this.d;
            if (hb9Var != null) {
                hb9Var.setScanHidden(false);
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
        alertDialog$Builder.a.U = bm.W2(wi6.M0(2131746095, null));
        alertDialog$Builder.j(wi6.M0(2131746893, null), new la9(this));
        alertDialog$Builder.g(wi6.M0(2131751728, null), null);
        int i2 = p0c.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, p0c.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        Z();
        if (getParentActivity() != null) {
            bm.l3(getParentActivity(), false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.H = true;
            hb9 hb9Var = this.d;
            if (hb9Var != null) {
                hb9Var.setReveal(1.0f);
            }
        }
        if (!z || z2 || this.f == null) {
            return;
        }
        float f = t99.S;
        long j = 0;
        if (Build.VERSION.SDK_INT >= 29 && hqa.o() == 2) {
            j = Math.max(0L, Math.round(svd.b[51]) - 860);
        }
        FrameLayout frameLayout = this.f;
        oa9 oa9Var = this.I;
        frameLayout.removeCallbacks(oa9Var);
        this.f.postDelayed(oa9Var, j + 680);
    }
}
