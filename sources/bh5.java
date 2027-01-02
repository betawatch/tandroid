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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class bh5 extends FrameLayout {
    public int a;
    public final byte b;
    public final byte c;
    public final TextView d;
    public final xo e;
    public final nka f;
    public int h;
    public final boolean n;

    /* JADX WARN: Multi-variable type inference failed */
    public bh5(Context context, int i, int i2, int i3, int i4, boolean z, boolean z2, ave aveVar) {
        super(context);
        this.h = 40;
        this.b = i2;
        this.c = i4;
        this.n = z2;
        if (z2) {
            xo xoVar = new xo(getContext(), false, false, false);
            this.e = xoVar;
            xoVar.setTextSize(pm.M(14.0f));
            xoVar.setTypeface(pm.o());
            xoVar.setGravity((md6.a0 ? 5 : 3) | 16);
            fwe.U(xoVar, i, aveVar);
            xoVar.setTag(Integer.valueOf(i));
            xoVar.getDrawable().r(true, false);
            float f = i2;
            addView(xoVar, f2i.d(-1, this.h - i3, (md6.a0 ? 5 : 3) | 48, f, i3, f, z ? 0.0f : i4));
        } else {
            TextView textView = new TextView(getContext());
            this.d = textView;
            sr2.s(textView, 1, 14.0f);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setGravity((md6.a0 ? 5 : 3) | 16);
            textView.setMinHeight(pm.M(this.h - i3));
            fwe.X(textView, i, aveVar);
            textView.setTag(Integer.valueOf(i));
            float f2 = i2;
            addView(textView, f2i.d(-1, -1.0f, (md6.a0 ? 5 : 3) | 48, f2, i3, f2, z ? 0.0f : i4));
        }
        if (z) {
            nka nkaVar = new nka(getContext());
            this.f = nkaVar;
            nkaVar.setTextSize(13);
            nkaVar.setGravity((md6.a0 ? 3 : 5) | 48);
            float f3 = i2;
            addView(nkaVar, f2i.d(-1, -1.0f, (md6.a0 ? 3 : 5) | 48, f3, 21.0f, f3, i4));
        }
        WeakHashMap weakHashMap = eqf.a;
        new spf(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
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
        boolean z2 = md6.a0;
        if (this.n) {
            i = z2 ? 5 : 3;
            xo xoVar = this.e;
            xoVar.setGravity(i | 16);
            xoVar.c(charSequence, z, true);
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

    public nka getTextView2() {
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
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).bottomMargin = pm.M(f);
        nka nkaVar = this.f;
        if (nkaVar != null) {
            ((FrameLayout.LayoutParams) nkaVar.getLayoutParams()).bottomMargin = pm.M(f);
        }
    }

    public void setHeight(int i) {
        this.h = i;
        int M = pm.M(i);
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
        nka nkaVar = this.f;
        if (nkaVar == null) {
            return;
        }
        nkaVar.l(charSequence, false);
    }

    public void setTextColor(int i) {
        TextView textView = this.d;
        if (textView != null) {
            textView.setTextColor(i);
        }
        xo xoVar = this.e;
        if (xoVar != null) {
            xoVar.setTextColor(i);
        }
    }

    public void setTextSize(float f) {
        if (!this.n) {
            this.d.setTextSize(1, f);
        } else {
            this.e.setTextSize(pm.M(f));
        }
    }

    public void setTopMargin(int i) {
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).topMargin = pm.M(i);
        setHeight(this.h);
    }

    public bh5(Context context, ave aveVar) {
        this(context, eve.F6, 20, 7, false, aveVar);
    }

    public bh5(Context context, int i) {
        this(context, eve.F6, i, 7, false, null);
    }

    public bh5(Context context, int i, int i2, int i3, boolean z, ave aveVar) {
        this(context, i, i2, i3, 0, z, false, aveVar);
    }

    public bh5(Context context) {
        this(context, eve.F6, 20, 7, false, null);
    }
}
