// default package

import android.net.Uri;
import java.io.File;
import java.net.URLEncoder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class bcf {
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
        StringBuilder m = emb.m(i, "?account=", "&id=");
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
        m.append(URLEncoder.encode(og4.D(document), "UTF-8"));
        m.append("&reference=");
        byte[] bArr = document.file_reference;
        if (bArr == null) {
            bArr = new byte[0];
        }
        m.append(Utilities.f(bArr));
        return Uri.parse("tg://" + og4.t(null, document) + m.toString());
    }

    public static bcf d(int i, TLRPC.Document document, TLRPC.Document document2, int i2, boolean z) {
        String str;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo;
        String str2;
        bcf bcfVar = new bcf();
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
        bcfVar.a = i;
        bcfVar.g = document;
        bcfVar.c = document.id;
        bcfVar.d = a(i, i2, document);
        if (document2 != null) {
            bcfVar.h = document2;
            bcfVar.e = document2.id;
            bcfVar.f = a(i, i2, document2);
        }
        bcfVar.m = str;
        long j = document.size;
        bcfVar.k = j;
        if (tL_documentAttributeVideo != null) {
            double d = tL_documentAttributeVideo.duration;
            bcfVar.i = tL_documentAttributeVideo.w;
            bcfVar.j = tL_documentAttributeVideo.h;
            bcfVar.l = j / d;
        }
        return bcfVar;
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
            og4.I(this.a);
            File M = og4.M(this.g, null, false, z);
            if (bh4.e(M)) {
                this.d = Uri.fromFile(M);
            } else {
                og4.I(this.a);
                File M2 = og4.M(this.g, null, true, z);
                if (bh4.e(M2)) {
                    this.d = Uri.fromFile(M2);
                }
            }
        }
        if (c() || this.h == null) {
            return;
        }
        og4.I(this.a);
        File M3 = og4.M(this.h, null, false, z);
        if (bh4.e(M3)) {
            this.f = Uri.fromFile(M3);
            return;
        }
        og4.I(this.a);
        File M4 = og4.M(this.h, null, true, z);
        if (bh4.e(M4)) {
            this.f = Uri.fromFile(M4);
        }
    }
}
