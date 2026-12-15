// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ima implements ov3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ kv7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ ima(kv7 kv7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = kv7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override // ov3
    public final void a(jza jzaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        kv7 kv7Var = this.c;
        switch (b) {
            case 0:
                ((qna) kv7Var).F0((tna) view, iArr, f / 1000.0f);
                break;
            default:
                ((xma) kv7Var).d.F0(view, iArr, f / 1000.0f);
                break;
        }
    }
}
