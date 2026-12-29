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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class d88 extends FrameLayout {
    public Bitmap a;
    public HashMap b;
    public boolean c;
    public BitmapDrawable d;
    public boolean e;
    public boolean f;
    public c88 h;
    public boolean n;
    public final hw6 r;

    public d88(Context context) {
        super(context);
        this.e = true;
        this.r = new hw6(this, (byte) 9);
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
    /* JADX WARN: Type inference failed for: r7v1, types: [android.view.View, android.widget.TextView, b88, by3, org.telegram.ui.Components.EditTextBoldCursor, sx3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        cg0 cg0Var;
        ?? r2 = 0;
        this.n = false;
        hw6 hw6Var = this.r;
        removeCallbacks(hw6Var);
        setClipChildren(z3);
        a();
        this.b = new HashMap();
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                wdf wdfVar = (wdf) arrayList.get(i2);
                byte b = wdfVar.a;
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
                            imageReceiver.k1 = new dn7((byte) 27);
                        }
                    }
                    imageReceiver.W(au5.b(wdfVar.B), null, null, null, au5.c(pg4.y(wdfVar.B.thumbs, 90, r2, null, r2), wdfVar.B), null, null, 0L, "webp", wdfVar.C, 1);
                    if ((wdfVar.b & 2) != 0) {
                        cg0Var2.setScaleX(-1.0f);
                    }
                    wdfVar.I = cg0Var2;
                    z4 = r2;
                    cg0Var = cg0Var2;
                } else if (b == 1 || b == 11) {
                    ?? b88Var = new b88(getContext(), r2);
                    b88Var.setBackgroundColor(r2);
                    b88Var.setPadding(nm.M(7.0f), nm.M(7.0f), nm.M(7.0f), nm.M(7.0f));
                    b88Var.setTextSize(r2, wdfVar.m);
                    b88Var.setTypeface(wdfVar.n.b());
                    SpannableString spannableString = new SpannableString(oz3.m(wdfVar.j, b88Var.getPaint().getFontMetricsInt(), r2, null, r2));
                    ArrayList arrayList2 = wdfVar.k;
                    int size2 = arrayList2.size();
                    int i3 = r2;
                    while (i3 < size2) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        vdf vdfVar = (vdf) obj;
                        nn nnVar = new nn(vdfVar.document_id, b88Var.getPaint().getFontMetricsInt());
                        int i4 = vdfVar.offset;
                        spannableString.setSpan(nnVar, i4, vdfVar.length + i4, 33);
                    }
                    lz3[] lz3VarArr = (lz3[]) spannableString.getSpans(0, spannableString.length(), lz3.class);
                    if (lz3VarArr != null) {
                        for (lz3 lz3Var : lz3VarArr) {
                            lz3Var.b = 0.85f;
                        }
                    }
                    b88Var.setText(spannableString);
                    b88Var.setGravity(17);
                    int i5 = wdfVar.p;
                    b88Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
                    int i6 = wdfVar.p;
                    if (i6 != 1) {
                        boolean z5 = fj6.a0;
                        i = (i6 == 2 ? !z5 : z5) ? 3 : 2;
                    } else {
                        i = 4;
                    }
                    b88Var.setTextAlignment(i);
                    b88Var.setHorizontallyScrolling(false);
                    b88Var.setImeOptions(TLObject.FLAG_28);
                    b88Var.setFocusableInTouchMode(true);
                    b88Var.setEnabled(false);
                    b88Var.setInputType(b88Var.getInputType() | TLObject.FLAG_14);
                    b88Var.setBreakStrategy(0);
                    b88Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                    int i7 = wdfVar.l;
                    byte b2 = wdfVar.b;
                    if (b2 == 0) {
                        b88Var.setFrameColor(i7);
                        i7 = nm.B(wdfVar.l) >= 0.721f ? -16777216 : -1;
                    } else if (b2 == 1) {
                        b88Var.setFrameColor(nm.B(i7) >= 0.25f ? -1728053248 : -1711276033);
                    } else if (b2 == 2) {
                        b88Var.setFrameColor(nm.B(i7) >= 0.25f ? -16777216 : -1);
                    } else {
                        z4 = false;
                        b88Var.setFrameColor(0);
                        b88Var.setTextColor(i7);
                        b88Var.setCursorColor(i7);
                        b88Var.setHandlesColor(i7);
                        b88Var.setHighlightColor(yle.q1(0.4f, i7));
                        if (wdfVar.a == 11) {
                            b88Var.setMaxLines(3);
                            be1.v(b88Var, wdfVar.b);
                            b88Var.setTallFrame(true);
                            b88Var.setSpokenWords(wdfVar.X);
                            b88Var.setVisibility(4);
                            this.n = true;
                        }
                        wdfVar.I = b88Var;
                        cg0Var = b88Var;
                    }
                    z4 = false;
                    b88Var.setTextColor(i7);
                    b88Var.setCursorColor(i7);
                    b88Var.setHandlesColor(i7);
                    b88Var.setHighlightColor(yle.q1(0.4f, i7));
                    if (wdfVar.a == 11) {
                    }
                    wdfVar.I = b88Var;
                    cg0Var = b88Var;
                } else {
                    z4 = r2;
                    if (view == null) {
                        addView(view);
                        view.setRotation((float) (((-wdfVar.e) / 3.141592653589793d) * 180.0d));
                        this.b.put(view, wdfVar);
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
            postOnAnimation(hw6Var);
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
        c88 c88Var;
        if (this.b == null || (c88Var = this.h) == null) {
            return;
        }
        PhotoViewer photoViewer = ((gk8) c88Var).a;
        Drawable[] drawableArr = PhotoViewer.m9;
        yff yffVar = photoViewer.J2;
        long S = yffVar != null ? yffVar.S() : 0L;
        for (Map.Entry entry : this.b.entrySet()) {
            wdf wdfVar = (wdf) entry.getValue();
            if (wdfVar.a == 11) {
                boolean z = !this.f && S >= wdfVar.V && S < wdfVar.W;
                View view = (View) entry.getKey();
                if ((view.getVisibility() == 0) != z) {
                    view.setVisibility(z ? 0 : 4);
                }
                if (z && (view instanceof by3)) {
                    ((by3) view).B(S);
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
        hw6 hw6Var = this.r;
        removeCallbacks(hw6Var);
        if (this.n) {
            postOnAnimation(hw6Var);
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
                wdf wdfVar = (wdf) this.b.get(childAt);
                if (wdfVar != null) {
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight3 = childAt.getMeasuredHeight();
                    if (childAt instanceof by3) {
                        if (wdfVar.A) {
                            i5 = ((int) (((wdfVar.f / 2.0f) + wdfVar.c) * measuredWidth)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (((wdfVar.g / 2.0f) + wdfVar.d) * measuredHeight2);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        } else {
                            i5 = ((int) (measuredWidth * wdfVar.y)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (measuredHeight2 * wdfVar.z);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        }
                        i6 = i7 - measuredHeight;
                    } else {
                        i5 = (int) (measuredWidth * wdfVar.c);
                        i6 = (int) (measuredHeight2 * wdfVar.d);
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
                wdf wdfVar = (wdf) this.b.get(childAt);
                if (wdfVar != null) {
                    if (childAt instanceof by3) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(wdfVar.q, TLObject.FLAG_30), 0);
                        float measuredWidth2 = wdfVar.A ? (wdfVar.f * getMeasuredWidth()) / wdfVar.q : wdfVar.v * ((wdfVar.w * measuredWidth) / wdfVar.q);
                        childAt.setScaleX(measuredWidth2);
                        childAt.setScaleY(measuredWidth2);
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (measuredWidth * wdfVar.f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (measuredHeight * wdfVar.g), TLObject.FLAG_30));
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

    public void setVideoPosition(c88 c88Var) {
        this.h = c88Var;
    }
}
