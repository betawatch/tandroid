// default package

import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
