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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jna extends FrameLayout {
    public final View a;
    public final yva b;
    public final yva c;
    public final sz8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final /* synthetic */ wna r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jna(wna wnaVar, Context context) {
        super(context);
        this.r = wnaVar;
        final byte b = 1;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = bm.M(18.0f);
        int i = gyb.I5;
        int i2 = wna.P2;
        Drawable Y = gyb.Y(M, gyb.u0(i, wnaVar.H0));
        ezb M2 = izb.M(i);
        cyb cybVar = wnaVar.H0;
        view.setBackground(Y);
        izb.j(view, Y, M2, null, cybVar);
        addView(view, l3f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        sz8 sz8Var = new sz8((byte) 8, context, this);
        this.d = sz8Var;
        addView(sz8Var, l3f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        yva yvaVar = new yva(context);
        this.c = yvaVar;
        int i3 = gyb.Wg;
        izb.W(yvaVar, i3, wnaVar.H0);
        yvaVar.setTextSize(13);
        yvaVar.setLeftDrawable(R.drawable.msg_tabs_mic1);
        final byte b2 = 0;
        yvaVar.l(ki6.M0(2131742929, null), false);
        yvaVar.setGravity(17);
        addView(yvaVar, l3f.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        yvaVar.setOnClickListener(new View.OnClickListener(this) { // from class: vna
            public final /* synthetic */ jna b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                jna jnaVar = this.b;
                switch (b3) {
                    case 0:
                        jnaVar.a(0);
                        break;
                    default:
                        jnaVar.a(1);
                        break;
                }
            }
        });
        yva yvaVar2 = new yva(context);
        this.b = yvaVar2;
        izb.W(yvaVar2, i3, wnaVar.H0);
        yvaVar2.setTextSize(13);
        yvaVar2.setLeftDrawable(R.drawable.msg_tabs_mic2);
        yvaVar2.l(ki6.M0(2131742928, null), false);
        yvaVar2.setGravity(17);
        addView(yvaVar2, l3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        yvaVar2.setOnClickListener(new View.OnClickListener(this) { // from class: vna
            public final /* synthetic */ jna b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                jna jnaVar = this.b;
                switch (b3) {
                    case 0:
                        jnaVar.a(0);
                        break;
                    default:
                        jnaVar.a(1);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.d, (Property<sz8, Float>) View.TRANSLATION_X, !z ? 0.0f : r1.getMeasuredWidth()));
        this.f.setDuration(180L);
        this.f.setInterpolator(f73.g);
        this.f.addListener(new c19(this, (byte) 20));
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
        sz8 sz8Var = this.d;
        ((FrameLayout.LayoutParams) sz8Var.getLayoutParams()).width = size;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        sz8Var.setTranslationX(!this.e ? 0.0f : r2.width);
        super.onMeasure(i, i2);
    }
}
