// default package

import android.net.Uri;
import java.io.File;
import java.net.URLEncoder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class anc {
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
        StringBuilder l = io9.l(i, "?account=", "&id=");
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
        l.append(URLEncoder.encode(ze4.C(document), "UTF-8"));
        l.append("&reference=");
        byte[] bArr = document.file_reference;
        if (bArr == null) {
            bArr = new byte[0];
        }
        l.append(Utilities.f(bArr));
        return Uri.parse("tg://" + ze4.s(null, document) + l.toString());
    }

    public static anc d(int i, TLRPC.Document document, TLRPC.Document document2, int i2, boolean z) {
        String str;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo;
        String str2;
        anc ancVar = new anc();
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
        ancVar.a = i;
        ancVar.g = document;
        ancVar.c = document.id;
        ancVar.d = a(i, i2, document);
        if (document2 != null) {
            ancVar.h = document2;
            ancVar.e = document2.id;
            ancVar.f = a(i, i2, document2);
        }
        ancVar.m = str;
        long j = document.size;
        ancVar.k = j;
        if (tL_documentAttributeVideo != null) {
            double d = tL_documentAttributeVideo.duration;
            ancVar.i = tL_documentAttributeVideo.w;
            ancVar.j = tL_documentAttributeVideo.h;
            ancVar.l = j / d;
        }
        return ancVar;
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
            ze4.H(this.a);
            File L = ze4.L(this.g, null, false, z);
            if (lf4.e(L)) {
                this.d = Uri.fromFile(L);
            } else {
                ze4.H(this.a);
                File L2 = ze4.L(this.g, null, true, z);
                if (lf4.e(L2)) {
                    this.d = Uri.fromFile(L2);
                }
            }
        }
        if (c() || this.h == null) {
            return;
        }
        ze4.H(this.a);
        File L3 = ze4.L(this.h, null, false, z);
        if (lf4.e(L3)) {
            this.f = Uri.fromFile(L3);
            return;
        }
        ze4.H(this.a);
        File L4 = ze4.L(this.h, null, true, z);
        if (lf4.e(L4)) {
            this.f = Uri.fromFile(L4);
        }
    }
}
