// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class jka implements yu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ ut7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ jka(ut7 ut7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = ut7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override // yu3
    public final void a(jxa jxaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        ut7 ut7Var = this.c;
        switch (b) {
            case 0:
                ((qla) ut7Var).F0((tla) view, iArr, f / 1000.0f);
                break;
            default:
                ((yka) ut7Var).d.F0(view, iArr, f / 1000.0f);
                break;
        }
    }
}
