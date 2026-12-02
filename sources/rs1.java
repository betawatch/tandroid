// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class rs1 extends hw1 {
    public final /* synthetic */ bw1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs1(bw1 bw1Var, Context context, stb stbVar, lr1 lr1Var, im0 im0Var) {
        super(context, stbVar, lr1Var, im0Var);
        this.N = bw1Var;
    }

    @Override // hw1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.N.Bd.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
