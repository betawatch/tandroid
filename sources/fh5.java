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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class fh5 extends FrameLayout {
    public int a;
    public final byte b;
    public final byte c;
    public final TextView d;
    public final jo e;
    public final yoa f;
    public int h;
    public final boolean n;

    /* JADX WARN: Multi-variable type inference failed */
    public fh5(Context context, int i, int i2, int i3, int i4, boolean z, boolean z2, wqb wqbVar) {
        super(context);
        this.h = 40;
        this.b = i2;
        this.c = i4;
        this.n = z2;
        if (z2) {
            jo joVar = new jo(getContext(), false, false, false);
            this.e = joVar;
            joVar.setTextSize(hm.L(14.0f));
            joVar.setTypeface(hm.o());
            joVar.setGravity((nd6.a0 ? 5 : 3) | 16);
            asb.U(joVar, i, wqbVar);
            joVar.setTag(Integer.valueOf(i));
            joVar.getDrawable().r(true, false);
            float f = i2;
            addView(joVar, dve.d(-1, this.h - i3, (nd6.a0 ? 5 : 3) | 48, f, i3, f, z ? 0.0f : i4));
        } else {
            TextView textView = new TextView(getContext());
            this.d = textView;
            ht2.t(textView, 1, 14.0f);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setGravity((nd6.a0 ? 5 : 3) | 16);
            textView.setMinHeight(hm.L(this.h - i3));
            asb.X(textView, i, wqbVar);
            textView.setTag(Integer.valueOf(i));
            float f2 = i2;
            addView(textView, dve.d(-1, -1.0f, (nd6.a0 ? 5 : 3) | 48, f2, i3, f2, z ? 0.0f : i4));
        }
        if (z) {
            yoa yoaVar = new yoa(getContext());
            this.f = yoaVar;
            yoaVar.setTextSize(13);
            yoaVar.setGravity((nd6.a0 ? 3 : 5) | 48);
            float f3 = i2;
            addView(yoaVar, dve.d(-1, -1.0f, (nd6.a0 ? 3 : 5) | 48, f3, 21.0f, f3, i4));
        }
        WeakHashMap weakHashMap = lkc.a;
        new zjc(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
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
        boolean z2 = nd6.a0;
        if (this.n) {
            i = z2 ? 5 : 3;
            jo joVar = this.e;
            joVar.setGravity(i | 16);
            joVar.c(charSequence, z, true);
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

    public yoa getTextView2() {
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
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).bottomMargin = hm.L(f);
        yoa yoaVar = this.f;
        if (yoaVar != null) {
            ((FrameLayout.LayoutParams) yoaVar.getLayoutParams()).bottomMargin = hm.L(f);
        }
    }

    public void setHeight(int i) {
        this.h = i;
        int L = hm.L(i);
        TextView textView = this.d;
        int i2 = L - ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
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
        yoa yoaVar = this.f;
        if (yoaVar == null) {
            return;
        }
        yoaVar.l(charSequence, false);
    }

    public void setTextColor(int i) {
        TextView textView = this.d;
        if (textView != null) {
            textView.setTextColor(i);
        }
        jo joVar = this.e;
        if (joVar != null) {
            joVar.setTextColor(i);
        }
    }

    public void setTextSize(float f) {
        if (!this.n) {
            this.d.setTextSize(1, f);
        } else {
            this.e.setTextSize(hm.L(f));
        }
    }

    public void setTopMargin(int i) {
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).topMargin = hm.L(i);
        setHeight(this.h);
    }

    public fh5(Context context, wqb wqbVar) {
        this(context, brb.L6, 20, 7, false, wqbVar);
    }

    public fh5(Context context, int i) {
        this(context, brb.L6, i, 7, false, null);
    }

    public fh5(Context context, int i, int i2, int i3, boolean z, wqb wqbVar) {
        this(context, i, i2, i3, 0, z, false, wqbVar);
    }

    public fh5(Context context) {
        this(context, brb.L6, 20, 7, false, null);
    }
}
