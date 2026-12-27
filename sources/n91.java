// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n91 extends k91 {
    public final /* synthetic */ w91 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n91(w91 w91Var, Context context) {
        super(context);
        this.d = w91Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = an.M(5.0f);
        this.a.setOnClickListener(new j1(this, (byte) 29));
    }
}
