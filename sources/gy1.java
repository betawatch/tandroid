// default package

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gy1 implements View.OnClickListener {
    public final /* synthetic */ kw1 a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ ChatActivityEnterView c;

    public gy1(ChatActivityEnterView chatActivityEnterView, kw1 kw1Var, Activity activity) {
        this.c = chatActivityEnterView;
        this.a = kw1Var;
        this.b = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        int i;
        ChatActivityEnterView chatActivityEnterView = this.c;
        ImageView imageView = chatActivityEnterView.x2;
        kw1 kw1Var = this.a;
        if (kw1Var == null) {
            return;
        }
        chatActivityEnterView.V2 = !chatActivityEnterView.V2;
        l63 l63Var = chatActivityEnterView.f0;
        if (l63Var == null) {
            l63Var = new l63(this.b, R.drawable.input_notify_on, nwb.Ll);
            chatActivityEnterView.f0 = l63Var;
        }
        l63Var.a(chatActivityEnterView.V2, true);
        imageView.setImageDrawable(chatActivityEnterView.f0);
        xi7.s1(chatActivityEnterView.R).Z3.edit().putBoolean("silent_" + chatActivityEnterView.F3, chatActivityEnterView.V2).commit();
        cx7.n(chatActivityEnterView.R).c0(chatActivityEnterView.F3, kw1Var.c(), true);
        kw1Var.i6();
        UndoView undoView = kw1Var.N3;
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
        imageView.setContentDescription(kh6.M0(i, str));
        chatActivityEnterView.w2(true);
    }
}
