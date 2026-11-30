// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f23 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h23 b;
    public final /* synthetic */ d51 c;

    public /* synthetic */ f23(h23 h23Var, d51 d51Var, byte b) {
        this.a = b;
        this.b = h23Var;
        this.c = d51Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final d51 d51Var = this.c;
        final h23 h23Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                gl.d3(new Runnable() { // from class: e23
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        d51 d51Var2 = d51Var;
                        h23 h23Var2 = h23Var;
                        switch (b3) {
                            case 0:
                                d51Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    h23Var2.W1 = groupcallstreamrtmpurl.url;
                                    h23Var2.X1 = groupcallstreamrtmpurl.key;
                                    h23Var2.Y1 = new SpannableStringBuilder(h23Var2.X1);
                                    h23Var2.Z1.O(true);
                                    break;
                                }
                                break;
                            default:
                                d51Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    h23Var2.W1 = groupcallstreamrtmpurl2.url;
                                    h23Var2.X1 = groupcallstreamrtmpurl2.key;
                                    h23Var2.Y1 = new SpannableStringBuilder(h23Var2.X1);
                                    h23Var2.Z1.O(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                gl.d3(new Runnable() { // from class: e23
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        d51 d51Var2 = d51Var;
                        h23 h23Var2 = h23Var;
                        switch (b32) {
                            case 0:
                                d51Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    h23Var2.W1 = groupcallstreamrtmpurl.url;
                                    h23Var2.X1 = groupcallstreamrtmpurl.key;
                                    h23Var2.Y1 = new SpannableStringBuilder(h23Var2.X1);
                                    h23Var2.Z1.O(true);
                                    break;
                                }
                                break;
                            default:
                                d51Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    h23Var2.W1 = groupcallstreamrtmpurl2.url;
                                    h23Var2.X1 = groupcallstreamrtmpurl2.key;
                                    h23Var2.Y1 = new SpannableStringBuilder(h23Var2.X1);
                                    h23Var2.Z1.O(true);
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
