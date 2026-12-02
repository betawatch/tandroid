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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ey0 extends FrameLayout {
    public final nm a;
    public final ImageView b;
    public final ImageView c;
    public final byte d;
    public boolean e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public ey0(int i, stb stbVar, Context context) {
        super(context);
        this.f = false;
        this.d = i;
        if (i != 4) {
            setBackgroundDrawable(xtb.K0(stbVar, false));
        }
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        vub.s(imageView, xtb.J5, stbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, tye.e(56, 48, (pf6.a0 ? 5 : 3) | 16));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        vub.s(imageView2, xtb.h7, stbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView2, tye.e(56, 48, (pf6.a0 ? 3 : 5) | 16));
        nm nmVar = new nm(context);
        this.a = nmVar;
        nmVar.setLines(1);
        nmVar.setSingleLine(true);
        nmVar.setGravity(1);
        nmVar.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0 || i == 4) {
            vub.X(nmVar, xtb.j5, stbVar);
            nmVar.setTextSize(1, 16.0f);
            addView(nmVar, tye.e(-2, -2, (pf6.a0 ? 5 : 3) | 16));
            return;
        }
        if (i == 1) {
            nmVar.setGravity(17);
            vub.X(nmVar, xtb.j5, stbVar);
            nmVar.setTextSize(1, 14.0f);
            nmVar.setTypeface(ol.o());
            addView(nmVar, tye.c(-1.0f, -1));
            return;
        }
        if (i == 2) {
            nmVar.setGravity(17);
            vub.X(nmVar, xtb.Ji, stbVar);
            nmVar.setTextSize(1, 14.0f);
            nmVar.setTypeface(ol.o());
            nmVar.setBackground(otb.e(xtb.v0(xtb.Fi, stbVar), 6.0f));
            addView(nmVar, tye.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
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
        boolean z2 = pf6.a0;
        if (z) {
            nmVar.setPadding(ol.M(z2 ? 21.0f : 72.0f), 0, ol.M(pf6.a0 ? 72.0f : 21.0f), 0);
            imageView.setPadding(pf6.a0 ? 0 : ol.M(5.0f), 0, pf6.a0 ? ol.M(5.0f) : 5, 0);
        } else {
            nmVar.setPadding(ol.M(z2 ? 16.0f : 72.0f), 0, ol.M(pf6.a0 ? 72.0f : 16.0f), 0);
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
