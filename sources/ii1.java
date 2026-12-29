// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ii1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ubf b;

    public /* synthetic */ ii1(ubf ubfVar, byte b) {
        this.a = b;
        this.b = ubfVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ubf ubfVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new ji1(tLObject, ubfVar, tL_error));
                break;
            case 1:
                ubfVar.a(tLObject instanceof e9d ? ((e9d) tLObject).participant : null);
                break;
            case 2:
                final byte b2 = 0;
                nm.h3(new Runnable() { // from class: q6b
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z;
                        byte b3 = b2;
                        ubf ubfVar2 = ubfVar;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                if (!(tLObject2 instanceof g6d)) {
                                    ubfVar2.a(0L);
                                    break;
                                } else {
                                    ubfVar2.a(Long.valueOf(((g6d) tLObject2).stars_amount));
                                    break;
                                }
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    z = true;
                                    zz6.e0(t9f.w0).N1(tL_messages_stickerSet, true);
                                    if (!zz6.e0(t9f.w0).E0(tL_messages_stickerSet.set.id, true)) {
                                        zz6.e0(t9f.w0).j2(null, tL_messages_stickerSet, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                ubfVar2.a(Boolean.valueOf(z));
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                nm.h3(new Runnable() { // from class: q6b
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z;
                        byte b32 = b3;
                        ubf ubfVar2 = ubfVar;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                if (!(tLObject2 instanceof g6d)) {
                                    ubfVar2.a(0L);
                                    break;
                                } else {
                                    ubfVar2.a(Long.valueOf(((g6d) tLObject2).stars_amount));
                                    break;
                                }
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    z = true;
                                    zz6.e0(t9f.w0).N1(tL_messages_stickerSet, true);
                                    if (!zz6.e0(t9f.w0).E0(tL_messages_stickerSet.set.id, true)) {
                                        zz6.e0(t9f.w0).j2(null, tL_messages_stickerSet, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                ubfVar2.a(Boolean.valueOf(z));
                                break;
                        }
                    }
                });
                break;
        }
    }
}
