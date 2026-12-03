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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mja extends FrameLayout {
    public final View a;
    public final tra b;
    public final tra c;
    public final xv8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final /* synthetic */ yja r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mja(yja yjaVar, Context context) {
        super(context);
        this.r = yjaVar;
        final byte b = 1;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = ol.M(18.0f);
        int i = wtb.O5;
        int i2 = yja.P2;
        Drawable b0 = wtb.b0(M, wtb.v0(i, yjaVar.H0));
        qub M2 = uub.M(i);
        rtb rtbVar = yjaVar.H0;
        view.setBackground(b0);
        uub.j(view, b0, M2, null, rtbVar);
        addView(view, sye.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        xv8 xv8Var = new xv8((byte) 7, context, this);
        this.d = xv8Var;
        addView(xv8Var, sye.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        tra traVar = new tra(context);
        this.c = traVar;
        int i3 = wtb.eh;
        uub.W(traVar, i3, yjaVar.H0);
        traVar.setTextSize(13);
        traVar.setLeftDrawable(R.drawable.msg_tabs_mic1);
        final byte b2 = 0;
        traVar.l(of6.M0(2131743013, null), false);
        traVar.setGravity(17);
        addView(traVar, sye.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        traVar.setOnClickListener(new View.OnClickListener(this) { // from class: xja
            public final /* synthetic */ mja b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                mja mjaVar = this.b;
                switch (b3) {
                    case 0:
                        mjaVar.a(0);
                        break;
                    default:
                        mjaVar.a(1);
                        break;
                }
            }
        });
        tra traVar2 = new tra(context);
        this.b = traVar2;
        uub.W(traVar2, i3, yjaVar.H0);
        traVar2.setTextSize(13);
        traVar2.setLeftDrawable(R.drawable.msg_tabs_mic2);
        traVar2.l(of6.M0(2131743012, null), false);
        traVar2.setGravity(17);
        addView(traVar2, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        traVar2.setOnClickListener(new View.OnClickListener(this) { // from class: xja
            public final /* synthetic */ mja b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                mja mjaVar = this.b;
                switch (b3) {
                    case 0:
                        mjaVar.a(0);
                        break;
                    default:
                        mjaVar.a(1);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.d, (Property<xv8, Float>) View.TRANSLATION_X, !z ? 0.0f : r1.getMeasuredWidth()));
        this.f.setDuration(180L);
        this.f.setInterpolator(j63.g);
        this.f.addListener(new qb9(this, (byte) 13));
        this.f.start();
        this.r.Q0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - ol.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = ol.M(14.0f) + size;
        xv8 xv8Var = this.d;
        ((FrameLayout.LayoutParams) xv8Var.getLayoutParams()).width = size;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        xv8Var.setTranslationX(!this.e ? 0.0f : r2.width);
        super.onMeasure(i, i2);
    }
}
