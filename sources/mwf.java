// default package

import java.net.URI;
import java.security.SecureRandom;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class mwf {
    public final k4i a = new k4i();
    public short b;

    public final jwf a(String str) {
        String str2;
        boolean z;
        String str3;
        Matcher matcher;
        Matcher matcher2;
        short s = this.b;
        if (str == null) {
            ji6.l("The given URI is null.");
            return null;
        }
        if (s < 0) {
            ji6.l("The given timeout value is negative.");
            return null;
        }
        URI create = URI.create(str);
        if (create == null) {
            ji6.l("The given URI is null.");
            return null;
        }
        if (s < 0) {
            ji6.l("The given timeout value is negative.");
            return null;
        }
        String scheme = create.getScheme();
        String userInfo = create.getUserInfo();
        SecureRandom secureRandom = wm7.a;
        String host = create.getHost();
        if (host == null) {
            String rawAuthority = create.getRawAuthority();
            host = (rawAuthority == null || (matcher2 = Pattern.compile("^(.*@)?([^:]+)(:\\d+)?$").matcher(rawAuthority)) == null || !matcher2.matches()) ? null : matcher2.group(2);
            if (host == null) {
                String uri = create.toString();
                if (uri == null || (matcher = Pattern.compile("^\\w+://([^@/]*@)?([^:/]+)(:\\d+)?(/.*)?$").matcher(uri)) == null || !matcher.matches()) {
                    str2 = null;
                    int port = create.getPort();
                    String rawPath = create.getRawPath();
                    String rawQuery = create.getRawQuery();
                    if (scheme != null || scheme.length() == 0) {
                        ji6.l("The scheme part is empty.");
                        return null;
                    }
                    if ("wss".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                        z = true;
                    } else {
                        if (!"ws".equalsIgnoreCase(scheme) && !"http".equalsIgnoreCase(scheme)) {
                            ji6.l("Bad scheme: ".concat(scheme));
                            return null;
                        }
                        z = false;
                    }
                    if (str2 == null || str2.length() == 0) {
                        ji6.l("The host part is empty.");
                        return null;
                    }
                    if (rawPath == null || rawPath.length() == 0) {
                        str3 = "/";
                    } else {
                        if (!rawPath.startsWith("/")) {
                            rawPath = "/".concat(rawPath);
                        }
                        str3 = rawPath;
                    }
                    int i = port >= 0 ? port : z ? 443 : 80;
                    this.a.getClass();
                    zva zvaVar = new zva(z ? SSLSocketFactory.getDefault() : SocketFactory.getDefault(), new sa(str2, i), s, null, null);
                    zvaVar.d = 1;
                    zvaVar.e = (short) 250;
                    zvaVar.f = true;
                    if (port >= 0) {
                        str2 = str2 + ":" + port;
                    }
                    if (rawQuery != null) {
                        str3 = ss6.o(str3, "?", rawQuery);
                    }
                    return new jwf(z, userInfo, str2, str3, zvaVar);
                }
                host = matcher.group(2);
            }
        }
        str2 = host;
        int port2 = create.getPort();
        String rawPath2 = create.getRawPath();
        String rawQuery2 = create.getRawQuery();
        if (scheme != null) {
        }
        ji6.l("The scheme part is empty.");
        return null;
    }
}
