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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class h68 extends FrameLayout {
    public Bitmap a;
    public HashMap b;
    public boolean c;
    public BitmapDrawable d;
    public boolean e;
    public boolean f;
    public g68 h;
    public boolean n;
    public final jd7 r;

    public h68(Context context) {
        super(context);
        this.e = true;
        this.r = new jd7(this, (byte) 5);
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
    /* JADX WARN: Type inference failed for: r7v1, types: [android.view.View, android.widget.TextView, cx3, f68, nx3, org.telegram.ui.Components.EditTextBoldCursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        mf0 mf0Var;
        ?? r2 = 0;
        this.n = false;
        jd7 jd7Var = this.r;
        removeCallbacks(jd7Var);
        setClipChildren(z3);
        a();
        this.b = new HashMap();
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                zoc zocVar = (zoc) arrayList.get(i2);
                byte b = zocVar.a;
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
                            imageReceiver.h1 = new ss7((byte) 23);
                        }
                    }
                    imageReceiver.Y(vt5.b(zocVar.B), null, null, null, vt5.c(xf4.x(zocVar.B.thumbs, 90, r2, null, r2), zocVar.B), null, null, 0L, "webp", zocVar.C, 1);
                    if ((zocVar.b & 2) != 0) {
                        mf0Var2.setScaleX(-1.0f);
                    }
                    zocVar.I = mf0Var2;
                    z4 = r2;
                    mf0Var = mf0Var2;
                } else if (b == 1 || b == 11) {
                    ?? f68Var = new f68(getContext(), r2);
                    f68Var.setBackgroundColor(r2);
                    f68Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
                    f68Var.setTextSize(r2, zocVar.m);
                    f68Var.setTypeface(zocVar.n.b());
                    SpannableString spannableString = new SpannableString(ry3.m(zocVar.j, f68Var.getPaint().getFontMetricsInt(), r2, null, r2));
                    ArrayList arrayList2 = zocVar.k;
                    int size2 = arrayList2.size();
                    int i3 = r2;
                    while (i3 < size2) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        yoc yocVar = (yoc) obj;
                        bn bnVar = new bn(yocVar.document_id, f68Var.getPaint().getFontMetricsInt());
                        int i4 = yocVar.offset;
                        spannableString.setSpan(bnVar, i4, yocVar.length + i4, 33);
                    }
                    oy3[] oy3VarArr = (oy3[]) spannableString.getSpans(0, spannableString.length(), oy3.class);
                    if (oy3VarArr != null) {
                        for (oy3 oy3Var : oy3VarArr) {
                            oy3Var.b = 0.85f;
                        }
                    }
                    f68Var.setText(spannableString);
                    f68Var.setGravity(17);
                    int i5 = zocVar.p;
                    f68Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
                    int i6 = zocVar.p;
                    if (i6 != 1) {
                        boolean z5 = ki6.a0;
                        i = (i6 == 2 ? !z5 : z5) ? 3 : 2;
                    } else {
                        i = 4;
                    }
                    f68Var.setTextAlignment(i);
                    f68Var.setHorizontallyScrolling(false);
                    f68Var.setImeOptions(TLObject.FLAG_28);
                    f68Var.setFocusableInTouchMode(true);
                    f68Var.setEnabled(false);
                    f68Var.setInputType(f68Var.getInputType() | TLObject.FLAG_14);
                    f68Var.setBreakStrategy(0);
                    f68Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                    int i7 = zocVar.l;
                    byte b2 = zocVar.b;
                    if (b2 == 0) {
                        f68Var.setFrameColor(i7);
                        i7 = bm.B(zocVar.l) >= 0.721f ? -16777216 : -1;
                    } else if (b2 == 1) {
                        f68Var.setFrameColor(bm.B(i7) >= 0.25f ? -1728053248 : -1711276033);
                    } else if (b2 == 2) {
                        f68Var.setFrameColor(bm.B(i7) >= 0.25f ? -16777216 : -1);
                    } else {
                        z4 = false;
                        f68Var.setFrameColor(0);
                        f68Var.setTextColor(i7);
                        f68Var.setCursorColor(i7);
                        f68Var.setHandlesColor(i7);
                        f68Var.setHighlightColor(gyb.p1(0.4f, i7));
                        if (zocVar.a == 11) {
                            f68Var.setMaxLines(3);
                            yd1.v(f68Var, zocVar.b);
                            f68Var.setTallFrame(true);
                            f68Var.setSpokenWords(zocVar.X);
                            f68Var.setVisibility(4);
                            this.n = true;
                        }
                        zocVar.I = f68Var;
                        mf0Var = f68Var;
                    }
                    z4 = false;
                    f68Var.setTextColor(i7);
                    f68Var.setCursorColor(i7);
                    f68Var.setHandlesColor(i7);
                    f68Var.setHighlightColor(gyb.p1(0.4f, i7));
                    if (zocVar.a == 11) {
                    }
                    zocVar.I = f68Var;
                    mf0Var = f68Var;
                } else {
                    z4 = r2;
                    if (view == null) {
                        addView(view);
                        view.setRotation((float) (((-zocVar.e) / 3.141592653589793d) * 180.0d));
                        this.b.put(view, zocVar);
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
            postOnAnimation(jd7Var);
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
        g68 g68Var;
        if (this.b == null || (g68Var = this.h) == null) {
            return;
        }
        PhotoViewer photoViewer = ((yi8) g68Var).a;
        Drawable[] drawableArr = PhotoViewer.f9;
        xpc xpcVar = photoViewer.G2;
        long S = xpcVar != null ? xpcVar.S() : 0L;
        for (Map.Entry entry : this.b.entrySet()) {
            zoc zocVar = (zoc) entry.getValue();
            if (zocVar.a == 11) {
                boolean z = !this.f && S >= zocVar.V && S < zocVar.W;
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
        jd7 jd7Var = this.r;
        removeCallbacks(jd7Var);
        if (this.n) {
            postOnAnimation(jd7Var);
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
                zoc zocVar = (zoc) this.b.get(childAt);
                if (zocVar != null) {
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight3 = childAt.getMeasuredHeight();
                    if (childAt instanceof nx3) {
                        if (zocVar.A) {
                            i5 = ((int) (((zocVar.f / 2.0f) + zocVar.c) * measuredWidth)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (((zocVar.g / 2.0f) + zocVar.d) * measuredHeight2);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        } else {
                            i5 = ((int) (measuredWidth * zocVar.y)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (measuredHeight2 * zocVar.z);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        }
                        i6 = i7 - measuredHeight;
                    } else {
                        i5 = (int) (measuredWidth * zocVar.c);
                        i6 = (int) (measuredHeight2 * zocVar.d);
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
                zoc zocVar = (zoc) this.b.get(childAt);
                if (zocVar != null) {
                    if (childAt instanceof nx3) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(zocVar.q, TLObject.FLAG_30), 0);
                        float measuredWidth2 = zocVar.A ? (zocVar.f * getMeasuredWidth()) / zocVar.q : zocVar.v * ((zocVar.w * measuredWidth) / zocVar.q);
                        childAt.setScaleX(measuredWidth2);
                        childAt.setScaleY(measuredWidth2);
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (measuredWidth * zocVar.f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (measuredHeight * zocVar.g), TLObject.FLAG_30));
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

    public void setVideoPosition(g68 g68Var) {
        this.h = g68Var;
    }
}
