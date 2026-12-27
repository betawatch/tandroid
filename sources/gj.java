// default package

import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gj implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ gj(byte b) {
        this.a = b;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        switch (this.a) {
            case 0:
                an.x1(textView);
                break;
            case 1:
                if (i != 6) {
                    break;
                } else {
                    an.x1(textView);
                    break;
                }
            case 2:
                if (i == 6) {
                    textView.clearFocus();
                    an.x1(textView);
                    break;
                }
                break;
            case 3:
                if (i == 6) {
                    textView.clearFocus();
                    an.x1(textView);
                    break;
                }
                break;
            case 4:
                if (i != 6) {
                    break;
                } else {
                    an.x1(textView);
                    break;
                }
            default:
                if (i != 6) {
                    break;
                } else {
                    an.x1(textView);
                    break;
                }
        }
        return false;
    }
}
