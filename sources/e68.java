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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class e68 extends FrameLayout {
    public Bitmap a;
    public HashMap b;
    public boolean c;
    public BitmapDrawable d;
    public boolean e;
    public boolean f;
    public d68 h;
    public boolean n;
    public final gd7 r;

    public e68(Context context) {
        super(context);
        this.e = true;
        this.r = new gd7(this, (byte) 5);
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
    /* JADX WARN: Type inference failed for: r7v1, types: [android.view.View, android.widget.TextView, bx3, c68, mx3, org.telegram.ui.Components.EditTextBoldCursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        mf0 mf0Var;
        ?? r2 = 0;
        this.n = false;
        gd7 gd7Var = this.r;
        removeCallbacks(gd7Var);
        setClipChildren(z3);
        a();
        this.b = new HashMap();
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                voc vocVar = (voc) arrayList.get(i2);
                byte b = vocVar.a;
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
                            imageReceiver.h1 = new ps7((byte) 23);
                        }
                    }
                    imageReceiver.Y(st5.b(vocVar.B), null, null, null, st5.c(wf4.x(vocVar.B.thumbs, 90, r2, null, r2), vocVar.B), null, null, 0L, "webp", vocVar.C, 1);
                    if ((vocVar.b & 2) != 0) {
                        mf0Var2.setScaleX(-1.0f);
                    }
                    vocVar.I = mf0Var2;
                    z4 = r2;
                    mf0Var = mf0Var2;
                } else if (b == 1 || b == 11) {
                    ?? c68Var = new c68(getContext(), r2);
                    c68Var.setBackgroundColor(r2);
                    c68Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
                    c68Var.setTextSize(r2, vocVar.m);
                    c68Var.setTypeface(vocVar.n.b());
                    SpannableString spannableString = new SpannableString(qy3.m(vocVar.j, c68Var.getPaint().getFontMetricsInt(), r2, null, r2));
                    ArrayList arrayList2 = vocVar.k;
                    int size2 = arrayList2.size();
                    int i3 = r2;
                    while (i3 < size2) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        uoc uocVar = (uoc) obj;
                        bn bnVar = new bn(uocVar.document_id, c68Var.getPaint().getFontMetricsInt());
                        int i4 = uocVar.offset;
                        spannableString.setSpan(bnVar, i4, uocVar.length + i4, 33);
                    }
                    ny3[] ny3VarArr = (ny3[]) spannableString.getSpans(0, spannableString.length(), ny3.class);
                    if (ny3VarArr != null) {
                        for (ny3 ny3Var : ny3VarArr) {
                            ny3Var.b = 0.85f;
                        }
                    }
                    c68Var.setText(spannableString);
                    c68Var.setGravity(17);
                    int i5 = vocVar.p;
                    c68Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
                    int i6 = vocVar.p;
                    if (i6 != 1) {
                        boolean z5 = hi6.a0;
                        i = (i6 == 2 ? !z5 : z5) ? 3 : 2;
                    } else {
                        i = 4;
                    }
                    c68Var.setTextAlignment(i);
                    c68Var.setHorizontallyScrolling(false);
                    c68Var.setImeOptions(TLObject.FLAG_28);
                    c68Var.setFocusableInTouchMode(true);
                    c68Var.setEnabled(false);
                    c68Var.setInputType(c68Var.getInputType() | TLObject.FLAG_14);
                    c68Var.setBreakStrategy(0);
                    c68Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                    int i7 = vocVar.l;
                    byte b2 = vocVar.b;
                    if (b2 == 0) {
                        c68Var.setFrameColor(i7);
                        i7 = bm.B(vocVar.l) >= 0.721f ? -16777216 : -1;
                    } else if (b2 == 1) {
                        c68Var.setFrameColor(bm.B(i7) >= 0.25f ? -1728053248 : -1711276033);
                    } else if (b2 == 2) {
                        c68Var.setFrameColor(bm.B(i7) >= 0.25f ? -16777216 : -1);
                    } else {
                        z4 = false;
                        c68Var.setFrameColor(0);
                        c68Var.setTextColor(i7);
                        c68Var.setCursorColor(i7);
                        c68Var.setHandlesColor(i7);
                        c68Var.setHighlightColor(cyb.p1(0.4f, i7));
                        if (vocVar.a == 11) {
                            c68Var.setMaxLines(3);
                            yd1.v(c68Var, vocVar.b);
                            c68Var.setTallFrame(true);
                            c68Var.setSpokenWords(vocVar.X);
                            c68Var.setVisibility(4);
                            this.n = true;
                        }
                        vocVar.I = c68Var;
                        mf0Var = c68Var;
                    }
                    z4 = false;
                    c68Var.setTextColor(i7);
                    c68Var.setCursorColor(i7);
                    c68Var.setHandlesColor(i7);
                    c68Var.setHighlightColor(cyb.p1(0.4f, i7));
                    if (vocVar.a == 11) {
                    }
                    vocVar.I = c68Var;
                    mf0Var = c68Var;
                } else {
                    z4 = r2;
                    if (view == null) {
                        addView(view);
                        view.setRotation((float) (((-vocVar.e) / 3.141592653589793d) * 180.0d));
                        this.b.put(view, vocVar);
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
            postOnAnimation(gd7Var);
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
        d68 d68Var;
        if (this.b == null || (d68Var = this.h) == null) {
            return;
        }
        PhotoViewer photoViewer = ((vi8) d68Var).a;
        Drawable[] drawableArr = PhotoViewer.f9;
        tpc tpcVar = photoViewer.G2;
        long S = tpcVar != null ? tpcVar.S() : 0L;
        for (Map.Entry entry : this.b.entrySet()) {
            voc vocVar = (voc) entry.getValue();
            if (vocVar.a == 11) {
                boolean z = !this.f && S >= vocVar.V && S < vocVar.W;
                View view = (View) entry.getKey();
                if ((view.getVisibility() == 0) != z) {
                    view.setVisibility(z ? 0 : 4);
                }
                if (z && (view instanceof mx3)) {
                    ((mx3) view).B(S);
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
        gd7 gd7Var = this.r;
        removeCallbacks(gd7Var);
        if (this.n) {
            postOnAnimation(gd7Var);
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
                voc vocVar = (voc) this.b.get(childAt);
                if (vocVar != null) {
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight3 = childAt.getMeasuredHeight();
                    if (childAt instanceof mx3) {
                        if (vocVar.A) {
                            i5 = ((int) (((vocVar.f / 2.0f) + vocVar.c) * measuredWidth)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (((vocVar.g / 2.0f) + vocVar.d) * measuredHeight2);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        } else {
                            i5 = ((int) (measuredWidth * vocVar.y)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (measuredHeight2 * vocVar.z);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        }
                        i6 = i7 - measuredHeight;
                    } else {
                        i5 = (int) (measuredWidth * vocVar.c);
                        i6 = (int) (measuredHeight2 * vocVar.d);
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
                voc vocVar = (voc) this.b.get(childAt);
                if (vocVar != null) {
                    if (childAt instanceof mx3) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(vocVar.q, TLObject.FLAG_30), 0);
                        float measuredWidth2 = vocVar.A ? (vocVar.f * getMeasuredWidth()) / vocVar.q : vocVar.v * ((vocVar.w * measuredWidth) / vocVar.q);
                        childAt.setScaleX(measuredWidth2);
                        childAt.setScaleY(measuredWidth2);
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (measuredWidth * vocVar.f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (measuredHeight * vocVar.g), TLObject.FLAG_30));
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

    public void setVideoPosition(d68 d68Var) {
        this.h = d68Var;
    }
}
