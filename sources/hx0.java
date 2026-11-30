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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hx0 extends FrameLayout {
    public final gm a;
    public final ImageView b;
    public final ImageView c;
    public final byte d;
    public boolean e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public hx0(int i, trb trbVar, Context context) {
        super(context);
        this.f = false;
        this.d = i;
        if (i != 4) {
            setBackgroundDrawable(xrb.K0(trbVar, false));
        }
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        vsb.s(imageView, xrb.J5, trbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, rwe.e(56, 48, (xd6.a0 ? 5 : 3) | 16));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        vsb.s(imageView2, xrb.h7, trbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView2, rwe.e(56, 48, (xd6.a0 ? 3 : 5) | 16));
        gm gmVar = new gm(context);
        this.a = gmVar;
        gmVar.setLines(1);
        gmVar.setSingleLine(true);
        gmVar.setGravity(1);
        gmVar.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0 || i == 4) {
            vsb.X(gmVar, xrb.j5, trbVar);
            gmVar.setTextSize(1, 16.0f);
            addView(gmVar, rwe.e(-2, -2, (xd6.a0 ? 5 : 3) | 16));
            return;
        }
        if (i == 1) {
            gmVar.setGravity(17);
            vsb.X(gmVar, xrb.j5, trbVar);
            gmVar.setTextSize(1, 14.0f);
            gmVar.setTypeface(hl.o());
            addView(gmVar, rwe.c(-1.0f, -1));
            return;
        }
        if (i == 2) {
            gmVar.setGravity(17);
            vsb.X(gmVar, xrb.Ji, trbVar);
            gmVar.setTextSize(1, 14.0f);
            gmVar.setTypeface(hl.o());
            gmVar.setBackground(prb.e(xrb.v0(xrb.Fi, trbVar), 6.0f));
            addView(gmVar, rwe.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        }
    }

    public final void a(CharSequence charSequence, int i, Drawable drawable, boolean z) {
        gm gmVar = this.a;
        gmVar.setText(charSequence);
        ImageView imageView = this.b;
        if (i == 0 && drawable == null) {
            imageView.setVisibility(4);
            gmVar.setPadding(hl.M(z ? 21.0f : 16.0f), 0, hl.M(z ? 21.0f : 16.0f), 0);
            return;
        }
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setImageResource(i);
        }
        imageView.setVisibility(0);
        boolean z2 = xd6.a0;
        if (z) {
            gmVar.setPadding(hl.M(z2 ? 21.0f : 72.0f), 0, hl.M(xd6.a0 ? 72.0f : 21.0f), 0);
            imageView.setPadding(xd6.a0 ? 0 : hl.M(5.0f), 0, xd6.a0 ? hl.M(5.0f) : 5, 0);
        } else {
            gmVar.setPadding(hl.M(z2 ? 16.0f : 72.0f), 0, hl.M(xd6.a0 ? 72.0f : 16.0f), 0);
            imageView.setPadding(0, 0, 0, 0);
        }
    }

    public ImageView getImageView() {
        return this.b;
    }

    public gm getTextView() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(i3), TLObject.FLAG_30));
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
