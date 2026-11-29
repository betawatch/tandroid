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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gy0 extends FrameLayout {
    public final gn a;
    public final ImageView b;
    public final ImageView c;
    public final byte d;
    public boolean e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public gy0(int i, wqb wqbVar, Context context) {
        super(context);
        this.f = false;
        this.d = i;
        if (i != 4) {
            setBackgroundDrawable(brb.K0(wqbVar, false));
        }
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        asb.s(imageView, brb.J5, wqbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, dve.e(56, 48, (nd6.a0 ? 5 : 3) | 16));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        asb.s(imageView2, brb.h7, wqbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView2, dve.e(56, 48, (nd6.a0 ? 3 : 5) | 16));
        gn gnVar = new gn(context);
        this.a = gnVar;
        gnVar.setLines(1);
        gnVar.setSingleLine(true);
        gnVar.setGravity(1);
        gnVar.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0 || i == 4) {
            asb.X(gnVar, brb.j5, wqbVar);
            gnVar.setTextSize(1, 16.0f);
            addView(gnVar, dve.e(-2, -2, (nd6.a0 ? 5 : 3) | 16));
            return;
        }
        if (i == 1) {
            gnVar.setGravity(17);
            asb.X(gnVar, brb.j5, wqbVar);
            gnVar.setTextSize(1, 14.0f);
            gnVar.setTypeface(hm.o());
            addView(gnVar, dve.c(-1.0f, -1));
            return;
        }
        if (i == 2) {
            gnVar.setGravity(17);
            asb.X(gnVar, brb.Ji, wqbVar);
            gnVar.setTextSize(1, 14.0f);
            gnVar.setTypeface(hm.o());
            gnVar.setBackground(sqb.e(brb.v0(brb.Fi, wqbVar), 6.0f));
            addView(gnVar, dve.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        }
    }

    public final void a(CharSequence charSequence, int i, Drawable drawable, boolean z) {
        gn gnVar = this.a;
        gnVar.setText(charSequence);
        ImageView imageView = this.b;
        if (i == 0 && drawable == null) {
            imageView.setVisibility(4);
            gnVar.setPadding(hm.L(z ? 21.0f : 16.0f), 0, hm.L(z ? 21.0f : 16.0f), 0);
            return;
        }
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setImageResource(i);
        }
        imageView.setVisibility(0);
        boolean z2 = nd6.a0;
        if (z) {
            gnVar.setPadding(hm.L(z2 ? 21.0f : 72.0f), 0, hm.L(nd6.a0 ? 72.0f : 21.0f), 0);
            imageView.setPadding(nd6.a0 ? 0 : hm.L(5.0f), 0, nd6.a0 ? hm.L(5.0f) : 5, 0);
        } else {
            gnVar.setPadding(hm.L(z2 ? 16.0f : 72.0f), 0, hm.L(nd6.a0 ? 72.0f : 16.0f), 0);
            imageView.setPadding(0, 0, 0, 0);
        }
    }

    public ImageView getImageView() {
        return this.b;
    }

    public gn getTextView() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(i3), TLObject.FLAG_30));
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
