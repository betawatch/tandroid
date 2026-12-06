// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ay1 extends o02 {
    public final /* synthetic */ ChatActivityEnterView G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ay1(ChatActivityEnterView chatActivityEnterView, Activity activity) {
        super(activity);
        this.G = chatActivityEnterView;
    }

    @Override // o02, android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        ChatActivityEnterView chatActivityEnterView = this.G;
        Paint paint = chatActivityEnterView.F2;
        float[] fArr = chatActivityEnterView.e7;
        float[] fArr2 = chatActivityEnterView.d7;
        int i = ChatActivityEnterView.W7;
        if (!chatActivityEnterView.r0()) {
            super.onDraw(canvas);
            if (getTag() == null || chatActivityEnterView.e2 == null || chatActivityEnterView.X0 || this.x || yw6.d0(chatActivityEnterView.R).v0[0].isEmpty() || paint == null) {
                return;
            }
            canvas.drawCircle(ul.M(9.0f) + (getWidth() / 2), (getHeight() / 2) - ul.M(8.0f), ul.M(5.0f), paint);
            return;
        }
        if (chatActivityEnterView.c7 == null) {
            d99 d99Var = new d99(R.raw.chat_audio_record_delete_outline, ul.M(28.0f), ul.M(28.0f), false, null);
            chatActivityEnterView.c7 = d99Var;
            d99Var.F(true);
            chatActivityEnterView.c7.p0 = false;
            int I0 = chatActivityEnterView.I0(svb.Vf);
            d99 d99Var2 = chatActivityEnterView.c7;
            d99Var2.a0 = true;
            d99Var2.M(I0, "Cup Grey");
            chatActivityEnterView.c7.M(I0, "Box_Grey 2");
            chatActivityEnterView.c7.M(I0, "Box Grey");
            chatActivityEnterView.c7.j();
            chatActivityEnterView.c7.N(this);
            chatActivityEnterView.c7.P(true, 0.0f);
        }
        d99 d99Var3 = chatActivityEnterView.c7;
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float scaleX = getScaleX() != 0.0f ? getScaleX() : 1.0f;
        float scaleY = getScaleY() != 0.0f ? getScaleY() : 1.0f;
        if (chatActivityEnterView.l0(chatActivityEnterView.a2, fArr2) && chatActivityEnterView.l0(this, fArr)) {
            width = iq1.y(fArr2[0], fArr[0], scaleX, width);
        }
        float M = ul.M(14.0f) / scaleX;
        float M2 = ul.M(14.0f) / scaleY;
        d99Var3.setBounds(Math.round(width - M), Math.round(height - M2), Math.round(width + M), Math.round(height + M2));
        d99Var3.draw(canvas);
    }
}
