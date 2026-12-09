// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ot7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ glc c;

    public /* synthetic */ ot7(int i, glc glcVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = glcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final glc glcVar = this.c;
        final int i = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: pt7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        glc glcVar2 = glcVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                TL_feed.FeedSettings p = tLObject2 instanceof TL_feed.FeedMessages ? qt7.p((TL_feed.FeedMessages) tLObject2) : null;
                                qt7.a(i2, p);
                                glcVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z) {
                                    qt7.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (glcVar2 != null) {
                                    glcVar2.a(Boolean.valueOf(z));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: pt7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        glc glcVar2 = glcVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                TL_feed.FeedSettings p = tLObject2 instanceof TL_feed.FeedMessages ? qt7.p((TL_feed.FeedMessages) tLObject2) : null;
                                qt7.a(i2, p);
                                glcVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z) {
                                    qt7.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (glcVar2 != null) {
                                    glcVar2.a(Boolean.valueOf(z));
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
