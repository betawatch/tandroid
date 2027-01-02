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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ef9 extends FrameLayout {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public final Object f;

    public ef9(Context context, k9b k9bVar) {
        super(context);
        this.b = -1;
        int i = 0;
        this.c = 0;
        this.f = new kqa((Object) this, (byte) 20);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        addView(imageView, -1, -1);
        View view = new View(context);
        view.setBackgroundColor(1677721600);
        addView(view, -1, -1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, pm.M(48.0f), 0, pm.M(48.0f));
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(pm.o());
        textView.setText(md6.M0(2131744146, null));
        textView.setTextSize(1, 20.0f);
        linearLayout.addView(textView, f2i.o(-2, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextColor(-1761607681);
        textView2.setText(md6.M0(2131744143, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, f2i.k(68.0f, 8.0f, 68.0f, 36.0f, -2, -2));
        ArrayList arrayList = new ArrayList(4);
        this.d = arrayList;
        arrayList.add(new r3b(context, R.raw.stories_intro_go_forward, md6.M0(2131744150, null), md6.M0(2131744149, null)));
        arrayList.add(new r3b(context, R.raw.stories_intro_pause, md6.M0(2131744145, null), md6.M0(2131744144, null)));
        arrayList.add(new r3b(context, R.raw.stories_intro_go_back, md6.M0(2131744152, null), md6.M0(2131744151, null)));
        arrayList.add(new r3b(context, R.raw.stories_intro_go_to_next, md6.M0(2131744148, null), md6.M0(2131744147, null)));
        int measuredWidth = k9bVar.getMeasuredWidth() - pm.M(100.0f);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            r3b r3bVar = (r3b) obj;
            TextPaint textPaint = r3bVar.e;
            String str = r3bVar.a;
            int length = str.length();
            Rect rect = r3bVar.r;
            textPaint.getTextBounds(str, 0, length, rect);
            int width = rect.width();
            TextPaint textPaint2 = r3bVar.f;
            String str2 = r3bVar.b;
            textPaint2.getTextBounds(str2, 0, str2.length(), rect);
            int max = Math.max(width, rect.width()) + pm.M(8.0f) + pm.M(88.0f);
            if (max > measuredWidth) {
                measuredWidth = max;
            }
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(pm.M(8.0f) + measuredWidth > k9bVar.getMeasuredWidth() ? k9bVar.getMeasuredWidth() - pm.M(8.0f) : measuredWidth, pm.M(64.0f));
        layoutParams.setMargins(0, pm.M(5.0f), 0, pm.M(5.0f));
        ArrayList arrayList2 = (ArrayList) this.d;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            linearLayout.addView((r3b) obj2, layoutParams);
        }
        TextView textView3 = new TextView(context);
        textView3.setTextColor(-1);
        textView3.setTypeface(pm.o());
        textView3.setText(md6.M0(2131744153, null));
        textView3.setTextSize(1, 14.0f);
        linearLayout.addView(textView3, f2i.k(0.0f, 73.0f, 0.0f, 0.0f, -2, -2));
        addView(linearLayout, f2i.e(-1, -2, 17));
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getContext().getResources(), pm.l2(12.0f, 10, k9bVar));
        bitmapDrawable.setColorFilter(new PorterDuffColorFilter(-587202560, PorterDuff.Mode.DST_OVER));
        imageView.setImageDrawable(bitmapDrawable);
        getViewTreeObserver().addOnGlobalLayoutListener(new q3b(this, textView3, k9bVar, textView2));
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
        ((ValueAnimator) this.e).addListener(new qna(this, (byte) 8));
        ((ValueAnimator) this.e).addUpdateListener(new vx9(this, (byte) 28));
        ((ValueAnimator) this.e).start();
        pm.i3((kqa) this.f, (((r3b) ((ArrayList) this.d).get(this.c)).c.n() << 1) + 100);
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.d;
        pm.r((kqa) this.f);
        ValueAnimator valueAnimator = (ValueAnimator) this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.e = null;
        }
        int i = this.b;
        if (i != -1) {
            r3b r3bVar = (r3b) arrayList.get(i);
            n39 n39Var = r3bVar.c;
            n39Var.I(0);
            n39Var.stop();
            r3bVar.n = 0.0f;
            r3bVar.invalidate();
        }
        r3b r3bVar2 = (r3b) arrayList.get(this.c);
        n39 n39Var2 = r3bVar2.c;
        n39Var2.I(0);
        n39Var2.stop();
        r3bVar2.n = 0.0f;
        r3bVar2.invalidate();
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
                int u0 = eve.u0(eve.b5, (ave) this.e);
                Paint paint = (Paint) this.d;
                if (paint.getShader() == null || this.b != u0 || this.c != getHeight()) {
                    this.b = u0;
                    this.c = getHeight();
                    int alpha = Color.alpha(u0);
                    paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(24.0f), new int[]{im2.p(u0, 0), im2.p(u0, (alpha * jq7.i2) / jq7.d4), im2.p(u0, (alpha * jq7.G3) / jq7.d4), u0}, new float[]{0.0f, 0.45f, 0.8f, 1.0f}, Shader.TileMode.CLAMP));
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
    public ef9(Context context, ave aveVar, float[] fArr) {
        super(context);
        this.e = aveVar;
        this.f = fArr;
        this.d = new Paint();
        setWillNotDraw(false);
    }
}
