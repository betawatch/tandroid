// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ix1 extends wz1 {
    public final /* synthetic */ ChatActivityEnterView G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ix1(ChatActivityEnterView chatActivityEnterView, Activity activity) {
        super(activity);
        this.G = chatActivityEnterView;
    }

    @Override // wz1, android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        ChatActivityEnterView chatActivityEnterView = this.G;
        Paint paint = chatActivityEnterView.F2;
        float[] fArr = chatActivityEnterView.f7;
        float[] fArr2 = chatActivityEnterView.e7;
        int i = ChatActivityEnterView.X7;
        if (!chatActivityEnterView.r0()) {
            super.onDraw(canvas);
            if (getTag() == null || chatActivityEnterView.e2 == null || chatActivityEnterView.X0 || this.x || nv6.d0(chatActivityEnterView.R).v0[0].isEmpty() || paint == null) {
                return;
            }
            canvas.drawCircle(gl.M(9.0f) + (getWidth() / 2), (getHeight() / 2) - gl.M(8.0f), gl.M(5.0f), paint);
            return;
        }
        if (chatActivityEnterView.d7 == null) {
            t69 t69Var = new t69(R.raw.chat_audio_record_delete_outline, gl.M(28.0f), gl.M(28.0f), false, null);
            chatActivityEnterView.d7 = t69Var;
            t69Var.E(true);
            chatActivityEnterView.d7.p0 = false;
            int J0 = chatActivityEnterView.J0(etb.Vf);
            t69 t69Var2 = chatActivityEnterView.d7;
            t69Var2.a0 = true;
            t69Var2.L(J0, "Cup Grey");
            chatActivityEnterView.d7.L(J0, "Box_Grey 2");
            chatActivityEnterView.d7.L(J0, "Box Grey");
            chatActivityEnterView.d7.j();
            chatActivityEnterView.d7.M(this);
            chatActivityEnterView.d7.O(true, 0.0f);
        }
        t69 t69Var3 = chatActivityEnterView.d7;
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float scaleX = getScaleX() != 0.0f ? getScaleX() : 1.0f;
        float scaleY = getScaleY() != 0.0f ? getScaleY() : 1.0f;
        if (chatActivityEnterView.l0(chatActivityEnterView.a2, fArr2) && chatActivityEnterView.l0(this, fArr)) {
            width = pp1.z(fArr2[0], fArr[0], scaleX, width);
        }
        float M = gl.M(14.0f) / scaleX;
        float M2 = gl.M(14.0f) / scaleY;
        t69Var3.setBounds(Math.round(width - M), Math.round(height - M2), Math.round(width + M), Math.round(height + M2));
        t69Var3.draw(canvas);
    }
}
