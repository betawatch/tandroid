// default package

import android.util.Base64;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class f4f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i4f b;

    public /* synthetic */ f4f(i4f i4fVar, byte b) {
        this.a = b;
        this.b = i4fVar;
    }

    private final void a() {
        i4f i4fVar = this.b;
        i4fVar.g();
        synchronized (i4fVar.a) {
            if (i4fVar.u) {
                return;
            }
            an.i3(new f4f(i4fVar, (byte) 2), 1000L);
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
                i4f i4fVar = this.b;
                v76 v76Var = i4fVar.p;
                if (v76Var != null) {
                    try {
                        if (!v4f.c.b()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        v76Var.a.postMessage("{\"t\":\"close\"}");
                    } catch (Exception unused) {
                    }
                }
                i4fVar.g();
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
                i4f i4fVar2 = this.b;
                while (true) {
                    synchronized (i4fVar2.a) {
                        v76 v76Var2 = i4fVar2.p;
                        if (!i4fVar2.u && v76Var2 != null && i4fVar2.r && !i4fVar2.n.isEmpty()) {
                            byte[] bArr = (byte[]) i4fVar2.n.removeFirst();
                            i4fVar2.w -= bArr.length;
                            try {
                                if (!i4fVar2.q) {
                                    String str = "tproxy-base64:" + Base64.encodeToString(bArr, 2);
                                    if (!v4f.c.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    v76Var2.a.postMessage(str);
                                } else {
                                    if (!v4f.a.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    v76Var2.a.postMessageWithPayload(new f11(new l3f(bArr)));
                                }
                            } catch (Exception e) {
                                lk4.g(e, true);
                                i4fVar2.h();
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }
}
