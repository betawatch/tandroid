// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fh4 extends fl4 {
    public final /* synthetic */ byte b0;
    public final /* synthetic */ Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fh4(byte b, Context context, Object obj) {
        super(context, null);
        this.b0 = b;
        this.c0 = obj;
    }

    @Override // fl4
    public final int getAdditionalHeight() {
        n47 n47Var;
        switch (this.b0) {
            case 2:
                w49 w49Var = (w49) this.c0;
                if (w49Var.L.isEmpty() || (n47Var = w49Var.N) == null) {
                    return 0;
                }
                return pm.M(8.0f) + n47Var.getMeasuredHeight();
            default:
                return super.getAdditionalHeight();
        }
    }

    @Override // fl4
    public final int getColumnsCount() {
        byte b = this.b0;
        Object obj = this.c0;
        switch (b) {
            case 0:
                return ((oh4) obj).s;
            case 1:
                return ((oh4) ((st) obj).e).s;
            default:
                return super.getColumnsCount();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh4(w49 w49Var, Context context, ave aveVar) {
        super(context, aveVar);
        this.b0 = (byte) 2;
        this.c0 = w49Var;
    }
}
