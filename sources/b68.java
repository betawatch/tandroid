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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class b68 extends FrameLayout {
    public Bitmap a;
    public HashMap b;
    public boolean c;
    public BitmapDrawable d;
    public boolean e;
    public boolean f;
    public a68 h;
    public boolean n;
    public final dd7 r;

    public b68(Context context) {
        super(context);
        this.e = true;
        this.r = new dd7(this, (byte) 5);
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
    /* JADX WARN: Type inference failed for: r7v1, types: [android.view.View, android.widget.TextView, kx3, org.telegram.ui.Components.EditTextBoldCursor, z58, zw3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        mf0 mf0Var;
        ?? r2 = 0;
        this.n = false;
        dd7 dd7Var = this.r;
        removeCallbacks(dd7Var);
        setClipChildren(z3);
        a();
        this.b = new HashMap();
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                ooc oocVar = (ooc) arrayList.get(i2);
                byte b = oocVar.a;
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
                            imageReceiver.h1 = new ms7((byte) 23);
                        }
                    }
                    imageReceiver.Y(qt5.b(oocVar.B), null, null, null, qt5.c(uf4.x(oocVar.B.thumbs, 90, r2, null, r2), oocVar.B), null, null, 0L, "webp", oocVar.C, 1);
                    if ((oocVar.b & 2) != 0) {
                        mf0Var2.setScaleX(-1.0f);
                    }
                    oocVar.I = mf0Var2;
                    z4 = r2;
                    mf0Var = mf0Var2;
                } else if (b == 1 || b == 11) {
                    ?? z58Var = new z58(getContext(), r2);
                    z58Var.setBackgroundColor(r2);
                    z58Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
                    z58Var.setTextSize(r2, oocVar.m);
                    z58Var.setTypeface(oocVar.n.b());
                    SpannableString spannableString = new SpannableString(oy3.m(oocVar.j, z58Var.getPaint().getFontMetricsInt(), r2, null, r2));
                    ArrayList arrayList2 = oocVar.k;
                    int size2 = arrayList2.size();
                    int i3 = r2;
                    while (i3 < size2) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        noc nocVar = (noc) obj;
                        bn bnVar = new bn(nocVar.document_id, z58Var.getPaint().getFontMetricsInt());
                        int i4 = nocVar.offset;
                        spannableString.setSpan(bnVar, i4, nocVar.length + i4, 33);
                    }
                    ly3[] ly3VarArr = (ly3[]) spannableString.getSpans(0, spannableString.length(), ly3.class);
                    if (ly3VarArr != null) {
                        for (ly3 ly3Var : ly3VarArr) {
                            ly3Var.b = 0.85f;
                        }
                    }
                    z58Var.setText(spannableString);
                    z58Var.setGravity(17);
                    int i5 = oocVar.p;
                    z58Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
                    int i6 = oocVar.p;
                    if (i6 != 1) {
                        boolean z5 = fi6.a0;
                        i = (i6 == 2 ? !z5 : z5) ? 3 : 2;
                    } else {
                        i = 4;
                    }
                    z58Var.setTextAlignment(i);
                    z58Var.setHorizontallyScrolling(false);
                    z58Var.setImeOptions(TLObject.FLAG_28);
                    z58Var.setFocusableInTouchMode(true);
                    z58Var.setEnabled(false);
                    z58Var.setInputType(z58Var.getInputType() | TLObject.FLAG_14);
                    z58Var.setBreakStrategy(0);
                    z58Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                    int i7 = oocVar.l;
                    byte b2 = oocVar.b;
                    if (b2 == 0) {
                        z58Var.setFrameColor(i7);
                        i7 = bm.B(oocVar.l) >= 0.721f ? -16777216 : -1;
                    } else if (b2 == 1) {
                        z58Var.setFrameColor(bm.B(i7) >= 0.25f ? -1728053248 : -1711276033);
                    } else if (b2 == 2) {
                        z58Var.setFrameColor(bm.B(i7) >= 0.25f ? -16777216 : -1);
                    } else {
                        z4 = false;
                        z58Var.setFrameColor(0);
                        z58Var.setTextColor(i7);
                        z58Var.setCursorColor(i7);
                        z58Var.setHandlesColor(i7);
                        z58Var.setHighlightColor(vxb.p1(0.4f, i7));
                        if (oocVar.a == 11) {
                            z58Var.setMaxLines(3);
                            yd1.v(z58Var, oocVar.b);
                            z58Var.setTallFrame(true);
                            z58Var.setSpokenWords(oocVar.X);
                            z58Var.setVisibility(4);
                            this.n = true;
                        }
                        oocVar.I = z58Var;
                        mf0Var = z58Var;
                    }
                    z4 = false;
                    z58Var.setTextColor(i7);
                    z58Var.setCursorColor(i7);
                    z58Var.setHandlesColor(i7);
                    z58Var.setHighlightColor(vxb.p1(0.4f, i7));
                    if (oocVar.a == 11) {
                    }
                    oocVar.I = z58Var;
                    mf0Var = z58Var;
                } else {
                    z4 = r2;
                    if (view == null) {
                        addView(view);
                        view.setRotation((float) (((-oocVar.e) / 3.141592653589793d) * 180.0d));
                        this.b.put(view, oocVar);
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
            postOnAnimation(dd7Var);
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
        a68 a68Var;
        if (this.b == null || (a68Var = this.h) == null) {
            return;
        }
        PhotoViewer photoViewer = ((si8) a68Var).a;
        Drawable[] drawableArr = PhotoViewer.f9;
        mpc mpcVar = photoViewer.G2;
        long S = mpcVar != null ? mpcVar.S() : 0L;
        for (Map.Entry entry : this.b.entrySet()) {
            ooc oocVar = (ooc) entry.getValue();
            if (oocVar.a == 11) {
                boolean z = !this.f && S >= oocVar.V && S < oocVar.W;
                View view = (View) entry.getKey();
                if ((view.getVisibility() == 0) != z) {
                    view.setVisibility(z ? 0 : 4);
                }
                if (z && (view instanceof kx3)) {
                    ((kx3) view).B(S);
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
        dd7 dd7Var = this.r;
        removeCallbacks(dd7Var);
        if (this.n) {
            postOnAnimation(dd7Var);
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
                ooc oocVar = (ooc) this.b.get(childAt);
                if (oocVar != null) {
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight3 = childAt.getMeasuredHeight();
                    if (childAt instanceof kx3) {
                        if (oocVar.A) {
                            i5 = ((int) (((oocVar.f / 2.0f) + oocVar.c) * measuredWidth)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (((oocVar.g / 2.0f) + oocVar.d) * measuredHeight2);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        } else {
                            i5 = ((int) (measuredWidth * oocVar.y)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (measuredHeight2 * oocVar.z);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        }
                        i6 = i7 - measuredHeight;
                    } else {
                        i5 = (int) (measuredWidth * oocVar.c);
                        i6 = (int) (measuredHeight2 * oocVar.d);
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
                ooc oocVar = (ooc) this.b.get(childAt);
                if (oocVar != null) {
                    if (childAt instanceof kx3) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(oocVar.q, TLObject.FLAG_30), 0);
                        float measuredWidth2 = oocVar.A ? (oocVar.f * getMeasuredWidth()) / oocVar.q : oocVar.v * ((oocVar.w * measuredWidth) / oocVar.q);
                        childAt.setScaleX(measuredWidth2);
                        childAt.setScaleY(measuredWidth2);
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (measuredWidth * oocVar.f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (measuredHeight * oocVar.g), TLObject.FLAG_30));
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

    public void setVideoPosition(a68 a68Var) {
        this.h = a68Var;
    }
}
