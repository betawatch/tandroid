// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class h69 extends FrameLayout implements xue {
    public final vf0 a;
    public final rw b;
    public final Paint c;
    public jlb d;
    public final md0 e;

    public h69(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new md0((ave) null);
        vf0 vf0Var = new vf0(getContext());
        this.a = vf0Var;
        vf0Var.setRoundRadius(pm.M(30.0f));
        rw rwVar = new rw(context);
        Paint paint2 = new Paint(1);
        rwVar.b = paint2;
        rwVar.c = rwVar.getContext().getDrawable(R.drawable.mini_boost_remove);
        int i = eve.b5;
        paint2.setColor(eve.v0(null, i, false));
        this.b = rwVar;
        rwVar.setAlpha(0.0f);
        addView(vf0Var, f2i.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(rwVar, f2i.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(eve.v0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - pm.M(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override // xue
    public final void updateColors() {
        this.c.setColor(eve.v0(null, eve.b5, false));
        invalidate();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
