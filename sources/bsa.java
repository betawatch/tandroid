// default package

import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bsa extends FrameLayout {
    public final yz4 a;
    public final FrameLayout b;
    public final vf0 c;
    public final TextView d;
    public final FrameLayout e;
    public final ImageView f;
    public final RadialProgressView h;
    public boolean n;
    public cwc r;
    public boolean s;

    public bsa(Context context) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, f2i.d(-1, -1.0f, jq7.D1, 6.0f, 6.0f, 6.0f, 6.0f));
        frameLayout.setBackground(eve.Z(pm.M(18.0f), eve.q1(0.12f, -4530177)));
        frameLayout.setForeground(new psa(pm.M(18.0f), 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.filled_add_album);
        imageView.setScaleX(1.25f);
        imageView.setScaleY(1.25f);
        frameLayout.addView(imageView, f2i.e(24, 24, 17));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.b = frameLayout2;
        yz4 yz4Var = new yz4(null, frameLayout2, false);
        this.a = yz4Var;
        frameLayout2.setBackground(yz4Var);
        yz4Var.t = pm.M(18.0f);
        yz4Var.w = false;
        frameLayout.addView(frameLayout2, f2i.e(-1, -1, jq7.D1));
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.6f);
        frameLayout2.setScaleY(0.6f);
        vf0 vf0Var = new vf0(context);
        this.c = vf0Var;
        frameLayout2.addView(vf0Var, f2i.e(52, 52, 17));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setPadding(pm.M(5.0f), 0, pm.M(5.0f), 0);
        textView.setGravity(17);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 10.0f);
        textView.setTextColor(-1);
        textView.setAlpha(0.0f);
        addView(textView, f2i.d(-2, 15.33f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.e = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, f2i.d(20, 20.0f, 53, 2.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(R.drawable.msg_close);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout3.addView(imageView2, f2i.e(12, 12, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.h = radialProgressView;
        radialProgressView.setSize(pm.M(13.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(-1);
        radialProgressView.setVisibility(8);
        frameLayout3.addView(radialProgressView, f2i.e(16, 16, 17));
        b(false, false);
    }

    public final void a(cwc cwcVar, boolean z) {
        boolean z2 = false;
        c(false);
        this.r = cwcVar;
        if (cwcVar != null) {
            qwc qwcVar = (qwc) nva.i(cwcVar.attributes, qwc.class);
            wwc wwcVar = (wwc) nva.i(cwcVar.attributes, wwc.class);
            swc swcVar = (swc) nva.i(cwcVar.attributes, swc.class);
            yz4 yz4Var = this.a;
            yz4Var.d(qwcVar);
            yz4Var.e(wwcVar);
            oxa.m1(this.c.getImageReceiver(), swcVar.document, 52);
            int a = eve.a(-0.05f, -0.15f, eve.q1(0.88f, qwcVar.edge_color | (-16777216)));
            String R0 = fc.R0(cwcVar.craft_chance_permille);
            TextView textView = this.d;
            textView.setText(R0);
            textView.setBackground(new psa(pm.M(10.0f), a));
            this.e.setBackground(new psa(pm.M(10.0f), a));
            z2 = true;
        }
        b(z2, z);
    }

    public final void b(final boolean z, boolean z2) {
        FrameLayout frameLayout = this.b;
        frameLayout.animate().cancel();
        TextView textView = this.d;
        textView.animate().cancel();
        FrameLayout frameLayout2 = this.e;
        frameLayout2.animate().cancel();
        if (!z2) {
            frameLayout.setVisibility(z ? 0 : 8);
            frameLayout.setScaleX(z ? 1.0f : 0.6f);
            frameLayout.setScaleY(z ? 1.0f : 0.6f);
            frameLayout.setAlpha(z ? 1.0f : 0.0f);
            textView.setVisibility(z ? 0 : 8);
            textView.setAlpha(z ? 1.0f : 0.0f);
            frameLayout2.setVisibility(z ? (byte) 0 : (byte) 8);
            frameLayout2.setAlpha(z ? 1.0f : 0.0f);
            return;
        }
        frameLayout.setVisibility(0);
        ViewPropertyAnimator alpha = frameLayout.animate().scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).alpha(z ? 1.0f : 0.0f);
        q33 q33Var = q33.h;
        alpha.setInterpolator(q33Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: asa
            public final /* synthetic */ bsa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b = r3;
                boolean z3 = z;
                bsa bsaVar = this.b;
                switch (b) {
                    case 0:
                        if (!z3) {
                            bsaVar.e.setVisibility(8);
                            break;
                        }
                        break;
                    case 1:
                        if (!z3) {
                            bsaVar.e.setVisibility(8);
                            break;
                        }
                        break;
                    default:
                        if (!z3) {
                            bsaVar.e.setVisibility(8);
                            break;
                        }
                        break;
                }
            }
        }).start();
        textView.setVisibility(0);
        final byte b = 1;
        textView.animate().alpha(z ? 1.0f : 0.0f).setInterpolator(q33Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: asa
            public final /* synthetic */ bsa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z3 = z;
                bsa bsaVar = this.b;
                switch (b2) {
                    case 0:
                        if (!z3) {
                            bsaVar.e.setVisibility(8);
                            break;
                        }
                        break;
                    case 1:
                        if (!z3) {
                            bsaVar.e.setVisibility(8);
                            break;
                        }
                        break;
                    default:
                        if (!z3) {
                            bsaVar.e.setVisibility(8);
                            break;
                        }
                        break;
                }
            }
        }).start();
        frameLayout2.setVisibility(0);
        final byte b2 = 2;
        frameLayout2.animate().alpha(z ? 1.0f : 0.0f).setInterpolator(q33Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: asa
            public final /* synthetic */ bsa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z3 = z;
                bsa bsaVar = this.b;
                switch (b22) {
                    case 0:
                        if (!z3) {
                            bsaVar.e.setVisibility(8);
                            break;
                        }
                        break;
                    case 1:
                        if (!z3) {
                            bsaVar.e.setVisibility(8);
                            break;
                        }
                        break;
                    default:
                        if (!z3) {
                            bsaVar.e.setVisibility(8);
                            break;
                        }
                        break;
                }
            }
        }).start();
    }

    public final void c(boolean z) {
        this.n = z;
        this.f.setVisibility(z ? 8 : 0);
        this.h.setVisibility(z ? 0 : 8);
    }

    public final void d(boolean z) {
        ImageView imageView = this.f;
        imageView.setScaleX(0.8f);
        imageView.setScaleY(0.8f);
        imageView.setScaleType(z ? ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.CENTER);
        this.s = z;
        imageView.setImageResource(z ? R.drawable.mini_replace2 : R.drawable.msg_close);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(76.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(76.0f), TLObject.FLAG_30));
    }
}
