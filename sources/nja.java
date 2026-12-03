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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class nja extends FrameLayout {
    public final View a;
    public final ura b;
    public final ura c;
    public final yv8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final /* synthetic */ zja r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nja(zja zjaVar, Context context) {
        super(context);
        this.r = zjaVar;
        final byte b = 1;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = pl.M(18.0f);
        int i = wtb.O5;
        int i2 = zja.P2;
        Drawable b0 = wtb.b0(M, wtb.v0(i, zjaVar.H0));
        qub M2 = uub.M(i);
        stb stbVar = zjaVar.H0;
        view.setBackground(b0);
        uub.j(view, b0, M2, null, stbVar);
        addView(view, sye.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        yv8 yv8Var = new yv8((byte) 7, context, this);
        this.d = yv8Var;
        addView(yv8Var, sye.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        ura uraVar = new ura(context);
        this.c = uraVar;
        int i3 = wtb.eh;
        uub.W(uraVar, i3, zjaVar.H0);
        uraVar.setTextSize(13);
        uraVar.setLeftDrawable(R.drawable.msg_tabs_mic1);
        final byte b2 = 0;
        uraVar.l(qf6.M0(2131743010, null), false);
        uraVar.setGravity(17);
        addView(uraVar, sye.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        uraVar.setOnClickListener(new View.OnClickListener(this) { // from class: yja
            public final /* synthetic */ nja b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                nja njaVar = this.b;
                switch (b3) {
                    case 0:
                        njaVar.a(0);
                        break;
                    default:
                        njaVar.a(1);
                        break;
                }
            }
        });
        ura uraVar2 = new ura(context);
        this.b = uraVar2;
        uub.W(uraVar2, i3, zjaVar.H0);
        uraVar2.setTextSize(13);
        uraVar2.setLeftDrawable(R.drawable.msg_tabs_mic2);
        uraVar2.l(qf6.M0(2131743009, null), false);
        uraVar2.setGravity(17);
        addView(uraVar2, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        uraVar2.setOnClickListener(new View.OnClickListener(this) { // from class: yja
            public final /* synthetic */ nja b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                nja njaVar = this.b;
                switch (b3) {
                    case 0:
                        njaVar.a(0);
                        break;
                    default:
                        njaVar.a(1);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.d, (Property<yv8, Float>) View.TRANSLATION_X, !z ? 0.0f : r1.getMeasuredWidth()));
        this.f.setDuration(180L);
        this.f.setInterpolator(k63.g);
        this.f.addListener(new rb9(this, (byte) 13));
        this.f.start();
        this.r.Q0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - pl.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = pl.M(14.0f) + size;
        yv8 yv8Var = this.d;
        ((FrameLayout.LayoutParams) yv8Var.getLayoutParams()).width = size;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        yv8Var.setTranslationX(!this.e ? 0.0f : r2.width);
        super.onMeasure(i, i2);
    }
}
