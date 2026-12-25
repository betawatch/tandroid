// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class t02 implements in9 {
    public final /* synthetic */ ChatActivityEnterView a;

    public t02(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // in9
    public final void d(int i, View view) {
        if (view instanceof as0) {
            String command = ((as0) view).getCommand();
            if (TextUtils.isEmpty(command)) {
                return;
            }
            ChatActivityEnterView chatActivityEnterView = this.a;
            if (chatActivityEnterView.d()) {
                el.I(chatActivityEnterView.G3, chatActivityEnterView.I3, new e31(this, command, (byte) 21), chatActivityEnterView.N4);
                return;
            }
            wx1 wx1Var = chatActivityEnterView.H3;
            if (wx1Var == null || !wx1Var.w5(view)) {
                el.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new uw1(this, command, (byte) 2));
            }
        }
    }
}
