// default package

import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ lh(byte b) {
        this.a = b;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        switch (this.a) {
            case 0:
                gl.u1(textView);
                break;
            case 1:
                if (i != 6) {
                    break;
                } else {
                    gl.u1(textView);
                    break;
                }
            case 2:
                if (i == 6) {
                    textView.clearFocus();
                    gl.u1(textView);
                    break;
                }
                break;
            case 3:
                if (i == 6) {
                    textView.clearFocus();
                    gl.u1(textView);
                    break;
                }
                break;
            case 4:
                if (i != 6) {
                    break;
                } else {
                    gl.u1(textView);
                    break;
                }
            default:
                if (i != 6) {
                    break;
                } else {
                    gl.u1(textView);
                    break;
                }
        }
        return false;
    }
}
