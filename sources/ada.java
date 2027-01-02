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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ada extends FrameLayout {
    public final View a;
    public final nka b;
    public final nka c;
    public final zf8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final /* synthetic */ lda r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ada(lda ldaVar, Context context) {
        super(context);
        this.r = ldaVar;
        final byte b = 1;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = pm.M(18.0f);
        int i = eve.I5;
        int i2 = lda.S2;
        Drawable Z = eve.Z(M, eve.u0(i, ldaVar.K0));
        bwe M2 = fwe.M(i);
        ave aveVar = ldaVar.K0;
        view.setBackground(Z);
        fwe.j(view, Z, M2, null, aveVar);
        addView(view, f2i.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        zf8 zf8Var = new zf8((byte) 12, context, this);
        this.d = zf8Var;
        addView(zf8Var, f2i.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        nka nkaVar = new nka(context);
        this.c = nkaVar;
        int i3 = eve.Wg;
        fwe.W(nkaVar, i3, ldaVar.K0);
        nkaVar.setTextSize(13);
        nkaVar.setLeftDrawable(R.drawable.msg_tabs_mic1);
        final byte b2 = 0;
        nkaVar.l(md6.M0(2131742721, null), false);
        nkaVar.setGravity(17);
        addView(nkaVar, f2i.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        nkaVar.setOnClickListener(new View.OnClickListener(this) { // from class: kda
            public final /* synthetic */ ada b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                ada adaVar = this.b;
                switch (b3) {
                    case 0:
                        adaVar.a(0);
                        break;
                    default:
                        adaVar.a(1);
                        break;
                }
            }
        });
        nka nkaVar2 = new nka(context);
        this.b = nkaVar2;
        fwe.W(nkaVar2, i3, ldaVar.K0);
        nkaVar2.setTextSize(13);
        nkaVar2.setLeftDrawable(R.drawable.msg_tabs_mic2);
        nkaVar2.l(md6.M0(2131742720, null), false);
        nkaVar2.setGravity(17);
        addView(nkaVar2, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        nkaVar2.setOnClickListener(new View.OnClickListener(this) { // from class: kda
            public final /* synthetic */ ada b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                ada adaVar = this.b;
                switch (b3) {
                    case 0:
                        adaVar.a(0);
                        break;
                    default:
                        adaVar.a(1);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.d, (Property<zf8, Float>) View.TRANSLATION_X, !z ? 0.0f : r1.getMeasuredWidth()));
        this.f.setDuration(180L);
        this.f.setInterpolator(q33.g);
        this.f.addListener(new yp8(this, (byte) 24));
        this.f.start();
        this.r.R0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - pm.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = pm.M(14.0f) + size;
        zf8 zf8Var = this.d;
        ((FrameLayout.LayoutParams) zf8Var.getLayoutParams()).width = size;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        zf8Var.setTranslationX(!this.e ? 0.0f : r2.width);
        super.onMeasure(i, i2);
    }
}
