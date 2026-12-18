// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f7a implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ee b;

    public /* synthetic */ f7a(ee eeVar, byte b) {
        this.a = b;
        this.b = eeVar;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        ee eeVar = this.b;
        switch (b) {
            case 0:
                cm.w1(textView);
                View d = eeVar.d(-1);
                if (d != null) {
                    d.callOnClick();
                }
                return false;
            default:
                if (i != 6) {
                    return false;
                }
                eeVar.d(-1).callOnClick();
                return true;
        }
    }
}
