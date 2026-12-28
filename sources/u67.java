// default package

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class u67 {
    public static final ev5 f;
    public static final nl1 g;
    public static final HashMap h;
    public static final u67 i;
    public static final mk4 j;
    public final String a;
    public final String b;
    public final ev5 c;
    public String d;
    public int e;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        ev5 ev5Var;
        String c = iqg.c(StandardCharsets.UTF_8.name());
        int i2 = 0;
        ae3 ae3Var = new ae3((byte) 14, (boolean) (0 == true ? 1 : 0));
        ebh.a("charset", c);
        hr2 hr2Var = (hr2) ae3Var.b;
        if (hr2Var == null) {
            hr2Var = hr2.b();
            ae3Var.b = hr2Var;
        }
        xu5 xu5Var = (xu5) hr2Var.get("charset");
        if (xu5Var == null) {
            xr4 xr4Var = dv5.b;
            ebh.b(4, "expectedSize");
            xu5Var = new bv5(4);
            hr2 hr2Var2 = (hr2) ae3Var.b;
            if (hr2Var2 == null) {
                hr2Var2 = hr2.b();
                ae3Var.b = hr2Var2;
            }
            hr2Var2.put("charset", xu5Var);
        }
        xu5Var.a(c);
        hr2 hr2Var3 = (hr2) ae3Var.b;
        if (hr2Var3 == null) {
            ev5Var = a64.h;
        } else {
            Set entrySet = hr2Var3.entrySet();
            if (((AbstractCollection) entrySet).isEmpty()) {
                ev5Var = a64.h;
            } else {
                er2 er2Var = (er2) entrySet;
                wq wqVar = new wq(er2Var.b.size());
                Iterator it = er2Var.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    oh9 g2 = ((bv5) entry.getValue()).g();
                    wqVar.x(key, g2);
                    i2 += g2.d;
                }
                ev5Var = new ev5(wqVar.d(true), i2);
            }
        }
        f = ev5Var;
        ol1 ol1Var = ol1.d;
        ol1 ol1Var2 = ol1.e;
        ol1Var2.getClass();
        tl1 tl1Var = new tl1(ol1Var2);
        ol1Var.getClass();
        g = new nl1(new nl1(new nl1(ol1Var, tl1Var), new rl1(' ', (byte) 1)), ul1.a("()<>@,;:\\\"/[]?=").c());
        ul1.a("\"\\\r").c().getClass();
        ul1.a(" \t\r\n");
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
        j = new mk4(new gx5("; "));
    }

    public u67(String str, String str2, ev5 ev5Var) {
        this.a = str;
        this.b = str2;
        this.c = ev5Var;
    }

    public static void a(String str, String str2) {
        u67 u67Var = new u67(str, str2, a64.h);
        h.put(u67Var, u67Var);
    }

    public static u67 b(String str, String str2) {
        u67 u67Var = new u67(str, str2, f);
        h.put(u67Var, u67Var);
        StandardCharsets.UTF_8.getClass();
        return u67Var;
    }

    public final nr6 c() {
        return new nr6(this.c.a(), new bf3((Object) new g51((byte) 13), (byte) 19));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u67)) {
            return false;
        }
        u67 u67Var = (u67) obj;
        return this.a.equals(u67Var.a) && this.b.equals(u67Var.b) && c().equals(u67Var.c());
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
        ev5 ev5Var = this.c;
        if (ev5Var.l() != 0) {
            sb.append("; ");
            Collection g2 = new tp7(ev5Var, new bf3((Object) new g51((byte) 12), (byte) 19)).g();
            mk4 mk4Var = j;
            mk4Var.getClass();
            try {
                mk4Var.i1(sb, g2.iterator());
            } catch (IOException e) {
                yl7.j(e);
                return null;
            }
        }
        String sb2 = sb.toString();
        this.d = sb2;
        return sb2;
    }
}
