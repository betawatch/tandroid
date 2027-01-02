// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hca implements gt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ fq7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ hca(fq7 fq7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = fq7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override // gt3
    public final void a(eoa eoaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        fq7 fq7Var = this.c;
        switch (b) {
            case 0:
                ((lda) fq7Var).G0((oda) view, iArr, f / 1000.0f);
                break;
            default:
                ((uca) fq7Var).d.G0(view, iArr, f / 1000.0f);
                break;
        }
    }
}
