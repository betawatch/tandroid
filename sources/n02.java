// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n02 implements dn9 {
    public final /* synthetic */ ChatActivityEnterView a;

    public n02(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // dn9
    public final void e(int i, View view) {
        if (view instanceof wr0) {
            String command = ((wr0) view).getCommand();
            if (TextUtils.isEmpty(command)) {
                return;
            }
            ChatActivityEnterView chatActivityEnterView = this.a;
            if (chatActivityEnterView.d()) {
                dl.I(chatActivityEnterView.G3, chatActivityEnterView.I3, new z21(this, command, (byte) 21), chatActivityEnterView.N4);
                return;
            }
            qx1 qx1Var = chatActivityEnterView.H3;
            if (qx1Var == null || !qx1Var.x5(view)) {
                dl.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new ow1(this, command, (byte) 2));
            }
        }
    }
}
