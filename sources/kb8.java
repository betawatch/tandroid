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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class kb8 extends FrameLayout {
    public final de0 a;
    public final TextView b;
    public final TextView c;
    public final View d;
    public final /* synthetic */ mb8 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb8(mb8 mb8Var, Context context) {
        super(context);
        this.e = mb8Var;
        de0 de0Var = new de0(context);
        this.a = de0Var;
        addView(de0Var, que.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundResource(R.drawable.album_shadow);
        addView(linearLayout, que.e(-1, 60, 83));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setGravity(80);
        TextView m = km8.m(linearLayout, textView, que.m(1.0f, 0, -1, 8, 0, 5), context);
        this.c = m;
        m.setTextSize(1, 13.0f);
        m.setTextColor(-1);
        m.setSingleLine(true);
        m.setEllipsize(truncateAt);
        m.setMaxLines(1);
        m.setGravity(80);
        linearLayout.addView(m, que.k(4.0f, 0.0f, 7.0f, 5.0f, -2, -1));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(pqb.L0(false));
        addView(view, que.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.e.e;
        de0 de0Var = this.a;
        if (de0Var.getImageReceiver().E() && de0Var.getImageReceiver().i1 == 1.0f) {
            return;
        }
        paint.setColor(pqb.w0(null, pqb.X9, false));
        canvas.drawRect(0.0f, 0.0f, de0Var.getMeasuredWidth(), de0Var.getMeasuredHeight(), paint);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }
}
