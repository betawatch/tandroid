// default package

import android.util.Base64;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class j1d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m1d b;

    public /* synthetic */ j1d(m1d m1dVar, byte b) {
        this.a = b;
        this.b = m1dVar;
    }

    private final void a() {
        m1d m1dVar = this.b;
        m1dVar.g();
        synchronized (m1dVar.a) {
            if (m1dVar.u) {
                return;
            }
            gl.e3(new j1d(m1dVar, (byte) 2), 1000L);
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
                m1d m1dVar = this.b;
                dw5 dw5Var = m1dVar.p;
                if (dw5Var != null) {
                    try {
                        if (!z1d.c.b()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        dw5Var.a.postMessage("{\"t\":\"close\"}");
                    } catch (Exception unused) {
                    }
                }
                m1dVar.g();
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
                m1d m1dVar2 = this.b;
                while (true) {
                    synchronized (m1dVar2.a) {
                        dw5 dw5Var2 = m1dVar2.p;
                        if (!m1dVar2.u && dw5Var2 != null && m1dVar2.r && !m1dVar2.n.isEmpty()) {
                            byte[] bArr = (byte[]) m1dVar2.n.removeFirst();
                            m1dVar2.w -= bArr.length;
                            try {
                                if (!m1dVar2.q) {
                                    String str = "tproxy-base64:" + Base64.encodeToString(bArr, 2);
                                    if (!z1d.c.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    dw5Var2.a.postMessage(str);
                                } else {
                                    if (!z1d.a.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    dw5Var2.a.postMessageWithPayload(new py0(new p0d(bArr)));
                                }
                            } catch (Exception e) {
                                yc4.g(e, true);
                                m1dVar2.h();
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }
}
