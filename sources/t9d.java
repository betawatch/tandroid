// default package

import android.util.Base64;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t9d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w9d b;

    public /* synthetic */ t9d(w9d w9dVar, byte b) {
        this.a = b;
        this.b = w9dVar;
    }

    private final void a() {
        w9d w9dVar = this.b;
        w9dVar.g();
        synchronized (w9dVar.a) {
            if (w9dVar.u) {
                return;
            }
            bm.g3(new t9d(w9dVar, (byte) 2), 1000L);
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
                w9d w9dVar = this.b;
                s16 s16Var = w9dVar.p;
                if (s16Var != null) {
                    try {
                        if (!iad.c.b()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        s16Var.a.postMessage("{\"t\":\"close\"}");
                    } catch (Exception unused) {
                    }
                }
                w9dVar.g();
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
                w9d w9dVar2 = this.b;
                while (true) {
                    synchronized (w9dVar2.a) {
                        s16 s16Var2 = w9dVar2.p;
                        if (!w9dVar2.u && s16Var2 != null && w9dVar2.r && !w9dVar2.n.isEmpty()) {
                            byte[] bArr = (byte[]) w9dVar2.n.removeFirst();
                            w9dVar2.w -= bArr.length;
                            try {
                                if (!w9dVar2.q) {
                                    String str = "tproxy-base64:" + Base64.encodeToString(bArr, 2);
                                    if (!iad.c.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    s16Var2.a.postMessage(str);
                                } else {
                                    if (!iad.a.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    s16Var2.a.postMessageWithPayload(new xz0(new z8d(bArr)));
                                }
                            } catch (Exception e) {
                                cg4.g(e, true);
                                w9dVar2.h();
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }
}
