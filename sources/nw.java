// default package

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nw extends HorizontalScrollView {
    public final /* synthetic */ mp5 a;
    public final /* synthetic */ pw b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw(pw pwVar, Activity activity, mp5 mp5Var) {
        super(activity);
        this.b = pwVar;
        this.a = mp5Var;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        pw pwVar;
        TL_iv.pageBlockPreformatted pageblockpreformatted;
        super.onScrollChanged(i, i2, i3, i4);
        mp5 mp5Var = this.a;
        if (mp5Var.d != null) {
            mp5Var.d = null;
            mp5Var.f = null;
        }
        pw pwVar2 = this.b;
        TL_iv.pageBlockPreformatted pageblockpreformatted2 = pwVar2.f;
        if (pageblockpreformatted2 == null || !pageblockpreformatted2.diff || pwVar2.n) {
            return;
        }
        my myVar = pwVar2.b;
        if (myVar != null) {
            myVar.L = i;
        }
        if (pwVar2.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) pwVar2.getParent();
            for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                View childAt = viewGroup.getChildAt(i5);
                if (childAt != pwVar2 && (childAt instanceof pw) && (pageblockpreformatted = (pwVar = (pw) childAt).f) != null && pageblockpreformatted.diff) {
                    pwVar.n = true;
                    pwVar.d.scrollTo(i, 0);
                    pwVar.n = false;
                }
            }
        }
    }
}
