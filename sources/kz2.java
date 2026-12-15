// default package

import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class kz2 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ mz2 b;

    public kz2(mz2 mz2Var, boolean z) {
        this.b = mz2Var;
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
        mz2 mz2Var = this.b;
        int i = mz2Var.d;
        byte b = mz2Var.Q;
        String str2 = null;
        if (b == 5 || b == 3) {
            TLRPC.Document document2 = mz2Var.M;
            if (document2 != null) {
                str2 = uf4.s(null, document2);
                uf4.H(i);
                file = uf4.K(mz2Var.M);
            } else {
                if (mz2Var.K.content instanceof TLRPC.TL_webDocument) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Utilities.a(mz2Var.K.content.url));
                    sb.append(".");
                    sb.append(pt5.x(mz2Var.K.content.url, mz2Var.Q == 5 ? "mp3" : "ogg"));
                    str2 = sb.toString();
                    file = new File(uf4.A(4), str2);
                }
                str = null;
                file2 = null;
            }
            file2 = file;
            str = str2;
        } else {
            if (mz2Var.R) {
                TLRPC.BotInlineResult botInlineResult = mz2Var.K;
                if (botInlineResult != null) {
                    TLRPC.Document document3 = botInlineResult.document;
                    if (document3 instanceof TLRPC.TL_document) {
                        s = uf4.s(null, document3);
                        uf4.H(i);
                        K = uf4.K(mz2Var.K.document);
                    } else {
                        TLRPC.Photo photo = botInlineResult.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            TLRPC.PhotoSize x = uf4.x(photo.sizes, bm.a1(false), true, null, false);
                            mz2Var.P = x;
                            s = uf4.s(null, x);
                            uf4.H(i);
                            K = uf4.K(mz2Var.P);
                        } else if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(Utilities.a(mz2Var.K.content.url));
                            sb2.append(".");
                            TLRPC.WebDocument webDocument = mz2Var.K.content;
                            sb2.append(pt5.x(webDocument.url, uf4.I(webDocument.mime_type)));
                            s = sb2.toString();
                            K = new File(uf4.A(4), s);
                            if (mz2Var.Q == 2) {
                                TLRPC.WebDocument webDocument2 = mz2Var.K.thumb;
                                if ((webDocument2 instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument2.mime_type)) {
                                    s = null;
                                }
                            }
                        } else {
                            if (botInlineResult.thumb instanceof TLRPC.TL_webDocument) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(Utilities.a(mz2Var.K.thumb.url));
                                sb3.append(".");
                                TLRPC.WebDocument webDocument3 = mz2Var.K.thumb;
                                sb3.append(pt5.x(webDocument3.url, uf4.I(webDocument3.mime_type)));
                                s = sb3.toString();
                                K = new File(uf4.A(4), s);
                            }
                            K = null;
                            s = null;
                        }
                    }
                    document = mz2Var.M;
                    if (document == null && mz2Var.Q == 2 && xa7.K0(document) != null) {
                        file2 = K;
                        str = str2;
                    } else {
                        file2 = K;
                        str = s;
                    }
                } else {
                    TLRPC.Document document4 = mz2Var.M;
                    if (document4 != null) {
                        s = uf4.s(null, document4);
                        uf4.H(i);
                        K = uf4.K(mz2Var.M);
                        document = mz2Var.M;
                        if (document == null) {
                        }
                        file2 = K;
                        str = s;
                    }
                    K = null;
                    s = null;
                    document = mz2Var.M;
                    if (document == null) {
                    }
                    file2 = K;
                    str = s;
                }
            }
            str = null;
            file2 = null;
        }
        bm.f3(new pb1(this, str, file2, !TextUtils.isEmpty(str) && file2.exists(), this.a));
    }
}
