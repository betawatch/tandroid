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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qha extends FrameLayout {
    public final View a;
    public final kpa b;
    public final kpa c;
    public final ti8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final /* synthetic */ bia r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qha(bia biaVar, Context context) {
        super(context);
        this.r = biaVar;
        final byte b = 1;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = pm.M(18.0f);
        int i = ave.I5;
        int i2 = bia.S2;
        Drawable Z = ave.Z(M, ave.u0(i, biaVar.K0));
        xve M2 = bwe.M(i);
        wue wueVar = biaVar.K0;
        view.setBackground(Z);
        bwe.j(view, Z, M2, null, wueVar);
        addView(view, g2i.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        ti8 ti8Var = new ti8((byte) 11, context, this);
        this.d = ti8Var;
        addView(ti8Var, g2i.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        kpa kpaVar = new kpa(context);
        this.c = kpaVar;
        int i3 = ave.Wg;
        bwe.W(kpaVar, i3, biaVar.K0);
        kpaVar.setTextSize(13);
        kpaVar.setLeftDrawable(R.drawable.msg_tabs_mic1);
        final byte b2 = 0;
        kpaVar.l(rf6.M0(2131742783, null), false);
        kpaVar.setGravity(17);
        addView(kpaVar, g2i.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        kpaVar.setOnClickListener(new View.OnClickListener(this) { // from class: aia
            public final /* synthetic */ qha b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                qha qhaVar = this.b;
                switch (b3) {
                    case 0:
                        qhaVar.a(0);
                        break;
                    default:
                        qhaVar.a(1);
                        break;
                }
            }
        });
        kpa kpaVar2 = new kpa(context);
        this.b = kpaVar2;
        bwe.W(kpaVar2, i3, biaVar.K0);
        kpaVar2.setTextSize(13);
        kpaVar2.setLeftDrawable(R.drawable.msg_tabs_mic2);
        kpaVar2.l(rf6.M0(2131742782, null), false);
        kpaVar2.setGravity(17);
        addView(kpaVar2, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        kpaVar2.setOnClickListener(new View.OnClickListener(this) { // from class: aia
            public final /* synthetic */ qha b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                qha qhaVar = this.b;
                switch (b3) {
                    case 0:
                        qhaVar.a(0);
                        break;
                    default:
                        qhaVar.a(1);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.d, (Property<ti8, Float>) View.TRANSLATION_X, !z ? 0.0f : r1.getMeasuredWidth()));
        this.f.setDuration(180L);
        this.f.setInterpolator(t43.g);
        this.f.addListener(new bt8(this, (byte) 24));
        this.f.start();
        this.r.R0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - pm.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = pm.M(14.0f) + size;
        ti8 ti8Var = this.d;
        ((FrameLayout.LayoutParams) ti8Var.getLayoutParams()).width = size;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ti8Var.setTranslationX(!this.e ? 0.0f : r2.width);
        super.onMeasure(i, i2);
    }
}
