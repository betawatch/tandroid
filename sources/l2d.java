// default package

import android.net.Uri;
import java.io.File;
import java.net.URLEncoder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class l2d {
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
        StringBuilder k = xyb.k(i, "?account=", "&id=");
        k.append(document.id);
        k.append("&hash=");
        k.append(document.access_hash);
        k.append("&dc=");
        k.append(document.dc_id);
        k.append("&size=");
        k.append(document.size);
        k.append("&mime=");
        k.append(URLEncoder.encode(document.mime_type, "UTF-8"));
        k.append("&rid=");
        k.append(i2);
        k.append("&name=");
        k.append(URLEncoder.encode(ok4.D(document), "UTF-8"));
        k.append("&reference=");
        byte[] bArr = document.file_reference;
        if (bArr == null) {
            bArr = new byte[0];
        }
        k.append(Utilities.f(bArr));
        return Uri.parse("tg://" + ok4.t(null, document) + k.toString());
    }

    public static l2d d(int i, TLRPC.Document document, TLRPC.Document document2, int i2, boolean z) {
        String str;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo;
        String str2;
        l2d l2dVar = new l2d();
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
        l2dVar.a = i;
        l2dVar.g = document;
        l2dVar.c = document.id;
        l2dVar.d = a(i, i2, document);
        if (document2 != null) {
            l2dVar.h = document2;
            l2dVar.e = document2.id;
            l2dVar.f = a(i, i2, document2);
        }
        l2dVar.m = str;
        long j = document.size;
        l2dVar.k = j;
        if (tL_documentAttributeVideo != null) {
            double d = tL_documentAttributeVideo.duration;
            l2dVar.i = tL_documentAttributeVideo.w;
            l2dVar.j = tL_documentAttributeVideo.h;
            l2dVar.l = j / d;
        }
        return l2dVar;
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
            ok4.I(this.a);
            File M = ok4.M(this.g, null, false, z);
            if (bl4.e(M)) {
                this.d = Uri.fromFile(M);
            } else {
                ok4.I(this.a);
                File M2 = ok4.M(this.g, null, true, z);
                if (bl4.e(M2)) {
                    this.d = Uri.fromFile(M2);
                }
            }
        }
        if (c() || this.h == null) {
            return;
        }
        ok4.I(this.a);
        File M3 = ok4.M(this.h, null, false, z);
        if (bl4.e(M3)) {
            this.f = Uri.fromFile(M3);
            return;
        }
        ok4.I(this.a);
        File M4 = ok4.M(this.h, null, true, z);
        if (bl4.e(M4)) {
            this.f = Uri.fromFile(M4);
        }
    }
}
