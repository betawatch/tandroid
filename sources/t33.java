// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t33 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v33 b;
    public final /* synthetic */ a61 c;

    public /* synthetic */ t33(v33 v33Var, a61 a61Var, byte b) {
        this.a = b;
        this.b = v33Var;
        this.c = a61Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final a61 a61Var = this.c;
        final v33 v33Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                ol.d3(new Runnable() { // from class: s33
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        a61 a61Var2 = a61Var;
                        v33 v33Var2 = v33Var;
                        switch (b3) {
                            case 0:
                                a61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    v33Var2.S1 = groupcallstreamrtmpurl.url;
                                    v33Var2.T1 = groupcallstreamrtmpurl.key;
                                    v33Var2.U1 = new SpannableStringBuilder(v33Var2.T1);
                                    v33Var2.V1.O(true);
                                    break;
                                }
                                break;
                            default:
                                a61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    v33Var2.S1 = groupcallstreamrtmpurl2.url;
                                    v33Var2.T1 = groupcallstreamrtmpurl2.key;
                                    v33Var2.U1 = new SpannableStringBuilder(v33Var2.T1);
                                    v33Var2.V1.O(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                ol.d3(new Runnable() { // from class: s33
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        a61 a61Var2 = a61Var;
                        v33 v33Var2 = v33Var;
                        switch (b32) {
                            case 0:
                                a61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    v33Var2.S1 = groupcallstreamrtmpurl.url;
                                    v33Var2.T1 = groupcallstreamrtmpurl.key;
                                    v33Var2.U1 = new SpannableStringBuilder(v33Var2.T1);
                                    v33Var2.V1.O(true);
                                    break;
                                }
                                break;
                            default:
                                a61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    v33Var2.S1 = groupcallstreamrtmpurl2.url;
                                    v33Var2.T1 = groupcallstreamrtmpurl2.key;
                                    v33Var2.U1 = new SpannableStringBuilder(v33Var2.T1);
                                    v33Var2.V1.O(true);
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
