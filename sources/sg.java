// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                an7 an7Var = (an7) obj;
                if (i == 6) {
                    String obj2 = pkVar.getText().toString();
                    if (obj2.length() > i2) {
                        nm.E3(pkVar);
                    } else {
                        an7Var.a(obj2);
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
                c61 c61Var = (c61) editTextBoldCursor;
                eub eubVar = (eub) obj;
                if (i == 6) {
                    String obj3 = c61Var.getText().toString();
                    if (obj3.length() > 32) {
                        nm.E3(c61Var);
                    } else {
                        j61 d = j61.d(i2);
                        eub c = d.c(eubVar.link);
                        if (c != null) {
                            u4c u4cVar = new u4c();
                            u4cVar.message = c.message;
                            u4cVar.entities = c.entities;
                            u4cVar.title = obj3;
                            d.b(c, u4cVar, null);
                        }
                        ze zeVar2 = zeVarArr[0];
                        if (zeVar2 != null) {
                            zeVar2.dismiss();
                        }
                        if (zeVarArr[0] == f61.f) {
                            f61.f = null;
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
