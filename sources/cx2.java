// default package

import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class cx2 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ ex2 b;

    public cx2(ex2 ex2Var, boolean z) {
        this.b = ex2Var;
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
        ex2 ex2Var = this.b;
        int i = ex2Var.d;
        byte b = ex2Var.Q;
        String str2 = null;
        if (b == 5 || b == 3) {
            TLRPC.Document document2 = ex2Var.M;
            if (document2 != null) {
                str2 = tc4.s(null, document2);
                tc4.H(i);
                file = tc4.J(ex2Var.M);
            } else {
                if (ex2Var.K.content instanceof TLRPC.TL_webDocument) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Utilities.a(ex2Var.K.content.url));
                    sb.append(".");
                    sb.append(ho5.x(ex2Var.K.content.url, ex2Var.Q == 5 ? "mp3" : "ogg"));
                    str2 = sb.toString();
                    file = new File(tc4.A(4), str2);
                }
                str = null;
                file2 = null;
            }
            file2 = file;
            str = str2;
        } else {
            if (ex2Var.R) {
                TLRPC.BotInlineResult botInlineResult = ex2Var.K;
                if (botInlineResult != null) {
                    TLRPC.Document document3 = botInlineResult.document;
                    if (document3 instanceof TLRPC.TL_document) {
                        s = tc4.s(null, document3);
                        tc4.H(i);
                        J = tc4.J(ex2Var.K.document);
                    } else {
                        TLRPC.Photo photo = botInlineResult.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            TLRPC.PhotoSize x = tc4.x(photo.sizes, gl.Z0(false), true, null, false);
                            ex2Var.P = x;
                            s = tc4.s(null, x);
                            tc4.H(i);
                            J = tc4.J(ex2Var.P);
                        } else if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(Utilities.a(ex2Var.K.content.url));
                            sb2.append(".");
                            TLRPC.WebDocument webDocument = ex2Var.K.content;
                            sb2.append(ho5.x(webDocument.url, tc4.I(webDocument.mime_type)));
                            s = sb2.toString();
                            J = new File(tc4.A(4), s);
                            if (ex2Var.Q == 2) {
                                TLRPC.WebDocument webDocument2 = ex2Var.K.thumb;
                                if ((webDocument2 instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument2.mime_type)) {
                                    s = null;
                                }
                            }
                        } else {
                            if (botInlineResult.thumb instanceof TLRPC.TL_webDocument) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(Utilities.a(ex2Var.K.thumb.url));
                                sb3.append(".");
                                TLRPC.WebDocument webDocument3 = ex2Var.K.thumb;
                                sb3.append(ho5.x(webDocument3.url, tc4.I(webDocument3.mime_type)));
                                s = sb3.toString();
                                J = new File(tc4.A(4), s);
                            }
                            J = null;
                            s = null;
                        }
                    }
                    document = ex2Var.M;
                    if (document == null && ex2Var.Q == 2 && y57.J0(document) != null) {
                        file2 = J;
                        str = str2;
                    } else {
                        file2 = J;
                        str = s;
                    }
                } else {
                    TLRPC.Document document4 = ex2Var.M;
                    if (document4 != null) {
                        s = tc4.s(null, document4);
                        tc4.H(i);
                        J = tc4.J(ex2Var.M);
                        document = ex2Var.M;
                        if (document == null) {
                        }
                        file2 = J;
                        str = s;
                    }
                    J = null;
                    s = null;
                    document = ex2Var.M;
                    if (document == null) {
                    }
                    file2 = J;
                    str = s;
                }
            }
            str = null;
            file2 = null;
        }
        gl.d3(new da1(this, str, file2, !TextUtils.isEmpty(str) && file2.exists(), this.a));
    }
}
