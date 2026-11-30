// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ln3 b;
    public final /* synthetic */ String c;

    public /* synthetic */ gn3(ln3 ln3Var, String str, byte b) {
        this.a = b;
        this.b = ln3Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ln3 ln3Var = this.b;
        switch (b) {
            case 0:
                ln3Var.D(str);
                break;
            default:
                ln3Var.L = str;
                mm3 mm3Var = new mm3(i6c.F0(i6c.K0(str, null, null)), 0L, null, false);
                mm3Var.e = str;
                mm3Var.f = R.drawable.outline_ai_translate2;
                ln3Var.c(mm3Var);
                break;
        }
    }
}
