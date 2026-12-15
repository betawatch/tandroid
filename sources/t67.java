// default package

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class t67 {
    public static final zu5 f;
    public static final kl1 g;
    public static final HashMap h;
    public static final t67 i;
    public static final v64 j;
    public final String a;
    public final String b;
    public final zu5 c;
    public String d;
    public int e;

    static {
        zu5 zu5Var;
        String c = p2e.c(StandardCharsets.UTF_8.name());
        s7e.a("charset", c);
        wr2 b = wr2.b();
        ru5 ru5Var = (ru5) b.get("charset");
        if (ru5Var == null) {
            wu5 wu5Var = yu5.b;
            s7e.b(4, "expectedSize");
            ru5Var = new vu5(4);
            b.put("charset", ru5Var);
        }
        ru5Var.a(c);
        Collection entrySet = b.entrySet();
        if (((AbstractCollection) entrySet).isEmpty()) {
            zu5Var = v54.h;
        } else {
            tr2 tr2Var = (tr2) entrySet;
            kq kqVar = new kq(tr2Var.b.size());
            Iterator it = tr2Var.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                ii9 f2 = ((vu5) entry.getValue()).f();
                kqVar.w(key, f2);
                i2 += f2.d;
            }
            zu5Var = new zu5(kqVar.e(true), i2);
        }
        f = zu5Var;
        ll1 ll1Var = ll1.d;
        ll1 ll1Var2 = ll1.e;
        ll1Var2.getClass();
        ql1 ql1Var = new ql1(ll1Var2);
        ll1Var.getClass();
        g = new kl1(new kl1(new kl1(ll1Var, ql1Var), new ol1(' ', (byte) 1)), rl1.a("()<>@,;:\\\"/[]?=").c());
        rl1.a("\"\\\r").c().getClass();
        rl1.a(" \t\r\n");
        h = new HashMap();
        a("*", "*");
        a("text", "*");
        a("image", "*");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "*");
        a(MediaStreamTrack.VIDEO_TRACK_KIND, "*");
        a("application", "*");
        a("font", "*");
        b("text", "cache-manifest");
        b("text", "css");
        b("text", "csv");
        b("text", "html");
        b("text", "calendar");
        b("text", "markdown");
        b("text", "plain");
        b("text", "javascript");
        b("text", "tab-separated-values");
        b("text", "vcard");
        b("text", "vnd.wap.wml");
        b("text", "xml");
        b("text", "vtt");
        a("image", "bmp");
        a("image", "x-canon-crw");
        a("image", "gif");
        a("image", "vnd.microsoft.icon");
        a("image", "jpeg");
        a("image", "png");
        a("image", "vnd.adobe.photoshop");
        b("image", "svg+xml");
        a("image", "tiff");
        a("image", "webp");
        a("image", "heif");
        a("image", "jp2");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "mp4");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "mpeg");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "ogg");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "webm");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "l16");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "l24");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "basic");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "aac");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "vorbis");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "x-ms-wma");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "x-ms-wax");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "vnd.rn-realaudio");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "vnd.wave");
        a(MediaStreamTrack.VIDEO_TRACK_KIND, "mp4");
        a(MediaStreamTrack.VIDEO_TRACK_KIND, "mpeg");
        a(MediaStreamTrack.VIDEO_TRACK_KIND, "ogg");
        a(MediaStreamTrack.VIDEO_TRACK_KIND, "quicktime");
        a(MediaStreamTrack.VIDEO_TRACK_KIND, "webm");
        a(MediaStreamTrack.VIDEO_TRACK_KIND, "x-ms-wmv");
        a(MediaStreamTrack.VIDEO_TRACK_KIND, "x-flv");
        a(MediaStreamTrack.VIDEO_TRACK_KIND, "3gpp");
        a(MediaStreamTrack.VIDEO_TRACK_KIND, "3gpp2");
        b("application", "xml");
        b("application", "atom+xml");
        a("application", "x-bzip2");
        b("application", "dart");
        a("application", "vnd.apple.pkpass");
        a("application", "vnd.ms-fontobject");
        a("application", "epub+zip");
        a("application", "x-www-form-urlencoded");
        a("application", "pkcs12");
        a("application", "binary");
        a("application", "geo+json");
        a("application", "x-gzip");
        a("application", "hal+json");
        b("application", "javascript");
        a("application", "jose");
        a("application", "jose+json");
        i = b("application", "json");
        a("application", "jwt");
        b("application", "manifest+json");
        a("application", "vnd.google-earth.kml+xml");
        a("application", "vnd.google-earth.kmz");
        a("application", "mbox");
        a("application", "x-apple-aspen-config");
        a("application", "vnd.ms-excel");
        a("application", "vnd.ms-outlook");
        a("application", "vnd.ms-powerpoint");
        a("application", "msword");
        a("application", "dash+xml");
        a("application", "wasm");
        a("application", "x-nacl");
        a("application", "x-pnacl");
        a("application", "octet-stream");
        a("application", "ogg");
        a("application", "vnd.openxmlformats-officedocument.wordprocessingml.document");
        a("application", "vnd.openxmlformats-officedocument.presentationml.presentation");
        a("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        a("application", "vnd.oasis.opendocument.graphics");
        a("application", "vnd.oasis.opendocument.presentation");
        a("application", "vnd.oasis.opendocument.spreadsheet");
        a("application", "vnd.oasis.opendocument.text");
        b("application", "opensearchdescription+xml");
        a("application", "pdf");
        a("application", "postscript");
        a("application", "protobuf");
        b("application", "rdf+xml");
        b("application", "rtf");
        a("application", "font-sfnt");
        a("application", "x-shockwave-flash");
        a("application", "vnd.sketchup.skp");
        b("application", "soap+xml");
        a("application", "x-tar");
        a("application", "font-woff");
        a("application", "font-woff2");
        b("application", "xhtml+xml");
        b("application", "xrd+xml");
        a("application", "zip");
        a("font", "collection");
        a("font", "otf");
        a("font", "sfnt");
        a("font", "ttf");
        a("font", "woff");
        a("font", "woff2");
        j = new v64(new a36("; "));
    }

    public t67(String str, String str2, zu5 zu5Var) {
        this.a = str;
        this.b = str2;
        this.c = zu5Var;
    }

    public static void a(String str, String str2) {
        t67 t67Var = new t67(str, str2, v54.h);
        h.put(t67Var, t67Var);
    }

    public static t67 b(String str, String str2) {
        t67 t67Var = new t67(str, str2, f);
        h.put(t67Var, t67Var);
        StandardCharsets.UTF_8.getClass();
        return t67Var;
    }

    public final lr6 c() {
        return new lr6(this.c.a(), new wl4((Object) new y41((byte) 13), (byte) 16));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t67)) {
            return false;
        }
        t67 t67Var = (t67) obj;
        return this.a.equals(t67Var.a) && this.b.equals(t67Var.b) && c().equals(t67Var.c());
    }

    public final int hashCode() {
        int i2 = this.e;
        if (i2 != 0) {
            return i2;
        }
        int hashCode = Arrays.hashCode(new Object[]{this.a, this.b, c()});
        this.e = hashCode;
        return hashCode;
    }

    public final String toString() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('/');
        sb.append(this.b);
        zu5 zu5Var = this.c;
        if (zu5Var.f != 0) {
            sb.append("; ");
            Collection g2 = new sp7(zu5Var, new wl4((Object) new y41((byte) 12), (byte) 16)).g();
            v64 v64Var = j;
            v64Var.getClass();
            try {
                v64Var.i0(sb, g2.iterator());
            } catch (IOException e) {
                i57.a(e);
                return null;
            }
        }
        String sb2 = sb.toString();
        this.d = sb2;
        return sb2;
    }
}
