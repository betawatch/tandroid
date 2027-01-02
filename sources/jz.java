// default package

import android.os.Build;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jz extends vbg {
    public final /* synthetic */ byte M;
    public final /* synthetic */ Object N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jz(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.M = b;
        this.N = obj;
    }

    @Override // vbg
    public final mbg b(mbg mbgVar) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 0:
                if (mbgVar == null || ((sz) obj).i(mbgVar)) {
                    return mbgVar;
                }
                int i = Build.VERSION.SDK_INT;
                cbg bbgVar = i >= 34 ? new bbg(mbgVar) : i >= 30 ? new abg(mbgVar) : i >= 29 ? new zag(mbgVar) : new yag(mbgVar);
                bbgVar.c(8, wr5.e);
                return bbgVar.b();
            default:
                return ((ku1) obj).a7(mbgVar);
        }
    }
}
