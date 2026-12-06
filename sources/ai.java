// default package

import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ai implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ ai(byte b) {
        this.a = b;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        switch (this.a) {
            case 0:
                ul.v1(textView);
                break;
            case 1:
                if (i != 6) {
                    break;
                } else {
                    ul.v1(textView);
                    break;
                }
            case 2:
                if (i == 6) {
                    textView.clearFocus();
                    ul.v1(textView);
                    break;
                }
                break;
            case 3:
                if (i == 6) {
                    textView.clearFocus();
                    ul.v1(textView);
                    break;
                }
                break;
            case 4:
                if (i != 6) {
                    break;
                } else {
                    ul.v1(textView);
                    break;
                }
            default:
                if (i != 6) {
                    break;
                } else {
                    ul.v1(textView);
                    break;
                }
        }
        return false;
    }
}
