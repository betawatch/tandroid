// default package

import android.net.Uri;
import java.io.File;
import java.net.URLEncoder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class qkc {
    public int a;
    public boolean b;
    public long c;
    public Uri d;
    public long e;
    public Uri f;
    public TLRPC.Document g;
    public TLRPC.Document h;
    public int i;
    public int j;
    public long k;
    public double l;
    public String m;

    public static Uri a(int i, int i2, TLRPC.Document document) {
        StringBuilder l = nm9.l(i, "?account=", "&id=");
        l.append(document.id);
        l.append("&hash=");
        l.append(document.access_hash);
        l.append("&dc=");
        l.append(document.dc_id);
        l.append("&size=");
        l.append(document.size);
        l.append("&mime=");
        l.append(URLEncoder.encode(document.mime_type, "UTF-8"));
        l.append("&rid=");
        l.append(i2);
        l.append("&name=");
        l.append(URLEncoder.encode(ud4.C(document), "UTF-8"));
        l.append("&reference=");
        byte[] bArr = document.file_reference;
        if (bArr == null) {
            bArr = new byte[0];
        }
        l.append(Utilities.f(bArr));
        return Uri.parse("tg://" + ud4.s(null, document) + l.toString());
    }

    public static qkc d(int i, TLRPC.Document document, TLRPC.Document document2, int i2, boolean z) {
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo;
        String str;
        qkc qkcVar = new qkc();
        int i3 = 0;
        while (true) {
            if (i3 >= document.attributes.size()) {
                tL_documentAttributeVideo = null;
                break;
            }
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i3);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) documentAttribute;
                break;
            }
            i3++;
        }
        String lowerCase = (tL_documentAttributeVideo == null || (str = tL_documentAttributeVideo.video_codec) == null) ? null : str.toLowerCase();
        qkcVar.a = i;
        qkcVar.g = document;
        qkcVar.c = document.id;
        qkcVar.d = a(i, i2, document);
        if (document2 != null) {
            qkcVar.h = document2;
            qkcVar.e = document2.id;
            qkcVar.f = a(i, i2, document2);
            ud4.H(i);
            File L = ud4.L(document2, null, false, z);
            if (L == null || !L.exists()) {
                ud4.H(i);
                File L2 = ud4.L(document2, null, true, z);
                if (L2 != null && L2.exists()) {
                    qkcVar.f = Uri.fromFile(L2);
                }
            } else {
                qkcVar.f = Uri.fromFile(L);
            }
        }
        qkcVar.m = lowerCase;
        long j = document.size;
        qkcVar.k = j;
        if (tL_documentAttributeVideo != null) {
            double d = tL_documentAttributeVideo.duration;
            qkcVar.i = tL_documentAttributeVideo.w;
            qkcVar.j = tL_documentAttributeVideo.h;
            qkcVar.l = j / d;
        }
        ud4.H(i);
        File L3 = ud4.L(document, null, false, z);
        if (L3 != null && L3.exists()) {
            qkcVar.d = Uri.fromFile(L3);
            return qkcVar;
        }
        ud4.H(i);
        File L4 = ud4.L(document, null, true, z);
        if (L4 != null && L4.exists()) {
            qkcVar.d = Uri.fromFile(L4);
        }
        return qkcVar;
    }

    public final boolean b() {
        Uri uri = this.d;
        return uri != null && "file".equalsIgnoreCase(uri.getScheme());
    }

    public final boolean c() {
        Uri uri = this.f;
        return uri != null && "file".equalsIgnoreCase(uri.getScheme());
    }

    public final void e(boolean z) {
        if (!b() && this.g != null) {
            ud4.H(this.a);
            File L = ud4.L(this.g, null, false, z);
            if (L == null || !L.exists()) {
                ud4.H(this.a);
                File L2 = ud4.L(this.g, null, true, z);
                if (L2 != null && L2.exists()) {
                    this.d = Uri.fromFile(L2);
                }
            } else {
                this.d = Uri.fromFile(L);
            }
        }
        if (c() || this.h == null) {
            return;
        }
        ud4.H(this.a);
        File L3 = ud4.L(this.h, null, false, z);
        if (L3 != null && L3.exists()) {
            this.f = Uri.fromFile(L3);
            return;
        }
        ud4.H(this.a);
        File L4 = ud4.L(this.h, null, true, z);
        if (L4 == null || !L4.exists()) {
            return;
        }
        this.f = Uri.fromFile(L4);
    }
}
