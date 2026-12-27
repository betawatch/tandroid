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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class or5 extends FrameLayout {
    public int a;
    public final byte b;
    public final byte c;
    public final TextView d;
    public final ip e;
    public final i5b f;
    public int h;
    public final boolean n;

    /* JADX WARN: Multi-variable type inference failed */
    public or5(Context context, int i, int i2, int i3, int i4, boolean z, boolean z2, krd krdVar) {
        super(context);
        this.h = 40;
        this.b = i2;
        this.c = i4;
        this.n = z2;
        if (z2) {
            ip ipVar = new ip(getContext(), false, false, false);
            this.e = ipVar;
            ipVar.setTextSize(an.M(14.0f));
            ipVar.setTypeface(an.o());
            ipVar.setGravity((qo6.a0 ? 5 : 3) | 16);
            qsd.U(ipVar, i, krdVar);
            ipVar.setTag(Integer.valueOf(i));
            ipVar.getDrawable().r(true, false);
            float f = i2;
            addView(ipVar, tzg.d(-1, this.h - i3, (qo6.a0 ? 5 : 3) | 48, f, i3, f, z ? 0.0f : i4));
        } else {
            TextView textView = new TextView(getContext());
            this.d = textView;
            sw2.t(textView, 1, 14.0f);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setGravity((qo6.a0 ? 5 : 3) | 16);
            textView.setMinHeight(an.M(this.h - i3));
            qsd.X(textView, i, krdVar);
            textView.setTag(Integer.valueOf(i));
            float f2 = i2;
            addView(textView, tzg.d(-1, -1.0f, (qo6.a0 ? 5 : 3) | 48, f2, i3, f2, z ? 0.0f : i4));
        }
        if (z) {
            i5b i5bVar = new i5b(getContext());
            this.f = i5bVar;
            i5bVar.setTextSize(13);
            i5bVar.setGravity((qo6.a0 ? 3 : 5) | 48);
            float f3 = i2;
            addView(i5bVar, tzg.d(-1, -1.0f, (qo6.a0 ? 3 : 5) | 48, f3, 21.0f, f3, i4));
        }
        WeakHashMap weakHashMap = sne.a;
        new gne(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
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
        boolean z2 = qo6.a0;
        if (this.n) {
            i = z2 ? 5 : 3;
            ip ipVar = this.e;
            ipVar.setGravity(i | 16);
            ipVar.c(charSequence, z, true);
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

    public i5b getTextView2() {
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
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).bottomMargin = an.M(f);
        i5b i5bVar = this.f;
        if (i5bVar != null) {
            ((FrameLayout.LayoutParams) i5bVar.getLayoutParams()).bottomMargin = an.M(f);
        }
    }

    public void setHeight(int i) {
        this.h = i;
        int M = an.M(i);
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
        i5b i5bVar = this.f;
        if (i5bVar == null) {
            return;
        }
        i5bVar.l(charSequence, false);
    }

    public void setTextColor(int i) {
        TextView textView = this.d;
        if (textView != null) {
            textView.setTextColor(i);
        }
        ip ipVar = this.e;
        if (ipVar != null) {
            ipVar.setTextColor(i);
        }
    }

    public void setTextSize(float f) {
        if (!this.n) {
            this.d.setTextSize(1, f);
        } else {
            this.e.setTextSize(an.M(f));
        }
    }

    public void setTopMargin(int i) {
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).topMargin = an.M(i);
        setHeight(this.h);
    }

    public or5(Context context, krd krdVar) {
        this(context, ord.F6, 20, 7, false, krdVar);
    }

    public or5(Context context, int i) {
        this(context, ord.F6, i, 7, false, null);
    }

    public or5(Context context, int i, int i2, int i3, boolean z, krd krdVar) {
        this(context, i, i2, i3, 0, z, false, krdVar);
    }

    public or5(Context context) {
        this(context, ord.F6, 20, 7, false, null);
    }
}
