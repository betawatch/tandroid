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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dd7 {
    public static final s06 f;
    public static final xm1 g;
    public static final HashMap h;
    public static final dd7 i;
    public static final jc5 j;
    public final String a;
    public final String b;
    public final s06 c;
    public String d;
    public int e;

    static {
        s06 s06Var;
        String c = jyf.c(StandardCharsets.UTF_8.name());
        jc5 jc5Var = new jc5((byte) 3);
        l4g.a("charset", c);
        vt2 vt2Var = (vt2) jc5Var.b;
        if (vt2Var == null) {
            vt2Var = vt2.b();
            jc5Var.b = vt2Var;
        }
        l06 l06Var = (l06) vt2Var.get("charset");
        byte b = 4;
        if (l06Var == null) {
            uv4 uv4Var = r06.b;
            l4g.b(4, "expectedSize");
            l06Var = new p06(4);
            vt2 vt2Var2 = (vt2) jc5Var.b;
            if (vt2Var2 == null) {
                vt2Var2 = vt2.b();
                jc5Var.b = vt2Var2;
            }
            vt2Var2.put("charset", l06Var);
        }
        l06Var.a(c);
        vt2 vt2Var3 = (vt2) jc5Var.b;
        if (vt2Var3 == null) {
            s06Var = p94.h;
        } else {
            Collection entrySet = vt2Var3.entrySet();
            if (((AbstractCollection) entrySet).isEmpty()) {
                s06Var = p94.h;
            } else {
                st2 st2Var = (st2) entrySet;
                jr jrVar = new jr(st2Var.b.size());
                Iterator it = st2Var.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    up9 g2 = ((p06) entry.getValue()).g();
                    jrVar.x(key, g2);
                    i2 += g2.d;
                }
                s06Var = new s06(jrVar.e(true), i2);
            }
        }
        f = s06Var;
        ym1 ym1Var = ym1.d;
        ym1 ym1Var2 = ym1.e;
        ym1Var2.getClass();
        dn1 dn1Var = new dn1(ym1Var2);
        ym1Var.getClass();
        g = new xm1(new xm1(new xm1(ym1Var, dn1Var), new bn1(' ', (byte) 1)), en1.a("()<>@,;:\\\"/[]?=").c());
        en1.a("\"\\\r").c().getClass();
        en1.a(" \t\r\n");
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
        j = new jc5(new cw3("; ", (byte) 1), b);
    }

    public dd7(String str, String str2, s06 s06Var) {
        this.a = str;
        this.b = str2;
        this.c = s06Var;
    }

    public static void a(String str, String str2) {
        dd7 dd7Var = new dd7(str, str2, p94.h);
        h.put(dd7Var, dd7Var);
    }

    public static dd7 b(String str, String str2) {
        dd7 dd7Var = new dd7(str, str2, f);
        h.put(dd7Var, dd7Var);
        StandardCharsets.UTF_8.getClass();
        return dd7Var;
    }

    public final xx6 c() {
        return new xx6(this.c.a(), new yo4((Object) new i61((byte) 13), (byte) 15));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof dd7)) {
            return false;
        }
        dd7 dd7Var = (dd7) obj;
        return this.a.equals(dd7Var.a) && this.b.equals(dd7Var.b) && c().equals(dd7Var.c());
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
        s06 s06Var = this.c;
        if (s06Var.l() != 0) {
            sb.append("; ");
            Collection g2 = new jw7(s06Var, new yo4((Object) new i61((byte) 12), (byte) 15)).g();
            jc5 jc5Var = j;
            jc5Var.getClass();
            try {
                jc5Var.O0(sb, g2.iterator());
            } catch (IOException e) {
                ns7.j(e);
                return null;
            }
        }
        String sb2 = sb.toString();
        this.d = sb2;
        return sb2;
    }
}
