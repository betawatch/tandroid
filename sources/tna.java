// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class tna implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ noa b;

    public /* synthetic */ tna(noa noaVar, byte b) {
        this.a = b;
        this.b = noaVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                nm.h3(new l8a(this, (byte) 18));
                break;
            default:
                noa noaVar = this.b;
                goa goaVar = noaVar.E1;
                scb scbVar = noaVar.K1;
                jv4 jv4Var = noaVar.s2;
                if (!TextUtils.isEmpty(jv4Var.r.getText())) {
                    noaVar.z0(false);
                }
                if (noaVar.u2) {
                    String obj = jv4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (scbVar != null) {
                            scbVar.d.setText(fj6.M0(2131747703, null));
                        }
                    } else if (noaVar.z1.getAdapter() != goaVar) {
                        int D0 = noaVar.D0();
                        scbVar.d.setText(fj6.M0(2131747703, null));
                        scbVar.e(false, true);
                        noaVar.z0(false);
                        goaVar.f();
                        if (D0 > 0) {
                            noaVar.B1.g1(0, -D0);
                        }
                    }
                    koa koaVar = noaVar.G1;
                    if (koaVar != null) {
                        koaVar.E(obj);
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
