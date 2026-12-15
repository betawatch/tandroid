// default package

import android.view.KeyEvent;
import android.webkit.JsPromptResult;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class pw0 implements TextView.OnEditorActionListener {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ JsPromptResult b;
    public final /* synthetic */ yw3 c;
    public final /* synthetic */ de d;

    public pw0(boolean[] zArr, JsPromptResult jsPromptResult, yw3 yw3Var, de deVar) {
        this.a = zArr;
        this.b = jsPromptResult;
        this.c = yw3Var;
        this.d = deVar;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        boolean[] zArr = this.a;
        if (!zArr[0]) {
            zArr[0] = true;
            this.b.confirm(this.c.getText().toString());
            this.d.dismiss();
        }
        return true;
    }
}
