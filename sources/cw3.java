// default package

import android.net.Uri;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cw3 extends y3h {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ ew3 b;

    public cw3(ew3 ew3Var, boolean z) {
        this.b = ew3Var;
        this.a = z;
    }

    @Override // y3h, iy0
    public final void a() {
        String valueOf;
        int intValue;
        ew3 ew3Var = this.b;
        RadialProgressView radialProgressView = ew3Var.q1;
        aw3 aw3Var = ew3Var.k1;
        i7g i7gVar = ew3Var.l1;
        if (this.a && ew3Var.l1.g(ew3Var.D1, null, null, ew3Var.B1, true)) {
            radialProgressView.setVisibility(4);
            aw3Var.setVisibility(4);
            i7gVar.setVisibility(0);
            return;
        }
        radialProgressView.setVisibility(0);
        aw3Var.setVisibility(0);
        ew3Var.s1.setVisibility(0);
        ew3Var.t1.setVisibility(4);
        aw3Var.setKeepScreenOn(true);
        i7gVar.setVisibility(4);
        i7gVar.getControlsView().setVisibility(4);
        i7gVar.getTextureView().setVisibility(4);
        if (i7gVar.getTextureImageView() != null) {
            i7gVar.getTextureImageView().setVisibility(4);
        }
        ew3Var.l1.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", "messenger.telegram.org");
        try {
            String youtubeId = i7gVar.getYoutubeId();
            if (youtubeId == null) {
                aw3Var.loadUrl(ew3Var.D1, hashMap);
                return;
            }
            ew3Var.p1.setVisibility(0);
            ew3Var.w1 = true;
            aw3Var.addJavascriptInterface(new dw3(ew3Var), "YoutubeProxy");
            String str = ew3Var.B1;
            if (str != null) {
                try {
                    Uri parse = Uri.parse(str);
                    int i = ew3Var.J1;
                    valueOf = i > 0 ? String.valueOf(i) : null;
                    if (valueOf == null && (valueOf = parse.getQueryParameter("t")) == null) {
                        valueOf = parse.getQueryParameter("time_continue");
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                if (valueOf != null) {
                    if (valueOf.contains("m")) {
                        String[] split = valueOf.split("m");
                        intValue = (Utilities.A(split[0]).intValue() * 60) + Utilities.A(split[1]).intValue();
                    } else {
                        intValue = Utilities.A(valueOf).intValue();
                    }
                    ew3Var.k1.loadDataWithBaseURL("https://messenger.telegram.org/", String.format(Locale.US, "<!DOCTYPE html><html><head><style>body { margin: 0; width:100%%; height:100%%;  background-color:#000; }html { width:100%%; height:100%%; background-color:#000; }.embed-container iframe,.embed-container object,   .embed-container embed {       position: absolute;       top: 0;       left: 0;       width: 100%% !important;       height: 100%% !important;   }   </style></head><body>   <div class=\"embed-container\">       <div id=\"player\"></div>   </div>   <script src=\"https://www.youtube.com/iframe_api\"></script>   <script>   var player;   var observer;   var videoEl;   var playing;   var posted = false;   YT.ready(function() {       player = new YT.Player(\"player\", {                              \"width\" : \"100%%\",                              \"events\" : {                              \"onReady\" : \"onReady\",                              \"onError\" : \"onError\",                              \"onStateChange\" : \"onStateChange\",                              },                              \"videoId\" : \"%1$s\",                              \"height\" : \"100%%\",                              \"playerVars\" : {                              \"start\" : %2$d,                              \"rel\" : 1,                              \"showinfo\" : 0,                              \"modestbranding\" : 0,                              \"iv_load_policy\" : 3,                              \"autohide\" : 1,                              \"autoplay\" : 1,                              \"cc_load_policy\" : 1,                              \"playsinline\" : 1,                              \"controls\" : 1                              }                            });        player.setSize(window.innerWidth, window.innerHeight);    });    function hideControls() {        playing = !videoEl.paused;       videoEl.controls = 0;       observer.observe(videoEl, {attributes: true});    }    function showControls() {        playing = !videoEl.paused;       observer.disconnect();       videoEl.controls = 1;    }    function onError(event) {       if (!posted) {            if (window.YoutubeProxy !== undefined) {                   YoutubeProxy.postEvent(\"loaded\", null);             }            posted = true;       }    }    function onStateChange(event) {       if (event.data == YT.PlayerState.PLAYING && !posted) {            if (window.YoutubeProxy !== undefined) {                   YoutubeProxy.postEvent(\"loaded\", null);             }            posted = true;       }    }    function onReady(event) {       player.playVideo();    }    window.onresize = function() {       player.setSize(window.innerWidth, window.innerHeight);       player.playVideo();    }    </script></body></html>", youtubeId, Integer.valueOf(intValue)), "text/html", "UTF-8", "https://youtube.com");
                }
            }
            intValue = 0;
            ew3Var.k1.loadDataWithBaseURL("https://messenger.telegram.org/", String.format(Locale.US, "<!DOCTYPE html><html><head><style>body { margin: 0; width:100%%; height:100%%;  background-color:#000; }html { width:100%%; height:100%%; background-color:#000; }.embed-container iframe,.embed-container object,   .embed-container embed {       position: absolute;       top: 0;       left: 0;       width: 100%% !important;       height: 100%% !important;   }   </style></head><body>   <div class=\"embed-container\">       <div id=\"player\"></div>   </div>   <script src=\"https://www.youtube.com/iframe_api\"></script>   <script>   var player;   var observer;   var videoEl;   var playing;   var posted = false;   YT.ready(function() {       player = new YT.Player(\"player\", {                              \"width\" : \"100%%\",                              \"events\" : {                              \"onReady\" : \"onReady\",                              \"onError\" : \"onError\",                              \"onStateChange\" : \"onStateChange\",                              },                              \"videoId\" : \"%1$s\",                              \"height\" : \"100%%\",                              \"playerVars\" : {                              \"start\" : %2$d,                              \"rel\" : 1,                              \"showinfo\" : 0,                              \"modestbranding\" : 0,                              \"iv_load_policy\" : 3,                              \"autohide\" : 1,                              \"autoplay\" : 1,                              \"cc_load_policy\" : 1,                              \"playsinline\" : 1,                              \"controls\" : 1                              }                            });        player.setSize(window.innerWidth, window.innerHeight);    });    function hideControls() {        playing = !videoEl.paused;       videoEl.controls = 0;       observer.observe(videoEl, {attributes: true});    }    function showControls() {        playing = !videoEl.paused;       observer.disconnect();       videoEl.controls = 1;    }    function onError(event) {       if (!posted) {            if (window.YoutubeProxy !== undefined) {                   YoutubeProxy.postEvent(\"loaded\", null);             }            posted = true;       }    }    function onStateChange(event) {       if (event.data == YT.PlayerState.PLAYING && !posted) {            if (window.YoutubeProxy !== undefined) {                   YoutubeProxy.postEvent(\"loaded\", null);             }            posted = true;       }    }    function onReady(event) {       player.playVideo();    }    window.onresize = function() {       player.setSize(window.innerWidth, window.innerHeight);       player.playVideo();    }    </script></body></html>", youtubeId, Integer.valueOf(intValue)), "text/html", "UTF-8", "https://youtube.com");
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    @Override // y3h, iy0
    public final boolean b() {
        ew3 ew3Var = this.b;
        i7g i7gVar = ew3Var.l1;
        boolean z = i7gVar.a0;
        if (z) {
            if (z) {
                i7gVar.a0 = false;
                i7gVar.m();
                i7gVar.l(false);
            }
            return false;
        }
        try {
            ew3Var.r1.getWindow().clearFlags(128);
            return true;
        } catch (Exception e) {
            xc4.g(e, true);
            return true;
        }
    }
}
