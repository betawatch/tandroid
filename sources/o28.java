// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class o28 extends FrameLayout {
    public Bitmap a;
    public HashMap b;
    public boolean c;
    public BitmapDrawable d;
    public boolean e;
    public boolean f;
    public n28 h;
    public boolean n;
    public final y87 r;

    public o28(Context context) {
        super(context);
        this.e = true;
        this.r = new y87(this, (byte) 6);
    }

    public final void a() {
        this.a = null;
        this.d = null;
        setBackground(null);
        HashMap hashMap = this.b;
        if (hashMap != null) {
            hashMap.clear();
        }
        removeAllViews();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0215 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.view.View, android.widget.TextView, dw3, m28, org.telegram.ui.Components.EditTextBoldCursor, ow3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        int i;
        af0 af0Var;
        this.n = false;
        y87 y87Var = this.r;
        removeCallbacks(y87Var);
        setClipChildren(z3);
        a();
        this.b = new HashMap();
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                mkc mkcVar = (mkc) arrayList.get(i2);
                byte b = mkcVar.a;
                View view = null;
                if (b == 0) {
                    af0 af0Var2 = new af0(getContext());
                    af0Var2.setLayerNum(12);
                    af0Var2.setAspectFit(true);
                    ImageReceiver imageReceiver = af0Var2.getImageReceiver();
                    if (z) {
                        imageReceiver.x0 = true;
                        imageReceiver.v0 = false;
                        if (z2) {
                            imageReceiver.h1 = new qt7((byte) 17);
                        }
                    }
                    imageReceiver.Y(cr5.b(mkcVar.B), null, null, null, cr5.c(pe4.x(mkcVar.B.thumbs, 90, false, null, false), mkcVar.B), null, null, 0L, "webp", mkcVar.C, 1);
                    if ((mkcVar.b & 2) != 0) {
                        af0Var2.setScaleX(-1.0f);
                    }
                    mkcVar.I = af0Var2;
                    af0Var = af0Var2;
                } else {
                    if (b == 1 || b == 11) {
                        ?? m28Var = new m28(getContext(), (byte) 0);
                        m28Var.setBackgroundColor(0);
                        m28Var.setPadding(ol.M(7.0f), ol.M(7.0f), ol.M(7.0f), ol.M(7.0f));
                        m28Var.setTextSize(0, mkcVar.m);
                        m28Var.setTypeface(mkcVar.n.b());
                        SpannableString spannableString = new SpannableString(sx3.m(mkcVar.j, m28Var.getPaint().getFontMetricsInt(), false, null, 0));
                        ArrayList arrayList2 = mkcVar.k;
                        int size2 = arrayList2.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj = arrayList2.get(i3);
                            i3++;
                            lkc lkcVar = (lkc) obj;
                            om omVar = new om(lkcVar.document_id, m28Var.getPaint().getFontMetricsInt());
                            int i4 = lkcVar.offset;
                            spannableString.setSpan(omVar, i4, lkcVar.length + i4, 33);
                            arrayList2 = arrayList2;
                        }
                        px3[] px3VarArr = (px3[]) spannableString.getSpans(0, spannableString.length(), px3.class);
                        if (px3VarArr != null) {
                            for (px3 px3Var : px3VarArr) {
                                px3Var.b = 0.85f;
                            }
                        }
                        m28Var.setText(spannableString);
                        m28Var.setGravity(17);
                        int i5 = mkcVar.p;
                        m28Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
                        int i6 = mkcVar.p;
                        if (i6 != 1) {
                            boolean z4 = of6.a0;
                            i = (i6 == 2 ? !z4 : z4) ? 3 : 2;
                        } else {
                            i = 4;
                        }
                        m28Var.setTextAlignment(i);
                        m28Var.setHorizontallyScrolling(false);
                        m28Var.setImeOptions(TLObject.FLAG_28);
                        m28Var.setFocusableInTouchMode(true);
                        m28Var.setEnabled(false);
                        m28Var.setInputType(m28Var.getInputType() | TLObject.FLAG_14);
                        m28Var.setBreakStrategy(0);
                        m28Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                        int i7 = mkcVar.l;
                        byte b2 = mkcVar.b;
                        if (b2 == 0) {
                            m28Var.setFrameColor(i7);
                            i7 = ol.B(mkcVar.l) >= 0.721f ? -16777216 : -1;
                        } else if (b2 == 1) {
                            m28Var.setFrameColor(ol.B(i7) >= 0.25f ? -1728053248 : -1711276033);
                        } else if (b2 == 2) {
                            m28Var.setFrameColor(ol.B(i7) >= 0.25f ? -16777216 : -1);
                        } else {
                            m28Var.setFrameColor(0);
                        }
                        m28Var.setTextColor(i7);
                        m28Var.setCursorColor(i7);
                        m28Var.setHandlesColor(i7);
                        m28Var.setHighlightColor(wtb.p1(0.4f, i7));
                        if (mkcVar.a == 11) {
                            m28Var.setMaxLines(3);
                            kd1.v(m28Var, mkcVar.b);
                            m28Var.setTallFrame(true);
                            m28Var.setSpokenWords(mkcVar.X);
                            m28Var.setVisibility(4);
                            this.n = true;
                        }
                        mkcVar.I = m28Var;
                        af0Var = m28Var;
                    }
                    if (view == null) {
                        addView(view);
                        view.setRotation((float) (((-mkcVar.e) / 3.141592653589793d) * 180.0d));
                        this.b.put(view, mkcVar);
                    }
                }
                view = af0Var;
                if (view == null) {
                }
            }
        }
        if (this.n && isAttachedToWindow()) {
            d();
            postOnAnimation(y87Var);
        }
    }

    public final void c() {
        this.f = false;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setVisibility(0);
        }
        setBackground(this.d);
    }

    public final void d() {
        n28 n28Var;
        if (this.b == null || (n28Var = this.h) == null) {
            return;
        }
        PhotoViewer photoViewer = ((ff8) n28Var).a;
        Drawable[] drawableArr = PhotoViewer.e9;
        llc llcVar = photoViewer.G2;
        long S = llcVar != null ? llcVar.S() : 0L;
        for (Map.Entry entry : this.b.entrySet()) {
            mkc mkcVar = (mkc) entry.getValue();
            if (mkcVar.a == 11) {
                boolean z = !this.f && S >= mkcVar.V && S < mkcVar.W;
                View view = (View) entry.getKey();
                if ((view.getVisibility() == 0) != z) {
                    view.setVisibility(z ? 0 : 4);
                }
                if (z && (view instanceof ow3)) {
                    ((ow3) view).B(S);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.e) {
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    public Bitmap getBitmap() {
        return this.a;
    }

    public Bitmap getThumb() {
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        float max = Math.max(measuredWidth / ol.M(120.0f), measuredHeight / ol.M(120.0f));
        Bitmap createBitmap = Bitmap.createBitmap((int) (measuredWidth / max), (int) (measuredHeight / max), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        float f = 1.0f / max;
        canvas.scale(f, f);
        draw(canvas);
        return createBitmap;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        y87 y87Var = this.r;
        removeCallbacks(y87Var);
        if (this.n) {
            postOnAnimation(y87Var);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.r);
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int measuredHeight;
        if (this.b != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight2 = getMeasuredHeight();
            int childCount = getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = getChildAt(i8);
                mkc mkcVar = (mkc) this.b.get(childAt);
                if (mkcVar != null) {
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight3 = childAt.getMeasuredHeight();
                    if (childAt instanceof ow3) {
                        if (mkcVar.A) {
                            i5 = ((int) (((mkcVar.f / 2.0f) + mkcVar.c) * measuredWidth)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (((mkcVar.g / 2.0f) + mkcVar.d) * measuredHeight2);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        } else {
                            i5 = ((int) (measuredWidth * mkcVar.y)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (measuredHeight2 * mkcVar.z);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        }
                        i6 = i7 - measuredHeight;
                    } else {
                        i5 = (int) (measuredWidth * mkcVar.c);
                        i6 = (int) (measuredHeight2 * mkcVar.d);
                    }
                    childAt.layout(i5, i6, measuredWidth2 + i5, measuredHeight3 + i6);
                }
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.c = true;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        if (this.b != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                mkc mkcVar = (mkc) this.b.get(childAt);
                if (mkcVar != null) {
                    if (childAt instanceof ow3) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(mkcVar.q, TLObject.FLAG_30), 0);
                        float measuredWidth2 = mkcVar.A ? (mkcVar.f * getMeasuredWidth()) / mkcVar.q : mkcVar.v * ((mkcVar.w * measuredWidth) / mkcVar.q);
                        childAt.setScaleX(measuredWidth2);
                        childAt.setScaleY(measuredWidth2);
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (measuredWidth * mkcVar.f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (measuredHeight * mkcVar.g), TLObject.FLAG_30));
                    }
                }
            }
        }
        this.c = false;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.c) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        BitmapDrawable bitmapDrawable = this.d;
        if (bitmapDrawable != null) {
            bitmapDrawable.setAlpha((int) (255.0f * f));
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != null && childAt.getParent() == this) {
                childAt.setAlpha(f);
            }
        }
    }

    public void setBitmap(Bitmap bitmap) {
        this.a = bitmap;
        BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmap);
        this.d = bitmapDrawable;
        setBackground(bitmapDrawable);
    }

    public void setVideoPosition(n28 n28Var) {
        this.h = n28Var;
    }
}
