// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class it1 extends oo0 {
    public final /* synthetic */ lt1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public it1(lt1 lt1Var, Context context, int i, trb trbVar) {
        super(i, trbVar, context);
        this.f = lt1Var;
    }

    @Override // oo0
    public final int getSideMenuWidth() {
        cv1 cv1Var = this.f.R;
        int i = cv1.Ed;
        return cv1Var.m7();
    }
}
