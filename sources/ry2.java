// default package

import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ry2 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ ty2 b;

    public ry2(ty2 ty2Var, boolean z) {
        this.b = ty2Var;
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
        File J;
        TLRPC.Document document;
        ty2 ty2Var = this.b;
        int i = ty2Var.d;
        byte b = ty2Var.Q;
        String str2 = null;
        if (b == 5 || b == 3) {
            TLRPC.Document document2 = ty2Var.M;
            if (document2 != null) {
                str2 = qe4.s(null, document2);
                qe4.H(i);
                file = qe4.J(ty2Var.M);
            } else {
                if (ty2Var.K.content instanceof TLRPC.TL_webDocument) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Utilities.a(ty2Var.K.content.url));
                    sb.append(".");
                    sb.append(dr5.x(ty2Var.K.content.url, ty2Var.Q == 5 ? "mp3" : "ogg"));
                    str2 = sb.toString();
                    file = new File(qe4.A(4), str2);
                }
                str = null;
                file2 = null;
            }
            file2 = file;
            str = str2;
        } else {
            if (ty2Var.R) {
                TLRPC.BotInlineResult botInlineResult = ty2Var.K;
                if (botInlineResult != null) {
                    TLRPC.Document document3 = botInlineResult.document;
                    if (document3 instanceof TLRPC.TL_document) {
                        s = qe4.s(null, document3);
                        qe4.H(i);
                        J = qe4.J(ty2Var.K.document);
                    } else {
                        TLRPC.Photo photo = botInlineResult.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            TLRPC.PhotoSize x = qe4.x(photo.sizes, pl.Z0(false), true, null, false);
                            ty2Var.P = x;
                            s = qe4.s(null, x);
                            qe4.H(i);
                            J = qe4.J(ty2Var.P);
                        } else if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(Utilities.a(ty2Var.K.content.url));
                            sb2.append(".");
                            TLRPC.WebDocument webDocument = ty2Var.K.content;
                            sb2.append(dr5.x(webDocument.url, qe4.I(webDocument.mime_type)));
                            s = sb2.toString();
                            J = new File(qe4.A(4), s);
                            if (ty2Var.Q == 2) {
                                TLRPC.WebDocument webDocument2 = ty2Var.K.thumb;
                                if ((webDocument2 instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument2.mime_type)) {
                                    s = null;
                                }
                            }
                        } else {
                            if (botInlineResult.thumb instanceof TLRPC.TL_webDocument) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(Utilities.a(ty2Var.K.thumb.url));
                                sb3.append(".");
                                TLRPC.WebDocument webDocument3 = ty2Var.K.thumb;
                                sb3.append(dr5.x(webDocument3.url, qe4.I(webDocument3.mime_type)));
                                s = sb3.toString();
                                J = new File(qe4.A(4), s);
                            }
                            J = null;
                            s = null;
                        }
                    }
                    document = ty2Var.M;
                    if (document == null && ty2Var.Q == 2 && u87.K0(document) != null) {
                        file2 = J;
                        str = str2;
                    } else {
                        file2 = J;
                        str = s;
                    }
                } else {
                    TLRPC.Document document4 = ty2Var.M;
                    if (document4 != null) {
                        s = qe4.s(null, document4);
                        qe4.H(i);
                        J = qe4.J(ty2Var.M);
                        document = ty2Var.M;
                        if (document == null) {
                        }
                        file2 = J;
                        str = s;
                    }
                    J = null;
                    s = null;
                    document = ty2Var.M;
                    if (document == null) {
                    }
                    file2 = J;
                    str = s;
                }
            }
            str = null;
            file2 = null;
        }
        pl.e3(new cb1(this, str, file2, !TextUtils.isEmpty(str) && file2.exists(), this.a));
    }
}
