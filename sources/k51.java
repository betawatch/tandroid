// default package

import android.content.Context;
import android.text.Editable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class k51 extends zv3 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ m51 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k51(m51 m51Var, Context context, String str, int i, wue wueVar, byte b) {
        super(context, str, false, false, i, wueVar);
        this.I = b;
        switch (b) {
            case 1:
                this.J = m51Var;
                super(context, str, true, false, i, wueVar);
                break;
            default:
                this.J = m51Var;
                break;
        }
    }

    @Override // zv3
    public final void a(boolean z) {
        za zaVar;
        za zaVar2;
        byte b = this.I;
        m51 m51Var = this.J;
        switch (b) {
            case 0:
                if (z && (zaVar = m51Var.a) != null) {
                    zaVar.E0(2);
                    break;
                }
                break;
            default:
                if (z && (zaVar2 = m51Var.a) != null) {
                    zaVar2.E0(3);
                    break;
                }
                break;
        }
    }

    @Override // zv3
    public final void b(Editable editable) {
        byte b = this.I;
        m51 m51Var = this.J;
        switch (b) {
            case 0:
                m51Var.n.c(m51Var.s.getText().toString(), m51Var.w.getText().toString());
                m51Var.n0(true);
                break;
            default:
                m51Var.n.c(m51Var.s.getText().toString(), m51Var.w.getText().toString());
                m51Var.n0(true);
                break;
        }
    }
}
