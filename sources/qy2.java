// default package

import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qy2 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ sy2 b;

    public qy2(sy2 sy2Var, boolean z) {
        this.b = sy2Var;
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
        sy2 sy2Var = this.b;
        int i = sy2Var.d;
        byte b = sy2Var.T;
        String str2 = null;
        if (b == 5 || b == 3) {
            TLRPC.Document document2 = sy2Var.P;
            if (document2 != null) {
                str2 = pg4.t(null, document2);
                pg4.I(i);
                file = pg4.L(sy2Var.P);
            } else {
                if (sy2Var.N.content instanceof a5d) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Utilities.a(sy2Var.N.content.url));
                    sb.append(".");
                    sb.append(zt5.x(sy2Var.N.content.url, sy2Var.T == 5 ? "mp3" : "ogg"));
                    str2 = sb.toString();
                    file = new File(pg4.B(4), str2);
                }
                str = null;
                file2 = null;
            }
            file2 = file;
            str = str2;
        } else {
            if (sy2Var.U) {
                ntb ntbVar = sy2Var.N;
                if (ntbVar != null) {
                    TLRPC.Document document3 = ntbVar.document;
                    if (document3 instanceof TLRPC.TL_document) {
                        t = pg4.t(null, document3);
                        pg4.I(i);
                        L = pg4.L(sy2Var.N.document);
                    } else {
                        TLRPC.Photo photo = ntbVar.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            TLRPC.PhotoSize y = pg4.y(photo.sizes, nm.b1(false), true, null, false);
                            sy2Var.S = y;
                            t = pg4.t(null, y);
                            pg4.I(i);
                            L = pg4.L(sy2Var.S);
                        } else if (ntbVar.content instanceof a5d) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(Utilities.a(sy2Var.N.content.url));
                            sb2.append(".");
                            z4d z4dVar = sy2Var.N.content;
                            sb2.append(zt5.x(z4dVar.url, pg4.J(z4dVar.mime_type)));
                            t = sb2.toString();
                            L = new File(pg4.B(4), t);
                            if (sy2Var.T == 2) {
                                z4d z4dVar2 = sy2Var.N.thumb;
                                if ((z4dVar2 instanceof a5d) && "video/mp4".equals(z4dVar2.mime_type)) {
                                    t = null;
                                }
                            }
                        } else {
                            if (ntbVar.thumb instanceof a5d) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(Utilities.a(sy2Var.N.thumb.url));
                                sb3.append(".");
                                z4d z4dVar3 = sy2Var.N.thumb;
                                sb3.append(zt5.x(z4dVar3.url, pg4.J(z4dVar3.mime_type)));
                                t = sb3.toString();
                                L = new File(pg4.B(4), t);
                            }
                            L = null;
                            t = null;
                        }
                    }
                    document = sy2Var.P;
                    if (document == null && sy2Var.T == 2 && dc7.N0(document) != null) {
                        file2 = L;
                        str = str2;
                    } else {
                        file2 = L;
                        str = t;
                    }
                } else {
                    TLRPC.Document document4 = sy2Var.P;
                    if (document4 != null) {
                        t = pg4.t(null, document4);
                        pg4.I(i);
                        L = pg4.L(sy2Var.P);
                        document = sy2Var.P;
                        if (document == null) {
                        }
                        file2 = L;
                        str = t;
                    }
                    L = null;
                    t = null;
                    document = sy2Var.P;
                    if (document == null) {
                    }
                    file2 = L;
                    str = t;
                }
            }
            str = null;
            file2 = null;
        }
        nm.h3(new sb1(this, str, file2, !TextUtils.isEmpty(str) && file2.exists(), this.a));
    }
}
