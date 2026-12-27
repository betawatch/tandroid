// default package

import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class i13 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ k13 b;

    public i13(k13 k13Var, boolean z) {
        this.b = k13Var;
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
        k13 k13Var = this.b;
        int i = k13Var.d;
        byte b = k13Var.T;
        String str2 = null;
        if (b == 5 || b == 3) {
            TLRPC.Document document2 = k13Var.P;
            if (document2 != null) {
                str2 = gk4.t(null, document2);
                gk4.I(i);
                file = gk4.L(k13Var.P);
            } else {
                if (k13Var.N.content instanceof TLRPC.TL_webDocument) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Utilities.a(k13Var.N.content.url));
                    sb.append(".");
                    sb.append(lz5.x(k13Var.N.content.url, k13Var.T == 5 ? "mp3" : "ogg"));
                    str2 = sb.toString();
                    file = new File(gk4.B(4), str2);
                }
                str = null;
                file2 = null;
            }
            file2 = file;
            str = str2;
        } else {
            if (k13Var.U) {
                TLRPC.BotInlineResult botInlineResult = k13Var.N;
                if (botInlineResult != null) {
                    TLRPC.Document document3 = botInlineResult.document;
                    if (document3 instanceof TLRPC.TL_document) {
                        t = gk4.t(null, document3);
                        gk4.I(i);
                        L = gk4.L(k13Var.N.document);
                    } else {
                        TLRPC.Photo photo = botInlineResult.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            TLRPC.PhotoSize y = gk4.y(photo.sizes, an.b1(false), true, null, false);
                            k13Var.S = y;
                            t = gk4.t(null, y);
                            gk4.I(i);
                            L = gk4.L(k13Var.S);
                        } else if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(Utilities.a(k13Var.N.content.url));
                            sb2.append(".");
                            TLRPC.WebDocument webDocument = k13Var.N.content;
                            sb2.append(lz5.x(webDocument.url, gk4.J(webDocument.mime_type)));
                            t = sb2.toString();
                            L = new File(gk4.B(4), t);
                            if (k13Var.T == 2) {
                                TLRPC.WebDocument webDocument2 = k13Var.N.thumb;
                                if ((webDocument2 instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument2.mime_type)) {
                                    t = null;
                                }
                            }
                        } else {
                            if (botInlineResult.thumb instanceof TLRPC.TL_webDocument) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(Utilities.a(k13Var.N.thumb.url));
                                sb3.append(".");
                                TLRPC.WebDocument webDocument3 = k13Var.N.thumb;
                                sb3.append(lz5.x(webDocument3.url, gk4.J(webDocument3.mime_type)));
                                t = sb3.toString();
                                L = new File(gk4.B(4), t);
                            }
                            L = null;
                            t = null;
                        }
                    }
                    document = k13Var.P;
                    if (document == null && k13Var.T == 2 && hh7.N0(document) != null) {
                        file2 = L;
                        str = str2;
                    } else {
                        file2 = L;
                        str = t;
                    }
                } else {
                    TLRPC.Document document4 = k13Var.P;
                    if (document4 != null) {
                        t = gk4.t(null, document4);
                        gk4.I(i);
                        L = gk4.L(k13Var.P);
                        document = k13Var.P;
                        if (document == null) {
                        }
                        file2 = L;
                        str = t;
                    }
                    L = null;
                    t = null;
                    document = k13Var.P;
                    if (document == null) {
                    }
                    file2 = L;
                    str = t;
                }
            }
            str = null;
            file2 = null;
        }
        an.h3(new yc1(this, str, file2, !TextUtils.isEmpty(str) && file2.exists(), this.a));
    }
}
