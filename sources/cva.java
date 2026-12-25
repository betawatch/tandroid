// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class cva implements kz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ r28 c;
    public final /* synthetic */ View d;

    public /* synthetic */ cva(r28 r28Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = r28Var;
        this.d = view;
        this.b = iArr;
    }

    @Override // kz3
    public final void a(h8b h8bVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        r28 r28Var = this.c;
        switch (b) {
            case 0:
                ((jwa) r28Var).G0((mwa) view, iArr, f / 1000.0f);
                break;
            default:
                ((rva) r28Var).d.G0(view, iArr, f / 1000.0f);
                break;
        }
    }
}
