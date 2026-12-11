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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class py0 extends FrameLayout {
    public final zm a;
    public final ImageView b;
    public final ImageView c;
    public final byte d;
    public boolean e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public py0(int i, ewb ewbVar, Context context) {
        super(context);
        this.f = false;
        this.d = i;
        if (i != 4) {
            setBackgroundDrawable(jwb.L0(ewbVar, false));
        }
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        hxb.s(imageView, jwb.J5, ewbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, b1f.e(56, 48, (jh6.a0 ? 5 : 3) | 16));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        hxb.s(imageView2, jwb.h7, ewbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView2, b1f.e(56, 48, (jh6.a0 ? 3 : 5) | 16));
        zm zmVar = new zm(context);
        this.a = zmVar;
        zmVar.setLines(1);
        zmVar.setSingleLine(true);
        zmVar.setGravity(1);
        zmVar.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0 || i == 4) {
            hxb.X(zmVar, jwb.j5, ewbVar);
            zmVar.setTextSize(1, 16.0f);
            addView(zmVar, b1f.e(-2, -2, (jh6.a0 ? 5 : 3) | 16));
            return;
        }
        if (i == 1) {
            zmVar.setGravity(17);
            hxb.X(zmVar, jwb.j5, ewbVar);
            zmVar.setTextSize(1, 14.0f);
            zmVar.setTypeface(am.o());
            addView(zmVar, b1f.c(-1.0f, -1));
            return;
        }
        if (i == 2) {
            zmVar.setGravity(17);
            hxb.X(zmVar, jwb.Hi, ewbVar);
            zmVar.setTextSize(1, 14.0f);
            zmVar.setTypeface(am.o());
            zmVar.setBackground(awb.e(jwb.w0(jwb.Di, ewbVar), 6.0f));
            addView(zmVar, b1f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        }
    }

    public final void a(CharSequence charSequence, int i, Drawable drawable, boolean z) {
        zm zmVar = this.a;
        zmVar.setText(charSequence);
        ImageView imageView = this.b;
        if (i == 0 && drawable == null) {
            imageView.setVisibility(4);
            zmVar.setPadding(am.M(z ? 21.0f : 16.0f), 0, am.M(z ? 21.0f : 16.0f), 0);
            return;
        }
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setImageResource(i);
        }
        imageView.setVisibility(0);
        boolean z2 = jh6.a0;
        if (z) {
            zmVar.setPadding(am.M(z2 ? 21.0f : 72.0f), 0, am.M(jh6.a0 ? 72.0f : 21.0f), 0);
            imageView.setPadding(jh6.a0 ? 0 : am.M(5.0f), 0, jh6.a0 ? am.M(5.0f) : 5, 0);
        } else {
            zmVar.setPadding(am.M(z2 ? 16.0f : 72.0f), 0, am.M(jh6.a0 ? 72.0f : 16.0f), 0);
            imageView.setPadding(0, 0, 0, 0);
        }
    }

    public ImageView getImageView() {
        return this.b;
    }

    public zm getTextView() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(i3), TLObject.FLAG_30));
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
