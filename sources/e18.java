// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class e18 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ cxc c;

    public /* synthetic */ e18(int i, cxc cxcVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = cxcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final cxc cxcVar = this.c;
        final int i = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                cn.g3(new Runnable() { // from class: f18
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        cxc cxcVar2 = cxcVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                TL_feed.FeedSettings p = tLObject2 instanceof TL_feed.FeedMessages ? g18.p((TL_feed.FeedMessages) tLObject2) : null;
                                g18.a(i2, p);
                                cxcVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z) {
                                    g18.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (cxcVar2 != null) {
                                    cxcVar2.a(Boolean.valueOf(z));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                cn.g3(new Runnable() { // from class: f18
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        cxc cxcVar2 = cxcVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                TL_feed.FeedSettings p = tLObject2 instanceof TL_feed.FeedMessages ? g18.p((TL_feed.FeedMessages) tLObject2) : null;
                                g18.a(i2, p);
                                cxcVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z) {
                                    g18.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (cxcVar2 != null) {
                                    cxcVar2.a(Boolean.valueOf(z));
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
