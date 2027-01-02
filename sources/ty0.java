// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ty0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ xjf b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ ty0(xjf xjfVar, boolean[] zArr) {
        this.b = xjfVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        xjf xjfVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    xjfVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    xjfVar.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ty0(boolean[] zArr, xjf xjfVar) {
        this.c = zArr;
        this.b = xjfVar;
    }
}
