// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tca implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lda b;

    public /* synthetic */ tca(lda ldaVar, byte b) {
        this.a = b;
        this.b = ldaVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                pm.h3(new j1a(this, (byte) 14));
                break;
            default:
                lda ldaVar = this.b;
                v62 v62Var = ldaVar.E1;
                r0b r0bVar = ldaVar.K1;
                br4 br4Var = ldaVar.s2;
                if (!TextUtils.isEmpty(br4Var.r.getText())) {
                    ldaVar.z0(false);
                }
                if (ldaVar.u2) {
                    String obj = br4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (r0bVar != null) {
                            r0bVar.d.setText(md6.M0(2131747703, null));
                        }
                    } else if (ldaVar.z1.getAdapter() != v62Var) {
                        int D0 = ldaVar.D0();
                        r0bVar.d.setText(md6.M0(2131747703, null));
                        r0bVar.e(false, true);
                        ldaVar.z0(false);
                        v62Var.f();
                        if (D0 > 0) {
                            ldaVar.B1.g1(0, -D0);
                        }
                    }
                    ida idaVar = ldaVar.G1;
                    if (idaVar != null) {
                        idaVar.E(obj);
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
