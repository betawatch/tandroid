// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ql0 extends FrameLayout implements as7, ptb {
    public boolean E;
    public int F;
    public int G;
    public TextView a;
    public TextView b;
    public hd c;
    public hd d;
    public q79 e;
    public ScrollView f;
    public AnimatorSet h;
    public TLRPC.TL_help_appUpdate n;
    public String r;
    public int s;
    public int w;
    public GradientDrawable x;
    public GradientDrawable y;

    public final void a(boolean z) {
        hd hdVar = this.d;
        TextView textView = this.b;
        hd hdVar2 = this.c;
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.h = new AnimatorSet();
        byte b = 5;
        Property property = View.ALPHA;
        Property property2 = View.SCALE_Y;
        Property property3 = View.SCALE_X;
        if (z) {
            hdVar2.setVisibility(0);
            hdVar.setEnabled(false);
            this.h.playTogether(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property3, 0.1f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, 0.1f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(hdVar2, (Property<hd, Float>) property3, 1.0f), ObjectAnimator.ofFloat(hdVar2, (Property<hd, Float>) property2, 1.0f), ObjectAnimator.ofFloat(hdVar2, (Property<hd, Float>) property, 1.0f));
        } else {
            textView.setVisibility(0);
            hdVar.setEnabled(true);
            this.h.playTogether(ObjectAnimator.ofFloat(hdVar2, (Property<hd, Float>) property3, 0.1f), ObjectAnimator.ofFloat(hdVar2, (Property<hd, Float>) property2, 0.1f), ObjectAnimator.ofFloat(hdVar2, (Property<hd, Float>) property, 0.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property3, 1.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, 1.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 1.0f));
        }
        this.h.addListener(new y7(b, this, z));
        this.h.setDuration(150L);
        this.h.start();
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.Y1) {
            String str = (String) objArr[0];
            String str2 = this.r;
            if (str2 == null || !str2.equals(str)) {
                return;
            }
            a(false);
            a.a.u((Activity) getContext(), this.n.document);
            return;
        }
        if (i == es7.Z1) {
            String str3 = (String) objArr[0];
            String str4 = this.r;
            if (str4 == null || !str4.equals(str3)) {
                return;
            }
            a(false);
            return;
        }
        if (i == es7.X1) {
            String str5 = (String) objArr[0];
            String str6 = this.r;
            if (str6 == null || !str6.equals(str5)) {
                return;
            }
            this.e.e(true, Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        GradientDrawable gradientDrawable = this.x;
        ScrollView scrollView = this.f;
        gradientDrawable.setBounds(scrollView.getLeft(), scrollView.getTop(), scrollView.getRight(), pl.M(16.0f) + scrollView.getTop());
        gradientDrawable.draw(canvas);
        GradientDrawable gradientDrawable2 = this.y;
        gradientDrawable2.setBounds(scrollView.getLeft(), scrollView.getBottom() - pl.M(18.0f), scrollView.getRight(), scrollView.getBottom());
        gradientDrawable2.draw(canvas);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            es7.f(this.s).n(this, es7.Y1);
            es7.f(this.s).n(this, es7.Z1);
            es7.f(this.s).n(this, es7.X1);
        }
    }

    @Override // ptb
    public final void updateColors() {
        GradientDrawable gradientDrawable = this.y;
        GradientDrawable gradientDrawable2 = this.x;
        try {
            int w0 = wtb.w0(null, wtb.d6, false);
            if (!this.E || w0 != this.F) {
                this.F = w0;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColors(new int[]{w0, 0});
                }
                if (gradientDrawable != null) {
                    gradientDrawable.setColors(new int[]{w0, 0});
                }
            }
            int w02 = wtb.w0(null, wtb.s8, false);
            ScrollView scrollView = this.f;
            if (scrollView != null && (!this.E || w02 != this.G)) {
                this.G = w02;
                pl.w3(scrollView, w02);
            }
            this.E = true;
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
