// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class u63 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w63 b;
    public final /* synthetic */ d81 c;

    public /* synthetic */ u63(w63 w63Var, d81 d81Var, byte b) {
        this.a = b;
        this.b = w63Var;
        this.c = d81Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final d81 d81Var = this.c;
        final w63 w63Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                cn.g3(new Runnable() { // from class: t63
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        d81 d81Var2 = d81Var;
                        w63 w63Var2 = w63Var;
                        switch (b3) {
                            case 0:
                                d81Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    w63Var2.V1 = groupcallstreamrtmpurl.url;
                                    w63Var2.W1 = groupcallstreamrtmpurl.key;
                                    w63Var2.X1 = new SpannableStringBuilder(w63Var2.W1);
                                    w63Var2.Y1.O(true);
                                    break;
                                }
                                break;
                            default:
                                d81Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    w63Var2.V1 = groupcallstreamrtmpurl2.url;
                                    w63Var2.W1 = groupcallstreamrtmpurl2.key;
                                    w63Var2.X1 = new SpannableStringBuilder(w63Var2.W1);
                                    w63Var2.Y1.O(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                cn.g3(new Runnable() { // from class: t63
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        d81 d81Var2 = d81Var;
                        w63 w63Var2 = w63Var;
                        switch (b32) {
                            case 0:
                                d81Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    w63Var2.V1 = groupcallstreamrtmpurl.url;
                                    w63Var2.W1 = groupcallstreamrtmpurl.key;
                                    w63Var2.X1 = new SpannableStringBuilder(w63Var2.W1);
                                    w63Var2.Y1.O(true);
                                    break;
                                }
                                break;
                            default:
                                d81Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    w63Var2.V1 = groupcallstreamrtmpurl2.url;
                                    w63Var2.W1 = groupcallstreamrtmpurl2.key;
                                    w63Var2.X1 = new SpannableStringBuilder(w63Var2.W1);
                                    w63Var2.Y1.O(true);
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
