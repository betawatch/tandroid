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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ej9 extends lf9 implements xue, ete {
    public wh9 H;
    public boolean I;
    public final int[] J;
    public final ave n;
    public final Paint r;
    public final HorizontalScrollView s;
    public final ImageView w;
    public Bitmap x;
    public int y;

    public ej9(Context context, ave aveVar) {
        super(context);
        this.r = new Paint(1);
        this.y = 0;
        this.J = new int[4];
        this.n = aveVar;
        setWillNotDraw(false);
        g(pm.M(16.0f), pm.M(6.0f), pm.M(16.0f), pm.M(6.0f));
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
        addView(horizontalScrollView, f2i.e(-1, -2, 16));
        updateColors();
    }

    private String getSource() {
        em0 em0Var = this.a;
        if (em0Var == null) {
            return null;
        }
        oic oicVar = em0Var.b;
        if (oicVar instanceof xjc) {
            return ((xjc) oicVar).source;
        }
        return null;
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.fg));
        hashSet.add(Integer.valueOf(eve.A6));
    }

    public em0 getRow() {
        return this.a;
    }

    public final void h(em0 em0Var, wh9 wh9Var) {
        c16 a;
        this.a = em0Var;
        this.H = wh9Var;
        c(em0Var);
        this.x = null;
        this.s.scrollTo(0, 0);
        String source = getSource();
        if (!TextUtils.isEmpty(source) && (a = c16.a(source, pm.M(yda.S0 + 4), false)) != null) {
            this.x = a.a;
        }
        this.w.setImageBitmap(this.x);
        invalidate();
    }

    @Override // ete
    public final void i(ArrayList arrayList) {
        int[] iArr = this.J;
        j(iArr);
        arrayList.add(g8i.a(iArr[0], iArr[1], iArr[2], iArr[3]));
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
        iArr[0] = width2 - pm.M(4.0f);
        iArr[1] = paddingTop;
        iArr[2] = pm.M(4.0f) + width2 + width;
        iArr[3] = height;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        wh9 wh9Var;
        fte textSelectionHelper;
        if (this.y != eve.u0(eve.A6, this.n)) {
            updateColors();
        }
        if (this.x == null || (wh9Var = this.H) == null || (textSelectionHelper = wh9Var.a.getTextSelectionHelper()) == null || !textSelectionHelper.w() || !(getParent() instanceof RecyclerView)) {
            return;
        }
        ((RecyclerView) getParent()).getClass();
        int U = RecyclerView.U(this);
        if (U < 0 || U < textSelectionHelper.p0 || U > textSelectionHelper.s0) {
            return;
        }
        j(this.J);
        canvas.drawRoundRect(r0[0], r0[1], r0[2], r0[3], pm.M(4.0f), pm.M(4.0f), this.r);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // xue
    public final void updateColors() {
        int i = eve.fg;
        ave aveVar = this.n;
        this.r.setColor(eve.u0(i, aveVar));
        int u0 = eve.u0(eve.A6, aveVar);
        if (!this.I || u0 != this.y) {
            this.I = true;
            this.y = u0;
            this.w.setColorFilter(new PorterDuffColorFilter(this.y, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}
