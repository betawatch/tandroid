// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class eoa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xoa b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ e d;
    public final /* synthetic */ s3d e;

    public /* synthetic */ eoa(xoa xoaVar, TLRPC.TL_error tL_error, e eVar, s3d s3dVar, byte b) {
        this.a = b;
        this.b = xoaVar;
        this.c = tL_error;
        this.d = eVar;
        this.e = s3dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s3d s3dVar = this.e;
        e eVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        xoa xoaVar = this.b;
        switch (b) {
            case 0:
                dl.c0(xoaVar.currentAccount, tL_error, eVar, s3dVar, new Object[0]);
                break;
            default:
                dl.c0(xoaVar.currentAccount, tL_error, eVar, s3dVar, new Object[0]);
                break;
        }
    }
}
