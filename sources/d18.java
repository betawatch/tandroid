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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d18 extends FrameLayout {
    public Bitmap a;
    public HashMap b;
    public boolean c;
    public BitmapDrawable d;
    public boolean e;
    public boolean f;
    public c18 h;
    public boolean n;
    public final ci6 r;

    public d18(Context context) {
        super(context);
        this.e = true;
        this.r = new ci6(this, (byte) 12);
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
    /* JADX WARN: Type inference failed for: r7v1, types: [android.view.View, android.widget.TextView, av3, b18, org.telegram.ui.Components.EditTextBoldCursor, su3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        vf0 vf0Var;
        ?? r2 = 0;
        this.n = false;
        ci6 ci6Var = this.r;
        removeCallbacks(ci6Var);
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
                    vf0 vf0Var2 = new vf0(getContext());
                    vf0Var2.setLayerNum(12);
                    vf0Var2.setAspectFit(true);
                    ImageReceiver imageReceiver = vf0Var2.getImageReceiver();
                    if (z) {
                        imageReceiver.A0 = true;
                        imageReceiver.y0 = r2;
                        if (z2) {
                            imageReceiver.k1 = new ig7((byte) 27);
                        }
                    }
                    imageReceiver.W(vo5.b(zlfVar.B), null, null, null, vo5.c(sc4.y(zlfVar.B.thumbs, 90, r2, null, r2), zlfVar.B), null, null, 0L, "webp", zlfVar.C, 1);
                    if ((zlfVar.b & 2) != 0) {
                        vf0Var2.setScaleX(-1.0f);
                    }
                    zlfVar.I = vf0Var2;
                    z4 = r2;
                    vf0Var = vf0Var2;
                } else if (b == 1 || b == 11) {
                    ?? b18Var = new b18(getContext(), r2);
                    b18Var.setBackgroundColor(r2);
                    b18Var.setPadding(pm.M(7.0f), pm.M(7.0f), pm.M(7.0f), pm.M(7.0f));
                    b18Var.setTextSize(r2, zlfVar.m);
                    b18Var.setTypeface(zlfVar.n.b());
                    SpannableString spannableString = new SpannableString(lw3.m(zlfVar.j, b18Var.getPaint().getFontMetricsInt(), r2, null, r2));
                    ArrayList arrayList2 = zlfVar.k;
                    int size2 = arrayList2.size();
                    int i3 = r2;
                    while (i3 < size2) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        ylf ylfVar = (ylf) obj;
                        pn pnVar = new pn(ylfVar.document_id, b18Var.getPaint().getFontMetricsInt());
                        int i4 = ylfVar.offset;
                        spannableString.setSpan(pnVar, i4, ylfVar.length + i4, 33);
                    }
                    iw3[] iw3VarArr = (iw3[]) spannableString.getSpans(0, spannableString.length(), iw3.class);
                    if (iw3VarArr != null) {
                        for (iw3 iw3Var : iw3VarArr) {
                            iw3Var.b = 0.85f;
                        }
                    }
                    b18Var.setText(spannableString);
                    b18Var.setGravity(17);
                    int i5 = zlfVar.p;
                    b18Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
                    int i6 = zlfVar.p;
                    if (i6 != 1) {
                        boolean z5 = md6.a0;
                        i = (i6 == 2 ? !z5 : z5) ? 3 : 2;
                    } else {
                        i = 4;
                    }
                    b18Var.setTextAlignment(i);
                    b18Var.setHorizontallyScrolling(false);
                    b18Var.setImeOptions(TLObject.FLAG_28);
                    b18Var.setFocusableInTouchMode(true);
                    b18Var.setEnabled(false);
                    b18Var.setInputType(b18Var.getInputType() | TLObject.FLAG_14);
                    b18Var.setBreakStrategy(0);
                    b18Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                    int i7 = zlfVar.l;
                    byte b2 = zlfVar.b;
                    if (b2 == 0) {
                        b18Var.setFrameColor(i7);
                        i7 = pm.B(zlfVar.l) >= 0.721f ? -16777216 : -1;
                    } else if (b2 == 1) {
                        b18Var.setFrameColor(pm.B(i7) >= 0.25f ? -1728053248 : -1711276033);
                    } else if (b2 == 2) {
                        b18Var.setFrameColor(pm.B(i7) >= 0.25f ? -16777216 : -1);
                    } else {
                        z4 = false;
                        b18Var.setFrameColor(0);
                        b18Var.setTextColor(i7);
                        b18Var.setCursorColor(i7);
                        b18Var.setHandlesColor(i7);
                        b18Var.setHighlightColor(eve.q1(0.4f, i7));
                        if (zlfVar.a == 11) {
                            b18Var.setMaxLines(3);
                            gd1.v(b18Var, zlfVar.b);
                            b18Var.setTallFrame(true);
                            b18Var.setSpokenWords(zlfVar.X);
                            b18Var.setVisibility(4);
                            this.n = true;
                        }
                        zlfVar.I = b18Var;
                        vf0Var = b18Var;
                    }
                    z4 = false;
                    b18Var.setTextColor(i7);
                    b18Var.setCursorColor(i7);
                    b18Var.setHandlesColor(i7);
                    b18Var.setHighlightColor(eve.q1(0.4f, i7));
                    if (zlfVar.a == 11) {
                    }
                    zlfVar.I = b18Var;
                    vf0Var = b18Var;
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
                view = vf0Var;
                if (view == null) {
                }
                i2++;
                r2 = z4;
            }
        }
        if (this.n && isAttachedToWindow()) {
            d();
            postOnAnimation(ci6Var);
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
        c18 c18Var;
        if (this.b == null || (c18Var = this.h) == null) {
            return;
        }
        PhotoViewer photoViewer = ((sc8) c18Var).a;
        Drawable[] drawableArr = PhotoViewer.m9;
        aof aofVar = photoViewer.J2;
        long S = aofVar != null ? aofVar.S() : 0L;
        for (Map.Entry entry : this.b.entrySet()) {
            zlf zlfVar = (zlf) entry.getValue();
            if (zlfVar.a == 11) {
                boolean z = !this.f && S >= zlfVar.V && S < zlfVar.W;
                View view = (View) entry.getKey();
                if ((view.getVisibility() == 0) != z) {
                    view.setVisibility(z ? 0 : 4);
                }
                if (z && (view instanceof av3)) {
                    ((av3) view).B(S);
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
        ci6 ci6Var = this.r;
        removeCallbacks(ci6Var);
        if (this.n) {
            postOnAnimation(ci6Var);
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
                    if (childAt instanceof av3) {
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
                    if (childAt instanceof av3) {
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

    public void setVideoPosition(c18 c18Var) {
        this.h = c18Var;
    }
}
