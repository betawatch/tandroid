// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n7a implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df b;

    public /* synthetic */ n7a(df dfVar, byte b) {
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
