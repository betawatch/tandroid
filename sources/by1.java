// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class by1 extends p02 {
    public final /* synthetic */ ChatActivityEnterView G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public by1(ChatActivityEnterView chatActivityEnterView, Activity activity) {
        super(activity);
        this.G = chatActivityEnterView;
    }

    @Override // p02, android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        ChatActivityEnterView chatActivityEnterView = this.G;
        Paint paint = chatActivityEnterView.F2;
        float[] fArr = chatActivityEnterView.c7;
        float[] fArr2 = chatActivityEnterView.b7;
        int i = ChatActivityEnterView.U7;
        if (!chatActivityEnterView.r0()) {
            super.onDraw(canvas);
            if (getTag() == null || chatActivityEnterView.e2 == null || chatActivityEnterView.X0 || this.x || py6.d0(chatActivityEnterView.R).v0[0].isEmpty() || paint == null) {
                return;
            }
            canvas.drawCircle(bm.M(9.0f) + (getWidth() / 2), (getHeight() / 2) - bm.M(8.0f), bm.M(5.0f), paint);
            return;
        }
        if (chatActivityEnterView.a7 == null) {
            db9 db9Var = new db9(R.raw.chat_audio_record_delete_outline, bm.M(28.0f), bm.M(28.0f), false, null);
            chatActivityEnterView.a7 = db9Var;
            db9Var.F(true);
            chatActivityEnterView.a7.p0 = false;
            int I0 = chatActivityEnterView.I0(cyb.Pf);
            db9 db9Var2 = chatActivityEnterView.a7;
            db9Var2.a0 = true;
            db9Var2.M(I0, "Cup Grey");
            chatActivityEnterView.a7.M(I0, "Box_Grey 2");
            chatActivityEnterView.a7.M(I0, "Box Grey");
            chatActivityEnterView.a7.j();
            chatActivityEnterView.a7.N(this);
            chatActivityEnterView.a7.P(true, 0.0f);
        }
        db9 db9Var3 = chatActivityEnterView.a7;
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float scaleX = getScaleX() != 0.0f ? getScaleX() : 1.0f;
        float scaleY = getScaleY() != 0.0f ? getScaleY() : 1.0f;
        if (chatActivityEnterView.l0(chatActivityEnterView.a2, fArr2) && chatActivityEnterView.l0(this, fArr)) {
            width = ds1.y(fArr2[0], fArr[0], scaleX, width);
        }
        float M = bm.M(14.0f) / scaleX;
        float M2 = bm.M(14.0f) / scaleY;
        db9Var3.setBounds(Math.round(width - M), Math.round(height - M2), Math.round(width + M), Math.round(height + M2));
        db9Var3.draw(canvas);
    }
}
