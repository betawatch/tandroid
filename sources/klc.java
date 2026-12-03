// default package

import android.net.Uri;
import java.io.File;
import java.net.URLEncoder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class klc {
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
        StringBuilder m = cn9.m(i, "?account=", "&id=");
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
        m.append(URLEncoder.encode(pe4.C(document), "UTF-8"));
        m.append("&reference=");
        byte[] bArr = document.file_reference;
        if (bArr == null) {
            bArr = new byte[0];
        }
        m.append(Utilities.f(bArr));
        return Uri.parse("tg://" + pe4.s(null, document) + m.toString());
    }

    public static klc d(int i, TLRPC.Document document, TLRPC.Document document2, int i2, boolean z) {
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo;
        String str;
        klc klcVar = new klc();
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
        klcVar.a = i;
        klcVar.g = document;
        klcVar.c = document.id;
        klcVar.d = a(i, i2, document);
        if (document2 != null) {
            klcVar.h = document2;
            klcVar.e = document2.id;
            klcVar.f = a(i, i2, document2);
            pe4.H(i);
            File L = pe4.L(document2, null, false, z);
            if (L == null || !L.exists()) {
                pe4.H(i);
                File L2 = pe4.L(document2, null, true, z);
                if (L2 != null && L2.exists()) {
                    klcVar.f = Uri.fromFile(L2);
                }
            } else {
                klcVar.f = Uri.fromFile(L);
            }
        }
        klcVar.m = lowerCase;
        long j = document.size;
        klcVar.k = j;
        if (tL_documentAttributeVideo != null) {
            double d = tL_documentAttributeVideo.duration;
            klcVar.i = tL_documentAttributeVideo.w;
            klcVar.j = tL_documentAttributeVideo.h;
            klcVar.l = j / d;
        }
        pe4.H(i);
        File L3 = pe4.L(document, null, false, z);
        if (L3 != null && L3.exists()) {
            klcVar.d = Uri.fromFile(L3);
            return klcVar;
        }
        pe4.H(i);
        File L4 = pe4.L(document, null, true, z);
        if (L4 != null && L4.exists()) {
            klcVar.d = Uri.fromFile(L4);
        }
        return klcVar;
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
            pe4.H(this.a);
            File L = pe4.L(this.g, null, false, z);
            if (L == null || !L.exists()) {
                pe4.H(this.a);
                File L2 = pe4.L(this.g, null, true, z);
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
        pe4.H(this.a);
        File L3 = pe4.L(this.h, null, false, z);
        if (L3 != null && L3.exists()) {
            this.f = Uri.fromFile(L3);
            return;
        }
        pe4.H(this.a);
        File L4 = pe4.L(this.h, null, true, z);
        if (L4 == null || !L4.exists()) {
            return;
        }
        this.f = Uri.fromFile(L4);
    }
}
