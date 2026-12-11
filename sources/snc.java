// default package

import android.net.Uri;
import java.io.File;
import java.net.URLEncoder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class snc {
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
        StringBuilder m = gp9.m(i, "?account=", "&id=");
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
        m.append(URLEncoder.encode(gf4.C(document), "UTF-8"));
        m.append("&reference=");
        byte[] bArr = document.file_reference;
        if (bArr == null) {
            bArr = new byte[0];
        }
        m.append(Utilities.f(bArr));
        return Uri.parse("tg://" + gf4.s(null, document) + m.toString());
    }

    public static snc d(int i, TLRPC.Document document, TLRPC.Document document2, int i2, boolean z) {
        String str;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo;
        String str2;
        snc sncVar = new snc();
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
        sncVar.a = i;
        sncVar.g = document;
        sncVar.c = document.id;
        sncVar.d = a(i, i2, document);
        if (document2 != null) {
            sncVar.h = document2;
            sncVar.e = document2.id;
            sncVar.f = a(i, i2, document2);
        }
        sncVar.m = str;
        long j = document.size;
        sncVar.k = j;
        if (tL_documentAttributeVideo != null) {
            double d = tL_documentAttributeVideo.duration;
            sncVar.i = tL_documentAttributeVideo.w;
            sncVar.j = tL_documentAttributeVideo.h;
            sncVar.l = j / d;
        }
        return sncVar;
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
            gf4.H(this.a);
            File L = gf4.L(this.g, null, false, z);
            if (sf4.e(L)) {
                this.d = Uri.fromFile(L);
            } else {
                gf4.H(this.a);
                File L2 = gf4.L(this.g, null, true, z);
                if (sf4.e(L2)) {
                    this.d = Uri.fromFile(L2);
                }
            }
        }
        if (c() || this.h == null) {
            return;
        }
        gf4.H(this.a);
        File L3 = gf4.L(this.h, null, false, z);
        if (sf4.e(L3)) {
            this.f = Uri.fromFile(L3);
            return;
        }
        gf4.H(this.a);
        File L4 = gf4.L(this.h, null, true, z);
        if (sf4.e(L4)) {
            this.f = Uri.fromFile(L4);
        }
    }
}
