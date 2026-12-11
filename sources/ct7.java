// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ct7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ xkc c;

    public /* synthetic */ ct7(int i, xkc xkcVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = xkcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final xkc xkcVar = this.c;
        final int i = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                am.f3(new Runnable() { // from class: dt7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        xkc xkcVar2 = xkcVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                TL_feed.FeedSettings p = tLObject2 instanceof TL_feed.FeedMessages ? et7.p((TL_feed.FeedMessages) tLObject2) : null;
                                et7.a(i2, p);
                                xkcVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z) {
                                    et7.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (xkcVar2 != null) {
                                    xkcVar2.a(Boolean.valueOf(z));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                am.f3(new Runnable() { // from class: dt7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        xkc xkcVar2 = xkcVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                TL_feed.FeedSettings p = tLObject2 instanceof TL_feed.FeedMessages ? et7.p((TL_feed.FeedMessages) tLObject2) : null;
                                et7.a(i2, p);
                                xkcVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z) {
                                    et7.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (xkcVar2 != null) {
                                    xkcVar2.a(Boolean.valueOf(z));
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
