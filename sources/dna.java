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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class dna extends FrameLayout {
    public final View a;
    public final sva b;
    public final sva c;
    public final lz8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final /* synthetic */ qna r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dna(qna qnaVar, Context context) {
        super(context);
        this.r = qnaVar;
        final byte b = 1;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = bm.M(18.0f);
        int i = vxb.I5;
        int i2 = qna.P2;
        Drawable Y = vxb.Y(M, vxb.u0(i, qnaVar.H0));
        tyb M2 = xyb.M(i);
        rxb rxbVar = qnaVar.H0;
        view.setBackground(Y);
        xyb.j(view, Y, M2, null, rxbVar);
        addView(view, x2f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        lz8 lz8Var = new lz8((byte) 8, context, this);
        this.d = lz8Var;
        addView(lz8Var, x2f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        sva svaVar = new sva(context);
        this.c = svaVar;
        int i3 = vxb.Wg;
        xyb.W(svaVar, i3, qnaVar.H0);
        svaVar.setTextSize(13);
        svaVar.setLeftDrawable(R.drawable.msg_tabs_mic1);
        final byte b2 = 0;
        svaVar.l(fi6.M0(2131742929, null), false);
        svaVar.setGravity(17);
        addView(svaVar, x2f.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        svaVar.setOnClickListener(new View.OnClickListener(this) { // from class: pna
            public final /* synthetic */ dna b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                dna dnaVar = this.b;
                switch (b3) {
                    case 0:
                        dnaVar.a(0);
                        break;
                    default:
                        dnaVar.a(1);
                        break;
                }
            }
        });
        sva svaVar2 = new sva(context);
        this.b = svaVar2;
        xyb.W(svaVar2, i3, qnaVar.H0);
        svaVar2.setTextSize(13);
        svaVar2.setLeftDrawable(R.drawable.msg_tabs_mic2);
        svaVar2.l(fi6.M0(2131742928, null), false);
        svaVar2.setGravity(17);
        addView(svaVar2, x2f.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        svaVar2.setOnClickListener(new View.OnClickListener(this) { // from class: pna
            public final /* synthetic */ dna b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                dna dnaVar = this.b;
                switch (b3) {
                    case 0:
                        dnaVar.a(0);
                        break;
                    default:
                        dnaVar.a(1);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.d, (Property<lz8, Float>) View.TRANSLATION_X, !z ? 0.0f : r1.getMeasuredWidth()));
        this.f.setDuration(180L);
        this.f.setInterpolator(f73.g);
        this.f.addListener(new w09(this, (byte) 20));
        this.f.start();
        this.r.Q0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - bm.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = bm.M(14.0f) + size;
        lz8 lz8Var = this.d;
        ((FrameLayout.LayoutParams) lz8Var.getLayoutParams()).width = size;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        lz8Var.setTranslationX(!this.e ? 0.0f : r2.width);
        super.onMeasure(i, i2);
    }
}
