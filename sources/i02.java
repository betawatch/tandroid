// default package

import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class i02 implements kn9 {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ i02(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // kn9
    public final boolean d(int i, View view) {
        if (!(view instanceof as0)) {
            return false;
        }
        String str = ((as0) view).getCommand() + " ";
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.setFieldText(str);
        chatActivityEnterView.q0.c();
        return true;
    }
}
