// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fu7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ cnc c;

    public /* synthetic */ fu7(int i, cnc cncVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = cncVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final cnc cncVar = this.c;
        final int i = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: gu7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        cnc cncVar2 = cncVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                TL_feed.FeedSettings p = tLObject2 instanceof TL_feed.FeedMessages ? hu7.p((TL_feed.FeedMessages) tLObject2) : null;
                                hu7.a(i2, p);
                                cncVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z) {
                                    hu7.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (cncVar2 != null) {
                                    cncVar2.a(Boolean.valueOf(z));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: gu7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        cnc cncVar2 = cncVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                TL_feed.FeedSettings p = tLObject2 instanceof TL_feed.FeedMessages ? hu7.p((TL_feed.FeedMessages) tLObject2) : null;
                                hu7.a(i2, p);
                                cncVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z) {
                                    hu7.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (cncVar2 != null) {
                                    cncVar2.a(Boolean.valueOf(z));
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
