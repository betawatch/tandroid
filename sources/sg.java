// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ze[] c;
    public final /* synthetic */ View d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ Object f;

    public /* synthetic */ sg(EditTextBoldCursor editTextBoldCursor, int i, Object obj, ze[] zeVarArr, View view, byte b) {
        this.a = b;
        this.e = editTextBoldCursor;
        this.b = i;
        this.f = obj;
        this.c = zeVarArr;
        this.d = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        View view = this.d;
        ze[] zeVarArr = this.c;
        Object obj = this.f;
        int i2 = this.b;
        EditTextBoldCursor editTextBoldCursor = this.e;
        switch (b) {
            case 0:
                pk pkVar = (pk) editTextBoldCursor;
                vl7 vl7Var = (vl7) obj;
                if (i == 6) {
                    String obj2 = pkVar.getText().toString();
                    if (obj2.length() > i2) {
                        nm.E3(pkVar);
                    } else {
                        vl7Var.a(obj2);
                        ze zeVar = zeVarArr[0];
                        if (zeVar != null) {
                            zeVar.dismiss();
                        }
                        if (view != null) {
                            view.requestFocus();
                        }
                    }
                    break;
                }
                break;
            default:
                b61 b61Var = (b61) editTextBoldCursor;
                wrb wrbVar = (wrb) obj;
                if (i == 6) {
                    String obj3 = b61Var.getText().toString();
                    if (obj3.length() > 32) {
                        nm.E3(b61Var);
                    } else {
                        i61 d = i61.d(i2);
                        wrb c = d.c(wrbVar.link);
                        if (c != null) {
                            d2c d2cVar = new d2c();
                            d2cVar.message = c.message;
                            d2cVar.entities = c.entities;
                            d2cVar.title = obj3;
                            d.b(c, d2cVar, null);
                        }
                        ze zeVar2 = zeVarArr[0];
                        if (zeVar2 != null) {
                            zeVar2.dismiss();
                        }
                        if (zeVarArr[0] == e61.f) {
                            e61.f = null;
                        }
                        if (view != null) {
                            view.requestFocus();
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }
}
