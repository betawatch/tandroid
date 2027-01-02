// default package

import android.util.Base64;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class n7g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q7g b;

    public /* synthetic */ n7g(q7g q7gVar, byte b) {
        this.a = b;
        this.b = q7gVar;
    }

    private final void a() {
        q7g q7gVar = this.b;
        q7gVar.g();
        synchronized (q7gVar.a) {
            if (q7gVar.u) {
                return;
            }
            pm.i3(new n7g(q7gVar, (byte) 2), 1000L);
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
                q7g q7gVar = this.b;
                tw5 tw5Var = q7gVar.p;
                if (tw5Var != null) {
                    try {
                        if (!c8g.c.b()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        tw5Var.a.postMessage("{\"t\":\"close\"}");
                    } catch (Exception unused) {
                    }
                }
                q7gVar.g();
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
                q7g q7gVar2 = this.b;
                while (true) {
                    synchronized (q7gVar2.a) {
                        tw5 tw5Var2 = q7gVar2.p;
                        if (!q7gVar2.u && tw5Var2 != null && q7gVar2.r && !q7gVar2.n.isEmpty()) {
                            byte[] bArr = (byte[]) q7gVar2.n.removeFirst();
                            q7gVar2.w -= bArr.length;
                            try {
                                if (!q7gVar2.q) {
                                    String str = "tproxy-base64:" + Base64.encodeToString(bArr, 2);
                                    if (!c8g.c.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    tw5Var2.a.postMessage(str);
                                } else {
                                    if (!c8g.a.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    tw5Var2.a.postMessageWithPayload(new oz0(new u6g(bArr)));
                                }
                            } catch (Exception e) {
                                xc4.g(e, true);
                                q7gVar2.h();
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }
}
