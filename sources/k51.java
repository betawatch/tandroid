// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class k51 extends bx3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ e G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k51(m51 m51Var, Context context, String str, int i, k0c k0cVar, byte b) {
        super(context, str, false, false, i, k0cVar);
        this.F = b;
        switch (b) {
            case 1:
                this.G = m51Var;
                super(context, str, true, false, i, k0cVar);
                break;
            default:
                this.G = m51Var;
                break;
        }
    }

    @Override // bx3
    public final void a(boolean z) {
        za zaVar;
        za zaVar2;
        byte b = this.F;
        e eVar = this.G;
        switch (b) {
            case 0:
                if (z && (zaVar = ((m51) eVar).a) != null) {
                    zaVar.E0(2);
                    break;
                }
                break;
            case 1:
                if (z && (zaVar2 = ((m51) eVar).a) != null) {
                    zaVar2.E0(3);
                    break;
                }
                break;
        }
    }

    @Override // bx3
    public final void b(Editable editable) {
        k51 k51Var;
        byte b = this.F;
        e eVar = this.G;
        switch (b) {
            case 0:
                m51 m51Var = (m51) eVar;
                m51Var.n.c(m51Var.s.getText().toString(), m51Var.w.getText().toString());
                m51Var.g0(true);
                break;
            case 1:
                m51 m51Var2 = (m51) eVar;
                m51Var2.n.c(m51Var2.s.getText().toString(), m51Var2.w.getText().toString());
                m51Var2.g0(true);
                break;
            default:
                sf1 sf1Var = (sf1) eVar;
                gxa gxaVar = sf1Var.c;
                if (gxaVar != null && (k51Var = sf1Var.a) != null) {
                    gxaVar.a(!TextUtils.isEmpty(k51Var.getText()), true);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k51(sf1 sf1Var, Context context, String str, k0c k0cVar) {
        super(context, str, false, false, -1, k0cVar);
        this.F = (byte) 2;
        this.G = sf1Var;
    }
}
