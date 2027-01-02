// default package

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import org.telegram.messenger.BringAppForegroundService;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ew3 extends ny0 {
    public static ew3 Q1;
    public final int A1;
    public final String B1;
    public final boolean C1;
    public final String D1;
    public int E1;
    public boolean F1;
    public boolean G1;
    public boolean H1;
    public int I1;
    public final int J1;
    public final zv3 K1;
    public bh8 L1;
    public View M1;
    public int N1;
    public int O1;
    public final se3 P1;
    public final aw3 k1;
    public final i7g l1;
    public View m1;
    public final FrameLayout n1;
    public WebChromeClient.CustomViewCallback o1;
    public final View p1;
    public final RadialProgressView q1;
    public final Activity r1;
    public final LinearLayout s1;
    public final TextView t1;
    public final ke u1;
    public final ImageView v1;
    public boolean w1;
    public final int[] x1;
    public yv3 y1;
    public final int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ew3(Activity activity, String str, String str2, String str3, String str4, int i, int i2, int i3) {
        super(activity, false);
        float f;
        byte b;
        byte b2 = 0;
        final byte b3 = 2;
        this.x1 = new int[2];
        this.E1 = -2;
        this.K1 = new zv3(this);
        this.P1 = new se3((Object) this, (byte) 3);
        byte b4 = 1;
        this.X = true;
        this.w0 = false;
        this.x0 = false;
        this.J1 = i3;
        if (qm8.B(activity)) {
            this.r1 = activity;
        }
        this.D1 = str4;
        boolean z = str2 != null && str2.length() > 0;
        this.C1 = z;
        this.B1 = str3;
        this.z1 = i;
        this.A1 = i2;
        if (i == 0 || i2 == 0) {
            Point point = pm.q;
            this.z1 = point.x;
            this.A1 = point.y / 2;
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        this.n1 = frameLayout;
        frameLayout.setKeepScreenOn(true);
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setFitsSystemWindows(true);
        frameLayout.setOnTouchListener(new a42((byte) 5));
        this.c.addView(frameLayout, f2i.c(-1.0f, -1));
        frameLayout.setVisibility(4);
        ke keVar = new ke((byte) 18, (Context) activity, (Object) this);
        this.u1 = keVar;
        keVar.setOnTouchListener(new a42((byte) 6));
        this.Q = keVar;
        aw3 aw3Var = new aw3(this, activity, activity, b2);
        this.k1 = aw3Var;
        aw3Var.getSettings().setJavaScriptEnabled(true);
        aw3Var.getSettings().setDomStorageEnabled(true);
        aw3Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        aw3Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(aw3Var, true);
        aw3Var.setWebChromeClient(new zv(this, b4));
        aw3Var.setWebViewClient(new aw(this, b4));
        keVar.addView(aw3Var, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 84));
        i7g i7gVar = new i7g(activity, true, new bw3(this));
        this.l1 = i7gVar;
        i7gVar.setVisibility(4);
        keVar.addView(i7gVar, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 74));
        View view = new View(activity);
        this.p1 = view;
        view.setBackgroundColor(-16777216);
        view.setVisibility(4);
        keVar.addView(view, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 84));
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.q1 = radialProgressView;
        radialProgressView.setVisibility(4);
        keVar.addView(radialProgressView, f2i.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, ((z ? 22 : 0) + 84) / 2));
        if (z) {
            TextView textView = new TextView(activity);
            f = 18.0f;
            textView.setTextSize(1, 16.0f);
            fwe.X(textView, eve.d5, null);
            textView.setText(str2);
            textView.setSingleLine(true);
            textView.setTypeface(pm.o());
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
            keVar.addView(textView, f2i.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        } else {
            f = 18.0f;
        }
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        fwe.X(textView2, eve.j5, null);
        textView2.setText(str);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(pm.M(f), 0, pm.M(f), 0);
        keVar.addView(textView2, f2i.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 57.0f));
        View view2 = new View(activity);
        fwe.h(eve.E5, null, view2);
        keVar.addView(view2, new FrameLayout.LayoutParams(-1, 1, 83));
        ((FrameLayout.LayoutParams) view2.getLayoutParams()).bottomMargin = pm.M(48.0f);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        fwe.h(eve.b5, null, frameLayout2);
        keVar.addView(frameLayout2, f2i.e(-1, 48, 83));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        frameLayout2.addView(linearLayout, f2i.e(-2, -1, 53));
        TextView textView3 = new TextView(activity);
        textView3.setTextSize(1, 14.0f);
        int i4 = eve.i5;
        fwe.X(textView3, i4, null);
        textView3.setGravity(17);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        int i5 = eve.C5;
        km9 d0 = eve.d0(eve.v0(null, i5, false), 0, -1);
        bwe M = fwe.M(i5);
        textView3.setBackground(d0);
        fwe.j(textView3, d0, null, M, null);
        textView3.setPadding(pm.M(f), 0, pm.M(f), 0);
        textView3.setText(md6.M0(2131751964, null).toUpperCase());
        textView3.setTypeface(pm.o());
        frameLayout2.addView(textView3, f2i.r(-2, -1, 51));
        final byte b5 = 0;
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: xv3
            public final /* synthetic */ ew3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b6 = b5;
                ew3 ew3Var = this.b;
                switch (b6) {
                    case 0:
                        ew3Var.dismiss();
                        break;
                    case 1:
                        aw3 aw3Var2 = ew3Var.k1;
                        bh8 a = cc3.b().a();
                        if (a == null) {
                            if (ew3Var.q1.getVisibility() != 0) {
                                ew3Var.F0(aw3Var2, ew3Var.z1, ew3Var.A1);
                                if (ew3Var.w1) {
                                    aw3Var2.evaluateJavascript("hideControls();", null);
                                }
                                ew3Var.b.setTranslationY(0.0f);
                                ew3Var.C();
                                break;
                            }
                        } else {
                            a.b();
                            Objects.requireNonNull(view3);
                            pm.i3(new fe(view3, (byte) 2), 300L);
                            break;
                        }
                        break;
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ew3Var.B1));
                        } catch (Exception e) {
                            xc4.g(e, true);
                        }
                        Activity activity2 = ew3Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new cp3((byte) 10));
                        }
                        ew3Var.dismiss();
                        break;
                    default:
                        i4h.u(ew3Var.r1, ew3Var.B1);
                        ew3Var.dismiss();
                        break;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.s1 = linearLayout2;
        linearLayout2.setVisibility(4);
        frameLayout2.addView(linearLayout2, f2i.e(-2, -1, 17));
        ImageView imageView = new ImageView(activity);
        this.v1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.ic_goinline);
        imageView.setContentDescription(md6.M0(2131754803, null));
        imageView.setEnabled(false);
        imageView.setAlpha(0.5f);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        fwe.s(imageView, i4, null, mode);
        km9 d02 = eve.d0(eve.v0(null, i5, false), 0, -1);
        bwe M2 = fwe.M(i5);
        imageView.setBackground(d02);
        fwe.j(imageView, d02, null, M2, null);
        linearLayout2.addView(imageView, f2i.d(48, 48.0f, 51, 0.0f, 0.0f, 4.0f, 0.0f));
        final byte b6 = 1;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: xv3
            public final /* synthetic */ ew3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b62 = b6;
                ew3 ew3Var = this.b;
                switch (b62) {
                    case 0:
                        ew3Var.dismiss();
                        break;
                    case 1:
                        aw3 aw3Var2 = ew3Var.k1;
                        bh8 a = cc3.b().a();
                        if (a == null) {
                            if (ew3Var.q1.getVisibility() != 0) {
                                ew3Var.F0(aw3Var2, ew3Var.z1, ew3Var.A1);
                                if (ew3Var.w1) {
                                    aw3Var2.evaluateJavascript("hideControls();", null);
                                }
                                ew3Var.b.setTranslationY(0.0f);
                                ew3Var.C();
                                break;
                            }
                        } else {
                            a.b();
                            Objects.requireNonNull(view3);
                            pm.i3(new fe(view3, (byte) 2), 300L);
                            break;
                        }
                        break;
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ew3Var.B1));
                        } catch (Exception e) {
                            xc4.g(e, true);
                        }
                        Activity activity2 = ew3Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new cp3((byte) 10));
                        }
                        ew3Var.dismiss();
                        break;
                    default:
                        i4h.u(ew3Var.r1, ew3Var.B1);
                        ew3Var.dismiss();
                        break;
                }
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: xv3
            public final /* synthetic */ ew3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b62 = b3;
                ew3 ew3Var = this.b;
                switch (b62) {
                    case 0:
                        ew3Var.dismiss();
                        break;
                    case 1:
                        aw3 aw3Var2 = ew3Var.k1;
                        bh8 a = cc3.b().a();
                        if (a == null) {
                            if (ew3Var.q1.getVisibility() != 0) {
                                ew3Var.F0(aw3Var2, ew3Var.z1, ew3Var.A1);
                                if (ew3Var.w1) {
                                    aw3Var2.evaluateJavascript("hideControls();", null);
                                }
                                ew3Var.b.setTranslationY(0.0f);
                                ew3Var.C();
                                break;
                            }
                        } else {
                            a.b();
                            Objects.requireNonNull(view3);
                            pm.i3(new fe(view3, (byte) 2), 300L);
                            break;
                        }
                        break;
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ew3Var.B1));
                        } catch (Exception e) {
                            xc4.g(e, true);
                        }
                        Activity activity2 = ew3Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new cp3((byte) 10));
                        }
                        ew3Var.dismiss();
                        break;
                    default:
                        i4h.u(ew3Var.r1, ew3Var.B1);
                        ew3Var.dismiss();
                        break;
                }
            }
        };
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_copy);
        imageView2.setContentDescription(md6.M0(2131751685, null));
        fwe.s(imageView2, i4, null, mode);
        km9 d03 = eve.d0(eve.v0(null, i5, false), 0, -1);
        bwe M3 = fwe.M(i5);
        imageView2.setBackground(d03);
        fwe.j(imageView2, d03, null, M3, null);
        linearLayout2.addView(imageView2, f2i.e(48, 48, 51));
        imageView2.setOnClickListener(onClickListener);
        TextView textView4 = new TextView(activity);
        this.t1 = textView4;
        textView4.setTextSize(1, 14.0f);
        fwe.X(textView4, i4, null);
        textView4.setGravity(17);
        textView4.setSingleLine(true);
        textView4.setEllipsize(truncateAt);
        km9 d04 = eve.d0(eve.v0(null, i5, false), 0, -1);
        bwe M4 = fwe.M(i5);
        textView4.setBackground(d04);
        fwe.j(textView4, d04, null, M4, null);
        textView4.setPadding(pm.M(f), 0, pm.M(f), 0);
        textView4.setText(md6.M0(2131751690, null).toUpperCase());
        textView4.setTypeface(pm.o());
        linearLayout.addView(textView4, f2i.e(-2, -1, 51));
        textView4.setOnClickListener(onClickListener);
        TextView textView5 = new TextView(activity);
        textView5.setTextSize(1, 14.0f);
        fwe.X(textView5, i4, null);
        textView5.setGravity(17);
        textView5.setSingleLine(true);
        textView5.setEllipsize(truncateAt);
        km9 d05 = eve.d0(eve.v0(null, i5, false), 0, -1);
        bwe M5 = fwe.M(i5);
        textView5.setBackground(d05);
        fwe.j(textView5, d05, null, M5, null);
        textView5.setPadding(pm.M(f), 0, pm.M(f), 0);
        textView5.setText(md6.M0(2131747330, null).toUpperCase());
        textView5.setTypeface(pm.o());
        linearLayout.addView(textView5, f2i.e(-2, -1, 51));
        final byte b7 = 3;
        textView5.setOnClickListener(new View.OnClickListener(this) { // from class: xv3
            public final /* synthetic */ ew3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b62 = b7;
                ew3 ew3Var = this.b;
                switch (b62) {
                    case 0:
                        ew3Var.dismiss();
                        break;
                    case 1:
                        aw3 aw3Var2 = ew3Var.k1;
                        bh8 a = cc3.b().a();
                        if (a == null) {
                            if (ew3Var.q1.getVisibility() != 0) {
                                ew3Var.F0(aw3Var2, ew3Var.z1, ew3Var.A1);
                                if (ew3Var.w1) {
                                    aw3Var2.evaluateJavascript("hideControls();", null);
                                }
                                ew3Var.b.setTranslationY(0.0f);
                                ew3Var.C();
                                break;
                            }
                        } else {
                            a.b();
                            Objects.requireNonNull(view3);
                            pm.i3(new fe(view3, (byte) 2), 300L);
                            break;
                        }
                        break;
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ew3Var.B1));
                        } catch (Exception e) {
                            xc4.g(e, true);
                        }
                        Activity activity2 = ew3Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new cp3((byte) 10));
                        }
                        ew3Var.dismiss();
                        break;
                    default:
                        i4h.u(ew3Var.r1, ew3Var.B1);
                        ew3Var.dismiss();
                        break;
                }
            }
        });
        boolean z2 = i7g.a(str4) || i7g.a(str3);
        i7gVar.setVisibility(z2 ? 0 : 4);
        if (z2) {
            e7g e7gVar = i7gVar.j0;
            e7gVar.setVisibility(4);
            b = 0;
            e7gVar.d(false, false);
            i7gVar.j(true, false);
        } else {
            b = 0;
        }
        this.A0 = new cw3(this, z2);
        this.y1 = new yv3(b, a.b, this);
        String e = i7g.e(str4);
        if (e != null || !z2) {
            radialProgressView.setVisibility(b);
            aw3Var.setVisibility(b);
            linearLayout2.setVisibility(b);
            if (e != null) {
                view.setVisibility(b);
            }
            textView4.setVisibility(4);
            aw3Var.setKeepScreenOn(true);
            i7gVar.setVisibility(4);
            i7gVar.getControlsView().setVisibility(4);
            i7gVar.getTextureView().setVisibility(4);
            if (i7gVar.getTextureImageView() != null) {
                i7gVar.getTextureImageView().setVisibility(4);
            }
            if (e != null && "disabled".equals((String) rd7.w1(this.a).r4.a1.g)) {
                imageView.setVisibility(8);
            }
        }
        boolean canDetectOrientation = this.y1.canDetectOrientation();
        yv3 yv3Var = this.y1;
        if (canDetectOrientation) {
            yv3Var.enable();
        } else {
            yv3Var.disable();
            this.y1 = null;
        }
        Q1 = this;
    }

    public static void E0(e eVar, n57 n57Var, kf8 kf8Var, String str, String str2, String str3, String str4, int i, int i2, int i3, boolean z) {
        fec fecVar;
        ew3 ew3Var = Q1;
        if (ew3Var != null) {
            ew3Var.A0();
        }
        if (((n57Var == null || (fecVar = n57Var.k.media) == null || fecVar.webpage == null) ? null : i7g.e(str4)) != null) {
            PhotoViewer.s0().U1(null, eVar, null);
            PhotoViewer.s0().n1(n57Var, null, null, null, null, null, null, 0, kf8Var, null, 0L, 0L, 0L, true, null, Integer.valueOf(i3));
        } else {
            ew3 ew3Var2 = new ew3(eVar.getParentActivity(), str, str2, str3, str4, i, i2, i3);
            ew3Var2.j0 = z;
            ew3Var2.h = z;
            ew3Var2.show();
        }
    }

    @Override // ny0
    public final boolean A() {
        return this.n1.getVisibility() != 0;
    }

    public final void A0() {
        aw3 aw3Var = this.k1;
        if (aw3Var != null && aw3Var.getVisibility() == 0) {
            this.u1.removeView(aw3Var);
            aw3Var.stopLoading();
            aw3Var.loadUrl("about:blank");
            aw3Var.destroy();
        }
        bh8 bh8Var = this.L1;
        if (bh8Var != null) {
            this.L1 = null;
            bh8Var.b();
        }
        i7g i7gVar = this.l1;
        if (i7gVar != null) {
            i7gVar.b();
        }
        Q1 = null;
        C();
    }

    public final void B0() {
        ImageView imageView;
        if (this.k1 == null || !D0()) {
            return;
        }
        if (this.M1 != this.k1) {
            i7g i7gVar = this.l1;
            if (!i7gVar.b0 || (imageView = i7gVar.h0) == null) {
                return;
            }
            imageView.callOnClick();
            return;
        }
        if (a.x) {
            try {
                this.r1.startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
            } catch (Throwable th) {
                xc4.g(th, true);
            }
        }
        if (this.w1) {
            this.k1.evaluateJavascript("showControls();", null);
        }
        ViewGroup viewGroup = (ViewGroup) this.k1.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.k1);
        }
        this.u1.addView(this.k1, 0, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (this.C1 ? 22 : 0) + 84));
        this.g0 = true;
        show();
        z0();
    }

    @Override // ny0
    public final void C() {
        super.C();
        yv3 yv3Var = this.y1;
        if (yv3Var != null) {
            yv3Var.disable();
            this.y1 = null;
        }
    }

    public final z69 C0(boolean z, float f) {
        bh8 bh8Var;
        jm4 jm4Var;
        RectF rectF = new RectF();
        if (z || (bh8Var = this.L1) == null || (jm4Var = bh8Var.e) == null) {
            jm4.k(rectF, 1000, Math.round(1000.0f / f));
        } else {
            jm4Var.g(rectF);
        }
        z69 z69Var = new z69();
        z69Var.a = rectF.left;
        z69Var.b = rectF.top;
        z69Var.c = rectF.width();
        z69Var.d = rectF.height();
        return z69Var;
    }

    public final boolean D0() {
        bh8 bh8Var = this.L1;
        return bh8Var != null && bh8Var.g();
    }

    public final void F0(View view, int i, int i2) {
        bh8 a = cc3.b().a();
        if (a != null) {
            a.b();
        }
        this.M1 = view;
        this.N1 = i;
        this.O1 = i2;
        bh8 i3 = cc3.b().i(this.P1);
        this.L1 = i3;
        i3.i(this.r1, null, true);
    }

    public final void G0() {
        i7g i7gVar = this.l1;
        View aspectRatioView = i7gVar.getAspectRatioView();
        int[] iArr = this.x1;
        aspectRatioView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] - M();
        if (!i7gVar.f() && !this.H1) {
            TextureView textureView = i7gVar.getTextureView();
            textureView.setTranslationX(iArr[0]);
            textureView.setTranslationY(iArr[1]);
            ImageView textureImageView = i7gVar.getTextureImageView();
            if (textureImageView != null) {
                textureImageView.setTranslationX(iArr[0]);
                textureImageView.setTranslationY(iArr[1]);
            }
        }
        View controlsView = i7gVar.getControlsView();
        if (controlsView.getParent() == this.c) {
            controlsView.setTranslationY(iArr[1]);
        } else {
            controlsView.setTranslationY(0.0f);
        }
    }

    @Override // ny0
    public final void W(Configuration configuration) {
        i7g i7gVar = this.l1;
        if (i7gVar.getVisibility() == 0 && i7gVar.x && !i7gVar.f()) {
            int i = configuration.orientation;
            boolean z = i7gVar.a0;
            if (i == 2) {
                if (z || z) {
                    return;
                }
                i7gVar.a0 = true;
                i7gVar.m();
                i7gVar.l(false);
                return;
            }
            if (z && z) {
                i7gVar.a0 = false;
                i7gVar.m();
                i7gVar.l(false);
            }
        }
    }

    @Override // ny0
    public final void X() {
        int i = this.I1;
        if (i != 0) {
            int i2 = i - 1;
            this.I1 = i2;
            if (i2 != 0) {
                this.c.invalidate();
                return;
            }
            i7g i7gVar = this.l1;
            TextureView textureView = i7gVar.d;
            ImageView imageView = i7gVar.e;
            if (imageView != null) {
                try {
                    int width = textureView.getWidth();
                    int height = textureView.getHeight();
                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                    Bitmap a = py2.a(width, height);
                    i7gVar.h = a;
                    i7gVar.n.getBitmap(a);
                } catch (Throwable th) {
                    Bitmap bitmap = i7gVar.h;
                    if (bitmap != null) {
                        bitmap.recycle();
                        i7gVar.h = null;
                    }
                    xc4.g(th, true);
                }
                if (i7gVar.h != null) {
                    imageView.setVisibility(0);
                    imageView.setImageBitmap(i7gVar.h);
                } else {
                    imageView.setImageDrawable(null);
                }
            }
            z0();
        }
    }

    @Override // ny0
    public final void a0(float f) {
        G0();
    }

    @Override // ny0
    public final boolean d0(View view) {
        if (view != this.l1.getControlsView()) {
            return false;
        }
        G0();
        return false;
    }

    @Override // ny0
    public final boolean e0(View view) {
        i7g i7gVar = this.l1;
        if (view == i7gVar.getControlsView()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = i7gVar.getMeasuredWidth();
            layoutParams.height = i7gVar.getAspectRatioView().getMeasuredHeight() + (i7gVar.a0 ? 0 : pm.M(10.0f));
        }
        return false;
    }

    @Override // ny0
    public final boolean z() {
        i7g i7gVar = this.l1;
        return (i7gVar.getVisibility() == 0 && i7gVar.a0) ? false : true;
    }

    public final void z0() {
        bh8 bh8Var = this.L1;
        if (bh8Var != null) {
            this.L1 = null;
            bh8Var.a(new rn0((byte) 10));
            bh8Var.h();
        }
    }
}
