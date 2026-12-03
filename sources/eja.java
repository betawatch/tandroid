// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class eja implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yja b;

    public /* synthetic */ eja(yja yjaVar, byte b) {
        this.a = b;
        this.b = yjaVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                ol.d3(new e1a(this, (byte) 22));
                break;
            default:
                yja yjaVar = this.b;
                rja rjaVar = yjaVar.B1;
                s8b s8bVar = yjaVar.H1;
                it4 it4Var = yjaVar.p2;
                if (!TextUtils.isEmpty(it4Var.r.getText())) {
                    yjaVar.y0(false);
                }
                if (yjaVar.r2) {
                    String obj = it4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (s8bVar != null) {
                            s8bVar.d.setText(of6.M0(2131747885, null));
                        }
                    } else if (yjaVar.w1.getAdapter() != rjaVar) {
                        int C0 = yjaVar.C0();
                        s8bVar.d.setText(of6.M0(2131747885, null));
                        s8bVar.e(false, true);
                        yjaVar.y0(false);
                        rjaVar.f();
                        if (C0 > 0) {
                            yjaVar.y1.g1(0, -C0);
                        }
                    }
                    vja vjaVar = yjaVar.D1;
                    if (vjaVar != null) {
                        vjaVar.E(obj);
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
