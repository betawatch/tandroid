// default package

import android.util.Base64;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class a7d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d7d b;

    public /* synthetic */ a7d(d7d d7dVar, byte b) {
        this.a = b;
        this.b = d7dVar;
    }

    private final void a() {
        d7d d7dVar = this.b;
        d7dVar.g();
        synchronized (d7dVar.a) {
            if (d7dVar.u) {
                return;
            }
            ul.f3(new a7d(d7dVar, (byte) 2), 1000L);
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
                d7d d7dVar = this.b;
                pz5 pz5Var = d7dVar.p;
                if (pz5Var != null) {
                    try {
                        if (!p7d.c.b()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        pz5Var.a.postMessage("{\"t\":\"close\"}");
                    } catch (Exception unused) {
                    }
                }
                d7dVar.g();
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
                d7d d7dVar2 = this.b;
                while (true) {
                    synchronized (d7dVar2.a) {
                        pz5 pz5Var2 = d7dVar2.p;
                        if (!d7dVar2.u && pz5Var2 != null && d7dVar2.r && !d7dVar2.n.isEmpty()) {
                            byte[] bArr = (byte[]) d7dVar2.n.removeFirst();
                            d7dVar2.w -= bArr.length;
                            try {
                                if (!d7dVar2.q) {
                                    String str = "tproxy-base64:" + Base64.encodeToString(bArr, 2);
                                    if (!p7d.c.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    pz5Var2.a.postMessage(str);
                                } else {
                                    if (!p7d.a.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    pz5Var2.a.postMessageWithPayload(new sz0(new g6d(bArr)));
                                }
                            } catch (Exception e) {
                                if4.g(e, true);
                                d7dVar2.h();
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }
}
