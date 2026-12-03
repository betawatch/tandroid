// default package

import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ uh(byte b) {
        this.a = b;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        switch (this.a) {
            case 0:
                pl.v1(textView);
                break;
            case 1:
                if (i != 6) {
                    break;
                } else {
                    pl.v1(textView);
                    break;
                }
            case 2:
                if (i == 6) {
                    textView.clearFocus();
                    pl.v1(textView);
                    break;
                }
                break;
            case 3:
                if (i == 6) {
                    textView.clearFocus();
                    pl.v1(textView);
                    break;
                }
                break;
            case 4:
                if (i != 6) {
                    break;
                } else {
                    pl.v1(textView);
                    break;
                }
            default:
                if (i != 6) {
                    break;
                } else {
                    pl.v1(textView);
                    break;
                }
        }
        return false;
    }
}
