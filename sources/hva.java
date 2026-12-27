// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hva implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bwa b;

    public /* synthetic */ hva(bwa bwaVar, byte b) {
        this.a = b;
        this.b = bwaVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                an.h3(new xia(this, (byte) 13));
                break;
            default:
                bwa bwaVar = this.b;
                uva uvaVar = bwaVar.E1;
                ilb ilbVar = bwaVar.K1;
                hz4 hz4Var = bwaVar.s2;
                if (!TextUtils.isEmpty(hz4Var.r.getText())) {
                    bwaVar.z0(false);
                }
                if (bwaVar.u2) {
                    String obj = hz4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (ilbVar != null) {
                            ilbVar.d.setText(oo6.M0(2131747736, null));
                        }
                    } else if (bwaVar.z1.getAdapter() != uvaVar) {
                        int D0 = bwaVar.D0();
                        ilbVar.d.setText(oo6.M0(2131747736, null));
                        ilbVar.e(false, true);
                        bwaVar.z0(false);
                        uvaVar.f();
                        if (D0 > 0) {
                            bwaVar.B1.g1(0, -D0);
                        }
                    }
                    yva yvaVar = bwaVar.G1;
                    if (yvaVar != null) {
                        yvaVar.E(obj);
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
