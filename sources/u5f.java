// default package

import android.util.Base64;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class u5f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x5f b;

    public /* synthetic */ u5f(x5f x5fVar, byte b) {
        this.a = b;
        this.b = x5fVar;
    }

    private final void a() {
        x5f x5fVar = this.b;
        x5fVar.g();
        synchronized (x5fVar.a) {
            if (x5fVar.u) {
                return;
            }
            an.i3(new u5f(x5fVar, (byte) 2), 1000L);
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
                x5f x5fVar = this.b;
                x76 x76Var = x5fVar.p;
                if (x76Var != null) {
                    try {
                        if (!k6f.c.b()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        x76Var.a.postMessage("{\"t\":\"close\"}");
                    } catch (Exception unused) {
                    }
                }
                x5fVar.g();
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
                x5f x5fVar2 = this.b;
                while (true) {
                    synchronized (x5fVar2.a) {
                        x76 x76Var2 = x5fVar2.p;
                        if (!x5fVar2.u && x76Var2 != null && x5fVar2.r && !x5fVar2.n.isEmpty()) {
                            byte[] bArr = (byte[]) x5fVar2.n.removeFirst();
                            x5fVar2.w -= bArr.length;
                            try {
                                if (!x5fVar2.q) {
                                    String str = "tproxy-base64:" + Base64.encodeToString(bArr, 2);
                                    if (!k6f.c.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    x76Var2.a.postMessage(str);
                                } else {
                                    if (!k6f.a.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    x76Var2.a.postMessageWithPayload(new f11(new a5f(bArr)));
                                }
                            } catch (Exception e) {
                                mk4.g(e, true);
                                x5fVar2.h();
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }
}
