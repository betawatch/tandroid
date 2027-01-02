// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bm5 extends ActionBarLayout {
    public final /* synthetic */ tf0 C1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm5(Activity activity, tf0 tf0Var) {
        super(activity, false);
        this.C1 = tf0Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarLayout, hm5
    public final ny0 getBottomSheet() {
        return ((ny0[]) this.C1.b)[0];
    }
}
