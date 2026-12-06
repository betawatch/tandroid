// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class is7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ mkc c;

    public /* synthetic */ is7(int i, mkc mkcVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = mkcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final mkc mkcVar = this.c;
        final int i = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                ul.e3(new Runnable() { // from class: js7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        mkc mkcVar2 = mkcVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                TL_feed.FeedSettings p = tLObject2 instanceof TL_feed.FeedMessages ? ks7.p((TL_feed.FeedMessages) tLObject2) : null;
                                ks7.a(i2, p);
                                mkcVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z) {
                                    ks7.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (mkcVar2 != null) {
                                    mkcVar2.a(Boolean.valueOf(z));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                ul.e3(new Runnable() { // from class: js7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        mkc mkcVar2 = mkcVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                TL_feed.FeedSettings p = tLObject2 instanceof TL_feed.FeedMessages ? ks7.p((TL_feed.FeedMessages) tLObject2) : null;
                                ks7.a(i2, p);
                                mkcVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z) {
                                    ks7.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (mkcVar2 != null) {
                                    mkcVar2.a(Boolean.valueOf(z));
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
