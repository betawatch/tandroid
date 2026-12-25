// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class il1 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jl1 b;

    public /* synthetic */ il1(jl1 jl1Var, byte b) {
        this.a = b;
        this.b = jl1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        hl1 hl1Var;
        switch (this.a) {
            case 0:
                jl1 jl1Var = this.b;
                y3b y3bVar = jl1Var.a;
                if (y3bVar != null && jl1Var.l0 == 0 && (hl1Var = jl1Var.c) != null) {
                    y3bVar.a(hl1Var.a.length() > 0, true);
                    break;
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
        switch (this.a) {
            case 0:
                break;
            default:
                jl1 jl1Var = this.b;
                jl1Var.j0(jl1Var.x.getText().toString());
                break;
        }
    }

    private final void a(Editable editable) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
