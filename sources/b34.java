// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class b34 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new b34());
    }

    public static aff i(szc szcVar, t24 t24Var, boolean z) {
        aff M = aff.M(b34.class);
        long j = szcVar.set.id;
        long j2 = 1 + j;
        M.d = (int) (j2 ^ (j2 >>> 32));
        M.C = j;
        M.H = szcVar;
        M.I = t24Var;
        M.e = z;
        return M;
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        gr4 gr4Var = (gr4) view;
        Object obj = affVar.H;
        if (obj instanceof dpd) {
            gr4Var.setPack((dpd) obj);
        } else if (obj instanceof szc) {
            TLRPC.Document document = ((t24) affVar.I).e;
            gr4Var.d.setText(((szc) obj).set.short_name);
            gr4Var.c.d(document, null, null, null, false, false);
        }
        gr4Var.a(affVar.e, false);
    }

    @Override // zef
    public final boolean c(aff affVar, aff affVar2) {
        return affVar.C == affVar2.C && affVar.e == affVar2.e;
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        gr4 gr4Var = new gr4(context, wueVar);
        gr4Var.setLayoutParams(new dc9(pm.M(64.0f), -1));
        return gr4Var;
    }

    @Override // zef
    public final boolean e(aff affVar, aff affVar2) {
        return affVar.C == affVar2.C;
    }
}
