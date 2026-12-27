// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g3e implements zf4, cge, dge {
    public final /* synthetic */ z3e a;

    public /* synthetic */ g3e(z3e z3eVar) {
        this.a = z3eVar;
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        this.a.e();
    }

    @Override // dge
    public final Boolean e(zae zaeVar, View view, Integer num, Float f, Float f2) {
        z3e z3eVar = this.a;
        boolean z = false;
        if (!z3eVar.N.n3 && !z3eVar.y.n3) {
            Object obj = zaeVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = z3eVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zae zaeVar = (zae) obj;
        z3e z3eVar = this.a;
        if (z3eVar.n) {
            xfe xfeVar = z3eVar.m0;
            if (xfeVar != null) {
                xfeVar.a(Long.valueOf(zaeVar.C), Boolean.FALSE);
                return;
            }
            return;
        }
        if (zaeVar.C == -2) {
            Runnable runnable = z3eVar.l0;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        xfe xfeVar2 = z3eVar.k0;
        if (xfeVar2 != null) {
            xfeVar2.a(Integer.valueOf(zaeVar.d), Boolean.FALSE);
        }
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
