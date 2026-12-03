package org.telegram.utils.twidget;

import android.os.SystemClock;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s implements d7d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ s(w wVar, byte[] bArr, int i, byte b) {
        this.a = b;
        this.b = wVar;
        this.c = bArr;
        this.d = i;
    }

    @Override // d7d
    public final Object run() {
        switch (this.a) {
            case 0:
                w wVar = this.b;
                byte[] bArr = this.c;
                int i = this.d;
                byte[] b = wVar.b(bArr);
                if (b.length <= 1048576) {
                    synchronized (wVar) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        double min = Math.min(2000.0d, ((elapsedRealtime - wVar.i) * 1.0d) + wVar.f);
                        wVar.f = min;
                        wVar.i = elapsedRealtime;
                        if (min >= 1.0d) {
                            wVar.f = min - 1.0d;
                            wVar.b.signal(i, b);
                        } else {
                            jnb.g("Widget engine: too many signals");
                        }
                    }
                } else {
                    nf6.i("Signal too long");
                }
                return null;
            default:
                w wVar2 = this.b;
                byte[] bArr2 = this.c;
                int i2 = this.d;
                if (bArr2 != null && bArr2.length <= 262144) {
                    return Float.valueOf(wVar2.b.textWidth(i2, bArr2));
                }
                nf6.i("Text too long");
                return null;
        }
    }
}
