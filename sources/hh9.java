// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hh9 implements cge, dge {
    public final /* synthetic */ mh9 a;

    public /* synthetic */ hh9(mh9 mh9Var) {
        this.a = mh9Var;
    }

    @Override // dge
    public final Boolean e(zae zaeVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (zaeVar.a == 16) {
            Object obj = zaeVar.H;
            if (!(obj instanceof ph9) || !((ph9) obj).g) {
                this.a.q0(zaeVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.o0((zae) obj, (View) obj2);
    }
}
