// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class nz9 extends gv9 implements ypd, god {
    public ay9 H;
    public boolean I;
    public final int[] J;
    public final bqd n;
    public final Paint r;
    public final HorizontalScrollView s;
    public final ImageView w;
    public Bitmap x;
    public int y;

    public nz9(Context context, bqd bqdVar) {
        super(context);
        this.r = new Paint(1);
        this.y = 0;
        this.J = new int[4];
        this.n = bqdVar;
        setWillNotDraw(false);
        f(an.M(16.0f), an.M(6.0f), an.M(16.0f), an.M(6.0f));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setPadding(0, 0, 0, 0);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        addView(horizontalScrollView, hyg.e(-1, -2, 16));
        updateColors();
    }

    private String getSource() {
        jn0 jn0Var = this.a;
        if (jn0Var == null) {
            return null;
        }
        TL_iv.PageBlock pageBlock = jn0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockMath) {
            return ((TL_iv.pageBlockMath) pageBlock).source;
        }
        return null;
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.fg));
        hashSet.add(Integer.valueOf(fqd.A6));
    }

    @Override // god
    public final void g(ArrayList arrayList) {
        int[] iArr = this.J;
        j(iArr);
        arrayList.add(f4h.a(iArr[0], iArr[1], iArr[2], iArr[3]));
    }

    public jn0 getRow() {
        return this.a;
    }

    public final void h(jn0 jn0Var, ay9 ay9Var) {
        kc6 a;
        this.a = jn0Var;
        this.H = ay9Var;
        c(jn0Var);
        this.x = null;
        this.s.scrollTo(0, 0);
        String source = getSource();
        if (!TextUtils.isEmpty(source) && (a = kc6.a(source, an.M(pwa.S0 + 4), false)) != null) {
            this.x = a.a;
        }
        this.w.setImageBitmap(this.x);
        invalidate();
    }

    public final void j(int[] iArr) {
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (this.x != null && this.w.getWidth() > this.s.getWidth()) {
            iArr[0] = getPaddingLeft();
            iArr[1] = paddingTop;
            iArr[2] = getWidth() - getPaddingRight();
            iArr[3] = height;
            return;
        }
        Bitmap bitmap = this.x;
        int width = bitmap != null ? bitmap.getWidth() : Math.max(1, getWidth() / 2);
        int width2 = (getWidth() - width) / 2;
        iArr[0] = width2 - an.M(4.0f);
        iArr[1] = paddingTop;
        iArr[2] = an.M(4.0f) + width2 + width;
        iArr[3] = height;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ay9 ay9Var;
        hod textSelectionHelper;
        if (this.y != fqd.u0(fqd.A6, this.n)) {
            updateColors();
        }
        if (this.x == null || (ay9Var = this.H) == null || (textSelectionHelper = ay9Var.a.getTextSelectionHelper()) == null || !textSelectionHelper.w() || !(getParent() instanceof RecyclerView)) {
            return;
        }
        ((RecyclerView) getParent()).getClass();
        int U = RecyclerView.U(this);
        if (U < 0 || U < textSelectionHelper.p0 || U > textSelectionHelper.s0) {
            return;
        }
        j(this.J);
        canvas.drawRoundRect(r0[0], r0[1], r0[2], r0[3], an.M(4.0f), an.M(4.0f), this.r);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // ypd
    public final void updateColors() {
        int i = fqd.fg;
        bqd bqdVar = this.n;
        this.r.setColor(fqd.u0(i, bqdVar));
        int u0 = fqd.u0(fqd.A6, bqdVar);
        if (!this.I || u0 != this.y) {
            this.I = true;
            this.y = u0;
            this.w.setColorFilter(new PorterDuffColorFilter(this.y, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}
