// default package

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class oz1 implements View.OnClickListener {
    public final /* synthetic */ qx1 a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ ChatActivityEnterView c;

    public oz1(ChatActivityEnterView chatActivityEnterView, qx1 qx1Var, Activity activity) {
        this.c = chatActivityEnterView;
        this.a = qx1Var;
        this.b = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        int i;
        ChatActivityEnterView chatActivityEnterView = this.c;
        ImageView imageView = chatActivityEnterView.A2;
        qx1 qx1Var = this.a;
        if (qx1Var == null) {
            return;
        }
        chatActivityEnterView.Y2 = !chatActivityEnterView.Y2;
        u83 u83Var = chatActivityEnterView.i0;
        if (u83Var == null) {
            u83Var = new u83(this.b, R.drawable.input_notify_on);
            chatActivityEnterView.i0 = u83Var;
        }
        u83Var.a(chatActivityEnterView.Y2, true);
        imageView.setImageDrawable(chatActivityEnterView.i0);
        wp7.w1(chatActivityEnterView.U).c4.edit().putBoolean("silent_" + chatActivityEnterView.I3, chatActivityEnterView.Y2).commit();
        o48.n(chatActivityEnterView.U).c0(chatActivityEnterView.I3, qx1Var.c(), true);
        qx1Var.o6();
        UndoView undoView = qx1Var.R3;
        if (undoView != null) {
            undoView.j(!chatActivityEnterView.Y2 ? 54 : 55, 0L, null);
        }
        if (chatActivityEnterView.Y2) {
            str = "AccDescrChanSilentOn";
            i = 2131754902;
        } else {
            str = "AccDescrChanSilentOff";
            i = 2131754903;
        }
        imageView.setContentDescription(oo6.M0(i, str));
        chatActivityEnterView.F2(true);
    }
}
