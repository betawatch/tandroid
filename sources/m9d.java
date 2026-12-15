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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class m9d extends ViewGroup implements tpc, AudioManager.OnAudioFocusChangeListener {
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
    public final vpc a;
    public boolean a0;
    public final lb8 b;
    public final RadialProgressView b0;
    public final vk8 c;
    public final ImageView c0;
    public final TextureView d;
    public final ImageView d0;
    public final ImageView e;
    public final ImageView e0;
    public final ViewGroup f;
    public AnimatorSet f0;
    public final i9d g0;
    public Bitmap h;
    public int h0;
    public int i0;
    public final f9d j0;
    public final hy5 k0;
    public final f9d l0;
    public TextureView n;
    public byte r;
    public boolean s;
    public final j9d w;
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

    public m9d(Activity activity, boolean z, j9d j9dVar) {
        super(activity);
        final byte b = 1;
        this.J = true;
        Paint paint = new Paint();
        this.R = paint;
        final byte b2 = 0;
        this.j0 = new f9d(this, b2);
        this.k0 = new hy5(this, (byte) 6);
        this.l0 = new f9d(this, b);
        setWillNotDraw(false);
        this.w = j9dVar;
        paint.setColor(-16777216);
        vk8 vk8Var = new vk8((byte) 1, activity, this);
        this.c = vk8Var;
        addView(vk8Var, j3f.e(-1, -1, 17));
        lb8 lb8Var = new lb8(activity, activity);
        this.b = lb8Var;
        final f3c f3cVar = new f3c(this, (byte) 20);
        lb8Var.addJavascriptInterface(new Object(f3cVar) { // from class: org.telegram.ui.Components.WebPlayerView$JavaScriptInterface
            public final f3c a;

            {
                this.a = f3cVar;
            }

            @JavascriptInterface
            public void returnResultToJava(String str) {
                m9d m9dVar = (m9d) this.a.b;
                AsyncTask asyncTask = m9dVar.S;
                if (asyncTask == null || asyncTask.isCancelled()) {
                    return;
                }
                AsyncTask asyncTask2 = m9dVar.S;
                if (asyncTask2 instanceof l9d) {
                    l9d l9dVar = (l9d) asyncTask2;
                    int i = l9d.f;
                    String[] strArr = l9dVar.c;
                    strArr[0] = strArr[0].replace(l9dVar.d, "/signature/" + str);
                    l9dVar.b.countDown();
                }
            }
        }, "JavaScriptInterface");
        WebSettings settings = lb8Var.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDefaultTextEncodingName("utf-8");
        ViewGroup h = j9dVar.h();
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
            vk8Var.addView(textureView, j3f.e(-1, -1, 17));
        }
        vpc vpcVar = new vpc();
        this.a = vpcVar;
        vpcVar.K = this;
        vpcVar.z0(textureView);
        i9d i9dVar = new i9d(this, activity);
        this.g0 = i9dVar;
        if (h != null) {
            h.addView(i9dVar);
        } else {
            addView(i9dVar, j3f.c(-1.0f, -1));
        }
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.b0 = radialProgressView;
        radialProgressView.setProgressColor(-1);
        addView(radialProgressView, j3f.e(48, 48, 17));
        ImageView imageView2 = new ImageView(activity);
        this.c0 = imageView2;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        i9dVar.addView(imageView2, j3f.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 5.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: e9d
            public final /* synthetic */ m9d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                m9d m9dVar = this.b;
                switch (b3) {
                    case 0:
                        if (m9dVar.x && !m9dVar.T && !m9dVar.a0 && m9dVar.N) {
                            m9dVar.U = !m9dVar.U;
                            m9dVar.l(true);
                            break;
                        }
                        break;
                    case 1:
                        vpc vpcVar2 = m9dVar.a;
                        if (m9dVar.x && m9dVar.y != null) {
                            if (vpcVar2.d == null) {
                                m9dVar.i();
                            }
                            if (vpcVar2.c0()) {
                                vpcVar2.f0();
                            } else {
                                m9dVar.W = false;
                                vpcVar2.g0();
                            }
                            m9dVar.n();
                            break;
                        }
                        break;
                    default:
                        ViewGroup viewGroup = m9dVar.f;
                        boolean z2 = m9dVar.J;
                        j9d j9dVar2 = m9dVar.w;
                        i9d i9dVar2 = m9dVar.g0;
                        vk8 vk8Var2 = m9dVar.c;
                        TextureView textureView2 = m9dVar.d;
                        if (textureView2 != null && j9dVar2.i() && !m9dVar.T && !m9dVar.a0 && m9dVar.N) {
                            m9dVar.a0 = true;
                            if (!m9dVar.V) {
                                m9dVar.U = false;
                                j9dVar2.a(true, m9dVar.l0, vk8Var2.getAspectRatio(), z2);
                                break;
                            } else {
                                ViewGroup viewGroup2 = (ViewGroup) vk8Var2.getParent();
                                if (viewGroup2 != m9dVar) {
                                    if (viewGroup2 != null) {
                                        viewGroup2.removeView(vk8Var2);
                                    }
                                    m9dVar.addView(vk8Var2, 0, j3f.e(-1, -1, 17));
                                    vk8Var2.measure(View.MeasureSpec.makeMeasureSpec(m9dVar.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(m9dVar.getMeasuredHeight() - bm.M(10.0f), TLObject.FLAG_30));
                                }
                                Bitmap bitmap = m9dVar.h;
                                if (bitmap != null) {
                                    bitmap.recycle();
                                    m9dVar.h = null;
                                }
                                m9dVar.T = true;
                                m9dVar.V = false;
                                m9dVar.n();
                                m9dVar.o();
                                m9dVar.k();
                                m9dVar.m();
                                textureView2.setVisibility(4);
                                if (viewGroup != null) {
                                    viewGroup.addView(textureView2);
                                } else {
                                    vk8Var2.addView(textureView2);
                                }
                                ViewGroup viewGroup3 = (ViewGroup) i9dVar2.getParent();
                                if (viewGroup3 != m9dVar) {
                                    if (viewGroup3 != null) {
                                        viewGroup3.removeView(i9dVar2);
                                    }
                                    if (viewGroup != null) {
                                        viewGroup.addView(i9dVar2);
                                    } else {
                                        m9dVar.addView(i9dVar2, 1);
                                    }
                                }
                                i9dVar2.d(false, false);
                                j9dVar2.a(false, null, vk8Var2.getAspectRatio(), z2);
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
        i9dVar.addView(imageView3, j3f.e(48, 48, 17));
        imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: e9d
            public final /* synthetic */ m9d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                m9d m9dVar = this.b;
                switch (b3) {
                    case 0:
                        if (m9dVar.x && !m9dVar.T && !m9dVar.a0 && m9dVar.N) {
                            m9dVar.U = !m9dVar.U;
                            m9dVar.l(true);
                            break;
                        }
                        break;
                    case 1:
                        vpc vpcVar2 = m9dVar.a;
                        if (m9dVar.x && m9dVar.y != null) {
                            if (vpcVar2.d == null) {
                                m9dVar.i();
                            }
                            if (vpcVar2.c0()) {
                                vpcVar2.f0();
                            } else {
                                m9dVar.W = false;
                                vpcVar2.g0();
                            }
                            m9dVar.n();
                            break;
                        }
                        break;
                    default:
                        ViewGroup viewGroup = m9dVar.f;
                        boolean z2 = m9dVar.J;
                        j9d j9dVar2 = m9dVar.w;
                        i9d i9dVar2 = m9dVar.g0;
                        vk8 vk8Var2 = m9dVar.c;
                        TextureView textureView2 = m9dVar.d;
                        if (textureView2 != null && j9dVar2.i() && !m9dVar.T && !m9dVar.a0 && m9dVar.N) {
                            m9dVar.a0 = true;
                            if (!m9dVar.V) {
                                m9dVar.U = false;
                                j9dVar2.a(true, m9dVar.l0, vk8Var2.getAspectRatio(), z2);
                                break;
                            } else {
                                ViewGroup viewGroup2 = (ViewGroup) vk8Var2.getParent();
                                if (viewGroup2 != m9dVar) {
                                    if (viewGroup2 != null) {
                                        viewGroup2.removeView(vk8Var2);
                                    }
                                    m9dVar.addView(vk8Var2, 0, j3f.e(-1, -1, 17));
                                    vk8Var2.measure(View.MeasureSpec.makeMeasureSpec(m9dVar.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(m9dVar.getMeasuredHeight() - bm.M(10.0f), TLObject.FLAG_30));
                                }
                                Bitmap bitmap = m9dVar.h;
                                if (bitmap != null) {
                                    bitmap.recycle();
                                    m9dVar.h = null;
                                }
                                m9dVar.T = true;
                                m9dVar.V = false;
                                m9dVar.n();
                                m9dVar.o();
                                m9dVar.k();
                                m9dVar.m();
                                textureView2.setVisibility(4);
                                if (viewGroup != null) {
                                    viewGroup.addView(textureView2);
                                } else {
                                    vk8Var2.addView(textureView2);
                                }
                                ViewGroup viewGroup3 = (ViewGroup) i9dVar2.getParent();
                                if (viewGroup3 != m9dVar) {
                                    if (viewGroup3 != null) {
                                        viewGroup3.removeView(i9dVar2);
                                    }
                                    if (viewGroup != null) {
                                        viewGroup.addView(i9dVar2);
                                    } else {
                                        m9dVar.addView(i9dVar2, 1);
                                    }
                                }
                                i9dVar2.d(false, false);
                                j9dVar2.a(false, null, vk8Var2.getAspectRatio(), z2);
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
            i9dVar.addView(imageView4, j3f.e(56, 48, 53));
            final byte b3 = 2;
            imageView4.setOnClickListener(new View.OnClickListener(this) { // from class: e9d
                public final /* synthetic */ m9d b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    m9d m9dVar = this.b;
                    switch (b32) {
                        case 0:
                            if (m9dVar.x && !m9dVar.T && !m9dVar.a0 && m9dVar.N) {
                                m9dVar.U = !m9dVar.U;
                                m9dVar.l(true);
                                break;
                            }
                            break;
                        case 1:
                            vpc vpcVar2 = m9dVar.a;
                            if (m9dVar.x && m9dVar.y != null) {
                                if (vpcVar2.d == null) {
                                    m9dVar.i();
                                }
                                if (vpcVar2.c0()) {
                                    vpcVar2.f0();
                                } else {
                                    m9dVar.W = false;
                                    vpcVar2.g0();
                                }
                                m9dVar.n();
                                break;
                            }
                            break;
                        default:
                            ViewGroup viewGroup = m9dVar.f;
                            boolean z2 = m9dVar.J;
                            j9d j9dVar2 = m9dVar.w;
                            i9d i9dVar2 = m9dVar.g0;
                            vk8 vk8Var2 = m9dVar.c;
                            TextureView textureView2 = m9dVar.d;
                            if (textureView2 != null && j9dVar2.i() && !m9dVar.T && !m9dVar.a0 && m9dVar.N) {
                                m9dVar.a0 = true;
                                if (!m9dVar.V) {
                                    m9dVar.U = false;
                                    j9dVar2.a(true, m9dVar.l0, vk8Var2.getAspectRatio(), z2);
                                    break;
                                } else {
                                    ViewGroup viewGroup2 = (ViewGroup) vk8Var2.getParent();
                                    if (viewGroup2 != m9dVar) {
                                        if (viewGroup2 != null) {
                                            viewGroup2.removeView(vk8Var2);
                                        }
                                        m9dVar.addView(vk8Var2, 0, j3f.e(-1, -1, 17));
                                        vk8Var2.measure(View.MeasureSpec.makeMeasureSpec(m9dVar.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(m9dVar.getMeasuredHeight() - bm.M(10.0f), TLObject.FLAG_30));
                                    }
                                    Bitmap bitmap = m9dVar.h;
                                    if (bitmap != null) {
                                        bitmap.recycle();
                                        m9dVar.h = null;
                                    }
                                    m9dVar.T = true;
                                    m9dVar.V = false;
                                    m9dVar.n();
                                    m9dVar.o();
                                    m9dVar.k();
                                    m9dVar.m();
                                    textureView2.setVisibility(4);
                                    if (viewGroup != null) {
                                        viewGroup.addView(textureView2);
                                    } else {
                                        vk8Var2.addView(textureView2);
                                    }
                                    ViewGroup viewGroup3 = (ViewGroup) i9dVar2.getParent();
                                    if (viewGroup3 != m9dVar) {
                                        if (viewGroup3 != null) {
                                            viewGroup3.removeView(i9dVar2);
                                        }
                                        if (viewGroup != null) {
                                            viewGroup.addView(i9dVar2);
                                        } else {
                                            m9dVar.addView(i9dVar2, 1);
                                        }
                                    }
                                    i9dVar2.d(false, false);
                                    j9dVar2.a(false, null, vk8Var2.getAspectRatio(), z2);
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
                cg4.g(e, true);
            }
        }
        try {
            Matcher matcher2 = p0.matcher(str);
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
        try {
            Matcher matcher3 = r0.matcher(str);
        } catch (Exception e3) {
            cg4.g(e3, true);
        }
        try {
            Matcher matcher4 = n0.matcher(str);
        } catch (Exception e4) {
            cg4.g(e4, true);
        }
        try {
            Matcher matcher5 = q0.matcher(str);
        } catch (Exception e5) {
            cg4.g(e5, true);
        }
        try {
            Matcher matcher6 = o0.matcher(str);
            return (matcher6.find() ? matcher6.group(1) : null) != null;
        } catch (Exception e6) {
            cg4.g(e6, true);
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
    
        cg4.g(r9, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0174, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0175, code lost:
    
        cg4.g(r9, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0179, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x017d, code lost:
    
        cg4.g(r9, true);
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
    
        cg4.g(r11, true);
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
                    if (!st5.G(url)) {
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
                        cg4.g(th, true);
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
                cg4.g(e, true);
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
        i9d i9dVar;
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
                            cg4.g(e, true);
                        }
                    }
                    Matcher matcher = m0.matcher(str);
                    String group = matcher.find() ? matcher.group(1) : null;
                    if (group == null) {
                        group = null;
                    }
                    str4 = group;
                } catch (Exception e2) {
                    cg4.g(e2, true);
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
                        cg4.g(e3, true);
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
                            cg4.g(e4, true);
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
                                cg4.g(e5, true);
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
                                    cg4.g(e6, true);
                                }
                                if (str5 == null) {
                                    try {
                                        Matcher matcher6 = o0.matcher(str);
                                        String group6 = matcher6.find() ? matcher6.group(1) : null;
                                        if (group6 != null) {
                                            d = group6;
                                        }
                                    } catch (Exception e7) {
                                        cg4.g(e7, true);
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
                                i9dVar = this.g0;
                                if (photo == null) {
                                    TLRPC.PhotoSize x = xf4.x(photo.sizes, 80, true, null, false);
                                    if (x != null) {
                                        i9dVar.a.Z(null, null, tt5.i(x, photo), "80_80_b", null, 0L, null, obj, 1);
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
                                i9dVar.c(0);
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
                                    i9dVar.d(true, true);
                                } else {
                                    if (str4 != null) {
                                        l9d l9dVar = new l9d(this, str4);
                                        l9dVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                        this.S = l9dVar;
                                    } else if (str8 != null) {
                                        g9d g9dVar = new g9d(this, str8, (byte) 4);
                                        g9dVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                        this.S = g9dVar;
                                    } else if (d != null) {
                                        g9d g9dVar2 = new g9d(this, d, (byte) 1);
                                        g9dVar2.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                        this.S = g9dVar2;
                                        this.I = true;
                                    } else if (str7 != null) {
                                        g9d g9dVar3 = new g9d(this, str7, (byte) 0);
                                        g9dVar3.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                        this.S = g9dVar3;
                                    } else if (str6 != null) {
                                        g9d g9dVar4 = new g9d(this, str, (byte) 2);
                                        g9dVar4.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                        this.S = g9dVar4;
                                    } else if (str5 != null) {
                                        g9d g9dVar5 = new g9d(this, str5, (byte) 3);
                                        g9dVar5.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                        this.S = g9dVar5;
                                        this.I = true;
                                    }
                                    i9dVar.d(false, false);
                                    j(true, false);
                                }
                                if (str4 != null && str8 == null && d == null && str7 == null && str3 == null && str6 == null && str5 == null) {
                                    i9dVar.setVisibility(8);
                                    return false;
                                }
                                i9dVar.setVisibility(0);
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
                            i9dVar = this.g0;
                            if (photo == null) {
                            }
                            animatorSet = this.f0;
                            if (animatorSet != null) {
                            }
                            i9dVar.c(0);
                            if (str4 != null) {
                            }
                            if (str3 == null) {
                            }
                            if (str4 != null) {
                            }
                            i9dVar.setVisibility(0);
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
                        i9dVar = this.g0;
                        if (photo == null) {
                        }
                        animatorSet = this.f0;
                        if (animatorSet != null) {
                        }
                        i9dVar.c(0);
                        if (str4 != null) {
                        }
                        if (str3 == null) {
                        }
                        if (str4 != null) {
                        }
                        i9dVar.setVisibility(0);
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
                    i9dVar = this.g0;
                    if (photo == null) {
                    }
                    animatorSet = this.f0;
                    if (animatorSet != null) {
                    }
                    i9dVar.c(0);
                    if (str4 != null) {
                    }
                    if (str3 == null) {
                    }
                    if (str4 != null) {
                    }
                    i9dVar.setVisibility(0);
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
                i9dVar = this.g0;
                if (photo == null) {
                }
                animatorSet = this.f0;
                if (animatorSet != null) {
                }
                i9dVar.c(0);
                if (str4 != null) {
                }
                if (str3 == null) {
                }
                if (str4 != null) {
                }
                i9dVar.setVisibility(0);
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
        i9dVar = this.g0;
        if (photo == null) {
        }
        animatorSet = this.f0;
        if (animatorSet != null) {
        }
        i9dVar.c(0);
        if (str4 != null) {
        }
        if (str3 == null) {
        }
        if (str4 != null) {
        }
        i9dVar.setVisibility(0);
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
        i9d i9dVar = this.g0;
        if (i9dVar.getParent() != this) {
            i9dVar.setVisibility(8);
        }
        this.w.e();
    }

    public final void i() {
        String str = this.y;
        if (str != null) {
            String str2 = this.F;
            vpc vpcVar = this.a;
            if (str2 != null) {
                vpcVar.k0(Uri.parse(str), this.E, Uri.parse(this.F), this.G);
            } else {
                vpcVar.i0(Uri.parse(str), this.E);
            }
            vpcVar.t0(this.s);
            long U = vpcVar.U();
            i9d i9dVar = this.g0;
            if (U != -9223372036854775807L) {
                i9dVar.b((int) (vpcVar.U() / 1000));
            } else {
                i9dVar.b(0);
            }
            k();
            o();
            m();
            i9dVar.invalidate();
            if (this.P != -1) {
                vpcVar.p0(r8 * 1000, false);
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
        this.f0.addListener(new cxc(this, (byte) 10));
        this.f0.start();
    }

    public final void k() {
        r94 r94Var = this.a.d;
        ImageView imageView = this.c0;
        if (r94Var == null || this.V) {
            imageView.setVisibility(8);
            return;
        }
        imageView.setVisibility(0);
        if (this.U) {
            imageView.setImageResource(R.drawable.ic_outfullscreen);
            imageView.setLayoutParams(j3f.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 1.0f));
        } else {
            imageView.setImageResource(R.drawable.ic_gofullscreen);
            imageView.setLayoutParams(j3f.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 5.0f));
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
        vk8 vk8Var = this.c;
        if (viewGroup2 != null) {
            if (this.U) {
                ViewGroup viewGroup3 = (ViewGroup) vk8Var.getParent();
                if (viewGroup3 != null) {
                    viewGroup3.removeView(vk8Var);
                }
            } else {
                ViewGroup viewGroup4 = (ViewGroup) vk8Var.getParent();
                if (viewGroup4 != this) {
                    if (viewGroup4 != null) {
                        viewGroup4.removeView(vk8Var);
                    }
                    addView(vk8Var, 0);
                }
            }
            this.w.b(this.g0, this.U, vk8Var.getAspectRatio(), vk8Var.getVideoRotation(), z);
            return;
        }
        this.T = true;
        if (!this.U) {
            if (viewGroup2 != null) {
                viewGroup2.addView(textureView);
            } else {
                vk8Var.addView(textureView);
            }
        }
        boolean z2 = this.U;
        i9d i9dVar = this.g0;
        if (z2) {
            ViewGroup viewGroup5 = (ViewGroup) i9dVar.getParent();
            if (viewGroup5 != null) {
                viewGroup5.removeView(i9dVar);
            }
        } else {
            ViewGroup viewGroup6 = (ViewGroup) i9dVar.getParent();
            if (viewGroup6 != this) {
                if (viewGroup6 != null) {
                    viewGroup6.removeView(i9dVar);
                }
                if (viewGroup2 != null) {
                    viewGroup2.addView(i9dVar);
                } else {
                    addView(i9dVar, 1);
                }
            }
        }
        TextureView b = this.w.b(this.g0, this.U, vk8Var.getAspectRatio(), vk8Var.getVideoRotation(), z);
        this.n = b;
        b.setVisibility(4);
        if (this.U && this.n != null && (viewGroup = (ViewGroup) textureView.getParent()) != null) {
            viewGroup.removeView(textureView);
        }
        int i = i9d.J;
        i9dVar.a();
    }

    public final void m() {
        ImageView imageView = this.e0;
        if (imageView == null) {
            return;
        }
        imageView.setImageResource(this.V ? R.drawable.ic_goinline : R.drawable.ic_outinline);
        imageView.setVisibility(this.a.d != null ? 0 : 8);
        if (this.V) {
            imageView.setLayoutParams(j3f.e(40, 40, 53));
        } else {
            imageView.setLayoutParams(j3f.e(56, 50, 53));
        }
    }

    public final void n() {
        i9d i9dVar = this.g0;
        int i = i9d.J;
        i9dVar.a();
        bm.r(this.j0);
        if (this.a.c0()) {
            this.d0.setImageResource(this.V ? R.drawable.ic_pauseinline : R.drawable.ic_pause);
            bm.g3(this.j0, 500L);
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
        bm.f3(new qmc(this, i, (byte) 8));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - bm.M(10.0f), this.R);
    }

    @Override // tpc
    public final void onError(vpc vpcVar, Exception exc) {
        cg4.g(exc, true);
        h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        vk8 vk8Var = this.c;
        int measuredWidth = (i5 - vk8Var.getMeasuredWidth()) / 2;
        int i6 = i4 - i2;
        int M = ((i6 - bm.M(10.0f)) - vk8Var.getMeasuredHeight()) / 2;
        vk8Var.layout(measuredWidth, M, vk8Var.getMeasuredWidth() + measuredWidth, vk8Var.getMeasuredHeight() + M);
        i9d i9dVar = this.g0;
        if (i9dVar.getParent() == this) {
            i9dVar.layout(0, 0, i9dVar.getMeasuredWidth(), i9dVar.getMeasuredHeight());
        }
        RadialProgressView radialProgressView = this.b0;
        int measuredWidth2 = (i5 - radialProgressView.getMeasuredWidth()) / 2;
        int measuredHeight = (i6 - radialProgressView.getMeasuredHeight()) / 2;
        radialProgressView.layout(measuredWidth2, measuredHeight, radialProgressView.getMeasuredWidth() + measuredWidth2, radialProgressView.getMeasuredHeight() + measuredHeight);
        i9dVar.a.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - bm.M(10.0f));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2 - bm.M(10.0f), TLObject.FLAG_30));
        i9d i9dVar = this.g0;
        if (i9dVar.getParent() == this) {
            i9dVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        this.b0.measure(View.MeasureSpec.makeMeasureSpec(bm.M(44.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(44.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }

    @Override // tpc
    public final void onRenderedFirstFrame() {
        this.N = true;
        this.M = System.currentTimeMillis();
        this.g0.invalidate();
    }

    @Override // tpc
    public final void onStateChanged(boolean z, int i) {
        i9d i9dVar = this.g0;
        vpc vpcVar = this.a;
        if (i != 2) {
            if (vpcVar.U() != -9223372036854775807L) {
                i9dVar.b((int) (vpcVar.U() / 1000));
            } else {
                i9dVar.b(0);
            }
        }
        j9d j9dVar = this.w;
        if (i == 4 || i == 1 || !vpcVar.c0()) {
            j9dVar.g(this, false);
        } else {
            j9dVar.g(this, true);
        }
        if (vpcVar.c0() && i != 4) {
            n();
            return;
        }
        if (i == 4) {
            this.W = true;
            vpcVar.f0();
            vpcVar.p0(0L, false);
            n();
            i9dVar.d(true, true);
        }
    }

    @Override // tpc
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

    @Override // tpc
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

    @Override // tpc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        vk8 vk8Var = this.c;
        if (vk8Var != null) {
            float f2 = i * f;
            this.h0 = (int) f2;
            this.i0 = i2;
            float f3 = i2 == 0 ? 1.0f : f2 / i2;
            vk8Var.a(f3, 0);
            if (this.U) {
                this.w.d(f3);
            }
        }
    }

    @Override // tpc
    public final void onRenderedFirstFrame(ok okVar) {
    }

    public final void o() {
    }

    @Override // tpc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // tpc
    public final void onSeekStarted(ok okVar) {
    }
}
