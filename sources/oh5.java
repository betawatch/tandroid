// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class oh5 extends FrameLayout {
    public int a;
    public final byte b;
    public final byte c;
    public final TextView d;
    public final in e;
    public final xpa f;
    public int h;
    public final boolean n;

    /* JADX WARN: Multi-variable type inference failed */
    public oh5(Context context, int i, int i2, int i3, int i4, boolean z, boolean z2, trb trbVar) {
        super(context);
        this.h = 40;
        this.b = i2;
        this.c = i4;
        this.n = z2;
        if (z2) {
            in inVar = new in(getContext(), false, false, false);
            this.e = inVar;
            inVar.setTextSize(hl.M(14.0f));
            inVar.setTypeface(hl.o());
            inVar.setGravity((xd6.a0 ? 5 : 3) | 16);
            vsb.U(inVar, i, trbVar);
            inVar.setTag(Integer.valueOf(i));
            inVar.getDrawable().r(true, false);
            float f = i2;
            addView(inVar, rwe.d(-1, this.h - i3, (xd6.a0 ? 5 : 3) | 48, f, i3, f, z ? 0.0f : i4));
        } else {
            TextView textView = new TextView(getContext());
            this.d = textView;
            ls2.s(textView, 1, 14.0f);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setGravity((xd6.a0 ? 5 : 3) | 16);
            textView.setMinHeight(hl.M(this.h - i3));
            vsb.X(textView, i, trbVar);
            textView.setTag(Integer.valueOf(i));
            float f2 = i2;
            addView(textView, rwe.d(-1, -1.0f, (xd6.a0 ? 5 : 3) | 48, f2, i3, f2, z ? 0.0f : i4));
        }
        if (z) {
            xpa xpaVar = new xpa(getContext());
            this.f = xpaVar;
            xpaVar.setTextSize(13);
            xpaVar.setGravity((xd6.a0 ? 3 : 5) | 48);
            float f3 = i2;
            addView(xpaVar, rwe.d(-1, -1.0f, (xd6.a0 ? 3 : 5) | 48, f3, 21.0f, f3, i4));
        }
        WeakHashMap weakHashMap = hlc.a;
        new vkc(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(ArrayList arrayList, boolean z) {
        TextView textView = this.d;
        if (arrayList != null) {
            arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z ? 1.0f : 0.5f));
        } else {
            textView.setAlpha(z ? 1.0f : 0.5f);
        }
    }

    public final void b(boolean z) {
        super.setEnabled(z);
        this.d.animate().alpha(z ? 1.0f : 0.5f).start();
    }

    public final void c(CharSequence charSequence, boolean z) {
        int i;
        boolean z2 = xd6.a0;
        if (this.n) {
            i = z2 ? 5 : 3;
            in inVar = this.e;
            inVar.setGravity(i | 16);
            inVar.c(charSequence, z, true);
            return;
        }
        i = z2 ? 5 : 3;
        TextView textView = this.d;
        textView.setGravity(i | 16);
        textView.setText(charSequence);
    }

    public float getAnimatedWidth() {
        return this.e.getDrawable().c();
    }

    public TextView getTextView() {
        return this.d;
    }

    public xpa getTextView2() {
        return this.f;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (Build.VERSION.SDK_INT >= 28) {
            accessibilityNodeInfo.setHeading(true);
        } else {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
            if (collectionItemInfo != null) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo.getRowIndex(), collectionItemInfo.getRowSpan(), collectionItemInfo.getColumnIndex(), collectionItemInfo.getColumnSpan(), true));
            }
        }
        accessibilityNodeInfo.setEnabled(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 0);
    }

    public void setBottomMargin(int i) {
        float f = i;
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).bottomMargin = hl.M(f);
        xpa xpaVar = this.f;
        if (xpaVar != null) {
            ((FrameLayout.LayoutParams) xpaVar.getLayoutParams()).bottomMargin = hl.M(f);
        }
    }

    public void setHeight(int i) {
        this.h = i;
        int M = hl.M(i);
        TextView textView = this.d;
        int i2 = M - ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
        if (textView.getMinHeight() != i2) {
            textView.setMinHeight(i2);
            requestLayout();
        }
    }

    public void setOnWidthUpdateListener(Runnable runnable) {
        this.e.setOnWidthUpdatedListener(runnable);
    }

    public void setText(CharSequence charSequence) {
        c(charSequence, false);
    }

    public void setText2(CharSequence charSequence) {
        xpa xpaVar = this.f;
        if (xpaVar == null) {
            return;
        }
        xpaVar.l(charSequence, false);
    }

    public void setTextColor(int i) {
        TextView textView = this.d;
        if (textView != null) {
            textView.setTextColor(i);
        }
        in inVar = this.e;
        if (inVar != null) {
            inVar.setTextColor(i);
        }
    }

    public void setTextSize(float f) {
        if (!this.n) {
            this.d.setTextSize(1, f);
        } else {
            this.e.setTextSize(hl.M(f));
        }
    }

    public void setTopMargin(int i) {
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).topMargin = hl.M(i);
        setHeight(this.h);
    }

    public oh5(Context context, trb trbVar) {
        this(context, xrb.L6, 20, 7, false, trbVar);
    }

    public oh5(Context context, int i) {
        this(context, xrb.L6, i, 7, false, null);
    }

    public oh5(Context context, int i, int i2, int i3, boolean z, trb trbVar) {
        this(context, i, i2, i3, 0, z, false, trbVar);
    }

    public oh5(Context context) {
        this(context, xrb.L6, 20, 7, false, null);
    }
}
