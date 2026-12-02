// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ov3 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ zv3 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ qv3 d;

    public ov3(qv3 qv3Var, int i, zv3 zv3Var, boolean z) {
        this.d = qv3Var;
        this.a = i;
        this.b = zv3Var;
        this.c = z;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        qv3 qv3Var = this.d;
        boolean z = qv3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                qv3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                zv3 zv3Var = this.b;
                zv3Var.setText(subSequence);
                zv3Var.setSelection(zv3Var.length());
                qv3Var.a = false;
            }
            qv3Var.b(editable);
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
        tn tnVar = qv3Var.y;
        if (tnVar == null || i <= 0) {
            return;
        }
        tnVar.a();
        qv3Var.c();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
