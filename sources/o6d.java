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
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgressView;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class o6d extends ViewGroup implements zmc, AudioManager.OnAudioFocusChangeListener {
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
    public final bnc a;
    public boolean a0;
    public final c98 b;
    public final RadialProgressView b0;
    public final ni8 c;
    public final ImageView c0;
    public final TextureView d;
    public final ImageView d0;
    public final ImageView e;
    public final ImageView e0;
    public final ViewGroup f;
    public AnimatorSet f0;
    public final k6d g0;
    public Bitmap h;
    public int h0;
    public int i0;
    public final h6d j0;
    public final aw5 k0;
    public final h6d l0;
    public TextureView n;
    public byte r;
    public boolean s;
    public final l6d w;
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

    public o6d(Activity activity, boolean z, l6d l6dVar) {
        super(activity);
        final byte b = 1;
        this.J = true;
        Paint paint = new Paint();
        this.R = paint;
        final byte b2 = 0;
        this.j0 = new h6d(this, b2);
        this.k0 = new aw5(this, (byte) 6);
        this.l0 = new h6d(this, b);
        setWillNotDraw(false);
        this.w = l6dVar;
        paint.setColor(-16777216);
        ni8 ni8Var = new ni8((byte) 1, activity, this);
        this.c = ni8Var;
        addView(ni8Var, j0f.e(-1, -1, 17));
        c98 c98Var = new c98(activity, activity);
        this.b = c98Var;
        final t0c t0cVar = new t0c(this, (byte) 19);
        c98Var.addJavascriptInterface(new Object(t0cVar) { // from class: org.telegram.ui.Components.WebPlayerView$JavaScriptInterface
            public final t0c a;

            {
                this.a = t0cVar;
            }

            @JavascriptInterface
            public void returnResultToJava(String str) {
                o6d o6dVar = (o6d) this.a.b;
                AsyncTask asyncTask = o6dVar.S;
                if (asyncTask == null || asyncTask.isCancelled()) {
                    return;
                }
                AsyncTask asyncTask2 = o6dVar.S;
                if (asyncTask2 instanceof n6d) {
                    n6d n6dVar = (n6d) asyncTask2;
                    int i = n6d.f;
                    String[] strArr = n6dVar.c;
                    strArr[0] = strArr[0].replace(n6dVar.d, "/signature/" + str);
                    n6dVar.b.countDown();
                }
            }
        }, "JavaScriptInterface");
        WebSettings settings = c98Var.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDefaultTextEncodingName("utf-8");
        ViewGroup h = l6dVar.h();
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
            ni8Var.addView(textureView, j0f.e(-1, -1, 17));
        }
        bnc bncVar = new bnc();
        this.a = bncVar;
        bncVar.K = this;
        bncVar.z0(textureView);
        k6d k6dVar = new k6d(this, activity);
        this.g0 = k6dVar;
        if (h != null) {
            h.addView(k6dVar);
        } else {
            addView(k6dVar, j0f.c(-1.0f, -1));
        }
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.b0 = radialProgressView;
        radialProgressView.setProgressColor(-1);
        addView(radialProgressView, j0f.e(48, 48, 17));
        ImageView imageView2 = new ImageView(activity);
        this.c0 = imageView2;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        k6dVar.addView(imageView2, j0f.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 5.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: g6d
            public final /* synthetic */ o6d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                o6d o6dVar = this.b;
                switch (b3) {
                    case 0:
                        if (o6dVar.x && !o6dVar.T && !o6dVar.a0 && o6dVar.N) {
                            o6dVar.U = !o6dVar.U;
                            o6dVar.l(true);
                            break;
                        }
                        break;
                    case 1:
                        bnc bncVar2 = o6dVar.a;
                        if (o6dVar.x && o6dVar.y != null) {
                            if (bncVar2.d == null) {
                                o6dVar.i();
                            }
                            if (bncVar2.c0()) {
                                bncVar2.f0();
                            } else {
                                o6dVar.W = false;
                                bncVar2.g0();
                            }
                            o6dVar.n();
                            break;
                        }
                        break;
                    default:
                        ViewGroup viewGroup = o6dVar.f;
                        boolean z2 = o6dVar.J;
                        l6d l6dVar2 = o6dVar.w;
                        k6d k6dVar2 = o6dVar.g0;
                        ni8 ni8Var2 = o6dVar.c;
                        TextureView textureView2 = o6dVar.d;
                        if (textureView2 != null && l6dVar2.i() && !o6dVar.T && !o6dVar.a0 && o6dVar.N) {
                            o6dVar.a0 = true;
                            if (!o6dVar.V) {
                                o6dVar.U = false;
                                l6dVar2.a(true, o6dVar.l0, ni8Var2.getAspectRatio(), z2);
                                break;
                            } else {
                                ViewGroup viewGroup2 = (ViewGroup) ni8Var2.getParent();
                                if (viewGroup2 != o6dVar) {
                                    if (viewGroup2 != null) {
                                        viewGroup2.removeView(ni8Var2);
                                    }
                                    o6dVar.addView(ni8Var2, 0, j0f.e(-1, -1, 17));
                                    ni8Var2.measure(View.MeasureSpec.makeMeasureSpec(o6dVar.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(o6dVar.getMeasuredHeight() - pl.M(10.0f), TLObject.FLAG_30));
                                }
                                Bitmap bitmap = o6dVar.h;
                                if (bitmap != null) {
                                    bitmap.recycle();
                                    o6dVar.h = null;
                                }
                                o6dVar.T = true;
                                o6dVar.V = false;
                                o6dVar.n();
                                o6dVar.o();
                                o6dVar.k();
                                o6dVar.m();
                                textureView2.setVisibility(4);
                                if (viewGroup != null) {
                                    viewGroup.addView(textureView2);
                                } else {
                                    ni8Var2.addView(textureView2);
                                }
                                ViewGroup viewGroup3 = (ViewGroup) k6dVar2.getParent();
                                if (viewGroup3 != o6dVar) {
                                    if (viewGroup3 != null) {
                                        viewGroup3.removeView(k6dVar2);
                                    }
                                    if (viewGroup != null) {
                                        viewGroup.addView(k6dVar2);
                                    } else {
                                        o6dVar.addView(k6dVar2, 1);
                                    }
                                }
                                k6dVar2.d(false, false);
                                l6dVar2.a(false, null, ni8Var2.getAspectRatio(), z2);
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
        k6dVar.addView(imageView3, j0f.e(48, 48, 17));
        imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: g6d
            public final /* synthetic */ o6d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                o6d o6dVar = this.b;
                switch (b3) {
                    case 0:
                        if (o6dVar.x && !o6dVar.T && !o6dVar.a0 && o6dVar.N) {
                            o6dVar.U = !o6dVar.U;
                            o6dVar.l(true);
                            break;
                        }
                        break;
                    case 1:
                        bnc bncVar2 = o6dVar.a;
                        if (o6dVar.x && o6dVar.y != null) {
                            if (bncVar2.d == null) {
                                o6dVar.i();
                            }
                            if (bncVar2.c0()) {
                                bncVar2.f0();
                            } else {
                                o6dVar.W = false;
                                bncVar2.g0();
                            }
                            o6dVar.n();
                            break;
                        }
                        break;
                    default:
                        ViewGroup viewGroup = o6dVar.f;
                        boolean z2 = o6dVar.J;
                        l6d l6dVar2 = o6dVar.w;
                        k6d k6dVar2 = o6dVar.g0;
                        ni8 ni8Var2 = o6dVar.c;
                        TextureView textureView2 = o6dVar.d;
                        if (textureView2 != null && l6dVar2.i() && !o6dVar.T && !o6dVar.a0 && o6dVar.N) {
                            o6dVar.a0 = true;
                            if (!o6dVar.V) {
                                o6dVar.U = false;
                                l6dVar2.a(true, o6dVar.l0, ni8Var2.getAspectRatio(), z2);
                                break;
                            } else {
                                ViewGroup viewGroup2 = (ViewGroup) ni8Var2.getParent();
                                if (viewGroup2 != o6dVar) {
                                    if (viewGroup2 != null) {
                                        viewGroup2.removeView(ni8Var2);
                                    }
                                    o6dVar.addView(ni8Var2, 0, j0f.e(-1, -1, 17));
                                    ni8Var2.measure(View.MeasureSpec.makeMeasureSpec(o6dVar.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(o6dVar.getMeasuredHeight() - pl.M(10.0f), TLObject.FLAG_30));
                                }
                                Bitmap bitmap = o6dVar.h;
                                if (bitmap != null) {
                                    bitmap.recycle();
                                    o6dVar.h = null;
                                }
                                o6dVar.T = true;
                                o6dVar.V = false;
                                o6dVar.n();
                                o6dVar.o();
                                o6dVar.k();
                                o6dVar.m();
                                textureView2.setVisibility(4);
                                if (viewGroup != null) {
                                    viewGroup.addView(textureView2);
                                } else {
                                    ni8Var2.addView(textureView2);
                                }
                                ViewGroup viewGroup3 = (ViewGroup) k6dVar2.getParent();
                                if (viewGroup3 != o6dVar) {
                                    if (viewGroup3 != null) {
                                        viewGroup3.removeView(k6dVar2);
                                    }
                                    if (viewGroup != null) {
                                        viewGroup.addView(k6dVar2);
                                    } else {
                                        o6dVar.addView(k6dVar2, 1);
                                    }
                                }
                                k6dVar2.d(false, false);
                                l6dVar2.a(false, null, ni8Var2.getAspectRatio(), z2);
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
            k6dVar.addView(imageView4, j0f.e(56, 48, 53));
            final byte b3 = 2;
            imageView4.setOnClickListener(new View.OnClickListener(this) { // from class: g6d
                public final /* synthetic */ o6d b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    o6d o6dVar = this.b;
                    switch (b32) {
                        case 0:
                            if (o6dVar.x && !o6dVar.T && !o6dVar.a0 && o6dVar.N) {
                                o6dVar.U = !o6dVar.U;
                                o6dVar.l(true);
                                break;
                            }
                            break;
                        case 1:
                            bnc bncVar2 = o6dVar.a;
                            if (o6dVar.x && o6dVar.y != null) {
                                if (bncVar2.d == null) {
                                    o6dVar.i();
                                }
                                if (bncVar2.c0()) {
                                    bncVar2.f0();
                                } else {
                                    o6dVar.W = false;
                                    bncVar2.g0();
                                }
                                o6dVar.n();
                                break;
                            }
                            break;
                        default:
                            ViewGroup viewGroup = o6dVar.f;
                            boolean z2 = o6dVar.J;
                            l6d l6dVar2 = o6dVar.w;
                            k6d k6dVar2 = o6dVar.g0;
                            ni8 ni8Var2 = o6dVar.c;
                            TextureView textureView2 = o6dVar.d;
                            if (textureView2 != null && l6dVar2.i() && !o6dVar.T && !o6dVar.a0 && o6dVar.N) {
                                o6dVar.a0 = true;
                                if (!o6dVar.V) {
                                    o6dVar.U = false;
                                    l6dVar2.a(true, o6dVar.l0, ni8Var2.getAspectRatio(), z2);
                                    break;
                                } else {
                                    ViewGroup viewGroup2 = (ViewGroup) ni8Var2.getParent();
                                    if (viewGroup2 != o6dVar) {
                                        if (viewGroup2 != null) {
                                            viewGroup2.removeView(ni8Var2);
                                        }
                                        o6dVar.addView(ni8Var2, 0, j0f.e(-1, -1, 17));
                                        ni8Var2.measure(View.MeasureSpec.makeMeasureSpec(o6dVar.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(o6dVar.getMeasuredHeight() - pl.M(10.0f), TLObject.FLAG_30));
                                    }
                                    Bitmap bitmap = o6dVar.h;
                                    if (bitmap != null) {
                                        bitmap.recycle();
                                        o6dVar.h = null;
                                    }
                                    o6dVar.T = true;
                                    o6dVar.V = false;
                                    o6dVar.n();
                                    o6dVar.o();
                                    o6dVar.k();
                                    o6dVar.m();
                                    textureView2.setVisibility(4);
                                    if (viewGroup != null) {
                                        viewGroup.addView(textureView2);
                                    } else {
                                        ni8Var2.addView(textureView2);
                                    }
                                    ViewGroup viewGroup3 = (ViewGroup) k6dVar2.getParent();
                                    if (viewGroup3 != o6dVar) {
                                        if (viewGroup3 != null) {
                                            viewGroup3.removeView(k6dVar2);
                                        }
                                        if (viewGroup != null) {
                                            viewGroup.addView(k6dVar2);
                                        } else {
                                            o6dVar.addView(k6dVar2, 1);
                                        }
                                    }
                                    k6dVar2.d(false, false);
                                    l6dVar2.a(false, null, ni8Var2.getAspectRatio(), z2);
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
                ef4.g(e, true);
            }
        }
        try {
            Matcher matcher2 = p0.matcher(str);
        } catch (Exception e2) {
            ef4.g(e2, true);
        }
        try {
            Matcher matcher3 = r0.matcher(str);
        } catch (Exception e3) {
            ef4.g(e3, true);
        }
        try {
            Matcher matcher4 = n0.matcher(str);
        } catch (Exception e4) {
            ef4.g(e4, true);
        }
        try {
            Matcher matcher5 = q0.matcher(str);
        } catch (Exception e5) {
            ef4.g(e5, true);
        }
        try {
            Matcher matcher6 = o0.matcher(str);
            return (matcher6.find() ? matcher6.group(1) : null) != null;
        } catch (Exception e6) {
            ef4.g(e6, true);
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x00b6, code lost:
    
        r6 = r10;
        r10 = r10.getInputStream();
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x00b9, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x00ba, code lost:
    
        r5 = r10;
        r10 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0131, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0090, code lost:
    
        if (r12 == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00bd, code lost:
    
        r10 = r6.getInputStream();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c1, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0139, code lost:
    
        if (r6 != null) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x013b, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x013e, code lost:
    
        if (r11 != false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0148, code lost:
    
        if (r10 != null) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x014d, code lost:
    
        r11 = new byte[32768];
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x014f, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0154, code lost:
    
        if (r9.isCancelled() == false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0156, code lost:
    
        r3 = r10.read(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x015a, code lost:
    
        if (r3 > 0) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x015c, code lost:
    
        if (r12 == null) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x015e, code lost:
    
        r12 = new java.lang.StringBuilder();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0164, code lost:
    
        r12.append(new java.lang.String(r11, 0, r3, "UTF-8"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0170, code lost:
    
        if (r3 == (-1)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0172, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0182, code lost:
    
        if (r10 != null) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0194, code lost:
    
        return r12.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0184, code lost:
    
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0188, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0189, code lost:
    
        ef4.g(r9, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0174, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0175, code lost:
    
        ef4.g(r9, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0179, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x017d, code lost:
    
        ef4.g(r9, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x017b, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x017c, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0181, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0140, code lost:
    
        r6.getResponseCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0144, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0145, code lost:
    
        ef4.g(r11, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x013d, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x018d, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0092, code lost:
    
        r10 = new java.util.zip.GZIPInputStream(r6.getInputStream());
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x009c, code lost:
    
        r10 = r3.openConnection();
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x00a2, code lost:
    
        if ((r10 instanceof java.net.HttpURLConnection) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x00a4, code lost:
    
        r10 = (java.net.HttpURLConnection) r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x00a6, code lost:
    
        r10.setInstanceFollowRedirects(false);
        r10.setConnectTimeout(5000);
        r10.setReadTimeout(5000);
        r10.connect();
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0184 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String c(AsyncTask asyncTask, String str, HashMap hashMap, boolean z) {
        HttpURLConnection httpURLConnection;
        boolean z2 = false;
        try {
            URL url = new URL(str);
            String str2 = null;
            httpURLConnection = null;
            int i = 0;
            while (true) {
                try {
                    if (!kr5.G(url)) {
                        break;
                    }
                    URLConnection openConnection = url.openConnection();
                    if (!(openConnection instanceof HttpURLConnection)) {
                        break;
                    }
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) openConnection;
                    try {
                        httpURLConnection2.setInstanceFollowRedirects(false);
                        httpURLConnection2.addRequestProperty("User-Agent", "Mozilla/5.0 (X11; Linux x86_64; rv:10.0) Gecko/20150101 Firefox/47.0 (Chrome)");
                        if (z) {
                            httpURLConnection2.addRequestProperty("Accept-Encoding", "gzip, deflate");
                        }
                        httpURLConnection2.addRequestProperty("Accept-Language", "en-us,en;q=0.5");
                        httpURLConnection2.addRequestProperty("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
                        httpURLConnection2.addRequestProperty("Accept-Charset", "ISO-8859-1,utf-8;q=0.7,*;q=0.7");
                        if (str2 != null) {
                            httpURLConnection2.setRequestProperty("Cookie", str2);
                        }
                        if (hashMap != null) {
                            for (Map.Entry entry : hashMap.entrySet()) {
                                httpURLConnection2.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                            }
                        }
                        httpURLConnection2.setConnectTimeout(5000);
                        httpURLConnection2.setReadTimeout(5000);
                        int responseCode = httpURLConnection2.getResponseCode();
                        if (responseCode != 302 && responseCode != 301 && responseCode != 303 && responseCode != 307 && responseCode != 308) {
                            break;
                        }
                        i++;
                        if (i > 5) {
                            httpURLConnection2.disconnect();
                            return null;
                        }
                        String headerField = httpURLConnection2.getHeaderField("Location");
                        String headerField2 = httpURLConnection2.getHeaderField("Set-Cookie");
                        httpURLConnection2.disconnect();
                        if (TextUtils.isEmpty(headerField)) {
                            break;
                        }
                        URL url2 = new URL(url, headerField);
                        if (!url.getHost().equalsIgnoreCase(url2.getHost())) {
                            str2 = null;
                        } else if (headerField2 != null) {
                            str2 = headerField2;
                        }
                        httpURLConnection = httpURLConnection2;
                        url = url2;
                    } catch (Throwable th) {
                        th = th;
                        httpURLConnection = httpURLConnection2;
                        boolean z3 = th instanceof SocketTimeoutException ? false : false;
                        ef4.g(th, true);
                        InputStream inputStream = null;
                        httpURLConnection2 = httpURLConnection;
                        if (!z3) {
                        }
                        if (!z2) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
        }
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
                ef4.g(e, true);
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
        k6d k6dVar;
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
                            ef4.g(e, true);
                        }
                    }
                    Matcher matcher = m0.matcher(str);
                    String group = matcher.find() ? matcher.group(1) : null;
                    if (group == null) {
                        group = null;
                    }
                    str4 = group;
                } catch (Exception e2) {
                    ef4.g(e2, true);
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
                        ef4.g(e3, true);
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
                            ef4.g(e4, true);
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
                                ef4.g(e5, true);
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
                                    ef4.g(e6, true);
                                }
                                if (str5 == null) {
                                    try {
                                        Matcher matcher6 = o0.matcher(str);
                                        String group6 = matcher6.find() ? matcher6.group(1) : null;
                                        if (group6 != null) {
                                            d = group6;
                                        }
                                    } catch (Exception e7) {
                                        ef4.g(e7, true);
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
                                k6dVar = this.g0;
                                if (photo == null) {
                                    TLRPC.PhotoSize x = ze4.x(photo.sizes, 80, true, null, false);
                                    if (x != null) {
                                        k6dVar.a.Z(null, null, lr5.i(x, photo), "80_80_b", null, 0L, null, obj, 1);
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
                                k6dVar.c(0);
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
                                    k6dVar.d(true, true);
                                } else {
                                    if (str4 != null) {
                                        n6d n6dVar = new n6d(this, str4);
                                        n6dVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                        this.S = n6dVar;
                                    } else if (str8 != null) {
                                        i6d i6dVar = new i6d(this, str8, (byte) 4);
                                        i6dVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                        this.S = i6dVar;
                                    } else if (d != null) {
                                        i6d i6dVar2 = new i6d(this, d, (byte) 1);
                                        i6dVar2.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                        this.S = i6dVar2;
                                        this.I = true;
                                    } else if (str7 != null) {
                                        i6d i6dVar3 = new i6d(this, str7, (byte) 0);
                                        i6dVar3.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                        this.S = i6dVar3;
                                    } else if (str6 != null) {
                                        i6d i6dVar4 = new i6d(this, str, (byte) 2);
                                        i6dVar4.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                        this.S = i6dVar4;
                                    } else if (str5 != null) {
                                        i6d i6dVar5 = new i6d(this, str5, (byte) 3);
                                        i6dVar5.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                        this.S = i6dVar5;
                                        this.I = true;
                                    }
                                    k6dVar.d(false, false);
                                    j(true, false);
                                }
                                if (str4 != null && str8 == null && d == null && str7 == null && str3 == null && str6 == null && str5 == null) {
                                    k6dVar.setVisibility(8);
                                    return false;
                                }
                                k6dVar.setVisibility(0);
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
                            k6dVar = this.g0;
                            if (photo == null) {
                            }
                            animatorSet = this.f0;
                            if (animatorSet != null) {
                            }
                            k6dVar.c(0);
                            if (str4 != null) {
                            }
                            if (str3 == null) {
                            }
                            if (str4 != null) {
                            }
                            k6dVar.setVisibility(0);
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
                        k6dVar = this.g0;
                        if (photo == null) {
                        }
                        animatorSet = this.f0;
                        if (animatorSet != null) {
                        }
                        k6dVar.c(0);
                        if (str4 != null) {
                        }
                        if (str3 == null) {
                        }
                        if (str4 != null) {
                        }
                        k6dVar.setVisibility(0);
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
                    k6dVar = this.g0;
                    if (photo == null) {
                    }
                    animatorSet = this.f0;
                    if (animatorSet != null) {
                    }
                    k6dVar.c(0);
                    if (str4 != null) {
                    }
                    if (str3 == null) {
                    }
                    if (str4 != null) {
                    }
                    k6dVar.setVisibility(0);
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
                k6dVar = this.g0;
                if (photo == null) {
                }
                animatorSet = this.f0;
                if (animatorSet != null) {
                }
                k6dVar.c(0);
                if (str4 != null) {
                }
                if (str3 == null) {
                }
                if (str4 != null) {
                }
                k6dVar.setVisibility(0);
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
        k6dVar = this.g0;
        if (photo == null) {
        }
        animatorSet = this.f0;
        if (animatorSet != null) {
        }
        k6dVar.c(0);
        if (str4 != null) {
        }
        if (str3 == null) {
        }
        if (str4 != null) {
        }
        k6dVar.setVisibility(0);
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
        k6d k6dVar = this.g0;
        if (k6dVar.getParent() != this) {
            k6dVar.setVisibility(8);
        }
        this.w.e();
    }

    public final void i() {
        String str = this.y;
        if (str != null) {
            String str2 = this.F;
            bnc bncVar = this.a;
            if (str2 != null) {
                bncVar.k0(Uri.parse(str), this.E, Uri.parse(this.F), this.G);
            } else {
                bncVar.i0(Uri.parse(str), this.E);
            }
            bncVar.t0(this.s);
            long U = bncVar.U();
            k6d k6dVar = this.g0;
            if (U != -9223372036854775807L) {
                k6dVar.b((int) (bncVar.U() / 1000));
            } else {
                k6dVar.b(0);
            }
            k();
            o();
            m();
            k6dVar.invalidate();
            if (this.P != -1) {
                bncVar.p0(r8 * 1000, false);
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
        this.f0.addListener(new qwc(this, (byte) 7));
        this.f0.start();
    }

    public final void k() {
        t84 t84Var = this.a.d;
        ImageView imageView = this.c0;
        if (t84Var == null || this.V) {
            imageView.setVisibility(8);
            return;
        }
        imageView.setVisibility(0);
        if (this.U) {
            imageView.setImageResource(R.drawable.ic_outfullscreen);
            imageView.setLayoutParams(j0f.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 1.0f));
        } else {
            imageView.setImageResource(R.drawable.ic_gofullscreen);
            imageView.setLayoutParams(j0f.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 5.0f));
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
        ni8 ni8Var = this.c;
        if (viewGroup2 != null) {
            if (this.U) {
                ViewGroup viewGroup3 = (ViewGroup) ni8Var.getParent();
                if (viewGroup3 != null) {
                    viewGroup3.removeView(ni8Var);
                }
            } else {
                ViewGroup viewGroup4 = (ViewGroup) ni8Var.getParent();
                if (viewGroup4 != this) {
                    if (viewGroup4 != null) {
                        viewGroup4.removeView(ni8Var);
                    }
                    addView(ni8Var, 0);
                }
            }
            this.w.b(this.g0, this.U, ni8Var.getAspectRatio(), ni8Var.getVideoRotation(), z);
            return;
        }
        this.T = true;
        if (!this.U) {
            if (viewGroup2 != null) {
                viewGroup2.addView(textureView);
            } else {
                ni8Var.addView(textureView);
            }
        }
        boolean z2 = this.U;
        k6d k6dVar = this.g0;
        if (z2) {
            ViewGroup viewGroup5 = (ViewGroup) k6dVar.getParent();
            if (viewGroup5 != null) {
                viewGroup5.removeView(k6dVar);
            }
        } else {
            ViewGroup viewGroup6 = (ViewGroup) k6dVar.getParent();
            if (viewGroup6 != this) {
                if (viewGroup6 != null) {
                    viewGroup6.removeView(k6dVar);
                }
                if (viewGroup2 != null) {
                    viewGroup2.addView(k6dVar);
                } else {
                    addView(k6dVar, 1);
                }
            }
        }
        TextureView b = this.w.b(this.g0, this.U, ni8Var.getAspectRatio(), ni8Var.getVideoRotation(), z);
        this.n = b;
        b.setVisibility(4);
        if (this.U && this.n != null && (viewGroup = (ViewGroup) textureView.getParent()) != null) {
            viewGroup.removeView(textureView);
        }
        int i = k6d.J;
        k6dVar.a();
    }

    public final void m() {
        ImageView imageView = this.e0;
        if (imageView == null) {
            return;
        }
        imageView.setImageResource(this.V ? R.drawable.ic_goinline : R.drawable.ic_outinline);
        imageView.setVisibility(this.a.d != null ? 0 : 8);
        if (this.V) {
            imageView.setLayoutParams(j0f.e(40, 40, 53));
        } else {
            imageView.setLayoutParams(j0f.e(56, 50, 53));
        }
    }

    public final void n() {
        k6d k6dVar = this.g0;
        int i = k6d.J;
        k6dVar.a();
        pl.r(this.j0);
        if (this.a.c0()) {
            this.d0.setImageResource(this.V ? R.drawable.ic_pauseinline : R.drawable.ic_pause);
            pl.f3(this.j0, 500L);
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
        pl.e3(new eqc(this, i, (byte) 7));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - pl.M(10.0f), this.R);
    }

    @Override // zmc
    public final void onError(bnc bncVar, Exception exc) {
        ef4.g(exc, true);
        h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        ni8 ni8Var = this.c;
        int measuredWidth = (i5 - ni8Var.getMeasuredWidth()) / 2;
        int i6 = i4 - i2;
        int M = ((i6 - pl.M(10.0f)) - ni8Var.getMeasuredHeight()) / 2;
        ni8Var.layout(measuredWidth, M, ni8Var.getMeasuredWidth() + measuredWidth, ni8Var.getMeasuredHeight() + M);
        k6d k6dVar = this.g0;
        if (k6dVar.getParent() == this) {
            k6dVar.layout(0, 0, k6dVar.getMeasuredWidth(), k6dVar.getMeasuredHeight());
        }
        RadialProgressView radialProgressView = this.b0;
        int measuredWidth2 = (i5 - radialProgressView.getMeasuredWidth()) / 2;
        int measuredHeight = (i6 - radialProgressView.getMeasuredHeight()) / 2;
        radialProgressView.layout(measuredWidth2, measuredHeight, radialProgressView.getMeasuredWidth() + measuredWidth2, radialProgressView.getMeasuredHeight() + measuredHeight);
        k6dVar.a.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - pl.M(10.0f));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2 - pl.M(10.0f), TLObject.FLAG_30));
        k6d k6dVar = this.g0;
        if (k6dVar.getParent() == this) {
            k6dVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        this.b0.measure(View.MeasureSpec.makeMeasureSpec(pl.M(44.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(44.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }

    @Override // zmc
    public final void onRenderedFirstFrame() {
        this.N = true;
        this.M = System.currentTimeMillis();
        this.g0.invalidate();
    }

    @Override // zmc
    public final void onStateChanged(boolean z, int i) {
        k6d k6dVar = this.g0;
        bnc bncVar = this.a;
        if (i != 2) {
            if (bncVar.U() != -9223372036854775807L) {
                k6dVar.b((int) (bncVar.U() / 1000));
            } else {
                k6dVar.b(0);
            }
        }
        l6d l6dVar = this.w;
        if (i == 4 || i == 1 || !bncVar.c0()) {
            l6dVar.g(this, false);
        } else {
            l6dVar.g(this, true);
        }
        if (bncVar.c0() && i != 4) {
            n();
            return;
        }
        if (i == 4) {
            this.W = true;
            bncVar.f0();
            bncVar.p0(0L, false);
            n();
            k6dVar.d(true, true);
        }
    }

    @Override // zmc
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

    @Override // zmc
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

    @Override // zmc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        ni8 ni8Var = this.c;
        if (ni8Var != null) {
            float f2 = i * f;
            this.h0 = (int) f2;
            this.i0 = i2;
            float f3 = i2 == 0 ? 1.0f : f2 / i2;
            ni8Var.a(f3, 0);
            if (this.U) {
                this.w.d(f3);
            }
        }
    }

    @Override // zmc
    public final void onRenderedFirstFrame(ck ckVar) {
    }

    public final void o() {
    }

    @Override // zmc
    public final void onSeekFinished(ck ckVar) {
    }

    @Override // zmc
    public final void onSeekStarted(ck ckVar) {
    }
}
