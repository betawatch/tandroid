// default package

import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class oy2 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ qy2 b;

    public oy2(qy2 qy2Var, boolean z) {
        this.b = qy2Var;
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
        qy2 qy2Var = this.b;
        int i = qy2Var.d;
        byte b = qy2Var.T;
        String str2 = null;
        if (b == 5 || b == 3) {
            TLRPC.Document document2 = qy2Var.P;
            if (document2 != null) {
                str2 = og4.t(null, document2);
                og4.I(i);
                file = og4.L(qy2Var.P);
            } else {
                if (qy2Var.N.content instanceof g2d) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Utilities.a(qy2Var.N.content.url));
                    sb.append(".");
                    sb.append(xt5.x(qy2Var.N.content.url, qy2Var.T == 5 ? "mp3" : "ogg"));
                    str2 = sb.toString();
                    file = new File(og4.B(4), str2);
                }
                str = null;
                file2 = null;
            }
            file2 = file;
            str = str2;
        } else {
            if (qy2Var.U) {
                frb frbVar = qy2Var.N;
                if (frbVar != null) {
                    TLRPC.Document document3 = frbVar.document;
                    if (document3 instanceof TLRPC.TL_document) {
                        t = og4.t(null, document3);
                        og4.I(i);
                        L = og4.L(qy2Var.N.document);
                    } else {
                        TLRPC.Photo photo = frbVar.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            TLRPC.PhotoSize y = og4.y(photo.sizes, nm.b1(false), true, null, false);
                            qy2Var.S = y;
                            t = og4.t(null, y);
                            og4.I(i);
                            L = og4.L(qy2Var.S);
                        } else if (frbVar.content instanceof g2d) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(Utilities.a(qy2Var.N.content.url));
                            sb2.append(".");
                            f2d f2dVar = qy2Var.N.content;
                            sb2.append(xt5.x(f2dVar.url, og4.J(f2dVar.mime_type)));
                            t = sb2.toString();
                            L = new File(og4.B(4), t);
                            if (qy2Var.T == 2) {
                                f2d f2dVar2 = qy2Var.N.thumb;
                                if ((f2dVar2 instanceof g2d) && "video/mp4".equals(f2dVar2.mime_type)) {
                                    t = null;
                                }
                            }
                        } else {
                            if (frbVar.thumb instanceof g2d) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(Utilities.a(qy2Var.N.thumb.url));
                                sb3.append(".");
                                f2d f2dVar3 = qy2Var.N.thumb;
                                sb3.append(xt5.x(f2dVar3.url, og4.J(f2dVar3.mime_type)));
                                t = sb3.toString();
                                L = new File(og4.B(4), t);
                            }
                            L = null;
                            t = null;
                        }
                    }
                    document = qy2Var.P;
                    if (document == null && qy2Var.T == 2 && xa7.N0(document) != null) {
                        file2 = L;
                        str = str2;
                    } else {
                        file2 = L;
                        str = t;
                    }
                } else {
                    TLRPC.Document document4 = qy2Var.P;
                    if (document4 != null) {
                        t = og4.t(null, document4);
                        og4.I(i);
                        L = og4.L(qy2Var.P);
                        document = qy2Var.P;
                        if (document == null) {
                        }
                        file2 = L;
                        str = t;
                    }
                    L = null;
                    t = null;
                    document = qy2Var.P;
                    if (document == null) {
                    }
                    file2 = L;
                    str = t;
                }
            }
            str = null;
            file2 = null;
        }
        nm.h3(new rb1(this, str, file2, !TextUtils.isEmpty(str) && file2.exists(), this.a));
    }
}
