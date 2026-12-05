// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class q71 extends n71 {
    public final /* synthetic */ y71 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q71(y71 y71Var, Context context) {
        super(context);
        this.d = y71Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = pl.M(5.0f);
        this.a.setOnClickListener(new k1(this, (byte) 27));
    }
}
