// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class b25 extends ViewGroup {
    public final /* synthetic */ byte a;
    public boolean b;
    public final Object c;
    public Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b25(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                super(context);
                this.c = new Paint(1);
                setClipToPadding(false);
                break;
            default:
                this.c = new HashMap();
                this.d = a73.h;
                break;
        }
    }

    public final boolean a() {
        View view = (View) this.d;
        return view != null && view.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                float V1 = bm.V1(0.1f, 0.75f, bm.T0(getPaddingBottom()));
                int v0 = p0c.v0(null, p0c.xi, false);
                int l = fp2.l(p0c.p1(V1, p0c.v0(null, p0c.X5, false)), v0);
                Paint paint = (Paint) this.c;
                paint.setColor(v0);
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - r0, paint);
                paint.setColor(l);
                canvas.drawRect(0.0f, getMeasuredHeight() - r0, getMeasuredWidth(), getMeasuredHeight(), paint);
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        switch (this.a) {
            case 0:
                HashMap hashMap = (HashMap) this.c;
                int i6 = i3 - i;
                int M = bm.M(6.0f);
                int M2 = bm.M(28.0f);
                boolean z2 = this.b;
                this.b = false;
                int i7 = 0;
                int i8 = 0;
                for (int i9 = 0; i9 < getChildCount(); i9++) {
                    View childAt = getChildAt(i9);
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (i7 > 0 && i7 + measuredWidth > i6) {
                        i8 += M2 + M;
                        i7 = 0;
                    }
                    if (childAt.getVisibility() != 8) {
                        int[] iArr = (int[]) hashMap.get(childAt);
                        childAt.layout(i7, i8, i7 + measuredWidth, i8 + M2);
                        if (z2 && iArr != null && ((i5 = iArr[0]) != i7 || iArr[1] != i8)) {
                            childAt.setTranslationX(childAt.getTranslationX() + (i5 - i7));
                            childAt.setTranslationY(childAt.getTranslationY() + (iArr[1] - i8));
                            childAt.animate().translationX(0.0f).translationY(0.0f).setStartDelay(0L).setDuration(240L).setInterpolator((a73) this.d).start();
                        }
                        hashMap.put(childAt, new int[]{i7, i8});
                    }
                    i7 += measuredWidth + M;
                }
                break;
            default:
                int childCount = getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt2 = getChildAt(i10);
                    childAt2.layout(0, 0, childAt2.getMeasuredWidth(), childAt2.getMeasuredHeight());
                }
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                int M = bm.M(6.0f);
                int M2 = bm.M(28.0f);
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < getChildCount(); i5++) {
                    View childAt = getChildAt(i5);
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30));
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (i3 > 0 && i3 + measuredWidth > size) {
                        i4++;
                        i3 = 0;
                    }
                    childAt.setVisibility(i4 < 3 ? 0 : 8);
                    i3 += measuredWidth + M;
                }
                int min = Math.min(3, getChildCount() == 0 ? 0 : i4 + 1);
                setMeasuredDimension(size, min != 0 ? xr1.l(min, 1, M, M2 * min) : 0);
                break;
            default:
                boolean a = a();
                int size2 = View.MeasureSpec.getSize(i);
                int paddingBottom = a ? getPaddingBottom() + bm.M(44.0f) : 0;
                setMeasuredDimension(size2, paddingBottom);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(paddingBottom, TLObject.FLAG_30);
                int childCount = getChildCount();
                while (r0 < childCount) {
                    getChildAt(r0).measure(makeMeasureSpec, makeMeasureSpec2);
                    r0++;
                }
                if (this.b != a) {
                    this.b = a;
                    WeakHashMap weakHashMap = cvc.a;
                    suc.c(this);
                    break;
                }
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        switch (this.a) {
            case 1:
                super.onViewAdded(view);
                this.d = view;
                break;
            default:
                super.onViewAdded(view);
                break;
        }
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 1:
                super.setPadding(i, i2, i3, i4);
                int childCount = getChildCount();
                for (int i5 = 0; i5 < childCount; i5++) {
                    getChildAt(i5).setPadding(i, i2, i3, i4);
                }
                break;
            default:
                super.setPadding(i, i2, i3, i4);
                break;
        }
    }
}
