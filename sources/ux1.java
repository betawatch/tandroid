// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ux1 extends h02 {
    public final /* synthetic */ ChatActivityEnterView G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ux1(ChatActivityEnterView chatActivityEnterView, Activity activity) {
        super(activity);
        this.G = chatActivityEnterView;
    }

    @Override // h02, android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        ChatActivityEnterView chatActivityEnterView = this.G;
        Paint paint = chatActivityEnterView.F2;
        float[] fArr = chatActivityEnterView.f7;
        float[] fArr2 = chatActivityEnterView.e7;
        int i = ChatActivityEnterView.f8;
        if (!chatActivityEnterView.r0()) {
            super.onDraw(canvas);
            if (getTag() == null || chatActivityEnterView.e2 == null || chatActivityEnterView.X0 || this.x || iu6.d0(chatActivityEnterView.R).v0[0].isEmpty() || paint == null) {
                return;
            }
            canvas.drawCircle(hm.L(9.0f) + (getWidth() / 2), (getHeight() / 2) - hm.L(8.0f), hm.L(5.0f), paint);
            return;
        }
        if (chatActivityEnterView.d7 == null) {
            q49 q49Var = new q49(R.raw.chat_audio_record_delete_outline, hm.L(28.0f), hm.L(28.0f), false, null);
            chatActivityEnterView.d7 = q49Var;
            q49Var.E(true);
            chatActivityEnterView.d7.p0 = false;
            int J0 = chatActivityEnterView.J0(brb.Vf);
            q49 q49Var2 = chatActivityEnterView.d7;
            q49Var2.a0 = true;
            q49Var2.L(J0, "Cup Grey");
            chatActivityEnterView.d7.L(J0, "Box_Grey 2");
            chatActivityEnterView.d7.L(J0, "Box Grey");
            chatActivityEnterView.d7.j();
            chatActivityEnterView.d7.M(this);
            chatActivityEnterView.d7.O(true, 0.0f);
        }
        q49 q49Var3 = chatActivityEnterView.d7;
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float scaleX = getScaleX() != 0.0f ? getScaleX() : 1.0f;
        float scaleY = getScaleY() != 0.0f ? getScaleY() : 1.0f;
        if (chatActivityEnterView.l0(chatActivityEnterView.a2, fArr2) && chatActivityEnterView.l0(this, fArr)) {
            width = bq1.z(fArr2[0], fArr[0], scaleX, width);
        }
        float L = hm.L(14.0f) / scaleX;
        float L2 = hm.L(14.0f) / scaleY;
        q49Var3.setBounds(Math.round(width - L), Math.round(height - L2), Math.round(width + L), Math.round(height + L2));
        q49Var3.draw(canvas);
    }
}
