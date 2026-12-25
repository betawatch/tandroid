// default package

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class uz1 implements View.OnClickListener {
    public final /* synthetic */ wx1 a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ ChatActivityEnterView c;

    public uz1(ChatActivityEnterView chatActivityEnterView, wx1 wx1Var, Activity activity) {
        this.c = chatActivityEnterView;
        this.a = wx1Var;
        this.b = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        int i;
        ChatActivityEnterView chatActivityEnterView = this.c;
        ImageView imageView = chatActivityEnterView.A2;
        wx1 wx1Var = this.a;
        if (wx1Var == null) {
            return;
        }
        chatActivityEnterView.Y2 = !chatActivityEnterView.Y2;
        c93 c93Var = chatActivityEnterView.i0;
        if (c93Var == null) {
            c93Var = new c93(this.b, R.drawable.input_notify_on);
            chatActivityEnterView.i0 = c93Var;
        }
        c93Var.a(chatActivityEnterView.Y2, true);
        imageView.setImageDrawable(chatActivityEnterView.i0);
        cq7.w1(chatActivityEnterView.U).c4.edit().putBoolean("silent_" + chatActivityEnterView.I3, chatActivityEnterView.Y2).commit();
        t48.n(chatActivityEnterView.U).c0(chatActivityEnterView.I3, wx1Var.c(), true);
        wx1Var.o6();
        UndoView undoView = wx1Var.R3;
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
        imageView.setContentDescription(uo6.M0(i, str));
        chatActivityEnterView.F2(true);
    }
}
