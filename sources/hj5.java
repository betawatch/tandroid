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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class hj5 extends FrameLayout {
    public int a;
    public final byte b;
    public final byte c;
    public final TextView d;
    public final vn e;
    public final ura f;
    public int h;
    public final boolean n;

    /* JADX WARN: Multi-variable type inference failed */
    public hj5(Context context, int i, int i2, int i3, int i4, boolean z, boolean z2, stb stbVar) {
        super(context);
        this.h = 40;
        this.b = i2;
        this.c = i4;
        this.n = z2;
        if (z2) {
            vn vnVar = new vn(getContext(), false, false, false);
            this.e = vnVar;
            vnVar.setTextSize(pl.M(14.0f));
            vnVar.setTypeface(pl.o());
            vnVar.setGravity((qf6.a0 ? 5 : 3) | 16);
            uub.U(vnVar, i, stbVar);
            vnVar.setTag(Integer.valueOf(i));
            vnVar.getDrawable().r(true, false);
            float f = i2;
            addView(vnVar, sye.d(-1, this.h - i3, (qf6.a0 ? 5 : 3) | 48, f, i3, f, z ? 0.0f : i4));
        } else {
            TextView textView = new TextView(getContext());
            this.d = textView;
            zt2.s(textView, 1, 14.0f);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setGravity((qf6.a0 ? 5 : 3) | 16);
            textView.setMinHeight(pl.M(this.h - i3));
            uub.X(textView, i, stbVar);
            textView.setTag(Integer.valueOf(i));
            float f2 = i2;
            addView(textView, sye.d(-1, -1.0f, (qf6.a0 ? 5 : 3) | 48, f2, i3, f2, z ? 0.0f : i4));
        }
        if (z) {
            ura uraVar = new ura(getContext());
            this.f = uraVar;
            uraVar.setTextSize(13);
            uraVar.setGravity((qf6.a0 ? 3 : 5) | 48);
            float f3 = i2;
            addView(uraVar, sye.d(-1, -1.0f, (qf6.a0 ? 3 : 5) | 48, f3, 21.0f, f3, i4));
        }
        WeakHashMap weakHashMap = knc.a;
        new ymc(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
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
        boolean z2 = qf6.a0;
        if (this.n) {
            i = z2 ? 5 : 3;
            vn vnVar = this.e;
            vnVar.setGravity(i | 16);
            vnVar.c(charSequence, z, true);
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

    public ura getTextView2() {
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
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).bottomMargin = pl.M(f);
        ura uraVar = this.f;
        if (uraVar != null) {
            ((FrameLayout.LayoutParams) uraVar.getLayoutParams()).bottomMargin = pl.M(f);
        }
    }

    public void setHeight(int i) {
        this.h = i;
        int M = pl.M(i);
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
        ura uraVar = this.f;
        if (uraVar == null) {
            return;
        }
        uraVar.l(charSequence, false);
    }

    public void setTextColor(int i) {
        TextView textView = this.d;
        if (textView != null) {
            textView.setTextColor(i);
        }
        vn vnVar = this.e;
        if (vnVar != null) {
            vnVar.setTextColor(i);
        }
    }

    public void setTextSize(float f) {
        if (!this.n) {
            this.d.setTextSize(1, f);
        } else {
            this.e.setTextSize(pl.M(f));
        }
    }

    public void setTopMargin(int i) {
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).topMargin = pl.M(i);
        setHeight(this.h);
    }

    public hj5(Context context, stb stbVar) {
        this(context, wtb.L6, 20, 7, false, stbVar);
    }

    public hj5(Context context, int i) {
        this(context, wtb.L6, i, 7, false, null);
    }

    public hj5(Context context, int i, int i2, int i3, boolean z, stb stbVar) {
        this(context, i, i2, i3, 0, z, false, stbVar);
    }

    public hj5(Context context) {
        this(context, wtb.L6, 20, 7, false, null);
    }
}
