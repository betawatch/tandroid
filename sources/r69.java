// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r69 extends FrameLayout {
    public final ee0 a;
    public final TextView b;
    public m69 c;

    public r69(int i, ave aveVar, Context context) {
        super(context);
        this.a = new ee0(i, this, pm.M(24.0f), pm.M(10.0f), pm.O(1.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        fwe.X(textView, eve.y8, aveVar);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 16.0f);
        setPadding(pm.M(16.0f), 0, pm.M(68.0f), 0);
        addView(textView, f2i.g());
    }

    public final ogf a(e eVar, long j, int i, byte[] bArr, int i2, xjf xjfVar) {
        m69 m69Var = this.c;
        if (m69Var != null) {
            return m69Var;
        }
        q69 q69Var = new q69(eVar.getCurrentAccount(), eVar.getMessagesController().n1(j), i, bArr, new xs8(this, (byte) 17), xjfVar);
        pm.i3(new xs8(q69Var, (byte) 18), 1000L);
        m69 m69Var2 = new m69(eVar, new l69(q69Var, (byte) 0), i2);
        this.c = m69Var2;
        m69Var2.j3.r = false;
        m69Var2.l(new tj1(this, q69Var, (byte) 12));
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int width = getWidth() - pm.M(11.0f);
        ee0 ee0Var = this.a;
        ee0Var.setBounds(width - ((int) ee0Var.c.d.f.a), pm.M(12.0f), getWidth() - pm.M(11.0f), pm.M(24.0f) + pm.M(12.0f));
        ee0Var.c(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.b();
    }

    public void setText(String str) {
        this.b.setText(str);
    }
}
