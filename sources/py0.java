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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class py0 extends FrameLayout {
    public final an a;
    public final ImageView b;
    public final ImageView c;
    public final byte d;
    public boolean e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public py0(int i, iwb iwbVar, Context context) {
        super(context);
        this.f = false;
        this.d = i;
        if (i != 4) {
            setBackgroundDrawable(nwb.L0(iwbVar, false));
        }
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        lxb.s(imageView, nwb.J5, iwbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, k1f.e(56, 48, (kh6.a0 ? 5 : 3) | 16));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        lxb.s(imageView2, nwb.h7, iwbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView2, k1f.e(56, 48, (kh6.a0 ? 3 : 5) | 16));
        an anVar = new an(context);
        this.a = anVar;
        anVar.setLines(1);
        anVar.setSingleLine(true);
        anVar.setGravity(1);
        anVar.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0 || i == 4) {
            lxb.X(anVar, nwb.j5, iwbVar);
            anVar.setTextSize(1, 16.0f);
            addView(anVar, k1f.e(-2, -2, (kh6.a0 ? 5 : 3) | 16));
            return;
        }
        if (i == 1) {
            anVar.setGravity(17);
            lxb.X(anVar, nwb.j5, iwbVar);
            anVar.setTextSize(1, 14.0f);
            anVar.setTypeface(bm.o());
            addView(anVar, k1f.c(-1.0f, -1));
            return;
        }
        if (i == 2) {
            anVar.setGravity(17);
            lxb.X(anVar, nwb.Hi, iwbVar);
            anVar.setTextSize(1, 14.0f);
            anVar.setTypeface(bm.o());
            anVar.setBackground(ewb.e(nwb.w0(nwb.Di, iwbVar), 6.0f));
            addView(anVar, k1f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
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
        boolean z2 = kh6.a0;
        if (z) {
            anVar.setPadding(bm.M(z2 ? 21.0f : 72.0f), 0, bm.M(kh6.a0 ? 72.0f : 21.0f), 0);
            imageView.setPadding(kh6.a0 ? 0 : bm.M(5.0f), 0, kh6.a0 ? bm.M(5.0f) : 5, 0);
        } else {
            anVar.setPadding(bm.M(z2 ? 16.0f : 72.0f), 0, bm.M(kh6.a0 ? 72.0f : 16.0f), 0);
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
