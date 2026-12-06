// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class j06 extends ce9 {
    public final /* synthetic */ n06 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j06(n06 n06Var, Context context) {
        super(context, null);
        this.g3 = n06Var;
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3.p1) {
            return;
        }
        super.requestLayout();
    }
}
