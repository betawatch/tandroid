// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p43 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r43 b;
    public final /* synthetic */ o61 c;

    public /* synthetic */ p43(r43 r43Var, o61 o61Var, byte b) {
        this.a = b;
        this.b = r43Var;
        this.c = o61Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final o61 o61Var = this.c;
        final r43 r43Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: o43
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        o61 o61Var2 = o61Var;
                        r43 r43Var2 = r43Var;
                        switch (b3) {
                            case 0:
                                o61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    r43Var2.S1 = groupcallstreamrtmpurl.url;
                                    r43Var2.T1 = groupcallstreamrtmpurl.key;
                                    r43Var2.U1 = new SpannableStringBuilder(r43Var2.T1);
                                    r43Var2.V1.O(true);
                                    break;
                                }
                                break;
                            default:
                                o61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    r43Var2.S1 = groupcallstreamrtmpurl2.url;
                                    r43Var2.T1 = groupcallstreamrtmpurl2.key;
                                    r43Var2.U1 = new SpannableStringBuilder(r43Var2.T1);
                                    r43Var2.V1.O(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: o43
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        o61 o61Var2 = o61Var;
                        r43 r43Var2 = r43Var;
                        switch (b32) {
                            case 0:
                                o61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    r43Var2.S1 = groupcallstreamrtmpurl.url;
                                    r43Var2.T1 = groupcallstreamrtmpurl.key;
                                    r43Var2.U1 = new SpannableStringBuilder(r43Var2.T1);
                                    r43Var2.V1.O(true);
                                    break;
                                }
                                break;
                            default:
                                o61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    r43Var2.S1 = groupcallstreamrtmpurl2.url;
                                    r43Var2.T1 = groupcallstreamrtmpurl2.key;
                                    r43Var2.U1 = new SpannableStringBuilder(r43Var2.T1);
                                    r43Var2.V1.O(true);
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
