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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ela extends FrameLayout {
    public final View a;
    public final tta b;
    public final tta c;
    public final ox8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final /* synthetic */ qla r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ela(qla qlaVar, Context context) {
        super(context);
        this.r = qlaVar;
        final byte b = 1;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = ul.M(18.0f);
        int i = svb.O5;
        int i2 = qla.P2;
        Drawable b0 = svb.b0(M, svb.w0(i, qlaVar.H0));
        mwb M2 = qwb.M(i);
        nvb nvbVar = qlaVar.H0;
        view.setBackground(b0);
        qwb.j(view, b0, M2, null, nvbVar);
        addView(view, n0f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        ox8 ox8Var = new ox8((byte) 8, context, this);
        this.d = ox8Var;
        addView(ox8Var, n0f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        tta ttaVar = new tta(context);
        this.c = ttaVar;
        int i3 = svb.ch;
        qwb.W(ttaVar, i3, qlaVar.H0);
        ttaVar.setTextSize(13);
        ttaVar.setLeftDrawable(R.drawable.msg_tabs_mic1);
        final byte b2 = 0;
        ttaVar.l(fg6.M0(2131742969, null), false);
        ttaVar.setGravity(17);
        addView(ttaVar, n0f.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        ttaVar.setOnClickListener(new View.OnClickListener(this) { // from class: pla
            public final /* synthetic */ ela b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                ela elaVar = this.b;
                switch (b3) {
                    case 0:
                        elaVar.a(0);
                        break;
                    default:
                        elaVar.a(1);
                        break;
                }
            }
        });
        tta ttaVar2 = new tta(context);
        this.b = ttaVar2;
        qwb.W(ttaVar2, i3, qlaVar.H0);
        ttaVar2.setTextSize(13);
        ttaVar2.setLeftDrawable(R.drawable.msg_tabs_mic2);
        ttaVar2.l(fg6.M0(2131742968, null), false);
        ttaVar2.setGravity(17);
        addView(ttaVar2, n0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        ttaVar2.setOnClickListener(new View.OnClickListener(this) { // from class: pla
            public final /* synthetic */ ela b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                ela elaVar = this.b;
                switch (b3) {
                    case 0:
                        elaVar.a(0);
                        break;
                    default:
                        elaVar.a(1);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.d, (Property<ox8, Float>) View.TRANSLATION_X, !z ? 0.0f : r1.getMeasuredWidth()));
        this.f.setDuration(180L);
        this.f.setInterpolator(n63.g);
        this.f.addListener(new g59(this, (byte) 17));
        this.f.start();
        this.r.Q0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - ul.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = ul.M(14.0f) + size;
        ox8 ox8Var = this.d;
        ((FrameLayout.LayoutParams) ox8Var.getLayoutParams()).width = size;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ox8Var.setTranslationX(!this.e ? 0.0f : r2.width);
        super.onMeasure(i, i2);
    }
}
