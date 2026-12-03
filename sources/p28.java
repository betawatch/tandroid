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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class p28 extends FrameLayout {
    public Bitmap a;
    public HashMap b;
    public boolean c;
    public BitmapDrawable d;
    public boolean e;
    public boolean f;
    public o28 h;
    public boolean n;
    public final z87 r;

    public p28(Context context) {
        super(context);
        this.e = true;
        this.r = new z87(this, (byte) 6);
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
    /* JADX WARN: Type inference failed for: r7v1, types: [android.view.View, android.widget.TextView, dw3, n28, org.telegram.ui.Components.EditTextBoldCursor, ow3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        int i;
        af0 af0Var;
        this.n = false;
        z87 z87Var = this.r;
        removeCallbacks(z87Var);
        setClipChildren(z3);
        a();
        this.b = new HashMap();
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                nkc nkcVar = (nkc) arrayList.get(i2);
                byte b = nkcVar.a;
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
                            imageReceiver.h1 = new rt7((byte) 17);
                        }
                    }
                    imageReceiver.Y(dr5.b(nkcVar.B), null, null, null, dr5.c(qe4.x(nkcVar.B.thumbs, 90, false, null, false), nkcVar.B), null, null, 0L, "webp", nkcVar.C, 1);
                    if ((nkcVar.b & 2) != 0) {
                        af0Var2.setScaleX(-1.0f);
                    }
                    nkcVar.I = af0Var2;
                    af0Var = af0Var2;
                } else {
                    if (b == 1 || b == 11) {
                        ?? n28Var = new n28(getContext(), (byte) 0);
                        n28Var.setBackgroundColor(0);
                        n28Var.setPadding(ol.M(7.0f), ol.M(7.0f), ol.M(7.0f), ol.M(7.0f));
                        n28Var.setTextSize(0, nkcVar.m);
                        n28Var.setTypeface(nkcVar.n.b());
                        SpannableString spannableString = new SpannableString(sx3.m(nkcVar.j, n28Var.getPaint().getFontMetricsInt(), false, null, 0));
                        ArrayList arrayList2 = nkcVar.k;
                        int size2 = arrayList2.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj = arrayList2.get(i3);
                            i3++;
                            mkc mkcVar = (mkc) obj;
                            om omVar = new om(mkcVar.document_id, n28Var.getPaint().getFontMetricsInt());
                            int i4 = mkcVar.offset;
                            spannableString.setSpan(omVar, i4, mkcVar.length + i4, 33);
                            arrayList2 = arrayList2;
                        }
                        px3[] px3VarArr = (px3[]) spannableString.getSpans(0, spannableString.length(), px3.class);
                        if (px3VarArr != null) {
                            for (px3 px3Var : px3VarArr) {
                                px3Var.b = 0.85f;
                            }
                        }
                        n28Var.setText(spannableString);
                        n28Var.setGravity(17);
                        int i5 = nkcVar.p;
                        n28Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
                        int i6 = nkcVar.p;
                        if (i6 != 1) {
                            boolean z4 = pf6.a0;
                            i = (i6 == 2 ? !z4 : z4) ? 3 : 2;
                        } else {
                            i = 4;
                        }
                        n28Var.setTextAlignment(i);
                        n28Var.setHorizontallyScrolling(false);
                        n28Var.setImeOptions(TLObject.FLAG_28);
                        n28Var.setFocusableInTouchMode(true);
                        n28Var.setEnabled(false);
                        n28Var.setInputType(n28Var.getInputType() | TLObject.FLAG_14);
                        n28Var.setBreakStrategy(0);
                        n28Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                        int i7 = nkcVar.l;
                        byte b2 = nkcVar.b;
                        if (b2 == 0) {
                            n28Var.setFrameColor(i7);
                            i7 = ol.B(nkcVar.l) >= 0.721f ? -16777216 : -1;
                        } else if (b2 == 1) {
                            n28Var.setFrameColor(ol.B(i7) >= 0.25f ? -1728053248 : -1711276033);
                        } else if (b2 == 2) {
                            n28Var.setFrameColor(ol.B(i7) >= 0.25f ? -16777216 : -1);
                        } else {
                            n28Var.setFrameColor(0);
                        }
                        n28Var.setTextColor(i7);
                        n28Var.setCursorColor(i7);
                        n28Var.setHandlesColor(i7);
                        n28Var.setHighlightColor(xtb.p1(0.4f, i7));
                        if (nkcVar.a == 11) {
                            n28Var.setMaxLines(3);
                            kd1.v(n28Var, nkcVar.b);
                            n28Var.setTallFrame(true);
                            n28Var.setSpokenWords(nkcVar.X);
                            n28Var.setVisibility(4);
                            this.n = true;
                        }
                        nkcVar.I = n28Var;
                        af0Var = n28Var;
                    }
                    if (view == null) {
                        addView(view);
                        view.setRotation((float) (((-nkcVar.e) / 3.141592653589793d) * 180.0d));
                        this.b.put(view, nkcVar);
                    }
                }
                view = af0Var;
                if (view == null) {
                }
            }
        }
        if (this.n && isAttachedToWindow()) {
            d();
            postOnAnimation(z87Var);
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
        o28 o28Var;
        if (this.b == null || (o28Var = this.h) == null) {
            return;
        }
        PhotoViewer photoViewer = ((gf8) o28Var).a;
        Drawable[] drawableArr = PhotoViewer.e9;
        mlc mlcVar = photoViewer.G2;
        long S = mlcVar != null ? mlcVar.S() : 0L;
        for (Map.Entry entry : this.b.entrySet()) {
            nkc nkcVar = (nkc) entry.getValue();
            if (nkcVar.a == 11) {
                boolean z = !this.f && S >= nkcVar.V && S < nkcVar.W;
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
        z87 z87Var = this.r;
        removeCallbacks(z87Var);
        if (this.n) {
            postOnAnimation(z87Var);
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
                nkc nkcVar = (nkc) this.b.get(childAt);
                if (nkcVar != null) {
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight3 = childAt.getMeasuredHeight();
                    if (childAt instanceof ow3) {
                        if (nkcVar.A) {
                            i5 = ((int) (((nkcVar.f / 2.0f) + nkcVar.c) * measuredWidth)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (((nkcVar.g / 2.0f) + nkcVar.d) * measuredHeight2);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        } else {
                            i5 = ((int) (measuredWidth * nkcVar.y)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (measuredHeight2 * nkcVar.z);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        }
                        i6 = i7 - measuredHeight;
                    } else {
                        i5 = (int) (measuredWidth * nkcVar.c);
                        i6 = (int) (measuredHeight2 * nkcVar.d);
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
                nkc nkcVar = (nkc) this.b.get(childAt);
                if (nkcVar != null) {
                    if (childAt instanceof ow3) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(nkcVar.q, TLObject.FLAG_30), 0);
                        float measuredWidth2 = nkcVar.A ? (nkcVar.f * getMeasuredWidth()) / nkcVar.q : nkcVar.v * ((nkcVar.w * measuredWidth) / nkcVar.q);
                        childAt.setScaleX(measuredWidth2);
                        childAt.setScaleY(measuredWidth2);
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (measuredWidth * nkcVar.f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (measuredHeight * nkcVar.g), TLObject.FLAG_30));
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

    public void setVideoPosition(o28 o28Var) {
        this.h = o28Var;
    }
}
