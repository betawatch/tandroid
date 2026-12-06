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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ky0 extends FrameLayout {
    public final tm a;
    public final ImageView b;
    public final ImageView c;
    public final byte d;
    public boolean e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public ky0(int i, nvb nvbVar, Context context) {
        super(context);
        this.f = false;
        this.d = i;
        if (i != 4) {
            setBackgroundDrawable(svb.L0(nvbVar, false));
        }
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        qwb.s(imageView, svb.J5, nvbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, n0f.e(56, 48, (fg6.a0 ? 5 : 3) | 16));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        qwb.s(imageView2, svb.h7, nvbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView2, n0f.e(56, 48, (fg6.a0 ? 3 : 5) | 16));
        tm tmVar = new tm(context);
        this.a = tmVar;
        tmVar.setLines(1);
        tmVar.setSingleLine(true);
        tmVar.setGravity(1);
        tmVar.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0 || i == 4) {
            qwb.X(tmVar, svb.j5, nvbVar);
            tmVar.setTextSize(1, 16.0f);
            addView(tmVar, n0f.e(-2, -2, (fg6.a0 ? 5 : 3) | 16));
            return;
        }
        if (i == 1) {
            tmVar.setGravity(17);
            qwb.X(tmVar, svb.j5, nvbVar);
            tmVar.setTextSize(1, 14.0f);
            tmVar.setTypeface(ul.o());
            addView(tmVar, n0f.c(-1.0f, -1));
            return;
        }
        if (i == 2) {
            tmVar.setGravity(17);
            qwb.X(tmVar, svb.Hi, nvbVar);
            tmVar.setTextSize(1, 14.0f);
            tmVar.setTypeface(ul.o());
            tmVar.setBackground(jvb.e(svb.w0(svb.Di, nvbVar), 6.0f));
            addView(tmVar, n0f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        }
    }

    public final void a(CharSequence charSequence, int i, Drawable drawable, boolean z) {
        tm tmVar = this.a;
        tmVar.setText(charSequence);
        ImageView imageView = this.b;
        if (i == 0 && drawable == null) {
            imageView.setVisibility(4);
            tmVar.setPadding(ul.M(z ? 21.0f : 16.0f), 0, ul.M(z ? 21.0f : 16.0f), 0);
            return;
        }
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setImageResource(i);
        }
        imageView.setVisibility(0);
        boolean z2 = fg6.a0;
        if (z) {
            tmVar.setPadding(ul.M(z2 ? 21.0f : 72.0f), 0, ul.M(fg6.a0 ? 72.0f : 21.0f), 0);
            imageView.setPadding(fg6.a0 ? 0 : ul.M(5.0f), 0, fg6.a0 ? ul.M(5.0f) : 5, 0);
        } else {
            tmVar.setPadding(ul.M(z2 ? 16.0f : 72.0f), 0, ul.M(fg6.a0 ? 72.0f : 16.0f), 0);
            imageView.setPadding(0, 0, 0, 0);
        }
    }

    public ImageView getImageView() {
        return this.b;
    }

    public tm getTextView() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(i3), TLObject.FLAG_30));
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
