// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t53 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v53 b;
    public final /* synthetic */ f71 c;

    public /* synthetic */ t53(v53 v53Var, f71 f71Var, byte b) {
        this.a = b;
        this.b = v53Var;
        this.c = f71Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final f71 f71Var = this.c;
        final v53 v53Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                cm.f3(new Runnable() { // from class: s53
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        f71 f71Var2 = f71Var;
                        v53 v53Var2 = v53Var;
                        switch (b3) {
                            case 0:
                                f71Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    v53Var2.V1 = groupcallstreamrtmpurl.url;
                                    v53Var2.W1 = groupcallstreamrtmpurl.key;
                                    v53Var2.X1 = new SpannableStringBuilder(v53Var2.W1);
                                    v53Var2.Y1.O(true);
                                    break;
                                }
                                break;
                            default:
                                f71Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    v53Var2.V1 = groupcallstreamrtmpurl2.url;
                                    v53Var2.W1 = groupcallstreamrtmpurl2.key;
                                    v53Var2.X1 = new SpannableStringBuilder(v53Var2.W1);
                                    v53Var2.Y1.O(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                cm.f3(new Runnable() { // from class: s53
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        f71 f71Var2 = f71Var;
                        v53 v53Var2 = v53Var;
                        switch (b32) {
                            case 0:
                                f71Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    v53Var2.V1 = groupcallstreamrtmpurl.url;
                                    v53Var2.W1 = groupcallstreamrtmpurl.key;
                                    v53Var2.X1 = new SpannableStringBuilder(v53Var2.W1);
                                    v53Var2.Y1.O(true);
                                    break;
                                }
                                break;
                            default:
                                f71Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    v53Var2.V1 = groupcallstreamrtmpurl2.url;
                                    v53Var2.W1 = groupcallstreamrtmpurl2.key;
                                    v53Var2.X1 = new SpannableStringBuilder(v53Var2.W1);
                                    v53Var2.Y1.O(true);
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
