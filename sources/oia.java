// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class oia implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ija b;

    public /* synthetic */ oia(ija ijaVar, byte b) {
        this.a = b;
        this.b = ijaVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                gl.d3(new w0a(this, (byte) 21));
                break;
            default:
                ija ijaVar = this.b;
                bja bjaVar = ijaVar.B1;
                z7b z7bVar = ijaVar.H1;
                qs4 qs4Var = ijaVar.p2;
                if (!TextUtils.isEmpty(qs4Var.r.getText())) {
                    ijaVar.y0(false);
                }
                if (ijaVar.r2) {
                    String obj = qs4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (z7bVar != null) {
                            z7bVar.d.setText(ve6.M0(2131747890, null));
                        }
                    } else if (ijaVar.w1.getAdapter() != bjaVar) {
                        int C0 = ijaVar.C0();
                        z7bVar.d.setText(ve6.M0(2131747890, null));
                        z7bVar.e(false, true);
                        ijaVar.y0(false);
                        bjaVar.f();
                        if (C0 > 0) {
                            ijaVar.y1.g1(0, -C0);
                        }
                    }
                    fja fjaVar = ijaVar.D1;
                    if (fjaVar != null) {
                        fjaVar.E(obj);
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
