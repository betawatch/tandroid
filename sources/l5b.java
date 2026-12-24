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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class l5b extends FrameLayout {
    public final r35 a;
    public final FrameLayout b;
    public final mf0 c;
    public final TextView d;
    public final FrameLayout e;
    public final ImageView f;
    public final RadialProgressView h;
    public boolean n;
    public TL_stars.StarGift r;
    public boolean s;

    public l5b(Context context) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, n6f.d(-1, -1.0f, xw7.D1, 6.0f, 6.0f, 6.0f, 6.0f));
        frameLayout.setBackground(p0c.Z(bm.M(18.0f), p0c.p1(0.12f, -4530177)));
        frameLayout.setForeground(new b6b(bm.M(18.0f), 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.filled_add_album);
        imageView.setScaleX(1.25f);
        imageView.setScaleY(1.25f);
        frameLayout.addView(imageView, n6f.e(24, 24, 17));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.b = frameLayout2;
        r35 r35Var = new r35(null, frameLayout2, false);
        this.a = r35Var;
        frameLayout2.setBackground(r35Var);
        r35Var.t = bm.M(18.0f);
        r35Var.w = false;
        frameLayout.addView(frameLayout2, n6f.e(-1, -1, xw7.D1));
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.6f);
        frameLayout2.setScaleY(0.6f);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        frameLayout2.addView(mf0Var, n6f.e(52, 52, 17));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setPadding(bm.M(5.0f), 0, bm.M(5.0f), 0);
        textView.setGravity(17);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 10.0f);
        textView.setTextColor(-1);
        textView.setAlpha(0.0f);
        addView(textView, n6f.d(-2, 15.33f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.e = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, n6f.d(20, 20.0f, 53, 2.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(R.drawable.msg_close);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout3.addView(imageView2, n6f.e(12, 12, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.h = radialProgressView;
        radialProgressView.setSize(bm.M(13.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(-1);
        radialProgressView.setVisibility(8);
        frameLayout3.addView(radialProgressView, n6f.e(16, 16, 17));
        b(false, false);
    }

    public final void a(TL_stars.StarGift starGift, boolean z) {
        boolean z2 = false;
        c(false);
        this.r = starGift;
        if (starGift != null) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) a9b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) a9b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class);
            TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) a9b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
            r35 r35Var = this.a;
            r35Var.d(stargiftattributebackdrop);
            r35Var.e(stargiftattributepattern);
            fbb.f1(this.c.getImageReceiver(), stargiftattributemodel.document, 52);
            int a = p0c.a(-0.05f, -0.15f, p0c.p1(0.88f, stargiftattributebackdrop.edge_color | (-16777216)));
            String K0 = fc.K0(starGift.craft_chance_permille);
            TextView textView = this.d;
            textView.setText(K0);
            textView.setBackground(new b6b(bm.M(10.0f), a));
            this.e.setBackground(new b6b(bm.M(10.0f), a));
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
        a73 a73Var = a73.h;
        alpha.setInterpolator(a73Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: k5b
            public final /* synthetic */ l5b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b = r3;
                boolean z3 = z;
                l5b l5bVar = this.b;
                switch (b) {
                    case 0:
                        if (!z3) {
                            l5bVar.e.setVisibility(8);
                            break;
                        }
                        break;
                    case 1:
                        if (!z3) {
                            l5bVar.e.setVisibility(8);
                            break;
                        }
                        break;
                    default:
                        if (!z3) {
                            l5bVar.e.setVisibility(8);
                            break;
                        }
                        break;
                }
            }
        }).start();
        textView.setVisibility(0);
        final byte b = 1;
        textView.animate().alpha(z ? 1.0f : 0.0f).setInterpolator(a73Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: k5b
            public final /* synthetic */ l5b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z3 = z;
                l5b l5bVar = this.b;
                switch (b2) {
                    case 0:
                        if (!z3) {
                            l5bVar.e.setVisibility(8);
                            break;
                        }
                        break;
                    case 1:
                        if (!z3) {
                            l5bVar.e.setVisibility(8);
                            break;
                        }
                        break;
                    default:
                        if (!z3) {
                            l5bVar.e.setVisibility(8);
                            break;
                        }
                        break;
                }
            }
        }).start();
        frameLayout2.setVisibility(0);
        final byte b2 = 2;
        frameLayout2.animate().alpha(z ? 1.0f : 0.0f).setInterpolator(a73Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: k5b
            public final /* synthetic */ l5b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z3 = z;
                l5b l5bVar = this.b;
                switch (b22) {
                    case 0:
                        if (!z3) {
                            l5bVar.e.setVisibility(8);
                            break;
                        }
                        break;
                    case 1:
                        if (!z3) {
                            l5bVar.e.setVisibility(8);
                            break;
                        }
                        break;
                    default:
                        if (!z3) {
                            l5bVar.e.setVisibility(8);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(76.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(76.0f), TLObject.FLAG_30));
    }
}
