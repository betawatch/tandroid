// default package

import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class j13 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ l13 b;

    public j13(l13 l13Var, boolean z) {
        this.b = l13Var;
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
        l13 l13Var = this.b;
        int i = l13Var.d;
        byte b = l13Var.T;
        String str2 = null;
        if (b == 5 || b == 3) {
            TLRPC.Document document2 = l13Var.P;
            if (document2 != null) {
                str2 = hk4.t(null, document2);
                hk4.I(i);
                file = hk4.L(l13Var.P);
            } else {
                if (l13Var.N.content instanceof TLRPC.TL_webDocument) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Utilities.a(l13Var.N.content.url));
                    sb.append(".");
                    sb.append(nz5.x(l13Var.N.content.url, l13Var.T == 5 ? "mp3" : "ogg"));
                    str2 = sb.toString();
                    file = new File(hk4.B(4), str2);
                }
                str = null;
                file2 = null;
            }
            file2 = file;
            str = str2;
        } else {
            if (l13Var.U) {
                TLRPC.BotInlineResult botInlineResult = l13Var.N;
                if (botInlineResult != null) {
                    TLRPC.Document document3 = botInlineResult.document;
                    if (document3 instanceof TLRPC.TL_document) {
                        t = hk4.t(null, document3);
                        hk4.I(i);
                        L = hk4.L(l13Var.N.document);
                    } else {
                        TLRPC.Photo photo = botInlineResult.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            TLRPC.PhotoSize y = hk4.y(photo.sizes, an.b1(false), true, null, false);
                            l13Var.S = y;
                            t = hk4.t(null, y);
                            hk4.I(i);
                            L = hk4.L(l13Var.S);
                        } else if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(Utilities.a(l13Var.N.content.url));
                            sb2.append(".");
                            TLRPC.WebDocument webDocument = l13Var.N.content;
                            sb2.append(nz5.x(webDocument.url, hk4.J(webDocument.mime_type)));
                            t = sb2.toString();
                            L = new File(hk4.B(4), t);
                            if (l13Var.T == 2) {
                                TLRPC.WebDocument webDocument2 = l13Var.N.thumb;
                                if ((webDocument2 instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument2.mime_type)) {
                                    t = null;
                                }
                            }
                        } else {
                            if (botInlineResult.thumb instanceof TLRPC.TL_webDocument) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(Utilities.a(l13Var.N.thumb.url));
                                sb3.append(".");
                                TLRPC.WebDocument webDocument3 = l13Var.N.thumb;
                                sb3.append(nz5.x(webDocument3.url, hk4.J(webDocument3.mime_type)));
                                t = sb3.toString();
                                L = new File(hk4.B(4), t);
                            }
                            L = null;
                            t = null;
                        }
                    }
                    document = l13Var.P;
                    if (document == null && l13Var.T == 2 && vh7.N0(document) != null) {
                        file2 = L;
                        str = str2;
                    } else {
                        file2 = L;
                        str = t;
                    }
                } else {
                    TLRPC.Document document4 = l13Var.P;
                    if (document4 != null) {
                        t = hk4.t(null, document4);
                        hk4.I(i);
                        L = hk4.L(l13Var.P);
                        document = l13Var.P;
                        if (document == null) {
                        }
                        file2 = L;
                        str = t;
                    }
                    L = null;
                    t = null;
                    document = l13Var.P;
                    if (document == null) {
                    }
                    file2 = L;
                    str = t;
                }
            }
            str = null;
            file2 = null;
        }
        an.h3(new zc1(this, str, file2, !TextUtils.isEmpty(str) && file2.exists(), this.a));
    }
}
