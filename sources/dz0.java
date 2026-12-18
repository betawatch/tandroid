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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dz0 extends FrameLayout {
    public final bn a;
    public final ImageView b;
    public final ImageView c;
    public final byte d;
    public boolean e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public dz0(int i, f6c f6cVar, Context context) {
        super(context);
        this.f = false;
        this.d = i;
        if (i != 4) {
            setBackgroundDrawable(j6c.J0(f6cVar, false));
        }
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        m7c.s(imageView, j6c.D5, f6cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, zdf.e(56, 48, (on6.a0 ? 5 : 3) | 16));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        m7c.s(imageView2, j6c.b7, f6cVar, PorterDuff.Mode.SRC_IN);
        addView(imageView2, zdf.e(56, 48, (on6.a0 ? 3 : 5) | 16));
        bn bnVar = new bn(context);
        this.a = bnVar;
        bnVar.setLines(1);
        bnVar.setSingleLine(true);
        bnVar.setGravity(1);
        bnVar.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0 || i == 4) {
            m7c.X(bnVar, j6c.d5, f6cVar);
            bnVar.setTextSize(1, 16.0f);
            addView(bnVar, zdf.e(-2, -2, (on6.a0 ? 5 : 3) | 16));
            return;
        }
        if (i == 1) {
            bnVar.setGravity(17);
            m7c.X(bnVar, j6c.d5, f6cVar);
            bnVar.setTextSize(1, 14.0f);
            bnVar.setTypeface(cm.o());
            addView(bnVar, zdf.c(-1.0f, -1));
            return;
        }
        if (i == 2) {
            bnVar.setGravity(17);
            m7c.X(bnVar, j6c.Bi, f6cVar);
            bnVar.setTextSize(1, 14.0f);
            bnVar.setTypeface(cm.o());
            bnVar.setBackground(b6c.e(j6c.u0(j6c.xi, f6cVar), 6.0f));
            addView(bnVar, zdf.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        }
    }

    public final void a(CharSequence charSequence, int i, Drawable drawable, boolean z) {
        bn bnVar = this.a;
        bnVar.setText(charSequence);
        ImageView imageView = this.b;
        if (i == 0 && drawable == null) {
            imageView.setVisibility(4);
            bnVar.setPadding(cm.M(z ? 21.0f : 16.0f), 0, cm.M(z ? 21.0f : 16.0f), 0);
            return;
        }
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setImageResource(i);
        }
        imageView.setVisibility(0);
        boolean z2 = on6.a0;
        if (z) {
            bnVar.setPadding(cm.M(z2 ? 21.0f : 72.0f), 0, cm.M(on6.a0 ? 72.0f : 21.0f), 0);
            imageView.setPadding(on6.a0 ? 0 : cm.M(5.0f), 0, on6.a0 ? cm.M(5.0f) : 5, 0);
        } else {
            bnVar.setPadding(cm.M(z2 ? 16.0f : 72.0f), 0, cm.M(on6.a0 ? 72.0f : 16.0f), 0);
            imageView.setPadding(0, 0, 0, 0);
        }
    }

    public ImageView getImageView() {
        return this.b;
    }

    public bn getTextView() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(i3), TLObject.FLAG_30));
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
