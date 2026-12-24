// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s18 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ kyc c;

    public /* synthetic */ s18(int i, kyc kycVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = kycVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final kyc kycVar = this.c;
        final int i = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                cn.g3(new Runnable() { // from class: t18
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        kyc kycVar2 = kycVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                TL_feed.FeedSettings p = tLObject2 instanceof TL_feed.FeedMessages ? u18.p((TL_feed.FeedMessages) tLObject2) : null;
                                u18.a(i2, p);
                                kycVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z) {
                                    u18.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (kycVar2 != null) {
                                    kycVar2.a(Boolean.valueOf(z));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                cn.g3(new Runnable() { // from class: t18
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        kyc kycVar2 = kycVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                TL_feed.FeedSettings p = tLObject2 instanceof TL_feed.FeedMessages ? u18.p((TL_feed.FeedMessages) tLObject2) : null;
                                u18.a(i2, p);
                                kycVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z) {
                                    u18.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (kycVar2 != null) {
                                    kycVar2.a(Boolean.valueOf(z));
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
