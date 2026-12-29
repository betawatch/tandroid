// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jz0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ubf b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ jz0(ubf ubfVar, boolean[] zArr) {
        this.b = ubfVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        ubf ubfVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    ubfVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    ubfVar.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ jz0(boolean[] zArr, ubf ubfVar) {
        this.c = zArr;
        this.b = ubfVar;
    }
}
