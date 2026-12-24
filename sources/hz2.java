// default package

import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class hz2 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ jz2 b;

    public hz2(jz2 jz2Var, boolean z) {
        this.b = jz2Var;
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
        jz2 jz2Var = this.b;
        int i = jz2Var.d;
        byte b = jz2Var.Q;
        String str2 = null;
        if (b == 5 || b == 3) {
            TLRPC.Document document2 = jz2Var.M;
            if (document2 != null) {
                str2 = uf4.t(null, document2);
                uf4.I(i);
                file = uf4.L(jz2Var.M);
            } else {
                if (jz2Var.K.content instanceof TLRPC.TL_webDocument) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Utilities.a(jz2Var.K.content.url));
                    sb.append(".");
                    sb.append(fu5.x(jz2Var.K.content.url, jz2Var.Q == 5 ? "mp3" : "ogg"));
                    str2 = sb.toString();
                    file = new File(uf4.B(4), str2);
                }
                str = null;
                file2 = null;
            }
            file2 = file;
            str = str2;
        } else {
            if (jz2Var.R) {
                TLRPC.BotInlineResult botInlineResult = jz2Var.K;
                if (botInlineResult != null) {
                    TLRPC.Document document3 = botInlineResult.document;
                    if (document3 instanceof TLRPC.TL_document) {
                        t = uf4.t(null, document3);
                        uf4.I(i);
                        L = uf4.L(jz2Var.K.document);
                    } else {
                        TLRPC.Photo photo = botInlineResult.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            TLRPC.PhotoSize y = uf4.y(photo.sizes, bm.b1(false), true, null, false);
                            jz2Var.P = y;
                            t = uf4.t(null, y);
                            uf4.I(i);
                            L = uf4.L(jz2Var.P);
                        } else if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(Utilities.a(jz2Var.K.content.url));
                            sb2.append(".");
                            TLRPC.WebDocument webDocument = jz2Var.K.content;
                            sb2.append(fu5.x(webDocument.url, uf4.J(webDocument.mime_type)));
                            t = sb2.toString();
                            L = new File(uf4.B(4), t);
                            if (jz2Var.Q == 2) {
                                TLRPC.WebDocument webDocument2 = jz2Var.K.thumb;
                                if ((webDocument2 instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument2.mime_type)) {
                                    t = null;
                                }
                            }
                        } else {
                            if (botInlineResult.thumb instanceof TLRPC.TL_webDocument) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(Utilities.a(jz2Var.K.thumb.url));
                                sb3.append(".");
                                TLRPC.WebDocument webDocument3 = jz2Var.K.thumb;
                                sb3.append(fu5.x(webDocument3.url, uf4.J(webDocument3.mime_type)));
                                t = sb3.toString();
                                L = new File(uf4.B(4), t);
                            }
                            L = null;
                            t = null;
                        }
                    }
                    document = jz2Var.M;
                    if (document == null && jz2Var.Q == 2 && fc7.N0(document) != null) {
                        file2 = L;
                        str = str2;
                    } else {
                        file2 = L;
                        str = t;
                    }
                } else {
                    TLRPC.Document document4 = jz2Var.M;
                    if (document4 != null) {
                        t = uf4.t(null, document4);
                        uf4.I(i);
                        L = uf4.L(jz2Var.M);
                        document = jz2Var.M;
                        if (document == null) {
                        }
                        file2 = L;
                        str = t;
                    }
                    L = null;
                    t = null;
                    document = jz2Var.M;
                    if (document == null) {
                    }
                    file2 = L;
                    str = t;
                }
            }
            str = null;
            file2 = null;
        }
        bm.g3(new mb1(this, str, file2, !TextUtils.isEmpty(str) && file2.exists(), this.a));
    }
}
