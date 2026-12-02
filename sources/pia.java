// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class pia implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jja b;

    public /* synthetic */ pia(jja jjaVar, byte b) {
        this.a = b;
        this.b = jjaVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                gl.d3(new n0a(this, (byte) 23));
                break;
            default:
                jja jjaVar = this.b;
                cja cjaVar = jjaVar.B1;
                a8b a8bVar = jjaVar.H1;
                ps4 ps4Var = jjaVar.p2;
                if (!TextUtils.isEmpty(ps4Var.r.getText())) {
                    jjaVar.y0(false);
                }
                if (jjaVar.r2) {
                    String obj = ps4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (a8bVar != null) {
                            a8bVar.d.setText(ue6.M0(2131747885, null));
                        }
                    } else if (jjaVar.w1.getAdapter() != cjaVar) {
                        int C0 = jjaVar.C0();
                        a8bVar.d.setText(ue6.M0(2131747885, null));
                        a8bVar.e(false, true);
                        jjaVar.y0(false);
                        cjaVar.f();
                        if (C0 > 0) {
                            jjaVar.y1.g1(0, -C0);
                        }
                    }
                    gja gjaVar = jjaVar.D1;
                    if (gjaVar != null) {
                        gjaVar.E(obj);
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
