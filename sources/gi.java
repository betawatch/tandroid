// default package

import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
                bm.x1(textView);
                break;
            case 1:
                if (i != 6) {
                    break;
                } else {
                    bm.x1(textView);
                    break;
                }
            case 2:
                if (i == 6) {
                    textView.clearFocus();
                    bm.x1(textView);
                    break;
                }
                break;
            case 3:
                if (i == 6) {
                    textView.clearFocus();
                    bm.x1(textView);
                    break;
                }
                break;
            case 4:
                if (i != 6) {
                    break;
                } else {
                    bm.x1(textView);
                    break;
                }
            default:
                if (i != 6) {
                    break;
                } else {
                    bm.x1(textView);
                    break;
                }
        }
        return false;
    }
}
