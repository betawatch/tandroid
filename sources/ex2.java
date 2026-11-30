// default package

import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ex2 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ gx2 b;

    public ex2(gx2 gx2Var, boolean z) {
        this.b = gx2Var;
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
        gx2 gx2Var = this.b;
        int i = gx2Var.d;
        byte b = gx2Var.Q;
        String str2 = null;
        if (b == 5 || b == 3) {
            TLRPC.Document document2 = gx2Var.M;
            if (document2 != null) {
                str2 = zc4.s(null, document2);
                zc4.H(i);
                file = zc4.J(gx2Var.M);
            } else {
                if (gx2Var.K.content instanceof TLRPC.TL_webDocument) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Utilities.a(gx2Var.K.content.url));
                    sb.append(".");
                    sb.append(lp5.x(gx2Var.K.content.url, gx2Var.Q == 5 ? "mp3" : "ogg"));
                    str2 = sb.toString();
                    file = new File(zc4.A(4), str2);
                }
                str = null;
                file2 = null;
            }
            file2 = file;
            str = str2;
        } else {
            if (gx2Var.R) {
                TLRPC.BotInlineResult botInlineResult = gx2Var.K;
                if (botInlineResult != null) {
                    TLRPC.Document document3 = botInlineResult.document;
                    if (document3 instanceof TLRPC.TL_document) {
                        s = zc4.s(null, document3);
                        zc4.H(i);
                        J = zc4.J(gx2Var.K.document);
                    } else {
                        TLRPC.Photo photo = botInlineResult.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            TLRPC.PhotoSize x = zc4.x(photo.sizes, hl.Z0(false), true, null, false);
                            gx2Var.P = x;
                            s = zc4.s(null, x);
                            zc4.H(i);
                            J = zc4.J(gx2Var.P);
                        } else if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(Utilities.a(gx2Var.K.content.url));
                            sb2.append(".");
                            TLRPC.WebDocument webDocument = gx2Var.K.content;
                            sb2.append(lp5.x(webDocument.url, zc4.I(webDocument.mime_type)));
                            s = sb2.toString();
                            J = new File(zc4.A(4), s);
                            if (gx2Var.Q == 2) {
                                TLRPC.WebDocument webDocument2 = gx2Var.K.thumb;
                                if ((webDocument2 instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument2.mime_type)) {
                                    s = null;
                                }
                            }
                        } else {
                            if (botInlineResult.thumb instanceof TLRPC.TL_webDocument) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(Utilities.a(gx2Var.K.thumb.url));
                                sb3.append(".");
                                TLRPC.WebDocument webDocument3 = gx2Var.K.thumb;
                                sb3.append(lp5.x(webDocument3.url, zc4.I(webDocument3.mime_type)));
                                s = sb3.toString();
                                J = new File(zc4.A(4), s);
                            }
                            J = null;
                            s = null;
                        }
                    }
                    document = gx2Var.M;
                    if (document == null && gx2Var.Q == 2 && a77.J0(document) != null) {
                        file2 = J;
                        str = str2;
                    } else {
                        file2 = J;
                        str = s;
                    }
                } else {
                    TLRPC.Document document4 = gx2Var.M;
                    if (document4 != null) {
                        s = zc4.s(null, document4);
                        zc4.H(i);
                        J = zc4.J(gx2Var.M);
                        document = gx2Var.M;
                        if (document == null) {
                        }
                        file2 = J;
                        str = s;
                    }
                    J = null;
                    s = null;
                    document = gx2Var.M;
                    if (document == null) {
                    }
                    file2 = J;
                    str = s;
                }
            }
            str = null;
            file2 = null;
        }
        hl.d3(new da1(this, str, file2, !TextUtils.isEmpty(str) && file2.exists(), this.a));
    }
}
