// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class t7a implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef b;

    public /* synthetic */ t7a(ef efVar, byte b) {
        this.a = b;
        this.b = efVar;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        ef efVar = this.b;
        switch (b) {
            case 0:
                cn.x1(textView);
                View d = efVar.d(-1);
                if (d != null) {
                    d.callOnClick();
                }
                return false;
            default:
                if (i != 6) {
                    return false;
                }
                efVar.d(-1).callOnClick();
                return true;
        }
    }
}
