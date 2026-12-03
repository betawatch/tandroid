// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u33 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w33 b;
    public final /* synthetic */ b61 c;

    public /* synthetic */ u33(w33 w33Var, b61 b61Var, byte b) {
        this.a = b;
        this.b = w33Var;
        this.c = b61Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final b61 b61Var = this.c;
        final w33 w33Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                pl.e3(new Runnable() { // from class: t33
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        b61 b61Var2 = b61Var;
                        w33 w33Var2 = w33Var;
                        switch (b3) {
                            case 0:
                                b61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    w33Var2.S1 = groupcallstreamrtmpurl.url;
                                    w33Var2.T1 = groupcallstreamrtmpurl.key;
                                    w33Var2.U1 = new SpannableStringBuilder(w33Var2.T1);
                                    w33Var2.V1.O(true);
                                    break;
                                }
                                break;
                            default:
                                b61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    w33Var2.S1 = groupcallstreamrtmpurl2.url;
                                    w33Var2.T1 = groupcallstreamrtmpurl2.key;
                                    w33Var2.U1 = new SpannableStringBuilder(w33Var2.T1);
                                    w33Var2.V1.O(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                pl.e3(new Runnable() { // from class: t33
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        b61 b61Var2 = b61Var;
                        w33 w33Var2 = w33Var;
                        switch (b32) {
                            case 0:
                                b61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    w33Var2.S1 = groupcallstreamrtmpurl.url;
                                    w33Var2.T1 = groupcallstreamrtmpurl.key;
                                    w33Var2.U1 = new SpannableStringBuilder(w33Var2.T1);
                                    w33Var2.V1.O(true);
                                    break;
                                }
                                break;
                            default:
                                b61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    w33Var2.S1 = groupcallstreamrtmpurl2.url;
                                    w33Var2.T1 = groupcallstreamrtmpurl2.key;
                                    w33Var2.U1 = new SpannableStringBuilder(w33Var2.T1);
                                    w33Var2.V1.O(true);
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
