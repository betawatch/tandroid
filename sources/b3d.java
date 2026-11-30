// default package

import android.util.Base64;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class b3d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e3d b;

    public /* synthetic */ b3d(e3d e3dVar, byte b) {
        this.a = b;
        this.b = e3dVar;
    }

    private final void a() {
        e3d e3dVar = this.b;
        e3dVar.g();
        synchronized (e3dVar.a) {
            if (e3dVar.u) {
                return;
            }
            hl.e3(new b3d(e3dVar, (byte) 2), 1000L);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0087, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        switch (this.a) {
            case 0:
                e3d e3dVar = this.b;
                gx5 gx5Var = e3dVar.p;
                if (gx5Var != null) {
                    try {
                        if (!q3d.c.b()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        gx5Var.a.postMessage("{\"t\":\"close\"}");
                    } catch (Exception unused) {
                    }
                }
                e3dVar.g();
                return;
            case 1:
                this.b.c();
                return;
            case 2:
                this.b.e();
                return;
            case 3:
                a();
                return;
            default:
                e3d e3dVar2 = this.b;
                while (true) {
                    synchronized (e3dVar2.a) {
                        gx5 gx5Var2 = e3dVar2.p;
                        if (!e3dVar2.u && gx5Var2 != null && e3dVar2.r && !e3dVar2.n.isEmpty()) {
                            byte[] bArr = (byte[]) e3dVar2.n.removeFirst();
                            e3dVar2.w -= bArr.length;
                            try {
                                if (!e3dVar2.q) {
                                    String str = "tproxy-base64:" + Base64.encodeToString(bArr, 2);
                                    if (!q3d.c.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    gx5Var2.a.postMessage(str);
                                } else {
                                    if (!q3d.a.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    gx5Var2.a.postMessageWithPayload(new py0(new h2d(bArr)));
                                }
                            } catch (Exception e) {
                                ed4.g(e, true);
                                e3dVar2.h();
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }
}
