// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ag8 extends FrameLayout {
    public final gf0 a;
    public final TextView b;
    public final TextView c;
    public final View d;
    public final /* synthetic */ cg8 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag8(cg8 cg8Var, Context context) {
        super(context);
        this.e = cg8Var;
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        addView(gf0Var, n0f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundResource(R.drawable.album_shadow);
        addView(linearLayout, n0f.e(-1, 60, 83));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setGravity(80);
        TextView m = er8.m(linearLayout, textView, n0f.m(1.0f, 0, -1, 8, 0, 5), context);
        this.c = m;
        m.setTextSize(1, 13.0f);
        m.setTextColor(-1);
        m.setSingleLine(true);
        m.setEllipsize(truncateAt);
        m.setMaxLines(1);
        m.setGravity(80);
        linearLayout.addView(m, n0f.k(4.0f, 0.0f, 7.0f, 5.0f, -2, -1));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(svb.M0(false));
        addView(view, n0f.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.e.e;
        gf0 gf0Var = this.a;
        if (gf0Var.getImageReceiver().E() && gf0Var.getImageReceiver().i1 == 1.0f) {
            return;
        }
        paint.setColor(svb.x0(null, svb.X9, false));
        canvas.drawRect(0.0f, 0.0f, gf0Var.getMeasuredWidth(), gf0Var.getMeasuredHeight(), paint);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }
}
