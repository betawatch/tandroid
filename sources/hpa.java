// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class hpa extends FrameLayout {
    public final View a;
    public final xxa b;
    public final xxa c;
    public final g19 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final /* synthetic */ tpa r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hpa(tpa tpaVar, Context context) {
        super(context);
        this.r = tpaVar;
        final byte b = 1;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = bm.M(18.0f);
        int i = p0c.I5;
        int i2 = tpa.P2;
        Drawable Z = p0c.Z(M, p0c.u0(i, tpaVar.H0));
        n1c M2 = r1c.M(i);
        k0c k0cVar = tpaVar.H0;
        view.setBackground(Z);
        r1c.j(view, Z, M2, null, k0cVar);
        addView(view, n6f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        g19 g19Var = new g19((byte) 8, context, this);
        this.d = g19Var;
        addView(g19Var, n6f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        xxa xxaVar = new xxa(context);
        this.c = xxaVar;
        int i3 = p0c.Wg;
        r1c.W(xxaVar, i3, tpaVar.H0);
        xxaVar.setTextSize(13);
        xxaVar.setLeftDrawable(R.drawable.msg_tabs_mic1);
        final byte b2 = 0;
        xxaVar.l(wi6.M0(2131742848, null), false);
        xxaVar.setGravity(17);
        addView(xxaVar, n6f.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        xxaVar.setOnClickListener(new View.OnClickListener(this) { // from class: spa
            public final /* synthetic */ hpa b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                hpa hpaVar = this.b;
                switch (b3) {
                    case 0:
                        hpaVar.a(0);
                        break;
                    default:
                        hpaVar.a(1);
                        break;
                }
            }
        });
        xxa xxaVar2 = new xxa(context);
        this.b = xxaVar2;
        r1c.W(xxaVar2, i3, tpaVar.H0);
        xxaVar2.setTextSize(13);
        xxaVar2.setLeftDrawable(R.drawable.msg_tabs_mic2);
        xxaVar2.l(wi6.M0(2131742847, null), false);
        xxaVar2.setGravity(17);
        addView(xxaVar2, n6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        xxaVar2.setOnClickListener(new View.OnClickListener(this) { // from class: spa
            public final /* synthetic */ hpa b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                hpa hpaVar = this.b;
                switch (b3) {
                    case 0:
                        hpaVar.a(0);
                        break;
                    default:
                        hpaVar.a(1);
                        break;
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i) {
        if (this.e == i) {
            return;
        }
        this.e = i;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f = animatorSet2;
        boolean z = this.e;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.d, (Property<g19, Float>) View.TRANSLATION_X, !z ? 0.0f : r1.getMeasuredWidth()));
        this.f.setDuration(180L);
        this.f.setInterpolator(a73.g);
        this.f.addListener(new o29(this, (byte) 20));
        this.f.start();
        this.r.R0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - bm.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = bm.M(14.0f) + size;
        g19 g19Var = this.d;
        ((FrameLayout.LayoutParams) g19Var.getLayoutParams()).width = size;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        g19Var.setTranslationX(!this.e ? 0.0f : r2.width);
        super.onMeasure(i, i2);
    }
}
