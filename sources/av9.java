// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextPaint;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class av9 extends FrameLayout {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public final Object f;

    public av9(Context context, uub uubVar) {
        super(context);
        this.b = -1;
        int i = 0;
        this.c = 0;
        this.f = new ubb((Object) this, (byte) 19);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        addView(imageView, -1, -1);
        View view = new View(context);
        view.setBackgroundColor(1677721600);
        addView(view, -1, -1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, an.M(48.0f), 0, an.M(48.0f));
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(an.o());
        textView.setText(oo6.M0(2131744216, null));
        textView.setTextSize(1, 20.0f);
        linearLayout.addView(textView, hyg.o(-2, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextColor(-1761607681);
        textView2.setText(oo6.M0(2131744213, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, hyg.k(68.0f, 8.0f, 68.0f, 36.0f, -2, -2));
        ArrayList arrayList = new ArrayList(4);
        this.d = arrayList;
        arrayList.add(new qob(context, R.raw.stories_intro_go_forward, oo6.M0(2131744220, null), oo6.M0(2131744219, null)));
        arrayList.add(new qob(context, R.raw.stories_intro_pause, oo6.M0(2131744215, null), oo6.M0(2131744214, null)));
        arrayList.add(new qob(context, R.raw.stories_intro_go_back, oo6.M0(2131744222, null), oo6.M0(2131744221, null)));
        arrayList.add(new qob(context, R.raw.stories_intro_go_to_next, oo6.M0(2131744218, null), oo6.M0(2131744217, null)));
        int measuredWidth = uubVar.getMeasuredWidth() - an.M(100.0f);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            qob qobVar = (qob) obj;
            TextPaint textPaint = qobVar.e;
            String str = qobVar.a;
            int length = str.length();
            Rect rect = qobVar.r;
            textPaint.getTextBounds(str, 0, length, rect);
            int width = rect.width();
            TextPaint textPaint2 = qobVar.f;
            String str2 = qobVar.b;
            textPaint2.getTextBounds(str2, 0, str2.length(), rect);
            int max = Math.max(width, rect.width()) + an.M(8.0f) + an.M(88.0f);
            if (max > measuredWidth) {
                measuredWidth = max;
            }
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(an.M(8.0f) + measuredWidth > uubVar.getMeasuredWidth() ? uubVar.getMeasuredWidth() - an.M(8.0f) : measuredWidth, an.M(64.0f));
        layoutParams.setMargins(0, an.M(5.0f), 0, an.M(5.0f));
        ArrayList arrayList2 = (ArrayList) this.d;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            linearLayout.addView((qob) obj2, layoutParams);
        }
        TextView textView3 = new TextView(context);
        textView3.setTextColor(-1);
        textView3.setTypeface(an.o());
        textView3.setText(oo6.M0(2131744223, null));
        textView3.setTextSize(1, 14.0f);
        linearLayout.addView(textView3, hyg.k(0.0f, 73.0f, 0.0f, 0.0f, -2, -2));
        addView(linearLayout, hyg.e(-1, -2, 17));
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getContext().getResources(), an.l2(12.0f, 10, uubVar));
        bitmapDrawable.setColorFilter(new PorterDuffColorFilter(-587202560, PorterDuff.Mode.DST_OVER));
        imageView.setImageDrawable(bitmapDrawable);
        getViewTreeObserver().addOnGlobalLayoutListener(new pob(this, textView3, uubVar, textView2));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = (ValueAnimator) this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.e = ofFloat;
        if (z) {
            ofFloat.setStartDelay(50L);
        }
        ((ValueAnimator) this.e).setDuration(350L);
        ((ValueAnimator) this.e).setInterpolator(new AccelerateDecelerateInterpolator());
        ((ValueAnimator) this.e).getCurrentPlayTime();
        ((ValueAnimator) this.e).addListener(new xbb(this, (byte) 7));
        ((ValueAnimator) this.e).addUpdateListener(new gfa(this, (byte) 28));
        ((ValueAnimator) this.e).start();
        an.i3((ubb) this.f, (((qob) ((ArrayList) this.d).get(this.c)).c.n() << 1) + 100);
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.d;
        an.r((ubb) this.f);
        ValueAnimator valueAnimator = (ValueAnimator) this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.e = null;
        }
        int i = this.b;
        if (i != -1) {
            qob qobVar = (qob) arrayList.get(i);
            qi9 qi9Var = qobVar.c;
            qi9Var.I(0);
            qi9Var.stop();
            qobVar.n = 0.0f;
            qobVar.invalidate();
        }
        qob qobVar2 = (qob) arrayList.get(this.c);
        qi9 qi9Var2 = qobVar2.c;
        qi9Var2.I(0);
        qi9Var2.stop();
        qobVar2.n = 0.0f;
        qobVar2.invalidate();
        c();
    }

    public final void c() {
        int i = this.c + 1;
        this.c = i;
        ArrayList arrayList = (ArrayList) this.d;
        if (i >= arrayList.size()) {
            this.c = 0;
        }
        int i2 = this.b + 1;
        this.b = i2;
        if (i2 >= arrayList.size()) {
            this.b = 0;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                int u0 = fqd.u0(fqd.b5, (bqd) this.e);
                Paint paint = (Paint) this.d;
                if (paint.getShader() == null || this.b != u0 || this.c != getHeight()) {
                    this.b = u0;
                    this.c = getHeight();
                    int alpha = Color.alpha(u0);
                    paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, an.M(24.0f), new int[]{fr2.p(u0, 0), fr2.p(u0, (alpha * q28.i2) / q28.d4), fr2.p(u0, (alpha * q28.G3) / q28.d4), u0}, new float[]{0.0f, 0.45f, 0.8f, 1.0f}, Shader.TileMode.CLAMP));
                }
                paint.setAlpha((int) (((float[]) this.f)[0] * 255.0f));
                canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av9(Context context, bqd bqdVar, float[] fArr) {
        super(context);
        this.e = bqdVar;
        this.f = fArr;
        this.d = new Paint();
        setWillNotDraw(false);
    }
}
