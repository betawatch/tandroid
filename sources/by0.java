// default package

import android.view.KeyEvent;
import android.webkit.JsPromptResult;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class by0 implements TextView.OnEditorActionListener {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ JsPromptResult b;
    public final /* synthetic */ r04 c;
    public final /* synthetic */ ef d;

    public by0(boolean[] zArr, JsPromptResult jsPromptResult, r04 r04Var, ef efVar) {
        this.a = zArr;
        this.b = jsPromptResult;
        this.c = r04Var;
        this.d = efVar;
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
