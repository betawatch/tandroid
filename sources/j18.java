// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class j18 extends FrameLayout implements hqb {
    public boolean a;
    public int b;
    public final int c;
    public final kqb d;
    public final FrameLayout e;
    public final de0 f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;
    public String w;

    public j18(int i, kqb kqbVar, Context context) {
        super(context);
        this.c = i;
        this.d = kqbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, que.d(36, 36.0f, 19, 18.5f, 0.0f, 0.0f, 0.0f));
        de0 de0Var = new de0(context);
        this.f = de0Var;
        de0Var.setImageResource(R.drawable.msg2_permissions);
        a();
        frameLayout.addView(de0Var, que.e(36, 36, 17));
        TextView b = y2f.b(context, 15.0f, pqb.G6, true, null);
        this.h = b;
        b.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        b.setEllipsize(truncateAt);
        addView(b, que.d(-1, -2.0f, 55, 72.0f, 8.0f, 46.0f, 0.0f));
        int i2 = pqb.y6;
        TextView b2 = y2f.b(context, 13.0f, i2, false, null);
        this.n = b2;
        b2.setSingleLine();
        b2.setEllipsize(truncateAt);
        addView(b2, que.d(-1, -2.0f, 55, 72.0f, 31.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.r = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        nrb.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        int i3 = pqb.i6;
        hf0 f0 = pqb.f0(pqb.v0(i3, kqbVar), 1, -1);
        jrb M = nrb.M(i3);
        imageView.setBackground(f0);
        nrb.j(imageView, f0, null, M, kqbVar);
        addView(imageView, que.d(32, 32.0f, 21, 0.0f, 0.0f, 13.0f, 0.0f));
    }

    public final void a() {
        this.b = pqb.p1(0.3f, pqb.v0(pqb.G6, this.d));
        this.a = true;
        this.f.setColorFilter(new PorterDuffColorFilter(this.b, PorterDuff.Mode.SRC_IN));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            Paint U0 = pqb.U0("paintDivider", this.d);
            if (U0 == null) {
                U0 = pqb.j0;
            }
            canvas.drawRect(gl.M(sc6.a0 ? 0.0f : 72.0f), getMeasuredHeight() - 1, getWidth() - gl.M(sc6.a0 ? 72.0f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), TLObject.FLAG_30));
    }

    @Override // hqb
    public final void updateColors() {
        de0 de0Var;
        int p1;
        try {
            if (!this.a || (de0Var = this.f) == null || (p1 = pqb.p1(0.3f, pqb.v0(pqb.G6, this.d))) == this.b) {
                return;
            }
            this.b = p1;
            de0Var.setColorFilter(new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN));
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
