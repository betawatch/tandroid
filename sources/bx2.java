// default package

import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bx2 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ dx2 b;

    public bx2(dx2 dx2Var, boolean z) {
        this.b = dx2Var;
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
        dx2 dx2Var = this.b;
        int i = dx2Var.d;
        byte b = dx2Var.T;
        String str2 = null;
        if (b == 5 || b == 3) {
            TLRPC.Document document2 = dx2Var.P;
            if (document2 != null) {
                str2 = le4.t(null, document2);
                le4.I(i);
                file = le4.L(dx2Var.P);
            } else {
                if (dx2Var.N.content instanceof pcd) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Utilities.a(dx2Var.N.content.url));
                    sb.append(".");
                    sb.append(sq5.x(dx2Var.N.content.url, dx2Var.T == 5 ? "mp3" : "ogg"));
                    str2 = sb.toString();
                    file = new File(le4.B(4), str2);
                }
                str = null;
                file2 = null;
            }
            file2 = file;
            str = str2;
        } else {
            if (dx2Var.U) {
                pmb pmbVar = dx2Var.N;
                if (pmbVar != null) {
                    TLRPC.Document document3 = pmbVar.document;
                    if (document3 instanceof TLRPC.TL_document) {
                        t = le4.t(null, document3);
                        le4.I(i);
                        L = le4.L(dx2Var.N.document);
                    } else {
                        TLRPC.Photo photo = pmbVar.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            TLRPC.PhotoSize y = le4.y(photo.sizes, pm.b1(false), true, null, false);
                            dx2Var.S = y;
                            t = le4.t(null, y);
                            le4.I(i);
                            L = le4.L(dx2Var.S);
                        } else if (pmbVar.content instanceof pcd) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(Utilities.a(dx2Var.N.content.url));
                            sb2.append(".");
                            ocd ocdVar = dx2Var.N.content;
                            sb2.append(sq5.x(ocdVar.url, le4.J(ocdVar.mime_type)));
                            t = sb2.toString();
                            L = new File(le4.B(4), t);
                            if (dx2Var.T == 2) {
                                ocd ocdVar2 = dx2Var.N.thumb;
                                if ((ocdVar2 instanceof pcd) && "video/mp4".equals(ocdVar2.mime_type)) {
                                    t = null;
                                }
                            }
                        } else {
                            if (pmbVar.thumb instanceof pcd) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(Utilities.a(dx2Var.N.thumb.url));
                                sb3.append(".");
                                ocd ocdVar3 = dx2Var.N.thumb;
                                sb3.append(sq5.x(ocdVar3.url, le4.J(ocdVar3.mime_type)));
                                t = sb3.toString();
                                L = new File(le4.B(4), t);
                            }
                            L = null;
                            t = null;
                        }
                    }
                    document = dx2Var.P;
                    if (document == null && dx2Var.T == 2 && z77.N0(document) != null) {
                        file2 = L;
                        str = str2;
                    } else {
                        file2 = L;
                        str = t;
                    }
                } else {
                    TLRPC.Document document4 = dx2Var.P;
                    if (document4 != null) {
                        t = le4.t(null, document4);
                        le4.I(i);
                        L = le4.L(dx2Var.P);
                        document = dx2Var.P;
                        if (document == null) {
                        }
                        file2 = L;
                        str = t;
                    }
                    L = null;
                    t = null;
                    document = dx2Var.P;
                    if (document == null) {
                    }
                    file2 = L;
                    str = t;
                }
            }
            str = null;
            file2 = null;
        }
        pm.h3(new db1(this, str, file2, !TextUtils.isEmpty(str) && file2.exists(), this.a));
    }
}
