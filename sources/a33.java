// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a33 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c33 b;
    public final /* synthetic */ o51 c;

    public /* synthetic */ a33(c33 c33Var, o51 o51Var, byte b) {
        this.a = b;
        this.b = c33Var;
        this.c = o51Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final o51 o51Var = this.c;
        final c33 c33Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                gl.d3(new Runnable() { // from class: z23
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        o51 o51Var2 = o51Var;
                        c33 c33Var2 = c33Var;
                        switch (b3) {
                            case 0:
                                o51Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    c33Var2.S1 = groupcallstreamrtmpurl.url;
                                    c33Var2.T1 = groupcallstreamrtmpurl.key;
                                    c33Var2.U1 = new SpannableStringBuilder(c33Var2.T1);
                                    c33Var2.V1.O(true);
                                    break;
                                }
                                break;
                            default:
                                o51Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    c33Var2.S1 = groupcallstreamrtmpurl2.url;
                                    c33Var2.T1 = groupcallstreamrtmpurl2.key;
                                    c33Var2.U1 = new SpannableStringBuilder(c33Var2.T1);
                                    c33Var2.V1.O(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                gl.d3(new Runnable() { // from class: z23
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        o51 o51Var2 = o51Var;
                        c33 c33Var2 = c33Var;
                        switch (b32) {
                            case 0:
                                o51Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    c33Var2.S1 = groupcallstreamrtmpurl.url;
                                    c33Var2.T1 = groupcallstreamrtmpurl.key;
                                    c33Var2.U1 = new SpannableStringBuilder(c33Var2.T1);
                                    c33Var2.V1.O(true);
                                    break;
                                }
                                break;
                            default:
                                o51Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    c33Var2.S1 = groupcallstreamrtmpurl2.url;
                                    c33Var2.T1 = groupcallstreamrtmpurl2.key;
                                    c33Var2.U1 = new SpannableStringBuilder(c33Var2.T1);
                                    c33Var2.V1.O(true);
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
