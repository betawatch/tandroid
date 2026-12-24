// default package

import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class r13 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ t13 b;

    public r13(t13 t13Var, boolean z) {
        this.b = t13Var;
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
        String t;
        File L;
        TLRPC.Document document;
        t13 t13Var = this.b;
        int i = t13Var.d;
        byte b = t13Var.T;
        String str2 = null;
        if (b == 5 || b == 3) {
            TLRPC.Document document2 = t13Var.P;
            if (document2 != null) {
                str2 = ok4.t(null, document2);
                ok4.I(i);
                file = ok4.L(t13Var.P);
            } else {
                if (t13Var.N.content instanceof TLRPC.TL_webDocument) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Utilities.a(t13Var.N.content.url));
                    sb.append(".");
                    sb.append(wz5.x(t13Var.N.content.url, t13Var.T == 5 ? "mp3" : "ogg"));
                    str2 = sb.toString();
                    file = new File(ok4.B(4), str2);
                }
                str = null;
                file2 = null;
            }
            file2 = file;
            str = str2;
        } else {
            if (t13Var.U) {
                TLRPC.BotInlineResult botInlineResult = t13Var.N;
                if (botInlineResult != null) {
                    TLRPC.Document document3 = botInlineResult.document;
                    if (document3 instanceof TLRPC.TL_document) {
                        t = ok4.t(null, document3);
                        ok4.I(i);
                        L = ok4.L(t13Var.N.document);
                    } else {
                        TLRPC.Photo photo = botInlineResult.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            TLRPC.PhotoSize y = ok4.y(photo.sizes, cn.b1(false), true, null, false);
                            t13Var.S = y;
                            t = ok4.t(null, y);
                            ok4.I(i);
                            L = ok4.L(t13Var.S);
                        } else if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(Utilities.a(t13Var.N.content.url));
                            sb2.append(".");
                            TLRPC.WebDocument webDocument = t13Var.N.content;
                            sb2.append(wz5.x(webDocument.url, ok4.J(webDocument.mime_type)));
                            t = sb2.toString();
                            L = new File(ok4.B(4), t);
                            if (t13Var.T == 2) {
                                TLRPC.WebDocument webDocument2 = t13Var.N.thumb;
                                if ((webDocument2 instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument2.mime_type)) {
                                    t = null;
                                }
                            }
                        } else {
                            if (botInlineResult.thumb instanceof TLRPC.TL_webDocument) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(Utilities.a(t13Var.N.thumb.url));
                                sb3.append(".");
                                TLRPC.WebDocument webDocument3 = t13Var.N.thumb;
                                sb3.append(wz5.x(webDocument3.url, ok4.J(webDocument3.mime_type)));
                                t = sb3.toString();
                                L = new File(ok4.B(4), t);
                            }
                            L = null;
                            t = null;
                        }
                    }
                    document = t13Var.P;
                    if (document == null && t13Var.T == 2 && fi7.N0(document) != null) {
                        file2 = L;
                        str = str2;
                    } else {
                        file2 = L;
                        str = t;
                    }
                } else {
                    TLRPC.Document document4 = t13Var.P;
                    if (document4 != null) {
                        t = ok4.t(null, document4);
                        ok4.I(i);
                        L = ok4.L(t13Var.P);
                        document = t13Var.P;
                        if (document == null) {
                        }
                        file2 = L;
                        str = t;
                    }
                    L = null;
                    t = null;
                    document = t13Var.P;
                    if (document == null) {
                    }
                    file2 = L;
                    str = t;
                }
            }
            str = null;
            file2 = null;
        }
        cn.g3(new fd1(this, str, file2, !TextUtils.isEmpty(str) && file2.exists(), this.a));
    }
}
