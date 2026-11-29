// default package

import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mi implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ mi(byte b) {
        this.a = b;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        switch (this.a) {
            case 0:
                hm.t1(textView);
                break;
            case 1:
                if (i != 6) {
                    break;
                } else {
                    hm.t1(textView);
                    break;
                }
            case 2:
                if (i == 6) {
                    textView.clearFocus();
                    hm.t1(textView);
                    break;
                }
                break;
            case 3:
                if (i == 6) {
                    textView.clearFocus();
                    hm.t1(textView);
                    break;
                }
                break;
            case 4:
                if (i != 6) {
                    break;
                } else {
                    hm.t1(textView);
                    break;
                }
            default:
                if (i != 6) {
                    break;
                } else {
                    hm.t1(textView);
                    break;
                }
        }
        return false;
    }
}
