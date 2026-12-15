// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class py0 extends FrameLayout {
    public final an a;
    public final ImageView b;
    public final ImageView c;
    public final byte d;
    public boolean e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public py0(int i, cyb cybVar, Context context) {
        super(context);
        this.f = false;
        this.d = i;
        if (i != 4) {
            setBackgroundDrawable(gyb.J0(cybVar, false));
        }
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        izb.s(imageView, gyb.D5, cybVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, l3f.e(56, 48, (ki6.a0 ? 5 : 3) | 16));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        izb.s(imageView2, gyb.b7, cybVar, PorterDuff.Mode.SRC_IN);
        addView(imageView2, l3f.e(56, 48, (ki6.a0 ? 3 : 5) | 16));
        an anVar = new an(context);
        this.a = anVar;
        anVar.setLines(1);
        anVar.setSingleLine(true);
        anVar.setGravity(1);
        anVar.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0 || i == 4) {
            izb.X(anVar, gyb.d5, cybVar);
            anVar.setTextSize(1, 16.0f);
            addView(anVar, l3f.e(-2, -2, (ki6.a0 ? 5 : 3) | 16));
            return;
        }
        if (i == 1) {
            anVar.setGravity(17);
            izb.X(anVar, gyb.d5, cybVar);
            anVar.setTextSize(1, 14.0f);
            anVar.setTypeface(bm.o());
            addView(anVar, l3f.c(-1.0f, -1));
            return;
        }
        if (i == 2) {
            anVar.setGravity(17);
            izb.X(anVar, gyb.Bi, cybVar);
            anVar.setTextSize(1, 14.0f);
            anVar.setTypeface(bm.o());
            anVar.setBackground(yxb.e(gyb.u0(gyb.xi, cybVar), 6.0f));
            addView(anVar, l3f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        }
    }

    public final void a(CharSequence charSequence, int i, Drawable drawable, boolean z) {
        an anVar = this.a;
        anVar.setText(charSequence);
        ImageView imageView = this.b;
        if (i == 0 && drawable == null) {
            imageView.setVisibility(4);
            anVar.setPadding(bm.M(z ? 21.0f : 16.0f), 0, bm.M(z ? 21.0f : 16.0f), 0);
            return;
        }
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setImageResource(i);
        }
        imageView.setVisibility(0);
        boolean z2 = ki6.a0;
        if (z) {
            anVar.setPadding(bm.M(z2 ? 21.0f : 72.0f), 0, bm.M(ki6.a0 ? 72.0f : 21.0f), 0);
            imageView.setPadding(ki6.a0 ? 0 : bm.M(5.0f), 0, ki6.a0 ? bm.M(5.0f) : 5, 0);
        } else {
            anVar.setPadding(bm.M(z2 ? 16.0f : 72.0f), 0, bm.M(ki6.a0 ? 72.0f : 16.0f), 0);
            imageView.setPadding(0, 0, 0, 0);
        }
    }

    public ImageView getImageView() {
        return this.b;
    }

    public an getTextView() {
        return this.a;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.f) {
            accessibilityNodeInfo.setSelected(true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.d;
        int i3 = b == 2 ? 80 : 48;
        if (b == 0) {
            i = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(i3), TLObject.FLAG_30));
    }

    public void setChecked(boolean z) {
        this.e = z;
        this.c.setImageResource(z ? R.drawable.checkbig : 0);
    }

    public void setGravity(int i) {
        this.a.setGravity(i);
    }

    public void setIconColor(int i) {
        this.b.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }
}
