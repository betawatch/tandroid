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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hva extends FrameLayout {
    public final View a;
    public final t3b b;
    public final t3b c;
    public final l69 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final /* synthetic */ tva r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hva(tva tvaVar, Context context) {
        super(context);
        this.r = tvaVar;
        final byte b = 1;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = cm.M(18.0f);
        int i = j6c.I5;
        int i2 = tva.S2;
        Drawable Y = j6c.Y(M, j6c.u0(i, tvaVar.K0));
        i7c M2 = m7c.M(i);
        f6c f6cVar = tvaVar.K0;
        view.setBackground(Y);
        m7c.j(view, Y, M2, null, f6cVar);
        addView(view, zdf.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        l69 l69Var = new l69((byte) 8, context, this);
        this.d = l69Var;
        addView(l69Var, zdf.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        t3b t3bVar = new t3b(context);
        this.c = t3bVar;
        int i3 = j6c.Wg;
        m7c.W(t3bVar, i3, tvaVar.K0);
        t3bVar.setTextSize(13);
        t3bVar.setLeftDrawable(R.drawable.msg_tabs_mic1);
        final byte b2 = 0;
        t3bVar.l(on6.M0(2131742893, null), false);
        t3bVar.setGravity(17);
        addView(t3bVar, zdf.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        t3bVar.setOnClickListener(new View.OnClickListener(this) { // from class: sva
            public final /* synthetic */ hva b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                hva hvaVar = this.b;
                switch (b3) {
                    case 0:
                        hvaVar.a(0);
                        break;
                    default:
                        hvaVar.a(1);
                        break;
                }
            }
        });
        t3b t3bVar2 = new t3b(context);
        this.b = t3bVar2;
        m7c.W(t3bVar2, i3, tvaVar.K0);
        t3bVar2.setTextSize(13);
        t3bVar2.setLeftDrawable(R.drawable.msg_tabs_mic2);
        t3bVar2.l(on6.M0(2131742892, null), false);
        t3bVar2.setGravity(17);
        addView(t3bVar2, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        t3bVar2.setOnClickListener(new View.OnClickListener(this) { // from class: sva
            public final /* synthetic */ hva b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                hva hvaVar = this.b;
                switch (b3) {
                    case 0:
                        hvaVar.a(0);
                        break;
                    default:
                        hvaVar.a(1);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.d, (Property<l69, Float>) View.TRANSLATION_X, !z ? 0.0f : r1.getMeasuredWidth()));
        this.f.setDuration(180L);
        this.f.setInterpolator(i83.g);
        this.f.addListener(new t79(this, (byte) 20));
        this.f.start();
        this.r.Q0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - cm.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = cm.M(14.0f) + size;
        l69 l69Var = this.d;
        ((FrameLayout.LayoutParams) l69Var.getLayoutParams()).width = size;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        l69Var.setTranslationX(!this.e ? 0.0f : r2.width);
        super.onMeasure(i, i2);
    }
}
