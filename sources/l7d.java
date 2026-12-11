// default package

import android.util.Base64;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class l7d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o7d b;

    public /* synthetic */ l7d(o7d o7dVar, byte b) {
        this.a = b;
        this.b = o7dVar;
    }

    private final void a() {
        o7d o7dVar = this.b;
        o7dVar.g();
        synchronized (o7dVar.a) {
            if (o7dVar.u) {
                return;
            }
            am.g3(new l7d(o7dVar, (byte) 2), 1000L);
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
                o7d o7dVar = this.b;
                r06 r06Var = o7dVar.p;
                if (r06Var != null) {
                    try {
                        if (!a8d.c.b()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        r06Var.a.postMessage("{\"t\":\"close\"}");
                    } catch (Exception unused) {
                    }
                }
                o7dVar.g();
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
                o7d o7dVar2 = this.b;
                while (true) {
                    synchronized (o7dVar2.a) {
                        r06 r06Var2 = o7dVar2.p;
                        if (!o7dVar2.u && r06Var2 != null && o7dVar2.r && !o7dVar2.n.isEmpty()) {
                            byte[] bArr = (byte[]) o7dVar2.n.removeFirst();
                            o7dVar2.w -= bArr.length;
                            try {
                                if (!o7dVar2.q) {
                                    String str = "tproxy-base64:" + Base64.encodeToString(bArr, 2);
                                    if (!a8d.c.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    r06Var2.a.postMessage(str);
                                } else {
                                    if (!a8d.a.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    r06Var2.a.postMessageWithPayload(new xz0(new q6d(bArr)));
                                }
                            } catch (Exception e) {
                                lf4.g(e, true);
                                o7dVar2.h();
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }
}
