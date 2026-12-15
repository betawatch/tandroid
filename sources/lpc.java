// default package

import android.net.Uri;
import java.io.File;
import java.net.URLEncoder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class lpc {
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
        StringBuilder l = ms9.l(i, "?account=", "&id=");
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
        l.append(URLEncoder.encode(uf4.C(document), "UTF-8"));
        l.append("&reference=");
        byte[] bArr = document.file_reference;
        if (bArr == null) {
            bArr = new byte[0];
        }
        l.append(Utilities.f(bArr));
        return Uri.parse("tg://" + uf4.s(null, document) + l.toString());
    }

    public static lpc d(int i, TLRPC.Document document, TLRPC.Document document2, int i2, boolean z) {
        String str;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo;
        String str2;
        lpc lpcVar = new lpc();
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
        lpcVar.a = i;
        lpcVar.g = document;
        lpcVar.c = document.id;
        lpcVar.d = a(i, i2, document);
        if (document2 != null) {
            lpcVar.h = document2;
            lpcVar.e = document2.id;
            lpcVar.f = a(i, i2, document2);
        }
        lpcVar.m = str;
        long j = document.size;
        lpcVar.k = j;
        if (tL_documentAttributeVideo != null) {
            double d = tL_documentAttributeVideo.duration;
            lpcVar.i = tL_documentAttributeVideo.w;
            lpcVar.j = tL_documentAttributeVideo.h;
            lpcVar.l = j / d;
        }
        return lpcVar;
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
            uf4.H(this.a);
            File L = uf4.L(this.g, null, false, z);
            if (gg4.e(L)) {
                this.d = Uri.fromFile(L);
            } else {
                uf4.H(this.a);
                File L2 = uf4.L(this.g, null, true, z);
                if (gg4.e(L2)) {
                    this.d = Uri.fromFile(L2);
                }
            }
        }
        if (c() || this.h == null) {
            return;
        }
        uf4.H(this.a);
        File L3 = uf4.L(this.h, null, false, z);
        if (gg4.e(L3)) {
            this.f = Uri.fromFile(L3);
            return;
        }
        uf4.H(this.a);
        File L4 = uf4.L(this.h, null, true, z);
        if (gg4.e(L4)) {
            this.f = Uri.fromFile(L4);
        }
    }
}
