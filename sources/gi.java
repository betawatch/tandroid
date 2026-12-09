// default package

import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ gi(byte b) {
        this.a = b;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        switch (this.a) {
            case 0:
                bm.w1(textView);
                break;
            case 1:
                if (i != 6) {
                    break;
                } else {
                    bm.w1(textView);
                    break;
                }
            case 2:
                if (i == 6) {
                    textView.clearFocus();
                    bm.w1(textView);
                    break;
                }
                break;
            case 3:
                if (i == 6) {
                    textView.clearFocus();
                    bm.w1(textView);
                    break;
                }
                break;
            case 4:
                if (i != 6) {
                    break;
                } else {
                    bm.w1(textView);
                    break;
                }
            default:
                if (i != 6) {
                    break;
                } else {
                    bm.w1(textView);
                    break;
                }
        }
        return false;
    }
}
