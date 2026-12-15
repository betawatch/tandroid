// default package

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class cy1 implements View.OnClickListener {
    public final /* synthetic */ gw1 a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ ChatActivityEnterView c;

    public cy1(ChatActivityEnterView chatActivityEnterView, gw1 gw1Var, Activity activity) {
        this.c = chatActivityEnterView;
        this.a = gw1Var;
        this.b = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        int i;
        ChatActivityEnterView chatActivityEnterView = this.c;
        ImageView imageView = chatActivityEnterView.x2;
        gw1 gw1Var = this.a;
        if (gw1Var == null) {
            return;
        }
        chatActivityEnterView.V2 = !chatActivityEnterView.V2;
        x63 x63Var = chatActivityEnterView.f0;
        if (x63Var == null) {
            x63Var = new x63(this.b, R.drawable.input_notify_on, vxb.Fl);
            chatActivityEnterView.f0 = x63Var;
        }
        x63Var.a(chatActivityEnterView.V2, true);
        imageView.setImageDrawable(chatActivityEnterView.f0);
        ij7.s1(chatActivityEnterView.R).Z3.edit().putBoolean("silent_" + chatActivityEnterView.F3, chatActivityEnterView.V2).commit();
        mx7.n(chatActivityEnterView.R).c0(chatActivityEnterView.F3, gw1Var.c(), true);
        gw1Var.h6();
        UndoView undoView = gw1Var.N3;
        if (undoView != null) {
            undoView.j(!chatActivityEnterView.V2 ? 54 : 55, 0L, null);
        }
        if (chatActivityEnterView.V2) {
            str = "AccDescrChanSilentOn";
            i = 2131754902;
        } else {
            str = "AccDescrChanSilentOff";
            i = 2131754903;
        }
        imageView.setContentDescription(fi6.M0(i, str));
        chatActivityEnterView.w2(true);
    }
}
