// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c33 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e33 b;
    public final /* synthetic */ c61 c;

    public /* synthetic */ c33(e33 e33Var, c61 c61Var, byte b) {
        this.a = b;
        this.b = e33Var;
        this.c = c61Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final c61 c61Var = this.c;
        final e33 e33Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                hm.c3(new Runnable() { // from class: b33
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        c61 c61Var2 = c61Var;
                        e33 e33Var2 = e33Var;
                        switch (b3) {
                            case 0:
                                c61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    e33Var2.W1 = groupcallstreamrtmpurl.url;
                                    e33Var2.X1 = groupcallstreamrtmpurl.key;
                                    e33Var2.Y1 = new SpannableStringBuilder(e33Var2.X1);
                                    e33Var2.Z1.O(true);
                                    break;
                                }
                                break;
                            default:
                                c61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    e33Var2.W1 = groupcallstreamrtmpurl2.url;
                                    e33Var2.X1 = groupcallstreamrtmpurl2.key;
                                    e33Var2.Y1 = new SpannableStringBuilder(e33Var2.X1);
                                    e33Var2.Z1.O(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                hm.c3(new Runnable() { // from class: b33
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        c61 c61Var2 = c61Var;
                        e33 e33Var2 = e33Var;
                        switch (b32) {
                            case 0:
                                c61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    e33Var2.W1 = groupcallstreamrtmpurl.url;
                                    e33Var2.X1 = groupcallstreamrtmpurl.key;
                                    e33Var2.Y1 = new SpannableStringBuilder(e33Var2.X1);
                                    e33Var2.Z1.O(true);
                                    break;
                                }
                                break;
                            default:
                                c61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    e33Var2.W1 = groupcallstreamrtmpurl2.url;
                                    e33Var2.X1 = groupcallstreamrtmpurl2.key;
                                    e33Var2.Y1 = new SpannableStringBuilder(e33Var2.X1);
                                    e33Var2.Z1.O(true);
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
