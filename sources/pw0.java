// default package

import android.view.KeyEvent;
import android.webkit.JsPromptResult;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class pw0 implements TextView.OnEditorActionListener {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ JsPromptResult b;
    public final /* synthetic */ xw3 c;
    public final /* synthetic */ de d;

    public pw0(boolean[] zArr, JsPromptResult jsPromptResult, xw3 xw3Var, de deVar) {
        this.a = zArr;
        this.b = jsPromptResult;
        this.c = xw3Var;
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
