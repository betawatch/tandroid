// default package

import android.os.AsyncTask;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Matcher;
import org.json.JSONArray;
import org.json.JSONObject;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class h7g extends AsyncTask {
    public final /* synthetic */ byte a;
    public String b;
    public final String[] c;
    public final /* synthetic */ n7g d;

    public h7g(n7g n7gVar, String str, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.d = n7gVar;
                this.c = new String[4];
                this.b = str;
                break;
            case 2:
                this.d = n7gVar;
                this.c = new String[2];
                this.b = str;
                break;
            case 3:
                this.d = n7gVar;
                this.c = new String[2];
                this.b = str;
                break;
            case 4:
                this.d = n7gVar;
                this.c = new String[2];
                this.b = str;
                break;
            default:
                this.d = n7gVar;
                this.c = new String[2];
                this.b = str;
                break;
        }
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        byte b = this.a;
        n7g n7gVar = this.d;
        String[] strArr = this.c;
        switch (b) {
            case 0:
                Locale locale = Locale.US;
                String str = "http://www.aparat.com/video/video/embed/vt/frame/showvideo/yes/videohash/" + this.b;
                n7gVar.getClass();
                String c = n7g.c(this, str, null, true);
                if (!isCancelled()) {
                    try {
                        Matcher matcher = n7g.v0.matcher(c);
                        if (matcher.find()) {
                            JSONArray b2 = l8i.b(matcher.group(1));
                            for (int i = 0; i < b2.length(); i++) {
                                JSONArray jSONArray = b2.getJSONArray(i);
                                if (jSONArray.length() != 0) {
                                    JSONObject jSONObject = jSONArray.getJSONObject(0);
                                    if (jSONObject.has("file")) {
                                        strArr[0] = jSONObject.getString("file");
                                        strArr[1] = "other";
                                    }
                                }
                            }
                        }
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                    if (!isCancelled()) {
                        break;
                    }
                }
                break;
            case 1:
                Locale locale2 = Locale.US;
                String str2 = "https://coub.com/api/v2/coubs/" + this.b + ".json";
                n7gVar.getClass();
                String c2 = n7g.c(this, str2, null, true);
                if (!isCancelled()) {
                    try {
                        JSONObject jSONObject2 = l8i.c(c2).getJSONObject("file_versions").getJSONObject("mobile");
                        String string = jSONObject2.getString(MediaStreamTrack.VIDEO_TRACK_KIND);
                        String string2 = jSONObject2.getJSONArray(MediaStreamTrack.AUDIO_TRACK_KIND).getString(0);
                        if (string != null && string2 != null) {
                            strArr[0] = string;
                            strArr[1] = "other";
                            strArr[2] = string2;
                            strArr[3] = "other";
                        }
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                    }
                    if (!isCancelled()) {
                        break;
                    }
                }
                break;
            case 2:
                String str3 = this.b;
                n7gVar.getClass();
                String c3 = n7g.c(this, str3, null, false);
                if (!isCancelled()) {
                    try {
                        Matcher matcher2 = n7g.w0.matcher(c3);
                        if (matcher2.find()) {
                            strArr[0] = l8i.c(matcher2.group(1)).getJSONArray("quality_options").getJSONObject(0).getString("source");
                            strArr[1] = "other";
                        }
                    } catch (Exception e3) {
                        qe4.g(e3, true);
                    }
                    if (!isCancelled()) {
                        break;
                    }
                }
                break;
            case 3:
                HashMap hashMap = new HashMap();
                hashMap.put("Client-ID", "jzkbprff40iqj646a697cyrvl0zt2m6");
                int indexOf = this.b.indexOf(38);
                if (indexOf > 0) {
                    this.b = this.b.substring(0, indexOf);
                }
                Locale locale3 = Locale.US;
                String str4 = "https://api.twitch.tv/kraken/streams/" + this.b + "?stream_type=all";
                n7gVar.getClass();
                String c4 = n7g.c(this, str4, hashMap, false);
                if (!isCancelled()) {
                    try {
                        l8i.c(c4).getJSONObject("stream");
                        JSONObject c5 = l8i.c(n7g.c(this, "https://api.twitch.tv/api/channels/" + this.b + "/access_token", hashMap, false));
                        String encode = URLEncoder.encode(c5.getString("sig"), "UTF-8");
                        String encode2 = URLEncoder.encode(c5.getString("token"), "UTF-8");
                        URLEncoder.encode("https://youtube.googleapis.com/v/" + this.b, "UTF-8");
                        String str5 = "allow_source=true&allow_audio_only=true&allow_spectre=true&player=twitchweb&segment_preference=4&p=" + ((int) (Math.random() * 1.0E7d)) + "&sig=" + encode + "&token=" + encode2;
                        strArr[0] = "https://usher.ttvnw.net/api/channel/hls/" + this.b + ".m3u8?" + str5;
                        strArr[1] = "hls";
                    } catch (Exception e4) {
                        qe4.g(e4, true);
                    }
                    if (!isCancelled()) {
                        break;
                    }
                }
                break;
            default:
                Locale locale4 = Locale.US;
                String str6 = "https://player.vimeo.com/video/" + this.b + "/config";
                n7gVar.getClass();
                String c6 = n7g.c(this, str6, null, true);
                if (!isCancelled()) {
                    try {
                        JSONObject jSONObject3 = l8i.c(c6).getJSONObject("request").getJSONObject("files");
                        if (jSONObject3.has("hls")) {
                            JSONObject jSONObject4 = jSONObject3.getJSONObject("hls");
                            try {
                                strArr[0] = jSONObject4.getString("url");
                            } catch (Exception unused) {
                                strArr[0] = jSONObject4.getJSONObject("cdns").getJSONObject(jSONObject4.getString("default_cdn")).getString("url");
                            }
                            strArr[1] = "hls";
                        } else if (jSONObject3.has("progressive")) {
                            strArr[1] = "other";
                            strArr[0] = jSONObject3.getJSONArray("progressive").getJSONObject(0).getString("url");
                        }
                    } catch (Exception e5) {
                        qe4.g(e5, true);
                    }
                    if (!isCancelled()) {
                        break;
                    }
                }
                break;
        }
        return strArr[0];
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        byte b = this.a;
        String[] strArr = this.c;
        n7g n7gVar = this.d;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (str == null) {
                    if (!isCancelled()) {
                        n7gVar.h();
                        break;
                    }
                } else {
                    n7gVar.x = true;
                    n7gVar.y = str;
                    n7gVar.H = strArr[1];
                    if (n7gVar.s) {
                        n7gVar.i();
                    }
                    n7gVar.j(false, true);
                    n7gVar.j0.d(true, true);
                    break;
                }
                break;
            case 1:
                String str2 = (String) obj;
                if (str2 == null) {
                    if (!isCancelled()) {
                        n7gVar.h();
                        break;
                    }
                } else {
                    n7gVar.x = true;
                    n7gVar.y = str2;
                    n7gVar.H = strArr[1];
                    n7gVar.I = strArr[2];
                    n7gVar.J = strArr[3];
                    if (n7gVar.s) {
                        n7gVar.i();
                    }
                    n7gVar.j(false, true);
                    n7gVar.j0.d(true, true);
                    break;
                }
                break;
            case 2:
                String str3 = (String) obj;
                if (str3 == null) {
                    if (!isCancelled()) {
                        n7gVar.h();
                        break;
                    }
                } else {
                    n7gVar.x = true;
                    n7gVar.y = str3;
                    n7gVar.H = strArr[1];
                    if (n7gVar.s) {
                        n7gVar.i();
                    }
                    n7gVar.j(false, true);
                    n7gVar.j0.d(true, true);
                    break;
                }
                break;
            case 3:
                String str4 = (String) obj;
                if (str4 == null) {
                    if (!isCancelled()) {
                        n7gVar.h();
                        break;
                    }
                } else {
                    n7gVar.x = true;
                    n7gVar.y = str4;
                    n7gVar.H = strArr[1];
                    if (n7gVar.s) {
                        n7gVar.i();
                    }
                    n7gVar.j(false, true);
                    n7gVar.j0.d(true, true);
                    break;
                }
                break;
            default:
                String str5 = (String) obj;
                if (str5 == null) {
                    if (!isCancelled()) {
                        n7gVar.h();
                        break;
                    }
                } else {
                    n7gVar.x = true;
                    n7gVar.y = str5;
                    n7gVar.H = strArr[1];
                    if (n7gVar.s) {
                        n7gVar.i();
                    }
                    n7gVar.j(false, true);
                    n7gVar.j0.d(true, true);
                    break;
                }
                break;
        }
    }
}
