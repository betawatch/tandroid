// default package

import java.io.File;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq3 b;
    public final /* synthetic */ File c;

    public /* synthetic */ kq3(pq3 pq3Var, File file, byte b) {
        this.a = b;
        this.b = pq3Var;
        this.c = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        File file = this.c;
        pq3 pq3Var = this.b;
        switch (b) {
            case 0:
                if (pq3Var.c && pq3Var.r != null) {
                    MediaController.h0(file.getAbsolutePath(), pq3Var.getContext(), 1, null, null, new lq3(pq3Var, (byte) 1));
                    break;
                }
                break;
            case 1:
                pq3Var.r.c(file);
                if (pq3Var.c && pq3Var.r != null) {
                    gl.d3(new kq3(pq3Var, file, b2));
                    break;
                }
                break;
            default:
                MediaController.h0(file.getAbsolutePath(), pq3Var.getContext(), 0, null, null, new lq3(pq3Var, (byte) 2));
                break;
        }
    }
}
