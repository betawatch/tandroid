// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m8a implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df b;

    public /* synthetic */ m8a(df dfVar, byte b) {
        this.a = b;
        this.b = dfVar;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        df dfVar = this.b;
        switch (b) {
            case 0:
                an.x1(textView);
                View d = dfVar.d(-1);
                if (d != null) {
                    d.callOnClick();
                }
                return false;
            default:
                if (i != 6) {
                    return false;
                }
                dfVar.d(-1).callOnClick();
                return true;
        }
    }
}
