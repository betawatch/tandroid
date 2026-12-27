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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pva extends FrameLayout {
    public final View a;
    public final j4b b;
    public final j4b c;
    public final v69 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final /* synthetic */ bwa r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pva(bwa bwaVar, Context context) {
        super(context);
        this.r = bwaVar;
        final byte b = 1;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = an.M(18.0f);
        int i = fqd.I5;
        int i2 = bwa.S2;
        Drawable Z = fqd.Z(M, fqd.u0(i, bwaVar.K0));
        drd M2 = hrd.M(i);
        bqd bqdVar = bwaVar.K0;
        view.setBackground(Z);
        hrd.j(view, Z, M2, null, bqdVar);
        addView(view, hyg.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        v69 v69Var = new v69((byte) 8, context, this);
        this.d = v69Var;
        addView(v69Var, hyg.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        j4b j4bVar = new j4b(context);
        this.c = j4bVar;
        int i3 = fqd.Wg;
        hrd.W(j4bVar, i3, bwaVar.K0);
        j4bVar.setTextSize(13);
        j4bVar.setLeftDrawable(R.drawable.msg_tabs_mic1);
        final byte b2 = 0;
        j4bVar.l(oo6.M0(2131742820, null), false);
        j4bVar.setGravity(17);
        addView(j4bVar, hyg.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        j4bVar.setOnClickListener(new View.OnClickListener(this) { // from class: awa
            public final /* synthetic */ pva b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                pva pvaVar = this.b;
                switch (b3) {
                    case 0:
                        pvaVar.a(0);
                        break;
                    default:
                        pvaVar.a(1);
                        break;
                }
            }
        });
        j4b j4bVar2 = new j4b(context);
        this.b = j4bVar2;
        hrd.W(j4bVar2, i3, bwaVar.K0);
        j4bVar2.setTextSize(13);
        j4bVar2.setLeftDrawable(R.drawable.msg_tabs_mic2);
        j4bVar2.l(oo6.M0(2131742819, null), false);
        j4bVar2.setGravity(17);
        addView(j4bVar2, hyg.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        j4bVar2.setOnClickListener(new View.OnClickListener(this) { // from class: awa
            public final /* synthetic */ pva b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                pva pvaVar = this.b;
                switch (b3) {
                    case 0:
                        pvaVar.a(0);
                        break;
                    default:
                        pvaVar.a(1);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.d, (Property<v69, Float>) View.TRANSLATION_X, !z ? 0.0f : r1.getMeasuredWidth()));
        this.f.setDuration(180L);
        this.f.setInterpolator(c93.g);
        this.f.addListener(new f49(this, (byte) 23));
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
        v69 v69Var = this.d;
        ((FrameLayout.LayoutParams) v69Var.getLayoutParams()).width = size;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        v69Var.setTranslationX(!this.e ? 0.0f : r2.width);
        super.onMeasure(i, i2);
    }
}
