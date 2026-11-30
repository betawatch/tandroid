// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g23 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i23 b;
    public final /* synthetic */ d51 c;

    public /* synthetic */ g23(i23 i23Var, d51 d51Var, byte b) {
        this.a = b;
        this.b = i23Var;
        this.c = d51Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final d51 d51Var = this.c;
        final i23 i23Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                hl.d3(new Runnable() { // from class: f23
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        d51 d51Var2 = d51Var;
                        i23 i23Var2 = i23Var;
                        switch (b3) {
                            case 0:
                                d51Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    i23Var2.W1 = groupcallstreamrtmpurl.url;
                                    i23Var2.X1 = groupcallstreamrtmpurl.key;
                                    i23Var2.Y1 = new SpannableStringBuilder(i23Var2.X1);
                                    i23Var2.Z1.O(true);
                                    break;
                                }
                                break;
                            default:
                                d51Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    i23Var2.W1 = groupcallstreamrtmpurl2.url;
                                    i23Var2.X1 = groupcallstreamrtmpurl2.key;
                                    i23Var2.Y1 = new SpannableStringBuilder(i23Var2.X1);
                                    i23Var2.Z1.O(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                hl.d3(new Runnable() { // from class: f23
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        d51 d51Var2 = d51Var;
                        i23 i23Var2 = i23Var;
                        switch (b32) {
                            case 0:
                                d51Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    i23Var2.W1 = groupcallstreamrtmpurl.url;
                                    i23Var2.X1 = groupcallstreamrtmpurl.key;
                                    i23Var2.Y1 = new SpannableStringBuilder(i23Var2.X1);
                                    i23Var2.Z1.O(true);
                                    break;
                                }
                                break;
                            default:
                                d51Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    i23Var2.W1 = groupcallstreamrtmpurl2.url;
                                    i23Var2.X1 = groupcallstreamrtmpurl2.key;
                                    i23Var2.Y1 = new SpannableStringBuilder(i23Var2.X1);
                                    i23Var2.Z1.O(true);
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
