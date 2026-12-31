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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class t38 extends FrameLayout {
    public Bitmap a;
    public HashMap b;
    public boolean c;
    public BitmapDrawable d;
    public boolean e;
    public boolean f;
    public s38 h;
    public boolean n;
    public final js6 r;

    public t38(Context context) {
        super(context);
        this.e = true;
        this.r = new js6(this, (byte) 9);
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
    /* JADX WARN: Type inference failed for: r7v1, types: [android.view.View, android.widget.TextView, bw3, kw3, org.telegram.ui.Components.EditTextBoldCursor, r38] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        wf0 wf0Var;
        ?? r2 = 0;
        this.n = false;
        js6 js6Var = this.r;
        removeCallbacks(js6Var);
        setClipChildren(z3);
        a();
        this.b = new HashMap();
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                zlf zlfVar = (zlf) arrayList.get(i2);
                byte b = zlfVar.a;
                View view = null;
                if (b == 0) {
                    wf0 wf0Var2 = new wf0(getContext());
                    wf0Var2.setLayerNum(12);
                    wf0Var2.setAspectFit(true);
                    ImageReceiver imageReceiver = wf0Var2.getImageReceiver();
                    if (z) {
                        imageReceiver.A0 = true;
                        imageReceiver.y0 = r2;
                        if (z2) {
                            imageReceiver.k1 = new xi7((byte) 27);
                        }
                    }
                    imageReceiver.W(tq5.c(zlfVar.B), null, null, null, tq5.d(le4.y(zlfVar.B.thumbs, 90, r2, null, r2), zlfVar.B), null, null, 0L, "webp", zlfVar.C, 1);
                    if ((zlfVar.b & 2) != 0) {
                        wf0Var2.setScaleX(-1.0f);
                    }
                    zlfVar.I = wf0Var2;
                    z4 = r2;
                    wf0Var = wf0Var2;
                } else if (b == 1 || b == 11) {
                    ?? r38Var = new r38(getContext(), r2);
                    r38Var.setBackgroundColor(r2);
                    r38Var.setPadding(pm.M(7.0f), pm.M(7.0f), pm.M(7.0f), pm.M(7.0f));
                    r38Var.setTextSize(r2, zlfVar.m);
                    r38Var.setTypeface(zlfVar.n.b());
                    SpannableString spannableString = new SpannableString(wx3.m(zlfVar.j, r38Var.getPaint().getFontMetricsInt(), r2, null, r2));
                    ArrayList arrayList2 = zlfVar.k;
                    int size2 = arrayList2.size();
                    int i3 = r2;
                    while (i3 < size2) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        ylf ylfVar = (ylf) obj;
                        pn pnVar = new pn(ylfVar.document_id, r38Var.getPaint().getFontMetricsInt());
                        int i4 = ylfVar.offset;
                        spannableString.setSpan(pnVar, i4, ylfVar.length + i4, 33);
                    }
                    tx3[] tx3VarArr = (tx3[]) spannableString.getSpans(0, spannableString.length(), tx3.class);
                    if (tx3VarArr != null) {
                        for (tx3 tx3Var : tx3VarArr) {
                            tx3Var.b = 0.85f;
                        }
                    }
                    r38Var.setText(spannableString);
                    r38Var.setGravity(17);
                    int i5 = zlfVar.p;
                    r38Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
                    int i6 = zlfVar.p;
                    if (i6 != 1) {
                        boolean z5 = rf6.a0;
                        i = (i6 == 2 ? !z5 : z5) ? 3 : 2;
                    } else {
                        i = 4;
                    }
                    r38Var.setTextAlignment(i);
                    r38Var.setHorizontallyScrolling(false);
                    r38Var.setImeOptions(TLObject.FLAG_28);
                    r38Var.setFocusableInTouchMode(true);
                    r38Var.setEnabled(false);
                    r38Var.setInputType(r38Var.getInputType() | TLObject.FLAG_14);
                    r38Var.setBreakStrategy(0);
                    r38Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                    int i7 = zlfVar.l;
                    byte b2 = zlfVar.b;
                    if (b2 == 0) {
                        r38Var.setFrameColor(i7);
                        i7 = pm.B(zlfVar.l) >= 0.721f ? -16777216 : -1;
                    } else if (b2 == 1) {
                        r38Var.setFrameColor(pm.B(i7) >= 0.25f ? -1728053248 : -1711276033);
                    } else if (b2 == 2) {
                        r38Var.setFrameColor(pm.B(i7) >= 0.25f ? -16777216 : -1);
                    } else {
                        z4 = false;
                        r38Var.setFrameColor(0);
                        r38Var.setTextColor(i7);
                        r38Var.setCursorColor(i7);
                        r38Var.setHandlesColor(i7);
                        r38Var.setHighlightColor(ave.q1(0.4f, i7));
                        if (zlfVar.a == 11) {
                            r38Var.setMaxLines(3);
                            md1.v(r38Var, zlfVar.b);
                            r38Var.setTallFrame(true);
                            r38Var.setSpokenWords(zlfVar.X);
                            r38Var.setVisibility(4);
                            this.n = true;
                        }
                        zlfVar.I = r38Var;
                        wf0Var = r38Var;
                    }
                    z4 = false;
                    r38Var.setTextColor(i7);
                    r38Var.setCursorColor(i7);
                    r38Var.setHandlesColor(i7);
                    r38Var.setHighlightColor(ave.q1(0.4f, i7));
                    if (zlfVar.a == 11) {
                    }
                    zlfVar.I = r38Var;
                    wf0Var = r38Var;
                } else {
                    z4 = r2;
                    if (view == null) {
                        addView(view);
                        view.setRotation((float) (((-zlfVar.e) / 3.141592653589793d) * 180.0d));
                        this.b.put(view, zlfVar);
                    }
                    i2++;
                    r2 = z4;
                }
                view = wf0Var;
                if (view == null) {
                }
                i2++;
                r2 = z4;
            }
        }
        if (this.n && isAttachedToWindow()) {
            d();
            postOnAnimation(js6Var);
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
        s38 s38Var;
        if (this.b == null || (s38Var = this.h) == null) {
            return;
        }
        PhotoViewer photoViewer = ((lf8) s38Var).a;
        Drawable[] drawableArr = PhotoViewer.m9;
        bof bofVar = photoViewer.J2;
        long S = bofVar != null ? bofVar.S() : 0L;
        for (Map.Entry entry : this.b.entrySet()) {
            zlf zlfVar = (zlf) entry.getValue();
            if (zlfVar.a == 11) {
                boolean z = !this.f && S >= zlfVar.V && S < zlfVar.W;
                View view = (View) entry.getKey();
                if ((view.getVisibility() == 0) != z) {
                    view.setVisibility(z ? 0 : 4);
                }
                if (z && (view instanceof kw3)) {
                    ((kw3) view).B(S);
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
        float max = Math.max(measuredWidth / pm.M(120.0f), measuredHeight / pm.M(120.0f));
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
        js6 js6Var = this.r;
        removeCallbacks(js6Var);
        if (this.n) {
            postOnAnimation(js6Var);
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
                zlf zlfVar = (zlf) this.b.get(childAt);
                if (zlfVar != null) {
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight3 = childAt.getMeasuredHeight();
                    if (childAt instanceof kw3) {
                        if (zlfVar.A) {
                            i5 = ((int) (((zlfVar.f / 2.0f) + zlfVar.c) * measuredWidth)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (((zlfVar.g / 2.0f) + zlfVar.d) * measuredHeight2);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        } else {
                            i5 = ((int) (measuredWidth * zlfVar.y)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (measuredHeight2 * zlfVar.z);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        }
                        i6 = i7 - measuredHeight;
                    } else {
                        i5 = (int) (measuredWidth * zlfVar.c);
                        i6 = (int) (measuredHeight2 * zlfVar.d);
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
                zlf zlfVar = (zlf) this.b.get(childAt);
                if (zlfVar != null) {
                    if (childAt instanceof kw3) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(zlfVar.q, TLObject.FLAG_30), 0);
                        float measuredWidth2 = zlfVar.A ? (zlfVar.f * getMeasuredWidth()) / zlfVar.q : zlfVar.v * ((zlfVar.w * measuredWidth) / zlfVar.q);
                        childAt.setScaleX(measuredWidth2);
                        childAt.setScaleY(measuredWidth2);
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (measuredWidth * zlfVar.f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (measuredHeight * zlfVar.g), TLObject.FLAG_30));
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

    public void setVideoPosition(s38 s38Var) {
        this.h = s38Var;
    }
}
