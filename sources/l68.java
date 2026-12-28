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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class l68 extends FrameLayout {
    public Bitmap a;
    public HashMap b;
    public boolean c;
    public BitmapDrawable d;
    public boolean e;
    public boolean f;
    public k68 h;
    public boolean n;
    public final bv6 r;

    public l68(Context context) {
        super(context);
        this.e = true;
        this.r = new bv6(this, (byte) 9);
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
    /* JADX WARN: Type inference failed for: r7v1, types: [android.view.View, android.widget.TextView, ay3, j68, org.telegram.ui.Components.EditTextBoldCursor, rx3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        cg0 cg0Var;
        ?? r2 = 0;
        this.n = false;
        bv6 bv6Var = this.r;
        removeCallbacks(bv6Var);
        setClipChildren(z3);
        a();
        this.b = new HashMap();
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                baf bafVar = (baf) arrayList.get(i2);
                byte b = bafVar.a;
                View view = null;
                if (b == 0) {
                    cg0 cg0Var2 = new cg0(getContext());
                    cg0Var2.setLayerNum(12);
                    cg0Var2.setAspectFit(true);
                    ImageReceiver imageReceiver = cg0Var2.getImageReceiver();
                    if (z) {
                        imageReceiver.A0 = true;
                        imageReceiver.y0 = r2;
                        if (z2) {
                            imageReceiver.k1 = new yl7((byte) 28);
                        }
                    }
                    imageReceiver.W(yt5.b(bafVar.B), null, null, null, yt5.c(og4.y(bafVar.B.thumbs, 90, r2, null, r2), bafVar.B), null, null, 0L, "webp", bafVar.C, 1);
                    if ((bafVar.b & 2) != 0) {
                        cg0Var2.setScaleX(-1.0f);
                    }
                    bafVar.I = cg0Var2;
                    z4 = r2;
                    cg0Var = cg0Var2;
                } else if (b == 1 || b == 11) {
                    ?? j68Var = new j68(getContext(), r2);
                    j68Var.setBackgroundColor(r2);
                    j68Var.setPadding(nm.M(7.0f), nm.M(7.0f), nm.M(7.0f), nm.M(7.0f));
                    j68Var.setTextSize(r2, bafVar.m);
                    j68Var.setTypeface(bafVar.n.b());
                    SpannableString spannableString = new SpannableString(nz3.m(bafVar.j, j68Var.getPaint().getFontMetricsInt(), r2, null, r2));
                    ArrayList arrayList2 = bafVar.k;
                    int size2 = arrayList2.size();
                    int i3 = r2;
                    while (i3 < size2) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        aaf aafVar = (aaf) obj;
                        nn nnVar = new nn(aafVar.document_id, j68Var.getPaint().getFontMetricsInt());
                        int i4 = aafVar.offset;
                        spannableString.setSpan(nnVar, i4, aafVar.length + i4, 33);
                    }
                    kz3[] kz3VarArr = (kz3[]) spannableString.getSpans(0, spannableString.length(), kz3.class);
                    if (kz3VarArr != null) {
                        for (kz3 kz3Var : kz3VarArr) {
                            kz3Var.b = 0.85f;
                        }
                    }
                    j68Var.setText(spannableString);
                    j68Var.setGravity(17);
                    int i5 = bafVar.p;
                    j68Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
                    int i6 = bafVar.p;
                    if (i6 != 1) {
                        boolean z5 = ki6.a0;
                        i = (i6 == 2 ? !z5 : z5) ? 3 : 2;
                    } else {
                        i = 4;
                    }
                    j68Var.setTextAlignment(i);
                    j68Var.setHorizontallyScrolling(false);
                    j68Var.setImeOptions(TLObject.FLAG_28);
                    j68Var.setFocusableInTouchMode(true);
                    j68Var.setEnabled(false);
                    j68Var.setInputType(j68Var.getInputType() | TLObject.FLAG_14);
                    j68Var.setBreakStrategy(0);
                    j68Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                    int i7 = bafVar.l;
                    byte b2 = bafVar.b;
                    if (b2 == 0) {
                        j68Var.setFrameColor(i7);
                        i7 = nm.B(bafVar.l) >= 0.721f ? -16777216 : -1;
                    } else if (b2 == 1) {
                        j68Var.setFrameColor(nm.B(i7) >= 0.25f ? -1728053248 : -1711276033);
                    } else if (b2 == 2) {
                        j68Var.setFrameColor(nm.B(i7) >= 0.25f ? -16777216 : -1);
                    } else {
                        z4 = false;
                        j68Var.setFrameColor(0);
                        j68Var.setTextColor(i7);
                        j68Var.setCursorColor(i7);
                        j68Var.setHandlesColor(i7);
                        j68Var.setHighlightColor(aje.q1(0.4f, i7));
                        if (bafVar.a == 11) {
                            j68Var.setMaxLines(3);
                            ae1.v(j68Var, bafVar.b);
                            j68Var.setTallFrame(true);
                            j68Var.setSpokenWords(bafVar.X);
                            j68Var.setVisibility(4);
                            this.n = true;
                        }
                        bafVar.I = j68Var;
                        cg0Var = j68Var;
                    }
                    z4 = false;
                    j68Var.setTextColor(i7);
                    j68Var.setCursorColor(i7);
                    j68Var.setHandlesColor(i7);
                    j68Var.setHighlightColor(aje.q1(0.4f, i7));
                    if (bafVar.a == 11) {
                    }
                    bafVar.I = j68Var;
                    cg0Var = j68Var;
                } else {
                    z4 = r2;
                    if (view == null) {
                        addView(view);
                        view.setRotation((float) (((-bafVar.e) / 3.141592653589793d) * 180.0d));
                        this.b.put(view, bafVar);
                    }
                    i2++;
                    r2 = z4;
                }
                view = cg0Var;
                if (view == null) {
                }
                i2++;
                r2 = z4;
            }
        }
        if (this.n && isAttachedToWindow()) {
            d();
            postOnAnimation(bv6Var);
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
        k68 k68Var;
        if (this.b == null || (k68Var = this.h) == null) {
            return;
        }
        PhotoViewer photoViewer = ((oi8) k68Var).a;
        Drawable[] drawableArr = PhotoViewer.i9;
        ccf ccfVar = photoViewer.J2;
        long S = ccfVar != null ? ccfVar.S() : 0L;
        for (Map.Entry entry : this.b.entrySet()) {
            baf bafVar = (baf) entry.getValue();
            if (bafVar.a == 11) {
                boolean z = !this.f && S >= bafVar.V && S < bafVar.W;
                View view = (View) entry.getKey();
                if ((view.getVisibility() == 0) != z) {
                    view.setVisibility(z ? 0 : 4);
                }
                if (z && (view instanceof ay3)) {
                    ((ay3) view).B(S);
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
        float max = Math.max(measuredWidth / nm.M(120.0f), measuredHeight / nm.M(120.0f));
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
        bv6 bv6Var = this.r;
        removeCallbacks(bv6Var);
        if (this.n) {
            postOnAnimation(bv6Var);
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
                baf bafVar = (baf) this.b.get(childAt);
                if (bafVar != null) {
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight3 = childAt.getMeasuredHeight();
                    if (childAt instanceof ay3) {
                        if (bafVar.A) {
                            i5 = ((int) (((bafVar.f / 2.0f) + bafVar.c) * measuredWidth)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (((bafVar.g / 2.0f) + bafVar.d) * measuredHeight2);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        } else {
                            i5 = ((int) (measuredWidth * bafVar.y)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (measuredHeight2 * bafVar.z);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        }
                        i6 = i7 - measuredHeight;
                    } else {
                        i5 = (int) (measuredWidth * bafVar.c);
                        i6 = (int) (measuredHeight2 * bafVar.d);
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
                baf bafVar = (baf) this.b.get(childAt);
                if (bafVar != null) {
                    if (childAt instanceof ay3) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(bafVar.q, TLObject.FLAG_30), 0);
                        float measuredWidth2 = bafVar.A ? (bafVar.f * getMeasuredWidth()) / bafVar.q : bafVar.v * ((bafVar.w * measuredWidth) / bafVar.q);
                        childAt.setScaleX(measuredWidth2);
                        childAt.setScaleY(measuredWidth2);
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (measuredWidth * bafVar.f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (measuredHeight * bafVar.g), TLObject.FLAG_30));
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

    public void setVideoPosition(k68 k68Var) {
        this.h = k68Var;
    }
}
