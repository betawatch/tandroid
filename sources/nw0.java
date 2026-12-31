// default package

import android.view.KeyEvent;
import android.webkit.JsPromptResult;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class nw0 implements TextView.OnEditorActionListener {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ JsPromptResult b;
    public final /* synthetic */ xv3 c;
    public final /* synthetic */ bf d;

    public nw0(boolean[] zArr, JsPromptResult jsPromptResult, xv3 xv3Var, bf bfVar) {
        this.a = zArr;
        this.b = jsPromptResult;
        this.c = xv3Var;
        this.d = bfVar;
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
