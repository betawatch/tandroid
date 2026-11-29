// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class jga implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dha b;

    public /* synthetic */ jga(dha dhaVar, byte b) {
        this.a = b;
        this.b = dhaVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                hm.c3(new xy9(this, (byte) 20));
                break;
            default:
                dha dhaVar = this.b;
                wga wgaVar = dhaVar.F1;
                v5b v5bVar = dhaVar.L1;
                tr4 tr4Var = dhaVar.t2;
                if (!TextUtils.isEmpty(tr4Var.r.getText())) {
                    dhaVar.E0(false);
                }
                if (dhaVar.v2) {
                    String obj = tr4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (v5bVar != null) {
                            v5bVar.d.setText(nd6.M0(2131747866, null));
                        }
                    } else if (dhaVar.A1.getAdapter() != wgaVar) {
                        int I0 = dhaVar.I0();
                        v5bVar.d.setText(nd6.M0(2131747866, null));
                        v5bVar.e(false, true);
                        dhaVar.E0(false);
                        wgaVar.f();
                        if (I0 > 0) {
                            dhaVar.C1.g1(0, -I0);
                        }
                    }
                    aha ahaVar = dhaVar.H1;
                    if (ahaVar != null) {
                        ahaVar.E(obj);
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
