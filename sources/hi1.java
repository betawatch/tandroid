// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class hi1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d8f b;

    public /* synthetic */ hi1(d8f d8fVar, byte b) {
        this.a = b;
        this.b = d8fVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final d8f d8fVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new ii1(tLObject, d8fVar, tL_error));
                break;
            case 1:
                d8fVar.a(tLObject instanceof k6d ? ((k6d) tLObject).participant : null);
                break;
            case 2:
                final byte b2 = 0;
                nm.h3(new Runnable() { // from class: x4b
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z;
                        byte b3 = b2;
                        d8f d8fVar2 = d8fVar;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                if (!(tLObject2 instanceof m3d)) {
                                    d8fVar2.a(0L);
                                    break;
                                } else {
                                    d8fVar2.a(Long.valueOf(((m3d) tLObject2).stars_amount));
                                    break;
                                }
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    z = true;
                                    sy6.e0(b6f.w0).N1(tL_messages_stickerSet, true);
                                    if (!sy6.e0(b6f.w0).E0(tL_messages_stickerSet.set.id, true)) {
                                        sy6.e0(b6f.w0).j2(null, tL_messages_stickerSet, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                d8fVar2.a(Boolean.valueOf(z));
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                nm.h3(new Runnable() { // from class: x4b
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z;
                        byte b32 = b3;
                        d8f d8fVar2 = d8fVar;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                if (!(tLObject2 instanceof m3d)) {
                                    d8fVar2.a(0L);
                                    break;
                                } else {
                                    d8fVar2.a(Long.valueOf(((m3d) tLObject2).stars_amount));
                                    break;
                                }
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    z = true;
                                    sy6.e0(b6f.w0).N1(tL_messages_stickerSet, true);
                                    if (!sy6.e0(b6f.w0).E0(tL_messages_stickerSet.set.id, true)) {
                                        sy6.e0(b6f.w0).j2(null, tL_messages_stickerSet, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                d8fVar2.a(Boolean.valueOf(z));
                                break;
                        }
                    }
                });
                break;
        }
    }
}
