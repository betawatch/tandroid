// default package

import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
