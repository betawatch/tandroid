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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fma extends FrameLayout {
    public final View a;
    public final hua b;
    public final hua c;
    public final cu8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final /* synthetic */ rma r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fma(rma rmaVar, Context context) {
        super(context);
        this.r = rmaVar;
        final byte b = 1;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = nm.M(18.0f);
        int i = aje.I5;
        int i2 = rma.S2;
        Drawable Z = aje.Z(M, aje.u0(i, rmaVar.K0));
        yje M2 = cke.M(i);
        wie wieVar = rmaVar.K0;
        view.setBackground(Z);
        cke.j(view, Z, M2, null, wieVar);
        addView(view, nqh.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        cu8 cu8Var = new cu8((byte) 9, context, this);
        this.d = cu8Var;
        addView(cu8Var, nqh.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        hua huaVar = new hua(context);
        this.c = huaVar;
        int i3 = aje.Wg;
        cke.W(huaVar, i3, rmaVar.K0);
        huaVar.setTextSize(13);
        huaVar.setLeftDrawable(R.drawable.msg_tabs_mic1);
        final byte b2 = 0;
        huaVar.l(ki6.M0(2131742820, null), false);
        huaVar.setGravity(17);
        addView(huaVar, nqh.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        huaVar.setOnClickListener(new View.OnClickListener(this) { // from class: qma
            public final /* synthetic */ fma b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                fma fmaVar = this.b;
                switch (b3) {
                    case 0:
                        fmaVar.a(0);
                        break;
                    default:
                        fmaVar.a(1);
                        break;
                }
            }
        });
        hua huaVar2 = new hua(context);
        this.b = huaVar2;
        cke.W(huaVar2, i3, rmaVar.K0);
        huaVar2.setTextSize(13);
        huaVar2.setLeftDrawable(R.drawable.msg_tabs_mic2);
        huaVar2.l(ki6.M0(2131742819, null), false);
        huaVar2.setGravity(17);
        addView(huaVar2, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        huaVar2.setOnClickListener(new View.OnClickListener(this) { // from class: qma
            public final /* synthetic */ fma b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                fma fmaVar = this.b;
                switch (b3) {
                    case 0:
                        fmaVar.a(0);
                        break;
                    default:
                        fmaVar.a(1);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.d, (Property<cu8, Float>) View.TRANSLATION_X, !z ? 0.0f : r1.getMeasuredWidth()));
        this.f.setDuration(180L);
        this.f.setInterpolator(h63.g);
        this.f.addListener(new kw8(this, (byte) 24));
        this.f.start();
        this.r.R0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - nm.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = nm.M(14.0f) + size;
        cu8 cu8Var = this.d;
        ((FrameLayout.LayoutParams) cu8Var.getLayoutParams()).width = size;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        cu8Var.setTranslationX(!this.e ? 0.0f : r2.width);
        super.onMeasure(i, i2);
    }
}
