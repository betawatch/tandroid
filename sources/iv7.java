// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iv7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ cqc c;

    public /* synthetic */ iv7(int i, cqc cqcVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = cqcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final cqc cqcVar = this.c;
        final int i = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.g3(new Runnable() { // from class: jv7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        cqc cqcVar2 = cqcVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                TL_feed.FeedSettings p = tLObject2 instanceof TL_feed.FeedMessages ? kv7.p((TL_feed.FeedMessages) tLObject2) : null;
                                kv7.a(i2, p);
                                cqcVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z) {
                                    kv7.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (cqcVar2 != null) {
                                    cqcVar2.a(Boolean.valueOf(z));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                bm.g3(new Runnable() { // from class: jv7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        cqc cqcVar2 = cqcVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                TL_feed.FeedSettings p = tLObject2 instanceof TL_feed.FeedMessages ? kv7.p((TL_feed.FeedMessages) tLObject2) : null;
                                kv7.a(i2, p);
                                cqcVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z) {
                                    kv7.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (cqcVar2 != null) {
                                    cqcVar2.a(Boolean.valueOf(z));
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
