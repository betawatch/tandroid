// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sla implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nma b;

    public /* synthetic */ sla(nma nmaVar, byte b) {
        this.a = b;
        this.b = nmaVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                bm.f3(new jea(this, (byte) 3));
                break;
            default:
                nma nmaVar = this.b;
                fma fmaVar = nmaVar.B1;
                kbb kbbVar = nmaVar.H1;
                bu4 bu4Var = nmaVar.p2;
                if (!TextUtils.isEmpty(bu4Var.r.getText())) {
                    nmaVar.y0(false);
                }
                if (nmaVar.r2) {
                    String obj = bu4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (kbbVar != null) {
                            kbbVar.d.setText(kh6.M0(2131747837, null));
                        }
                    } else if (nmaVar.w1.getAdapter() != fmaVar) {
                        int C0 = nmaVar.C0();
                        kbbVar.d.setText(kh6.M0(2131747837, null));
                        kbbVar.e(false, true);
                        nmaVar.y0(false);
                        fmaVar.f();
                        if (C0 > 0) {
                            nmaVar.y1.g1(0, -C0);
                        }
                    }
                    kma kmaVar = nmaVar.D1;
                    if (kmaVar != null) {
                        kmaVar.E(obj);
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
