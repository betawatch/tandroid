// default package

import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class p03 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ r03 b;

    public p03(r03 r03Var, boolean z) {
        this.b = r03Var;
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
        r03 r03Var = this.b;
        int i = r03Var.d;
        byte b = r03Var.T;
        String str2 = null;
        if (b == 5 || b == 3) {
            TLRPC.Document document2 = r03Var.P;
            if (document2 != null) {
                str2 = kj4.s(null, document2);
                kj4.H(i);
                file = kj4.K(r03Var.P);
            } else {
                if (r03Var.N.content instanceof TLRPC.TL_webDocument) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Utilities.a(r03Var.N.content.url));
                    sb.append(".");
                    sb.append(py5.x(r03Var.N.content.url, r03Var.T == 5 ? "mp3" : "ogg"));
                    str2 = sb.toString();
                    file = new File(kj4.A(4), str2);
                }
                str = null;
                file2 = null;
            }
            file2 = file;
            str = str2;
        } else {
            if (r03Var.U) {
                TLRPC.BotInlineResult botInlineResult = r03Var.N;
                if (botInlineResult != null) {
                    TLRPC.Document document3 = botInlineResult.document;
                    if (document3 instanceof TLRPC.TL_document) {
                        s = kj4.s(null, document3);
                        kj4.H(i);
                        K = kj4.K(r03Var.N.document);
                    } else {
                        TLRPC.Photo photo = botInlineResult.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            TLRPC.PhotoSize x = kj4.x(photo.sizes, cm.a1(false), true, null, false);
                            r03Var.S = x;
                            s = kj4.s(null, x);
                            kj4.H(i);
                            K = kj4.K(r03Var.S);
                        } else if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(Utilities.a(r03Var.N.content.url));
                            sb2.append(".");
                            TLRPC.WebDocument webDocument = r03Var.N.content;
                            sb2.append(py5.x(webDocument.url, kj4.I(webDocument.mime_type)));
                            s = sb2.toString();
                            K = new File(kj4.A(4), s);
                            if (r03Var.T == 2) {
                                TLRPC.WebDocument webDocument2 = r03Var.N.thumb;
                                if ((webDocument2 instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument2.mime_type)) {
                                    s = null;
                                }
                            }
                        } else {
                            if (botInlineResult.thumb instanceof TLRPC.TL_webDocument) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(Utilities.a(r03Var.N.thumb.url));
                                sb3.append(".");
                                TLRPC.WebDocument webDocument3 = r03Var.N.thumb;
                                sb3.append(py5.x(webDocument3.url, kj4.I(webDocument3.mime_type)));
                                s = sb3.toString();
                                K = new File(kj4.A(4), s);
                            }
                            K = null;
                            s = null;
                        }
                    }
                    document = r03Var.P;
                    if (document == null && r03Var.T == 2 && ug7.K0(document) != null) {
                        file2 = K;
                        str = str2;
                    } else {
                        file2 = K;
                        str = s;
                    }
                } else {
                    TLRPC.Document document4 = r03Var.P;
                    if (document4 != null) {
                        s = kj4.s(null, document4);
                        kj4.H(i);
                        K = kj4.K(r03Var.P);
                        document = r03Var.P;
                        if (document == null) {
                        }
                        file2 = K;
                        str = s;
                    }
                    K = null;
                    s = null;
                    document = r03Var.P;
                    if (document == null) {
                    }
                    file2 = K;
                    str = s;
                }
            }
            str = null;
            file2 = null;
        }
        cm.f3(new gc1(this, str, file2, !TextUtils.isEmpty(str) && file2.exists(), this.a));
    }
}
