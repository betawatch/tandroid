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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rga extends FrameLayout {
    public final View a;
    public final yoa b;
    public final yoa c;
    public final fi9 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final /* synthetic */ dha r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rga(dha dhaVar, Context context) {
        super(context);
        this.r = dhaVar;
        final byte b = 1;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int L = hm.L(18.0f);
        int i = brb.O5;
        int i2 = dha.T2;
        Drawable b0 = brb.b0(L, brb.v0(i, dhaVar.J0));
        wrb M = asb.M(i);
        wqb wqbVar = dhaVar.J0;
        view.setBackground(b0);
        asb.j(view, b0, M, null, wqbVar);
        addView(view, dve.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        fi9 fi9Var = new fi9((byte) 6, context, this);
        this.d = fi9Var;
        addView(fi9Var, dve.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        yoa yoaVar = new yoa(context);
        this.c = yoaVar;
        int i3 = brb.eh;
        asb.W(yoaVar, i3, dhaVar.J0);
        yoaVar.setTextSize(13);
        yoaVar.setLeftDrawable(R.drawable.msg_tabs_mic1);
        final byte b2 = 0;
        yoaVar.l(nd6.M0(2131742995, null), false);
        yoaVar.setGravity(17);
        addView(yoaVar, dve.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        yoaVar.setOnClickListener(new View.OnClickListener(this) { // from class: cha
            public final /* synthetic */ rga b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                rga rgaVar = this.b;
                switch (b3) {
                    case 0:
                        rgaVar.a(0);
                        break;
                    default:
                        rgaVar.a(1);
                        break;
                }
            }
        });
        yoa yoaVar2 = new yoa(context);
        this.b = yoaVar2;
        asb.W(yoaVar2, i3, dhaVar.J0);
        yoaVar2.setTextSize(13);
        yoaVar2.setLeftDrawable(R.drawable.msg_tabs_mic2);
        yoaVar2.l(nd6.M0(2131742994, null), false);
        yoaVar2.setGravity(17);
        addView(yoaVar2, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        yoaVar2.setOnClickListener(new View.OnClickListener(this) { // from class: cha
            public final /* synthetic */ rga b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                rga rgaVar = this.b;
                switch (b3) {
                    case 0:
                        rgaVar.a(0);
                        break;
                    default:
                        rgaVar.a(1);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.d, (Property<fi9, Float>) View.TRANSLATION_X, !z ? 0.0f : r1.getMeasuredWidth()));
        this.f.setDuration(180L);
        this.f.setInterpolator(r53.g);
        this.f.addListener(new z89(this, (byte) 13));
        this.f.start();
        this.r.W0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - hm.L(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = hm.L(14.0f) + size;
        fi9 fi9Var = this.d;
        ((FrameLayout.LayoutParams) fi9Var.getLayoutParams()).width = size;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        fi9Var.setTranslationX(!this.e ? 0.0f : r2.width);
        super.onMeasure(i, i2);
    }
}
