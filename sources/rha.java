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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rha extends FrameLayout {
    public final View a;
    public final xpa b;
    public final xpa c;
    public final eu8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final /* synthetic */ dia r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rha(dia diaVar, Context context) {
        super(context);
        this.r = diaVar;
        final byte b = 1;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = hl.M(18.0f);
        int i = xrb.O5;
        int i2 = dia.T2;
        Drawable b0 = xrb.b0(M, xrb.v0(i, diaVar.J0));
        rsb M2 = vsb.M(i);
        trb trbVar = diaVar.J0;
        view.setBackground(b0);
        vsb.j(view, b0, M2, null, trbVar);
        addView(view, rwe.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        eu8 eu8Var = new eu8((byte) 7, context, this);
        this.d = eu8Var;
        addView(eu8Var, rwe.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        xpa xpaVar = new xpa(context);
        this.c = xpaVar;
        int i3 = xrb.eh;
        vsb.W(xpaVar, i3, diaVar.J0);
        xpaVar.setTextSize(13);
        xpaVar.setLeftDrawable(R.drawable.msg_tabs_mic1);
        final byte b2 = 0;
        xpaVar.l(xd6.M0(2131743019, null), false);
        xpaVar.setGravity(17);
        addView(xpaVar, rwe.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        xpaVar.setOnClickListener(new View.OnClickListener(this) { // from class: cia
            public final /* synthetic */ rha b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                rha rhaVar = this.b;
                switch (b3) {
                    case 0:
                        rhaVar.a(0);
                        break;
                    default:
                        rhaVar.a(1);
                        break;
                }
            }
        });
        xpa xpaVar2 = new xpa(context);
        this.b = xpaVar2;
        vsb.W(xpaVar2, i3, diaVar.J0);
        xpaVar2.setTextSize(13);
        xpaVar2.setLeftDrawable(R.drawable.msg_tabs_mic2);
        xpaVar2.l(xd6.M0(2131743018, null), false);
        xpaVar2.setGravity(17);
        addView(xpaVar2, rwe.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        xpaVar2.setOnClickListener(new View.OnClickListener(this) { // from class: cia
            public final /* synthetic */ rha b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                rha rhaVar = this.b;
                switch (b3) {
                    case 0:
                        rhaVar.a(0);
                        break;
                    default:
                        rhaVar.a(1);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.d, (Property<eu8, Float>) View.TRANSLATION_X, !z ? 0.0f : r1.getMeasuredWidth()));
        this.f.setDuration(180L);
        this.f.setInterpolator(v43.g);
        this.f.addListener(new gs9(this, (byte) 11));
        this.f.start();
        this.r.W0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - hl.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = hl.M(14.0f) + size;
        eu8 eu8Var = this.d;
        ((FrameLayout.LayoutParams) eu8Var.getLayoutParams()).width = size;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        eu8Var.setTranslationX(!this.e ? 0.0f : r2.width);
        super.onMeasure(i, i2);
    }
}
