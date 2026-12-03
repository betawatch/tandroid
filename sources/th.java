// default package

import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class th implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ th(byte b) {
        this.a = b;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        switch (this.a) {
            case 0:
                ol.u1(textView);
                break;
            case 1:
                if (i != 6) {
                    break;
                } else {
                    ol.u1(textView);
                    break;
                }
            case 2:
                if (i == 6) {
                    textView.clearFocus();
                    ol.u1(textView);
                    break;
                }
                break;
            case 3:
                if (i == 6) {
                    textView.clearFocus();
                    ol.u1(textView);
                    break;
                }
                break;
            case 4:
                if (i != 6) {
                    break;
                } else {
                    ol.u1(textView);
                    break;
                }
            default:
                if (i != 6) {
                    break;
                } else {
                    ol.u1(textView);
                    break;
                }
        }
        return false;
    }
}
