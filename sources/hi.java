// default package

import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ hi(byte b) {
        this.a = b;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        switch (this.a) {
            case 0:
                cm.w1(textView);
                break;
            case 1:
                if (i != 6) {
                    break;
                } else {
                    cm.w1(textView);
                    break;
                }
            case 2:
                if (i == 6) {
                    textView.clearFocus();
                    cm.w1(textView);
                    break;
                }
                break;
            case 3:
                if (i == 6) {
                    textView.clearFocus();
                    cm.w1(textView);
                    break;
                }
                break;
            case 4:
                if (i != 6) {
                    break;
                } else {
                    cm.w1(textView);
                    break;
                }
            default:
                if (i != 6) {
                    break;
                } else {
                    cm.w1(textView);
                    break;
                }
        }
        return false;
    }
}
