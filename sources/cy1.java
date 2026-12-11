// default package

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cy1 implements View.OnClickListener {
    public final /* synthetic */ hw1 a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ ChatActivityEnterView c;

    public cy1(ChatActivityEnterView chatActivityEnterView, hw1 hw1Var, Activity activity) {
        this.c = chatActivityEnterView;
        this.a = hw1Var;
        this.b = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        int i;
        ChatActivityEnterView chatActivityEnterView = this.c;
        ImageView imageView = chatActivityEnterView.x2;
        hw1 hw1Var = this.a;
        if (hw1Var == null) {
            return;
        }
        chatActivityEnterView.V2 = !chatActivityEnterView.V2;
        j63 j63Var = chatActivityEnterView.f0;
        if (j63Var == null) {
            j63Var = new j63(this.b, R.drawable.input_notify_on, jwb.Ll);
            chatActivityEnterView.f0 = j63Var;
        }
        j63Var.a(chatActivityEnterView.V2, true);
        imageView.setImageDrawable(chatActivityEnterView.f0);
        li7.s1(chatActivityEnterView.R).Z3.edit().putBoolean("silent_" + chatActivityEnterView.F3, chatActivityEnterView.V2).commit();
        pw7.n(chatActivityEnterView.R).c0(chatActivityEnterView.F3, hw1Var.c(), true);
        hw1Var.j6();
        UndoView undoView = hw1Var.N3;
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
        imageView.setContentDescription(jh6.M0(i, str));
        chatActivityEnterView.w2(true);
    }
}
