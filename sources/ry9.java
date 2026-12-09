// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ry9 implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ de b;

    public /* synthetic */ ry9(de deVar, byte b) {
        this.a = b;
        this.b = deVar;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        de deVar = this.b;
        switch (b) {
            case 0:
                bm.w1(textView);
                View d = deVar.d(-1);
                if (d != null) {
                    d.callOnClick();
                }
                return false;
            default:
                if (i != 6) {
                    return false;
                }
                deVar.d(-1).callOnClick();
                return true;
        }
    }
}
