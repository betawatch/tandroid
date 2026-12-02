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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class sx0 extends FrameLayout {
    public final fm a;
    public final ImageView b;
    public final ImageView c;
    public final byte d;
    public boolean e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public sx0(int i, atb atbVar, Context context) {
        super(context);
        this.f = false;
        this.d = i;
        if (i != 4) {
            setBackgroundDrawable(etb.K0(atbVar, false));
        }
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        cub.s(imageView, etb.J5, atbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, vxe.e(56, 48, (ue6.a0 ? 5 : 3) | 16));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        cub.s(imageView2, etb.h7, atbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView2, vxe.e(56, 48, (ue6.a0 ? 3 : 5) | 16));
        fm fmVar = new fm(context);
        this.a = fmVar;
        fmVar.setLines(1);
        fmVar.setSingleLine(true);
        fmVar.setGravity(1);
        fmVar.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0 || i == 4) {
            cub.X(fmVar, etb.j5, atbVar);
            fmVar.setTextSize(1, 16.0f);
            addView(fmVar, vxe.e(-2, -2, (ue6.a0 ? 5 : 3) | 16));
            return;
        }
        if (i == 1) {
            fmVar.setGravity(17);
            cub.X(fmVar, etb.j5, atbVar);
            fmVar.setTextSize(1, 14.0f);
            fmVar.setTypeface(gl.o());
            addView(fmVar, vxe.c(-1.0f, -1));
            return;
        }
        if (i == 2) {
            fmVar.setGravity(17);
            cub.X(fmVar, etb.Ji, atbVar);
            fmVar.setTextSize(1, 14.0f);
            fmVar.setTypeface(gl.o());
            fmVar.setBackground(wsb.e(etb.v0(etb.Fi, atbVar), 6.0f));
            addView(fmVar, vxe.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        }
    }

    public final void a(CharSequence charSequence, int i, Drawable drawable, boolean z) {
        fm fmVar = this.a;
        fmVar.setText(charSequence);
        ImageView imageView = this.b;
        if (i == 0 && drawable == null) {
            imageView.setVisibility(4);
            fmVar.setPadding(gl.M(z ? 21.0f : 16.0f), 0, gl.M(z ? 21.0f : 16.0f), 0);
            return;
        }
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setImageResource(i);
        }
        imageView.setVisibility(0);
        boolean z2 = ue6.a0;
        if (z) {
            fmVar.setPadding(gl.M(z2 ? 21.0f : 72.0f), 0, gl.M(ue6.a0 ? 72.0f : 21.0f), 0);
            imageView.setPadding(ue6.a0 ? 0 : gl.M(5.0f), 0, ue6.a0 ? gl.M(5.0f) : 5, 0);
        } else {
            fmVar.setPadding(gl.M(z2 ? 16.0f : 72.0f), 0, gl.M(ue6.a0 ? 72.0f : 16.0f), 0);
            imageView.setPadding(0, 0, 0, 0);
        }
    }

    public ImageView getImageView() {
        return this.b;
    }

    public fm getTextView() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(i3), TLObject.FLAG_30));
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
