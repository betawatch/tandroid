// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class du7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ zmc c;

    public /* synthetic */ du7(int i, zmc zmcVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = zmcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final zmc zmcVar = this.c;
        final int i = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: eu7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        zmc zmcVar2 = zmcVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                TL_feed.FeedSettings p = tLObject2 instanceof TL_feed.FeedMessages ? fu7.p((TL_feed.FeedMessages) tLObject2) : null;
                                fu7.a(i2, p);
                                zmcVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z) {
                                    fu7.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (zmcVar2 != null) {
                                    zmcVar2.a(Boolean.valueOf(z));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: eu7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        zmc zmcVar2 = zmcVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                TL_feed.FeedSettings p = tLObject2 instanceof TL_feed.FeedMessages ? fu7.p((TL_feed.FeedMessages) tLObject2) : null;
                                fu7.a(i2, p);
                                zmcVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z) {
                                    fu7.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (zmcVar2 != null) {
                                    zmcVar2.a(Boolean.valueOf(z));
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
