// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class je9 extends FrameLayout {
    public final /* synthetic */ byte a = 1;
    public float b;
    public final ImageView c;
    public final KeyEvent.Callback d;

    public je9(Context context) {
        super(context);
        this.b = 12.0f;
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, zdf.d(24, 24.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTypeface(cm.o());
        textView.setTextSize(1, 12.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        addView(textView, zdf.d(-1, -2.0f, 49, 4.0f, 35.0f, 4.0f, 0.0f));
    }

    public final void a(int i, CharSequence charSequence, boolean z) {
        ImageView imageView = this.c;
        if (z) {
            cm.O3(imageView, i);
        } else {
            imageView.setImageResource(i);
        }
        ((TextView) this.d).setText(charSequence);
        requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00aa  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int i3;
        boolean z;
        int i4;
        StaticLayout staticLayout;
        byte b = this.a;
        ImageView imageView = this.c;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                ei9 ei9Var = ((ke9) callback).p1;
                float measuredHeight = (r3.o1 / 768.0f) * ((d61) imageView).getMeasuredHeight();
                if (this.b != measuredHeight) {
                    this.b = measuredHeight;
                    ViewGroup.LayoutParams layoutParams = ei9Var.getLayoutParams();
                    int i5 = (int) measuredHeight;
                    ei9Var.getLayoutParams().width = i5;
                    layoutParams.height = i5;
                    super.onMeasure(i, i2);
                    break;
                }
                break;
            default:
                int size = View.MeasureSpec.getSize(i) - cm.M(8.0f);
                TextView textView = (TextView) callback;
                CharSequence text = textView.getText();
                if (size > 0 && !TextUtils.isEmpty(text)) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) textView.getLayoutParams();
                    TextPaint textPaint = new TextPaint(textView.getPaint());
                    textPaint.setTextSize(cm.M(this.b));
                    float measureText = textPaint.measureText(text, 0, text.length());
                    float f = this.b;
                    float f2 = size;
                    if (measureText > f2) {
                        textPaint.setTextSize(cm.M(f - 1.0f));
                        String[] split = text.toString().split("\\s+");
                        int length = split.length;
                        int i6 = 0;
                        while (true) {
                            if (i6 >= length) {
                                i3 = 2;
                                staticLayout = new StaticLayout(text, textPaint, size, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                            } else if (textPaint.measureText(split[i6]) > f2) {
                                staticLayout = null;
                                i3 = 2;
                            } else {
                                i6++;
                            }
                        }
                        if (staticLayout == null || staticLayout.getLineCount() > i3) {
                            f = Math.max(8.0f, (this.b * f2) / measureText);
                        } else {
                            f = this.b - 1.0f;
                            i4 = i3;
                            z = true;
                            textView.setTextSize(z ? 1 : 0, f);
                            textView.setMaxLines(i4);
                            textView.setSingleLine(i4 != z ? z ? 1 : 0 : false);
                            textView.setLineSpacing(0.0f, i4 == i3 ? 0.85f : 1.0f);
                            if (i4 == i3) {
                                z = false;
                            }
                            textView.setIncludeFontPadding(z);
                            layoutParams2.topMargin = cm.M(i4 != i3 ? 29.0f : 35.0f);
                            ((FrameLayout.LayoutParams) imageView.getLayoutParams()).topMargin = cm.M(i4 == i3 ? 4.0f : 8.0f);
                        }
                    } else {
                        i3 = 2;
                    }
                    z = true;
                    i4 = 1;
                    textView.setTextSize(z ? 1 : 0, f);
                    textView.setMaxLines(i4);
                    textView.setSingleLine(i4 != z ? z ? 1 : 0 : false);
                    textView.setLineSpacing(0.0f, i4 == i3 ? 0.85f : 1.0f);
                    if (i4 == i3) {
                    }
                    textView.setIncludeFontPadding(z);
                    layoutParams2.topMargin = cm.M(i4 != i3 ? 29.0f : 35.0f);
                    ((FrameLayout.LayoutParams) imageView.getLayoutParams()).topMargin = cm.M(i4 == i3 ? 4.0f : 8.0f);
                }
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je9(ke9 ke9Var, Context context, d61 d61Var) {
        super(context);
        this.d = ke9Var;
        this.c = d61Var;
    }
}
