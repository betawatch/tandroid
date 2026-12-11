// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
        float[] fArr = chatActivityEnterView.e7;
        float[] fArr2 = chatActivityEnterView.d7;
        int i = ChatActivityEnterView.W7;
        if (!chatActivityEnterView.r0()) {
            super.onDraw(canvas);
            if (getTag() == null || chatActivityEnterView.e2 == null || chatActivityEnterView.X0 || this.x || rx6.d0(chatActivityEnterView.R).v0[0].isEmpty() || paint == null) {
                return;
            }
            canvas.drawCircle(am.M(9.0f) + (getWidth() / 2), (getHeight() / 2) - am.M(8.0f), am.M(5.0f), paint);
            return;
        }
        if (chatActivityEnterView.c7 == null) {
            z99 z99Var = new z99(R.raw.chat_audio_record_delete_outline, am.M(28.0f), am.M(28.0f), false, null);
            chatActivityEnterView.c7 = z99Var;
            z99Var.F(true);
            chatActivityEnterView.c7.p0 = false;
            int I0 = chatActivityEnterView.I0(jwb.Vf);
            z99 z99Var2 = chatActivityEnterView.c7;
            z99Var2.a0 = true;
            z99Var2.M(I0, "Cup Grey");
            chatActivityEnterView.c7.M(I0, "Box_Grey 2");
            chatActivityEnterView.c7.M(I0, "Box Grey");
            chatActivityEnterView.c7.j();
            chatActivityEnterView.c7.N(this);
            chatActivityEnterView.c7.P(true, 0.0f);
        }
        z99 z99Var3 = chatActivityEnterView.c7;
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float scaleX = getScaleX() != 0.0f ? getScaleX() : 1.0f;
        float scaleY = getScaleY() != 0.0f ? getScaleY() : 1.0f;
        if (chatActivityEnterView.l0(chatActivityEnterView.a2, fArr2) && chatActivityEnterView.l0(this, fArr)) {
            width = kq1.y(fArr2[0], fArr[0], scaleX, width);
        }
        float M = am.M(14.0f) / scaleX;
        float M2 = am.M(14.0f) / scaleY;
        z99Var3.setBounds(Math.round(width - M), Math.round(height - M2), Math.round(width + M), Math.round(height + M2));
        z99Var3.draw(canvas);
    }
}
