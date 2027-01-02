// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class kua implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qjf b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ kua(byte b, qjf qjfVar, boolean[] zArr) {
        this.a = b;
        this.b = qjfVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        qjf qjfVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    qjfVar.a(0L, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0]) {
                    qjfVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    qjfVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
        }
    }
}
