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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class b01 extends FrameLayout {
    public final bo a;
    public final ImageView b;
    public final ImageView c;
    public final byte d;
    public boolean e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public b01(int i, z6c z6cVar, Context context) {
        super(context);
        this.f = false;
        this.d = i;
        if (i != 4) {
            setBackgroundDrawable(d7c.K0(z6cVar, false));
        }
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        f8c.s(imageView, d7c.D5, z6cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, eff.e(56, 48, (uo6.a0 ? 5 : 3) | 16));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        f8c.s(imageView2, d7c.b7, z6cVar, PorterDuff.Mode.SRC_IN);
        addView(imageView2, eff.e(56, 48, (uo6.a0 ? 3 : 5) | 16));
        bo boVar = new bo(context);
        this.a = boVar;
        boVar.setLines(1);
        boVar.setSingleLine(true);
        boVar.setGravity(1);
        boVar.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0 || i == 4) {
            f8c.X(boVar, d7c.d5, z6cVar);
            boVar.setTextSize(1, 16.0f);
            addView(boVar, eff.e(-2, -2, (uo6.a0 ? 5 : 3) | 16));
            return;
        }
        if (i == 1) {
            boVar.setGravity(17);
            f8c.X(boVar, d7c.d5, z6cVar);
            boVar.setTextSize(1, 14.0f);
            boVar.setTypeface(cn.o());
            addView(boVar, eff.c(-1.0f, -1));
            return;
        }
        if (i == 2) {
            boVar.setGravity(17);
            f8c.X(boVar, d7c.Bi, z6cVar);
            boVar.setTextSize(1, 14.0f);
            boVar.setTypeface(cn.o());
            boVar.setBackground(v6c.e(d7c.u0(d7c.xi, z6cVar), 6.0f));
            addView(boVar, eff.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        }
    }

    public final void a(CharSequence charSequence, int i, Drawable drawable, boolean z) {
        bo boVar = this.a;
        boVar.setText(charSequence);
        ImageView imageView = this.b;
        if (i == 0 && drawable == null) {
            imageView.setVisibility(4);
            boVar.setPadding(cn.M(z ? 21.0f : 16.0f), 0, cn.M(z ? 21.0f : 16.0f), 0);
            return;
        }
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setImageResource(i);
        }
        imageView.setVisibility(0);
        boolean z2 = uo6.a0;
        if (z) {
            boVar.setPadding(cn.M(z2 ? 21.0f : 72.0f), 0, cn.M(uo6.a0 ? 72.0f : 21.0f), 0);
            imageView.setPadding(uo6.a0 ? 0 : cn.M(5.0f), 0, uo6.a0 ? cn.M(5.0f) : 5, 0);
        } else {
            boVar.setPadding(cn.M(z2 ? 16.0f : 72.0f), 0, cn.M(uo6.a0 ? 72.0f : 16.0f), 0);
            imageView.setPadding(0, 0, 0, 0);
        }
    }

    public ImageView getImageView() {
        return this.b;
    }

    public bo getTextView() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(i3), TLObject.FLAG_30));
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
