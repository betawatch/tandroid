// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nz1 extends g22 {
    public final /* synthetic */ ChatActivityEnterView J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz1(ChatActivityEnterView chatActivityEnterView, Activity activity) {
        super(activity);
        this.J = chatActivityEnterView;
    }

    @Override // g22, android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        ChatActivityEnterView chatActivityEnterView = this.J;
        Paint paint = chatActivityEnterView.I2;
        float[] fArr = chatActivityEnterView.f7;
        float[] fArr2 = chatActivityEnterView.e7;
        float f = ChatActivityEnterView.s9;
        if (!chatActivityEnterView.t0()) {
            super.onDraw(canvas);
            if (getTag() == null || chatActivityEnterView.h2 == null || chatActivityEnterView.a1 || this.x || c57.e0(chatActivityEnterView.U).y0[0].isEmpty() || paint == null) {
                return;
            }
            canvas.drawCircle(an.M(9.0f) + (getWidth() / 2), (getHeight() / 2) - an.M(8.0f), an.M(5.0f), paint);
            return;
        }
        if (chatActivityEnterView.d7 == null) {
            qi9 qi9Var = new qi9(R.raw.chat_audio_record_delete_outline, an.M(28.0f), an.M(28.0f), false, null);
            chatActivityEnterView.d7 = qi9Var;
            qi9Var.F(true);
            chatActivityEnterView.d7.q0 = false;
            int M0 = chatActivityEnterView.M0(fqd.Pf);
            qi9 qi9Var2 = chatActivityEnterView.d7;
            qi9Var2.d0 = true;
            qi9Var2.M(M0, "Cup Grey");
            chatActivityEnterView.d7.M(M0, "Box_Grey 2");
            chatActivityEnterView.d7.M(M0, "Box Grey");
            chatActivityEnterView.d7.j();
            chatActivityEnterView.d7.N(this);
            chatActivityEnterView.d7.P(true, 0.0f);
        }
        qi9 qi9Var3 = chatActivityEnterView.d7;
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float scaleX = getScaleX() != 0.0f ? getScaleX() : 1.0f;
        float scaleY = getScaleY() != 0.0f ? getScaleY() : 1.0f;
        if (chatActivityEnterView.n0(chatActivityEnterView.d2, fArr2) && chatActivityEnterView.n0(this, fArr)) {
            width = wr1.x(fArr2[0], fArr[0], scaleX, width);
        }
        float M = an.M(14.0f) / scaleX;
        float M2 = an.M(14.0f) / scaleY;
        qi9Var3.setBounds(Math.round(width - M), Math.round(height - M2), Math.round(width + M), Math.round(height + M2));
        qi9Var3.draw(canvas);
    }
}
