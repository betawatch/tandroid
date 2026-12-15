// default package

import android.net.Uri;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class iy3 extends y4e {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ ky3 b;

    public iy3(ky3 ky3Var, boolean z) {
        this.b = ky3Var;
        this.a = z;
    }

    @Override // y4e, qy0
    public final void a() {
        String valueOf;
        int intValue;
        ky3 ky3Var = this.b;
        RadialProgressView radialProgressView = ky3Var.n1;
        gy3 gy3Var = ky3Var.h1;
        o9d o9dVar = ky3Var.i1;
        if (this.a && ky3Var.i1.g(ky3Var.A1, null, null, ky3Var.y1, true)) {
            radialProgressView.setVisibility(4);
            gy3Var.setVisibility(4);
            o9dVar.setVisibility(0);
            return;
        }
        radialProgressView.setVisibility(0);
        gy3Var.setVisibility(0);
        ky3Var.p1.setVisibility(0);
        ky3Var.q1.setVisibility(4);
        gy3Var.setKeepScreenOn(true);
        o9dVar.setVisibility(4);
        o9dVar.getControlsView().setVisibility(4);
        o9dVar.getTextureView().setVisibility(4);
        if (o9dVar.getTextureImageView() != null) {
            o9dVar.getTextureImageView().setVisibility(4);
        }
        ky3Var.i1.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", "messenger.telegram.org");
        try {
            String youtubeId = o9dVar.getYoutubeId();
            if (youtubeId == null) {
                gy3Var.loadUrl(ky3Var.A1, hashMap);
                return;
            }
            ky3Var.m1.setVisibility(0);
            ky3Var.t1 = true;
            gy3Var.addJavascriptInterface(new jy3(ky3Var), "YoutubeProxy");
            String str = ky3Var.y1;
            if (str != null) {
                try {
                    Uri parse = Uri.parse(str);
                    int i = ky3Var.G1;
                    valueOf = i > 0 ? String.valueOf(i) : null;
                    if (valueOf == null && (valueOf = parse.getQueryParameter("t")) == null) {
                        valueOf = parse.getQueryParameter("time_continue");
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                if (valueOf != null) {
                    if (valueOf.contains("m")) {
                        String[] split = valueOf.split("m");
                        intValue = (Utilities.z(split[0]).intValue() * 60) + Utilities.z(split[1]).intValue();
                    } else {
                        intValue = Utilities.z(valueOf).intValue();
                    }
                    ky3Var.h1.loadDataWithBaseURL("https://messenger.telegram.org/", String.format(Locale.US, "<!DOCTYPE html><html><head><style>body { margin: 0; width:100%%; height:100%%;  background-color:#000; }html { width:100%%; height:100%%; background-color:#000; }.embed-container iframe,.embed-container object,   .embed-container embed {       position: absolute;       top: 0;       left: 0;       width: 100%% !important;       height: 100%% !important;   }   </style></head><body>   <div class=\"embed-container\">       <div id=\"player\"></div>   </div>   <script src=\"https://www.youtube.com/iframe_api\"></script>   <script>   var player;   var observer;   var videoEl;   var playing;   var posted = false;   YT.ready(function() {       player = new YT.Player(\"player\", {                              \"width\" : \"100%%\",                              \"events\" : {                              \"onReady\" : \"onReady\",                              \"onError\" : \"onError\",                              \"onStateChange\" : \"onStateChange\",                              },                              \"videoId\" : \"%1$s\",                              \"height\" : \"100%%\",                              \"playerVars\" : {                              \"start\" : %2$d,                              \"rel\" : 1,                              \"showinfo\" : 0,                              \"modestbranding\" : 0,                              \"iv_load_policy\" : 3,                              \"autohide\" : 1,                              \"autoplay\" : 1,                              \"cc_load_policy\" : 1,                              \"playsinline\" : 1,                              \"controls\" : 1                              }                            });        player.setSize(window.innerWidth, window.innerHeight);    });    function hideControls() {        playing = !videoEl.paused;       videoEl.controls = 0;       observer.observe(videoEl, {attributes: true});    }    function showControls() {        playing = !videoEl.paused;       observer.disconnect();       videoEl.controls = 1;    }    function onError(event) {       if (!posted) {            if (window.YoutubeProxy !== undefined) {                   YoutubeProxy.postEvent(\"loaded\", null);             }            posted = true;       }    }    function onStateChange(event) {       if (event.data == YT.PlayerState.PLAYING && !posted) {            if (window.YoutubeProxy !== undefined) {                   YoutubeProxy.postEvent(\"loaded\", null);             }            posted = true;       }    }    function onReady(event) {       player.playVideo();    }    window.onresize = function() {       player.setSize(window.innerWidth, window.innerHeight);       player.playVideo();    }    </script></body></html>", youtubeId, Integer.valueOf(intValue)), "text/html", "UTF-8", "https://youtube.com");
                }
            }
            intValue = 0;
            ky3Var.h1.loadDataWithBaseURL("https://messenger.telegram.org/", String.format(Locale.US, "<!DOCTYPE html><html><head><style>body { margin: 0; width:100%%; height:100%%;  background-color:#000; }html { width:100%%; height:100%%; background-color:#000; }.embed-container iframe,.embed-container object,   .embed-container embed {       position: absolute;       top: 0;       left: 0;       width: 100%% !important;       height: 100%% !important;   }   </style></head><body>   <div class=\"embed-container\">       <div id=\"player\"></div>   </div>   <script src=\"https://www.youtube.com/iframe_api\"></script>   <script>   var player;   var observer;   var videoEl;   var playing;   var posted = false;   YT.ready(function() {       player = new YT.Player(\"player\", {                              \"width\" : \"100%%\",                              \"events\" : {                              \"onReady\" : \"onReady\",                              \"onError\" : \"onError\",                              \"onStateChange\" : \"onStateChange\",                              },                              \"videoId\" : \"%1$s\",                              \"height\" : \"100%%\",                              \"playerVars\" : {                              \"start\" : %2$d,                              \"rel\" : 1,                              \"showinfo\" : 0,                              \"modestbranding\" : 0,                              \"iv_load_policy\" : 3,                              \"autohide\" : 1,                              \"autoplay\" : 1,                              \"cc_load_policy\" : 1,                              \"playsinline\" : 1,                              \"controls\" : 1                              }                            });        player.setSize(window.innerWidth, window.innerHeight);    });    function hideControls() {        playing = !videoEl.paused;       videoEl.controls = 0;       observer.observe(videoEl, {attributes: true});    }    function showControls() {        playing = !videoEl.paused;       observer.disconnect();       videoEl.controls = 1;    }    function onError(event) {       if (!posted) {            if (window.YoutubeProxy !== undefined) {                   YoutubeProxy.postEvent(\"loaded\", null);             }            posted = true;       }    }    function onStateChange(event) {       if (event.data == YT.PlayerState.PLAYING && !posted) {            if (window.YoutubeProxy !== undefined) {                   YoutubeProxy.postEvent(\"loaded\", null);             }            posted = true;       }    }    function onReady(event) {       player.playVideo();    }    window.onresize = function() {       player.setSize(window.innerWidth, window.innerHeight);       player.playVideo();    }    </script></body></html>", youtubeId, Integer.valueOf(intValue)), "text/html", "UTF-8", "https://youtube.com");
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
    }

    @Override // y4e, qy0
    public final boolean b() {
        ky3 ky3Var = this.b;
        o9d o9dVar = ky3Var.i1;
        boolean z = o9dVar.U;
        if (z) {
            if (z) {
                o9dVar.U = false;
                o9dVar.m();
                o9dVar.l(false);
            }
            return false;
        }
        try {
            ky3Var.o1.getWindow().clearFlags(128);
            return true;
        } catch (Exception e) {
            cg4.g(e, true);
            return true;
        }
    }
}
