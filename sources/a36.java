// default package

import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s b;
    public final /* synthetic */ int c;

    public /* synthetic */ a36(s sVar, int i, byte b) {
        this.a = b;
        this.b = sVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j36 j36Var;
        byte b = this.a;
        int i = this.c;
        s sVar = this.b;
        switch (b) {
            case 0:
                if (i == sVar.J1 && (j36Var = sVar.a) != null) {
                    ((ao1) j36Var).b.Md.a(false, true);
                    break;
                }
                break;
            default:
                if (i == sVar.J1) {
                    sVar.v();
                    sVar.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
