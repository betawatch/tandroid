// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class g29 implements vjf, wjf {
    public final /* synthetic */ l29 a;

    public /* synthetic */ g29(l29 l29Var) {
        this.a = l29Var;
    }

    @Override // wjf
    public final Boolean f(zef zefVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (zefVar.a == 16) {
            Object obj = zefVar.H;
            if (!(obj instanceof o29) || !((o29) obj).g) {
                this.a.p0(zefVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.m0((zef) obj, (View) obj2);
    }
}
