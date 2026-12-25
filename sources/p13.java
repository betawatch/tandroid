// default package

import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class p13 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ r13 b;

    public p13(r13 r13Var, boolean z) {
        this.b = r13Var;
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
        r13 r13Var = this.b;
        int i = r13Var.d;
        byte b = r13Var.T;
        String str2 = null;
        if (b == 5 || b == 3) {
            TLRPC.Document document2 = r13Var.P;
            if (document2 != null) {
                str2 = mk4.t(null, document2);
                mk4.I(i);
                file = mk4.L(r13Var.P);
            } else {
                if (r13Var.N.content instanceof TLRPC.TL_webDocument) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Utilities.a(r13Var.N.content.url));
                    sb.append(".");
                    sb.append(sz5.x(r13Var.N.content.url, r13Var.T == 5 ? "mp3" : "ogg"));
                    str2 = sb.toString();
                    file = new File(mk4.B(4), str2);
                }
                str = null;
                file2 = null;
            }
            file2 = file;
            str = str2;
        } else {
            if (r13Var.U) {
                TLRPC.BotInlineResult botInlineResult = r13Var.N;
                if (botInlineResult != null) {
                    TLRPC.Document document3 = botInlineResult.document;
                    if (document3 instanceof TLRPC.TL_document) {
                        t = mk4.t(null, document3);
                        mk4.I(i);
                        L = mk4.L(r13Var.N.document);
                    } else {
                        TLRPC.Photo photo = botInlineResult.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            TLRPC.PhotoSize y = mk4.y(photo.sizes, cn.b1(false), true, null, false);
                            r13Var.S = y;
                            t = mk4.t(null, y);
                            mk4.I(i);
                            L = mk4.L(r13Var.S);
                        } else if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(Utilities.a(r13Var.N.content.url));
                            sb2.append(".");
                            TLRPC.WebDocument webDocument = r13Var.N.content;
                            sb2.append(sz5.x(webDocument.url, mk4.J(webDocument.mime_type)));
                            t = sb2.toString();
                            L = new File(mk4.B(4), t);
                            if (r13Var.T == 2) {
                                TLRPC.WebDocument webDocument2 = r13Var.N.thumb;
                                if ((webDocument2 instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument2.mime_type)) {
                                    t = null;
                                }
                            }
                        } else {
                            if (botInlineResult.thumb instanceof TLRPC.TL_webDocument) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(Utilities.a(r13Var.N.thumb.url));
                                sb3.append(".");
                                TLRPC.WebDocument webDocument3 = r13Var.N.thumb;
                                sb3.append(sz5.x(webDocument3.url, mk4.J(webDocument3.mime_type)));
                                t = sb3.toString();
                                L = new File(mk4.B(4), t);
                            }
                            L = null;
                            t = null;
                        }
                    }
                    document = r13Var.P;
                    if (document == null && r13Var.T == 2 && qh7.N0(document) != null) {
                        file2 = L;
                        str = str2;
                    } else {
                        file2 = L;
                        str = t;
                    }
                } else {
                    TLRPC.Document document4 = r13Var.P;
                    if (document4 != null) {
                        t = mk4.t(null, document4);
                        mk4.I(i);
                        L = mk4.L(r13Var.P);
                        document = r13Var.P;
                        if (document == null) {
                        }
                        file2 = L;
                        str = t;
                    }
                    L = null;
                    t = null;
                    document = r13Var.P;
                    if (document == null) {
                    }
                    file2 = L;
                    str = t;
                }
            }
            str = null;
            file2 = null;
        }
        cn.g3(new dd1(this, str, file2, !TextUtils.isEmpty(str) && file2.exists(), this.a));
    }
}
