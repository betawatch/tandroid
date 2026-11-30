// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g49 implements lgc, mgc {
    public final /* synthetic */ l49 a;

    public /* synthetic */ g49(l49 l49Var) {
        this.a = l49Var;
    }

    @Override // mgc
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (accVar.a == 16) {
            Object obj = accVar.H;
            if (!(obj instanceof o49) || !((o49) obj).g) {
                this.a.h0(accVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // lgc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.f0((acc) obj, (View) obj2);
    }
}
