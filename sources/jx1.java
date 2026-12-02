// default package

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class jx1 implements View.OnClickListener {
    public final /* synthetic */ ov1 a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ ChatActivityEnterView c;

    public jx1(ChatActivityEnterView chatActivityEnterView, ov1 ov1Var, Activity activity) {
        this.c = chatActivityEnterView;
        this.a = ov1Var;
        this.b = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        int i;
        ChatActivityEnterView chatActivityEnterView = this.c;
        ImageView imageView = chatActivityEnterView.x2;
        ov1 ov1Var = this.a;
        if (ov1Var == null) {
            return;
        }
        chatActivityEnterView.V2 = !chatActivityEnterView.V2;
        i53 i53Var = chatActivityEnterView.f0;
        if (i53Var == null) {
            i53Var = new i53(this.b, R.drawable.input_notify_on, etb.Nl);
            chatActivityEnterView.f0 = i53Var;
        }
        i53Var.a(chatActivityEnterView.V2, true);
        imageView.setImageDrawable(chatActivityEnterView.f0);
        fg7.s1(chatActivityEnterView.R).X3.edit().putBoolean("silent_" + chatActivityEnterView.F3, chatActivityEnterView.V2).commit();
        pt7.n(chatActivityEnterView.R).c0(chatActivityEnterView.F3, ov1Var.c(), true);
        ov1Var.i6();
        UndoView undoView = ov1Var.N3;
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
        imageView.setContentDescription(ue6.M0(i, str));
        chatActivityEnterView.z2(true);
    }
}
