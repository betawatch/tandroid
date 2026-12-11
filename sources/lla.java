// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class lla implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gma b;

    public /* synthetic */ lla(gma gmaVar, byte b) {
        this.a = b;
        this.b = gmaVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = 1;
        switch (this.a) {
            case 0:
                am.f3(new jia(this, b));
                break;
            default:
                gma gmaVar = this.b;
                yla ylaVar = gmaVar.B1;
                gbb gbbVar = gmaVar.H1;
                zt4 zt4Var = gmaVar.p2;
                if (!TextUtils.isEmpty(zt4Var.r.getText())) {
                    gmaVar.y0(false);
                }
                if (gmaVar.r2) {
                    String obj = zt4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (gbbVar != null) {
                            gbbVar.d.setText(jh6.M0(2131747829, null));
                        }
                    } else if (gmaVar.w1.getAdapter() != ylaVar) {
                        int C0 = gmaVar.C0();
                        gbbVar.d.setText(jh6.M0(2131747829, null));
                        gbbVar.e(false, true);
                        gmaVar.y0(false);
                        ylaVar.f();
                        if (C0 > 0) {
                            gmaVar.y1.g1(0, -C0);
                        }
                    }
                    dma dmaVar = gmaVar.D1;
                    if (dmaVar != null) {
                        dmaVar.E(obj);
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
