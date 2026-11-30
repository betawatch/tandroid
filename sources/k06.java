// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k06 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ sqa c;
    public final /* synthetic */ Object d;

    public /* synthetic */ k06(sqa sqaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = sqaVar;
        this.d = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        sqa sqaVar = this.c;
        switch (b) {
            case 0:
                b16 b16Var = (b16) sqaVar;
                if (b16Var.Q1 == ((p06) obj)) {
                    b16Var.Q1 = null;
                }
                b16Var.q0(false);
                b16Var.E0(i);
                break;
            default:
                h08 h08Var = (h08) sqaVar;
                h08Var.e2 = null;
                if (((boolean[]) obj)[0]) {
                    h08Var.y0(false);
                }
                h08Var.Q0(i);
                break;
        }
    }
}
