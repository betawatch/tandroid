// default package

import android.util.Base64;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class pmd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ smd b;

    public /* synthetic */ pmd(smd smdVar, byte b) {
        this.a = b;
        this.b = smdVar;
    }

    private final void a() {
        smd smdVar = this.b;
        smdVar.g();
        synchronized (smdVar.a) {
            if (smdVar.u) {
                return;
            }
            cn.h3(new pmd(smdVar, (byte) 2), 1000L);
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
                smd smdVar = this.b;
                f86 f86Var = smdVar.p;
                if (f86Var != null) {
                    try {
                        if (!end.c.b()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        f86Var.a.postMessage("{\"t\":\"close\"}");
                    } catch (Exception unused) {
                    }
                }
                smdVar.g();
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
                smd smdVar2 = this.b;
                while (true) {
                    synchronized (smdVar2.a) {
                        f86 f86Var2 = smdVar2.p;
                        if (!smdVar2.u && f86Var2 != null && smdVar2.r && !smdVar2.n.isEmpty()) {
                            byte[] bArr = (byte[]) smdVar2.n.removeFirst();
                            smdVar2.w -= bArr.length;
                            try {
                                if (!smdVar2.q) {
                                    String str = "tproxy-base64:" + Base64.encodeToString(bArr, 2);
                                    if (!end.c.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    f86Var2.a.postMessage(str);
                                } else {
                                    if (!end.a.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    f86Var2.a.postMessageWithPayload(new l11(new uld(bArr)));
                                }
                            } catch (Exception e) {
                                tk4.g(e, true);
                                smdVar2.h();
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }
}
