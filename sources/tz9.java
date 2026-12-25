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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class tz9 extends lv9 implements w6c, e5c {
    public fy9 H;
    public boolean I;
    public final int[] J;
    public final z6c n;
    public final Paint r;
    public final HorizontalScrollView s;
    public final ImageView w;
    public Bitmap x;
    public int y;

    public tz9(Context context, z6c z6cVar) {
        super(context);
        this.r = new Paint(1);
        this.y = 0;
        this.J = new int[4];
        this.n = z6cVar;
        setWillNotDraw(false);
        f(cn.M(16.0f), cn.M(6.0f), cn.M(16.0f), cn.M(6.0f));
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
        addView(horizontalScrollView, eff.e(-1, -2, 16));
        updateColors();
    }

    private String getSource() {
        mn0 mn0Var = this.a;
        if (mn0Var == null) {
            return null;
        }
        TL_iv.PageBlock pageBlock = mn0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockMath) {
            return ((TL_iv.pageBlockMath) pageBlock).source;
        }
        return null;
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.fg));
        hashSet.add(Integer.valueOf(d7c.A6));
    }

    @Override // e5c
    public final void g(ArrayList arrayList) {
        int[] iArr = this.J;
        j(iArr);
        arrayList.add(elf.a(iArr[0], iArr[1], iArr[2], iArr[3]));
    }

    public mn0 getRow() {
        return this.a;
    }

    public final void h(mn0 mn0Var, fy9 fy9Var) {
        rc6 a;
        this.a = mn0Var;
        this.H = fy9Var;
        c(mn0Var);
        this.x = null;
        this.s.scrollTo(0, 0);
        String source = getSource();
        if (!TextUtils.isEmpty(source) && (a = rc6.a(source, cn.M(xwa.S0 + 4), false)) != null) {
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
        iArr[0] = width2 - cn.M(4.0f);
        iArr[1] = paddingTop;
        iArr[2] = cn.M(4.0f) + width2 + width;
        iArr[3] = height;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        fy9 fy9Var;
        f5c textSelectionHelper;
        if (this.y != d7c.u0(d7c.A6, this.n)) {
            updateColors();
        }
        if (this.x == null || (fy9Var = this.H) == null || (textSelectionHelper = fy9Var.a.getTextSelectionHelper()) == null || !textSelectionHelper.w() || !(getParent() instanceof RecyclerView)) {
            return;
        }
        ((RecyclerView) getParent()).getClass();
        int U = RecyclerView.U(this);
        if (U < 0 || U < textSelectionHelper.p0 || U > textSelectionHelper.s0) {
            return;
        }
        j(this.J);
        canvas.drawRoundRect(r0[0], r0[1], r0[2], r0[3], cn.M(4.0f), cn.M(4.0f), this.r);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // w6c
    public final void updateColors() {
        int i = d7c.fg;
        z6c z6cVar = this.n;
        this.r.setColor(d7c.u0(i, z6cVar));
        int u0 = d7c.u0(d7c.A6, z6cVar);
        if (!this.I || u0 != this.y) {
            this.I = true;
            this.y = u0;
            this.w.setColorFilter(new PorterDuffColorFilter(this.y, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}
