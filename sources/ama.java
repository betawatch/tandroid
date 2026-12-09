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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ama extends FrameLayout {
    public final View a;
    public final qua b;
    public final qua c;
    public final uy8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final /* synthetic */ nma r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ama(nma nmaVar, Context context) {
        super(context);
        this.r = nmaVar;
        final byte b = 1;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = bm.M(18.0f);
        int i = nwb.O5;
        int i2 = nma.P2;
        Drawable b0 = nwb.b0(M, nwb.w0(i, nmaVar.H0));
        hxb M2 = lxb.M(i);
        iwb iwbVar = nmaVar.H0;
        view.setBackground(b0);
        lxb.j(view, b0, M2, null, iwbVar);
        addView(view, k1f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        uy8 uy8Var = new uy8((byte) 8, context, this);
        this.d = uy8Var;
        addView(uy8Var, k1f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        qua quaVar = new qua(context);
        this.c = quaVar;
        int i3 = nwb.ch;
        lxb.W(quaVar, i3, nmaVar.H0);
        quaVar.setTextSize(13);
        quaVar.setLeftDrawable(R.drawable.msg_tabs_mic1);
        final byte b2 = 0;
        quaVar.l(kh6.M0(2131742960, null), false);
        quaVar.setGravity(17);
        addView(quaVar, k1f.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        quaVar.setOnClickListener(new View.OnClickListener(this) { // from class: mma
            public final /* synthetic */ ama b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                ama amaVar = this.b;
                switch (b3) {
                    case 0:
                        amaVar.a(0);
                        break;
                    default:
                        amaVar.a(1);
                        break;
                }
            }
        });
        qua quaVar2 = new qua(context);
        this.b = quaVar2;
        lxb.W(quaVar2, i3, nmaVar.H0);
        quaVar2.setTextSize(13);
        quaVar2.setLeftDrawable(R.drawable.msg_tabs_mic2);
        quaVar2.l(kh6.M0(2131742959, null), false);
        quaVar2.setGravity(17);
        addView(quaVar2, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        quaVar2.setOnClickListener(new View.OnClickListener(this) { // from class: mma
            public final /* synthetic */ ama b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                ama amaVar = this.b;
                switch (b3) {
                    case 0:
                        amaVar.a(0);
                        break;
                    default:
                        amaVar.a(1);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.d, (Property<uy8, Float>) View.TRANSLATION_X, !z ? 0.0f : r1.getMeasuredWidth()));
        this.f.setDuration(180L);
        this.f.setInterpolator(t63.g);
        this.f.addListener(new h39(this, (byte) 19));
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
        uy8 uy8Var = this.d;
        ((FrameLayout.LayoutParams) uy8Var.getLayoutParams()).width = size;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        uy8Var.setTranslationX(!this.e ? 0.0f : r2.width);
        super.onMeasure(i, i2);
    }
}
