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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class gna extends FrameLayout {
    public final View a;
    public final vva b;
    public final vva c;
    public final pz8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final /* synthetic */ tna r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gna(tna tnaVar, Context context) {
        super(context);
        this.r = tnaVar;
        final byte b = 1;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = bm.M(18.0f);
        int i = cyb.I5;
        int i2 = tna.P2;
        Drawable Y = cyb.Y(M, cyb.u0(i, tnaVar.H0));
        azb M2 = ezb.M(i);
        yxb yxbVar = tnaVar.H0;
        view.setBackground(Y);
        ezb.j(view, Y, M2, null, yxbVar);
        addView(view, h3f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        pz8 pz8Var = new pz8((byte) 8, context, this);
        this.d = pz8Var;
        addView(pz8Var, h3f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        vva vvaVar = new vva(context);
        this.c = vvaVar;
        int i3 = cyb.Wg;
        ezb.W(vvaVar, i3, tnaVar.H0);
        vvaVar.setTextSize(13);
        vvaVar.setLeftDrawable(R.drawable.msg_tabs_mic1);
        final byte b2 = 0;
        vvaVar.l(hi6.M0(2131742929, null), false);
        vvaVar.setGravity(17);
        addView(vvaVar, h3f.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        vvaVar.setOnClickListener(new View.OnClickListener(this) { // from class: sna
            public final /* synthetic */ gna b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                gna gnaVar = this.b;
                switch (b3) {
                    case 0:
                        gnaVar.a(0);
                        break;
                    default:
                        gnaVar.a(1);
                        break;
                }
            }
        });
        vva vvaVar2 = new vva(context);
        this.b = vvaVar2;
        ezb.W(vvaVar2, i3, tnaVar.H0);
        vvaVar2.setTextSize(13);
        vvaVar2.setLeftDrawable(R.drawable.msg_tabs_mic2);
        vvaVar2.l(hi6.M0(2131742928, null), false);
        vvaVar2.setGravity(17);
        addView(vvaVar2, h3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        vvaVar2.setOnClickListener(new View.OnClickListener(this) { // from class: sna
            public final /* synthetic */ gna b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                gna gnaVar = this.b;
                switch (b3) {
                    case 0:
                        gnaVar.a(0);
                        break;
                    default:
                        gnaVar.a(1);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.d, (Property<pz8, Float>) View.TRANSLATION_X, !z ? 0.0f : r1.getMeasuredWidth()));
        this.f.setDuration(180L);
        this.f.setInterpolator(f73.g);
        this.f.addListener(new z09(this, (byte) 20));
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
        pz8 pz8Var = this.d;
        ((FrameLayout.LayoutParams) pz8Var.getLayoutParams()).width = size;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        pz8Var.setTranslationX(!this.e ? 0.0f : r2.width);
        super.onMeasure(i, i2);
    }
}
