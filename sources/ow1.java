// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ow1 extends wy1 {
    public final Rect J;
    public final /* synthetic */ ChatActivityEnterView K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ow1(ChatActivityEnterView chatActivityEnterView, Activity activity) {
        super(activity, 24);
        this.K = chatActivityEnterView;
        this.J = new Rect();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.K;
        if (chatActivityEnterView.m0()) {
            if (chatActivityEnterView.s1 == null) {
                Drawable mutate = getResources().getDrawable(R.drawable.input_dictation).mutate();
                chatActivityEnterView.s1 = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            int measuredWidth = getMeasuredWidth() / 2;
            int measuredHeight = getMeasuredHeight() / 2;
            int M = pm.M(12.0f);
            chatActivityEnterView.s1.setBounds(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
            chatActivityEnterView.s1.draw(canvas);
            return;
        }
        if (!chatActivityEnterView.e1) {
            super.draw(canvas);
            return;
        }
        int measuredWidth2 = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        Rect rect = this.J;
        rect.set(0, 0, measuredWidth2, measuredHeight2);
        rect.inset(pm.M(7.5f), pm.M(7.5f));
        Drawable drawable = getCurrentState() == uy1.b ? chatActivityEnterView.F4 : chatActivityEnterView.E4;
        drawable.setBounds(rect);
        drawable.draw(canvas);
    }
}
