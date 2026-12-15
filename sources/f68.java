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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class f68 extends FrameLayout {
    public Bitmap a;
    public HashMap b;
    public boolean c;
    public BitmapDrawable d;
    public boolean e;
    public boolean f;
    public e68 h;
    public boolean n;
    public final hd7 r;

    public f68(Context context) {
        super(context);
        this.e = true;
        this.r = new hd7(this, (byte) 5);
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
    /* JADX WARN: Removed duplicated region for block: B:20:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0216 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01de  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.view.View, android.widget.TextView, cx3, d68, nx3, org.telegram.ui.Components.EditTextBoldCursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        mf0 mf0Var;
        ?? r2 = 0;
        this.n = false;
        hd7 hd7Var = this.r;
        removeCallbacks(hd7Var);
        setClipChildren(z3);
        a();
        this.b = new HashMap();
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                xoc xocVar = (xoc) arrayList.get(i2);
                byte b = xocVar.a;
                View view = null;
                if (b == 0) {
                    mf0 mf0Var2 = new mf0(getContext());
                    mf0Var2.setLayerNum(12);
                    mf0Var2.setAspectFit(true);
                    ImageReceiver imageReceiver = mf0Var2.getImageReceiver();
                    if (z) {
                        imageReceiver.x0 = true;
                        imageReceiver.v0 = r2;
                        if (z2) {
                            imageReceiver.h1 = new qs7((byte) 23);
                        }
                    }
                    imageReceiver.Y(tt5.b(xocVar.B), null, null, null, tt5.c(xf4.x(xocVar.B.thumbs, 90, r2, null, r2), xocVar.B), null, null, 0L, "webp", xocVar.C, 1);
                    if ((xocVar.b & 2) != 0) {
                        mf0Var2.setScaleX(-1.0f);
                    }
                    xocVar.I = mf0Var2;
                    z4 = r2;
                    mf0Var = mf0Var2;
                } else if (b == 1 || b == 11) {
                    ?? d68Var = new d68(getContext(), r2);
                    d68Var.setBackgroundColor(r2);
                    d68Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
                    d68Var.setTextSize(r2, xocVar.m);
                    d68Var.setTypeface(xocVar.n.b());
                    SpannableString spannableString = new SpannableString(ry3.m(xocVar.j, d68Var.getPaint().getFontMetricsInt(), r2, null, r2));
                    ArrayList arrayList2 = xocVar.k;
                    int size2 = arrayList2.size();
                    int i3 = r2;
                    while (i3 < size2) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        woc wocVar = (woc) obj;
                        bn bnVar = new bn(wocVar.document_id, d68Var.getPaint().getFontMetricsInt());
                        int i4 = wocVar.offset;
                        spannableString.setSpan(bnVar, i4, wocVar.length + i4, 33);
                    }
                    oy3[] oy3VarArr = (oy3[]) spannableString.getSpans(0, spannableString.length(), oy3.class);
                    if (oy3VarArr != null) {
                        for (oy3 oy3Var : oy3VarArr) {
                            oy3Var.b = 0.85f;
                        }
                    }
                    d68Var.setText(spannableString);
                    d68Var.setGravity(17);
                    int i5 = xocVar.p;
                    d68Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
                    int i6 = xocVar.p;
                    if (i6 != 1) {
                        boolean z5 = ii6.a0;
                        i = (i6 == 2 ? !z5 : z5) ? 3 : 2;
                    } else {
                        i = 4;
                    }
                    d68Var.setTextAlignment(i);
                    d68Var.setHorizontallyScrolling(false);
                    d68Var.setImeOptions(TLObject.FLAG_28);
                    d68Var.setFocusableInTouchMode(true);
                    d68Var.setEnabled(false);
                    d68Var.setInputType(d68Var.getInputType() | TLObject.FLAG_14);
                    d68Var.setBreakStrategy(0);
                    d68Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                    int i7 = xocVar.l;
                    byte b2 = xocVar.b;
                    if (b2 == 0) {
                        d68Var.setFrameColor(i7);
                        i7 = bm.B(xocVar.l) >= 0.721f ? -16777216 : -1;
                    } else if (b2 == 1) {
                        d68Var.setFrameColor(bm.B(i7) >= 0.25f ? -1728053248 : -1711276033);
                    } else if (b2 == 2) {
                        d68Var.setFrameColor(bm.B(i7) >= 0.25f ? -16777216 : -1);
                    } else {
                        z4 = false;
                        d68Var.setFrameColor(0);
                        d68Var.setTextColor(i7);
                        d68Var.setCursorColor(i7);
                        d68Var.setHandlesColor(i7);
                        d68Var.setHighlightColor(eyb.p1(0.4f, i7));
                        if (xocVar.a == 11) {
                            d68Var.setMaxLines(3);
                            yd1.v(d68Var, xocVar.b);
                            d68Var.setTallFrame(true);
                            d68Var.setSpokenWords(xocVar.X);
                            d68Var.setVisibility(4);
                            this.n = true;
                        }
                        xocVar.I = d68Var;
                        mf0Var = d68Var;
                    }
                    z4 = false;
                    d68Var.setTextColor(i7);
                    d68Var.setCursorColor(i7);
                    d68Var.setHandlesColor(i7);
                    d68Var.setHighlightColor(eyb.p1(0.4f, i7));
                    if (xocVar.a == 11) {
                    }
                    xocVar.I = d68Var;
                    mf0Var = d68Var;
                } else {
                    z4 = r2;
                    if (view == null) {
                        addView(view);
                        view.setRotation((float) (((-xocVar.e) / 3.141592653589793d) * 180.0d));
                        this.b.put(view, xocVar);
                    }
                    i2++;
                    r2 = z4;
                }
                view = mf0Var;
                if (view == null) {
                }
                i2++;
                r2 = z4;
            }
        }
        if (this.n && isAttachedToWindow()) {
            d();
            postOnAnimation(hd7Var);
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
        e68 e68Var;
        if (this.b == null || (e68Var = this.h) == null) {
            return;
        }
        PhotoViewer photoViewer = ((wi8) e68Var).a;
        Drawable[] drawableArr = PhotoViewer.f9;
        vpc vpcVar = photoViewer.G2;
        long S = vpcVar != null ? vpcVar.S() : 0L;
        for (Map.Entry entry : this.b.entrySet()) {
            xoc xocVar = (xoc) entry.getValue();
            if (xocVar.a == 11) {
                boolean z = !this.f && S >= xocVar.V && S < xocVar.W;
                View view = (View) entry.getKey();
                if ((view.getVisibility() == 0) != z) {
                    view.setVisibility(z ? 0 : 4);
                }
                if (z && (view instanceof nx3)) {
                    ((nx3) view).B(S);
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
        float max = Math.max(measuredWidth / bm.M(120.0f), measuredHeight / bm.M(120.0f));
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
        hd7 hd7Var = this.r;
        removeCallbacks(hd7Var);
        if (this.n) {
            postOnAnimation(hd7Var);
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
                xoc xocVar = (xoc) this.b.get(childAt);
                if (xocVar != null) {
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight3 = childAt.getMeasuredHeight();
                    if (childAt instanceof nx3) {
                        if (xocVar.A) {
                            i5 = ((int) (((xocVar.f / 2.0f) + xocVar.c) * measuredWidth)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (((xocVar.g / 2.0f) + xocVar.d) * measuredHeight2);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        } else {
                            i5 = ((int) (measuredWidth * xocVar.y)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (measuredHeight2 * xocVar.z);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        }
                        i6 = i7 - measuredHeight;
                    } else {
                        i5 = (int) (measuredWidth * xocVar.c);
                        i6 = (int) (measuredHeight2 * xocVar.d);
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
                xoc xocVar = (xoc) this.b.get(childAt);
                if (xocVar != null) {
                    if (childAt instanceof nx3) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(xocVar.q, TLObject.FLAG_30), 0);
                        float measuredWidth2 = xocVar.A ? (xocVar.f * getMeasuredWidth()) / xocVar.q : xocVar.v * ((xocVar.w * measuredWidth) / xocVar.q);
                        childAt.setScaleX(measuredWidth2);
                        childAt.setScaleY(measuredWidth2);
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (measuredWidth * xocVar.f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (measuredHeight * xocVar.g), TLObject.FLAG_30));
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

    public void setVideoPosition(e68 e68Var) {
        this.h = e68Var;
    }
}
