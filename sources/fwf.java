// default package

import android.util.Base64;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class fwf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iwf b;

    public /* synthetic */ fwf(iwf iwfVar, byte b) {
        this.a = b;
        this.b = iwfVar;
    }

    private final void a() {
        iwf iwfVar = this.b;
        iwfVar.g();
        synchronized (iwfVar.a) {
            if (iwfVar.u) {
                return;
            }
            nm.i3(new fwf(iwfVar, (byte) 2), 1000L);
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
                iwf iwfVar = this.b;
                f26 f26Var = iwfVar.p;
                if (f26Var != null) {
                    try {
                        if (!vwf.c.b()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        f26Var.a.postMessage("{\"t\":\"close\"}");
                    } catch (Exception unused) {
                    }
                }
                iwfVar.g();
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
                iwf iwfVar2 = this.b;
                while (true) {
                    synchronized (iwfVar2.a) {
                        f26 f26Var2 = iwfVar2.p;
                        if (!iwfVar2.u && f26Var2 != null && iwfVar2.r && !iwfVar2.n.isEmpty()) {
                            byte[] bArr = (byte[]) iwfVar2.n.removeFirst();
                            iwfVar2.w -= bArr.length;
                            try {
                                if (!iwfVar2.q) {
                                    String str = "tproxy-base64:" + Base64.encodeToString(bArr, 2);
                                    if (!vwf.c.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    f26Var2.a.postMessage(str);
                                } else {
                                    if (!vwf.a.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    f26Var2.a.postMessageWithPayload(new e01(new kvf(bArr)));
                                }
                            } catch (Exception e) {
                                tg4.g(e, true);
                                iwfVar2.h();
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }
}
