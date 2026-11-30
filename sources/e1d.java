// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.widget.ImageView;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgressView;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class e1d extends ViewGroup implements zhc, AudioManager.OnAudioFocusChangeListener {
    public String E;
    public String F;
    public String G;
    public String H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public boolean L;
    public long M;
    public boolean N;
    public float O;
    public int P;
    public boolean Q;
    public final Paint R;
    public AsyncTask S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final bic a;
    public boolean a0;
    public final s48 b;
    public final RadialProgressView b0;
    public final de8 c;
    public final ImageView c0;
    public final TextureView d;
    public final ImageView d0;
    public final ImageView e;
    public final ImageView e0;
    public final ViewGroup f;
    public AnimatorSet f0;
    public final a1d g0;
    public Bitmap h;
    public int h0;
    public int i0;
    public final x0d j0;
    public final ws5 k0;
    public final x0d l0;
    public TextureView n;
    public byte r;
    public boolean s;
    public final b1d w;
    public boolean x;
    public String y;
    public static final Pattern m0 = Pattern.compile("(?:youtube(?:-nocookie)?\\.com/(?:[^/\\n\\s]+/\\S+/|(?:v|e(?:mbed)?)/|\\S*?[?&]v=)|youtu\\.be/)([a-zA-Z0-9_-]{11})");
    public static final Pattern n0 = Pattern.compile("https?://(?:(?:www|(player))\\.)?vimeo(pro)?\\.com/(?!(?:channels|album)/[^/?#]+/?(?:$|[?#])|[^/]+/review/|ondemand/)(?:.*?/)?(?:(?:play_redirect_hls|moogaloop\\.swf)\\?clip_id=)?(?:videos?/)?([0-9]+)(?:/[\\da-f]+)?/?(?:[?&].*)?(?:[#].*)?$");
    public static final Pattern o0 = Pattern.compile("(?:coub:|https?://(?:coub\\.com/(?:view|embed|coubs)/|c-cdn\\.coub\\.com/fb-player\\.swf\\?.*\\bcoub(?:ID|id)=))([\\da-z]+)");
    public static final Pattern p0 = Pattern.compile("^https?://(?:www\\.)?aparat\\.com/(?:v/|video/video/embed/videohash/)([a-zA-Z0-9]+)");
    public static final Pattern q0 = Pattern.compile("https?://clips\\.twitch\\.tv/(?:[^/]+/)*([^/?#&]+)");
    public static final Pattern r0 = Pattern.compile("https?://(?:(?:www\\.)?twitch\\.tv/|player\\.twitch\\.tv/\\?.*?\\bchannel=)([^/#?]+)");
    public static final Pattern s0 = Pattern.compile("fileList\\s*=\\s*JSON\\.parse\\('([^']+)'\\)");
    public static final Pattern t0 = Pattern.compile("clipInfo\\s*=\\s*(\\{[^']+\\});");
    public static final Pattern u0 = Pattern.compile("\"sts\"\\s*:\\s*(\\d+)");
    public static final Pattern v0 = Pattern.compile("\"assets\":.+?\"js\":\\s*(\"[^\"]+\")");
    public static final Pattern w0 = Pattern.compile("\\.sig\\|\\|([a-zA-Z0-9$]+)\\(");
    public static final Pattern x0 = Pattern.compile("[\"']signature[\"']\\s*,\\s*([a-zA-Z0-9$]+)\\(");
    public static final Pattern y0 = Pattern.compile("var\\s");
    public static final Pattern z0 = Pattern.compile("return(?:\\s+|$)");
    public static final Pattern A0 = Pattern.compile("[()]");
    public static final Pattern B0 = Pattern.compile(".*?-([a-zA-Z0-9_-]+)(?:/watch_as3|/html5player(?:-new)?|(?:/[a-z]{2}_[A-Z]{2})?/base)?\\.([a-z]+)$");

    public e1d(Activity activity, boolean z, b1d b1dVar) {
        super(activity);
        final byte b = 1;
        this.J = true;
        Paint paint = new Paint();
        this.R = paint;
        final byte b2 = 0;
        this.j0 = new x0d(this, b2);
        this.k0 = new ws5(this, (byte) 6);
        this.l0 = new x0d(this, b);
        setWillNotDraw(false);
        this.w = b1dVar;
        paint.setColor(-16777216);
        de8 de8Var = new de8((byte) 1, activity, this);
        this.c = de8Var;
        addView(de8Var, que.e(-1, -1, 17));
        s48 s48Var = new s48(activity, activity);
        this.b = s48Var;
        final lvb lvbVar = new lvb(this, (byte) 20);
        s48Var.addJavascriptInterface(new Object(lvbVar) { // from class: org.telegram.ui.Components.WebPlayerView$JavaScriptInterface
            public final lvb a;

            {
                this.a = lvbVar;
            }

            @JavascriptInterface
            public void returnResultToJava(String str) {
                e1d e1dVar = (e1d) this.a.b;
                AsyncTask asyncTask = e1dVar.S;
                if (asyncTask == null || asyncTask.isCancelled()) {
                    return;
                }
                AsyncTask asyncTask2 = e1dVar.S;
                if (asyncTask2 instanceof d1d) {
                    d1d d1dVar = (d1d) asyncTask2;
                    int i = d1d.f;
                    String[] strArr = d1dVar.c;
                    strArr[0] = strArr[0].replace(d1dVar.d, "/signature/" + str);
                    d1dVar.b.countDown();
                }
            }
        }, "JavaScriptInterface");
        WebSettings settings = s48Var.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDefaultTextEncodingName("utf-8");
        ViewGroup h = b1dVar.h();
        this.f = h;
        TextureView textureView = new TextureView(activity);
        this.d = textureView;
        textureView.setPivotX(0.0f);
        textureView.setPivotY(0.0f);
        if (h != null) {
            h.addView(textureView);
            ImageView imageView = new ImageView(activity);
            this.e = imageView;
            imageView.setBackgroundColor(-65536);
            imageView.setPivotX(0.0f);
            imageView.setPivotY(0.0f);
            imageView.setVisibility(4);
            h.addView(imageView);
        } else {
            de8Var.addView(textureView, que.e(-1, -1, 17));
        }
        bic bicVar = new bic();
        this.a = bicVar;
        bicVar.K = this;
        bicVar.z0(textureView);
        a1d a1dVar = new a1d(this, activity);
        this.g0 = a1dVar;
        if (h != null) {
            h.addView(a1dVar);
        } else {
            addView(a1dVar, que.c(-1.0f, -1));
        }
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.b0 = radialProgressView;
        radialProgressView.setProgressColor(-1);
        addView(radialProgressView, que.e(48, 48, 17));
        ImageView imageView2 = new ImageView(activity);
        this.c0 = imageView2;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        a1dVar.addView(imageView2, que.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 5.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: w0d
            public final /* synthetic */ e1d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                e1d e1dVar = this.b;
                switch (b3) {
                    case 0:
                        if (e1dVar.x && !e1dVar.T && !e1dVar.a0 && e1dVar.N) {
                            e1dVar.U = !e1dVar.U;
                            e1dVar.l(true);
                            break;
                        }
                        break;
                    case 1:
                        bic bicVar2 = e1dVar.a;
                        if (e1dVar.x && e1dVar.y != null) {
                            if (bicVar2.d == null) {
                                e1dVar.i();
                            }
                            if (bicVar2.c0()) {
                                bicVar2.f0();
                            } else {
                                e1dVar.W = false;
                                bicVar2.g0();
                            }
                            e1dVar.n();
                            break;
                        }
                        break;
                    default:
                        ViewGroup viewGroup = e1dVar.f;
                        boolean z2 = e1dVar.J;
                        b1d b1dVar2 = e1dVar.w;
                        a1d a1dVar2 = e1dVar.g0;
                        de8 de8Var2 = e1dVar.c;
                        TextureView textureView2 = e1dVar.d;
                        if (textureView2 != null && b1dVar2.i() && !e1dVar.T && !e1dVar.a0 && e1dVar.N) {
                            e1dVar.a0 = true;
                            if (!e1dVar.V) {
                                e1dVar.U = false;
                                b1dVar2.a(true, e1dVar.l0, de8Var2.getAspectRatio(), z2);
                                break;
                            } else {
                                ViewGroup viewGroup2 = (ViewGroup) de8Var2.getParent();
                                if (viewGroup2 != e1dVar) {
                                    if (viewGroup2 != null) {
                                        viewGroup2.removeView(de8Var2);
                                    }
                                    e1dVar.addView(de8Var2, 0, que.e(-1, -1, 17));
                                    de8Var2.measure(View.MeasureSpec.makeMeasureSpec(e1dVar.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(e1dVar.getMeasuredHeight() - gl.M(10.0f), TLObject.FLAG_30));
                                }
                                Bitmap bitmap = e1dVar.h;
                                if (bitmap != null) {
                                    bitmap.recycle();
                                    e1dVar.h = null;
                                }
                                e1dVar.T = true;
                                e1dVar.V = false;
                                e1dVar.n();
                                e1dVar.o();
                                e1dVar.k();
                                e1dVar.m();
                                textureView2.setVisibility(4);
                                if (viewGroup != null) {
                                    viewGroup.addView(textureView2);
                                } else {
                                    de8Var2.addView(textureView2);
                                }
                                ViewGroup viewGroup3 = (ViewGroup) a1dVar2.getParent();
                                if (viewGroup3 != e1dVar) {
                                    if (viewGroup3 != null) {
                                        viewGroup3.removeView(a1dVar2);
                                    }
                                    if (viewGroup != null) {
                                        viewGroup.addView(a1dVar2);
                                    } else {
                                        e1dVar.addView(a1dVar2, 1);
                                    }
                                }
                                a1dVar2.d(false, false);
                                b1dVar2.a(false, null, de8Var2.getAspectRatio(), z2);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        ImageView imageView3 = new ImageView(activity);
        this.d0 = imageView3;
        imageView3.setScaleType(scaleType);
        a1dVar.addView(imageView3, que.e(48, 48, 17));
        imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: w0d
            public final /* synthetic */ e1d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                e1d e1dVar = this.b;
                switch (b3) {
                    case 0:
                        if (e1dVar.x && !e1dVar.T && !e1dVar.a0 && e1dVar.N) {
                            e1dVar.U = !e1dVar.U;
                            e1dVar.l(true);
                            break;
                        }
                        break;
                    case 1:
                        bic bicVar2 = e1dVar.a;
                        if (e1dVar.x && e1dVar.y != null) {
                            if (bicVar2.d == null) {
                                e1dVar.i();
                            }
                            if (bicVar2.c0()) {
                                bicVar2.f0();
                            } else {
                                e1dVar.W = false;
                                bicVar2.g0();
                            }
                            e1dVar.n();
                            break;
                        }
                        break;
                    default:
                        ViewGroup viewGroup = e1dVar.f;
                        boolean z2 = e1dVar.J;
                        b1d b1dVar2 = e1dVar.w;
                        a1d a1dVar2 = e1dVar.g0;
                        de8 de8Var2 = e1dVar.c;
                        TextureView textureView2 = e1dVar.d;
                        if (textureView2 != null && b1dVar2.i() && !e1dVar.T && !e1dVar.a0 && e1dVar.N) {
                            e1dVar.a0 = true;
                            if (!e1dVar.V) {
                                e1dVar.U = false;
                                b1dVar2.a(true, e1dVar.l0, de8Var2.getAspectRatio(), z2);
                                break;
                            } else {
                                ViewGroup viewGroup2 = (ViewGroup) de8Var2.getParent();
                                if (viewGroup2 != e1dVar) {
                                    if (viewGroup2 != null) {
                                        viewGroup2.removeView(de8Var2);
                                    }
                                    e1dVar.addView(de8Var2, 0, que.e(-1, -1, 17));
                                    de8Var2.measure(View.MeasureSpec.makeMeasureSpec(e1dVar.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(e1dVar.getMeasuredHeight() - gl.M(10.0f), TLObject.FLAG_30));
                                }
                                Bitmap bitmap = e1dVar.h;
                                if (bitmap != null) {
                                    bitmap.recycle();
                                    e1dVar.h = null;
                                }
                                e1dVar.T = true;
                                e1dVar.V = false;
                                e1dVar.n();
                                e1dVar.o();
                                e1dVar.k();
                                e1dVar.m();
                                textureView2.setVisibility(4);
                                if (viewGroup != null) {
                                    viewGroup.addView(textureView2);
                                } else {
                                    de8Var2.addView(textureView2);
                                }
                                ViewGroup viewGroup3 = (ViewGroup) a1dVar2.getParent();
                                if (viewGroup3 != e1dVar) {
                                    if (viewGroup3 != null) {
                                        viewGroup3.removeView(a1dVar2);
                                    }
                                    if (viewGroup != null) {
                                        viewGroup.addView(a1dVar2);
                                    } else {
                                        e1dVar.addView(a1dVar2, 1);
                                    }
                                }
                                a1dVar2.d(false, false);
                                b1dVar2.a(false, null, de8Var2.getAspectRatio(), z2);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        if (z) {
            ImageView imageView4 = new ImageView(activity);
            this.e0 = imageView4;
            imageView4.setScaleType(scaleType);
            a1dVar.addView(imageView4, que.e(56, 48, 53));
            final byte b3 = 2;
            imageView4.setOnClickListener(new View.OnClickListener(this) { // from class: w0d
                public final /* synthetic */ e1d b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    e1d e1dVar = this.b;
                    switch (b32) {
                        case 0:
                            if (e1dVar.x && !e1dVar.T && !e1dVar.a0 && e1dVar.N) {
                                e1dVar.U = !e1dVar.U;
                                e1dVar.l(true);
                                break;
                            }
                            break;
                        case 1:
                            bic bicVar2 = e1dVar.a;
                            if (e1dVar.x && e1dVar.y != null) {
                                if (bicVar2.d == null) {
                                    e1dVar.i();
                                }
                                if (bicVar2.c0()) {
                                    bicVar2.f0();
                                } else {
                                    e1dVar.W = false;
                                    bicVar2.g0();
                                }
                                e1dVar.n();
                                break;
                            }
                            break;
                        default:
                            ViewGroup viewGroup = e1dVar.f;
                            boolean z2 = e1dVar.J;
                            b1d b1dVar2 = e1dVar.w;
                            a1d a1dVar2 = e1dVar.g0;
                            de8 de8Var2 = e1dVar.c;
                            TextureView textureView2 = e1dVar.d;
                            if (textureView2 != null && b1dVar2.i() && !e1dVar.T && !e1dVar.a0 && e1dVar.N) {
                                e1dVar.a0 = true;
                                if (!e1dVar.V) {
                                    e1dVar.U = false;
                                    b1dVar2.a(true, e1dVar.l0, de8Var2.getAspectRatio(), z2);
                                    break;
                                } else {
                                    ViewGroup viewGroup2 = (ViewGroup) de8Var2.getParent();
                                    if (viewGroup2 != e1dVar) {
                                        if (viewGroup2 != null) {
                                            viewGroup2.removeView(de8Var2);
                                        }
                                        e1dVar.addView(de8Var2, 0, que.e(-1, -1, 17));
                                        de8Var2.measure(View.MeasureSpec.makeMeasureSpec(e1dVar.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(e1dVar.getMeasuredHeight() - gl.M(10.0f), TLObject.FLAG_30));
                                    }
                                    Bitmap bitmap = e1dVar.h;
                                    if (bitmap != null) {
                                        bitmap.recycle();
                                        e1dVar.h = null;
                                    }
                                    e1dVar.T = true;
                                    e1dVar.V = false;
                                    e1dVar.n();
                                    e1dVar.o();
                                    e1dVar.k();
                                    e1dVar.m();
                                    textureView2.setVisibility(4);
                                    if (viewGroup != null) {
                                        viewGroup.addView(textureView2);
                                    } else {
                                        de8Var2.addView(textureView2);
                                    }
                                    ViewGroup viewGroup3 = (ViewGroup) a1dVar2.getParent();
                                    if (viewGroup3 != e1dVar) {
                                        if (viewGroup3 != null) {
                                            viewGroup3.removeView(a1dVar2);
                                        }
                                        if (viewGroup != null) {
                                            viewGroup.addView(a1dVar2);
                                        } else {
                                            e1dVar.addView(a1dVar2, 1);
                                        }
                                    }
                                    a1dVar2.d(false, false);
                                    b1dVar2.a(false, null, de8Var2.getAspectRatio(), z2);
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        n();
        k();
        m();
        o();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0039, code lost:
    
        if ((r2.find() ? r2.group(3) : null) != null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        if ((r2.find() ? r2.group(1) : null) != null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
    
        if ((r2.find() ? r2.group(1) : null) != null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0084, code lost:
    
        if ((r2.find() ? r2.group(1) : null) != null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        if ((r2.find() ? r2.group(1) : null) != null) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(String str) {
        if (str == null) {
            return false;
        }
        if (!str.endsWith(".mp4")) {
            try {
                Matcher matcher = m0.matcher(str);
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        try {
            Matcher matcher2 = p0.matcher(str);
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
        try {
            Matcher matcher3 = r0.matcher(str);
        } catch (Exception e3) {
            yc4.g(e3, true);
        }
        try {
            Matcher matcher4 = n0.matcher(str);
        } catch (Exception e4) {
            yc4.g(e4, true);
        }
        try {
            Matcher matcher5 = q0.matcher(str);
        } catch (Exception e5) {
            yc4.g(e5, true);
        }
        try {
            Matcher matcher6 = o0.matcher(str);
            return (matcher6.find() ? matcher6.group(1) : null) != null;
        } catch (Exception e6) {
            yc4.g(e6, true);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0193 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0128 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0180 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String c(AsyncTask asyncTask, String str, HashMap hashMap, boolean z) {
        URLConnection uRLConnection;
        boolean z2;
        InputStream inputStream;
        boolean z3;
        StringBuilder sb;
        boolean z4;
        InputStream inputStream2;
        try {
            URL url = new URL(str);
            uRLConnection = url.openConnection();
            try {
                uRLConnection.addRequestProperty("User-Agent", "Mozilla/5.0 (X11; Linux x86_64; rv:10.0) Gecko/20150101 Firefox/47.0 (Chrome)");
                if (z) {
                    uRLConnection.addRequestProperty("Accept-Encoding", "gzip, deflate");
                }
                uRLConnection.addRequestProperty("Accept-Language", "en-us,en;q=0.5");
                uRLConnection.addRequestProperty("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
                uRLConnection.addRequestProperty("Accept-Charset", "ISO-8859-1,utf-8;q=0.7,*;q=0.7");
                if (hashMap != null) {
                    for (Map.Entry entry : hashMap.entrySet()) {
                        uRLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                uRLConnection.setConnectTimeout(5000);
                uRLConnection.setReadTimeout(5000);
                if (uRLConnection instanceof HttpURLConnection) {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
                    httpURLConnection.setInstanceFollowRedirects(true);
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 302 || responseCode == 301 || responseCode == 303) {
                        String headerField = httpURLConnection.getHeaderField("Location");
                        String headerField2 = httpURLConnection.getHeaderField("Set-Cookie");
                        url = new URL(headerField);
                        uRLConnection = url.openConnection();
                        uRLConnection.setRequestProperty("Cookie", headerField2);
                        uRLConnection.addRequestProperty("User-Agent", "Mozilla/5.0 (X11; Linux x86_64; rv:10.0) Gecko/20150101 Firefox/47.0 (Chrome)");
                        if (z) {
                            uRLConnection.addRequestProperty("Accept-Encoding", "gzip, deflate");
                        }
                        uRLConnection.addRequestProperty("Accept-Language", "en-us,en;q=0.5");
                        uRLConnection.addRequestProperty("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
                        uRLConnection.addRequestProperty("Accept-Charset", "ISO-8859-1,utf-8;q=0.7,*;q=0.7");
                        if (hashMap != null) {
                            for (Map.Entry entry2 : hashMap.entrySet()) {
                                uRLConnection.addRequestProperty((String) entry2.getKey(), (String) entry2.getValue());
                            }
                        }
                    }
                }
                uRLConnection.connect();
                if (z) {
                    try {
                        inputStream2 = new GZIPInputStream(uRLConnection.getInputStream());
                    } catch (Exception unused) {
                        uRLConnection = url.openConnection();
                        uRLConnection.connect();
                        inputStream2 = uRLConnection.getInputStream();
                    }
                } else {
                    inputStream2 = uRLConnection.getInputStream();
                }
                inputStream = inputStream2;
                z2 = true;
            } catch (Throwable th) {
                th = th;
                boolean z5 = !(th instanceof SocketTimeoutException) ? (th instanceof UnknownHostException) || (!(th instanceof SocketException) ? !(th instanceof FileNotFoundException) : th.getMessage() == null || !th.getMessage().contains("ECONNRESET")) : a.r();
                yc4.g(th, true);
                z2 = z5;
                inputStream = null;
                if (z2) {
                }
                if (z3) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
            uRLConnection = null;
        }
        if (z2) {
            z3 = false;
            sb = null;
        } else {
            try {
                if (uRLConnection instanceof HttpURLConnection) {
                    ((HttpURLConnection) uRLConnection).getResponseCode();
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
            if (inputStream != null) {
                try {
                    byte[] bArr = new byte[32768];
                    sb = null;
                    while (true) {
                        try {
                            if (asyncTask.isCancelled()) {
                                z4 = false;
                                break;
                            }
                            try {
                                int read = inputStream.read(bArr);
                                if (read > 0) {
                                    if (sb == null) {
                                        sb = new StringBuilder();
                                    }
                                    z4 = false;
                                    try {
                                        try {
                                            sb.append(new String(bArr, 0, read, "UTF-8"));
                                        } catch (Exception e2) {
                                            e = e2;
                                            yc4.g(e, true);
                                            z3 = z4;
                                            if (inputStream != null) {
                                            }
                                            if (z3) {
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        yc4.g(th, true);
                                        z3 = z4;
                                        if (inputStream != null) {
                                        }
                                        if (z3) {
                                        }
                                    }
                                } else {
                                    z4 = false;
                                    if (read == -1) {
                                        z3 = true;
                                    }
                                }
                            } catch (Exception e3) {
                                e = e3;
                                z4 = false;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            z4 = false;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    z4 = false;
                    sb = null;
                }
            } else {
                z3 = false;
                sb = null;
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th6) {
                    yc4.g(th6, true);
                }
            }
        }
        if (z3) {
            return null;
        }
        return sb.toString();
    }

    public static String d(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                Matcher matcher = o0.matcher(str);
                String group = matcher.find() ? matcher.group(1) : null;
                if (group != null) {
                    return group;
                }
            } catch (Exception e) {
                yc4.g(e, true);
                return null;
            }
        }
        return null;
    }

    public static String e(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = m0.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    private View getControlView() {
        return this.g0;
    }

    private View getProgressView() {
        return this.b0;
    }

    public final void b() {
        this.a.l0();
        AsyncTask asyncTask = this.S;
        if (asyncTask != null) {
            asyncTask.cancel(true);
            this.S = null;
        }
        this.b.stopLoading();
    }

    public final boolean f() {
        return this.V || this.a0;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x024b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x010c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(String str, TLRPC.Photo photo, Object obj, String str2, boolean z) {
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        AsyncTask asyncTask;
        a1d a1dVar;
        AnimatorSet animatorSet;
        String d = d(str);
        if (d == null) {
            d = d(str2);
        }
        this.P = -1;
        if (d != null || str == null) {
            str3 = null;
            str4 = null;
        } else {
            if (!str.endsWith(".mp4")) {
                try {
                    if (str2 != null) {
                        try {
                            Uri parse = Uri.parse(str2);
                            String queryParameter = parse.getQueryParameter("t");
                            if (queryParameter == null) {
                                queryParameter = parse.getQueryParameter("time_continue");
                            }
                            if (queryParameter != null) {
                                if (queryParameter.contains("m")) {
                                    String[] split = queryParameter.split("m");
                                    this.P = (Utilities.z(split[0]).intValue() * 60) + Utilities.z(split[1]).intValue();
                                } else {
                                    this.P = Utilities.z(queryParameter).intValue();
                                }
                            }
                        } catch (Exception e) {
                            yc4.g(e, true);
                        }
                    }
                    Matcher matcher = m0.matcher(str);
                    String group = matcher.find() ? matcher.group(1) : null;
                    if (group == null) {
                        group = null;
                    }
                    str4 = group;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    str4 = null;
                }
                if (str4 == null) {
                    try {
                        Matcher matcher2 = n0.matcher(str);
                        String group2 = matcher2.find() ? matcher2.group(3) : null;
                        if (group2 == null) {
                            group2 = null;
                        }
                        str8 = group2;
                    } catch (Exception e3) {
                        yc4.g(e3, true);
                    }
                    if (str8 == null) {
                        try {
                            Matcher matcher3 = p0.matcher(str);
                            String group3 = matcher3.find() ? matcher3.group(1) : null;
                            if (group3 == null) {
                                group3 = null;
                            }
                            str7 = group3;
                        } catch (Exception e4) {
                            yc4.g(e4, true);
                        }
                        if (str7 == null) {
                            try {
                                Matcher matcher4 = q0.matcher(str);
                                String group4 = matcher4.find() ? matcher4.group(1) : null;
                                if (group4 == null) {
                                    group4 = null;
                                }
                                str6 = group4;
                            } catch (Exception e5) {
                                yc4.g(e5, true);
                            }
                            if (str6 == null) {
                                try {
                                    Matcher matcher5 = r0.matcher(str);
                                    String group5 = matcher5.find() ? matcher5.group(1) : null;
                                    if (group5 == null) {
                                        group5 = null;
                                    }
                                    str5 = group5;
                                } catch (Exception e6) {
                                    yc4.g(e6, true);
                                }
                                if (str5 == null) {
                                    try {
                                        Matcher matcher6 = o0.matcher(str);
                                        String group6 = matcher6.find() ? matcher6.group(1) : null;
                                        if (group6 != null) {
                                            d = group6;
                                        }
                                    } catch (Exception e7) {
                                        yc4.g(e7, true);
                                    }
                                }
                                str3 = null;
                                this.x = false;
                                this.W = false;
                                this.s = z;
                                this.y = null;
                                this.F = null;
                                b();
                                this.N = false;
                                this.O = 1.0f;
                                asyncTask = this.S;
                                if (asyncTask != null) {
                                    asyncTask.cancel(true);
                                    this.S = null;
                                }
                                k();
                                o();
                                m();
                                n();
                                a1dVar = this.g0;
                                if (photo == null) {
                                    TLRPC.PhotoSize x = tc4.x(photo.sizes, 80, true, null, false);
                                    if (x != null) {
                                        a1dVar.a.Z(null, null, io5.i(x, photo), "80_80_b", null, 0L, null, obj, 1);
                                        this.Q = true;
                                    }
                                } else {
                                    this.Q = false;
                                }
                                animatorSet = this.f0;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    this.f0 = null;
                                }
                                a1dVar.c(0);
                                if (str4 != null) {
                                    this.H = str4;
                                    str4 = null;
                                }
                                if (str3 == null) {
                                    this.x = true;
                                    this.y = str3;
                                    this.E = "other";
                                    if (this.s) {
                                        i();
                                    }
                                    j(false, false);
                                    a1dVar.d(true, true);
                                } else {
                                    if (str4 != null) {
                                        d1d d1dVar = new d1d(this, str4);
                                        d1dVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                        this.S = d1dVar;
                                    } else if (str8 != null) {
                                        y0d y0dVar = new y0d(this, str8, (byte) 4);
                                        y0dVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                        this.S = y0dVar;
                                    } else if (d != null) {
                                        y0d y0dVar2 = new y0d(this, d, (byte) 1);
                                        y0dVar2.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                        this.S = y0dVar2;
                                        this.I = true;
                                    } else if (str7 != null) {
                                        y0d y0dVar3 = new y0d(this, str7, (byte) 0);
                                        y0dVar3.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                        this.S = y0dVar3;
                                    } else if (str6 != null) {
                                        y0d y0dVar4 = new y0d(this, str, (byte) 2);
                                        y0dVar4.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                        this.S = y0dVar4;
                                    } else if (str5 != null) {
                                        y0d y0dVar5 = new y0d(this, str5, (byte) 3);
                                        y0dVar5.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                        this.S = y0dVar5;
                                        this.I = true;
                                    }
                                    a1dVar.d(false, false);
                                    j(true, false);
                                }
                                if (str4 != null && str8 == null && d == null && str7 == null && str3 == null && str6 == null && str5 == null) {
                                    a1dVar.setVisibility(8);
                                    return false;
                                }
                                a1dVar.setVisibility(0);
                                return true;
                            }
                            str5 = null;
                            if (str5 == null) {
                            }
                            str3 = null;
                            this.x = false;
                            this.W = false;
                            this.s = z;
                            this.y = null;
                            this.F = null;
                            b();
                            this.N = false;
                            this.O = 1.0f;
                            asyncTask = this.S;
                            if (asyncTask != null) {
                            }
                            k();
                            o();
                            m();
                            n();
                            a1dVar = this.g0;
                            if (photo == null) {
                            }
                            animatorSet = this.f0;
                            if (animatorSet != null) {
                            }
                            a1dVar.c(0);
                            if (str4 != null) {
                            }
                            if (str3 == null) {
                            }
                            if (str4 != null) {
                            }
                            a1dVar.setVisibility(0);
                            return true;
                        }
                        str6 = null;
                        if (str6 == null) {
                        }
                        str5 = null;
                        if (str5 == null) {
                        }
                        str3 = null;
                        this.x = false;
                        this.W = false;
                        this.s = z;
                        this.y = null;
                        this.F = null;
                        b();
                        this.N = false;
                        this.O = 1.0f;
                        asyncTask = this.S;
                        if (asyncTask != null) {
                        }
                        k();
                        o();
                        m();
                        n();
                        a1dVar = this.g0;
                        if (photo == null) {
                        }
                        animatorSet = this.f0;
                        if (animatorSet != null) {
                        }
                        a1dVar.c(0);
                        if (str4 != null) {
                        }
                        if (str3 == null) {
                        }
                        if (str4 != null) {
                        }
                        a1dVar.setVisibility(0);
                        return true;
                    }
                    str7 = null;
                    if (str7 == null) {
                    }
                    str6 = null;
                    if (str6 == null) {
                    }
                    str5 = null;
                    if (str5 == null) {
                    }
                    str3 = null;
                    this.x = false;
                    this.W = false;
                    this.s = z;
                    this.y = null;
                    this.F = null;
                    b();
                    this.N = false;
                    this.O = 1.0f;
                    asyncTask = this.S;
                    if (asyncTask != null) {
                    }
                    k();
                    o();
                    m();
                    n();
                    a1dVar = this.g0;
                    if (photo == null) {
                    }
                    animatorSet = this.f0;
                    if (animatorSet != null) {
                    }
                    a1dVar.c(0);
                    if (str4 != null) {
                    }
                    if (str3 == null) {
                    }
                    if (str4 != null) {
                    }
                    a1dVar.setVisibility(0);
                    return true;
                }
                str8 = null;
                if (str8 == null) {
                }
                str7 = null;
                if (str7 == null) {
                }
                str6 = null;
                if (str6 == null) {
                }
                str5 = null;
                if (str5 == null) {
                }
                str3 = null;
                this.x = false;
                this.W = false;
                this.s = z;
                this.y = null;
                this.F = null;
                b();
                this.N = false;
                this.O = 1.0f;
                asyncTask = this.S;
                if (asyncTask != null) {
                }
                k();
                o();
                m();
                n();
                a1dVar = this.g0;
                if (photo == null) {
                }
                animatorSet = this.f0;
                if (animatorSet != null) {
                }
                a1dVar.c(0);
                if (str4 != null) {
                }
                if (str3 == null) {
                }
                if (str4 != null) {
                }
                a1dVar.setVisibility(0);
                return true;
            }
            str3 = str;
            str4 = null;
        }
        str8 = str4;
        str7 = str8;
        str6 = str7;
        str5 = str6;
        this.x = false;
        this.W = false;
        this.s = z;
        this.y = null;
        this.F = null;
        b();
        this.N = false;
        this.O = 1.0f;
        asyncTask = this.S;
        if (asyncTask != null) {
        }
        k();
        o();
        m();
        n();
        a1dVar = this.g0;
        if (photo == null) {
        }
        animatorSet = this.f0;
        if (animatorSet != null) {
        }
        a1dVar.c(0);
        if (str4 != null) {
        }
        if (str3 == null) {
        }
        if (str4 != null) {
        }
        a1dVar.setVisibility(0);
        return true;
    }

    public View getAspectRatioView() {
        return this.c;
    }

    public View getControlsView() {
        return this.g0;
    }

    public ImageView getTextureImageView() {
        return this.e;
    }

    public TextureView getTextureView() {
        return this.d;
    }

    public String getYoutubeId() {
        return this.H;
    }

    public final void h() {
        a1d a1dVar = this.g0;
        if (a1dVar.getParent() != this) {
            a1dVar.setVisibility(8);
        }
        this.w.e();
    }

    public final void i() {
        String str = this.y;
        if (str != null) {
            String str2 = this.F;
            bic bicVar = this.a;
            if (str2 != null) {
                bicVar.k0(Uri.parse(str), this.E, Uri.parse(this.F), this.G);
            } else {
                bicVar.i0(Uri.parse(str), this.E);
            }
            bicVar.t0(this.s);
            long U = bicVar.U();
            a1d a1dVar = this.g0;
            if (U != -9223372036854775807L) {
                a1dVar.b((int) (bicVar.U() / 1000));
            } else {
                a1dVar.b(0);
            }
            k();
            o();
            m();
            a1dVar.invalidate();
            if (this.P != -1) {
                bicVar.p0(r8 * 1000, false);
            }
        }
    }

    public final void j(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.b0;
        if (!z2) {
            radialProgressView.setAlpha(z ? 1.0f : 0.0f);
            return;
        }
        AnimatorSet animatorSet = this.f0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f0 = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView, "alpha", z ? 1.0f : 0.0f));
        this.f0.setDuration(150L);
        this.f0.addListener(new uwc(this, (byte) 1));
        this.f0.start();
    }

    public final void k() {
        b74 b74Var = this.a.d;
        ImageView imageView = this.c0;
        if (b74Var == null || this.V) {
            imageView.setVisibility(8);
            return;
        }
        imageView.setVisibility(0);
        if (this.U) {
            imageView.setImageResource(R.drawable.ic_outfullscreen);
            imageView.setLayoutParams(que.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 1.0f));
        } else {
            imageView.setImageResource(R.drawable.ic_gofullscreen);
            imageView.setLayoutParams(que.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 5.0f));
        }
    }

    public final void l(boolean z) {
        ViewGroup viewGroup;
        TextureView textureView = this.d;
        if (textureView == null) {
            return;
        }
        k();
        ViewGroup viewGroup2 = this.f;
        de8 de8Var = this.c;
        if (viewGroup2 != null) {
            if (this.U) {
                ViewGroup viewGroup3 = (ViewGroup) de8Var.getParent();
                if (viewGroup3 != null) {
                    viewGroup3.removeView(de8Var);
                }
            } else {
                ViewGroup viewGroup4 = (ViewGroup) de8Var.getParent();
                if (viewGroup4 != this) {
                    if (viewGroup4 != null) {
                        viewGroup4.removeView(de8Var);
                    }
                    addView(de8Var, 0);
                }
            }
            this.w.b(this.g0, this.U, de8Var.getAspectRatio(), de8Var.getVideoRotation(), z);
            return;
        }
        this.T = true;
        if (!this.U) {
            if (viewGroup2 != null) {
                viewGroup2.addView(textureView);
            } else {
                de8Var.addView(textureView);
            }
        }
        boolean z2 = this.U;
        a1d a1dVar = this.g0;
        if (z2) {
            ViewGroup viewGroup5 = (ViewGroup) a1dVar.getParent();
            if (viewGroup5 != null) {
                viewGroup5.removeView(a1dVar);
            }
        } else {
            ViewGroup viewGroup6 = (ViewGroup) a1dVar.getParent();
            if (viewGroup6 != this) {
                if (viewGroup6 != null) {
                    viewGroup6.removeView(a1dVar);
                }
                if (viewGroup2 != null) {
                    viewGroup2.addView(a1dVar);
                } else {
                    addView(a1dVar, 1);
                }
            }
        }
        TextureView b = this.w.b(this.g0, this.U, de8Var.getAspectRatio(), de8Var.getVideoRotation(), z);
        this.n = b;
        b.setVisibility(4);
        if (this.U && this.n != null && (viewGroup = (ViewGroup) textureView.getParent()) != null) {
            viewGroup.removeView(textureView);
        }
        int i = a1d.J;
        a1dVar.a();
    }

    public final void m() {
        ImageView imageView = this.e0;
        if (imageView == null) {
            return;
        }
        imageView.setImageResource(this.V ? R.drawable.ic_goinline : R.drawable.ic_outinline);
        imageView.setVisibility(this.a.d != null ? 0 : 8);
        if (this.V) {
            imageView.setLayoutParams(que.e(40, 40, 53));
        } else {
            imageView.setLayoutParams(que.e(56, 50, 53));
        }
    }

    public final void n() {
        a1d a1dVar = this.g0;
        int i = a1d.J;
        a1dVar.a();
        gl.r(this.j0);
        if (this.a.c0()) {
            this.d0.setImageResource(this.V ? R.drawable.ic_pauseinline : R.drawable.ic_pause);
            gl.e3(this.j0, 500L);
            if (this.K) {
                return;
            }
            AudioManager audioManager = (AudioManager) a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
            this.K = true;
            audioManager.requestAudioFocus(this, 3, 1);
            return;
        }
        boolean z = this.W;
        ImageView imageView = this.d0;
        boolean z2 = this.V;
        if (z) {
            imageView.setImageResource(z2 ? R.drawable.ic_againinline : R.drawable.ic_again);
        } else {
            imageView.setImageResource(z2 ? R.drawable.ic_playinline : R.drawable.ic_play);
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        gl.d3(new puc(this, i, (byte) 3));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - gl.M(10.0f), this.R);
    }

    @Override // zhc
    public final void onError(bic bicVar, Exception exc) {
        yc4.g(exc, true);
        h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        de8 de8Var = this.c;
        int measuredWidth = (i5 - de8Var.getMeasuredWidth()) / 2;
        int i6 = i4 - i2;
        int M = ((i6 - gl.M(10.0f)) - de8Var.getMeasuredHeight()) / 2;
        de8Var.layout(measuredWidth, M, de8Var.getMeasuredWidth() + measuredWidth, de8Var.getMeasuredHeight() + M);
        a1d a1dVar = this.g0;
        if (a1dVar.getParent() == this) {
            a1dVar.layout(0, 0, a1dVar.getMeasuredWidth(), a1dVar.getMeasuredHeight());
        }
        RadialProgressView radialProgressView = this.b0;
        int measuredWidth2 = (i5 - radialProgressView.getMeasuredWidth()) / 2;
        int measuredHeight = (i6 - radialProgressView.getMeasuredHeight()) / 2;
        radialProgressView.layout(measuredWidth2, measuredHeight, radialProgressView.getMeasuredWidth() + measuredWidth2, radialProgressView.getMeasuredHeight() + measuredHeight);
        a1dVar.a.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - gl.M(10.0f));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2 - gl.M(10.0f), TLObject.FLAG_30));
        a1d a1dVar = this.g0;
        if (a1dVar.getParent() == this) {
            a1dVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        this.b0.measure(View.MeasureSpec.makeMeasureSpec(gl.M(44.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(44.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }

    @Override // zhc
    public final void onRenderedFirstFrame() {
        this.N = true;
        this.M = System.currentTimeMillis();
        this.g0.invalidate();
    }

    @Override // zhc
    public final void onStateChanged(boolean z, int i) {
        a1d a1dVar = this.g0;
        bic bicVar = this.a;
        if (i != 2) {
            if (bicVar.U() != -9223372036854775807L) {
                a1dVar.b((int) (bicVar.U() / 1000));
            } else {
                a1dVar.b(0);
            }
        }
        b1d b1dVar = this.w;
        if (i == 4 || i == 1 || !bicVar.c0()) {
            b1dVar.g(this, false);
        } else {
            b1dVar.g(this, true);
        }
        if (bicVar.c0() && i != 4) {
            n();
            return;
        }
        if (i == 4) {
            this.W = true;
            bicVar.f0();
            bicVar.p0(0L, false);
            n();
            a1dVar.d(true, true);
        }
    }

    @Override // zhc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (this.T) {
            this.T = false;
            if (this.U || this.V) {
                if (this.V) {
                    this.r = (byte) 1;
                }
                this.n.setSurfaceTexture(surfaceTexture);
                this.n.setSurfaceTextureListener(this.k0);
                this.n.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    @Override // zhc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        if (this.r == 2) {
            ImageView imageView = this.e;
            if (imageView != null) {
                imageView.setVisibility(4);
                imageView.setImageDrawable(null);
                Bitmap bitmap = this.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.h = null;
                }
            }
            this.a0 = false;
            int i = this.h0;
            int i2 = this.i0;
            this.c.getVideoRotation();
            this.w.f(this.g0, false, i, i2, this.J);
            this.r = (byte) 0;
        }
    }

    @Override // zhc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        de8 de8Var = this.c;
        if (de8Var != null) {
            float f2 = i * f;
            this.h0 = (int) f2;
            this.i0 = i2;
            float f3 = i2 == 0 ? 1.0f : f2 / i2;
            de8Var.a(f3, 0);
            if (this.U) {
                this.w.d(f3);
            }
        }
    }

    @Override // zhc
    public final void onRenderedFirstFrame(tj tjVar) {
    }

    public final void o() {
    }

    @Override // zhc
    public final void onSeekFinished(tj tjVar) {
    }

    @Override // zhc
    public final void onSeekStarted(tj tjVar) {
    }
}
