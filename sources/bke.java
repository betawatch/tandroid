// default package

import android.net.Uri;
import java.io.File;
import java.net.URLEncoder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bke {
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
        StringBuilder l = uwb.l(i, "?account=", "&id=");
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
        l.append(URLEncoder.encode(gk4.D(document), "UTF-8"));
        l.append("&reference=");
        byte[] bArr = document.file_reference;
        if (bArr == null) {
            bArr = new byte[0];
        }
        l.append(Utilities.f(bArr));
        return Uri.parse("tg://" + gk4.t(null, document) + l.toString());
    }

    public static bke d(int i, TLRPC.Document document, TLRPC.Document document2, int i2, boolean z) {
        String str;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo;
        String str2;
        bke bkeVar = new bke();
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
        bkeVar.a = i;
        bkeVar.g = document;
        bkeVar.c = document.id;
        bkeVar.d = a(i, i2, document);
        if (document2 != null) {
            bkeVar.h = document2;
            bkeVar.e = document2.id;
            bkeVar.f = a(i, i2, document2);
        }
        bkeVar.m = str;
        long j = document.size;
        bkeVar.k = j;
        if (tL_documentAttributeVideo != null) {
            double d = tL_documentAttributeVideo.duration;
            bkeVar.i = tL_documentAttributeVideo.w;
            bkeVar.j = tL_documentAttributeVideo.h;
            bkeVar.l = j / d;
        }
        return bkeVar;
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
            gk4.I(this.a);
            File M = gk4.M(this.g, null, false, z);
            if (tk4.e(M)) {
                this.d = Uri.fromFile(M);
            } else {
                gk4.I(this.a);
                File M2 = gk4.M(this.g, null, true, z);
                if (tk4.e(M2)) {
                    this.d = Uri.fromFile(M2);
                }
            }
        }
        if (c() || this.h == null) {
            return;
        }
        gk4.I(this.a);
        File M3 = gk4.M(this.h, null, false, z);
        if (tk4.e(M3)) {
            this.f = Uri.fromFile(M3);
            return;
        }
        gk4.I(this.a);
        File M4 = gk4.M(this.h, null, true, z);
        if (tk4.e(M4)) {
            this.f = Uri.fromFile(M4);
        }
    }
}
