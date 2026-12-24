// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m1a implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ de b;

    public /* synthetic */ m1a(de deVar, byte b) {
        this.a = b;
        this.b = deVar;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        de deVar = this.b;
        switch (b) {
            case 0:
                bm.x1(textView);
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
