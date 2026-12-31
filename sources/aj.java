// default package

import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ aj(byte b) {
        this.a = b;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        switch (this.a) {
            case 0:
                pm.x1(textView);
                break;
            case 1:
                if (i != 6) {
                    break;
                } else {
                    pm.x1(textView);
                    break;
                }
            case 2:
                if (i == 6) {
                    textView.clearFocus();
                    pm.x1(textView);
                    break;
                }
                break;
            case 3:
                if (i == 6) {
                    textView.clearFocus();
                    pm.x1(textView);
                    break;
                }
                break;
            case 4:
                if (i != 6) {
                    break;
                } else {
                    pm.x1(textView);
                    break;
                }
            default:
                if (i != 6) {
                    break;
                } else {
                    pm.x1(textView);
                    break;
                }
        }
        return false;
    }
}
