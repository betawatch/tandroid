// default package

import android.net.Uri;
import java.io.File;
import java.net.URLEncoder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class llc {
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
        StringBuilder m = dn9.m(i, "?account=", "&id=");
        m.append(document.id);
        m.append("&hash=");
        m.append(document.access_hash);
        m.append("&dc=");
        m.append(document.dc_id);
        m.append("&size=");
        m.append(document.size);
        m.append("&mime=");
        m.append(URLEncoder.encode(document.mime_type, "UTF-8"));
        m.append("&rid=");
        m.append(i2);
        m.append("&name=");
        m.append(URLEncoder.encode(qe4.C(document), "UTF-8"));
        m.append("&reference=");
        byte[] bArr = document.file_reference;
        if (bArr == null) {
            bArr = new byte[0];
        }
        m.append(Utilities.f(bArr));
        return Uri.parse("tg://" + qe4.s(null, document) + m.toString());
    }

    public static llc d(int i, TLRPC.Document document, TLRPC.Document document2, int i2, boolean z) {
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo;
        String str;
        llc llcVar = new llc();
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
        llcVar.a = i;
        llcVar.g = document;
        llcVar.c = document.id;
        llcVar.d = a(i, i2, document);
        if (document2 != null) {
            llcVar.h = document2;
            llcVar.e = document2.id;
            llcVar.f = a(i, i2, document2);
            qe4.H(i);
            File L = qe4.L(document2, null, false, z);
            if (L == null || !L.exists()) {
                qe4.H(i);
                File L2 = qe4.L(document2, null, true, z);
                if (L2 != null && L2.exists()) {
                    llcVar.f = Uri.fromFile(L2);
                }
            } else {
                llcVar.f = Uri.fromFile(L);
            }
        }
        llcVar.m = lowerCase;
        long j = document.size;
        llcVar.k = j;
        if (tL_documentAttributeVideo != null) {
            double d = tL_documentAttributeVideo.duration;
            llcVar.i = tL_documentAttributeVideo.w;
            llcVar.j = tL_documentAttributeVideo.h;
            llcVar.l = j / d;
        }
        qe4.H(i);
        File L3 = qe4.L(document, null, false, z);
        if (L3 != null && L3.exists()) {
            llcVar.d = Uri.fromFile(L3);
            return llcVar;
        }
        qe4.H(i);
        File L4 = qe4.L(document, null, true, z);
        if (L4 != null && L4.exists()) {
            llcVar.d = Uri.fromFile(L4);
        }
        return llcVar;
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
            qe4.H(this.a);
            File L = qe4.L(this.g, null, false, z);
            if (L == null || !L.exists()) {
                qe4.H(this.a);
                File L2 = qe4.L(this.g, null, true, z);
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
        qe4.H(this.a);
        File L3 = qe4.L(this.h, null, false, z);
        if (L3 != null && L3.exists()) {
            this.f = Uri.fromFile(L3);
            return;
        }
        qe4.H(this.a);
        File L4 = qe4.L(this.h, null, true, z);
        if (L4 == null || !L4.exists()) {
            return;
        }
        this.f = Uri.fromFile(L4);
    }
}
