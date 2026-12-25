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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kd8 extends FrameLayout {
    public Bitmap a;
    public HashMap b;
    public boolean c;
    public BitmapDrawable d;
    public boolean e;
    public boolean f;
    public jd8 h;
    public boolean n;
    public final vj7 r;

    public kd8(Context context) {
        super(context);
        this.e = true;
        this.r = new vj7(this, (byte) 5);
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
    /* JADX WARN: Type inference failed for: r7v1, types: [android.view.View, android.widget.TextView, f14, id8, org.telegram.ui.Components.EditTextBoldCursor, v04] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        yg0 yg0Var;
        ?? r2 = 0;
        this.n = false;
        vj7 vj7Var = this.r;
        removeCallbacks(vj7Var);
        setClipChildren(z3);
        a();
        this.b = new HashMap();
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                zyc zycVar = (zyc) arrayList.get(i2);
                byte b = zycVar.a;
                View view = null;
                if (b == 0) {
                    yg0 yg0Var2 = new yg0(getContext());
                    yg0Var2.setLayerNum(12);
                    yg0Var2.setAspectFit(true);
                    ImageReceiver imageReceiver = yg0Var2.getImageReceiver();
                    if (z) {
                        imageReceiver.A0 = true;
                        imageReceiver.y0 = r2;
                        if (z2) {
                            imageReceiver.k1 = new rs7((byte) 28);
                        }
                    }
                    imageReceiver.X(tz5.b(zycVar.B), null, null, null, tz5.c(mk4.y(zycVar.B.thumbs, 90, r2, null, r2), zycVar.B), null, null, 0L, "webp", zycVar.C, 1);
                    if ((zycVar.b & 2) != 0) {
                        yg0Var2.setScaleX(-1.0f);
                    }
                    zycVar.I = yg0Var2;
                    z4 = r2;
                    yg0Var = yg0Var2;
                } else if (b == 1 || b == 11) {
                    ?? id8Var = new id8(getContext(), r2);
                    id8Var.setBackgroundColor(r2);
                    id8Var.setPadding(cn.M(7.0f), cn.M(7.0f), cn.M(7.0f), cn.M(7.0f));
                    id8Var.setTextSize(r2, zycVar.m);
                    id8Var.setTypeface(zycVar.n.b());
                    SpannableString spannableString = new SpannableString(s24.m(zycVar.j, id8Var.getPaint().getFontMetricsInt(), r2, null, r2));
                    ArrayList arrayList2 = zycVar.k;
                    int size2 = arrayList2.size();
                    int i3 = r2;
                    while (i3 < size2) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        yyc yycVar = (yyc) obj;
                        co coVar = new co(yycVar.document_id, id8Var.getPaint().getFontMetricsInt());
                        int i4 = yycVar.offset;
                        spannableString.setSpan(coVar, i4, yycVar.length + i4, 33);
                    }
                    p24[] p24VarArr = (p24[]) spannableString.getSpans(0, spannableString.length(), p24.class);
                    if (p24VarArr != null) {
                        for (p24 p24Var : p24VarArr) {
                            p24Var.b = 0.85f;
                        }
                    }
                    id8Var.setText(spannableString);
                    id8Var.setGravity(17);
                    int i5 = zycVar.p;
                    id8Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
                    int i6 = zycVar.p;
                    if (i6 != 1) {
                        boolean z5 = uo6.a0;
                        i = (i6 == 2 ? !z5 : z5) ? 3 : 2;
                    } else {
                        i = 4;
                    }
                    id8Var.setTextAlignment(i);
                    id8Var.setHorizontallyScrolling(false);
                    id8Var.setImeOptions(TLObject.FLAG_28);
                    id8Var.setFocusableInTouchMode(true);
                    id8Var.setEnabled(false);
                    id8Var.setInputType(id8Var.getInputType() | TLObject.FLAG_14);
                    id8Var.setBreakStrategy(0);
                    id8Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                    int i7 = zycVar.l;
                    byte b2 = zycVar.b;
                    if (b2 == 0) {
                        id8Var.setFrameColor(i7);
                        i7 = cn.B(zycVar.l) >= 0.721f ? -16777216 : -1;
                    } else if (b2 == 1) {
                        id8Var.setFrameColor(cn.B(i7) >= 0.25f ? -1728053248 : -1711276033);
                    } else if (b2 == 2) {
                        id8Var.setFrameColor(cn.B(i7) >= 0.25f ? -16777216 : -1);
                    } else {
                        z4 = false;
                        id8Var.setFrameColor(0);
                        id8Var.setTextColor(i7);
                        id8Var.setCursorColor(i7);
                        id8Var.setHandlesColor(i7);
                        id8Var.setHighlightColor(d7c.q1(0.4f, i7));
                        if (zycVar.a == 11) {
                            id8Var.setMaxLines(3);
                            nf1.v(id8Var, zycVar.b);
                            id8Var.setTallFrame(true);
                            id8Var.setSpokenWords(zycVar.X);
                            id8Var.setVisibility(4);
                            this.n = true;
                        }
                        zycVar.I = id8Var;
                        yg0Var = id8Var;
                    }
                    z4 = false;
                    id8Var.setTextColor(i7);
                    id8Var.setCursorColor(i7);
                    id8Var.setHandlesColor(i7);
                    id8Var.setHighlightColor(d7c.q1(0.4f, i7));
                    if (zycVar.a == 11) {
                    }
                    zycVar.I = id8Var;
                    yg0Var = id8Var;
                } else {
                    z4 = r2;
                    if (view == null) {
                        addView(view);
                        view.setRotation((float) (((-zycVar.e) / 3.141592653589793d) * 180.0d));
                        this.b.put(view, zycVar);
                    }
                    i2++;
                    r2 = z4;
                }
                view = yg0Var;
                if (view == null) {
                }
                i2++;
                r2 = z4;
            }
        }
        if (this.n && isAttachedToWindow()) {
            d();
            postOnAnimation(vj7Var);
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
        jd8 jd8Var;
        if (this.b == null || (jd8Var = this.h) == null) {
            return;
        }
        PhotoViewer photoViewer = ((cq8) jd8Var).a;
        Drawable[] drawableArr = PhotoViewer.i9;
        a1d a1dVar = photoViewer.J2;
        long S = a1dVar != null ? a1dVar.S() : 0L;
        for (Map.Entry entry : this.b.entrySet()) {
            zyc zycVar = (zyc) entry.getValue();
            if (zycVar.a == 11) {
                boolean z = !this.f && S >= zycVar.V && S < zycVar.W;
                View view = (View) entry.getKey();
                if ((view.getVisibility() == 0) != z) {
                    view.setVisibility(z ? 0 : 4);
                }
                if (z && (view instanceof f14)) {
                    ((f14) view).B(S);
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
        float max = Math.max(measuredWidth / cn.M(120.0f), measuredHeight / cn.M(120.0f));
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
        vj7 vj7Var = this.r;
        removeCallbacks(vj7Var);
        if (this.n) {
            postOnAnimation(vj7Var);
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
                zyc zycVar = (zyc) this.b.get(childAt);
                if (zycVar != null) {
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight3 = childAt.getMeasuredHeight();
                    if (childAt instanceof f14) {
                        if (zycVar.A) {
                            i5 = ((int) (((zycVar.f / 2.0f) + zycVar.c) * measuredWidth)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (((zycVar.g / 2.0f) + zycVar.d) * measuredHeight2);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        } else {
                            i5 = ((int) (measuredWidth * zycVar.y)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (measuredHeight2 * zycVar.z);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        }
                        i6 = i7 - measuredHeight;
                    } else {
                        i5 = (int) (measuredWidth * zycVar.c);
                        i6 = (int) (measuredHeight2 * zycVar.d);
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
                zyc zycVar = (zyc) this.b.get(childAt);
                if (zycVar != null) {
                    if (childAt instanceof f14) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(zycVar.q, TLObject.FLAG_30), 0);
                        float measuredWidth2 = zycVar.A ? (zycVar.f * getMeasuredWidth()) / zycVar.q : zycVar.v * ((zycVar.w * measuredWidth) / zycVar.q);
                        childAt.setScaleX(measuredWidth2);
                        childAt.setScaleY(measuredWidth2);
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (measuredWidth * zycVar.f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (measuredHeight * zycVar.g), TLObject.FLAG_30));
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

    public void setVideoPosition(jd8 jd8Var) {
        this.h = jd8Var;
    }
}
