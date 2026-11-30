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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class rv3 extends nx0 {
    public static rv3 R1;
    public final int A1;
    public final int B1;
    public final String C1;
    public final boolean D1;
    public final String E1;
    public int F1;
    public boolean G1;
    public boolean H1;
    public boolean I1;
    public int J1;
    public final int K1;
    public final mv3 L1;
    public og8 M1;
    public View N1;
    public int O1;
    public int P1;
    public final kp9 Q1;
    public final nv3 l1;
    public final e1d m1;
    public View n1;
    public final FrameLayout o1;
    public WebChromeClient.CustomViewCallback p1;
    public final View q1;
    public final RadialProgressView r1;
    public final Activity s1;
    public final LinearLayout t1;
    public final TextView u1;
    public final yc v1;
    public final ImageView w1;
    public boolean x1;
    public final int[] y1;
    public lv3 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rv3(Activity activity, String str, String str2, String str3, String str4, int i, int i2, int i3) {
        super(activity, false);
        float f;
        byte b;
        byte b2 = 0;
        final byte b3 = 2;
        this.y1 = new int[2];
        this.F1 = -2;
        this.L1 = new mv3(this);
        this.Q1 = new kp9((Object) this, (byte) 29);
        byte b4 = 1;
        this.V = true;
        this.v0 = false;
        this.w0 = false;
        this.K1 = i3;
        if (km8.A(activity)) {
            this.s1 = activity;
        }
        this.E1 = str4;
        boolean z = str2 != null && str2.length() > 0;
        this.D1 = z;
        this.C1 = str3;
        this.A1 = i;
        this.B1 = i2;
        if (i == 0 || i2 == 0) {
            Point point = gl.q;
            this.A1 = point.x;
            this.B1 = point.y / 2;
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        this.o1 = frameLayout;
        frameLayout.setKeepScreenOn(true);
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setFitsSystemWindows(true);
        frameLayout.setOnTouchListener(new e02((byte) 7));
        this.c.addView(frameLayout, que.c(-1.0f, -1));
        frameLayout.setVisibility(4);
        yc ycVar = new yc((byte) 17, (Context) activity, (Object) this);
        this.v1 = ycVar;
        ycVar.setOnTouchListener(new e02((byte) 8));
        this.O = ycVar;
        nv3 nv3Var = new nv3(this, activity, activity, b2);
        this.l1 = nv3Var;
        nv3Var.getSettings().setJavaScriptEnabled(true);
        nv3Var.getSettings().setDomStorageEnabled(true);
        nv3Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        nv3Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(nv3Var, true);
        nv3Var.setWebChromeClient(new ru(this, b4));
        nv3Var.setWebViewClient(new su(this, b4));
        ycVar.addView(nv3Var, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 84));
        e1d e1dVar = new e1d(activity, true, new ov3(this));
        this.m1 = e1dVar;
        e1dVar.setVisibility(4);
        ycVar.addView(e1dVar, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 74));
        View view = new View(activity);
        this.q1 = view;
        view.setBackgroundColor(-16777216);
        view.setVisibility(4);
        ycVar.addView(view, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 84));
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.r1 = radialProgressView;
        radialProgressView.setVisibility(4);
        ycVar.addView(radialProgressView, que.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, ((z ? 22 : 0) + 84) / 2));
        if (z) {
            TextView textView = new TextView(activity);
            f = 18.0f;
            textView.setTextSize(1, 16.0f);
            nrb.X(textView, pqb.j5, null);
            textView.setText(str2);
            textView.setSingleLine(true);
            textView.setTypeface(gl.o());
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
            ycVar.addView(textView, que.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        } else {
            f = 18.0f;
        }
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        nrb.X(textView2, pqb.p5, null);
        textView2.setText(str);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(gl.M(f), 0, gl.M(f), 0);
        ycVar.addView(textView2, que.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 57.0f));
        View view2 = new View(activity);
        nrb.h(pqb.K5, null, view2);
        ycVar.addView(view2, new FrameLayout.LayoutParams(-1, 1, 83));
        ((FrameLayout.LayoutParams) view2.getLayoutParams()).bottomMargin = gl.M(48.0f);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        nrb.h(pqb.h5, null, frameLayout2);
        ycVar.addView(frameLayout2, que.e(-1, 48, 83));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        frameLayout2.addView(linearLayout, que.e(-2, -1, 53));
        TextView textView3 = new TextView(activity);
        textView3.setTextSize(1, 14.0f);
        int i4 = pqb.o5;
        nrb.X(textView3, i4, null);
        textView3.setGravity(17);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        int i5 = pqb.I5;
        hf0 f0 = pqb.f0(pqb.w0(null, i5, false), 0, -1);
        jrb M = nrb.M(i5);
        textView3.setBackground(f0);
        nrb.j(textView3, f0, null, M, null);
        textView3.setPadding(gl.M(f), 0, gl.M(f), 0);
        textView3.setText(sc6.M0(2131751998, null).toUpperCase());
        textView3.setTypeface(gl.o());
        frameLayout2.addView(textView3, que.r(-2, -1, 51));
        final byte b5 = 0;
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: kv3
            public final /* synthetic */ rv3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b6 = b5;
                rv3 rv3Var = this.b;
                switch (b6) {
                    case 0:
                        rv3Var.dismiss();
                        break;
                    case 1:
                        nv3 nv3Var2 = rv3Var.l1;
                        og8 a = oc3.b().a();
                        if (a == null) {
                            if (rv3Var.r1.getVisibility() != 0) {
                                rv3Var.K0(nv3Var2, rv3Var.A1, rv3Var.B1);
                                if (rv3Var.x1) {
                                    nv3Var2.evaluateJavascript("hideControls();", null);
                                }
                                rv3Var.b.setTranslationY(0.0f);
                                rv3Var.H();
                                break;
                            }
                        } else {
                            a.b();
                            Objects.requireNonNull(view3);
                            gl.e3(new uc(view3, (byte) 2), 300L);
                            break;
                        }
                        break;
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", rv3Var.C1));
                        } catch (Exception e) {
                            yc4.g(e, true);
                        }
                        Activity activity2 = rv3Var.s1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new bv3((byte) 3));
                        }
                        rv3Var.dismiss();
                        break;
                    default:
                        n01.u(rv3Var.s1, rv3Var.C1);
                        rv3Var.dismiss();
                        break;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.t1 = linearLayout2;
        linearLayout2.setVisibility(4);
        frameLayout2.addView(linearLayout2, que.e(-2, -1, 17));
        ImageView imageView = new ImageView(activity);
        this.w1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.ic_goinline);
        imageView.setContentDescription(sc6.M0(2131754803, null));
        imageView.setEnabled(false);
        imageView.setAlpha(0.5f);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        nrb.s(imageView, i4, null, mode);
        hf0 f02 = pqb.f0(pqb.w0(null, i5, false), 0, -1);
        jrb M2 = nrb.M(i5);
        imageView.setBackground(f02);
        nrb.j(imageView, f02, null, M2, null);
        linearLayout2.addView(imageView, que.d(48, 48.0f, 51, 0.0f, 0.0f, 4.0f, 0.0f));
        final byte b6 = 1;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: kv3
            public final /* synthetic */ rv3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b62 = b6;
                rv3 rv3Var = this.b;
                switch (b62) {
                    case 0:
                        rv3Var.dismiss();
                        break;
                    case 1:
                        nv3 nv3Var2 = rv3Var.l1;
                        og8 a = oc3.b().a();
                        if (a == null) {
                            if (rv3Var.r1.getVisibility() != 0) {
                                rv3Var.K0(nv3Var2, rv3Var.A1, rv3Var.B1);
                                if (rv3Var.x1) {
                                    nv3Var2.evaluateJavascript("hideControls();", null);
                                }
                                rv3Var.b.setTranslationY(0.0f);
                                rv3Var.H();
                                break;
                            }
                        } else {
                            a.b();
                            Objects.requireNonNull(view3);
                            gl.e3(new uc(view3, (byte) 2), 300L);
                            break;
                        }
                        break;
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", rv3Var.C1));
                        } catch (Exception e) {
                            yc4.g(e, true);
                        }
                        Activity activity2 = rv3Var.s1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new bv3((byte) 3));
                        }
                        rv3Var.dismiss();
                        break;
                    default:
                        n01.u(rv3Var.s1, rv3Var.C1);
                        rv3Var.dismiss();
                        break;
                }
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: kv3
            public final /* synthetic */ rv3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b62 = b3;
                rv3 rv3Var = this.b;
                switch (b62) {
                    case 0:
                        rv3Var.dismiss();
                        break;
                    case 1:
                        nv3 nv3Var2 = rv3Var.l1;
                        og8 a = oc3.b().a();
                        if (a == null) {
                            if (rv3Var.r1.getVisibility() != 0) {
                                rv3Var.K0(nv3Var2, rv3Var.A1, rv3Var.B1);
                                if (rv3Var.x1) {
                                    nv3Var2.evaluateJavascript("hideControls();", null);
                                }
                                rv3Var.b.setTranslationY(0.0f);
                                rv3Var.H();
                                break;
                            }
                        } else {
                            a.b();
                            Objects.requireNonNull(view3);
                            gl.e3(new uc(view3, (byte) 2), 300L);
                            break;
                        }
                        break;
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", rv3Var.C1));
                        } catch (Exception e) {
                            yc4.g(e, true);
                        }
                        Activity activity2 = rv3Var.s1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new bv3((byte) 3));
                        }
                        rv3Var.dismiss();
                        break;
                    default:
                        n01.u(rv3Var.s1, rv3Var.C1);
                        rv3Var.dismiss();
                        break;
                }
            }
        };
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_copy);
        imageView2.setContentDescription(sc6.M0(2131751719, null));
        nrb.s(imageView2, i4, null, mode);
        hf0 f03 = pqb.f0(pqb.w0(null, i5, false), 0, -1);
        jrb M3 = nrb.M(i5);
        imageView2.setBackground(f03);
        nrb.j(imageView2, f03, null, M3, null);
        linearLayout2.addView(imageView2, que.e(48, 48, 51));
        imageView2.setOnClickListener(onClickListener);
        TextView textView4 = new TextView(activity);
        this.u1 = textView4;
        textView4.setTextSize(1, 14.0f);
        nrb.X(textView4, i4, null);
        textView4.setGravity(17);
        textView4.setSingleLine(true);
        textView4.setEllipsize(truncateAt);
        hf0 f04 = pqb.f0(pqb.w0(null, i5, false), 0, -1);
        jrb M4 = nrb.M(i5);
        textView4.setBackground(f04);
        nrb.j(textView4, f04, null, M4, null);
        textView4.setPadding(gl.M(f), 0, gl.M(f), 0);
        textView4.setText(sc6.M0(2131751724, null).toUpperCase());
        textView4.setTypeface(gl.o());
        linearLayout.addView(textView4, que.e(-2, -1, 51));
        textView4.setOnClickListener(onClickListener);
        TextView textView5 = new TextView(activity);
        textView5.setTextSize(1, 14.0f);
        nrb.X(textView5, i4, null);
        textView5.setGravity(17);
        textView5.setSingleLine(true);
        textView5.setEllipsize(truncateAt);
        hf0 f05 = pqb.f0(pqb.w0(null, i5, false), 0, -1);
        jrb M5 = nrb.M(i5);
        textView5.setBackground(f05);
        nrb.j(textView5, f05, null, M5, null);
        textView5.setPadding(gl.M(f), 0, gl.M(f), 0);
        textView5.setText(sc6.M0(2131747517, null).toUpperCase());
        textView5.setTypeface(gl.o());
        linearLayout.addView(textView5, que.e(-2, -1, 51));
        final byte b7 = 3;
        textView5.setOnClickListener(new View.OnClickListener(this) { // from class: kv3
            public final /* synthetic */ rv3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b62 = b7;
                rv3 rv3Var = this.b;
                switch (b62) {
                    case 0:
                        rv3Var.dismiss();
                        break;
                    case 1:
                        nv3 nv3Var2 = rv3Var.l1;
                        og8 a = oc3.b().a();
                        if (a == null) {
                            if (rv3Var.r1.getVisibility() != 0) {
                                rv3Var.K0(nv3Var2, rv3Var.A1, rv3Var.B1);
                                if (rv3Var.x1) {
                                    nv3Var2.evaluateJavascript("hideControls();", null);
                                }
                                rv3Var.b.setTranslationY(0.0f);
                                rv3Var.H();
                                break;
                            }
                        } else {
                            a.b();
                            Objects.requireNonNull(view3);
                            gl.e3(new uc(view3, (byte) 2), 300L);
                            break;
                        }
                        break;
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", rv3Var.C1));
                        } catch (Exception e) {
                            yc4.g(e, true);
                        }
                        Activity activity2 = rv3Var.s1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new bv3((byte) 3));
                        }
                        rv3Var.dismiss();
                        break;
                    default:
                        n01.u(rv3Var.s1, rv3Var.C1);
                        rv3Var.dismiss();
                        break;
                }
            }
        });
        boolean z2 = e1d.a(str4) || e1d.a(str3);
        e1dVar.setVisibility(z2 ? 0 : 4);
        if (z2) {
            a1d a1dVar = e1dVar.g0;
            a1dVar.setVisibility(4);
            b = 0;
            a1dVar.d(false, false);
            e1dVar.j(true, false);
        } else {
            b = 0;
        }
        this.z0 = new pv3(this, z2);
        this.z1 = new lv3(b, a.b, this);
        String e = e1d.e(str4);
        if (e != null || !z2) {
            radialProgressView.setVisibility(b);
            nv3Var.setVisibility(b);
            linearLayout2.setVisibility(b);
            if (e != null) {
                view.setVisibility(b);
            }
            textView4.setVisibility(4);
            nv3Var.setKeepScreenOn(true);
            e1dVar.setVisibility(4);
            e1dVar.getControlsView().setVisibility(4);
            e1dVar.getTextureView().setVisibility(4);
            if (e1dVar.getTextureImageView() != null) {
                e1dVar.getTextureImageView().setVisibility(4);
            }
            if (e != null && "disabled".equals(ce7.s1(this.a).l4.Q0.f)) {
                imageView.setVisibility(8);
            }
        }
        boolean canDetectOrientation = this.z1.canDetectOrientation();
        lv3 lv3Var = this.z1;
        if (canDetectOrientation) {
            lv3Var.enable();
        } else {
            lv3Var.disable();
            this.z1 = null;
        }
        R1 = this;
    }

    public static void J0(e eVar, y57 y57Var, ye8 ye8Var, String str, String str2, String str3, String str4, int i, int i2, int i3, boolean z) {
        TLRPC.MessageMedia messageMedia;
        rv3 rv3Var = R1;
        if (rv3Var != null) {
            rv3Var.F0();
        }
        if (((y57Var == null || (messageMedia = y57Var.k.media) == null || messageMedia.webpage == null) ? null : e1d.e(str4)) != null) {
            PhotoViewer.q0().T1(null, eVar, null);
            PhotoViewer.q0().m1(y57Var, null, null, null, null, null, null, 0, ye8Var, null, 0L, 0L, 0L, true, null, Integer.valueOf(i3));
        } else {
            rv3 rv3Var2 = new rv3(eVar.getParentActivity(), str, str2, str3, str4, i, i2, i3);
            rv3Var2.i0 = z;
            rv3Var2.n = z;
            rv3Var2.show();
        }
    }

    @Override // nx0
    public final boolean D() {
        e1d e1dVar = this.m1;
        return (e1dVar.getVisibility() == 0 && e1dVar.U) ? false : true;
    }

    @Override // nx0
    public final boolean E() {
        return this.o1.getVisibility() != 0;
    }

    public final void E0() {
        og8 og8Var = this.M1;
        if (og8Var != null) {
            this.M1 = null;
            og8Var.a(new bm0((byte) 10));
            og8Var.h();
        }
    }

    public final void F0() {
        nv3 nv3Var = this.l1;
        if (nv3Var != null && nv3Var.getVisibility() == 0) {
            this.v1.removeView(nv3Var);
            nv3Var.stopLoading();
            nv3Var.loadUrl("about:blank");
            nv3Var.destroy();
        }
        og8 og8Var = this.M1;
        if (og8Var != null) {
            this.M1 = null;
            og8Var.b();
        }
        e1d e1dVar = this.m1;
        if (e1dVar != null) {
            e1dVar.b();
        }
        R1 = null;
        H();
    }

    public final void G0() {
        ImageView imageView;
        if (this.l1 == null || !I0()) {
            return;
        }
        if (this.N1 != this.l1) {
            e1d e1dVar = this.m1;
            if (!e1dVar.V || (imageView = e1dVar.e0) == null) {
                return;
            }
            imageView.callOnClick();
            return;
        }
        if (a.x) {
            try {
                this.s1.startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
            } catch (Throwable th) {
                yc4.g(th, true);
            }
        }
        if (this.x1) {
            this.l1.evaluateJavascript("showControls();", null);
        }
        ViewGroup viewGroup = (ViewGroup) this.l1.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.l1);
        }
        this.v1.addView(this.l1, 0, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (this.D1 ? 22 : 0) + 84));
        this.f0 = true;
        show();
        E0();
    }

    @Override // nx0
    public final void H() {
        super.H();
        lv3 lv3Var = this.z1;
        if (lv3Var != null) {
            lv3Var.disable();
            this.z1 = null;
        }
    }

    public final i89 H0(boolean z, float f) {
        og8 og8Var;
        um4 um4Var;
        RectF rectF = new RectF();
        if (z || (og8Var = this.M1) == null || (um4Var = og8Var.e) == null) {
            um4.k(rectF, 1000, Math.round(1000.0f / f));
        } else {
            um4Var.g(rectF);
        }
        i89 i89Var = new i89();
        i89Var.a = rectF.left;
        i89Var.b = rectF.top;
        i89Var.c = rectF.width();
        i89Var.d = rectF.height();
        return i89Var;
    }

    public final boolean I0() {
        og8 og8Var = this.M1;
        return og8Var != null && og8Var.g();
    }

    public final void K0(View view, int i, int i2) {
        og8 a = oc3.b().a();
        if (a != null) {
            a.b();
        }
        this.N1 = view;
        this.O1 = i;
        this.P1 = i2;
        og8 k = oc3.b().k(this.Q1);
        this.M1 = k;
        k.i(this.s1, null, true);
    }

    public final void L0() {
        e1d e1dVar = this.m1;
        View aspectRatioView = e1dVar.getAspectRatioView();
        int[] iArr = this.y1;
        aspectRatioView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] - Q();
        if (!e1dVar.f() && !this.I1) {
            TextureView textureView = e1dVar.getTextureView();
            textureView.setTranslationX(iArr[0]);
            textureView.setTranslationY(iArr[1]);
            ImageView textureImageView = e1dVar.getTextureImageView();
            if (textureImageView != null) {
                textureImageView.setTranslationX(iArr[0]);
                textureImageView.setTranslationY(iArr[1]);
            }
        }
        View controlsView = e1dVar.getControlsView();
        if (controlsView.getParent() == this.c) {
            controlsView.setTranslationY(iArr[1]);
        } else {
            controlsView.setTranslationY(0.0f);
        }
    }

    @Override // nx0
    public final void Z(Configuration configuration) {
        e1d e1dVar = this.m1;
        if (e1dVar.getVisibility() == 0 && e1dVar.x && !e1dVar.f()) {
            int i = configuration.orientation;
            boolean z = e1dVar.U;
            if (i == 2) {
                if (z || z) {
                    return;
                }
                e1dVar.U = true;
                e1dVar.m();
                e1dVar.l(false);
                return;
            }
            if (z && z) {
                e1dVar.U = false;
                e1dVar.m();
                e1dVar.l(false);
            }
        }
    }

    @Override // nx0
    public final void a0() {
        int i = this.J1;
        if (i != 0) {
            int i2 = i - 1;
            this.J1 = i2;
            if (i2 != 0) {
                this.c.invalidate();
                return;
            }
            e1d e1dVar = this.m1;
            TextureView textureView = e1dVar.d;
            ImageView imageView = e1dVar.e;
            if (imageView != null) {
                try {
                    int width = textureView.getWidth();
                    int height = textureView.getHeight();
                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                    Bitmap a = nc1.a(width, height);
                    e1dVar.h = a;
                    e1dVar.n.getBitmap(a);
                } catch (Throwable th) {
                    Bitmap bitmap = e1dVar.h;
                    if (bitmap != null) {
                        bitmap.recycle();
                        e1dVar.h = null;
                    }
                    yc4.g(th, true);
                }
                if (e1dVar.h != null) {
                    imageView.setVisibility(0);
                    imageView.setImageBitmap(e1dVar.h);
                } else {
                    imageView.setImageDrawable(null);
                }
            }
            E0();
        }
    }

    @Override // nx0
    public final void d0(float f) {
        L0();
    }

    @Override // nx0
    public final boolean h0(View view, int i, int i2, int i3, int i4) {
        if (view != this.m1.getControlsView()) {
            return false;
        }
        L0();
        return false;
    }

    @Override // nx0
    public final boolean i0(View view, int i, int i2) {
        e1d e1dVar = this.m1;
        if (view == e1dVar.getControlsView()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = e1dVar.getMeasuredWidth();
            layoutParams.height = e1dVar.getAspectRatioView().getMeasuredHeight() + (e1dVar.U ? 0 : gl.M(10.0f));
        }
        return false;
    }
}
