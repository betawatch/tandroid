// default package

import android.net.Uri;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lw3 extends wwd {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ nw3 b;

    public lw3(nw3 nw3Var, boolean z) {
        this.b = nw3Var;
        this.a = z;
    }

    @Override // wwd, hy0
    public final void w() {
        String valueOf;
        int intValue;
        nw3 nw3Var = this.b;
        RadialProgressView radialProgressView = nw3Var.r1;
        jw3 jw3Var = nw3Var.l1;
        p1d p1dVar = nw3Var.m1;
        if (this.a && nw3Var.m1.g(nw3Var.E1, null, null, nw3Var.C1, true)) {
            radialProgressView.setVisibility(4);
            jw3Var.setVisibility(4);
            p1dVar.setVisibility(0);
            return;
        }
        radialProgressView.setVisibility(0);
        jw3Var.setVisibility(0);
        nw3Var.t1.setVisibility(0);
        nw3Var.u1.setVisibility(4);
        jw3Var.setKeepScreenOn(true);
        p1dVar.setVisibility(4);
        p1dVar.getControlsView().setVisibility(4);
        p1dVar.getTextureView().setVisibility(4);
        if (p1dVar.getTextureImageView() != null) {
            p1dVar.getTextureImageView().setVisibility(4);
        }
        nw3Var.m1.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", "messenger.telegram.org");
        try {
            String youtubeId = p1dVar.getYoutubeId();
            if (youtubeId == null) {
                jw3Var.loadUrl(nw3Var.E1, hashMap);
                return;
            }
            nw3Var.q1.setVisibility(0);
            nw3Var.x1 = true;
            jw3Var.addJavascriptInterface(new mw3(nw3Var), "YoutubeProxy");
            String str = nw3Var.C1;
            if (str != null) {
                try {
                    Uri parse = Uri.parse(str);
                    int i = nw3Var.K1;
                    valueOf = i > 0 ? String.valueOf(i) : null;
                    if (valueOf == null && (valueOf = parse.getQueryParameter("t")) == null) {
                        valueOf = parse.getQueryParameter("time_continue");
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                if (valueOf != null) {
                    if (valueOf.contains("m")) {
                        String[] split = valueOf.split("m");
                        intValue = (Utilities.z(split[0]).intValue() * 60) + Utilities.z(split[1]).intValue();
                    } else {
                        intValue = Utilities.z(valueOf).intValue();
                    }
                    nw3Var.l1.loadDataWithBaseURL("https://messenger.telegram.org/", String.format(Locale.US, "<!DOCTYPE html><html><head><style>body { margin: 0; width:100%%; height:100%%;  background-color:#000; }html { width:100%%; height:100%%; background-color:#000; }.embed-container iframe,.embed-container object,   .embed-container embed {       position: absolute;       top: 0;       left: 0;       width: 100%% !important;       height: 100%% !important;   }   </style></head><body>   <div class=\"embed-container\">       <div id=\"player\"></div>   </div>   <script src=\"https://www.youtube.com/iframe_api\"></script>   <script>   var player;   var observer;   var videoEl;   var playing;   var posted = false;   YT.ready(function() {       player = new YT.Player(\"player\", {                              \"width\" : \"100%%\",                              \"events\" : {                              \"onReady\" : \"onReady\",                              \"onError\" : \"onError\",                              \"onStateChange\" : \"onStateChange\",                              },                              \"videoId\" : \"%1$s\",                              \"height\" : \"100%%\",                              \"playerVars\" : {                              \"start\" : %2$d,                              \"rel\" : 1,                              \"showinfo\" : 0,                              \"modestbranding\" : 0,                              \"iv_load_policy\" : 3,                              \"autohide\" : 1,                              \"autoplay\" : 1,                              \"cc_load_policy\" : 1,                              \"playsinline\" : 1,                              \"controls\" : 1                              }                            });        player.setSize(window.innerWidth, window.innerHeight);    });    function hideControls() {        playing = !videoEl.paused;       videoEl.controls = 0;       observer.observe(videoEl, {attributes: true});    }    function showControls() {        playing = !videoEl.paused;       observer.disconnect();       videoEl.controls = 1;    }    function onError(event) {       if (!posted) {            if (window.YoutubeProxy !== undefined) {                   YoutubeProxy.postEvent(\"loaded\", null);             }            posted = true;       }    }    function onStateChange(event) {       if (event.data == YT.PlayerState.PLAYING && !posted) {            if (window.YoutubeProxy !== undefined) {                   YoutubeProxy.postEvent(\"loaded\", null);             }            posted = true;       }    }    function onReady(event) {       player.playVideo();    }    window.onresize = function() {       player.setSize(window.innerWidth, window.innerHeight);       player.playVideo();    }    </script></body></html>", youtubeId, Integer.valueOf(intValue)), "text/html", "UTF-8", "https://youtube.com");
                }
            }
            intValue = 0;
            nw3Var.l1.loadDataWithBaseURL("https://messenger.telegram.org/", String.format(Locale.US, "<!DOCTYPE html><html><head><style>body { margin: 0; width:100%%; height:100%%;  background-color:#000; }html { width:100%%; height:100%%; background-color:#000; }.embed-container iframe,.embed-container object,   .embed-container embed {       position: absolute;       top: 0;       left: 0;       width: 100%% !important;       height: 100%% !important;   }   </style></head><body>   <div class=\"embed-container\">       <div id=\"player\"></div>   </div>   <script src=\"https://www.youtube.com/iframe_api\"></script>   <script>   var player;   var observer;   var videoEl;   var playing;   var posted = false;   YT.ready(function() {       player = new YT.Player(\"player\", {                              \"width\" : \"100%%\",                              \"events\" : {                              \"onReady\" : \"onReady\",                              \"onError\" : \"onError\",                              \"onStateChange\" : \"onStateChange\",                              },                              \"videoId\" : \"%1$s\",                              \"height\" : \"100%%\",                              \"playerVars\" : {                              \"start\" : %2$d,                              \"rel\" : 1,                              \"showinfo\" : 0,                              \"modestbranding\" : 0,                              \"iv_load_policy\" : 3,                              \"autohide\" : 1,                              \"autoplay\" : 1,                              \"cc_load_policy\" : 1,                              \"playsinline\" : 1,                              \"controls\" : 1                              }                            });        player.setSize(window.innerWidth, window.innerHeight);    });    function hideControls() {        playing = !videoEl.paused;       videoEl.controls = 0;       observer.observe(videoEl, {attributes: true});    }    function showControls() {        playing = !videoEl.paused;       observer.disconnect();       videoEl.controls = 1;    }    function onError(event) {       if (!posted) {            if (window.YoutubeProxy !== undefined) {                   YoutubeProxy.postEvent(\"loaded\", null);             }            posted = true;       }    }    function onStateChange(event) {       if (event.data == YT.PlayerState.PLAYING && !posted) {            if (window.YoutubeProxy !== undefined) {                   YoutubeProxy.postEvent(\"loaded\", null);             }            posted = true;       }    }    function onReady(event) {       player.playVideo();    }    window.onresize = function() {       player.setSize(window.innerWidth, window.innerHeight);       player.playVideo();    }    </script></body></html>", youtubeId, Integer.valueOf(intValue)), "text/html", "UTF-8", "https://youtube.com");
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    @Override // wwd, hy0
    public final boolean x() {
        nw3 nw3Var = this.b;
        p1d p1dVar = nw3Var.m1;
        boolean z = p1dVar.U;
        if (z) {
            if (z) {
                p1dVar.U = false;
                p1dVar.m();
                p1dVar.l(false);
            }
            return false;
        }
        try {
            nw3Var.s1.getWindow().clearFlags(128);
            return true;
        } catch (Exception e) {
            fd4.g(e, true);
            return true;
        }
    }
}
