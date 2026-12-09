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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class l58 extends FrameLayout {
    public Bitmap a;
    public HashMap b;
    public boolean c;
    public BitmapDrawable d;
    public boolean e;
    public boolean f;
    public k58 h;
    public boolean n;
    public final va7 r;

    public l58(Context context) {
        super(context);
        this.e = true;
        this.r = new va7(this, (byte) 6);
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
    /* JADX WARN: Type inference failed for: r7v1, types: [android.view.View, android.widget.TextView, j58, org.telegram.ui.Components.EditTextBoldCursor, ow3, yw3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        lf0 lf0Var;
        ?? r2 = 0;
        this.n = false;
        va7 va7Var = this.r;
        removeCallbacks(va7Var);
        setClipChildren(z3);
        a();
        this.b = new HashMap();
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                enc encVar = (enc) arrayList.get(i2);
                byte b = encVar.a;
                View view = null;
                if (b == 0) {
                    lf0 lf0Var2 = new lf0(getContext());
                    lf0Var2.setLayerNum(12);
                    lf0Var2.setAspectFit(true);
                    ImageReceiver imageReceiver = lf0Var2.getImageReceiver();
                    if (z) {
                        imageReceiver.x0 = true;
                        imageReceiver.v0 = r2;
                        if (z2) {
                            imageReceiver.h1 = new yt7((byte) 22);
                        }
                    }
                    imageReceiver.Y(ws5.b(encVar.B), null, null, null, ws5.c(hf4.x(encVar.B.thumbs, 90, r2, null, r2), encVar.B), null, null, 0L, "webp", encVar.C, 1);
                    if ((encVar.b & 2) != 0) {
                        lf0Var2.setScaleX(-1.0f);
                    }
                    encVar.I = lf0Var2;
                    z4 = r2;
                    lf0Var = lf0Var2;
                } else if (b == 1 || b == 11) {
                    ?? j58Var = new j58(getContext(), r2);
                    j58Var.setBackgroundColor(r2);
                    j58Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
                    j58Var.setTextSize(r2, encVar.m);
                    j58Var.setTypeface(encVar.n.b());
                    SpannableString spannableString = new SpannableString(dy3.m(encVar.j, j58Var.getPaint().getFontMetricsInt(), r2, null, r2));
                    ArrayList arrayList2 = encVar.k;
                    int size2 = arrayList2.size();
                    int i3 = r2;
                    while (i3 < size2) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        dnc dncVar = (dnc) obj;
                        bn bnVar = new bn(dncVar.document_id, j58Var.getPaint().getFontMetricsInt());
                        int i4 = dncVar.offset;
                        spannableString.setSpan(bnVar, i4, dncVar.length + i4, 33);
                    }
                    ay3[] ay3VarArr = (ay3[]) spannableString.getSpans(0, spannableString.length(), ay3.class);
                    if (ay3VarArr != null) {
                        for (ay3 ay3Var : ay3VarArr) {
                            ay3Var.b = 0.85f;
                        }
                    }
                    j58Var.setText(spannableString);
                    j58Var.setGravity(17);
                    int i5 = encVar.p;
                    j58Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
                    int i6 = encVar.p;
                    if (i6 != 1) {
                        boolean z5 = kh6.a0;
                        i = (i6 == 2 ? !z5 : z5) ? 3 : 2;
                    } else {
                        i = 4;
                    }
                    j58Var.setTextAlignment(i);
                    j58Var.setHorizontallyScrolling(false);
                    j58Var.setImeOptions(TLObject.FLAG_28);
                    j58Var.setFocusableInTouchMode(true);
                    j58Var.setEnabled(false);
                    j58Var.setInputType(j58Var.getInputType() | TLObject.FLAG_14);
                    j58Var.setBreakStrategy(0);
                    j58Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                    int i7 = encVar.l;
                    byte b2 = encVar.b;
                    if (b2 == 0) {
                        j58Var.setFrameColor(i7);
                        i7 = bm.B(encVar.l) >= 0.721f ? -16777216 : -1;
                    } else if (b2 == 1) {
                        j58Var.setFrameColor(bm.B(i7) >= 0.25f ? -1728053248 : -1711276033);
                    } else if (b2 == 2) {
                        j58Var.setFrameColor(bm.B(i7) >= 0.25f ? -16777216 : -1);
                    } else {
                        z4 = false;
                        j58Var.setFrameColor(0);
                        j58Var.setTextColor(i7);
                        j58Var.setCursorColor(i7);
                        j58Var.setHandlesColor(i7);
                        j58Var.setHighlightColor(nwb.r1(0.4f, i7));
                        if (encVar.a == 11) {
                            j58Var.setMaxLines(3);
                            vd1.v(j58Var, encVar.b);
                            j58Var.setTallFrame(true);
                            j58Var.setSpokenWords(encVar.X);
                            j58Var.setVisibility(4);
                            this.n = true;
                        }
                        encVar.I = j58Var;
                        lf0Var = j58Var;
                    }
                    z4 = false;
                    j58Var.setTextColor(i7);
                    j58Var.setCursorColor(i7);
                    j58Var.setHandlesColor(i7);
                    j58Var.setHighlightColor(nwb.r1(0.4f, i7));
                    if (encVar.a == 11) {
                    }
                    encVar.I = j58Var;
                    lf0Var = j58Var;
                } else {
                    z4 = r2;
                    if (view == null) {
                        addView(view);
                        view.setRotation((float) (((-encVar.e) / 3.141592653589793d) * 180.0d));
                        this.b.put(view, encVar);
                    }
                    i2++;
                    r2 = z4;
                }
                view = lf0Var;
                if (view == null) {
                }
                i2++;
                r2 = z4;
            }
        }
        if (this.n && isAttachedToWindow()) {
            d();
            postOnAnimation(va7Var);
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
        k58 k58Var;
        if (this.b == null || (k58Var = this.h) == null) {
            return;
        }
        PhotoViewer photoViewer = ((ai8) k58Var).a;
        Drawable[] drawableArr = PhotoViewer.f9;
        doc docVar = photoViewer.G2;
        long S = docVar != null ? docVar.S() : 0L;
        for (Map.Entry entry : this.b.entrySet()) {
            enc encVar = (enc) entry.getValue();
            if (encVar.a == 11) {
                boolean z = !this.f && S >= encVar.V && S < encVar.W;
                View view = (View) entry.getKey();
                if ((view.getVisibility() == 0) != z) {
                    view.setVisibility(z ? 0 : 4);
                }
                if (z && (view instanceof yw3)) {
                    ((yw3) view).B(S);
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
        va7 va7Var = this.r;
        removeCallbacks(va7Var);
        if (this.n) {
            postOnAnimation(va7Var);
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
                enc encVar = (enc) this.b.get(childAt);
                if (encVar != null) {
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight3 = childAt.getMeasuredHeight();
                    if (childAt instanceof yw3) {
                        if (encVar.A) {
                            i5 = ((int) (((encVar.f / 2.0f) + encVar.c) * measuredWidth)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (((encVar.g / 2.0f) + encVar.d) * measuredHeight2);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        } else {
                            i5 = ((int) (measuredWidth * encVar.y)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (measuredHeight2 * encVar.z);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        }
                        i6 = i7 - measuredHeight;
                    } else {
                        i5 = (int) (measuredWidth * encVar.c);
                        i6 = (int) (measuredHeight2 * encVar.d);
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
                enc encVar = (enc) this.b.get(childAt);
                if (encVar != null) {
                    if (childAt instanceof yw3) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(encVar.q, TLObject.FLAG_30), 0);
                        float measuredWidth2 = encVar.A ? (encVar.f * getMeasuredWidth()) / encVar.q : encVar.v * ((encVar.w * measuredWidth) / encVar.q);
                        childAt.setScaleX(measuredWidth2);
                        childAt.setScaleY(measuredWidth2);
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (measuredWidth * encVar.f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (measuredHeight * encVar.g), TLObject.FLAG_30));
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

    public void setVideoPosition(k58 k58Var) {
        this.h = k58Var;
    }
}
