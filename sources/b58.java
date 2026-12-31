// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class b58 extends FrameLayout {
    public static final /* synthetic */ int n = 0;
    public final /* synthetic */ byte a = 2;
    public Object b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b58(PrivacyControlActivity privacyControlActivity, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        this.h = privacyControlActivity;
        setWillNotDraw(false);
        setClipToPadding(false);
        this.e = ave.Y0(context, R.drawable.greydivider_bottom, ave.V6);
        setPadding(0, pm.M(11.0f), 0, pm.M(11.0f));
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        i = ((e) privacyControlActivity).currentAccount;
        gg7 w1 = gg7.w1(i);
        i2 = ((e) privacyControlActivity).currentAccount;
        s8d b2 = w1.b2(Long.valueOf(zhf.h(i2).e()));
        thc thcVar = new thc();
        thcVar.message = rf6.M0(2131746365, null);
        thcVar.date = currentTimeMillis - 3540;
        thcVar.dialog_id = 1L;
        thcVar.flags = ws7.j4;
        thcVar.from_id = new wnc();
        thcVar.id = 1;
        kfc kfcVar = new kfc();
        thcVar.fwd_from = kfcVar;
        kfcVar.from_name = uv2.m(0, b2.first_name, b2.last_name);
        thcVar.media = new vfc();
        thcVar.out = false;
        wnc wncVar = new wnc();
        thcVar.peer_id = wncVar;
        i3 = ((e) privacyControlActivity).currentAccount;
        wncVar.user_id = zhf.h(i3).e();
        i4 = ((e) privacyControlActivity).currentAccount;
        z77 z77Var = new z77(i4, thcVar, true, false);
        this.f = z77Var;
        z77Var.T = 1L;
        z77Var.S1 = false;
        i5 = ((e) privacyControlActivity).currentAccount;
        hc2 hc2Var = new hc2(context, i5);
        this.c = hc2Var;
        hc2Var.setDelegate(new yj2((byte) 25));
        hc2Var.l6 = false;
        hc2Var.setFullyDraw(true);
        hc2Var.P3(z77Var, null, false, false, false, false);
        addView(hc2Var, g2i.o(-1, -2));
    }

    public final void a(String str) {
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.b;
        StringBuilder sb = (StringBuilder) this.d;
        if (sb.length() == 4) {
            return;
        }
        byte b = 3;
        try {
            performHapticFeedback(3);
        } catch (Exception e) {
            qe4.g(e, true);
        }
        ArrayList arrayList3 = new ArrayList();
        int length = sb.length();
        sb.append(str);
        TextView textView = (TextView) arrayList2.get(length);
        textView.setText(str);
        textView.setTranslationX(d(length));
        Property property = View.SCALE_X;
        arrayList3.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f, 1.0f));
        Property property2 = View.SCALE_Y;
        arrayList3.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, 0.0f, 1.0f));
        Property property3 = View.ALPHA;
        arrayList3.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property3, 0.0f, 1.0f));
        Property property4 = View.TRANSLATION_Y;
        arrayList3.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property4, pm.M(20.0f), 0.0f));
        TextView textView2 = (TextView) arrayList.get(length);
        textView2.setTranslationX(d(length));
        textView2.setAlpha(0.0f);
        arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 0.0f, 1.0f));
        arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 0.0f, 1.0f));
        arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property4, pm.M(20.0f), 0.0f));
        for (int i = length + 1; i < 4; i++) {
            TextView textView3 = (TextView) arrayList2.get(i);
            if (textView3.getAlpha() != 0.0f) {
                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property2, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property3, 0.0f));
            }
            TextView textView4 = (TextView) arrayList.get(i);
            if (textView4.getAlpha() != 0.0f) {
                arrayList3.add(ObjectAnimator.ofFloat(textView4, (Property<TextView, Float>) property, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(textView4, (Property<TextView, Float>) property2, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(textView4, (Property<TextView, Float>) property3, 0.0f));
            }
        }
        zg0 zg0Var = (zg0) this.f;
        if (zg0Var != null) {
            pm.r(zg0Var);
        }
        zg0 zg0Var2 = new zg0(this, length, b);
        this.f = zg0Var2;
        pm.i3(zg0Var2, 1500L);
        for (int i2 = 0; i2 < length; i2++) {
            TextView textView5 = (TextView) arrayList2.get(i2);
            Property property5 = View.TRANSLATION_X;
            arrayList3.add(ObjectAnimator.ofFloat(textView5, (Property<TextView, Float>) property5, d(i2)));
            arrayList3.add(ObjectAnimator.ofFloat(textView5, (Property<TextView, Float>) property, 0.0f));
            arrayList3.add(ObjectAnimator.ofFloat(textView5, (Property<TextView, Float>) property2, 0.0f));
            arrayList3.add(ObjectAnimator.ofFloat(textView5, (Property<TextView, Float>) property3, 0.0f));
            arrayList3.add(ObjectAnimator.ofFloat(textView5, (Property<TextView, Float>) property4, 0.0f));
            TextView textView6 = (TextView) arrayList.get(i2);
            arrayList3.add(ObjectAnimator.ofFloat(textView6, (Property<TextView, Float>) property5, d(i2)));
            arrayList3.add(ObjectAnimator.ofFloat(textView6, (Property<TextView, Float>) property, 1.0f));
            arrayList3.add(ObjectAnimator.ofFloat(textView6, (Property<TextView, Float>) property2, 1.0f));
            arrayList3.add(ObjectAnimator.ofFloat(textView6, (Property<TextView, Float>) property3, 1.0f));
            arrayList3.add(ObjectAnimator.ofFloat(textView6, (Property<TextView, Float>) property4, 0.0f));
        }
        AnimatorSet animatorSet = (AnimatorSet) this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.setDuration(150L);
        ((AnimatorSet) this.e).playTogether(arrayList3);
        ((AnimatorSet) this.e).addListener(new a58(this, (byte) 0));
        ((AnimatorSet) this.e).start();
        ((g58) this.h).e();
    }

    public final void c(boolean z) {
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.b;
        StringBuilder sb = (StringBuilder) this.d;
        if (sb.length() == 0) {
            return;
        }
        zg0 zg0Var = (zg0) this.f;
        if (zg0Var != null) {
            pm.r(zg0Var);
            this.f = null;
        }
        AnimatorSet animatorSet = (AnimatorSet) this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e = null;
        }
        sb.delete(0, sb.length());
        if (z) {
            ArrayList arrayList3 = new ArrayList();
            for (int i = 0; i < 4; i++) {
                TextView textView = (TextView) arrayList2.get(i);
                float alpha = textView.getAlpha();
                Property property = View.ALPHA;
                Property property2 = View.SCALE_Y;
                Property property3 = View.SCALE_X;
                if (alpha != 0.0f) {
                    arrayList3.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property3, 0.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, 0.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
                }
                TextView textView2 = (TextView) arrayList.get(i);
                if (textView2.getAlpha() != 0.0f) {
                    arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, 0.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 0.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 0.0f));
                }
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.e = animatorSet2;
            animatorSet2.setDuration(150L);
            ((AnimatorSet) this.e).playTogether(arrayList3);
            ((AnimatorSet) this.e).addListener(new a58(this, (byte) 2));
            ((AnimatorSet) this.e).start();
        } else {
            for (int i2 = 0; i2 < 4; i2++) {
                ((TextView) arrayList2.get(i2)).setAlpha(0.0f);
                ((TextView) arrayList.get(i2)).setAlpha(0.0f);
            }
        }
        ((g58) this.h).e();
    }

    public final int d(int i) {
        return dd8.x(30.0f, i, (getMeasuredWidth() - (pm.M(30.0f) * ((StringBuilder) this.d).length())) / 2) - pm.M(10.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.dispatchDraw(canvas);
                ((PrivacyControlActivity) this.h).X0();
                break;
            case 2:
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.f;
                paint.setColor(ave.u0(ave.X6, (wue) this.b));
                canvas.drawRect(0.0f, getHeight() - pm.i1(), getWidth(), getHeight(), paint);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSetPressed(boolean z) {
        switch (this.a) {
            case 1:
                break;
            default:
                super.dispatchSetPressed(z);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                return false;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    public final void e(boolean z) {
        ((ImageView) this.c).setVisibility(z ? 0 : 8);
        TextView textView = (TextView) this.d;
        boolean z2 = rf6.a0;
        textView.setLayoutParams(g2i.d(-1, -2.0f, 23, (z2 || !z) ? 22.0f : 53.0f, 0.0f, (z2 && z) ? 53.0f : 22.0f, 0.0f));
    }

    public final void f(String str) {
        ((TextView) this.d).setText(str);
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.a) {
            case 1:
                super.invalidate();
                ((hc2) this.c).invalidate();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 1:
                super.onAttachedToWindow();
                ((PrivacyControlActivity) this.h).X0();
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 1:
                super.onDetachedFromWindow();
                ((PrivacyControlActivity) this.h).X0();
                pf0 pf0Var = (pf0) this.b;
                if (pf0Var != null) {
                    pf0Var.dispose();
                    this.b = null;
                    break;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                Drawable drawable = (Drawable) this.e;
                Drawable r0 = ave.r0();
                if (r0 != null && ((Drawable) this.d) != r0) {
                    pf0 pf0Var = (pf0) this.b;
                    if (pf0Var != null) {
                        pf0Var.dispose();
                        this.b = null;
                    }
                    this.d = r0;
                }
                Drawable drawable2 = (Drawable) this.d;
                if ((drawable2 instanceof ColorDrawable) || (drawable2 instanceof GradientDrawable) || (drawable2 instanceof vk7)) {
                    drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    Drawable drawable3 = (Drawable) this.d;
                    if (drawable3 instanceof qf0) {
                        this.b = ((qf0) drawable3).b(canvas, this);
                    } else {
                        drawable3.draw(canvas);
                    }
                } else if (drawable2 instanceof BitmapDrawable) {
                    if (((BitmapDrawable) drawable2).getTileModeX() == Shader.TileMode.REPEAT) {
                        canvas.save();
                        float f = 2.0f / pm.p;
                        canvas.scale(f, f);
                        ((Drawable) this.d).setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f), (int) Math.ceil(getMeasuredHeight() / f));
                    } else {
                        int measuredHeight = getMeasuredHeight();
                        float max = Math.max(getMeasuredWidth() / ((Drawable) this.d).getIntrinsicWidth(), measuredHeight / ((Drawable) this.d).getIntrinsicHeight());
                        int ceil = (int) Math.ceil(((Drawable) this.d).getIntrinsicWidth() * max);
                        int ceil2 = (int) Math.ceil(((Drawable) this.d).getIntrinsicHeight() * max);
                        int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                        int i = (measuredHeight - ceil2) / 2;
                        canvas.save();
                        canvas.clipRect(0, 0, ceil, getMeasuredHeight());
                        ((Drawable) this.d).setBounds(measuredWidth, i, ceil + measuredWidth, ceil2 + i);
                    }
                    ((Drawable) this.d).draw(canvas);
                    canvas.restore();
                } else {
                    super.onDraw(canvas);
                }
                if (!(getParent() instanceof rb9) || !((rb9) getParent()).h1()) {
                    drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    drawable.draw(canvas);
                    break;
                }
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.c;
                zg0 zg0Var = (zg0) this.f;
                if (zg0Var != null) {
                    pm.r(zg0Var);
                    this.f = null;
                }
                AnimatorSet animatorSet = (AnimatorSet) this.e;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.e = null;
                }
                for (int i5 = 0; i5 < 4; i5++) {
                    int length = ((StringBuilder) this.d).length();
                    ArrayList arrayList2 = (ArrayList) this.b;
                    if (i5 < length) {
                        TextView textView = (TextView) arrayList2.get(i5);
                        textView.setAlpha(0.0f);
                        textView.setScaleX(1.0f);
                        textView.setScaleY(1.0f);
                        textView.setTranslationY(0.0f);
                        textView.setTranslationX(d(i5));
                        TextView textView2 = (TextView) arrayList.get(i5);
                        textView2.setAlpha(1.0f);
                        textView2.setScaleX(1.0f);
                        textView2.setScaleY(1.0f);
                        textView2.setTranslationY(0.0f);
                        textView2.setTranslationX(d(i5));
                    } else {
                        ((TextView) arrayList2.get(i5)).setAlpha(0.0f);
                        ((TextView) arrayList.get(i5)).setAlpha(0.0f);
                    }
                }
                super.onLayout(z, i, i2, i3, i4);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 2:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    private final void b(boolean z) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b58(g58 g58Var, Context context) {
        super(context);
        this.h = g58Var;
        this.b = new ArrayList(4);
        this.c = new ArrayList(4);
        this.d = new StringBuilder(4);
        for (int i = 0; i < 4; i++) {
            TextView textView = new TextView(context);
            textView.setTextColor(-1);
            textView.setTypeface(pm.o());
            textView.setTextSize(1, 36.0f);
            textView.setGravity(17);
            textView.setAlpha(0.0f);
            textView.setPivotX(pm.M(25.0f));
            textView.setPivotY(pm.M(25.0f));
            addView(textView, g2i.e(50, 50, 51));
            ((ArrayList) this.b).add(textView);
            TextView textView2 = new TextView(context);
            textView2.setTextColor(-1);
            textView2.setTypeface(pm.o());
            textView2.setTextSize(1, 36.0f);
            textView2.setGravity(17);
            textView2.setAlpha(0.0f);
            textView2.setText("•");
            textView2.setPivotX(pm.M(25.0f));
            textView2.setPivotY(pm.M(25.0f));
            addView(textView2, g2i.e(50, 50, 51));
            ((ArrayList) this.c).add(textView2);
        }
    }

    public b58(Context context, wue wueVar) {
        super(context);
        this.f = new Paint(1);
        this.b = wueVar;
        TextView textView = new TextView(context);
        this.d = textView;
        qp8.w(textView, 1, 20.0f);
        textView.setGravity(rf6.a0 ? 5 : 3);
        bwe.X(textView, ave.d5, wueVar);
        boolean z = rf6.a0;
        addView(textView, g2i.d(-1, -2.0f, 23, z ? 16.0f : 53.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ze0 ze0Var = new ze0(false);
        this.e = ze0Var;
        imageView.setImageDrawable(ze0Var);
        ze0Var.a(-1);
        ze0Var.b(-1);
        ze0Var.k = 220.0f;
        addView(imageView, g2i.d(24, 24.0f, (rf6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new nea(this, (byte) 22));
    }
}
