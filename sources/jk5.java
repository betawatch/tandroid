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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jk5 extends wz0 {
    public final /* synthetic */ byte O1 = 0;
    public final LinearLayout P1;
    public vjc Q1;

    public jk5(Activity activity, cyb cybVar, wy9 wy9Var) {
        super(activity, null, false, false, cybVar);
        G();
        this.q1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i = gyb.xi;
        paint.setColor(gyb.u0(i, cybVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        jb9 jb9Var = new jb9(getContext());
        jb9Var.setScaleType(ImageView.ScaleType.CENTER);
        jb9Var.setImageResource(R.drawable.large_ads_info);
        jb9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable H = gyb.H(bm.M(80.0f), gyb.u0(i, cybVar));
        ezb M = izb.M(i);
        jb9Var.setBackground(H);
        izb.j(jb9Var, H, M, null, cybVar);
        frameLayout.addView(jb9Var, l3f.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, l3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(ki6.M0(2131745465, null));
        textView.setTypeface(bm.o());
        int i2 = gyb.A6;
        izb.X(textView, i2, cybVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, l3f.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(ki6.M0(2131745466, null));
        izb.X(textView2, i2, cybVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, l3f.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new m09(this, activity, R.drawable.menu_privacy, ki6.M0(2131745473, null), (CharSequence) ki6.M0(2131745474, null)), l3f.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = ilc.h(this.a).p();
        linearLayout.addView(new m09(this, activity, R.drawable.menu_feature_noads, ki6.M0(2131745470, null), (CharSequence) bm.G2(bm.Q2(ki6.M0(p ? 2131745471 : 2131745472, null), -1, 0, new ky6((Object) this, p, (Object) wy9Var, (byte) 22), null), true)), l3f.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        izb.h(gyb.X6, cybVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(bm.M(24.0f), bm.M(20.0f), bm.M(24.0f), bm.M(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(ki6.M0(2131745467, null));
        textView3.setTypeface(bm.o());
        izb.X(textView3, i2, cybVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, l3f.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder J2 = bm.J2(bm.V2(ki6.M0(2131745468, null)), bm.G2(bm.Q2(ki6.M0(2131745469, null), -1, 0, new du9(this, (byte) 12), null), true), "%1$s");
        id6 id6Var = new id6(activity, null);
        id6Var.setText(J2);
        izb.X(id6Var, i2, cybVar);
        izb.G(id6Var, gyb.Rc, cybVar);
        id6Var.setTextSize(1, 14.0f);
        id6Var.setGravity(1);
        id6Var.setLineSpacing(bm.M(2.0f), 1.0f);
        linearLayout.addView(id6Var, l3f.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        izb.X(textView4, gyb.Bi, cybVar);
        textView4.setTypeface(bm.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(ki6.M0(2131745464, null));
        zv9 e = yxb.e(gyb.u0(i, cybVar), 24.0f);
        ezb M2 = izb.M(i);
        ezb e2 = izb.e(i);
        textView4.setBackground(e);
        izb.j(textView4, e, M2, e2, cybVar);
        textView4.setOnClickListener(new su8(this, (byte) 17));
        linearLayout.addView(textView4, l3f.t(-1, 48, 0, 14, 22, 14, 14));
        this.Q1.O(false);
    }

    public static l09 T0(Activity activity, TLObject tLObject, int i) {
        l09 l09Var = new l09(activity);
        l09Var.setRoundRadius(i / 2);
        ad0 ad0Var = new ad0((cyb) null);
        ad0Var.k(tLObject);
        l09Var.setImageDrawable(ad0Var);
        l09Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return l09Var;
    }

    public static jk5 U0(Context context, e eVar, cyb cybVar, y0 y0Var) {
        jk5 jk5Var = new jk5(context, cybVar, y0Var);
        if (eVar == null) {
            jk5Var.show();
            return jk5Var;
        }
        if (eVar.getParentActivity() != null) {
            eVar.showDialog(jk5Var);
        }
        return jk5Var;
    }

    public static void V0(gw1 gw1Var, cyb cybVar, Context context) {
        U0(context, gw1Var, cybVar, null);
    }

    @Override // wz0
    public final fg9 B0(gg9 gg9Var) {
        switch (this.O1) {
            case 0:
                vjc vjcVar = new vjc(this.j1, getContext(), this.a, 0, true, new jy4((Object) this, (byte) 10), this.H0);
                this.Q1 = vjcVar;
                vjcVar.r = false;
                return vjcVar;
            case 1:
                vjc vjcVar2 = new vjc(gg9Var, getContext(), this.a, 0, true, new ir8(this, (byte) 12), this.H0);
                this.Q1 = vjcVar2;
                return vjcVar2;
            case 2:
                vjc vjcVar3 = new vjc(gg9Var, getContext(), this.a, 0, true, new ir8(this, (byte) 17), this.H0);
                this.Q1 = vjcVar3;
                return vjcVar3;
            default:
                ha4 ha4Var = new ha4(gg9Var, getContext(), this.a, 0, true, new la2(this, (byte) 28), this.H0, (byte) 0);
                this.Q1 = ha4Var;
                return ha4Var;
        }
    }

    @Override // wz0
    public final CharSequence E0() {
        switch (this.O1) {
            case 0:
                return "";
            case 1:
                return ki6.M0(2131754939, null);
            case 2:
                return ki6.M0(2131754939, null);
            default:
                return ki6.M0(2131750819, null);
        }
    }

    public jk5(Context context) {
        super(context, null, false, false, null);
        this.q1 = 0.1f;
        G();
        gg9 gg9Var = this.j1;
        int i = this.s0;
        gg9Var.setPadding(i, 0, i, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        s8b s8bVar = new s8b(context, 70, 0);
        frameLayout.addView(s8bVar, l3f.c(-1.0f, -1));
        jx4 jx4Var = new jx4(context, 1, 2);
        zw4 zw4Var = jx4Var.b;
        zw4Var.z = gyb.Ok;
        zw4Var.A = gyb.Pk;
        zw4Var.b();
        jx4Var.setStarParticlesView(s8bVar);
        frameLayout.addView(jx4Var, l3f.d(uv7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        jx4Var.setPaused(false);
        linearLayout.addView(frameLayout, l3f.c(150.0f, -1));
        TextView textView = new TextView(context);
        zu2.r(textView, 1, 20.0f);
        int i2 = gyb.d5;
        izb.X(textView, i2, this.H0);
        ss9.p(textView, 17, null, 2131750819);
        TextView m = ft8.m(linearLayout, textView, l3f.t(-2, -2, 1, 0, 2, 0, 0), context);
        m.setTextSize(1, 14.0f);
        izb.X(m, i2, this.H0);
        ss9.p(m, 17, null, 2131750818);
        linearLayout.addView(m, l3f.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        o61 o61Var = new o61(this.H0, context, true);
        o61Var.i(ki6.M0(2131750828, null), false, true);
        o61Var.setOnClickListener(new vh3(this, (byte) 10));
        frameLayout2.addView(o61Var, l3f.d(-1, 48.0f, uv7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        int i3 = this.s0;
        frameLayout2.setPadding(i3, 0, i3, 0);
        izb.h(gyb.b5, null, frameLayout2);
        this.b.addView(frameLayout2, l3f.e(-1, -2, 87));
        ((ha4) this.Q1).O(false);
    }

    public jk5(Activity activity, cyb cybVar, TLRPC.User user, TLObject tLObject, pf2 pf2Var) {
        super(activity, null, false, false, 1, cybVar);
        G();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        l09 T0 = T0(activity, user, bm.M(60.0f));
        l09 T02 = T0(activity, tLObject, bm.M(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.msg_arrow_avatar);
        izb.s(imageView, gyb.t6, cybVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(T0, l3f.o(60, 60));
        linearLayout2.addView(imageView, l3f.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(T02, l3f.o(60, 60));
        frameLayout.addView(linearLayout2, l3f.e(-2, -2, 17));
        linearLayout.addView(frameLayout, l3f.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setText(ki6.M0(2131749090, null));
        textView.setTextSize(1, 20.0f);
        int i = gyb.A6;
        izb.X(textView, i, cybVar);
        linearLayout.addView(textView, l3f.t(-1, -2, 17, 20, 0, 20, 6));
        String t = si3.t(user);
        String t2 = si3.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        ss9.q(null, null, 2131749091, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        izb.X(textView2, i, cybVar);
        textView2.setLineSpacing(bm.M(2.66f), 1.0f);
        linearLayout.addView(textView2, l3f.t(-1, -2, 17, 24, 0, 24, 29));
        o61 o61Var = new o61(cybVar, activity, true);
        o61Var.f();
        o61Var.i(ki6.a0(null, null, 2131749089, t2), false, true);
        o61Var.setOnClickListener(new eh3(this, pf2Var, (byte) 29));
        linearLayout.addView(o61Var, l3f.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        o61 o61Var2 = new o61(cybVar, activity, true);
        o61Var2.f();
        o61Var2.e();
        o61Var2.i(ki6.a0(null, null, 2131749092, t), false, true);
        o61Var2.setOnClickListener(new tg5(this, (byte) 10));
        linearLayout.addView(o61Var2, l3f.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        gg9 gg9Var = this.j1;
        int i2 = this.s0;
        gg9Var.setPadding(i2, 0, i2, 0);
        this.Q1.O(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk5(Context context, cyb cybVar, y0 y0Var) {
        super(context, null, false, false, cybVar);
        cyb cybVar2;
        final byte b = 1;
        G();
        this.q1 = 0.2f;
        new Paint(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        final byte b2 = 0;
        linearLayout.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(new ta6(context, context), l3f.d(84, 84.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.ic_close_white);
        izb.s(imageView, gyb.g6, null, PorterDuff.Mode.SRC_IN);
        int i = gyb.c6;
        imageView.setBackground(gyb.c0(gyb.u0(i, cybVar), 1, -1));
        imageView.setContentDescription(ki6.M0(2131752000, null));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: nn9
            public final /* synthetic */ jk5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                jk5 jk5Var = this.b;
                switch (b3) {
                    case 0:
                        jk5Var.dismiss();
                        break;
                    default:
                        jk5Var.dismiss();
                        v11.u(jk5Var.getContext(), ki6.M0(2131746260, null));
                        break;
                }
            }
        });
        frameLayout.addView(imageView, l3f.d(40, 40.0f, 53, 0.0f, 8.0f, 6.0f, 0.0f));
        if (y0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
            imageView2.setContentDescription(ki6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            izb.s(imageView2, gyb.l5, null, PorterDuff.Mode.SRC_ATOP);
            zv9 c0 = gyb.c0(gyb.v0(null, i, false), 1, -1);
            ezb M = izb.M(i);
            imageView2.setBackground(c0);
            izb.j(imageView2, c0, null, M, null);
            cybVar2 = cybVar;
            imageView2.setOnClickListener(new wg((Object) this, (Object) y0Var, (Object) cybVar, (Object) imageView2, (byte) 17));
            frameLayout.addView(imageView2, l3f.d(24, 24.0f, 53, 12.0f, 16.0f, 52.0f, 12.0f));
        } else {
            cybVar2 = cybVar;
        }
        linearLayout.addView(frameLayout, l3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, uv7.q1));
        TextView textView = new TextView(context);
        textView.setText(ki6.M0(2131754335, null));
        textView.setTypeface(bm.o());
        izb.X(textView, gyb.A6, cybVar2);
        textView.setTextSize(1, 22.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, l3f.t(-2, -2, 1, 22, 14, 22, 0));
        String M0 = ki6.M0(2131754337, null);
        int i2 = gyb.k6;
        linearLayout.addView(new m09(this, context, R.drawable.ads_info_lock, ki6.M0(2131754336, null), bm.Q2(M0, i2, 0, new Runnable(this) { // from class: on9
            public final /* synthetic */ jk5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                jk5 jk5Var = this.b;
                switch (b3) {
                    case 0:
                        jk5Var.dismiss();
                        v11.u(jk5Var.getContext(), ki6.M0(2131746425, null));
                        break;
                    default:
                        jk5Var.dismiss();
                        v11.u(jk5Var.getContext(), ki6.M0(2131746260, null));
                        break;
                }
            }
        }, null)), l3f.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
        linearLayout.addView(new m09(this, context, R.drawable.ads_info_target, ki6.M0(2131754338, null), ki6.M0(2131754339, null)), l3f.q(-1, -2, 0.0f, 0, 0, 18, 0, 0));
        linearLayout.addView(new m09(this, context, R.drawable.ads_info_rocket, ki6.M0(2131754340, null), bm.Q2(ki6.M0(2131754341, null), i2, 0, new Runnable(this) { // from class: on9
            public final /* synthetic */ jk5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                jk5 jk5Var = this.b;
                switch (b3) {
                    case 0:
                        jk5Var.dismiss();
                        v11.u(jk5Var.getContext(), ki6.M0(2131746425, null));
                        break;
                    default:
                        jk5Var.dismiss();
                        v11.u(jk5Var.getContext(), ki6.M0(2131746260, null));
                        break;
                }
            }
        }, null)), l3f.q(-1, -2, 0.0f, 0, 0, 18, 0, 8));
        float[] fArr = {1.0f};
        pn9 pn9Var = new pn9(context, cybVar2, fArr);
        o61 i3 = n4c.i(24, cybVar2, context, true);
        i3.i(ki6.M0(2131754342, null), false, true);
        i3.setOnClickListener(new View.OnClickListener(this) { // from class: nn9
            public final /* synthetic */ jk5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                jk5 jk5Var = this.b;
                switch (b3) {
                    case 0:
                        jk5Var.dismiss();
                        break;
                    default:
                        jk5Var.dismiss();
                        v11.u(jk5Var.getContext(), ki6.M0(2131746260, null));
                        break;
                }
            }
        });
        pn9Var.addView(i3, l3f.d(-1, 48.0f, 87, 14.0f, 0.0f, 14.0f, 12.0f));
        int i4 = this.s0;
        pn9Var.setPadding(i4, 0, i4, 0);
        this.b.addView(pn9Var, l3f.e(-1, 84, 87));
        gg9 gg9Var = this.j1;
        gg9Var.setPadding(gg9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), bm.M(76.0f));
        this.j1.setClipToPadding(false);
        xa8 xa8Var = new xa8((Object) this, (Object) fArr, (Object) pn9Var, (byte) 29);
        this.j1.k(new cp7(xa8Var, (byte) 17));
        this.j1.addOnLayoutChangeListener(new bm1(xa8Var, (byte) 8));
        this.Q1.O(false);
    }
}
