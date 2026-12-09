// default package

import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class az2 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ cz2 b;

    public az2(cz2 cz2Var, boolean z) {
        this.b = cz2Var;
        this.a = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00fa  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        File file;
        File file2;
        String str;
        String s;
        File K;
        TLRPC.Document document;
        cz2 cz2Var = this.b;
        int i = cz2Var.d;
        byte b = cz2Var.Q;
        String str2 = null;
        if (b == 5 || b == 3) {
            TLRPC.Document document2 = cz2Var.M;
            if (document2 != null) {
                str2 = hf4.s(null, document2);
                hf4.H(i);
                file = hf4.K(cz2Var.M);
            } else {
                if (cz2Var.K.content instanceof TLRPC.TL_webDocument) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Utilities.a(cz2Var.K.content.url));
                    sb.append(".");
                    sb.append(vs5.x(cz2Var.K.content.url, cz2Var.Q == 5 ? "mp3" : "ogg"));
                    str2 = sb.toString();
                    file = new File(hf4.A(4), str2);
                }
                str = null;
                file2 = null;
            }
            file2 = file;
            str = str2;
        } else {
            if (cz2Var.R) {
                TLRPC.BotInlineResult botInlineResult = cz2Var.K;
                if (botInlineResult != null) {
                    TLRPC.Document document3 = botInlineResult.document;
                    if (document3 instanceof TLRPC.TL_document) {
                        s = hf4.s(null, document3);
                        hf4.H(i);
                        K = hf4.K(cz2Var.K.document);
                    } else {
                        TLRPC.Photo photo = botInlineResult.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            TLRPC.PhotoSize x = hf4.x(photo.sizes, bm.a1(false), true, null, false);
                            cz2Var.P = x;
                            s = hf4.s(null, x);
                            hf4.H(i);
                            K = hf4.K(cz2Var.P);
                        } else if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(Utilities.a(cz2Var.K.content.url));
                            sb2.append(".");
                            TLRPC.WebDocument webDocument = cz2Var.K.content;
                            sb2.append(vs5.x(webDocument.url, hf4.I(webDocument.mime_type)));
                            s = sb2.toString();
                            K = new File(hf4.A(4), s);
                            if (cz2Var.Q == 2) {
                                TLRPC.WebDocument webDocument2 = cz2Var.K.thumb;
                                if ((webDocument2 instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument2.mime_type)) {
                                    s = null;
                                }
                            }
                        } else {
                            if (botInlineResult.thumb instanceof TLRPC.TL_webDocument) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(Utilities.a(cz2Var.K.thumb.url));
                                sb3.append(".");
                                TLRPC.WebDocument webDocument3 = cz2Var.K.thumb;
                                sb3.append(vs5.x(webDocument3.url, hf4.I(webDocument3.mime_type)));
                                s = sb3.toString();
                                K = new File(hf4.A(4), s);
                            }
                            K = null;
                            s = null;
                        }
                    }
                    document = cz2Var.M;
                    if (document == null && cz2Var.Q == 2 && pa7.K0(document) != null) {
                        file2 = K;
                        str = str2;
                    } else {
                        file2 = K;
                        str = s;
                    }
                } else {
                    TLRPC.Document document4 = cz2Var.M;
                    if (document4 != null) {
                        s = hf4.s(null, document4);
                        hf4.H(i);
                        K = hf4.K(cz2Var.M);
                        document = cz2Var.M;
                        if (document == null) {
                        }
                        file2 = K;
                        str = s;
                    }
                    K = null;
                    s = null;
                    document = cz2Var.M;
                    if (document == null) {
                    }
                    file2 = K;
                    str = s;
                }
            }
            str = null;
            file2 = null;
        }
        bm.f3(new mb1(this, str, file2, !TextUtils.isEmpty(str) && file2.exists(), this.a));
    }
}
