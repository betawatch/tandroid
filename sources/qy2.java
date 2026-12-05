// default package

import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qy2 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ sy2 b;

    public qy2(sy2 sy2Var, boolean z) {
        this.b = sy2Var;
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
        sy2 sy2Var = this.b;
        int i = sy2Var.d;
        byte b = sy2Var.Q;
        String str2 = null;
        if (b == 5 || b == 3) {
            TLRPC.Document document2 = sy2Var.M;
            if (document2 != null) {
                str2 = ze4.s(null, document2);
                ze4.H(i);
                file = ze4.K(sy2Var.M);
            } else {
                if (sy2Var.K.content instanceof TLRPC.TL_webDocument) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Utilities.a(sy2Var.K.content.url));
                    sb.append(".");
                    sb.append(kr5.x(sy2Var.K.content.url, sy2Var.Q == 5 ? "mp3" : "ogg"));
                    str2 = sb.toString();
                    file = new File(ze4.A(4), str2);
                }
                str = null;
                file2 = null;
            }
            file2 = file;
            str = str2;
        } else {
            if (sy2Var.R) {
                TLRPC.BotInlineResult botInlineResult = sy2Var.K;
                if (botInlineResult != null) {
                    TLRPC.Document document3 = botInlineResult.document;
                    if (document3 instanceof TLRPC.TL_document) {
                        s = ze4.s(null, document3);
                        ze4.H(i);
                        K = ze4.K(sy2Var.K.document);
                    } else {
                        TLRPC.Photo photo = botInlineResult.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            TLRPC.PhotoSize x = ze4.x(photo.sizes, pl.Z0(false), true, null, false);
                            sy2Var.P = x;
                            s = ze4.s(null, x);
                            ze4.H(i);
                            K = ze4.K(sy2Var.P);
                        } else if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(Utilities.a(sy2Var.K.content.url));
                            sb2.append(".");
                            TLRPC.WebDocument webDocument = sy2Var.K.content;
                            sb2.append(kr5.x(webDocument.url, ze4.I(webDocument.mime_type)));
                            s = sb2.toString();
                            K = new File(ze4.A(4), s);
                            if (sy2Var.Q == 2) {
                                TLRPC.WebDocument webDocument2 = sy2Var.K.thumb;
                                if ((webDocument2 instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument2.mime_type)) {
                                    s = null;
                                }
                            }
                        } else {
                            if (botInlineResult.thumb instanceof TLRPC.TL_webDocument) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(Utilities.a(sy2Var.K.thumb.url));
                                sb3.append(".");
                                TLRPC.WebDocument webDocument3 = sy2Var.K.thumb;
                                sb3.append(kr5.x(webDocument3.url, ze4.I(webDocument3.mime_type)));
                                s = sb3.toString();
                                K = new File(ze4.A(4), s);
                            }
                            K = null;
                            s = null;
                        }
                    }
                    document = sy2Var.M;
                    if (document == null && sy2Var.Q == 2 && e97.K0(document) != null) {
                        file2 = K;
                        str = str2;
                    } else {
                        file2 = K;
                        str = s;
                    }
                } else {
                    TLRPC.Document document4 = sy2Var.M;
                    if (document4 != null) {
                        s = ze4.s(null, document4);
                        ze4.H(i);
                        K = ze4.K(sy2Var.M);
                        document = sy2Var.M;
                        if (document == null) {
                        }
                        file2 = K;
                        str = s;
                    }
                    K = null;
                    s = null;
                    document = sy2Var.M;
                    if (document == null) {
                    }
                    file2 = K;
                    str = s;
                }
            }
            str = null;
            file2 = null;
        }
        pl.e3(new cb1(this, str, file2, !TextUtils.isEmpty(str) && file2.exists(), this.a));
    }
}
