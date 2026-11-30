// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class uk7 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new uk7());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        vk7 vk7Var = (vk7) view;
        vk7Var.a(tacVar.d, tacVar.A, (rab) tacVar.H);
        vk7Var.b(tacVar.e, false);
        boolean z2 = tacVar.f;
        if (vk7Var.h != z2) {
            vk7Var.h = z2;
            vk7Var.G.a(z2);
            vk7Var.invalidate();
        }
        vk7Var.setOnCheckboxClick(tacVar.E);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new vk7(context, kqbVar);
    }
}
