// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n18 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ qhe c;

    public /* synthetic */ n18(int i, qhe qheVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = qheVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final qhe qheVar = this.c;
        final int i = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                an.h3(new Runnable() { // from class: o18
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        qhe qheVar2 = qheVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                i3c p = tLObject2 instanceof tjc ? p18.p((tjc) tLObject2) : null;
                                p18.a(i2, p);
                                qheVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof i3c;
                                if (z) {
                                    p18.a(i2, (i3c) tLObject2);
                                }
                                if (qheVar2 != null) {
                                    qheVar2.a(Boolean.valueOf(z));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                an.h3(new Runnable() { // from class: o18
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        qhe qheVar2 = qheVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                i3c p = tLObject2 instanceof tjc ? p18.p((tjc) tLObject2) : null;
                                p18.a(i2, p);
                                qheVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof i3c;
                                if (z) {
                                    p18.a(i2, (i3c) tLObject2);
                                }
                                if (qheVar2 != null) {
                                    qheVar2.a(Boolean.valueOf(z));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
