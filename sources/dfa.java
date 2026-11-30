// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dfa implements lgc, mgc, qu7 {
    public final /* synthetic */ mfa a;

    public /* synthetic */ dfa(mfa mfaVar) {
        this.a = mfaVar;
    }

    @Override // qu7
    public final a7d O(View view, a7d a7dVar) {
        os5 I0 = hl.I0(a7dVar, false);
        int i = I0.d;
        mfa mfaVar = this.a;
        mfaVar.d0 = i;
        int i2 = I0.b;
        if (mfaVar.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = mfaVar.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                mfaVar.Q.setLayoutParams(layoutParams);
            }
        }
        eg0.g(mfaVar.c, i2, i, hl.M(12.0f), mfaVar.e0);
        return a7d.b;
    }

    @Override // mgc
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.i0(accVar, view));
    }

    @Override // lgc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.h0((acc) obj);
    }
}
