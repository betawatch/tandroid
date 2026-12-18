// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f08 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ yvc c;

    public /* synthetic */ f08(int i, yvc yvcVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = yvcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final yvc yvcVar = this.c;
        final int i = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                cm.f3(new Runnable() { // from class: g08
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        yvc yvcVar2 = yvcVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                TL_feed.FeedSettings p = tLObject2 instanceof TL_feed.FeedMessages ? h08.p((TL_feed.FeedMessages) tLObject2) : null;
                                h08.a(i2, p);
                                yvcVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z) {
                                    h08.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (yvcVar2 != null) {
                                    yvcVar2.a(Boolean.valueOf(z));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                cm.f3(new Runnable() { // from class: g08
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        yvc yvcVar2 = yvcVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                TL_feed.FeedSettings p = tLObject2 instanceof TL_feed.FeedMessages ? h08.p((TL_feed.FeedMessages) tLObject2) : null;
                                h08.a(i2, p);
                                yvcVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z) {
                                    h08.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (yvcVar2 != null) {
                                    yvcVar2.a(Boolean.valueOf(z));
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
