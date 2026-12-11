// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jj5 extends wz0 {
    public final /* synthetic */ byte O1 = 2;
    public final LinearLayout P1;
    public rhc Q1;

    public jj5(Activity activity, ewb ewbVar, nx9 nx9Var) {
        super(activity, null, false, false, ewbVar);
        F();
        this.q1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i = jwb.Di;
        paint.setColor(jwb.w0(i, ewbVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setPadding(am.M(6.0f) + this.s0, 0, am.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        ca9 ca9Var = new ca9(getContext());
        ca9Var.setScaleType(ImageView.ScaleType.CENTER);
        ca9Var.setImageResource(R.drawable.large_ads_info);
        ca9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable K = jwb.K(am.M(80.0f), jwb.w0(i, ewbVar));
        dxb M = hxb.M(i);
        ca9Var.setBackground(K);
        hxb.j(ca9Var, K, M, null, ewbVar);
        frameLayout.addView(ca9Var, b1f.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, b1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(jh6.M0(2131745481, null));
        textView.setTypeface(am.o());
        int i2 = jwb.G6;
        hxb.X(textView, i2, ewbVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, b1f.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(jh6.M0(2131745482, null));
        hxb.X(textView2, i2, ewbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, b1f.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new dz8(this, activity, R.drawable.menu_privacy, jh6.M0(2131745489, null), (CharSequence) jh6.M0(2131745490, null)), b1f.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = djc.h(this.a).p();
        linearLayout.addView(new dz8(this, activity, R.drawable.menu_feature_noads, jh6.M0(2131745486, null), (CharSequence) am.G2(am.Q2(jh6.M0(p ? 2131745487 : 2131745488, null), -1, 0, new jx6((Object) this, p, (Object) nx9Var, (byte) 22), null), true)), b1f.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        hxb.h(jwb.d7, ewbVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(am.M(24.0f), am.M(20.0f), am.M(24.0f), am.M(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(jh6.M0(2131745483, null));
        textView3.setTypeface(am.o());
        hxb.X(textView3, i2, ewbVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, b1f.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder J2 = am.J2(am.V2(jh6.M0(2131745484, null)), am.G2(am.Q2(jh6.M0(2131745485, null), -1, 0, new mw9(this, (byte) 8), null), true), "%1$s");
        hc6 hc6Var = new hc6(activity, null);
        hc6Var.setText(J2);
        hxb.X(hc6Var, i2, ewbVar);
        hxb.G(hc6Var, jwb.Xc, ewbVar);
        hc6Var.setTextSize(1, 14.0f);
        hc6Var.setGravity(1);
        hc6Var.setLineSpacing(am.M(2.0f), 1.0f);
        linearLayout.addView(hc6Var, b1f.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        hxb.X(textView4, jwb.Hi, ewbVar);
        textView4.setTypeface(am.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(jh6.M0(2131745480, null));
        pg0 e = awb.e(jwb.w0(i, ewbVar), 24.0f);
        dxb M2 = hxb.M(i);
        dxb e2 = hxb.e(i);
        textView4.setBackground(e);
        hxb.j(textView4, e, M2, e2, ewbVar);
        textView4.setOnClickListener(new mt8(this, (byte) 18));
        linearLayout.addView(textView4, b1f.t(-1, 48, 0, 14, 22, 14, 14));
        this.Q1.O(false);
    }

    public static cz8 T0(Activity activity, TLObject tLObject, int i) {
        cz8 cz8Var = new cz8(activity);
        cz8Var.setRoundRadius(i / 2);
        zc0 zc0Var = new zc0((ewb) null);
        zc0Var.k(tLObject);
        cz8Var.setImageDrawable(zc0Var);
        cz8Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return cz8Var;
    }

    public static jj5 U0(Context context, e eVar, ewb ewbVar, y0 y0Var) {
        jj5 jj5Var = new jj5(context, ewbVar, y0Var);
        if (eVar == null) {
            jj5Var.show();
            return jj5Var;
        }
        if (eVar.getParentActivity() != null) {
            eVar.showDialog(jj5Var);
        }
        return jj5Var;
    }

    public static void V0(hw1 hw1Var, ewb ewbVar, Context context) {
        U0(context, hw1Var, ewbVar, null);
    }

    @Override // wz0
    public final xe9 B0(ye9 ye9Var) {
        switch (this.O1) {
            case 0:
                rhc rhcVar = new rhc(this.j1, getContext(), this.a, 0, true, new qx4((Object) this, (byte) 10), this.H0);
                this.Q1 = rhcVar;
                rhcVar.r = false;
                return rhcVar;
            case 1:
                rhc rhcVar2 = new rhc(ye9Var, getContext(), this.a, 0, true, new cq8(this, (byte) 12), this.H0);
                this.Q1 = rhcVar2;
                return rhcVar2;
            case 2:
                rhc rhcVar3 = new rhc(ye9Var, getContext(), this.a, 0, true, new cq8(this, (byte) 17), this.H0);
                this.Q1 = rhcVar3;
                return rhcVar3;
            default:
                q94 q94Var = new q94(ye9Var, getContext(), this.a, 0, true, new ia2(this, (byte) 28), this.H0, (byte) 0);
                this.Q1 = q94Var;
                return q94Var;
        }
    }

    @Override // wz0
    public final CharSequence E0() {
        switch (this.O1) {
            case 0:
                return "";
            case 1:
                return jh6.M0(2131754939, null);
            case 2:
                return jh6.M0(2131754939, null);
            default:
                return jh6.M0(2131750819, null);
        }
    }

    public jj5(Context context) {
        super(context, null, false, false, null);
        this.q1 = 0.1f;
        F();
        ye9 ye9Var = this.j1;
        int i = this.s0;
        ye9Var.setPadding(i, 0, i, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        z6b z6bVar = new z6b(context, 70, 0);
        frameLayout.addView(z6bVar, b1f.c(-1.0f, -1));
        rw4 rw4Var = new rw4(context, 1, 2);
        hw4 hw4Var = rw4Var.b;
        hw4Var.z = jwb.Uk;
        hw4Var.A = jwb.Vk;
        hw4Var.b();
        rw4Var.setStarParticlesView(z6bVar);
        frameLayout.addView(rw4Var, b1f.d(ru7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        rw4Var.setPaused(false);
        linearLayout.addView(frameLayout, b1f.c(150.0f, -1));
        TextView textView = new TextView(context);
        ku2.s(textView, 1, 20.0f);
        int i2 = jwb.j5;
        hxb.X(textView, i2, this.H0);
        gp9.q(textView, 17, null, 2131750819);
        TextView m = zr8.m(linearLayout, textView, b1f.t(-2, -2, 1, 0, 2, 0, 0), context);
        m.setTextSize(1, 14.0f);
        hxb.X(m, i2, this.H0);
        gp9.q(m, 17, null, 2131750818);
        linearLayout.addView(m, b1f.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        l61 l61Var = new l61(this.H0, context, true);
        l61Var.i(jh6.M0(2131750828, null), false, true);
        l61Var.setOnClickListener(new jh3(this, (byte) 10));
        frameLayout2.addView(l61Var, b1f.d(-1, 48.0f, ru7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        int i3 = this.s0;
        frameLayout2.setPadding(i3, 0, i3, 0);
        hxb.h(jwb.h5, null, frameLayout2);
        this.b.addView(frameLayout2, b1f.e(-1, -2, 87));
        ((q94) this.Q1).O(false);
    }

    public jj5(Activity activity, ewb ewbVar, TLRPC.User user, TLObject tLObject, gf2 gf2Var) {
        super(activity, null, false, false, 1, ewbVar);
        F();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        cz8 T0 = T0(activity, user, am.M(60.0f));
        cz8 T02 = T0(activity, tLObject, am.M(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.msg_arrow_avatar);
        hxb.s(imageView, jwb.z6, ewbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(T0, b1f.o(60, 60));
        linearLayout2.addView(imageView, b1f.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(T02, b1f.o(60, 60));
        frameLayout.addView(linearLayout2, b1f.e(-2, -2, 17));
        linearLayout.addView(frameLayout, b1f.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(am.o());
        textView.setGravity(17);
        textView.setText(jh6.M0(2131749099, null));
        textView.setTextSize(1, 20.0f);
        int i = jwb.G6;
        hxb.X(textView, i, ewbVar);
        linearLayout.addView(textView, b1f.t(-1, -2, 17, 20, 0, 20, 6));
        String t = fi3.t(user);
        String t2 = fi3.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        gp9.r(null, null, 2131749100, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        hxb.X(textView2, i, ewbVar);
        textView2.setLineSpacing(am.M(2.66f), 1.0f);
        linearLayout.addView(textView2, b1f.t(-1, -2, 17, 24, 0, 24, 29));
        l61 l61Var = new l61(ewbVar, activity, true);
        l61Var.f();
        l61Var.i(jh6.a0(null, null, 2131749098, t2), false, true);
        l61Var.setOnClickListener(new sg3(this, gf2Var, (byte) 29));
        linearLayout.addView(l61Var, b1f.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        l61 l61Var2 = new l61(ewbVar, activity, true);
        l61Var2.f();
        l61Var2.e();
        l61Var2.i(jh6.a0(null, null, 2131749101, t), false, true);
        l61Var2.setOnClickListener(new tf5(this, (byte) 10));
        linearLayout.addView(l61Var2, b1f.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        ye9 ye9Var = this.j1;
        int i2 = this.s0;
        ye9Var.setPadding(i2, 0, i2, 0);
        this.Q1.O(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj5(Context context, ewb ewbVar, y0 y0Var) {
        super(context, null, false, false, ewbVar);
        ewb ewbVar2;
        final byte b = 1;
        F();
        this.q1 = 0.2f;
        new Paint(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        final byte b2 = 0;
        linearLayout.setPadding(am.M(6.0f) + this.s0, 0, am.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(new s96(context, context), b1f.d(84, 84.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.ic_close_white);
        hxb.s(imageView, jwb.m6, null, PorterDuff.Mode.SRC_IN);
        int i = jwb.i6;
        imageView.setBackground(jwb.f0(jwb.w0(i, ewbVar), 1, -1));
        imageView.setContentDescription(jh6.M0(2131752000, null));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: dm9
            public final /* synthetic */ jj5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                jj5 jj5Var = this.b;
                switch (b3) {
                    case 0:
                        jj5Var.dismiss();
                        break;
                    default:
                        jj5Var.dismiss();
                        v11.u(jj5Var.getContext(), jh6.M0(2131746276, null));
                        break;
                }
            }
        });
        frameLayout.addView(imageView, b1f.d(40, 40.0f, 53, 0.0f, 8.0f, 6.0f, 0.0f));
        if (y0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
            imageView2.setContentDescription(jh6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            hxb.s(imageView2, jwb.r5, null, PorterDuff.Mode.SRC_ATOP);
            pg0 f0 = jwb.f0(jwb.x0(null, i, false), 1, -1);
            dxb M = hxb.M(i);
            imageView2.setBackground(f0);
            hxb.j(imageView2, f0, null, M, null);
            ewbVar2 = ewbVar;
            imageView2.setOnClickListener(new vg((Object) this, (Object) y0Var, (Object) ewbVar, (Object) imageView2, (byte) 17));
            frameLayout.addView(imageView2, b1f.d(24, 24.0f, 53, 12.0f, 16.0f, 52.0f, 12.0f));
        } else {
            ewbVar2 = ewbVar;
        }
        linearLayout.addView(frameLayout, b1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, ru7.q1));
        TextView textView = new TextView(context);
        textView.setText(jh6.M0(2131754335, null));
        textView.setTypeface(am.o());
        hxb.X(textView, jwb.G6, ewbVar2);
        textView.setTextSize(1, 22.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, b1f.t(-2, -2, 1, 22, 14, 22, 0));
        String M0 = jh6.M0(2131754337, null);
        int i2 = jwb.q6;
        linearLayout.addView(new dz8(this, context, R.drawable.ads_info_lock, jh6.M0(2131754336, null), am.Q2(M0, i2, 0, new Runnable(this) { // from class: em9
            public final /* synthetic */ jj5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                jj5 jj5Var = this.b;
                switch (b3) {
                    case 0:
                        jj5Var.dismiss();
                        v11.u(jj5Var.getContext(), jh6.M0(2131746441, null));
                        break;
                    default:
                        jj5Var.dismiss();
                        v11.u(jj5Var.getContext(), jh6.M0(2131746276, null));
                        break;
                }
            }
        }, null)), b1f.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
        linearLayout.addView(new dz8(this, context, R.drawable.ads_info_target, jh6.M0(2131754338, null), jh6.M0(2131754339, null)), b1f.q(-1, -2, 0.0f, 0, 0, 18, 0, 0));
        linearLayout.addView(new dz8(this, context, R.drawable.ads_info_rocket, jh6.M0(2131754340, null), am.Q2(jh6.M0(2131754341, null), i2, 0, new Runnable(this) { // from class: em9
            public final /* synthetic */ jj5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                jj5 jj5Var = this.b;
                switch (b3) {
                    case 0:
                        jj5Var.dismiss();
                        v11.u(jj5Var.getContext(), jh6.M0(2131746441, null));
                        break;
                    default:
                        jj5Var.dismiss();
                        v11.u(jj5Var.getContext(), jh6.M0(2131746276, null));
                        break;
                }
            }
        }, null)), b1f.q(-1, -2, 0.0f, 0, 0, 18, 0, 8));
        float[] fArr = {1.0f};
        fm9 fm9Var = new fm9(context, ewbVar2, fArr);
        l61 i3 = gwb.i(24, ewbVar2, context, true);
        i3.i(jh6.M0(2131754342, null), false, true);
        i3.setOnClickListener(new View.OnClickListener(this) { // from class: dm9
            public final /* synthetic */ jj5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                jj5 jj5Var = this.b;
                switch (b3) {
                    case 0:
                        jj5Var.dismiss();
                        break;
                    default:
                        jj5Var.dismiss();
                        v11.u(jj5Var.getContext(), jh6.M0(2131746276, null));
                        break;
                }
            }
        });
        fm9Var.addView(i3, b1f.d(-1, 48.0f, 87, 14.0f, 0.0f, 14.0f, 12.0f));
        int i4 = this.s0;
        fm9Var.setPadding(i4, 0, i4, 0);
        this.b.addView(fm9Var, b1f.e(-1, 84, 87));
        ye9 ye9Var = this.j1;
        ye9Var.setPadding(ye9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), am.M(76.0f));
        this.j1.setClipToPadding(false);
        p98 p98Var = new p98((Object) this, (Object) fArr, (Object) fm9Var, (byte) 27);
        this.j1.j(new ao7(p98Var, (byte) 17));
        this.j1.addOnLayoutChangeListener(new yl1(p98Var, (byte) 9));
        this.Q1.O(false);
    }
}
