// default package

import android.net.Uri;
import java.io.File;
import java.net.URLEncoder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class lic {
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
        StringBuilder m = mk9.m(i, "?account=", "&id=");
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
        m.append(URLEncoder.encode(ad4.B(document), "UTF-8"));
        m.append("&reference=");
        byte[] bArr = document.file_reference;
        if (bArr == null) {
            bArr = new byte[0];
        }
        m.append(Utilities.f(bArr));
        return Uri.parse("tg://" + ad4.r(null, document) + m.toString());
    }

    public static lic d(int i, TLRPC.Document document, TLRPC.Document document2, int i2, boolean z) {
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo;
        String str;
        lic licVar = new lic();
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
        licVar.a = i;
        licVar.g = document;
        licVar.c = document.id;
        licVar.d = a(i, i2, document);
        if (document2 != null) {
            licVar.h = document2;
            licVar.e = document2.id;
            licVar.f = a(i, i2, document2);
            ad4.G(i);
            File J = ad4.J(document2, null, false, z);
            if (J == null || !J.exists()) {
                ad4.G(i);
                File J2 = ad4.J(document2, null, true, z);
                if (J2 != null && J2.exists()) {
                    licVar.f = Uri.fromFile(J2);
                }
            } else {
                licVar.f = Uri.fromFile(J);
            }
        }
        licVar.m = lowerCase;
        long j = document.size;
        licVar.k = j;
        if (tL_documentAttributeVideo != null) {
            double d = tL_documentAttributeVideo.duration;
            licVar.i = tL_documentAttributeVideo.w;
            licVar.j = tL_documentAttributeVideo.h;
            licVar.l = j / d;
        }
        ad4.G(i);
        File J3 = ad4.J(document, null, false, z);
        if (J3 != null && J3.exists()) {
            licVar.d = Uri.fromFile(J3);
            return licVar;
        }
        ad4.G(i);
        File J4 = ad4.J(document, null, true, z);
        if (J4 != null && J4.exists()) {
            licVar.d = Uri.fromFile(J4);
        }
        return licVar;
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
            ad4.G(this.a);
            File J = ad4.J(this.g, null, false, z);
            if (J == null || !J.exists()) {
                ad4.G(this.a);
                File J2 = ad4.J(this.g, null, true, z);
                if (J2 != null && J2.exists()) {
                    this.d = Uri.fromFile(J2);
                }
            } else {
                this.d = Uri.fromFile(J);
            }
        }
        if (c() || this.h == null) {
            return;
        }
        ad4.G(this.a);
        File J3 = ad4.J(this.h, null, false, z);
        if (J3 != null && J3.exists()) {
            this.f = Uri.fromFile(J3);
            return;
        }
        ad4.G(this.a);
        File J4 = ad4.J(this.h, null, true, z);
        if (J4 == null || !J4.exists()) {
            return;
        }
        this.f = Uri.fromFile(J4);
    }
}
