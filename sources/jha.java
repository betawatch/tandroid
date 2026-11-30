// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class jha implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dia b;

    public /* synthetic */ jha(dia diaVar, byte b) {
        this.a = b;
        this.b = diaVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                hl.d3(new q0a(this, (byte) 19));
                break;
            default:
                dia diaVar = this.b;
                wha whaVar = diaVar.F1;
                u6b u6bVar = diaVar.L1;
                tr4 tr4Var = diaVar.t2;
                if (!TextUtils.isEmpty(tr4Var.r.getText())) {
                    diaVar.E0(false);
                }
                if (diaVar.v2) {
                    String obj = tr4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (u6bVar != null) {
                            u6bVar.d.setText(xd6.M0(2131747890, null));
                        }
                    } else if (diaVar.A1.getAdapter() != whaVar) {
                        int I0 = diaVar.I0();
                        u6bVar.d.setText(xd6.M0(2131747890, null));
                        u6bVar.e(false, true);
                        diaVar.E0(false);
                        whaVar.f();
                        if (I0 > 0) {
                            diaVar.C1.g1(0, -I0);
                        }
                    }
                    aia aiaVar = diaVar.H1;
                    if (aiaVar != null) {
                        aiaVar.E(obj);
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
