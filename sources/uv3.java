// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class uv3 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ fw3 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ wv3 d;

    public uv3(wv3 wv3Var, int i, fw3 fw3Var, boolean z) {
        this.d = wv3Var;
        this.a = i;
        this.b = fw3Var;
        this.c = z;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        wv3 wv3Var = this.d;
        boolean z = wv3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                wv3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                fw3 fw3Var = this.b;
                fw3Var.setText(subSequence);
                fw3Var.setSelection(fw3Var.length());
                wv3Var.a = false;
            }
            wv3Var.b(editable);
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
        zn znVar = wv3Var.y;
        if (znVar == null || i <= 0) {
            return;
        }
        znVar.a();
        wv3Var.c();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
