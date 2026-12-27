// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class oz1 extends h22 {
    public final /* synthetic */ ChatActivityEnterView J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oz1(ChatActivityEnterView chatActivityEnterView, Activity activity) {
        super(activity);
        this.J = chatActivityEnterView;
    }

    @Override // h22, android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        ChatActivityEnterView chatActivityEnterView = this.J;
        Paint paint = chatActivityEnterView.I2;
        float[] fArr = chatActivityEnterView.f7;
        float[] fArr2 = chatActivityEnterView.e7;
        float f = ChatActivityEnterView.s9;
        if (!chatActivityEnterView.t0()) {
            super.onDraw(canvas);
            if (getTag() == null || chatActivityEnterView.h2 == null || chatActivityEnterView.a1 || this.x || q57.e0(chatActivityEnterView.U).y0[0].isEmpty() || paint == null) {
                return;
            }
            canvas.drawCircle(an.M(9.0f) + (getWidth() / 2), (getHeight() / 2) - an.M(8.0f), an.M(5.0f), paint);
            return;
        }
        if (chatActivityEnterView.d7 == null) {
            qj9 qj9Var = new qj9(R.raw.chat_audio_record_delete_outline, an.M(28.0f), an.M(28.0f), false, null);
            chatActivityEnterView.d7 = qj9Var;
            qj9Var.F(true);
            chatActivityEnterView.d7.q0 = false;
            int M0 = chatActivityEnterView.M0(ord.Pf);
            qj9 qj9Var2 = chatActivityEnterView.d7;
            qj9Var2.d0 = true;
            qj9Var2.M(M0, "Cup Grey");
            chatActivityEnterView.d7.M(M0, "Box_Grey 2");
            chatActivityEnterView.d7.M(M0, "Box Grey");
            chatActivityEnterView.d7.j();
            chatActivityEnterView.d7.N(this);
            chatActivityEnterView.d7.P(true, 0.0f);
        }
        qj9 qj9Var3 = chatActivityEnterView.d7;
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float scaleX = getScaleX() != 0.0f ? getScaleX() : 1.0f;
        float scaleY = getScaleY() != 0.0f ? getScaleY() : 1.0f;
        if (chatActivityEnterView.n0(chatActivityEnterView.d2, fArr2) && chatActivityEnterView.n0(this, fArr)) {
            width = xr1.x(fArr2[0], fArr[0], scaleX, width);
        }
        float M = an.M(14.0f) / scaleX;
        float M2 = an.M(14.0f) / scaleY;
        qj9Var3.setBounds(Math.round(width - M), Math.round(height - M2), Math.round(width + M), Math.round(height + M2));
        qj9Var3.draw(canvas);
    }
}
