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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class lga extends FrameLayout {
    public final View a;
    public final qoa b;
    public final qoa c;
    public final vs8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final /* synthetic */ xga r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lga(xga xgaVar, Context context) {
        super(context);
        this.r = xgaVar;
        final byte b = 1;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = gl.M(18.0f);
        int i = pqb.O5;
        int i2 = xga.T2;
        Drawable b0 = pqb.b0(M, pqb.v0(i, xgaVar.J0));
        jrb M2 = nrb.M(i);
        kqb kqbVar = xgaVar.J0;
        view.setBackground(b0);
        nrb.j(view, b0, M2, null, kqbVar);
        addView(view, que.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        vs8 vs8Var = new vs8((byte) 7, context, this);
        this.d = vs8Var;
        addView(vs8Var, que.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        qoa qoaVar = new qoa(context);
        this.c = qoaVar;
        int i3 = pqb.eh;
        nrb.W(qoaVar, i3, xgaVar.J0);
        qoaVar.setTextSize(13);
        qoaVar.setLeftDrawable(R.drawable.msg_tabs_mic1);
        final byte b2 = 0;
        qoaVar.l(sc6.M0(2131743019, null), false);
        qoaVar.setGravity(17);
        addView(qoaVar, que.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        qoaVar.setOnClickListener(new View.OnClickListener(this) { // from class: wga
            public final /* synthetic */ lga b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                lga lgaVar = this.b;
                switch (b3) {
                    case 0:
                        lgaVar.a(0);
                        break;
                    default:
                        lgaVar.a(1);
                        break;
                }
            }
        });
        qoa qoaVar2 = new qoa(context);
        this.b = qoaVar2;
        nrb.W(qoaVar2, i3, xgaVar.J0);
        qoaVar2.setTextSize(13);
        qoaVar2.setLeftDrawable(R.drawable.msg_tabs_mic2);
        qoaVar2.l(sc6.M0(2131743018, null), false);
        qoaVar2.setGravity(17);
        addView(qoaVar2, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        qoaVar2.setOnClickListener(new View.OnClickListener(this) { // from class: wga
            public final /* synthetic */ lga b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                lga lgaVar = this.b;
                switch (b3) {
                    case 0:
                        lgaVar.a(0);
                        break;
                    default:
                        lgaVar.a(1);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.d, (Property<vs8, Float>) View.TRANSLATION_X, !z ? 0.0f : r1.getMeasuredWidth()));
        this.f.setDuration(180L);
        this.f.setInterpolator(t43.g);
        this.f.addListener(new zq9(this, (byte) 11));
        this.f.start();
        this.r.W0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - gl.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = gl.M(14.0f) + size;
        vs8 vs8Var = this.d;
        ((FrameLayout.LayoutParams) vs8Var.getLayoutParams()).width = size;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        vs8Var.setTranslationX(!this.e ? 0.0f : r2.width);
        super.onMeasure(i, i2);
    }
}
