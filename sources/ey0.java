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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ey0 extends FrameLayout {
    public final nm a;
    public final ImageView b;
    public final ImageView c;
    public final byte d;
    public boolean e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public ey0(int i, rtb rtbVar, Context context) {
        super(context);
        this.f = false;
        this.d = i;
        if (i != 4) {
            setBackgroundDrawable(wtb.K0(rtbVar, false));
        }
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        uub.s(imageView, wtb.J5, rtbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, sye.e(56, 48, (of6.a0 ? 5 : 3) | 16));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        uub.s(imageView2, wtb.h7, rtbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView2, sye.e(56, 48, (of6.a0 ? 3 : 5) | 16));
        nm nmVar = new nm(context);
        this.a = nmVar;
        nmVar.setLines(1);
        nmVar.setSingleLine(true);
        nmVar.setGravity(1);
        nmVar.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0 || i == 4) {
            uub.X(nmVar, wtb.j5, rtbVar);
            nmVar.setTextSize(1, 16.0f);
            addView(nmVar, sye.e(-2, -2, (of6.a0 ? 5 : 3) | 16));
            return;
        }
        if (i == 1) {
            nmVar.setGravity(17);
            uub.X(nmVar, wtb.j5, rtbVar);
            nmVar.setTextSize(1, 14.0f);
            nmVar.setTypeface(ol.o());
            addView(nmVar, sye.c(-1.0f, -1));
            return;
        }
        if (i == 2) {
            nmVar.setGravity(17);
            uub.X(nmVar, wtb.Ji, rtbVar);
            nmVar.setTextSize(1, 14.0f);
            nmVar.setTypeface(ol.o());
            nmVar.setBackground(ntb.e(wtb.v0(wtb.Fi, rtbVar), 6.0f));
            addView(nmVar, sye.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        }
    }

    public final void a(CharSequence charSequence, int i, Drawable drawable, boolean z) {
        nm nmVar = this.a;
        nmVar.setText(charSequence);
        ImageView imageView = this.b;
        if (i == 0 && drawable == null) {
            imageView.setVisibility(4);
            nmVar.setPadding(ol.M(z ? 21.0f : 16.0f), 0, ol.M(z ? 21.0f : 16.0f), 0);
            return;
        }
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setImageResource(i);
        }
        imageView.setVisibility(0);
        boolean z2 = of6.a0;
        if (z) {
            nmVar.setPadding(ol.M(z2 ? 21.0f : 72.0f), 0, ol.M(of6.a0 ? 72.0f : 21.0f), 0);
            imageView.setPadding(of6.a0 ? 0 : ol.M(5.0f), 0, of6.a0 ? ol.M(5.0f) : 5, 0);
        } else {
            nmVar.setPadding(ol.M(z2 ? 16.0f : 72.0f), 0, ol.M(of6.a0 ? 72.0f : 16.0f), 0);
            imageView.setPadding(0, 0, 0, 0);
        }
    }

    public ImageView getImageView() {
        return this.b;
    }

    public nm getTextView() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(i3), TLObject.FLAG_30));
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
