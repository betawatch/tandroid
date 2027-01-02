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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hy0 extends FrameLayout {
    public final on a;
    public final ImageView b;
    public final ImageView c;
    public final byte d;
    public boolean e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public hy0(int i, ave aveVar, Context context) {
        super(context);
        this.f = false;
        this.d = i;
        if (i != 4) {
            setBackgroundDrawable(eve.K0(aveVar, false));
        }
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        fwe.s(imageView, eve.D5, aveVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, f2i.e(56, 48, (md6.a0 ? 5 : 3) | 16));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        fwe.s(imageView2, eve.b7, aveVar, PorterDuff.Mode.SRC_IN);
        addView(imageView2, f2i.e(56, 48, (md6.a0 ? 3 : 5) | 16));
        on onVar = new on(context);
        this.a = onVar;
        onVar.setLines(1);
        onVar.setSingleLine(true);
        onVar.setGravity(1);
        onVar.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0 || i == 4) {
            fwe.X(onVar, eve.d5, aveVar);
            onVar.setTextSize(1, 16.0f);
            addView(onVar, f2i.e(-2, -2, (md6.a0 ? 5 : 3) | 16));
            return;
        }
        if (i == 1) {
            onVar.setGravity(17);
            fwe.X(onVar, eve.d5, aveVar);
            onVar.setTextSize(1, 14.0f);
            onVar.setTypeface(pm.o());
            addView(onVar, f2i.c(-1.0f, -1));
            return;
        }
        if (i == 2) {
            onVar.setGravity(17);
            fwe.X(onVar, eve.Bi, aveVar);
            onVar.setTextSize(1, 14.0f);
            onVar.setTypeface(pm.o());
            onVar.setBackground(wue.e(eve.u0(eve.xi, aveVar), 6.0f));
            addView(onVar, f2i.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        }
    }

    public final void a(CharSequence charSequence, int i, Drawable drawable, boolean z) {
        on onVar = this.a;
        onVar.setText(charSequence);
        ImageView imageView = this.b;
        if (i == 0 && drawable == null) {
            imageView.setVisibility(4);
            onVar.setPadding(pm.M(z ? 21.0f : 16.0f), 0, pm.M(z ? 21.0f : 16.0f), 0);
            return;
        }
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setImageResource(i);
        }
        imageView.setVisibility(0);
        boolean z2 = md6.a0;
        if (z) {
            onVar.setPadding(pm.M(z2 ? 21.0f : 72.0f), 0, pm.M(md6.a0 ? 72.0f : 21.0f), 0);
            imageView.setPadding(md6.a0 ? 0 : pm.M(5.0f), 0, md6.a0 ? pm.M(5.0f) : 5, 0);
        } else {
            onVar.setPadding(pm.M(z2 ? 16.0f : 72.0f), 0, pm.M(md6.a0 ? 72.0f : 16.0f), 0);
            imageView.setPadding(0, 0, 0, 0);
        }
    }

    public ImageView getImageView() {
        return this.b;
    }

    public on getTextView() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(i3), TLObject.FLAG_30));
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
