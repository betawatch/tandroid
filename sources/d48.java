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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d48 extends FrameLayout {
    public Bitmap a;
    public HashMap b;
    public boolean c;
    public BitmapDrawable d;
    public boolean e;
    public boolean f;
    public c48 h;
    public boolean n;
    public final q97 r;

    public d48(Context context) {
        super(context);
        this.e = true;
        this.r = new q97(this, (byte) 6);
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
    /* JADX WARN: Type inference failed for: r7v1, types: [android.view.View, android.widget.TextView, b48, jw3, org.telegram.ui.Components.EditTextBoldCursor, uw3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        gf0 gf0Var;
        ?? r2 = 0;
        this.n = false;
        q97 q97Var = this.r;
        removeCallbacks(q97Var);
        setClipChildren(z3);
        a();
        this.b = new HashMap();
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                jmc jmcVar = (jmc) arrayList.get(i2);
                byte b = jmcVar.a;
                View view = null;
                if (b == 0) {
                    gf0 gf0Var2 = new gf0(getContext());
                    gf0Var2.setLayerNum(12);
                    gf0Var2.setAspectFit(true);
                    ImageReceiver imageReceiver = gf0Var2.getImageReceiver();
                    if (z) {
                        imageReceiver.x0 = true;
                        imageReceiver.v0 = r2;
                        if (z2) {
                            imageReceiver.h1 = new ts7((byte) 22);
                        }
                    }
                    imageReceiver.Y(sr5.b(jmcVar.B), null, null, null, sr5.c(df4.x(jmcVar.B.thumbs, 90, r2, null, r2), jmcVar.B), null, null, 0L, "webp", jmcVar.C, 1);
                    if ((jmcVar.b & 2) != 0) {
                        gf0Var2.setScaleX(-1.0f);
                    }
                    jmcVar.I = gf0Var2;
                    z4 = r2;
                    gf0Var = gf0Var2;
                } else if (b == 1 || b == 11) {
                    ?? b48Var = new b48(getContext(), r2);
                    b48Var.setBackgroundColor(r2);
                    b48Var.setPadding(ul.M(7.0f), ul.M(7.0f), ul.M(7.0f), ul.M(7.0f));
                    b48Var.setTextSize(r2, jmcVar.m);
                    b48Var.setTypeface(jmcVar.n.b());
                    SpannableString spannableString = new SpannableString(yx3.m(jmcVar.j, b48Var.getPaint().getFontMetricsInt(), r2, null, r2));
                    ArrayList arrayList2 = jmcVar.k;
                    int size2 = arrayList2.size();
                    int i3 = r2;
                    while (i3 < size2) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        imc imcVar = (imc) obj;
                        um umVar = new um(imcVar.document_id, b48Var.getPaint().getFontMetricsInt());
                        int i4 = imcVar.offset;
                        spannableString.setSpan(umVar, i4, imcVar.length + i4, 33);
                    }
                    vx3[] vx3VarArr = (vx3[]) spannableString.getSpans(0, spannableString.length(), vx3.class);
                    if (vx3VarArr != null) {
                        for (vx3 vx3Var : vx3VarArr) {
                            vx3Var.b = 0.85f;
                        }
                    }
                    b48Var.setText(spannableString);
                    b48Var.setGravity(17);
                    int i5 = jmcVar.p;
                    b48Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
                    int i6 = jmcVar.p;
                    if (i6 != 1) {
                        boolean z5 = fg6.a0;
                        i = (i6 == 2 ? !z5 : z5) ? 3 : 2;
                    } else {
                        i = 4;
                    }
                    b48Var.setTextAlignment(i);
                    b48Var.setHorizontallyScrolling(false);
                    b48Var.setImeOptions(TLObject.FLAG_28);
                    b48Var.setFocusableInTouchMode(true);
                    b48Var.setEnabled(false);
                    b48Var.setInputType(b48Var.getInputType() | TLObject.FLAG_14);
                    b48Var.setBreakStrategy(0);
                    b48Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                    int i7 = jmcVar.l;
                    byte b2 = jmcVar.b;
                    if (b2 == 0) {
                        b48Var.setFrameColor(i7);
                        i7 = ul.B(jmcVar.l) >= 0.721f ? -16777216 : -1;
                    } else if (b2 == 1) {
                        b48Var.setFrameColor(ul.B(i7) >= 0.25f ? -1728053248 : -1711276033);
                    } else if (b2 == 2) {
                        b48Var.setFrameColor(ul.B(i7) >= 0.25f ? -16777216 : -1);
                    } else {
                        z4 = false;
                        b48Var.setFrameColor(0);
                        b48Var.setTextColor(i7);
                        b48Var.setCursorColor(i7);
                        b48Var.setHandlesColor(i7);
                        b48Var.setHighlightColor(svb.r1(0.4f, i7));
                        if (jmcVar.a == 11) {
                            b48Var.setMaxLines(3);
                            qd1.v(b48Var, jmcVar.b);
                            b48Var.setTallFrame(true);
                            b48Var.setSpokenWords(jmcVar.X);
                            b48Var.setVisibility(4);
                            this.n = true;
                        }
                        jmcVar.I = b48Var;
                        gf0Var = b48Var;
                    }
                    z4 = false;
                    b48Var.setTextColor(i7);
                    b48Var.setCursorColor(i7);
                    b48Var.setHandlesColor(i7);
                    b48Var.setHighlightColor(svb.r1(0.4f, i7));
                    if (jmcVar.a == 11) {
                    }
                    jmcVar.I = b48Var;
                    gf0Var = b48Var;
                } else {
                    z4 = r2;
                    if (view == null) {
                        addView(view);
                        view.setRotation((float) (((-jmcVar.e) / 3.141592653589793d) * 180.0d));
                        this.b.put(view, jmcVar);
                    }
                    i2++;
                    r2 = z4;
                }
                view = gf0Var;
                if (view == null) {
                }
                i2++;
                r2 = z4;
            }
        }
        if (this.n && isAttachedToWindow()) {
            d();
            postOnAnimation(q97Var);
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
        c48 c48Var;
        if (this.b == null || (c48Var = this.h) == null) {
            return;
        }
        PhotoViewer photoViewer = ((vg8) c48Var).a;
        Drawable[] drawableArr = PhotoViewer.e9;
        inc incVar = photoViewer.G2;
        long S = incVar != null ? incVar.S() : 0L;
        for (Map.Entry entry : this.b.entrySet()) {
            jmc jmcVar = (jmc) entry.getValue();
            if (jmcVar.a == 11) {
                boolean z = !this.f && S >= jmcVar.V && S < jmcVar.W;
                View view = (View) entry.getKey();
                if ((view.getVisibility() == 0) != z) {
                    view.setVisibility(z ? 0 : 4);
                }
                if (z && (view instanceof uw3)) {
                    ((uw3) view).B(S);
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
        float max = Math.max(measuredWidth / ul.M(120.0f), measuredHeight / ul.M(120.0f));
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
        q97 q97Var = this.r;
        removeCallbacks(q97Var);
        if (this.n) {
            postOnAnimation(q97Var);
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
                jmc jmcVar = (jmc) this.b.get(childAt);
                if (jmcVar != null) {
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight3 = childAt.getMeasuredHeight();
                    if (childAt instanceof uw3) {
                        if (jmcVar.A) {
                            i5 = ((int) (((jmcVar.f / 2.0f) + jmcVar.c) * measuredWidth)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (((jmcVar.g / 2.0f) + jmcVar.d) * measuredHeight2);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        } else {
                            i5 = ((int) (measuredWidth * jmcVar.y)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (measuredHeight2 * jmcVar.z);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        }
                        i6 = i7 - measuredHeight;
                    } else {
                        i5 = (int) (measuredWidth * jmcVar.c);
                        i6 = (int) (measuredHeight2 * jmcVar.d);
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
                jmc jmcVar = (jmc) this.b.get(childAt);
                if (jmcVar != null) {
                    if (childAt instanceof uw3) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(jmcVar.q, TLObject.FLAG_30), 0);
                        float measuredWidth2 = jmcVar.A ? (jmcVar.f * getMeasuredWidth()) / jmcVar.q : jmcVar.v * ((jmcVar.w * measuredWidth) / jmcVar.q);
                        childAt.setScaleX(measuredWidth2);
                        childAt.setScaleY(measuredWidth2);
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (measuredWidth * jmcVar.f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (measuredHeight * jmcVar.g), TLObject.FLAG_30));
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

    public void setVideoPosition(c48 c48Var) {
        this.h = c48Var;
    }
}
