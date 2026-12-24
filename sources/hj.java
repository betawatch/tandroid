// default package

import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ hj(byte b) {
        this.a = b;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        switch (this.a) {
            case 0:
                cn.x1(textView);
                break;
            case 1:
                if (i != 6) {
                    break;
                } else {
                    cn.x1(textView);
                    break;
                }
            case 2:
                if (i == 6) {
                    textView.clearFocus();
                    cn.x1(textView);
                    break;
                }
                break;
            case 3:
                if (i == 6) {
                    textView.clearFocus();
                    cn.x1(textView);
                    break;
                }
                break;
            case 4:
                if (i != 6) {
                    break;
                } else {
                    cn.x1(textView);
                    break;
                }
            default:
                if (i != 6) {
                    break;
                } else {
                    cn.x1(textView);
                    break;
                }
        }
        return false;
    }
}
