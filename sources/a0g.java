// default package

import android.util.Base64;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class a0g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d0g b;

    public /* synthetic */ a0g(d0g d0gVar, byte b) {
        this.a = b;
        this.b = d0gVar;
    }

    private final void a() {
        d0g d0gVar = this.b;
        d0gVar.g();
        synchronized (d0gVar.a) {
            if (d0gVar.u) {
                return;
            }
            nm.i3(new a0g(d0gVar, (byte) 2), 1000L);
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
                d0g d0gVar = this.b;
                g26 g26Var = d0gVar.p;
                if (g26Var != null) {
                    try {
                        if (!p0g.c.b()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        g26Var.a.postMessage("{\"t\":\"close\"}");
                    } catch (Exception unused) {
                    }
                }
                d0gVar.g();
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
                d0g d0gVar2 = this.b;
                while (true) {
                    synchronized (d0gVar2.a) {
                        g26 g26Var2 = d0gVar2.p;
                        if (!d0gVar2.u && g26Var2 != null && d0gVar2.r && !d0gVar2.n.isEmpty()) {
                            byte[] bArr = (byte[]) d0gVar2.n.removeFirst();
                            d0gVar2.w -= bArr.length;
                            try {
                                if (!d0gVar2.q) {
                                    String str = "tproxy-base64:" + Base64.encodeToString(bArr, 2);
                                    if (!p0g.c.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    g26Var2.a.postMessage(str);
                                } else {
                                    if (!p0g.a.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    g26Var2.a.postMessageWithPayload(new e01(new gzf(bArr)));
                                }
                            } catch (Exception e) {
                                ug4.g(e, true);
                                d0gVar2.h();
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }
}
