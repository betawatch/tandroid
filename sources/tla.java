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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tla extends FrameLayout {
    public final View a;
    public final kua b;
    public final kua c;
    public final ly8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final /* synthetic */ gma r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tla(gma gmaVar, Context context) {
        super(context);
        this.r = gmaVar;
        final byte b = 1;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = am.M(18.0f);
        int i = jwb.O5;
        int i2 = gma.P2;
        Drawable b0 = jwb.b0(M, jwb.w0(i, gmaVar.H0));
        dxb M2 = hxb.M(i);
        ewb ewbVar = gmaVar.H0;
        view.setBackground(b0);
        hxb.j(view, b0, M2, null, ewbVar);
        addView(view, b1f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        ly8 ly8Var = new ly8((byte) 8, context, this);
        this.d = ly8Var;
        addView(ly8Var, b1f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        kua kuaVar = new kua(context);
        this.c = kuaVar;
        int i3 = jwb.ch;
        hxb.W(kuaVar, i3, gmaVar.H0);
        kuaVar.setTextSize(13);
        kuaVar.setLeftDrawable(R.drawable.msg_tabs_mic1);
        final byte b2 = 0;
        kuaVar.l(jh6.M0(2131742946, null), false);
        kuaVar.setGravity(17);
        addView(kuaVar, b1f.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        kuaVar.setOnClickListener(new View.OnClickListener(this) { // from class: fma
            public final /* synthetic */ tla b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                tla tlaVar = this.b;
                switch (b3) {
                    case 0:
                        tlaVar.a(0);
                        break;
                    default:
                        tlaVar.a(1);
                        break;
                }
            }
        });
        kua kuaVar2 = new kua(context);
        this.b = kuaVar2;
        hxb.W(kuaVar2, i3, gmaVar.H0);
        kuaVar2.setTextSize(13);
        kuaVar2.setLeftDrawable(R.drawable.msg_tabs_mic2);
        kuaVar2.l(jh6.M0(2131742945, null), false);
        kuaVar2.setGravity(17);
        addView(kuaVar2, b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        kuaVar2.setOnClickListener(new View.OnClickListener(this) { // from class: fma
            public final /* synthetic */ tla b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                tla tlaVar = this.b;
                switch (b3) {
                    case 0:
                        tlaVar.a(0);
                        break;
                    default:
                        tlaVar.a(1);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.d, (Property<ly8, Float>) View.TRANSLATION_X, !z ? 0.0f : r1.getMeasuredWidth()));
        this.f.setDuration(180L);
        this.f.setInterpolator(r63.g);
        this.f.addListener(new w29(this, (byte) 19));
        this.f.start();
        this.r.Q0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - am.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = am.M(14.0f) + size;
        ly8 ly8Var = this.d;
        ((FrameLayout.LayoutParams) ly8Var.getLayoutParams()).width = size;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ly8Var.setTranslationX(!this.e ? 0.0f : r2.width);
        super.onMeasure(i, i2);
    }
}
