// default package

import android.net.Uri;
import java.io.File;
import java.net.URLEncoder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class upc {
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
        StringBuilder l = qs9.l(i, "?account=", "&id=");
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
        l.append(URLEncoder.encode(xf4.C(document), "UTF-8"));
        l.append("&reference=");
        byte[] bArr = document.file_reference;
        if (bArr == null) {
            bArr = new byte[0];
        }
        l.append(Utilities.f(bArr));
        return Uri.parse("tg://" + xf4.s(null, document) + l.toString());
    }

    public static upc d(int i, TLRPC.Document document, TLRPC.Document document2, int i2, boolean z) {
        String str;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo;
        String str2;
        upc upcVar = new upc();
        int i3 = 0;
        while (true) {
            str = null;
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
        if (tL_documentAttributeVideo != null && (str2 = tL_documentAttributeVideo.video_codec) != null) {
            str = str2.toLowerCase();
        }
        upcVar.a = i;
        upcVar.g = document;
        upcVar.c = document.id;
        upcVar.d = a(i, i2, document);
        if (document2 != null) {
            upcVar.h = document2;
            upcVar.e = document2.id;
            upcVar.f = a(i, i2, document2);
        }
        upcVar.m = str;
        long j = document.size;
        upcVar.k = j;
        if (tL_documentAttributeVideo != null) {
            double d = tL_documentAttributeVideo.duration;
            upcVar.i = tL_documentAttributeVideo.w;
            upcVar.j = tL_documentAttributeVideo.h;
            upcVar.l = j / d;
        }
        return upcVar;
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
            xf4.H(this.a);
            File L = xf4.L(this.g, null, false, z);
            if (jg4.e(L)) {
                this.d = Uri.fromFile(L);
            } else {
                xf4.H(this.a);
                File L2 = xf4.L(this.g, null, true, z);
                if (jg4.e(L2)) {
                    this.d = Uri.fromFile(L2);
                }
            }
        }
        if (c() || this.h == null) {
            return;
        }
        xf4.H(this.a);
        File L3 = xf4.L(this.h, null, false, z);
        if (jg4.e(L3)) {
            this.f = Uri.fromFile(L3);
            return;
        }
        xf4.H(this.a);
        File L4 = xf4.L(this.h, null, true, z);
        if (jg4.e(L4)) {
            this.f = Uri.fromFile(L4);
        }
    }
}
