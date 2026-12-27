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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pwa extends FrameLayout {
    public final View a;
    public final i5b b;
    public final i5b c;
    public final u79 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final /* synthetic */ bxa r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pwa(bxa bxaVar, Context context) {
        super(context);
        this.r = bxaVar;
        final byte b = 1;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = an.M(18.0f);
        int i = ord.I5;
        int i2 = bxa.S2;
        Drawable Z = ord.Z(M, ord.u0(i, bxaVar.K0));
        msd M2 = qsd.M(i);
        krd krdVar = bxaVar.K0;
        view.setBackground(Z);
        qsd.j(view, Z, M2, null, krdVar);
        addView(view, tzg.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        u79 u79Var = new u79((byte) 8, context, this);
        this.d = u79Var;
        addView(u79Var, tzg.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        i5b i5bVar = new i5b(context);
        this.c = i5bVar;
        int i3 = ord.Wg;
        qsd.W(i5bVar, i3, bxaVar.K0);
        i5bVar.setTextSize(13);
        i5bVar.setLeftDrawable(R.drawable.msg_tabs_mic1);
        final byte b2 = 0;
        i5bVar.l(qo6.M0(2131742820, null), false);
        i5bVar.setGravity(17);
        addView(i5bVar, tzg.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        i5bVar.setOnClickListener(new View.OnClickListener(this) { // from class: axa
            public final /* synthetic */ pwa b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                pwa pwaVar = this.b;
                switch (b3) {
                    case 0:
                        pwaVar.a(0);
                        break;
                    default:
                        pwaVar.a(1);
                        break;
                }
            }
        });
        i5b i5bVar2 = new i5b(context);
        this.b = i5bVar2;
        qsd.W(i5bVar2, i3, bxaVar.K0);
        i5bVar2.setTextSize(13);
        i5bVar2.setLeftDrawable(R.drawable.msg_tabs_mic2);
        i5bVar2.l(qo6.M0(2131742819, null), false);
        i5bVar2.setGravity(17);
        addView(i5bVar2, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        i5bVar2.setOnClickListener(new View.OnClickListener(this) { // from class: axa
            public final /* synthetic */ pwa b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                pwa pwaVar = this.b;
                switch (b3) {
                    case 0:
                        pwaVar.a(0);
                        break;
                    default:
                        pwaVar.a(1);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.d, (Property<u79, Float>) View.TRANSLATION_X, !z ? 0.0f : r1.getMeasuredWidth()));
        this.f.setDuration(180L);
        this.f.setInterpolator(d93.g);
        this.f.addListener(new e59(this, (byte) 23));
        this.f.start();
        this.r.R0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - an.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = an.M(14.0f) + size;
        u79 u79Var = this.d;
        ((FrameLayout.LayoutParams) u79Var.getLayoutParams()).width = size;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        u79Var.setTranslationX(!this.e ? 0.0f : r2.width);
        super.onMeasure(i, i2);
    }
}
