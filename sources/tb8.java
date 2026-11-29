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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tb8 extends FrameLayout {
    public final df0 a;
    public final TextView b;
    public final TextView c;
    public final View d;
    public final /* synthetic */ vb8 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb8(vb8 vb8Var, Context context) {
        super(context);
        this.e = vb8Var;
        df0 df0Var = new df0(context);
        this.a = df0Var;
        addView(df0Var, dve.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundResource(R.drawable.album_shadow);
        addView(linearLayout, dve.e(-1, 60, 83));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setGravity(80);
        TextView m = um8.m(linearLayout, textView, dve.m(1.0f, 0, -1, 8, 0, 5), context);
        this.c = m;
        m.setTextSize(1, 13.0f);
        m.setTextColor(-1);
        m.setSingleLine(true);
        m.setEllipsize(truncateAt);
        m.setMaxLines(1);
        m.setGravity(80);
        linearLayout.addView(m, dve.k(4.0f, 0.0f, 7.0f, 5.0f, -2, -1));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(brb.L0(false));
        addView(view, dve.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.e.e;
        df0 df0Var = this.a;
        if (df0Var.getImageReceiver().E() && df0Var.getImageReceiver().i1 == 1.0f) {
            return;
        }
        paint.setColor(brb.w0(null, brb.X9, false));
        canvas.drawRect(0.0f, 0.0f, df0Var.getMeasuredWidth(), df0Var.getMeasuredHeight(), paint);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }
}
