// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cu7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ xmc c;

    public /* synthetic */ cu7(int i, xmc xmcVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = xmcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final xmc xmcVar = this.c;
        final int i = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: du7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        xmc xmcVar2 = xmcVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                TL_feed.FeedSettings p = tLObject2 instanceof TL_feed.FeedMessages ? eu7.p((TL_feed.FeedMessages) tLObject2) : null;
                                eu7.a(i2, p);
                                xmcVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z) {
                                    eu7.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (xmcVar2 != null) {
                                    xmcVar2.a(Boolean.valueOf(z));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: du7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        xmc xmcVar2 = xmcVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                TL_feed.FeedSettings p = tLObject2 instanceof TL_feed.FeedMessages ? eu7.p((TL_feed.FeedMessages) tLObject2) : null;
                                eu7.a(i2, p);
                                xmcVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z) {
                                    eu7.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (xmcVar2 != null) {
                                    xmcVar2.a(Boolean.valueOf(z));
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
