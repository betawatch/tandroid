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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class h24 extends d01 {
    public static h24 Q1;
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
    public final b24 K1;
    public hu8 L1;
    public View M1;
    public int N1;
    public int O1;
    public final jb5 P1;
    public final c24 k1;
    public final a4f l1;
    public View m1;
    public final FrameLayout n1;
    public WebChromeClient.CustomViewCallback o1;
    public final View p1;
    public final RadialProgressView q1;
    public final Activity r1;
    public final LinearLayout s1;
    public final TextView t1;
    public final me u1;
    public final ImageView v1;
    public boolean w1;
    public final int[] x1;
    public a24 y1;
    public final int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h24(Activity activity, String str, String str2, String str3, String str4, int i, int i2, int i3) {
        super(activity, false);
        float f;
        byte b;
        byte b2 = 0;
        final byte b3 = 2;
        this.x1 = new int[2];
        this.E1 = -2;
        this.K1 = new b24(this);
        this.P1 = new jb5(this);
        byte b4 = 1;
        this.X = true;
        this.w0 = false;
        this.x0 = false;
        this.J1 = i3;
        if (g09.B(activity)) {
            this.r1 = activity;
        }
        this.D1 = str4;
        boolean z = str2 != null && str2.length() > 0;
        this.C1 = z;
        this.B1 = str3;
        this.z1 = i;
        this.A1 = i2;
        if (i == 0 || i2 == 0) {
            Point point = an.q;
            this.z1 = point.x;
            this.A1 = point.y / 2;
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        this.n1 = frameLayout;
        frameLayout.setKeepScreenOn(true);
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setFitsSystemWindows(true);
        frameLayout.setOnTouchListener(new p72((byte) 5));
        this.c.addView(frameLayout, hyg.c(-1.0f, -1));
        frameLayout.setVisibility(4);
        me meVar = new me((byte) 17, (Context) activity, (Object) this);
        this.u1 = meVar;
        meVar.setOnTouchListener(new p72((byte) 6));
        this.Q = meVar;
        c24 c24Var = new c24(this, activity, activity, b2);
        this.k1 = c24Var;
        c24Var.getSettings().setJavaScriptEnabled(true);
        c24Var.getSettings().setDomStorageEnabled(true);
        c24Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        c24Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(c24Var, true);
        c24Var.setWebChromeClient(new ow(this, b4));
        c24Var.setWebViewClient(new pw(this, b4));
        meVar.addView(c24Var, hyg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 84));
        a4f a4fVar = new a4f(activity, true, new d24(this));
        this.l1 = a4fVar;
        a4fVar.setVisibility(4);
        meVar.addView(a4fVar, hyg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 74));
        View view = new View(activity);
        this.p1 = view;
        view.setBackgroundColor(-16777216);
        view.setVisibility(4);
        meVar.addView(view, hyg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 84));
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.q1 = radialProgressView;
        radialProgressView.setVisibility(4);
        meVar.addView(radialProgressView, hyg.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, ((z ? 22 : 0) + 84) / 2));
        if (z) {
            TextView textView = new TextView(activity);
            f = 18.0f;
            textView.setTextSize(1, 16.0f);
            hrd.X(textView, fqd.d5, null);
            textView.setText(str2);
            textView.setSingleLine(true);
            textView.setTypeface(an.o());
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
            meVar.addView(textView, hyg.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        } else {
            f = 18.0f;
        }
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        hrd.X(textView2, fqd.j5, null);
        textView2.setText(str);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(an.M(f), 0, an.M(f), 0);
        meVar.addView(textView2, hyg.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 57.0f));
        View view2 = new View(activity);
        hrd.h(fqd.E5, null, view2);
        meVar.addView(view2, new FrameLayout.LayoutParams(-1, 1, 83));
        ((FrameLayout.LayoutParams) view2.getLayoutParams()).bottomMargin = an.M(48.0f);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        hrd.h(fqd.b5, null, frameLayout2);
        meVar.addView(frameLayout2, hyg.e(-1, 48, 83));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        frameLayout2.addView(linearLayout, hyg.e(-2, -1, 53));
        TextView textView3 = new TextView(activity);
        textView3.setTextSize(1, 14.0f);
        int i4 = fqd.i5;
        hrd.X(textView3, i4, null);
        textView3.setGravity(17);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        int i5 = fqd.C5;
        f3a d0 = fqd.d0(fqd.v0(null, i5, false), 0, -1);
        drd M = hrd.M(i5);
        textView3.setBackground(d0);
        hrd.j(textView3, d0, null, M, null);
        textView3.setPadding(an.M(f), 0, an.M(f), 0);
        textView3.setText(oo6.M0(2131751964, null).toUpperCase());
        textView3.setTypeface(an.o());
        frameLayout2.addView(textView3, hyg.r(-2, -1, 51));
        final byte b5 = 0;
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: z14
            public final /* synthetic */ h24 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b6 = b5;
                h24 h24Var = this.b;
                switch (b6) {
                    case 0:
                        h24Var.dismiss();
                        break;
                    case 1:
                        c24 c24Var2 = h24Var.k1;
                        hu8 b7 = qh3.c().b();
                        if (b7 == null) {
                            if (h24Var.q1.getVisibility() != 0) {
                                h24Var.F0(c24Var2, h24Var.z1, h24Var.A1);
                                if (h24Var.w1) {
                                    c24Var2.evaluateJavascript("hideControls();", null);
                                }
                                h24Var.b.setTranslationY(0.0f);
                                h24Var.C();
                                break;
                            }
                        } else {
                            b7.b();
                            Objects.requireNonNull(view3);
                            an.i3(new he(view3, (byte) 2), 300L);
                            break;
                        }
                        break;
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", h24Var.B1));
                        } catch (Exception e) {
                            lk4.g(e, true);
                        }
                        Activity activity2 = h24Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new av3((byte) 10));
                        }
                        h24Var.dismiss();
                        break;
                    default:
                        f31.u(h24Var.r1, h24Var.B1);
                        h24Var.dismiss();
                        break;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.s1 = linearLayout2;
        linearLayout2.setVisibility(4);
        frameLayout2.addView(linearLayout2, hyg.e(-2, -1, 17));
        ImageView imageView = new ImageView(activity);
        this.v1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.ic_goinline);
        imageView.setContentDescription(oo6.M0(2131754803, null));
        imageView.setEnabled(false);
        imageView.setAlpha(0.5f);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hrd.s(imageView, i4, null, mode);
        f3a d02 = fqd.d0(fqd.v0(null, i5, false), 0, -1);
        drd M2 = hrd.M(i5);
        imageView.setBackground(d02);
        hrd.j(imageView, d02, null, M2, null);
        linearLayout2.addView(imageView, hyg.d(48, 48.0f, 51, 0.0f, 0.0f, 4.0f, 0.0f));
        final byte b6 = 1;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: z14
            public final /* synthetic */ h24 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b62 = b6;
                h24 h24Var = this.b;
                switch (b62) {
                    case 0:
                        h24Var.dismiss();
                        break;
                    case 1:
                        c24 c24Var2 = h24Var.k1;
                        hu8 b7 = qh3.c().b();
                        if (b7 == null) {
                            if (h24Var.q1.getVisibility() != 0) {
                                h24Var.F0(c24Var2, h24Var.z1, h24Var.A1);
                                if (h24Var.w1) {
                                    c24Var2.evaluateJavascript("hideControls();", null);
                                }
                                h24Var.b.setTranslationY(0.0f);
                                h24Var.C();
                                break;
                            }
                        } else {
                            b7.b();
                            Objects.requireNonNull(view3);
                            an.i3(new he(view3, (byte) 2), 300L);
                            break;
                        }
                        break;
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", h24Var.B1));
                        } catch (Exception e) {
                            lk4.g(e, true);
                        }
                        Activity activity2 = h24Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new av3((byte) 10));
                        }
                        h24Var.dismiss();
                        break;
                    default:
                        f31.u(h24Var.r1, h24Var.B1);
                        h24Var.dismiss();
                        break;
                }
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: z14
            public final /* synthetic */ h24 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b62 = b3;
                h24 h24Var = this.b;
                switch (b62) {
                    case 0:
                        h24Var.dismiss();
                        break;
                    case 1:
                        c24 c24Var2 = h24Var.k1;
                        hu8 b7 = qh3.c().b();
                        if (b7 == null) {
                            if (h24Var.q1.getVisibility() != 0) {
                                h24Var.F0(c24Var2, h24Var.z1, h24Var.A1);
                                if (h24Var.w1) {
                                    c24Var2.evaluateJavascript("hideControls();", null);
                                }
                                h24Var.b.setTranslationY(0.0f);
                                h24Var.C();
                                break;
                            }
                        } else {
                            b7.b();
                            Objects.requireNonNull(view3);
                            an.i3(new he(view3, (byte) 2), 300L);
                            break;
                        }
                        break;
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", h24Var.B1));
                        } catch (Exception e) {
                            lk4.g(e, true);
                        }
                        Activity activity2 = h24Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new av3((byte) 10));
                        }
                        h24Var.dismiss();
                        break;
                    default:
                        f31.u(h24Var.r1, h24Var.B1);
                        h24Var.dismiss();
                        break;
                }
            }
        };
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_copy);
        imageView2.setContentDescription(oo6.M0(2131751685, null));
        hrd.s(imageView2, i4, null, mode);
        f3a d03 = fqd.d0(fqd.v0(null, i5, false), 0, -1);
        drd M3 = hrd.M(i5);
        imageView2.setBackground(d03);
        hrd.j(imageView2, d03, null, M3, null);
        linearLayout2.addView(imageView2, hyg.e(48, 48, 51));
        imageView2.setOnClickListener(onClickListener);
        TextView textView4 = new TextView(activity);
        this.t1 = textView4;
        textView4.setTextSize(1, 14.0f);
        hrd.X(textView4, i4, null);
        textView4.setGravity(17);
        textView4.setSingleLine(true);
        textView4.setEllipsize(truncateAt);
        f3a d04 = fqd.d0(fqd.v0(null, i5, false), 0, -1);
        drd M4 = hrd.M(i5);
        textView4.setBackground(d04);
        hrd.j(textView4, d04, null, M4, null);
        textView4.setPadding(an.M(f), 0, an.M(f), 0);
        textView4.setText(oo6.M0(2131751690, null).toUpperCase());
        textView4.setTypeface(an.o());
        linearLayout.addView(textView4, hyg.e(-2, -1, 51));
        textView4.setOnClickListener(onClickListener);
        TextView textView5 = new TextView(activity);
        textView5.setTextSize(1, 14.0f);
        hrd.X(textView5, i4, null);
        textView5.setGravity(17);
        textView5.setSingleLine(true);
        textView5.setEllipsize(truncateAt);
        f3a d05 = fqd.d0(fqd.v0(null, i5, false), 0, -1);
        drd M5 = hrd.M(i5);
        textView5.setBackground(d05);
        hrd.j(textView5, d05, null, M5, null);
        textView5.setPadding(an.M(f), 0, an.M(f), 0);
        textView5.setText(oo6.M0(2131747363, null).toUpperCase());
        textView5.setTypeface(an.o());
        linearLayout.addView(textView5, hyg.e(-2, -1, 51));
        final byte b7 = 3;
        textView5.setOnClickListener(new View.OnClickListener(this) { // from class: z14
            public final /* synthetic */ h24 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b62 = b7;
                h24 h24Var = this.b;
                switch (b62) {
                    case 0:
                        h24Var.dismiss();
                        break;
                    case 1:
                        c24 c24Var2 = h24Var.k1;
                        hu8 b72 = qh3.c().b();
                        if (b72 == null) {
                            if (h24Var.q1.getVisibility() != 0) {
                                h24Var.F0(c24Var2, h24Var.z1, h24Var.A1);
                                if (h24Var.w1) {
                                    c24Var2.evaluateJavascript("hideControls();", null);
                                }
                                h24Var.b.setTranslationY(0.0f);
                                h24Var.C();
                                break;
                            }
                        } else {
                            b72.b();
                            Objects.requireNonNull(view3);
                            an.i3(new he(view3, (byte) 2), 300L);
                            break;
                        }
                        break;
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", h24Var.B1));
                        } catch (Exception e) {
                            lk4.g(e, true);
                        }
                        Activity activity2 = h24Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new av3((byte) 10));
                        }
                        h24Var.dismiss();
                        break;
                    default:
                        f31.u(h24Var.r1, h24Var.B1);
                        h24Var.dismiss();
                        break;
                }
            }
        });
        boolean z2 = a4f.a(str4) || a4f.a(str3);
        a4fVar.setVisibility(z2 ? 0 : 4);
        if (z2) {
            w3f w3fVar = a4fVar.j0;
            w3fVar.setVisibility(4);
            b = 0;
            w3fVar.d(false, false);
            a4fVar.j(true, false);
        } else {
            b = 0;
        }
        this.A0 = new e24(this, z2);
        this.y1 = new a24(b, a.b, this);
        String e = a4f.e(str4);
        if (e != null || !z2) {
            radialProgressView.setVisibility(b);
            c24Var.setVisibility(b);
            linearLayout2.setVisibility(b);
            if (e != null) {
                view.setVisibility(b);
            }
            textView4.setVisibility(4);
            c24Var.setKeepScreenOn(true);
            a4fVar.setVisibility(4);
            a4fVar.getControlsView().setVisibility(4);
            a4fVar.getTextureView().setVisibility(4);
            if (a4fVar.getTextureImageView() != null) {
                a4fVar.getTextureImageView().setVisibility(4);
            }
            if (e != null && "disabled".equals(wp7.w1(this.a).r4.Y0.f)) {
                imageView.setVisibility(8);
            }
        }
        boolean canDetectOrientation = this.y1.canDetectOrientation();
        a24 a24Var = this.y1;
        if (canDetectOrientation) {
            a24Var.enable();
        } else {
            a24Var.disable();
            this.y1 = null;
        }
        Q1 = this;
    }

    public static void E0(e eVar, hh7 hh7Var, ss8 ss8Var, String str, String str2, String str3, String str4, int i, int i2, int i3, boolean z) {
        TLRPC.MessageMedia messageMedia;
        h24 h24Var = Q1;
        if (h24Var != null) {
            h24Var.A0();
        }
        if (((hh7Var == null || (messageMedia = hh7Var.k.media) == null || messageMedia.webpage == null) ? null : a4f.e(str4)) != null) {
            PhotoViewer.s0().U1(null, eVar, null);
            PhotoViewer.s0().n1(hh7Var, null, null, null, null, null, null, 0, ss8Var, null, 0L, 0L, 0L, true, null, Integer.valueOf(i3));
        } else {
            h24 h24Var2 = new h24(eVar.getParentActivity(), str, str2, str3, str4, i, i2, i3);
            h24Var2.j0 = z;
            h24Var2.h = z;
            h24Var2.show();
        }
    }

    @Override // d01
    public final boolean A() {
        return this.n1.getVisibility() != 0;
    }

    public final void A0() {
        c24 c24Var = this.k1;
        if (c24Var != null && c24Var.getVisibility() == 0) {
            this.u1.removeView(c24Var);
            c24Var.stopLoading();
            c24Var.loadUrl("about:blank");
            c24Var.destroy();
        }
        hu8 hu8Var = this.L1;
        if (hu8Var != null) {
            this.L1 = null;
            hu8Var.b();
        }
        a4f a4fVar = this.l1;
        if (a4fVar != null) {
            a4fVar.b();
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
            a4f a4fVar = this.l1;
            if (!a4fVar.b0 || (imageView = a4fVar.h0) == null) {
                return;
            }
            imageView.callOnClick();
            return;
        }
        if (a.x) {
            try {
                this.r1.startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
            } catch (Throwable th) {
                lk4.g(th, true);
            }
        }
        if (this.w1) {
            this.k1.evaluateJavascript("showControls();", null);
        }
        ViewGroup viewGroup = (ViewGroup) this.k1.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.k1);
        }
        this.u1.addView(this.k1, 0, hyg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (this.C1 ? 22 : 0) + 84));
        this.g0 = true;
        show();
        z0();
    }

    @Override // d01
    public final void C() {
        super.C();
        a24 a24Var = this.y1;
        if (a24Var != null) {
            a24Var.disable();
            this.y1 = null;
        }
    }

    public final nm9 C0(boolean z, float f) {
        hu8 hu8Var;
        lu4 lu4Var;
        RectF rectF = new RectF();
        if (z || (hu8Var = this.L1) == null || (lu4Var = hu8Var.e) == null) {
            lu4.k(rectF, 1000, Math.round(1000.0f / f));
        } else {
            lu4Var.g(rectF);
        }
        nm9 nm9Var = new nm9();
        nm9Var.a = rectF.left;
        nm9Var.b = rectF.top;
        nm9Var.c = rectF.width();
        nm9Var.d = rectF.height();
        return nm9Var;
    }

    public final boolean D0() {
        hu8 hu8Var = this.L1;
        return hu8Var != null && hu8Var.g();
    }

    public final void F0(View view, int i, int i2) {
        hu8 b = qh3.c().b();
        if (b != null) {
            b.b();
        }
        this.M1 = view;
        this.N1 = i;
        this.O1 = i2;
        hu8 h = qh3.c().h(this.P1);
        this.L1 = h;
        h.i(this.r1, null, true);
    }

    public final void G0() {
        a4f a4fVar = this.l1;
        View aspectRatioView = a4fVar.getAspectRatioView();
        int[] iArr = this.x1;
        aspectRatioView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] - L();
        if (!a4fVar.f() && !this.H1) {
            TextureView textureView = a4fVar.getTextureView();
            textureView.setTranslationX(iArr[0]);
            textureView.setTranslationY(iArr[1]);
            ImageView textureImageView = a4fVar.getTextureImageView();
            if (textureImageView != null) {
                textureImageView.setTranslationX(iArr[0]);
                textureImageView.setTranslationY(iArr[1]);
            }
        }
        View controlsView = a4fVar.getControlsView();
        if (controlsView.getParent() == this.c) {
            controlsView.setTranslationY(iArr[1]);
        } else {
            controlsView.setTranslationY(0.0f);
        }
    }

    @Override // d01
    public final void W(Configuration configuration) {
        a4f a4fVar = this.l1;
        if (a4fVar.getVisibility() == 0 && a4fVar.x && !a4fVar.f()) {
            int i = configuration.orientation;
            boolean z = a4fVar.a0;
            if (i == 2) {
                if (z || z) {
                    return;
                }
                a4fVar.a0 = true;
                a4fVar.m();
                a4fVar.l(false);
                return;
            }
            if (z && z) {
                a4fVar.a0 = false;
                a4fVar.m();
                a4fVar.l(false);
            }
        }
    }

    @Override // d01
    public final void X() {
        int i = this.I1;
        if (i != 0) {
            int i2 = i - 1;
            this.I1 = i2;
            if (i2 != 0) {
                this.c.invalidate();
                return;
            }
            a4f a4fVar = this.l1;
            TextureView textureView = a4fVar.d;
            ImageView imageView = a4fVar.e;
            if (imageView != null) {
                try {
                    int width = textureView.getWidth();
                    int height = textureView.getHeight();
                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                    Bitmap a = x33.a(width, height);
                    a4fVar.h = a;
                    a4fVar.n.getBitmap(a);
                } catch (Throwable th) {
                    Bitmap bitmap = a4fVar.h;
                    if (bitmap != null) {
                        bitmap.recycle();
                        a4fVar.h = null;
                    }
                    lk4.g(th, true);
                }
                if (a4fVar.h != null) {
                    imageView.setVisibility(0);
                    imageView.setImageBitmap(a4fVar.h);
                } else {
                    imageView.setImageDrawable(null);
                }
            }
            z0();
        }
    }

    @Override // d01
    public final void a0(float f) {
        G0();
    }

    @Override // d01
    public final boolean d0(View view) {
        if (view != this.l1.getControlsView()) {
            return false;
        }
        G0();
        return false;
    }

    @Override // d01
    public final boolean f0(View view) {
        a4f a4fVar = this.l1;
        if (view == a4fVar.getControlsView()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = a4fVar.getMeasuredWidth();
            layoutParams.height = a4fVar.getAspectRatioView().getMeasuredHeight() + (a4fVar.a0 ? 0 : an.M(10.0f));
        }
        return false;
    }

    @Override // d01
    public final boolean z() {
        a4f a4fVar = this.l1;
        return (a4fVar.getVisibility() == 0 && a4fVar.a0) ? false : true;
    }

    public final void z0() {
        hu8 hu8Var = this.L1;
        if (hu8Var != null) {
            this.L1 = null;
            hu8Var.a(new wo0((byte) 10));
            hu8Var.h();
        }
    }
}
