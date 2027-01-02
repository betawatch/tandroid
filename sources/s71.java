// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s71 extends p71 {
    public final /* synthetic */ b81 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s71(b81 b81Var, Context context) {
        super(context);
        this.d = b81Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = pm.M(5.0f);
        this.a.setOnClickListener(new j1(this, (byte) 29));
    }
}
