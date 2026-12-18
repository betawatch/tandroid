// default package

import android.view.KeyEvent;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class a02 implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a02(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (i == 4) {
                    chatActivityEnterView.G1();
                } else if (keyEvent != null && i == 0 && !keyEvent.isShiftPressed()) {
                    if (chatActivityEnterView.t3) {
                        if (keyEvent.isCtrlPressed()) {
                        }
                    } else if (!keyEvent.isCtrlPressed()) {
                    }
                    if (keyEvent.getAction() == 0 && chatActivityEnterView.R2 == null) {
                        chatActivityEnterView.G1();
                    }
                }
                break;
            case 1:
                if (i == 6) {
                    ((pi3) obj).run();
                    break;
                }
                break;
            case 2:
                if (i == 6) {
                    ((Runnable) obj).run();
                    break;
                }
                break;
            default:
                ((SearchView) obj).p();
                break;
        }
        return true;
    }
}
