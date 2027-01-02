// default package

import android.view.KeyEvent;
import android.webkit.JsPromptResult;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jw0 implements TextView.OnEditorActionListener {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ JsPromptResult b;
    public final /* synthetic */ ou3 c;
    public final /* synthetic */ bf d;

    public jw0(boolean[] zArr, JsPromptResult jsPromptResult, ou3 ou3Var, bf bfVar) {
        this.a = zArr;
        this.b = jsPromptResult;
        this.c = ou3Var;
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
