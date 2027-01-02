// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class u1b implements vjf, wjf {
    public final /* synthetic */ StickersActivity a;

    @Override // wjf
    public final Boolean f(zef zefVar, View view, Integer num, Float f, Float f2) {
        StickersActivity stickersActivity = this.a;
        boolean z = false;
        if (stickersActivity.x.isEmpty() && (zefVar.H instanceof jpd)) {
            stickersActivity.z0((j1b) view);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.t0((zef) obj, (View) obj2);
    }
}
