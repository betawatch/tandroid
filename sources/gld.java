// default package

import android.util.Base64;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class gld implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kld b;

    public /* synthetic */ gld(kld kldVar, byte b) {
        this.a = b;
        this.b = kldVar;
    }

    private final void a() {
        kld kldVar = this.b;
        kldVar.g();
        synchronized (kldVar.a) {
            if (kldVar.u) {
                return;
            }
            cn.h3(new gld(kldVar, (byte) 2), 1000L);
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
                kld kldVar = this.b;
                c86 c86Var = kldVar.p;
                if (c86Var != null) {
                    try {
                        if (!wld.c.b()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        c86Var.a.postMessage("{\"t\":\"close\"}");
                    } catch (Exception unused) {
                    }
                }
                kldVar.g();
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
                kld kldVar2 = this.b;
                while (true) {
                    synchronized (kldVar2.a) {
                        c86 c86Var2 = kldVar2.p;
                        if (!kldVar2.u && c86Var2 != null && kldVar2.r && !kldVar2.n.isEmpty()) {
                            byte[] bArr = (byte[]) kldVar2.n.removeFirst();
                            kldVar2.w -= bArr.length;
                            try {
                                if (!kldVar2.q) {
                                    String str = "tproxy-base64:" + Base64.encodeToString(bArr, 2);
                                    if (!wld.c.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    c86Var2.a.postMessage(str);
                                } else {
                                    if (!wld.a.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    c86Var2.a.postMessageWithPayload(new k11(new lkd(bArr)));
                                }
                            } catch (Exception e) {
                                rk4.g(e, true);
                                kldVar2.h();
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }
}
