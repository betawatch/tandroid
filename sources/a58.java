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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class a58 extends FrameLayout {
    public Bitmap a;
    public HashMap b;
    public boolean c;
    public BitmapDrawable d;
    public boolean e;
    public boolean f;
    public z48 h;
    public boolean n;
    public final ic7 r;

    public a58(Context context) {
        super(context);
        this.e = true;
        this.r = new ic7(this, (byte) 5);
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
    /* JADX WARN: Type inference failed for: r7v1, types: [android.view.View, android.widget.TextView, mw3, org.telegram.ui.Components.EditTextBoldCursor, ww3, y48] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        lf0 lf0Var;
        ?? r2 = 0;
        this.n = false;
        ic7 ic7Var = this.r;
        removeCallbacks(ic7Var);
        setClipChildren(z3);
        a();
        this.b = new HashMap();
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                umc umcVar = (umc) arrayList.get(i2);
                byte b = umcVar.a;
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
                            imageReceiver.h1 = new mt7((byte) 22);
                        }
                    }
                    imageReceiver.Y(vs5.b(umcVar.B), null, null, null, vs5.c(gf4.x(umcVar.B.thumbs, 90, r2, null, r2), umcVar.B), null, null, 0L, "webp", umcVar.C, 1);
                    if ((umcVar.b & 2) != 0) {
                        lf0Var2.setScaleX(-1.0f);
                    }
                    umcVar.I = lf0Var2;
                    z4 = r2;
                    lf0Var = lf0Var2;
                } else if (b == 1 || b == 11) {
                    ?? y48Var = new y48(getContext(), r2);
                    y48Var.setBackgroundColor(r2);
                    y48Var.setPadding(am.M(7.0f), am.M(7.0f), am.M(7.0f), am.M(7.0f));
                    y48Var.setTextSize(r2, umcVar.m);
                    y48Var.setTypeface(umcVar.n.b());
                    SpannableString spannableString = new SpannableString(ay3.m(umcVar.j, y48Var.getPaint().getFontMetricsInt(), r2, null, r2));
                    ArrayList arrayList2 = umcVar.k;
                    int size2 = arrayList2.size();
                    int i3 = r2;
                    while (i3 < size2) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        tmc tmcVar = (tmc) obj;
                        an anVar = new an(tmcVar.document_id, y48Var.getPaint().getFontMetricsInt());
                        int i4 = tmcVar.offset;
                        spannableString.setSpan(anVar, i4, tmcVar.length + i4, 33);
                    }
                    xx3[] xx3VarArr = (xx3[]) spannableString.getSpans(0, spannableString.length(), xx3.class);
                    if (xx3VarArr != null) {
                        for (xx3 xx3Var : xx3VarArr) {
                            xx3Var.b = 0.85f;
                        }
                    }
                    y48Var.setText(spannableString);
                    y48Var.setGravity(17);
                    int i5 = umcVar.p;
                    y48Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
                    int i6 = umcVar.p;
                    if (i6 != 1) {
                        boolean z5 = jh6.a0;
                        i = (i6 == 2 ? !z5 : z5) ? 3 : 2;
                    } else {
                        i = 4;
                    }
                    y48Var.setTextAlignment(i);
                    y48Var.setHorizontallyScrolling(false);
                    y48Var.setImeOptions(TLObject.FLAG_28);
                    y48Var.setFocusableInTouchMode(true);
                    y48Var.setEnabled(false);
                    y48Var.setInputType(y48Var.getInputType() | TLObject.FLAG_14);
                    y48Var.setBreakStrategy(0);
                    y48Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                    int i7 = umcVar.l;
                    byte b2 = umcVar.b;
                    if (b2 == 0) {
                        y48Var.setFrameColor(i7);
                        i7 = am.B(umcVar.l) >= 0.721f ? -16777216 : -1;
                    } else if (b2 == 1) {
                        y48Var.setFrameColor(am.B(i7) >= 0.25f ? -1728053248 : -1711276033);
                    } else if (b2 == 2) {
                        y48Var.setFrameColor(am.B(i7) >= 0.25f ? -16777216 : -1);
                    } else {
                        z4 = false;
                        y48Var.setFrameColor(0);
                        y48Var.setTextColor(i7);
                        y48Var.setCursorColor(i7);
                        y48Var.setHandlesColor(i7);
                        y48Var.setHighlightColor(jwb.r1(0.4f, i7));
                        if (umcVar.a == 11) {
                            y48Var.setMaxLines(3);
                            vd1.v(y48Var, umcVar.b);
                            y48Var.setTallFrame(true);
                            y48Var.setSpokenWords(umcVar.X);
                            y48Var.setVisibility(4);
                            this.n = true;
                        }
                        umcVar.I = y48Var;
                        lf0Var = y48Var;
                    }
                    z4 = false;
                    y48Var.setTextColor(i7);
                    y48Var.setCursorColor(i7);
                    y48Var.setHandlesColor(i7);
                    y48Var.setHighlightColor(jwb.r1(0.4f, i7));
                    if (umcVar.a == 11) {
                    }
                    umcVar.I = y48Var;
                    lf0Var = y48Var;
                } else {
                    z4 = r2;
                    if (view == null) {
                        addView(view);
                        view.setRotation((float) (((-umcVar.e) / 3.141592653589793d) * 180.0d));
                        this.b.put(view, umcVar);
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
            postOnAnimation(ic7Var);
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
        z48 z48Var;
        if (this.b == null || (z48Var = this.h) == null) {
            return;
        }
        PhotoViewer photoViewer = ((rh8) z48Var).a;
        Drawable[] drawableArr = PhotoViewer.f9;
        tnc tncVar = photoViewer.G2;
        long S = tncVar != null ? tncVar.S() : 0L;
        for (Map.Entry entry : this.b.entrySet()) {
            umc umcVar = (umc) entry.getValue();
            if (umcVar.a == 11) {
                boolean z = !this.f && S >= umcVar.V && S < umcVar.W;
                View view = (View) entry.getKey();
                if ((view.getVisibility() == 0) != z) {
                    view.setVisibility(z ? 0 : 4);
                }
                if (z && (view instanceof ww3)) {
                    ((ww3) view).B(S);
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
        float max = Math.max(measuredWidth / am.M(120.0f), measuredHeight / am.M(120.0f));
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
        ic7 ic7Var = this.r;
        removeCallbacks(ic7Var);
        if (this.n) {
            postOnAnimation(ic7Var);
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
                umc umcVar = (umc) this.b.get(childAt);
                if (umcVar != null) {
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight3 = childAt.getMeasuredHeight();
                    if (childAt instanceof ww3) {
                        if (umcVar.A) {
                            i5 = ((int) (((umcVar.f / 2.0f) + umcVar.c) * measuredWidth)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (((umcVar.g / 2.0f) + umcVar.d) * measuredHeight2);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        } else {
                            i5 = ((int) (measuredWidth * umcVar.y)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (measuredHeight2 * umcVar.z);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        }
                        i6 = i7 - measuredHeight;
                    } else {
                        i5 = (int) (measuredWidth * umcVar.c);
                        i6 = (int) (measuredHeight2 * umcVar.d);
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
                umc umcVar = (umc) this.b.get(childAt);
                if (umcVar != null) {
                    if (childAt instanceof ww3) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(umcVar.q, TLObject.FLAG_30), 0);
                        float measuredWidth2 = umcVar.A ? (umcVar.f * getMeasuredWidth()) / umcVar.q : umcVar.v * ((umcVar.w * measuredWidth) / umcVar.q);
                        childAt.setScaleX(measuredWidth2);
                        childAt.setScaleY(measuredWidth2);
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (measuredWidth * umcVar.f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (measuredHeight * umcVar.g), TLObject.FLAG_30));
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

    public void setVideoPosition(z48 z48Var) {
        this.h = z48Var;
    }
}
