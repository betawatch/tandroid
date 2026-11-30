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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class u08 extends FrameLayout {
    public Bitmap a;
    public HashMap b;
    public boolean c;
    public BitmapDrawable d;
    public boolean e;
    public boolean f;
    public t08 h;
    public boolean n;
    public final wk7 r;

    public u08(Context context) {
        super(context);
        this.e = true;
        this.r = new wk7(this, (byte) 4);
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
    /* JADX WARN: Type inference failed for: r7v1, types: [android.view.View, android.widget.TextView, org.telegram.ui.Components.EditTextBoldCursor, pu3, s08, wu3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        de0 de0Var;
        ?? r2 = 0;
        this.n = false;
        wk7 wk7Var = this.r;
        removeCallbacks(wk7Var);
        setClipChildren(z3);
        a();
        this.b = new HashMap();
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                lic licVar = (lic) arrayList.get(i2);
                byte b = licVar.a;
                View view = null;
                if (b == 0) {
                    de0 de0Var2 = new de0(getContext());
                    de0Var2.setLayerNum(12);
                    de0Var2.setAspectFit(true);
                    ImageReceiver imageReceiver = de0Var2.getImageReceiver();
                    if (z) {
                        imageReceiver.x0 = true;
                        imageReceiver.v0 = r2;
                        if (z2) {
                            imageReceiver.h1 = new xr7((byte) 18);
                        }
                    }
                    imageReceiver.Y(mp5.b(licVar.B), null, null, null, mp5.c(zc4.x(licVar.B.thumbs, 90, r2, null, r2), licVar.B), null, null, 0L, "webp", licVar.C, 1);
                    if ((licVar.b & 2) != 0) {
                        de0Var2.setScaleX(-1.0f);
                    }
                    licVar.I = de0Var2;
                    z4 = r2;
                    de0Var = de0Var2;
                } else if (b == 1 || b == 11) {
                    ?? s08Var = new s08(getContext(), r2);
                    s08Var.setBackgroundColor(r2);
                    s08Var.setPadding(hl.M(7.0f), hl.M(7.0f), hl.M(7.0f), hl.M(7.0f));
                    s08Var.setTextSize(r2, licVar.m);
                    s08Var.setTypeface(licVar.n.b());
                    SpannableString spannableString = new SpannableString(bw3.m(licVar.j, s08Var.getPaint().getFontMetricsInt(), r2, null, r2));
                    ArrayList arrayList2 = licVar.k;
                    int size2 = arrayList2.size();
                    int i3 = r2;
                    while (i3 < size2) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        kic kicVar = (kic) obj;
                        hm hmVar = new hm(kicVar.document_id, s08Var.getPaint().getFontMetricsInt());
                        int i4 = kicVar.offset;
                        spannableString.setSpan(hmVar, i4, kicVar.length + i4, 33);
                    }
                    yv3[] yv3VarArr = (yv3[]) spannableString.getSpans(0, spannableString.length(), yv3.class);
                    if (yv3VarArr != null) {
                        for (yv3 yv3Var : yv3VarArr) {
                            yv3Var.b = 0.85f;
                        }
                    }
                    s08Var.setText(spannableString);
                    s08Var.setGravity(17);
                    int i5 = licVar.p;
                    s08Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
                    int i6 = licVar.p;
                    if (i6 != 1) {
                        boolean z5 = xd6.a0;
                        i = (i6 == 2 ? !z5 : z5) ? 3 : 2;
                    } else {
                        i = 4;
                    }
                    s08Var.setTextAlignment(i);
                    s08Var.setHorizontallyScrolling(false);
                    s08Var.setImeOptions(TLObject.FLAG_28);
                    s08Var.setFocusableInTouchMode(true);
                    s08Var.setEnabled(false);
                    s08Var.setInputType(s08Var.getInputType() | TLObject.FLAG_14);
                    s08Var.setBreakStrategy(0);
                    s08Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                    int i7 = licVar.l;
                    byte b2 = licVar.b;
                    if (b2 == 0) {
                        s08Var.setFrameColor(i7);
                        i7 = hl.B(licVar.l) >= 0.721f ? -16777216 : -1;
                    } else if (b2 == 1) {
                        s08Var.setFrameColor(hl.B(i7) >= 0.25f ? -1728053248 : -1711276033);
                    } else if (b2 == 2) {
                        s08Var.setFrameColor(hl.B(i7) >= 0.25f ? -16777216 : -1);
                    } else {
                        z4 = false;
                        s08Var.setFrameColor(0);
                        s08Var.setTextColor(i7);
                        s08Var.setCursorColor(i7);
                        s08Var.setHandlesColor(i7);
                        s08Var.setHighlightColor(xrb.p1(0.4f, i7));
                        if (licVar.a == 11) {
                            s08Var.setMaxLines(3);
                            nc1.v(s08Var, licVar.b);
                            s08Var.setTallFrame(true);
                            s08Var.setSpokenWords(licVar.X);
                            s08Var.setVisibility(4);
                            this.n = true;
                        }
                        licVar.I = s08Var;
                        de0Var = s08Var;
                    }
                    z4 = false;
                    s08Var.setTextColor(i7);
                    s08Var.setCursorColor(i7);
                    s08Var.setHandlesColor(i7);
                    s08Var.setHighlightColor(xrb.p1(0.4f, i7));
                    if (licVar.a == 11) {
                    }
                    licVar.I = s08Var;
                    de0Var = s08Var;
                } else {
                    z4 = r2;
                    if (view == null) {
                        addView(view);
                        view.setRotation((float) (((-licVar.e) / 3.141592653589793d) * 180.0d));
                        this.b.put(view, licVar);
                    }
                    i2++;
                    r2 = z4;
                }
                view = de0Var;
                if (view == null) {
                }
                i2++;
                r2 = z4;
            }
        }
        if (this.n && isAttachedToWindow()) {
            d();
            postOnAnimation(wk7Var);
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
        t08 t08Var;
        if (this.b == null || (t08Var = this.h) == null) {
            return;
        }
        PhotoViewer photoViewer = ((md8) t08Var).a;
        Drawable[] drawableArr = PhotoViewer.e9;
        jjc jjcVar = photoViewer.G2;
        long S = jjcVar != null ? jjcVar.S() : 0L;
        for (Map.Entry entry : this.b.entrySet()) {
            lic licVar = (lic) entry.getValue();
            if (licVar.a == 11) {
                boolean z = !this.f && S >= licVar.V && S < licVar.W;
                View view = (View) entry.getKey();
                if ((view.getVisibility() == 0) != z) {
                    view.setVisibility(z ? 0 : 4);
                }
                if (z && (view instanceof wu3)) {
                    ((wu3) view).A(S);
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
        float max = Math.max(measuredWidth / hl.M(120.0f), measuredHeight / hl.M(120.0f));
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
        wk7 wk7Var = this.r;
        removeCallbacks(wk7Var);
        if (this.n) {
            postOnAnimation(wk7Var);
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
                lic licVar = (lic) this.b.get(childAt);
                if (licVar != null) {
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight3 = childAt.getMeasuredHeight();
                    if (childAt instanceof wu3) {
                        if (licVar.A) {
                            i5 = ((int) (((licVar.f / 2.0f) + licVar.c) * measuredWidth)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (((licVar.g / 2.0f) + licVar.d) * measuredHeight2);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        } else {
                            i5 = ((int) (measuredWidth * licVar.y)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (measuredHeight2 * licVar.z);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        }
                        i6 = i7 - measuredHeight;
                    } else {
                        i5 = (int) (measuredWidth * licVar.c);
                        i6 = (int) (measuredHeight2 * licVar.d);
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
                lic licVar = (lic) this.b.get(childAt);
                if (licVar != null) {
                    if (childAt instanceof wu3) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(licVar.q, TLObject.FLAG_30), 0);
                        float measuredWidth2 = licVar.A ? (licVar.f * getMeasuredWidth()) / licVar.q : licVar.v * ((licVar.w * measuredWidth) / licVar.q);
                        childAt.setScaleX(measuredWidth2);
                        childAt.setScaleY(measuredWidth2);
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (measuredWidth * licVar.f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (measuredHeight * licVar.g), TLObject.FLAG_30));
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

    public void setVideoPosition(t08 t08Var) {
        this.h = t08Var;
    }
}
