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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class gj5 extends FrameLayout {
    public int a;
    public final byte b;
    public final byte c;
    public final TextView d;
    public final un e;
    public final ura f;
    public int h;
    public final boolean n;

    /* JADX WARN: Multi-variable type inference failed */
    public gj5(Context context, int i, int i2, int i3, int i4, boolean z, boolean z2, stb stbVar) {
        super(context);
        this.h = 40;
        this.b = i2;
        this.c = i4;
        this.n = z2;
        if (z2) {
            un unVar = new un(getContext(), false, false, false);
            this.e = unVar;
            unVar.setTextSize(ol.M(14.0f));
            unVar.setTypeface(ol.o());
            unVar.setGravity((pf6.a0 ? 5 : 3) | 16);
            vub.U(unVar, i, stbVar);
            unVar.setTag(Integer.valueOf(i));
            unVar.getDrawable().r(true, false);
            float f = i2;
            addView(unVar, tye.d(-1, this.h - i3, (pf6.a0 ? 5 : 3) | 48, f, i3, f, z ? 0.0f : i4));
        } else {
            TextView textView = new TextView(getContext());
            this.d = textView;
            wt2.t(textView, 1, 14.0f);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setGravity((pf6.a0 ? 5 : 3) | 16);
            textView.setMinHeight(ol.M(this.h - i3));
            vub.X(textView, i, stbVar);
            textView.setTag(Integer.valueOf(i));
            float f2 = i2;
            addView(textView, tye.d(-1, -1.0f, (pf6.a0 ? 5 : 3) | 48, f2, i3, f2, z ? 0.0f : i4));
        }
        if (z) {
            ura uraVar = new ura(getContext());
            this.f = uraVar;
            uraVar.setTextSize(13);
            uraVar.setGravity((pf6.a0 ? 3 : 5) | 48);
            float f3 = i2;
            addView(uraVar, tye.d(-1, -1.0f, (pf6.a0 ? 3 : 5) | 48, f3, 21.0f, f3, i4));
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
        boolean z2 = pf6.a0;
        if (this.n) {
            i = z2 ? 5 : 3;
            un unVar = this.e;
            unVar.setGravity(i | 16);
            unVar.c(charSequence, z, true);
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
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).bottomMargin = ol.M(f);
        ura uraVar = this.f;
        if (uraVar != null) {
            ((FrameLayout.LayoutParams) uraVar.getLayoutParams()).bottomMargin = ol.M(f);
        }
    }

    public void setHeight(int i) {
        this.h = i;
        int M = ol.M(i);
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
        un unVar = this.e;
        if (unVar != null) {
            unVar.setTextColor(i);
        }
    }

    public void setTextSize(float f) {
        if (!this.n) {
            this.d.setTextSize(1, f);
        } else {
            this.e.setTextSize(ol.M(f));
        }
    }

    public void setTopMargin(int i) {
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).topMargin = ol.M(i);
        setHeight(this.h);
    }

    public gj5(Context context, stb stbVar) {
        this(context, xtb.L6, 20, 7, false, stbVar);
    }

    public gj5(Context context, int i) {
        this(context, xtb.L6, i, 7, false, null);
    }

    public gj5(Context context, int i, int i2, int i3, boolean z, stb stbVar) {
        this(context, i, i2, i3, 0, z, false, stbVar);
    }

    public gj5(Context context) {
        this(context, xtb.L6, 20, 7, false, null);
    }
}
