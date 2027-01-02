// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class j14 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new j14());
    }

    public static zef i(vzc vzcVar, c14 c14Var, boolean z) {
        zef M = zef.M(j14.class);
        long j = vzcVar.set.id;
        long j2 = 1 + j;
        M.d = (int) (j2 ^ (j2 >>> 32));
        M.C = j;
        M.H = vzcVar;
        M.I = c14Var;
        M.e = z;
        return M;
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        mp4 mp4Var = (mp4) view;
        Object obj = zefVar.H;
        if (obj instanceof jpd) {
            mp4Var.setPack((jpd) obj);
        } else if (obj instanceof vzc) {
            dsb dsbVar = ((c14) zefVar.I).e;
            mp4Var.d.setText(((vzc) obj).set.short_name);
            mp4Var.c.d(dsbVar, null, null, null, false, false);
        }
        mp4Var.a(zefVar.e, false);
    }

    @Override // yef
    public final boolean c(zef zefVar, zef zefVar2) {
        return zefVar.C == zefVar2.C && zefVar.e == zefVar2.e;
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        mp4 mp4Var = new mp4(context, aveVar);
        mp4Var.setLayoutParams(new l89(pm.M(64.0f), -1));
        return mp4Var;
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        return zefVar.C == zefVar2.C;
    }
}
