// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qv3 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ bw3 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ sv3 d;

    public qv3(sv3 sv3Var, int i, bw3 bw3Var, boolean z) {
        this.d = sv3Var;
        this.a = i;
        this.b = bw3Var;
        this.c = z;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        sv3 sv3Var = this.d;
        boolean z = sv3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                sv3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                bw3 bw3Var = this.b;
                bw3Var.setText(subSequence);
                bw3Var.setSelection(bw3Var.length());
                sv3Var.a = false;
            }
            sv3Var.b(editable);
        }
        if (this.c) {
            while (true) {
                int indexOf = editable.toString().indexOf("\n");
                if (indexOf < 0) {
                    break;
                } else {
                    editable.delete(indexOf, indexOf + 1);
                }
            }
        }
        un unVar = sv3Var.y;
        if (unVar == null || i <= 0) {
            return;
        }
        unVar.a();
        sv3Var.c();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
