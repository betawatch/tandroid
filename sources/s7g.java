// default package

import android.util.Base64;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class s7g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v7g b;

    public /* synthetic */ s7g(v7g v7gVar, byte b) {
        this.a = b;
        this.b = v7gVar;
    }

    private final void a() {
        v7g v7gVar = this.b;
        v7gVar.g();
        synchronized (v7gVar.a) {
            if (v7gVar.u) {
                return;
            }
            pm.i3(new s7g(v7gVar, (byte) 2), 1000L);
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
                v7g v7gVar = this.b;
                vy5 vy5Var = v7gVar.p;
                if (vy5Var != null) {
                    try {
                        if (!i8g.c.b()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        vy5Var.a.postMessage("{\"t\":\"close\"}");
                    } catch (Exception unused) {
                    }
                }
                v7gVar.g();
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
                v7g v7gVar2 = this.b;
                while (true) {
                    synchronized (v7gVar2.a) {
                        vy5 vy5Var2 = v7gVar2.p;
                        if (!v7gVar2.u && vy5Var2 != null && v7gVar2.r && !v7gVar2.n.isEmpty()) {
                            byte[] bArr = (byte[]) v7gVar2.n.removeFirst();
                            v7gVar2.w -= bArr.length;
                            try {
                                if (!v7gVar2.q) {
                                    String str = "tproxy-base64:" + Base64.encodeToString(bArr, 2);
                                    if (!i8g.c.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    vy5Var2.a.postMessage(str);
                                } else {
                                    if (!i8g.a.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    vy5Var2.a.postMessageWithPayload(new tz0(new z6g(bArr)));
                                }
                            } catch (Exception e) {
                                qe4.g(e, true);
                                v7gVar2.h();
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }
}
