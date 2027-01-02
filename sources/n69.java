// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class n69 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new n69());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        r67 r67Var = (r67) view;
        r67Var.a((TLObject) zefVar.H, zefVar.A, true);
        r67Var.setOnClickListener(zefVar.E);
    }

    @Override // yef
    public final boolean c(zef zefVar, zef zefVar2) {
        return zefVar.C == zefVar2.C;
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        r67 r67Var = new r67(context);
        r67Var.setBackground(eve.L0(false));
        return r67Var;
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        return zefVar.C == zefVar2.C;
    }
}
