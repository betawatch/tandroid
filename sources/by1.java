// default package

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class by1 implements View.OnClickListener {
    public final /* synthetic */ gw1 a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ ChatActivityEnterView c;

    public by1(ChatActivityEnterView chatActivityEnterView, gw1 gw1Var, Activity activity) {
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
        f63 f63Var = chatActivityEnterView.f0;
        if (f63Var == null) {
            f63Var = new f63(this.b, R.drawable.input_notify_on, svb.Ll);
            chatActivityEnterView.f0 = f63Var;
        }
        f63Var.a(chatActivityEnterView.V2, true);
        imageView.setImageDrawable(chatActivityEnterView.f0);
        qh7.s1(chatActivityEnterView.R).Z3.edit().putBoolean("silent_" + chatActivityEnterView.F3, chatActivityEnterView.V2).commit();
        xv7.n(chatActivityEnterView.R).c0(chatActivityEnterView.F3, gw1Var.c(), true);
        gw1Var.i6();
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
        imageView.setContentDescription(fg6.M0(i, str));
        chatActivityEnterView.w2(true);
    }
}
