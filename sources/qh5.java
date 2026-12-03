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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qh5 extends lz0 {
    public final /* synthetic */ byte O1 = 0;
    public final LinearLayout P1;
    public kfc Q1;

    public qh5(Activity activity, rtb rtbVar, zo9 zo9Var) {
        super(activity, null, false, false, rtbVar);
        F();
        this.q1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i = wtb.Fi;
        paint.setColor(wtb.v0(i, rtbVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setPadding(ol.M(6.0f) + this.s0, 0, ol.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        n79 n79Var = new n79(getContext());
        n79Var.setScaleType(ImageView.ScaleType.CENTER);
        n79Var.setImageResource(R.drawable.large_ads_info);
        n79Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable K = wtb.K(ol.M(80.0f), wtb.v0(i, rtbVar));
        qub M = uub.M(i);
        n79Var.setBackground(K);
        uub.j(n79Var, K, M, null, rtbVar);
        frameLayout.addView(n79Var, sye.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(of6.M0(2131745540, null));
        textView.setTypeface(ol.o());
        int i2 = wtb.G6;
        uub.X(textView, i2, rtbVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, sye.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(of6.M0(2131745541, null));
        uub.X(textView2, i2, rtbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, sye.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new rw8(this, activity, R.drawable.menu_privacy, of6.M0(2131745548, null), (CharSequence) of6.M0(2131745549, null)), sye.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = xgc.h(this.a).p();
        linearLayout.addView(new rw8(this, activity, R.drawable.menu_feature_noads, of6.M0(2131745545, null), (CharSequence) ol.E2(ol.O2(of6.M0(p ? 2131745546 : 2131745547, null), -1, 0, new rv6((Object) this, p, (Object) zo9Var, (byte) 21), null), true)), sye.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        uub.h(wtb.d7, rtbVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(ol.M(24.0f), ol.M(20.0f), ol.M(24.0f), ol.M(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(of6.M0(2131745542, null));
        textView3.setTypeface(ol.o());
        uub.X(textView3, i2, rtbVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, sye.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder H2 = ol.H2(ol.T2(of6.M0(2131745543, null)), ol.E2(ol.O2(of6.M0(2131745544, null), -1, 0, new ta9(this, (byte) 29), null), true), "%1$s");
        ma6 ma6Var = new ma6(activity, null);
        ma6Var.setText(H2);
        uub.X(ma6Var, i2, rtbVar);
        uub.G(ma6Var, wtb.Xc, rtbVar);
        ma6Var.setTextSize(1, 14.0f);
        ma6Var.setGravity(1);
        ma6Var.setLineSpacing(ol.M(2.0f), 1.0f);
        linearLayout.addView(ma6Var, sye.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        uub.X(textView4, wtb.Ji, rtbVar);
        textView4.setTypeface(ol.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(of6.M0(2131745539, null));
        eg0 e = ntb.e(wtb.v0(i, rtbVar), 24.0f);
        qub M2 = uub.M(i);
        qub e2 = uub.e(i);
        textView4.setBackground(e);
        uub.j(textView4, e, M2, e2, rtbVar);
        textView4.setOnClickListener(new ws8(this, (byte) 14));
        linearLayout.addView(textView4, sye.t(-1, 48, 0, 14, 22, 14, 14));
        this.Q1.O(false);
    }

    public static qw8 T0(Activity activity, TLObject tLObject, int i) {
        qw8 qw8Var = new qw8(activity);
        qw8Var.setRoundRadius(i / 2);
        oc0 oc0Var = new oc0((rtb) null);
        oc0Var.k(tLObject);
        qw8Var.setImageDrawable(oc0Var);
        qw8Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return qw8Var;
    }

    public static qh5 U0(Context context, e eVar, rtb rtbVar, y0 y0Var) {
        qh5 qh5Var = new qh5(context, rtbVar, y0Var);
        if (eVar == null) {
            qh5Var.show();
            return qh5Var;
        }
        if (eVar.getParentActivity() != null) {
            eVar.showDialog(qh5Var);
        }
        return qh5Var;
    }

    public static void V0(bw1 bw1Var, rtb rtbVar, Context context) {
        U0(context, bw1Var, rtbVar, null);
    }

    @Override // lz0
    public final kc9 B0(lc9 lc9Var) {
        switch (this.O1) {
            case 0:
                kfc kfcVar = new kfc(this.j1, getContext(), this.a, 0, true, new yw4((Object) this, (byte) 10), this.H0);
                this.Q1 = kfcVar;
                kfcVar.r = false;
                return kfcVar;
            case 1:
                kfc kfcVar2 = new kfc(lc9Var, getContext(), this.a, 0, true, new qn8(this, (byte) 11), this.H0);
                this.Q1 = kfcVar2;
                return kfcVar2;
            case 2:
                kfc kfcVar3 = new kfc(lc9Var, getContext(), this.a, 0, true, new qn8(this, (byte) 16), this.H0);
                this.Q1 = kfcVar3;
                return kfcVar3;
            default:
                j94 j94Var = new j94(lc9Var, getContext(), this.a, 0, true, new ba2(this, (byte) 28), this.H0, (byte) 0);
                this.Q1 = j94Var;
                return j94Var;
        }
    }

    @Override // lz0
    public final CharSequence E0() {
        switch (this.O1) {
            case 0:
                return "";
            case 1:
                return of6.M0(2131754939, null);
            case 2:
                return of6.M0(2131754939, null);
            default:
                return of6.M0(2131750817, null);
        }
    }

    public qh5(Context context) {
        super(context, null, false, false, null);
        this.q1 = 0.1f;
        F();
        lc9 lc9Var = this.j1;
        int i = this.s0;
        lc9Var.setPadding(i, 0, i, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        l4b l4bVar = new l4b(context, 70, 0);
        frameLayout.addView(l4bVar, sye.c(-1.0f, -1));
        zv4 zv4Var = new zv4(context, 1, 2);
        pv4 pv4Var = zv4Var.b;
        pv4Var.z = wtb.Wk;
        pv4Var.A = wtb.Xk;
        pv4Var.b();
        zv4Var.setStarParticlesView(l4bVar);
        frameLayout.addView(zv4Var, sye.d(ds7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        zv4Var.setPaused(false);
        linearLayout.addView(frameLayout, sye.c(150.0f, -1));
        TextView textView = new TextView(context);
        wt2.t(textView, 1, 20.0f);
        int i2 = wtb.j5;
        uub.X(textView, i2, this.H0);
        cn9.q(textView, 17, null, 2131750817);
        TextView m = np8.m(linearLayout, textView, sye.t(-2, -2, 1, 0, 2, 0, 0), context);
        m.setTextSize(1, 14.0f);
        uub.X(m, i2, this.H0);
        cn9.q(m, 17, null, 2131750816);
        linearLayout.addView(m, sye.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        a61 a61Var = new a61(this.H0, context, true);
        a61Var.i(of6.M0(2131750826, null), false, true);
        a61Var.setOnClickListener(new kj3(this, (byte) 9));
        frameLayout2.addView(a61Var, sye.d(-1, 48.0f, ds7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        int i3 = this.s0;
        frameLayout2.setPadding(i3, 0, i3, 0);
        uub.h(wtb.h5, null, frameLayout2);
        this.b.addView(frameLayout2, sye.e(-1, -2, 87));
        ((j94) this.Q1).O(false);
    }

    public qh5(Activity activity, rtb rtbVar, TLRPC.User user, TLObject tLObject, ye2 ye2Var) {
        super(activity, null, false, false, 1, rtbVar);
        F();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        qw8 T0 = T0(activity, user, ol.M(60.0f));
        qw8 T02 = T0(activity, tLObject, ol.M(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.msg_arrow_avatar);
        uub.s(imageView, wtb.z6, rtbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(T0, sye.o(60, 60));
        linearLayout2.addView(imageView, sye.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(T02, sye.o(60, 60));
        frameLayout.addView(linearLayout2, sye.e(-2, -2, 17));
        linearLayout.addView(frameLayout, sye.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(ol.o());
        textView.setGravity(17);
        textView.setText(of6.M0(2131749115, null));
        textView.setTextSize(1, 20.0f);
        int i = wtb.G6;
        uub.X(textView, i, rtbVar);
        linearLayout.addView(textView, sye.t(-1, -2, 17, 20, 0, 20, 6));
        String t = uh3.t(user);
        String t2 = uh3.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        cn9.r(null, null, 2131749116, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        uub.X(textView2, i, rtbVar);
        textView2.setLineSpacing(ol.M(2.66f), 1.0f);
        linearLayout.addView(textView2, sye.t(-1, -2, 17, 24, 0, 24, 29));
        a61 a61Var = new a61(rtbVar, activity, true);
        a61Var.f();
        a61Var.i(of6.a0(null, null, 2131749114, t2), false, true);
        a61Var.setOnClickListener(new ig3(this, ye2Var, (byte) 26));
        linearLayout.addView(a61Var, sye.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        a61 a61Var2 = new a61(rtbVar, activity, true);
        a61Var2.f();
        a61Var2.e();
        a61Var2.i(of6.a0(null, null, 2131749117, t), false, true);
        a61Var2.setOnClickListener(new me5(this, (byte) 7));
        linearLayout.addView(a61Var2, sye.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        lc9 lc9Var = this.j1;
        int i2 = this.s0;
        lc9Var.setPadding(i2, 0, i2, 0);
        this.Q1.O(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qh5(Context context, rtb rtbVar, y0 y0Var) {
        super(context, null, false, false, rtbVar);
        rtb rtbVar2;
        final byte b = 1;
        F();
        this.q1 = 0.2f;
        new Paint(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        final byte b2 = 0;
        linearLayout.setPadding(ol.M(6.0f) + this.s0, 0, ol.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(new x76(context, context), sye.d(84, 84.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.ic_close_white);
        uub.s(imageView, wtb.m6, null, PorterDuff.Mode.SRC_IN);
        int i = wtb.i6;
        imageView.setBackground(wtb.f0(wtb.v0(i, rtbVar), 1, -1));
        imageView.setContentDescription(of6.M0(2131751998, null));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: zj9
            public final /* synthetic */ qh5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                qh5 qh5Var = this.b;
                switch (b3) {
                    case 0:
                        qh5Var.dismiss();
                        break;
                    default:
                        qh5Var.dismiss();
                        k11.u(qh5Var.getContext(), of6.M0(2131746332, null));
                        break;
                }
            }
        });
        frameLayout.addView(imageView, sye.d(40, 40.0f, 53, 0.0f, 8.0f, 6.0f, 0.0f));
        if (y0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
            imageView2.setContentDescription(of6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            uub.s(imageView2, wtb.r5, null, PorterDuff.Mode.SRC_ATOP);
            eg0 f0 = wtb.f0(wtb.w0(null, i, false), 1, -1);
            qub M = uub.M(i);
            imageView2.setBackground(f0);
            uub.j(imageView2, f0, null, M, null);
            rtbVar2 = rtbVar;
            imageView2.setOnClickListener(new jg((Object) this, (Object) y0Var, (Object) rtbVar, (Object) imageView2, (byte) 16));
            frameLayout.addView(imageView2, sye.d(24, 24.0f, 53, 12.0f, 16.0f, 52.0f, 12.0f));
        } else {
            rtbVar2 = rtbVar;
        }
        linearLayout.addView(frameLayout, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, ds7.q1));
        TextView textView = new TextView(context);
        textView.setText(of6.M0(2131754335, null));
        textView.setTypeface(ol.o());
        uub.X(textView, wtb.G6, rtbVar2);
        textView.setTextSize(1, 22.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, sye.t(-2, -2, 1, 22, 14, 22, 0));
        String M0 = of6.M0(2131754337, null);
        int i2 = wtb.q6;
        linearLayout.addView(new rw8(this, context, R.drawable.ads_info_lock, of6.M0(2131754336, null), ol.O2(M0, i2, 0, new Runnable(this) { // from class: ak9
            public final /* synthetic */ qh5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                qh5 qh5Var = this.b;
                switch (b3) {
                    case 0:
                        qh5Var.dismiss();
                        k11.u(qh5Var.getContext(), of6.M0(2131746497, null));
                        break;
                    default:
                        qh5Var.dismiss();
                        k11.u(qh5Var.getContext(), of6.M0(2131746332, null));
                        break;
                }
            }
        }, null)), sye.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
        linearLayout.addView(new rw8(this, context, R.drawable.ads_info_target, of6.M0(2131754338, null), of6.M0(2131754339, null)), sye.q(-1, -2, 0.0f, 0, 0, 18, 0, 0));
        linearLayout.addView(new rw8(this, context, R.drawable.ads_info_rocket, of6.M0(2131754340, null), ol.O2(of6.M0(2131754341, null), i2, 0, new Runnable(this) { // from class: ak9
            public final /* synthetic */ qh5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                qh5 qh5Var = this.b;
                switch (b3) {
                    case 0:
                        qh5Var.dismiss();
                        k11.u(qh5Var.getContext(), of6.M0(2131746497, null));
                        break;
                    default:
                        qh5Var.dismiss();
                        k11.u(qh5Var.getContext(), of6.M0(2131746332, null));
                        break;
                }
            }
        }, null)), sye.q(-1, -2, 0.0f, 0, 0, 18, 0, 8));
        float[] fArr = {1.0f};
        bk9 bk9Var = new bk9(context, rtbVar2, fArr);
        a61 i3 = ttb.i(24, rtbVar2, context, true);
        i3.i(of6.M0(2131754342, null), false, true);
        i3.setOnClickListener(new View.OnClickListener(this) { // from class: zj9
            public final /* synthetic */ qh5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                qh5 qh5Var = this.b;
                switch (b3) {
                    case 0:
                        qh5Var.dismiss();
                        break;
                    default:
                        qh5Var.dismiss();
                        k11.u(qh5Var.getContext(), of6.M0(2131746332, null));
                        break;
                }
            }
        });
        bk9Var.addView(i3, sye.d(-1, 48.0f, 87, 14.0f, 0.0f, 14.0f, 12.0f));
        int i4 = this.s0;
        bk9Var.setPadding(i4, 0, i4, 0);
        this.b.addView(bk9Var, sye.e(-1, 84, 87));
        lc9 lc9Var = this.j1;
        lc9Var.setPadding(lc9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), ol.M(76.0f));
        this.j1.setClipToPadding(false);
        ab8 ab8Var = new ab8((Object) this, (Object) fArr, (Object) bk9Var, (byte) 25);
        this.j1.j(new lu7(ab8Var, (byte) 15));
        this.j1.addOnLayoutChangeListener(new ql1(ab8Var, (byte) 6));
        this.Q1.O(false);
    }
}
