// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class j7f implements s84, vjf, wjf {
    public final /* synthetic */ c8f a;

    public /* synthetic */ j7f(c8f c8fVar) {
        this.a = c8fVar;
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        this.a.e();
    }

    @Override // wjf
    public final Boolean f(zef zefVar, View view, Integer num, Float f, Float f2) {
        c8f c8fVar = this.a;
        boolean z = false;
        if (!c8fVar.N.n3 && !c8fVar.y.n3) {
            Object obj = zefVar.H;
            if (obj instanceof xvb) {
                z = c8fVar.l((xvb) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zef zefVar = (zef) obj;
        c8f c8fVar = this.a;
        if (c8fVar.n) {
            qjf qjfVar = c8fVar.m0;
            if (qjfVar != null) {
                qjfVar.a(Long.valueOf(zefVar.C), Boolean.FALSE);
                return;
            }
            return;
        }
        if (zefVar.C == -2) {
            Runnable runnable = c8fVar.l0;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        qjf qjfVar2 = c8fVar.k0;
        if (qjfVar2 != null) {
            qjfVar2.a(Integer.valueOf(zefVar.d), Boolean.FALSE);
        }
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
