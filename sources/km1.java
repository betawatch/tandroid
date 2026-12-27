// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class km1 extends p71 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public km1(n99 n99Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = n99Var;
    }

    @Override // p71
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((wf2) obj).z2();
                break;
            case 1:
                ((wf2) obj).z2();
                break;
            default:
                ((n99) obj).invalidateSelf();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ km1(wf2 wf2Var, wf2 wf2Var2, byte b) {
        super(wf2Var);
        this.k = b;
        this.l = wf2Var2;
    }
}
