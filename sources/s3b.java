// default package

import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class s3b extends FrameLayout {
    public final n45 a;
    public final FrameLayout b;
    public final cg0 c;
    public final TextView d;
    public final FrameLayout e;
    public final ImageView f;
    public final RadialProgressView h;
    public boolean n;
    public TL_stars.StarGift r;
    public boolean s;

    public s3b(Context context) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, euh.d(-1, -1.0f, ex7.D1, 6.0f, 6.0f, 6.0f, 6.0f));
        frameLayout.setBackground(yle.Z(nm.M(18.0f), yle.q1(0.12f, -4530177)));
        frameLayout.setForeground(new i4b(nm.M(18.0f), 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.filled_add_album);
        imageView.setScaleX(1.25f);
        imageView.setScaleY(1.25f);
        frameLayout.addView(imageView, euh.e(24, 24, 17));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.b = frameLayout2;
        n45 n45Var = new n45(null, frameLayout2, false);
        this.a = n45Var;
        frameLayout2.setBackground(n45Var);
        n45Var.t = nm.M(18.0f);
        n45Var.w = false;
        frameLayout.addView(frameLayout2, euh.e(-1, -1, ex7.D1));
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.6f);
        frameLayout2.setScaleY(0.6f);
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        frameLayout2.addView(cg0Var, euh.e(52, 52, 17));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setPadding(nm.M(5.0f), 0, nm.M(5.0f), 0);
        textView.setGravity(17);
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 10.0f);
        textView.setTextColor(-1);
        textView.setAlpha(0.0f);
        addView(textView, euh.d(-2, 15.33f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.e = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, euh.d(20, 20.0f, 53, 2.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(R.drawable.msg_close);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout3.addView(imageView2, euh.e(12, 12, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.h = radialProgressView;
        radialProgressView.setSize(nm.M(13.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(-1);
        radialProgressView.setVisibility(8);
        frameLayout3.addView(radialProgressView, euh.e(16, 16, 17));
        b(false, false);
    }

    public final void a(TL_stars.StarGift starGift, boolean z) {
        boolean z2 = false;
        c(false);
        this.r = starGift;
        if (starGift != null) {
            jsc jscVar = (jsc) h7b.i(starGift.attributes, jsc.class);
            psc pscVar = (psc) h7b.i(starGift.attributes, psc.class);
            lsc lscVar = (lsc) h7b.i(starGift.attributes, lsc.class);
            n45 n45Var = this.a;
            n45Var.d(jscVar);
            n45Var.e(pscVar);
            l9b.m1(this.c.getImageReceiver(), lscVar.document, 52);
            int a = yle.a(-0.05f, -0.15f, yle.q1(0.88f, jscVar.edge_color | (-16777216)));
            String R0 = dc.R0(starGift.craft_chance_permille);
            TextView textView = this.d;
            textView.setText(R0);
            textView.setBackground(new i4b(nm.M(10.0f), a));
            this.e.setBackground(new i4b(nm.M(10.0f), a));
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
        i63 i63Var = i63.h;
        alpha.setInterpolator(i63Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: r3b
            public final /* synthetic */ s3b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b = r3;
                boolean z3 = z;
                s3b s3bVar = this.b;
                switch (b) {
                    case 0:
                        if (!z3) {
                            s3bVar.e.setVisibility(8);
                            break;
                        }
                        break;
                    case 1:
                        if (!z3) {
                            s3bVar.e.setVisibility(8);
                            break;
                        }
                        break;
                    default:
                        if (!z3) {
                            s3bVar.e.setVisibility(8);
                            break;
                        }
                        break;
                }
            }
        }).start();
        textView.setVisibility(0);
        final byte b = 1;
        textView.animate().alpha(z ? 1.0f : 0.0f).setInterpolator(i63Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: r3b
            public final /* synthetic */ s3b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z3 = z;
                s3b s3bVar = this.b;
                switch (b2) {
                    case 0:
                        if (!z3) {
                            s3bVar.e.setVisibility(8);
                            break;
                        }
                        break;
                    case 1:
                        if (!z3) {
                            s3bVar.e.setVisibility(8);
                            break;
                        }
                        break;
                    default:
                        if (!z3) {
                            s3bVar.e.setVisibility(8);
                            break;
                        }
                        break;
                }
            }
        }).start();
        frameLayout2.setVisibility(0);
        final byte b2 = 2;
        frameLayout2.animate().alpha(z ? 1.0f : 0.0f).setInterpolator(i63Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: r3b
            public final /* synthetic */ s3b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z3 = z;
                s3b s3bVar = this.b;
                switch (b22) {
                    case 0:
                        if (!z3) {
                            s3bVar.e.setVisibility(8);
                            break;
                        }
                        break;
                    case 1:
                        if (!z3) {
                            s3bVar.e.setVisibility(8);
                            break;
                        }
                        break;
                    default:
                        if (!z3) {
                            s3bVar.e.setVisibility(8);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(76.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(76.0f), TLObject.FLAG_30));
    }
}
