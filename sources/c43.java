// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class c43 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e43 b;
    public final /* synthetic */ l61 c;

    public /* synthetic */ c43(e43 e43Var, l61 l61Var, byte b) {
        this.a = b;
        this.b = e43Var;
        this.c = l61Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final l61 l61Var = this.c;
        final e43 e43Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                am.f3(new Runnable() { // from class: b43
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        l61 l61Var2 = l61Var;
                        e43 e43Var2 = e43Var;
                        switch (b3) {
                            case 0:
                                l61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    e43Var2.S1 = groupcallstreamrtmpurl.url;
                                    e43Var2.T1 = groupcallstreamrtmpurl.key;
                                    e43Var2.U1 = new SpannableStringBuilder(e43Var2.T1);
                                    e43Var2.V1.O(true);
                                    break;
                                }
                                break;
                            default:
                                l61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    e43Var2.S1 = groupcallstreamrtmpurl2.url;
                                    e43Var2.T1 = groupcallstreamrtmpurl2.key;
                                    e43Var2.U1 = new SpannableStringBuilder(e43Var2.T1);
                                    e43Var2.V1.O(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                am.f3(new Runnable() { // from class: b43
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        l61 l61Var2 = l61Var;
                        e43 e43Var2 = e43Var;
                        switch (b32) {
                            case 0:
                                l61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    e43Var2.S1 = groupcallstreamrtmpurl.url;
                                    e43Var2.T1 = groupcallstreamrtmpurl.key;
                                    e43Var2.U1 = new SpannableStringBuilder(e43Var2.T1);
                                    e43Var2.V1.O(true);
                                    break;
                                }
                                break;
                            default:
                                l61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    e43Var2.S1 = groupcallstreamrtmpurl2.url;
                                    e43Var2.T1 = groupcallstreamrtmpurl2.key;
                                    e43Var2.U1 = new SpannableStringBuilder(e43Var2.T1);
                                    e43Var2.V1.O(true);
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
